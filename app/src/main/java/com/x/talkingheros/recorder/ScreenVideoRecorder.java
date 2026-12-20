package com.x.talkingheros.recorder;

import android.app.Activity;
import android.graphics.Canvas;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Environment;
import android.util.Log;
import android.view.Surface;

import com.x.talkingheros.engine.HeroStageView;
import com.x.talkingheros.engine.OverlayEffectsView;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Reliable MediaCodec Surface-input MP4 (H.264 + AAC 16kHz) recorder.
 * Renders directly from HeroStageView + OverlayEffectsView into a hardware-compatible
 * COLOR_FormatSurface (544x816 @ 24fps), immune to SurfaceView/PixelCopy black frames.
 */
public final class ScreenVideoRecorder {

    public interface Callback {
        void onRecordingFinished(File outputFile);
        void onRecordingFailed(String error);
    }

    private static final String TAG = "ScreenVideoRecorder";
    private static final int VIDEO_W = 544;
    private static final int VIDEO_H = 816;
    private static final int VIDEO_FPS = 24;
    private static final int VIDEO_BITRATE = 1_800_000;
    private static final int AUDIO_SAMPLE_RATE = 16_000;
    private static final int AUDIO_BITRATE = 64_000;
    private static final int DRAIN_TIMEOUT_US = 10_000;

    private static final class PendingSample {
        final boolean isVideo;
        final ByteBuffer data;
        final MediaCodec.BufferInfo info;

        PendingSample(boolean isVideo, ByteBuffer src, MediaCodec.BufferInfo srcInfo) {
            this.isVideo = isVideo;
            this.data = ByteBuffer.allocateDirect(srcInfo.size);
            ByteBuffer dup = src.duplicate();
            dup.position(srcInfo.offset);
            dup.limit(srcInfo.offset + srcInfo.size);
            this.data.put(dup);
            this.data.flip();
            this.info = new MediaCodec.BufferInfo();
            this.info.set(0, srcInfo.size, srcInfo.presentationTimeUs, srcInfo.flags);
        }
    }

    private final Activity activity;
    private final HeroStageView stageView;
    private final OverlayEffectsView overlayView;
    private final Callback callback;

    private final Object muxerLock = new Object();
    private final BlockingQueue<short[]> audioQueue = new LinkedBlockingQueue<>(512);
    private final List<PendingSample> pendingSamples = new ArrayList<>();

    private MediaCodec videoCodec;
    private Surface inputSurface;
    private MediaCodec audioCodec;
    private MediaMuxer muxer;

    private volatile boolean recording = false;
    private volatile boolean stopRequested = false;
    private int videoTrackIndex = -1;
    private int audioTrackIndex = -1;
    private boolean muxerStarted = false;
    private long startNanoTime = 0L;
    private long firstVideoPtsUs = -1L;
    private long lastVideoPtsUs = 0L;
    private File outputFile;
    private Thread videoThread;
    private Thread audioThread;

    public ScreenVideoRecorder(Activity activity, HeroStageView stageView, OverlayEffectsView overlayView, Callback callback) {
        this.activity = activity;
        this.stageView = stageView;
        this.overlayView = overlayView;
        this.callback = callback;
    }

    public boolean isRecording() {
        return recording;
    }

    public void pushAudioPcm(short[] samples, int length) {
        if (!recording || samples == null || length <= 0) return;
        audioQueue.offer(Arrays.copyOf(samples, length));
    }

    public synchronized boolean start() {
        if (recording) return false;
        File moviesDir = activity.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (moviesDir == null) moviesDir = new File(activity.getFilesDir(), "Movies");
        if (!moviesDir.exists() && !moviesDir.mkdirs()) {
            notifyError("Cannot create output directory");
            return false;
        }
        String ts = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        outputFile = new File(moviesDir, "TalkingHeros_" + ts + ".mp4");

        try {
            MediaFormat vFmt = MediaFormat.createVideoFormat(MediaFormat.MIMETYPE_VIDEO_AVC, VIDEO_W, VIDEO_H);
            vFmt.setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface);
            vFmt.setInteger(MediaFormat.KEY_BIT_RATE, VIDEO_BITRATE);
            vFmt.setInteger(MediaFormat.KEY_FRAME_RATE, VIDEO_FPS);
            vFmt.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 1);

            videoCodec = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_VIDEO_AVC);
            videoCodec.configure(vFmt, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
            inputSurface = videoCodec.createInputSurface();
            videoCodec.start();

            MediaFormat aFmt = MediaFormat.createAudioFormat(MediaFormat.MIMETYPE_AUDIO_AAC, AUDIO_SAMPLE_RATE, 1);
            aFmt.setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC);
            aFmt.setInteger(MediaFormat.KEY_BIT_RATE, AUDIO_BITRATE);
            aFmt.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 16384);

            audioCodec = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_AUDIO_AAC);
            audioCodec.configure(aFmt, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
            audioCodec.start();

            muxer = new MediaMuxer(outputFile.getAbsolutePath(), MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
        } catch (IOException | RuntimeException e) {
            Log.e(TAG, "Encoder startup failed", e);
            cleanup();
            notifyError("Video encoder unavailable on device");
            return false;
        }

        audioQueue.clear();
        synchronized (muxerLock) {
            pendingSamples.clear();
            videoTrackIndex = -1;
            audioTrackIndex = -1;
            muxerStarted = false;
            firstVideoPtsUs = -1L;
            lastVideoPtsUs = 0L;
        }
        stopRequested = false;
        recording = true;
        startNanoTime = System.nanoTime();

        videoThread = new Thread(this::videoLoop, "TH-VideoEnc");
        audioThread = new Thread(this::audioLoop, "TH-AudioEnc");
        videoThread.start();
        audioThread.start();
        return true;
    }

    public synchronized void stop() {
        if (!recording) return;
        stopRequested = true;
        recording = false;

        final Thread vt = videoThread;
        final Thread at = audioThread;
        final File target = outputFile;
        new Thread(() -> {
            try {
                if (vt != null) vt.join(4000L);
                if (at != null) at.join(4000L);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            boolean ok;
            synchronized (muxerLock) {
                ok = muxerStarted && target != null && target.exists() && target.length() > 4096L;
            }
            cleanup();
            if (ok) {
                if (callback != null) activity.runOnUiThread(() -> callback.onRecordingFinished(target));
            } else {
                if (target != null && target.exists()) target.delete();
                notifyError("Empty recording");
            }
        }, "TH-StopMuxer").start();
    }

    private void videoLoop() {
        MediaCodec.BufferInfo vInfo = new MediaCodec.BufferInfo();
        long framePeriodNs = 1_000_000_000L / VIDEO_FPS;
        long nextFrameNs = startNanoTime;

        try {
            while (!stopRequested) {
                long now = System.nanoTime();
                if (now < nextFrameNs) {
                    long sleepMs = (nextFrameNs - now) / 1_000_000L;
                    if (sleepMs > 0) {
                        try {
                            Thread.sleep(Math.min(sleepMs, 15L));
                        } catch (InterruptedException ignored) {
                            break;
                        }
                    }
                    continue;
                }
                nextFrameNs += framePeriodNs;
                if (nextFrameNs < now - framePeriodNs * 2) {
                    nextFrameNs = now + framePeriodNs;
                }

                Canvas c = inputSurface.lockCanvas(null);
                try {
                    stageView.drawStage(c, VIDEO_W, VIDEO_H);
                    if (overlayView != null) {
                        overlayView.drawForRecorder(c, VIDEO_W, VIDEO_H);
                    }
                } finally {
                    inputSurface.unlockCanvasAndPost(c);
                }
                drainCodec(videoCodec, vInfo, true);
            }
            videoCodec.signalEndOfInputStream();
            drainCodecUntilEos(videoCodec, vInfo, true);
        } catch (Throwable t) {
            Log.e(TAG, "videoLoop failed", t);
        }
    }

    private void audioLoop() {
        MediaCodec.BufferInfo aInfo = new MediaCodec.BufferInfo();
        short[] silence = new short[1024];
        long samplesWritten = 0L;
        boolean eosSent = false;

        try {
            while (!eosSent) {
                short[] chunk = null;
                boolean flushingStop = stopRequested;
                if (!flushingStop) {
                    chunk = audioQueue.poll(15, TimeUnit.MILLISECONDS);
                    if (chunk == null) {
                        long elapsedUs = (System.nanoTime() - startNanoTime) / 1000L;
                        long encodedUs = (samplesWritten * 1_000_000L) / AUDIO_SAMPLE_RATE;
                        if (encodedUs + 25_000L < elapsedUs) {
                            chunk = silence;
                        }
                    }
                } else {
                    chunk = audioQueue.poll();
                }

                if (chunk != null) {
                    int inIdx = audioCodec.dequeueInputBuffer(DRAIN_TIMEOUT_US);
                    if (inIdx >= 0) {
                        ByteBuffer ib = audioCodec.getInputBuffer(inIdx);
                        if (ib != null) {
                            ib.clear();
                            int maxSamples = ib.remaining() / 2;
                            int n = Math.min(chunk.length, maxSamples);
                            for (int i = 0; i < n; i++) {
                                ib.putShort(chunk[i]);
                            }
                            long ptsUs = (samplesWritten * 1_000_000L) / AUDIO_SAMPLE_RATE;
                            samplesWritten += n;
                            audioCodec.queueInputBuffer(inIdx, 0, n * 2, ptsUs, 0);
                        }
                    }
                } else if (flushingStop) {
                    int inIdx = audioCodec.dequeueInputBuffer(DRAIN_TIMEOUT_US);
                    if (inIdx >= 0) {
                        long ptsUs = (samplesWritten * 1_000_000L) / AUDIO_SAMPLE_RATE;
                        audioCodec.queueInputBuffer(inIdx, 0, 0, ptsUs, MediaCodec.BUFFER_FLAG_END_OF_STREAM);
                        eosSent = true;
                    }
                }
                drainCodec(audioCodec, aInfo, false);
            }
            drainCodecUntilEos(audioCodec, aInfo, false);
        } catch (Throwable t) {
            Log.e(TAG, "audioLoop failed", t);
        }
    }

    private void drainCodec(MediaCodec codec, MediaCodec.BufferInfo info, boolean isVideo) {
        while (true) {
            int outIdx = codec.dequeueOutputBuffer(info, 0);
            if (outIdx == MediaCodec.INFO_TRY_AGAIN_LATER) {
                break;
            } else if (outIdx == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                registerTrack(codec.getOutputFormat(), isVideo);
            } else if (outIdx >= 0) {
                writeOutputBuffer(codec, outIdx, info, isVideo);
            }
        }
    }

    private void drainCodecUntilEos(MediaCodec codec, MediaCodec.BufferInfo info, boolean isVideo) {
        long deadline = System.currentTimeMillis() + 2500L;
        while (System.currentTimeMillis() < deadline) {
            int outIdx = codec.dequeueOutputBuffer(info, DRAIN_TIMEOUT_US);
            if (outIdx == MediaCodec.INFO_TRY_AGAIN_LATER) {
                continue;
            } else if (outIdx == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                registerTrack(codec.getOutputFormat(), isVideo);
            } else if (outIdx >= 0) {
                boolean eos = (info.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0;
                writeOutputBuffer(codec, outIdx, info, isVideo);
                if (eos) break;
            }
        }
    }

    private long normalizePtsLocked(boolean isVideo, long rawPtsUs) {
        if (!isVideo) return Math.max(0L, rawPtsUs);
        if (firstVideoPtsUs < 0L) {
            firstVideoPtsUs = rawPtsUs;
        }
        long norm = Math.max(lastVideoPtsUs, rawPtsUs - firstVideoPtsUs);
        lastVideoPtsUs = norm;
        return norm;
    }

    private void writeOutputBuffer(MediaCodec codec, int outIdx, MediaCodec.BufferInfo info, boolean isVideo) {
        try {
            ByteBuffer ob = codec.getOutputBuffer(outIdx);
            if (ob != null && info.size > 0 && (info.flags & MediaCodec.BUFFER_FLAG_CODEC_CONFIG) == 0) {
                synchronized (muxerLock) {
                    if (muxerStarted) {
                        int tid = isVideo ? videoTrackIndex : audioTrackIndex;
                        MediaCodec.BufferInfo normInfo = new MediaCodec.BufferInfo();
                        normInfo.set(info.offset, info.size, normalizePtsLocked(isVideo, info.presentationTimeUs), info.flags);
                        ob.position(info.offset);
                        ob.limit(info.offset + info.size);
                        muxer.writeSampleData(tid, ob, normInfo);
                    } else if (pendingSamples.size() < 240) {
                        pendingSamples.add(new PendingSample(isVideo, ob, info));
                    }
                }
            }
        } finally {
            codec.releaseOutputBuffer(outIdx, false);
        }
    }

    private void registerTrack(MediaFormat fmt, boolean isVideo) {
        synchronized (muxerLock) {
            if (muxer == null || muxerStarted) return;
            if (isVideo && videoTrackIndex < 0) {
                videoTrackIndex = muxer.addTrack(fmt);
            } else if (!isVideo && audioTrackIndex < 0) {
                audioTrackIndex = muxer.addTrack(fmt);
            }
            if (videoTrackIndex >= 0 && audioTrackIndex >= 0) {
                muxer.start();
                muxerStarted = true;
                for (PendingSample ps : pendingSamples) {
                    int tid = ps.isVideo ? videoTrackIndex : audioTrackIndex;
                    ps.info.presentationTimeUs = normalizePtsLocked(ps.isVideo, ps.info.presentationTimeUs);
                    muxer.writeSampleData(tid, ps.data, ps.info);
                }
                pendingSamples.clear();
            }
        }
    }

    private synchronized void cleanup() {
        try { if (videoCodec != null) { videoCodec.stop(); videoCodec.release(); } } catch (Exception ignored) {}
        try { if (inputSurface != null) { inputSurface.release(); } } catch (Exception ignored) {}
        try { if (audioCodec != null) { audioCodec.stop(); audioCodec.release(); } } catch (Exception ignored) {}
        synchronized (muxerLock) {
            try { if (muxer != null) { if (muxerStarted) muxer.stop(); muxer.release(); } } catch (Exception ignored) {}
            muxer = null;
            muxerStarted = false;
            pendingSamples.clear();
        }
        videoCodec = null;
        inputSurface = null;
        audioCodec = null;
    }

    private void notifyError(String msg) {
        if (callback != null) {
            activity.runOnUiThread(() -> callback.onRecordingFailed(msg));
        }
    }
}
