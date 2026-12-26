package com.x.talkingheros.ai;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.MediaRecorder;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.util.Log;

import com.x.talkingheros.audio.SoundEffectsPlayer;
import com.x.talkingheros.audio.SoundTouchNative;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Dual-mode 16kHz mono Voice Engine:
 * <ul>
 *   <li><b>AI Reply Mode (default):</b> VAD captures utterance as WAV -> streams Gemini SSE
 *       reply -> splits line/clause immediately -> prefetches Fish Audio ({@code s3-pro-free})
 *       across 2 concurrent workers -> plays every clause through ONE continuous {@link AudioTrack}
 *       with zero gap and real-time lip sync.</li>
 *   <li><b>Classic Echo Mode:</b> Native SoundTouch pitch/rate echo fallback.</li>
 * </ul>
 */
public final class AiVoiceEngine {

    public interface Listener {
        void onListeningStarted();
        void onListeningCancelled();
        void onThinkingStarted();
        void onTalkingStarted();
        void onTalkingAmplitude(float normalizedAmp);
        void onTalkingFinished();
        void onPlaybackAudioChunk(short[] pcm, int length);
        void onAiStatusNotice(String message);
    }

    private static final String TAG = "AiVoiceEngine";
    public static final int SAMPLE_RATE = 16000;
    private static final int FRAME_SAMPLES = 1600; // 100ms chunks
    private static final int MAX_RECORD_SECONDS = 10;
    private static final int MAX_FRAMES = MAX_RECORD_SECONDS * 10;
    private static final int SILENCE_FRAMES_TO_STOP = 5; // 500ms tail silence
    private static final int PLAY_SLICE_SAMPLES = 640;   // 40ms lip-sync cadence
    private static final int TRAILING_SILENCE_SAMPLES = 3840; // 240ms speaker tail flush
    private static final long POST_PLAYBACK_COOLDOWN_MS = 850L;
    private static final short[] PCM_EOF = new short[0];

    private final Context appContext;
    private final Listener listener;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final SoundTouchNative soundTouch;
    private final GeminiStreamClient geminiClient;
    private final String fishApiKey;

    private final ExecutorService ttsPool = Executors.newFixedThreadPool(2, r -> {
        Thread t = new Thread(r, "FishTtsWorker");
        t.setDaemon(true);
        return t;
    });

    public static final int MODE_AI = 0;
    public static final int MODE_OFF = 1;
    public static final int MODE_ECHO = 2;

    private volatile boolean running = false;
    private volatile boolean released = false;
    private volatile boolean suppressed = false;
    private volatile long muteUntilUptimeMs = 0L;
    private volatile boolean processingActive = false;
    private volatile boolean playbackActive = false;
    private volatile int micMode = MODE_AI;
    private volatile String activeCharacter = PersonaLoader.CHAR_PUNJABI;
    private volatile String fishVoiceId = FishTtsClient.VOICE_ARJAN_DHILLON;
    private volatile String fishModel = FishTtsClient.MODEL_FREE;
    private final AtomicInteger arjanDialogCursor = new AtomicInteger(0);

    private volatile AtomicBoolean activeTurnCancel = new AtomicBoolean(false);
    private final AtomicInteger utteranceCounter = new AtomicInteger(1);
    private Thread workerThread;
    private volatile TextToSpeech fallbackTts;
    private volatile boolean fallbackTtsReady = false;

    private static final class TtsJob {
        final String text;
        final boolean isEndSentinel;
        final BlockingQueue<short[]> pcmQueue = new LinkedBlockingQueue<>(384);
        final AtomicBoolean producedAudio = new AtomicBoolean(false);
        final AtomicBoolean failed = new AtomicBoolean(false);

        TtsJob(String text, boolean isEndSentinel) {
            this.text = text;
            this.isEndSentinel = isEndSentinel;
        }

        void offerPcm(short[] samples, int len, AtomicBoolean cancelled) {
            if (len <= 0 || cancelled.get()) return;
            short[] copy = (len == samples.length) ? samples : Arrays.copyOf(samples, len);
            producedAudio.set(true);
            try {
                while (!cancelled.get()) {
                    if (pcmQueue.offer(copy, 120, TimeUnit.MILLISECONDS)) return;
                }
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }

        void finish(boolean success) {
            if (!success) failed.set(true);
            pcmQueue.offer(PCM_EOF);
        }
    }

    public AiVoiceEngine(
            Context context,
            String geminiApiKey,
            String fishApiKey,
            String characterId,
            String fishVoiceId,
            String fishModel,
            Listener listener
    ) {
        this.appContext = context.getApplicationContext();
        this.listener = listener;
        this.fishApiKey = fishApiKey != null ? fishApiKey.trim() : "";
        this.activeCharacter = PersonaLoader.normalizeCharacterId(characterId);
        if (fishVoiceId != null && !fishVoiceId.trim().isEmpty()) {
            this.fishVoiceId = fishVoiceId.trim();
        }
        if (fishModel != null && !fishModel.trim().isEmpty()) {
            this.fishModel = fishModel.trim();
        }
        String persona = PersonaLoader.load(appContext, this.activeCharacter);
        this.geminiClient = new GeminiStreamClient(geminiApiKey, persona, this.activeCharacter);

        this.soundTouch = new SoundTouchNative(SAMPLE_RATE, 1);
        this.soundTouch.setPitchSemiTones(6.0f);
        this.soundTouch.setRateChange(15.0f);
        this.soundTouch.setTempoChange(0.0f);
    }

    public void setCharacterProfile(String characterId, String voiceId) {
        String norm = PersonaLoader.normalizeCharacterId(characterId);
        boolean changed = !norm.equals(this.activeCharacter);
        this.activeCharacter = norm;
        if (voiceId != null && !voiceId.trim().isEmpty()) {
            this.fishVoiceId = voiceId.trim();
        }
        if (changed) {
            cancelCurrentTurn();
            geminiClient.setSystemPersona(PersonaLoader.load(appContext, norm), norm);
            TextToSpeech tts = fallbackTts;
            if (tts != null && fallbackTtsReady) {
                mainHandler.post(() -> applyFallbackLocale(tts, norm));
            }
        }
    }

    public boolean isAiConfigured() {
        return geminiClient.isConfigured();
    }

    public void setMicMode(int mode) {
        this.micMode = mode;
        if (mode == MODE_OFF || mode == MODE_ECHO) {
            cancelCurrentTurn();
        }
    }

    public int getMicMode() {
        return micMode;
    }

    public void setAiModeEnabled(boolean enabled) {
        setMicMode(enabled ? MODE_AI : MODE_ECHO);
    }

    public boolean isAiModeEnabled() {
        return micMode == MODE_AI;
    }

    public void setFishVoiceId(String voiceId) {
        if (voiceId != null && !voiceId.trim().isEmpty()) {
            this.fishVoiceId = voiceId.trim();
        }
    }

    public void setFishModel(String model) {
        if (model != null && !model.trim().isEmpty()) {
            this.fishModel = model.trim();
        }
    }

    public synchronized void setPitchProfile(float pitchSemiTones, float rateChangePct) {
        if (soundTouch != null) {
            soundTouch.setPitchSemiTones(pitchSemiTones);
            soundTouch.setRateChange(rateChangePct);
            soundTouch.setTempoChange(0.0f);
        }
    }

    public void setSuppressed(boolean suppressed) {
        boolean was = this.suppressed;
        this.suppressed = suppressed;
        if (was && !suppressed) {
            suppressFor(350L);
        }
    }

    public void suppressFor(long durationMs) {
        long until = SystemClock.uptimeMillis() + Math.max(0L, durationMs);
        if (until > muteUntilUptimeMs) {
            muteUntilUptimeMs = until;
        }
    }

    public boolean isBusy() {
        return processingActive || playbackActive;
    }

    public boolean isPlaybackActive() {
        return playbackActive;
    }

    public void cancelCurrentTurn() {
        activeTurnCancel.set(true);
        TextToSpeech tts = fallbackTts;
        if (tts != null) {
            try {
                tts.stop();
            } catch (Throwable ignored) {
            }
        }
    }

    public synchronized void start() {
        if (running) return;
        running = true;
        workerThread = new Thread(this::runLoop, "TalkingHerosAiVoice");
        workerThread.start();
    }

    public synchronized void stop() {
        running = false;
        cancelCurrentTurn();
        if (workerThread != null) {
            workerThread.interrupt();
            try {
                workerThread.join(500);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            workerThread = null;
        }
    }

    public void release() {
        released = true;
        stop();
        ttsPool.shutdownNow();
        soundTouch.close();
        TextToSpeech tts = fallbackTts;
        fallbackTts = null;
        if (tts != null) {
            mainHandler.post(() -> {
                try {
                    tts.shutdown();
                } catch (Throwable ignored) {
                }
            });
        }
    }

    @SuppressLint("MissingPermission")
    private void runLoop() {
        int minBuf = AudioRecord.getMinBufferSize(
                SAMPLE_RATE,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT);
        int bufBytes = Math.max(minBuf, FRAME_SAMPLES * 2 * 4);

        AudioRecord recorder;
        try {
            recorder = new AudioRecord(
                    MediaRecorder.AudioSource.MIC,
                    SAMPLE_RATE,
                    AudioFormat.CHANNEL_IN_MONO,
                    AudioFormat.ENCODING_PCM_16BIT,
                    bufBytes);
        } catch (Throwable t) {
            running = false;
            return;
        }

        if (recorder.getState() != AudioRecord.STATE_INITIALIZED) {
            recorder.release();
            running = false;
            return;
        }

        AcousticEchoCanceler aec = null;
        NoiseSuppressor ns = null;
        try {
            int sessionId = recorder.getAudioSessionId();
            if (AcousticEchoCanceler.isAvailable()) {
                aec = AcousticEchoCanceler.create(sessionId);
                if (aec != null) aec.setEnabled(true);
            }
            if (NoiseSuppressor.isAvailable()) {
                ns = NoiseSuppressor.create(sessionId);
                if (ns != null) ns.setEnabled(true);
            }
        } catch (Throwable ignored) {
        }

        short[] frame = new short[FRAME_SAMPLES];
        short[] preRoll = new short[FRAME_SAMPLES];
        short[] confirmFrame = new short[FRAME_SAMPLES];
        short[] captureBuf = new short[SAMPLE_RATE * MAX_RECORD_SECONDS];
        boolean hasPreRoll = false;
        int speechConfirmCount = 0;
        double noiseFloor = 550.0;
        boolean isRecording = false;
        boolean speechActive = false;
        int capturedSamples = 0;
        int capturedFrames = 0;
        int silenceCount = 0;

        try {
            while (running) {
                boolean blocked = suppressed
                        || micMode == MODE_OFF
                        || processingActive
                        || playbackActive
                        || SystemClock.uptimeMillis() < muteUntilUptimeMs;

                if (blocked) {
                    if (speechActive) {
                        speechActive = false;
                        soundTouch.clear();
                        listener.onListeningCancelled();
                    }
                    if (isRecording) {
                        try {
                            recorder.stop();
                        } catch (Exception ignored) {
                        }
                        isRecording = false;
                    }
                    hasPreRoll = false;
                    speechConfirmCount = 0;
                    capturedSamples = 0;
                    capturedFrames = 0;
                    silenceCount = 0;
                    try {
                        Thread.sleep(40L);
                    } catch (InterruptedException e) {
                        break;
                    }
                    continue;
                }

                if (!isRecording) {
                    try {
                        recorder.startRecording();
                        isRecording = true;
                    } catch (Throwable t) {
                        break;
                    }
                    // Discard first 200ms mic startup transient and reset baseline cleanly
                    for (int k = 0; k < 2 && running; k++) {
                        recorder.read(frame, 0, FRAME_SAMPLES);
                    }
                    hasPreRoll = false;
                    speechConfirmCount = 0;
                    capturedSamples = 0;
                    capturedFrames = 0;
                    silenceCount = 0;
                    noiseFloor = 550.0;
                    continue;
                }

                int read = recorder.read(frame, 0, FRAME_SAMPLES);
                if (read <= 0) continue;

                if (!speechActive) {
                    if (isSpeechStart(frame, read, noiseFloor)) {
                        if (speechConfirmCount == 0) {
                            System.arraycopy(frame, 0, confirmFrame, 0, read);
                            speechConfirmCount = 1;
                        } else {
                            speechActive = true;
                            speechConfirmCount = 0;
                            capturedSamples = 0;
                            capturedFrames = 0;
                            silenceCount = 0;
                            if (hasPreRoll) {
                                capturedSamples = appendSamples(captureBuf, capturedSamples, preRoll, preRoll.length);
                                capturedFrames++;
                            }
                            capturedSamples = appendSamples(captureBuf, capturedSamples, confirmFrame, FRAME_SAMPLES);
                            capturedFrames++;
                            capturedSamples = appendSamples(captureBuf, capturedSamples, frame, read);
                            capturedFrames++;
                            listener.onListeningStarted();
                        }
                    } else {
                        if (speechConfirmCount > 0) {
                            double cRms = computeRms(confirmFrame, FRAME_SAMPLES);
                            noiseFloor = noiseFloor * 0.88 + Math.min(cRms, 2200.0) * 0.12;
                            speechConfirmCount = 0;
                        }
                        double rms = computeRms(frame, read);
                        noiseFloor = noiseFloor * 0.88 + Math.min(rms, 2200.0) * 0.12;
                        System.arraycopy(frame, 0, preRoll, 0, read);
                        hasPreRoll = true;
                    }
                } else {
                    capturedSamples = appendSamples(captureBuf, capturedSamples, frame, read);
                    capturedFrames++;
                    if (isSilence(frame, read, noiseFloor)) {
                        silenceCount++;
                    } else {
                        silenceCount = 0;
                    }

                    if (silenceCount >= SILENCE_FRAMES_TO_STOP || capturedFrames >= MAX_FRAMES) {
                        speechActive = false;
                        hasPreRoll = false;
                        speechConfirmCount = 0;

                        if (capturedFrames <= SILENCE_FRAMES_TO_STOP + 2) {
                            capturedSamples = 0;
                            listener.onListeningCancelled();
                            continue;
                        }

                        // Stop mic capture BEFORE AI thinking/TTS playback so speaker output is never buffered
                        if (isRecording) {
                            try {
                                recorder.stop();
                            } catch (Exception ignored) {
                            }
                            isRecording = false;
                        }

                        // Keep ~150ms of trailing silence so final consonants remain intact
                        int trimSamples = Math.max(0, (silenceCount - 2) * FRAME_SAMPLES);
                        int effectiveLen = Math.max(SAMPLE_RATE / 4, capturedSamples - trimSamples);
                        short[] utterance = Arrays.copyOf(captureBuf, effectiveLen);
                        capturedSamples = 0;

                        if (micMode == MODE_AI && geminiClient.isConfigured()) {
                            runAiTurn(utterance);
                        } else if (micMode != MODE_OFF) {
                            runEchoTurn(utterance);
                        } else {
                            listener.onListeningCancelled();
                        }
                        suppressFor(POST_PLAYBACK_COOLDOWN_MS);
                    }
                }
            }
        } catch (Throwable ignored) {
        } finally {
            try {
                if (isRecording) recorder.stop();
            } catch (Exception ignored) {
            }
            if (aec != null) {
                try {
                    aec.release();
                } catch (Throwable ignored) {
                }
            }
            if (ns != null) {
                try {
                    ns.release();
                } catch (Throwable ignored) {
                }
            }
            recorder.release();
        }
    }

    public void playClipImmediate(final String soundName) {
        if (soundName == null || soundName.isEmpty()) return;
        cancelCurrentTurn();
        final AtomicBoolean cancelled = new AtomicBoolean(false);
        activeTurnCancel = cancelled;
        processingActive = true;
        new Thread(() -> {
            final BlockingQueue<TtsJob> jobQueue = new LinkedBlockingQueue<>();
            final AtomicBoolean fallbackNotified = new AtomicBoolean(false);
            final AtomicBoolean didTalk = new AtomicBoolean(false);
            try {
                if (enqueueBundledWavJob(jobQueue, soundName, cancelled, false)) {
                    jobQueue.offer(new TtsJob("", true));
                    playJobStreamLoop(jobQueue, cancelled, fallbackNotified, didTalk, false);
                }
            } finally {
                processingActive = false;
                if (!didTalk.get()) {
                    listener.onListeningCancelled();
                }
            }
        }, "ClipGreetingPlayer").start();
    }

    private boolean enqueueBundledWavJob(
            BlockingQueue<TtsJob> jobQueue,
            String soundName,
            AtomicBoolean cancelled,
            boolean trailingPause
    ) {
        if (cancelled.get()) return false;
        short[] pcm = SoundEffectsPlayer.loadSoundPcm(appContext, soundName);
        if (pcm == null || pcm.length == 0) return false;
        TtsJob job = new TtsJob("", false);
        jobQueue.offer(job);
        int sliceLen = 2048;
        for (int off = 0; off < pcm.length && !cancelled.get(); off += sliceLen) {
            int n = Math.min(sliceLen, pcm.length - off);
            short[] chunk = Arrays.copyOfRange(pcm, off, off + n);
            job.offerPcm(chunk, n, cancelled);
        }
        if (trailingPause && !cancelled.get()) {
            job.offerPcm(new short[3520], 3520, cancelled); // ~220ms pause between back-to-back clips
        }
        job.finish(true);
        return true;
    }

    private void runAiTurn(short[] pcmUtterance) {
        final AtomicBoolean cancelled = new AtomicBoolean(false);
        activeTurnCancel = cancelled;
        processingActive = true;
        listener.onThinkingStarted();

        final byte[] wavBytes = encodeWav(pcmUtterance, SAMPLE_RATE);
        final BlockingQueue<TtsJob> jobQueue = new LinkedBlockingQueue<>();
        final TtsJob endSentinel = new TtsJob("", true);
        final FishTtsClient ttsClient = new FishTtsClient(fishApiKey, fishModel);
        final String voiceSnapshot = fishVoiceId;
        final String charSnapshot = activeCharacter;
        final AtomicBoolean fallbackNotified = new AtomicBoolean(false);
        final AtomicBoolean didTalk = new AtomicBoolean(false);

        Thread playerThread = new Thread(
                () -> playJobStreamLoop(jobQueue, cancelled, fallbackNotified, didTalk, true),
                "AiStreamPlayer"
        );
        playerThread.start();

        try {
            final boolean[] emittedFlag = {false};
            final AtomicInteger remainingAiDialogues = new AtomicInteger(-1); // -1 = unlimited normal chat

            String fullReply = geminiClient.streamReplyFromWav(wavBytes, cancelled, new GeminiStreamClient.StreamListener() {
                @Override
                public boolean onDirective(String directive, int count) {
                    if (cancelled.get() || !running) return false;
                    if ("WHO".equals(directive) && !PersonaLoader.CHAR_MODI.equals(charSnapshot)) {
                        if (enqueueBundledWavJob(jobQueue, SoundEffectsPlayer.ARJAN_INTRO_MAI, cancelled, false)) {
                            emittedFlag[0] = true;
                            remainingAiDialogues.set(0);
                            return false;
                        }
                        return true;
                    }
                    if ("GWAGON".equals(directive) && !PersonaLoader.CHAR_MODI.equals(charSnapshot)) {
                        if (enqueueBundledWavJob(jobQueue, SoundEffectsPlayer.ARJAN_GWAGON_DILOG, cancelled, false)) {
                            emittedFlag[0] = true;
                            remainingAiDialogues.set(0);
                            return false;
                        }
                        return true;
                    }
                    if ("DIALOG".equals(directive)) {
                        int n = Math.max(1, Math.min(5, count));
                        int playedMp3 = 0;
                        if (PersonaLoader.CHAR_MODI.equals(charSnapshot)) {
                            if (enqueueBundledWavJob(jobQueue, SoundEffectsPlayer.MODI_FULL_DILOG, cancelled, n > 1)) {
                                playedMp3 = 1;
                                emittedFlag[0] = true;
                            }
                        } else {
                            if (n == 1) {
                                int step = arjanDialogCursor.getAndIncrement() % 3;
                                if (step == 0) {
                                    if (enqueueBundledWavJob(jobQueue, SoundEffectsPlayer.ARJAN_PHONE_DILOG, cancelled, false)) {
                                        playedMp3 = 1;
                                        emittedFlag[0] = true;
                                    }
                                } else if (step == 1) {
                                    if (enqueueBundledWavJob(jobQueue, SoundEffectsPlayer.ARJAN_GWAGON_DILOG, cancelled, false)) {
                                        playedMp3 = 1;
                                        emittedFlag[0] = true;
                                    }
                                }
                                // step == 2 -> let AI generate a fresh dialogue in Arjan's voice!
                            } else {
                                if (enqueueBundledWavJob(jobQueue, SoundEffectsPlayer.ARJAN_PHONE_DILOG, cancelled, true)) {
                                    playedMp3++;
                                    emittedFlag[0] = true;
                                }
                                if (playedMp3 < n && enqueueBundledWavJob(jobQueue, SoundEffectsPlayer.ARJAN_GWAGON_DILOG, cancelled, n > 2)) {
                                    playedMp3++;
                                    emittedFlag[0] = true;
                                }
                            }
                        }
                        int needAi = Math.max(0, n - playedMp3);
                        remainingAiDialogues.set(needAi);
                        return needAi > 0;
                    }
                    return true;
                }

                @Override
                public void onClause(String clause) {
                    if (cancelled.get() || !running) return;
                    int budget = remainingAiDialogues.get();
                    if (budget == 0) return;
                    if (budget > 0) {
                        String trimmed = clause != null ? clause.trim() : "";
                        char last = trimmed.isEmpty() ? '\0' : trimmed.charAt(trimmed.length() - 1);
                        if (last == '।' || last == '!' || last == '?' || last == '.') {
                            remainingAiDialogues.decrementAndGet();
                        }
                    }
                    emittedFlag[0] = true;
                    TtsJob job = new TtsJob(clause, false);
                    jobQueue.offer(job);
                    ttsPool.execute(() -> {
                        if (cancelled.get() || !running) {
                            job.finish(false);
                            return;
                        }
                        try {
                            int count = ttsClient.synthesizeStream(
                                    job.text,
                                    voiceSnapshot,
                                    cancelled,
                                    (samples, len) -> job.offerPcm(samples, len, cancelled)
                            );
                            job.finish(count > 0);
                        } catch (IOException e) {
                            Log.w(TAG, "Fish TTS clause failed: " + e.getMessage());
                            job.finish(false);
                        }
                    });
                }
            });
            if (!emittedFlag[0] && !fullReply.isEmpty() && !cancelled.get()) {
                listener.onAiStatusNotice("AI reply received empty speech text.");
            }
        } catch (IOException e) {
            Log.w(TAG, "Gemini stream error: " + e.getMessage());
            if (!cancelled.get() && running) {
                listener.onAiStatusNotice("AI offline — check internet or try Echo mode in Settings.");
            }
        } finally {
            jobQueue.offer(endSentinel);
            try {
                playerThread.join();
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            processingActive = false;
            if (!didTalk.get()) {
                listener.onListeningCancelled();
            }
        }
    }

    private void playJobStreamLoop(
            BlockingQueue<TtsJob> jobQueue,
            AtomicBoolean cancelled,
            AtomicBoolean fallbackNotified,
            AtomicBoolean didTalk,
            boolean requireRunning
    ) {
        AudioTrack track = null;
        boolean talkingStarted = false;
        short[] sliceBuf = new short[PLAY_SLICE_SAMPLES];
        int sliceFill = 0;

        try {
            while ((requireRunning ? running : !released) && !cancelled.get()) {
                TtsJob job = jobQueue.take();
                if (job.isEndSentinel) break;

                boolean playedFromFish = false;
                while ((requireRunning ? running : !released) && !cancelled.get()) {
                    short[] chunk = job.pcmQueue.poll(120, TimeUnit.MILLISECONDS);
                    if (chunk == null) continue;
                    if (chunk == PCM_EOF) break;

                    if (track == null) {
                        track = createAudioTrack();
                        track.play();
                    }
                    if (!talkingStarted) {
                        talkingStarted = true;
                        didTalk.set(true);
                        playbackActive = true;
                        listener.onTalkingStarted();
                    }
                    playedFromFish = true;

                    int pos = 0;
                    while (pos < chunk.length && (requireRunning ? running : !released) && !cancelled.get()) {
                        int need = PLAY_SLICE_SAMPLES - sliceFill;
                        int take = Math.min(need, chunk.length - pos);
                        System.arraycopy(chunk, pos, sliceBuf, sliceFill, take);
                        sliceFill += take;
                        pos += take;

                        if (sliceFill == PLAY_SLICE_SAMPLES) {
                            writeSlice(track, sliceBuf, PLAY_SLICE_SAMPLES);
                            sliceFill = 0;
                        }
                    }
                }

                // If Fish returned zero audio for this clause, speak via Android Hindi TTS fallback
                if (!playedFromFish && job.failed.get() && (requireRunning ? running : !released) && !cancelled.get()) {
                    if (fallbackNotified.compareAndSet(false, true)) {
                        listener.onAiStatusNotice("Voice server busy — using phone voice fallback.");
                    }
                    if (sliceFill > 0 && track != null) {
                        writeSlice(track, sliceBuf, sliceFill);
                        sliceFill = 0;
                    }
                    if (!talkingStarted) {
                        talkingStarted = true;
                        didTalk.set(true);
                        playbackActive = true;
                        listener.onTalkingStarted();
                    }
                    speakFallbackTts(job.text, cancelled);
                }
            }

            if (sliceFill > 0 && track != null && (requireRunning ? running : !released) && !cancelled.get()) {
                writeSlice(track, sliceBuf, sliceFill);
            }
            if (track != null && (requireRunning ? running : !released) && !cancelled.get()) {
                writeTrailingSilence(track);
            }
            if (talkingStarted) {
                listener.onTalkingAmplitude(0f);
            }
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        } catch (Throwable t) {
            Log.w(TAG, "Audio playback error: " + t.getMessage());
        } finally {
            if (track != null) {
                try {
                    if (cancelled.get() || !(requireRunning ? running : !released)) {
                        track.pause();
                        track.flush();
                    }
                    track.stop();
                } catch (Exception ignored) {
                }
                track.release();
            }
            if (talkingStarted) {
                playbackActive = false;
                suppressFor(POST_PLAYBACK_COOLDOWN_MS);
                listener.onTalkingFinished();
            }
        }
    }

    private static void writeTrailingSilence(AudioTrack track) {
        try {
            short[] silence = new short[TRAILING_SILENCE_SAMPLES];
            track.write(silence, 0, silence.length);
        } catch (Throwable ignored) {
        }
    }

    private void writeSlice(AudioTrack track, short[] slice, int len) {
        double rms = computeRms(slice, len);
        float amp = (float) Math.min(1.0, Math.max(0.0, (rms - 280.0) / 8000.0));
        listener.onTalkingAmplitude(amp);
        listener.onPlaybackAudioChunk(slice, len);
        track.write(slice, 0, len);
    }

    private AudioTrack createAudioTrack() {
        int minOut = AudioTrack.getMinBufferSize(
                SAMPLE_RATE,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT);
        int bufferBytes = Math.max(minOut, 4096); // ~128ms smooth streaming buffer
        return new AudioTrack.Builder()
                .setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build())
                .setAudioFormat(new AudioFormat.Builder()
                        .setSampleRate(SAMPLE_RATE)
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build())
                .setBufferSizeInBytes(bufferBytes)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build();
    }

    private void speakFallbackTts(String text, AtomicBoolean cancelled) {
        if (text == null || text.trim().isEmpty() || cancelled.get()) return;
        if (!ensureFallbackTts()) return;
        TextToSpeech tts = fallbackTts;
        if (tts == null) return;

        CountDownLatch done = new CountDownLatch(1);
        String uttId = "th_ai_" + utteranceCounter.getAndIncrement();
        tts.setOnUtteranceProgressListener(new UtteranceProgressListener() {
            @Override
            public void onStart(String utteranceId) {}

            @Override
            public void onDone(String utteranceId) {
                if (uttId.equals(utteranceId)) done.countDown();
            }

            @Override
            @Deprecated
            public void onError(String utteranceId) {
                if (uttId.equals(utteranceId)) done.countDown();
            }
        });
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, uttId);

        long startMs = System.currentTimeMillis();
        try {
            while (!cancelled.get() && running && done.getCount() > 0) {
                float phase = (System.currentTimeMillis() - startMs) * 0.018f;
                listener.onTalkingAmplitude(0.35f + 0.45f * Math.abs((float) Math.sin(phase)));
                if (done.await(50, TimeUnit.MILLISECONDS)) break;
                if (System.currentTimeMillis() - startMs > 18_000L) break;
            }
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
        listener.onTalkingAmplitude(0f);
    }

    private boolean ensureFallbackTts() {
        if (fallbackTtsReady && fallbackTts != null) return true;
        CountDownLatch initLatch = new CountDownLatch(1);
        mainHandler.post(() -> {
            if (fallbackTts != null) {
                initLatch.countDown();
                return;
            }
            fallbackTts = new TextToSpeech(appContext, status -> {
                if (status == TextToSpeech.SUCCESS && fallbackTts != null) {
                    applyFallbackLocale(fallbackTts, activeCharacter);
                    fallbackTts.setPitch(0.86f);
                    fallbackTts.setSpeechRate(0.95f);
                    fallbackTtsReady = true;
                }
                initLatch.countDown();
            });
        });
        try {
            initLatch.await(2500, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
        return fallbackTtsReady && fallbackTts != null;
    }

    private void applyFallbackLocale(TextToSpeech tts, String charId) {
        if (tts == null) return;
        int res;
        if (PersonaLoader.CHAR_MODI.equals(charId)) {
            res = tts.setLanguage(new Locale("hi", "IN"));
        } else {
            res = tts.setLanguage(new Locale("pa", "IN"));
            if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                res = tts.setLanguage(new Locale("hi", "IN"));
            }
        }
        if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
            tts.setLanguage(Locale.ENGLISH);
        }
    }

    private void runEchoTurn(short[] pcm) {
        soundTouch.clear();
        soundTouch.putSamples(pcm, pcm.length);
        soundTouch.flush();
        short[] shifted = drainSoundTouch();
        if (shifted.length <= SAMPLE_RATE / 4) {
            listener.onListeningCancelled();
            return;
        }
        normalizePcm(shifted);
        playbackActive = true;
        listener.onTalkingStarted();
        AudioTrack track = createAudioTrack();
        try {
            track.play();
            short[] slice = new short[PLAY_SLICE_SAMPLES];
            for (int off = 0; off < shifted.length && running; off += PLAY_SLICE_SAMPLES) {
                int len = Math.min(PLAY_SLICE_SAMPLES, shifted.length - off);
                System.arraycopy(shifted, off, slice, 0, len);
                writeSlice(track, slice, len);
            }
            if (running) {
                writeTrailingSilence(track);
            }
            listener.onTalkingAmplitude(0f);
        } catch (Throwable ignored) {
        } finally {
            try {
                track.stop();
            } catch (Exception ignored) {
            }
            track.release();
            playbackActive = false;
            suppressFor(POST_PLAYBACK_COOLDOWN_MS);
            listener.onTalkingFinished();
        }
    }

    private short[] drainSoundTouch() {
        short[] chunk = new short[4096];
        short[] acc = new short[SAMPLE_RATE * MAX_RECORD_SECONDS];
        int total = 0;
        while (true) {
            int got = soundTouch.receiveSamples(chunk, chunk.length);
            if (got <= 0) break;
            if (total + got > acc.length) got = acc.length - total;
            if (got <= 0) break;
            System.arraycopy(chunk, 0, acc, total, got);
            total += got;
        }
        return Arrays.copyOf(acc, total);
    }

    private static int appendSamples(short[] dst, int offset, short[] src, int len) {
        int copy = Math.min(len, dst.length - offset);
        if (copy > 0) {
            System.arraycopy(src, 0, dst, offset, copy);
            return offset + copy;
        }
        return offset;
    }

    private static byte[] encodeWav(short[] pcm, int sampleRate) {
        int dataBytes = pcm.length * 2;
        int totalSize = 44 + dataBytes;
        ByteArrayOutputStream out = new ByteArrayOutputStream(totalSize);
        writeAscii(out, "RIFF");
        writeLeInt(out, totalSize - 8);
        writeAscii(out, "WAVE");
        writeAscii(out, "fmt ");
        writeLeInt(out, 16);
        writeLeShort(out, (short) 1); // PCM
        writeLeShort(out, (short) 1); // mono
        writeLeInt(out, sampleRate);
        writeLeInt(out, sampleRate * 2);
        writeLeShort(out, (short) 2);
        writeLeShort(out, (short) 16);
        writeAscii(out, "data");
        writeLeInt(out, dataBytes);
        byte[] pcmBytes = new byte[dataBytes];
        for (int i = 0; i < pcm.length; i++) {
            short s = pcm[i];
            pcmBytes[i * 2] = (byte) (s & 0xFF);
            pcmBytes[i * 2 + 1] = (byte) ((s >> 8) & 0xFF);
        }
        out.write(pcmBytes, 0, pcmBytes.length);
        return out.toByteArray();
    }

    private static void writeAscii(ByteArrayOutputStream out, String s) {
        for (int i = 0; i < s.length(); i++) out.write((byte) s.charAt(i));
    }

    private static void writeLeInt(ByteArrayOutputStream out, int v) {
        out.write(v & 0xFF);
        out.write((v >> 8) & 0xFF);
        out.write((v >> 16) & 0xFF);
        out.write((v >> 24) & 0xFF);
    }

    private static void writeLeShort(ByteArrayOutputStream out, short v) {
        out.write(v & 0xFF);
        out.write((v >> 8) & 0xFF);
    }

    private static boolean isSpeechStart(short[] buf, int len, double noiseFloor) {
        double limit = Math.max(noiseFloor * 1.75, noiseFloor + 1700.0);
        int hits = 0;
        long absSum = 0;
        for (int i = 0; i < len; i++) {
            int v = Math.abs((int) buf[i]);
            absSum += v;
            if (v > limit) hits++;
        }
        return hits >= 20 && absSum >= (long) len * 80L;
    }

    private static boolean isSilence(short[] buf, int len, double noiseFloor) {
        double limit = Math.max(noiseFloor * 1.35, noiseFloor + 950.0);
        int hits = 0;
        for (int i = 0; i < len; i++) {
            if (Math.abs((int) buf[i]) > limit) hits++;
        }
        return hits < 15;
    }

    private static double computeRms(short[] buf, int len) {
        if (len <= 0) return 0.0;
        double sum = 0.0;
        for (int i = 0; i < len; i++) {
            double v = buf[i];
            sum += v * v;
        }
        return Math.sqrt(sum / len);
    }

    private static void normalizePcm(short[] pcm) {
        int peak = 1;
        for (short s : pcm) {
            int a = Math.abs((int) s);
            if (a > peak) peak = a;
        }
        if (peak < 24000) {
            float gain = Math.min(3.5f, 24000.0f / peak);
            for (int i = 0; i < pcm.length; i++) {
                int v = Math.round(pcm[i] * gain);
                pcm[i] = (short) Math.max(-32768, Math.min(32767, v));
            }
        }
    }
}
