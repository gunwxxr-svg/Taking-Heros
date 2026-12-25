package com.x.talkingheros.audio;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.MediaRecorder;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import android.os.SystemClock;

import java.util.Arrays;

/**
 * 16kHz mono Voice-Activity-Detector + SoundTouch (+6 semitones, +15% rate) repeater.
 * Matches the classic Talking engine audio cadence while using 64-bit native SoundTouch.
 */
public final class VoiceEngine {

    public interface Listener {
        void onListeningStarted();
        void onListeningCancelled();
        void onTalkingStarted();
        void onTalkingAmplitude(float normalizedAmp);
        void onTalkingFinished();
        void onPlaybackAudioChunk(short[] pcm, int length);
    }

    public static final int SAMPLE_RATE = 16000;
    private static final int FRAME_SAMPLES = 1600; // 100ms chunks
    private static final int MAX_RECORD_SECONDS = 12;
    private static final int MAX_FRAMES = MAX_RECORD_SECONDS * 10;
    private static final int SILENCE_FRAMES_TO_STOP = 6; // 600ms tail silence
    private static final int TRAILING_SILENCE_SAMPLES = 3840; // 240ms speaker tail flush
    private static final long POST_PLAYBACK_COOLDOWN_MS = 850L;

    private final Listener listener;
    private final SoundTouchNative soundTouch;

    private volatile boolean running = false;
    private volatile boolean suppressed = false;
    private volatile long muteUntilUptimeMs = 0L;
    private volatile boolean playbackActive = false;
    private Thread workerThread;

    public VoiceEngine(Listener listener) {
        this.listener = listener;
        this.soundTouch = new SoundTouchNative(SAMPLE_RATE, 1);
        this.soundTouch.setPitchSemiTones(6.0f);
        this.soundTouch.setRateChange(15.0f);
        this.soundTouch.setTempoChange(0.0f);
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

    public boolean isPlaybackActive() {
        return playbackActive;
    }

    public synchronized void start() {
        if (running) return;
        running = true;
        workerThread = new Thread(this::runLoop, "TalkingHerosVoice");
        workerThread.start();
    }

    public synchronized void stop() {
        running = false;
        if (workerThread != null) {
            workerThread.interrupt();
            try {
                workerThread.join(400);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            workerThread = null;
        }
    }

    public void release() {
        stop();
        soundTouch.close();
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
        boolean hasPreRoll = false;
        int speechConfirmCount = 0;
        double noiseFloor = 550.0;
        boolean isRecording = false;
        boolean speechActive = false;
        int capturedFrames = 0;
        int silenceCount = 0;

        try {
            while (running) {
                boolean blocked = suppressed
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
                    for (int k = 0; k < 2 && running; k++) {
                        recorder.read(frame, 0, FRAME_SAMPLES);
                    }
                    hasPreRoll = false;
                    speechConfirmCount = 0;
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
                            capturedFrames = 0;
                            silenceCount = 0;
                            soundTouch.clear();
                            if (hasPreRoll) {
                                soundTouch.putSamples(preRoll, preRoll.length);
                                capturedFrames++;
                            }
                            soundTouch.putSamples(confirmFrame, FRAME_SAMPLES);
                            capturedFrames++;
                            soundTouch.putSamples(frame, read);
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
                    soundTouch.putSamples(frame, read);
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
                            soundTouch.clear();
                            listener.onListeningCancelled();
                            continue;
                        }

                        if (isRecording) {
                            try {
                                recorder.stop();
                            } catch (Exception ignored) {
                            }
                            isRecording = false;
                        }

                        soundTouch.flush();
                        short[] shifted = drainSoundTouch();
                        if (shifted.length > SAMPLE_RATE / 4) {
                            normalizePcm(shifted);
                            playShiftedSpeech(shifted);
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

    private short[] drainSoundTouch() {
        short[] chunk = new short[4096];
        short[] acc = new short[SAMPLE_RATE * MAX_RECORD_SECONDS];
        int total = 0;
        while (true) {
            int got = soundTouch.receiveSamples(chunk, chunk.length);
            if (got <= 0) break;
            if (total + got > acc.length) {
                got = acc.length - total;
            }
            if (got <= 0) break;
            System.arraycopy(chunk, 0, acc, total, got);
            total += got;
        }
        return Arrays.copyOf(acc, total);
    }

    private void playShiftedSpeech(short[] pcm) {
        playbackActive = true;
        listener.onTalkingStarted();

        int minOut = AudioTrack.getMinBufferSize(
                SAMPLE_RATE,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT);

        AudioTrack track = new AudioTrack.Builder()
                .setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build())
                .setAudioFormat(new AudioFormat.Builder()
                        .setSampleRate(SAMPLE_RATE)
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build())
                .setBufferSizeInBytes(Math.max(minOut, 3200))
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build();

        try {
            track.play();
            final int chunkSize = 640; // ~40ms for responsive lip/head animation
            short[] slice = new short[chunkSize];
            for (int off = 0; off < pcm.length && running; off += chunkSize) {
                int len = Math.min(chunkSize, pcm.length - off);
                System.arraycopy(pcm, off, slice, 0, len);
                double rms = computeRms(slice, len);
                float amp = (float) Math.min(1.0, Math.max(0.0, (rms - 300.0) / 8500.0));
                listener.onTalkingAmplitude(amp);
                listener.onPlaybackAudioChunk(slice, len);
                track.write(slice, 0, len);
            }
            if (running) {
                track.write(new short[TRAILING_SILENCE_SAMPLES], 0, TRAILING_SILENCE_SAMPLES);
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
