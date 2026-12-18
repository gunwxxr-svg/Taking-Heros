package com.x.talkingheros.recorder;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;

import java.io.File;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * Hardware-accelerated MP4 recorder using MediaCodec (H.264 + AAC) & MediaMuxer.
 * Captures the live app window + mixes 16kHz character voice and SFX PCM cleanly.
 */
public final class ScreenVideoRecorder {

    public interface Callback {
        void onRecordingFinished(File outputFile);
        void onRecordingFailed(String error);
    }

    private static final int WIDTH = 544;  // multiple of 16
    private static final int HEIGHT = 960; // multiple of 16
    private static final int FPS = 20;
    private static final int SAMPLE_RATE = 16000;

    private final Activity activity;
    private final View rootView;
    private final Callback callback;

    private volatile boolean recording = false;
    private MediaCodec videoCodec;
    private MediaCodec audioCodec;
    private MediaMuxer muxer;
    private int videoTrackIndex = -1;
    private int audioTrackIndex = -1;
    private boolean muxerStarted = false;
    private final Object muxerLock = new Object();

    private File outputFile;
    private Thread videoThread;
    private Thread audioThread;
    private HandlerThread copyThread;
    private Handler copyHandler;

    // Ring buffer for mixing 16kHz mono PCM audio from voice & SFX
    private final short[] audioRing = new short[SAMPLE_RATE * 4];
    private int ringWritePos = 0;
    private int ringReadPos = 0;
    private final Object audioLock = new Object();

    public ScreenVideoRecorder(Activity activity, View rootView, Callback callback) {
        this.activity = activity;
        this.rootView = rootView;
        this.callback = callback;
    }

    public boolean isRecording() {
        return recording;
    }

    public void pushAudioPcm(short[] samples, int length) {
        if (!recording || samples == null || length <= 0) return;
        synchronized (audioLock) {
            for (int i = 0; i < length; i++) {
                audioRing[ringWritePos] = samples[i];
                ringWritePos = (ringWritePos + 1) % audioRing.length;
                if (ringWritePos == ringReadPos) {
                    ringReadPos = (ringReadPos + 1) % audioRing.length;
                }
            }
        }
    }

    public synchronized boolean start() {
        if (recording) return false;

        File dir = activity.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (dir == null) dir = activity.getFilesDir();
        if (!dir.exists()) dir.mkdirs();

        String ts = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        outputFile = new File(dir, "TalkingHeros_" + ts + ".mp4");

        try {
            MediaFormat vFmt = MediaFormat.createVideoFormat(MediaFormat.MIMETYPE_VIDEO_AVC, WIDTH, HEIGHT);
            vFmt.setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatYUV420Flexible);
            vFmt.setInteger(MediaFormat.KEY_BIT_RATE, 2_000_000);
            vFmt.setInteger(MediaFormat.KEY_FRAME_RATE, FPS);
            vFmt.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 1);

            videoCodec = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_VIDEO_AVC);
            videoCodec.configure(vFmt, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
            videoCodec.start();

            MediaFormat aFmt = MediaFormat.createAudioFormat(MediaFormat.MIMETYPE_AUDIO_AAC, SAMPLE_RATE, 1);
            aFmt.setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC);
            aFmt.setInteger(MediaFormat.KEY_BIT_RATE, 64_000);
            aFmt.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 8192);

            audioCodec = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_AUDIO_AAC);
            audioCodec.configure(aFmt, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
            audioCodec.start();

            muxer = new MediaMuxer(outputFile.getAbsolutePath(), MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
            videoTrackIndex = -1;
            audioTrackIndex = -1;
            muxerStarted = false;

            synchronized (audioLock) {
                ringWritePos = 0;
                ringReadPos = 0;
            }

            copyThread = new HandlerThread("PixelCopyThread");
            copyThread.start();
            copyHandler = new Handler(copyThread.getLooper());

            recording = true;
            videoThread = new Thread(this::videoLoop, "THVideoEncoder");
            audioThread = new Thread(this::audioLoop, "THAudioEncoder");
            videoThread.start();
            audioThread.start();
            return true;
        } catch (Throwable t) {
            cleanup();
            notifyError(t.getMessage());
            return false;
        }
    }

    public synchronized void stop() {
        if (!recording) return;
        recording = false;

        Thread vt = videoThread;
        Thread at = audioThread;
        new Thread(() -> {
            try {
                if (vt != null) vt.join(2000);
                if (at != null) at.join(2000);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            File saved = outputFile;
            boolean ok = muxerStarted && saved != null && saved.exists() && saved.length() > 1024;
            cleanup();
            new Handler(Looper.getMainLooper()).post(() -> {
                if (ok) callback.onRecordingFinished(saved);
                else callback.onRecordingFailed("Empty recording");
            });
        }, "THRecorderStop").start();
    }

    private void videoLoop() {
        Bitmap bmp = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888);
        int[] argb = new int[WIDTH * HEIGHT];
        MediaCodec.BufferInfo vInfo = new MediaCodec.BufferInfo();
        long frameIdx = 0;
        final long frameIntervalMs = 1000L / FPS;

        try {
            while (recording) {
                long t0 = System.currentTimeMillis();
                captureWindowScaled(bmp);
                bmp.getPixels(argb, 0, WIDTH, 0, 0, WIDTH, HEIGHT);

                int inIdx = videoCodec.dequeueInputBuffer(10_000);
                if (inIdx >= 0) {
                    Image img = videoCodec.getInputImage(inIdx);
                    if (img != null) {
                        fillYuvImage(img, argb);
                    }
                    long ptsUs = frameIdx * 1_000_000L / FPS;
                    videoCodec.queueInputBuffer(inIdx, 0, WIDTH * HEIGHT * 3 / 2, ptsUs, 0);
                    frameIdx++;
                }

                drainCodec(videoCodec, vInfo, true);

                long elapsed = System.currentTimeMillis() - t0;
                long sleep = frameIntervalMs - elapsed;
                if (sleep > 2) Thread.sleep(sleep);
            }

            // Signal EOS
            int eosIdx = videoCodec.dequeueInputBuffer(20_000);
            if (eosIdx >= 0) {
                videoCodec.queueInputBuffer(eosIdx, 0, 0, frameIdx * 1_000_000L / FPS, MediaCodec.BUFFER_FLAG_END_OF_STREAM);
            }
            drainCodecUntilEos(videoCodec, vInfo, true);
        } catch (Throwable ignored) {
        } finally {
            bmp.recycle();
        }
    }

    private void audioLoop() {
        MediaCodec.BufferInfo aInfo = new MediaCodec.BufferInfo();
        final int chunkSamples = 1024;
        short[] pcm = new short[chunkSamples];
        byte[] pcmBytes = new byte[chunkSamples * 2];
        long totalSamples = 0;
        final long chunkMs = (chunkSamples * 1000L) / SAMPLE_RATE;

        try {
            while (recording) {
                long t0 = System.currentTimeMillis();
                synchronized (audioLock) {
                    for (int i = 0; i < chunkSamples; i++) {
                        if (ringReadPos != ringWritePos) {
                            pcm[i] = audioRing[ringReadPos];
                            ringReadPos = (ringReadPos + 1) % audioRing.length;
                        } else {
                            pcm[i] = 0;
                        }
                    }
                }
                for (int i = 0; i < chunkSamples; i++) {
                    pcmBytes[i * 2] = (byte) (pcm[i] & 0xFF);
                    pcmBytes[i * 2 + 1] = (byte) ((pcm[i] >> 8) & 0xFF);
                }

                int inIdx = audioCodec.dequeueInputBuffer(10_000);
                if (inIdx >= 0) {
                    ByteBuffer buf = audioCodec.getInputBuffer(inIdx);
                    if (buf != null) {
                        buf.clear();
                        buf.put(pcmBytes);
                    }
                    long ptsUs = (totalSamples * 1_000_000L) / SAMPLE_RATE;
                    audioCodec.queueInputBuffer(inIdx, 0, pcmBytes.length, ptsUs, 0);
                    totalSamples += chunkSamples;
                }

                drainCodec(audioCodec, aInfo, false);

                long elapsed = System.currentTimeMillis() - t0;
                long sleep = chunkMs - elapsed;
                if (sleep > 2) Thread.sleep(sleep);
            }

            int eosIdx = audioCodec.dequeueInputBuffer(20_000);
            if (eosIdx >= 0) {
                audioCodec.queueInputBuffer(eosIdx, 0, 0, (totalSamples * 1_000_000L) / SAMPLE_RATE, MediaCodec.BUFFER_FLAG_END_OF_STREAM);
            }
            drainCodecUntilEos(audioCodec, aInfo, false);
        } catch (Throwable ignored) {
        }
    }

    private void drainCodec(MediaCodec codec, MediaCodec.BufferInfo info, boolean isVideo) {
        while (true) {
            int outIdx = codec.dequeueOutputBuffer(info, 0);
            if (outIdx == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                registerTrack(codec.getOutputFormat(), isVideo);
            } else if (outIdx >= 0) {
                ByteBuffer outBuf = codec.getOutputBuffer(outIdx);
                if ((info.flags & MediaCodec.BUFFER_FLAG_CODEC_CONFIG) == 0 && info.size > 0 && outBuf != null) {
                    synchronized (muxerLock) {
                        if (muxerStarted) {
                            outBuf.position(info.offset);
                            outBuf.limit(info.offset + info.size);
                            int track = isVideo ? videoTrackIndex : audioTrackIndex;
                            if (track >= 0) muxer.writeSampleData(track, outBuf, info);
                        }
                    }
                }
                codec.releaseOutputBuffer(outIdx, false);
                if ((info.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) break;
            } else {
                break;
            }
        }
    }

    private void drainCodecUntilEos(MediaCodec codec, MediaCodec.BufferInfo info, boolean isVideo) {
        for (int tries = 0; tries < 25; tries++) {
            int outIdx = codec.dequeueOutputBuffer(info, 10_000);
            if (outIdx == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                registerTrack(codec.getOutputFormat(), isVideo);
            } else if (outIdx >= 0) {
                ByteBuffer outBuf = codec.getOutputBuffer(outIdx);
                if ((info.flags & MediaCodec.BUFFER_FLAG_CODEC_CONFIG) == 0 && info.size > 0 && outBuf != null) {
                    synchronized (muxerLock) {
                        if (muxerStarted) {
                            outBuf.position(info.offset);
                            outBuf.limit(info.offset + info.size);
                            int track = isVideo ? videoTrackIndex : audioTrackIndex;
                            if (track >= 0) muxer.writeSampleData(track, outBuf, info);
                        }
                    }
                }
                codec.releaseOutputBuffer(outIdx, false);
                if ((info.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) break;
            }
        }
    }

    private void registerTrack(MediaFormat fmt, boolean isVideo) {
        synchronized (muxerLock) {
            if (isVideo && videoTrackIndex < 0) {
                videoTrackIndex = muxer.addTrack(fmt);
            } else if (!isVideo && audioTrackIndex < 0) {
                audioTrackIndex = muxer.addTrack(fmt);
            }
            if (videoTrackIndex >= 0 && audioTrackIndex >= 0 && !muxerStarted) {
                muxer.start();
                muxerStarted = true;
            }
        }
    }

    private void captureWindowScaled(Bitmap targetBmp) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && activity.getWindow() != null) {
            CountDownLatch latch = new CountDownLatch(1);
            try {
                PixelCopy.request(activity.getWindow(), targetBmp, copyResult -> latch.countDown(), copyHandler);
                latch.await(40, TimeUnit.MILLISECONDS);
                return;
            } catch (Throwable ignored) {
            }
        }
        // Fallback for API 23-25
        CountDownLatch latch = new CountDownLatch(1);
        activity.runOnUiThread(() -> {
            try {
                Canvas c = new Canvas(targetBmp);
                float sx = WIDTH / (float) Math.max(1, rootView.getWidth());
                float sy = HEIGHT / (float) Math.max(1, rootView.getHeight());
                c.scale(sx, sy);
                rootView.draw(c);
            } finally {
                latch.countDown();
            }
        });
        try {
            latch.await(40, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ignored) {
        }
    }

    private static void fillYuvImage(Image image, int[] argb) {
        Image.Plane[] planes = image.getPlanes();
        ByteBuffer yBuf = planes[0].getBuffer();
        ByteBuffer uBuf = planes[1].getBuffer();
        ByteBuffer vBuf = planes[2].getBuffer();

        int yRowStride = planes[0].getRowStride();
        int uRowStride = planes[1].getRowStride();
        int uPixStride = planes[1].getPixelStride();
        int vRowStride = planes[2].getRowStride();
        int vPixStride = planes[2].getPixelStride();

        for (int j = 0; j < HEIGHT; j++) {
            int yRowOff = j * yRowStride;
            int uvRow = j >> 1;
            int argbRow = j * WIDTH;
            for (int i = 0; i < WIDTH; i++) {
                int c = argb[argbRow + i];
                int r = (c >> 16) & 0xFF;
                int g = (c >> 8) & 0xFF;
                int b = c & 0xFF;

                int y = ((66 * r + 129 * g + 25 * b + 128) >> 8) + 16;
                yBuf.put(yRowOff + i, (byte) Math.max(0, Math.min(255, y)));

                if ((j & 1) == 0 && (i & 1) == 0) {
                    int u = ((-38 * r - 74 * g + 112 * b + 128) >> 8) + 128;
                    int v = ((112 * r - 94 * g - 18 * b + 128) >> 8) + 128;
                    int uvCol = i >> 1;
                    uBuf.put(uvRow * uRowStride + uvCol * uPixStride, (byte) Math.max(0, Math.min(255, u)));
                    vBuf.put(uvRow * vRowStride + uvCol * vPixStride, (byte) Math.max(0, Math.min(255, v)));
                }
            }
        }
    }

    private void cleanup() {
        synchronized (muxerLock) {
            if (muxer != null) {
                try {
                    if (muxerStarted) muxer.stop();
                } catch (Exception ignored) {
                }
                try {
                    muxer.release();
                } catch (Exception ignored) {
                }
                muxer = null;
                muxerStarted = false;
            }
        }
        if (videoCodec != null) {
            try { videoCodec.stop(); } catch (Exception ignored) {}
            try { videoCodec.release(); } catch (Exception ignored) {}
            videoCodec = null;
        }
        if (audioCodec != null) {
            try { audioCodec.stop(); } catch (Exception ignored) {}
            try { audioCodec.release(); } catch (Exception ignored) {}
            audioCodec = null;
        }
        if (copyThread != null) {
            copyThread.quitSafely();
            copyThread = null;
        }
    }

    private void notifyError(String msg) {
        new Handler(Looper.getMainLooper()).post(() -> callback.onRecordingFailed(msg));
    }
}
