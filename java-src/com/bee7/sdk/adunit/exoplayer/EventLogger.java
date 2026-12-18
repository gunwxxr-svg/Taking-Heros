package com.bee7.sdk.adunit.exoplayer;

import android.media.MediaCodec;
import android.os.SystemClock;
import com.google.android.bee7.repackaged.exoplayer.MediaCodecTrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.audio.AudioTrack;
import com.google.android.bee7.repackaged.exoplayer.chunk.Format;
import com.google.android.bee7.repackaged.exoplayer.util.VerboseLogUtil;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class EventLogger implements DemoPlayer.Listener, DemoPlayer.InfoListener, DemoPlayer.InternalErrorListener {
    private static final String TAG = "EventLogger";
    private static final NumberFormat TIME_FORMAT = null;
    private long[] loadStartTimeMs = new long[5];
    private long sessionStartTimeMs;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/exoplayer/EventLogger;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/adunit/exoplayer/EventLogger;-><clinit>()V");
            safedk_EventLogger_clinit_f6cd8ff8fc6cd8ce45857cdf369a4964();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/exoplayer/EventLogger;-><clinit>()V");
        }
    }

    static void safedk_EventLogger_clinit_f6cd8ff8fc6cd8ce45857cdf369a4964() {
        TIME_FORMAT = NumberFormat.getInstance(Locale.US);
        TIME_FORMAT.setMinimumFractionDigits(2);
        TIME_FORMAT.setMaximumFractionDigits(2);
    }

    public void startSession() {
        this.sessionStartTimeMs = SystemClock.elapsedRealtime();
        com.bee7.sdk.common.util.Logger.debug(TAG, "start [0]", new Object[0]);
    }

    public void endSession() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "end [" + getSessionTimeString() + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.Listener
    public void onStateChanged(boolean playWhenReady, int state) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "state [" + getSessionTimeString() + ", " + playWhenReady + ", " + getStateString(state) + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.Listener
    public void onError(Exception e) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "playerFailed [" + getSessionTimeString() + Constants.RequestParameters.RIGHT_BRACKETS, e);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.Listener
    public void onVideoSizeChanged(int width, int height, float pixelWidthHeightRatio) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "videoSizeChanged [" + width + ", " + height + ", " + pixelWidthHeightRatio + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InfoListener
    public void onBandwidthSample(int elapsedMs, long bytes, long bitrateEstimate) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "bandwidth [" + getSessionTimeString() + ", " + bytes + ", " + getTimeString(elapsedMs) + ", " + bitrateEstimate + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InfoListener
    public void onDroppedFrames(int count, long elapsed) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "droppedFrames [" + getSessionTimeString() + ", " + count + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InfoListener
    public void onLoadStarted(int sourceId, long length, int type, int trigger, Format format, int mediaStartTimeMs, int mediaEndTimeMs) {
        this.loadStartTimeMs[sourceId] = SystemClock.elapsedRealtime();
        if (VerboseLogUtil.isTagEnabled(TAG)) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "loadStart [" + getSessionTimeString() + ", " + sourceId + ", " + type + ", " + mediaStartTimeMs + ", " + mediaEndTimeMs + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
        }
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InfoListener
    public void onLoadCompleted(int sourceId, long bytesLoaded, int type, int trigger, Format format, int mediaStartTimeMs, int mediaEndTimeMs, long elapsedRealtimeMs, long loadDurationMs) {
        if (VerboseLogUtil.isTagEnabled(TAG)) {
            long downloadTime = SystemClock.elapsedRealtime() - this.loadStartTimeMs[sourceId];
            com.bee7.sdk.common.util.Logger.debug(TAG, "loadEnd [" + getSessionTimeString() + ", " + sourceId + ", " + downloadTime + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
        }
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InfoListener
    public void onVideoFormatEnabled(Format format, int trigger, int mediaTimeMs) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "videoFormat [" + getSessionTimeString() + ", " + format.id + ", " + Integer.toString(trigger) + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InfoListener
    public void onAudioFormatEnabled(Format format, int trigger, int mediaTimeMs) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "audioFormat [" + getSessionTimeString() + ", " + format.id + ", " + Integer.toString(trigger) + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InternalErrorListener
    public void onLoadError(int sourceId, IOException e) {
        printInternalError("loadError", e);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InternalErrorListener
    public void onRendererInitializationError(Exception e) {
        printInternalError("rendererInitError", e);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InternalErrorListener
    public void onDrmSessionManagerError(Exception e) {
        printInternalError("drmSessionManagerError", e);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InternalErrorListener
    public void onDecoderInitializationError(MediaCodecTrackRenderer.DecoderInitializationException e) {
        printInternalError("decoderInitializationError", e);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InternalErrorListener
    public void onAudioTrackInitializationError(AudioTrack.InitializationException e) {
        printInternalError("audioTrackInitializationError", e);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InternalErrorListener
    public void onAudioTrackWriteError(AudioTrack.WriteException e) {
        printInternalError("audioTrackWriteError", e);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InternalErrorListener
    public void onCryptoError(MediaCodec.CryptoException e) {
        printInternalError("cryptoError", e);
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.InfoListener
    public void onDecoderInitialized(String decoderName, long elapsedRealtimeMs, long initializationDurationMs) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "decoderInitialized [" + getSessionTimeString() + Constants.RequestParameters.RIGHT_BRACKETS, new Object[0]);
    }

    private void printInternalError(String type, Exception e) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "internalError [" + getSessionTimeString() + ", " + type + Constants.RequestParameters.RIGHT_BRACKETS, e);
    }

    private String getStateString(int state) {
        switch (state) {
            case 1:
                return "I";
            case 2:
                return "P";
            case 3:
                return "B";
            case 4:
                return "R";
            case 5:
                return "E";
            default:
                return "?";
        }
    }

    private String getSessionTimeString() {
        return getTimeString(SystemClock.elapsedRealtime() - this.sessionStartTimeMs);
    }

    private String getTimeString(long timeMs) {
        return TIME_FORMAT.format(timeMs / 1000.0f);
    }
}
