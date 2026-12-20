package com.x.talkingheros.audio;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.MediaRecorder;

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

    private final Listener listener;
    private final SoundTouchNative soundTouch;

    private volatile boolean running = false;
    private volatile boolean suppressed = false;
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
        this.suppressed = suppressed;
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

        short[] frame = new short[FRAME_SAMPLES];
        short[] preRoll = new short[FRAME_SAMPLES];
        boolean hasPreRoll = false;
        double noiseFloor = 450.0;
        boolean speechActive = false;
        int capturedFrames = 0;
        int silenceCount = 0;

        try {
            recorder.startRecording();
            while (running) {
                int read = recorder.read(frame, 0, FRAME_SAMPLES);
                if (read <= 0) continue;

                if (suppressed || playbackActive) {
                    if (speechActive) {
                        speechActive = false;
                        soundTouch.clear();
                        listener.onListeningCancelled();
                    }
                    hasPreRoll = false;
                    capturedFrames = 0;
                    silenceCount = 0;
                    continue;
                }

                if (!speechActive) {
                    if (isSpeechStart(frame, read, noiseFloor)) {
                        speechActive = true;
                        capturedFrames = 0;
                        silenceCount = 0;
                        soundTouch.clear();
                        if (hasPreRoll) {
                            soundTouch.putSamples(preRoll, preRoll.length);
                            capturedFrames++;
                        }
                        soundTouch.putSamples(frame, read);
                        capturedFrames++;
                        listener.onListeningStarted();
                    } else {
                        // Slowly track ambient noise floor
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

                        if (capturedFrames <= SILENCE_FRAMES_TO_STOP + 1) {
                            // Brief noise spike, ignore
                            soundTouch.clear();
                            listener.onListeningCancelled();
                            continue;
                        }

                        soundTouch.flush();
                        short[] shifted = drainSoundTouch();
                        if (shifted.length > SAMPLE_RATE / 4) {
                            normalizePcm(shifted);
                            playShiftedSpeech(shifted);
                        } else {
                            listener.onListeningCancelled();
                        }
                        // Drain stale mic buffer after playback
                        for (int k = 0; k < 2 && running; k++) {
                            recorder.read(frame, 0, FRAME_SAMPLES);
                        }
                    }
                }
            }
        } catch (Throwable ignored) {
        } finally {
            try {
                recorder.stop();
            } catch (Exception ignored) {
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
            listener.onTalkingAmplitude(0f);
        } catch (Throwable ignored) {
        } finally {
            try {
                track.stop();
            } catch (Exception ignored) {
            }
            track.release();
            playbackActive = false;
            listener.onTalkingFinished();
        }
    }

    private static boolean isSpeechStart(short[] buf, int len, double noiseFloor) {
        double limit = Math.max(noiseFloor * 1.6, noiseFloor + 1600.0);
        int hits = 0;
        long absSum = 0;
        for (int i = 0; i < len; i++) {
            int v = Math.abs((int) buf[i]);
            absSum += v;
            if (v > limit) hits++;
        }
        return hits >= 18 && absSum >= (long) len * 70L;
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
