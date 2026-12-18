package com.bee7.sdk.adunit.exoplayer;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.google.android.bee7.repackaged.exoplayer.DummyTrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.ExoPlaybackException;
import com.google.android.bee7.repackaged.exoplayer.ExoPlayer;
import com.google.android.bee7.repackaged.exoplayer.MediaCodecAudioTrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.MediaCodecTrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.MediaCodecVideoTrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.TrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.audio.AudioTrack;
import com.google.android.bee7.repackaged.exoplayer.chunk.ChunkSampleSource;
import com.google.android.bee7.repackaged.exoplayer.chunk.Format;
import com.google.android.bee7.repackaged.exoplayer.chunk.MultiTrackChunkSource;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsSampleSource;
import com.google.android.bee7.repackaged.exoplayer.metadata.MetadataTrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.upstream.BandwidthMeter;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class DemoPlayer implements ExoPlayer.Listener, ChunkSampleSource.EventListener, HlsSampleSource.EventListener, BandwidthMeter.EventListener, MediaCodecVideoTrackRenderer.EventListener, MediaCodecAudioTrackRenderer.EventListener {
    public static final int DISABLED_TRACK = -1;
    public static final int PRIMARY_TRACK = 0;
    private static final int RENDERER_BUILDING_STATE_BUILDING = 2;
    private static final int RENDERER_BUILDING_STATE_BUILT = 3;
    private static final int RENDERER_BUILDING_STATE_IDLE = 1;
    public static final int RENDERER_COUNT = 5;
    public static final int STATE_BUFFERING = 3;
    public static final int STATE_ENDED = 5;
    public static final int STATE_IDLE = 1;
    public static final int STATE_PREPARING = 2;
    public static final int STATE_READY = 4;
    public static final int TYPE_AUDIO = 1;
    public static final int TYPE_DEBUG = 4;
    public static final int TYPE_TEXT = 2;
    public static final int TYPE_TIMED_METADATA = 3;
    public static final int TYPE_VIDEO = 0;
    private boolean audioMute;
    private TrackRenderer audioRenderer;
    private boolean backgrounded;
    private InternalRendererBuilderCallback builderCallback;
    private Id3MetadataListener id3MetadataListener;
    private InfoListener infoListener;
    private InternalErrorListener internalErrorListener;
    private boolean lastReportedPlayWhenReady;
    private int lastReportedPlaybackState;
    private final CopyOnWriteArrayList<Listener> listeners;
    private final Handler mainHandler;
    private MultiTrackChunkSource[] multiTrackSources;
    private final ExoPlayer player;
    private final RendererBuilder rendererBuilder;
    private int rendererBuildingState;
    private int[] selectedTracks;
    private Surface surface;
    private TextListener textListener;
    private String[][] trackNames;
    private Format videoFormat;
    private TrackRenderer videoRenderer;
    private int videoTrackToRestore;

    /* JADX INFO: loaded from: classes2.dex */
    public interface Id3MetadataListener {
        void onId3Metadata(Map<String, Object> map);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface InfoListener {
        void onAudioFormatEnabled(Format format, int i, int i2);

        void onBandwidthSample(int i, long j, long j2);

        void onDecoderInitialized(String str, long j, long j2);

        void onDroppedFrames(int i, long j);

        void onLoadCompleted(int i, long j, int i2, int i3, Format format, int i4, int i5, long j2, long j3);

        void onLoadStarted(int i, long j, int i2, int i3, Format format, int i4, int i5);

        void onVideoFormatEnabled(Format format, int i, int i2);
    }

    public interface InternalErrorListener {
        void onAudioTrackInitializationError(AudioTrack.InitializationException initializationException);

        void onAudioTrackWriteError(AudioTrack.WriteException writeException);

        void onCryptoError(MediaCodec.CryptoException cryptoException);

        void onDecoderInitializationError(MediaCodecTrackRenderer.DecoderInitializationException decoderInitializationException);

        void onDrmSessionManagerError(Exception exc);

        void onLoadError(int i, IOException iOException);

        void onRendererInitializationError(Exception exc);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface Listener {
        void onError(Exception exc);

        void onStateChanged(boolean z, int i);

        void onVideoSizeChanged(int i, int i2, float f);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface RendererBuilder {
        void buildRenderers(DemoPlayer demoPlayer, RendererBuilderCallback rendererBuilderCallback);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface RendererBuilderCallback {
        void onRenderers(String[][] strArr, MultiTrackChunkSource[] multiTrackChunkSourceArr, TrackRenderer[] trackRendererArr);

        void onRenderersError(Exception exc);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface TextListener {
        void onText(String str);
    }

    public DemoPlayer(RendererBuilder rendererBuilder, GameWallConfiguration.VideoPrequalGlobalConfig videoPrequalGlobalConfig, boolean audioMute) {
        this.rendererBuilder = rendererBuilder;
        this.audioMute = audioMute;
        this.player = ExoPlayer.Factory.newInstance(5, videoPrequalGlobalConfig.getMinBufferMillis(), videoPrequalGlobalConfig.getMinRebufferMillis());
        this.player.addListener(this);
        this.mainHandler = new Handler();
        this.listeners = new CopyOnWriteArrayList<>();
        this.lastReportedPlaybackState = 1;
        this.rendererBuildingState = 1;
        this.selectedTracks = new int[5];
        this.selectedTracks[2] = -1;
    }

    public void addListener(Listener listener) {
        this.listeners.add(listener);
    }

    public void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public void setInternalErrorListener(InternalErrorListener listener) {
        this.internalErrorListener = listener;
    }

    public void setInfoListener(InfoListener listener) {
        this.infoListener = listener;
    }

    public void setTextListener(TextListener listener) {
        this.textListener = listener;
    }

    public void setMetadataListener(Id3MetadataListener listener) {
        this.id3MetadataListener = listener;
    }

    public void setSurface(Surface surface) {
        this.surface = surface;
        pushSurface(false);
    }

    public Surface getSurface() {
        return this.surface;
    }

    public void blockingClearSurface() {
        this.surface = null;
        pushSurface(true);
    }

    public String[] getTracks(int type) {
        if (this.trackNames == null) {
            return null;
        }
        return this.trackNames[type];
    }

    public int getSelectedTrackIndex(int type) {
        return this.selectedTracks[type];
    }

    public void selectTrack(int type, int index) {
        if (this.selectedTracks[type] != index) {
            this.selectedTracks[type] = index;
            pushTrackSelection(type, true);
            if (type == 2 && index == -1 && this.textListener != null) {
                this.textListener.onText(null);
            }
        }
    }

    public Format getVideoFormat() {
        return this.videoFormat;
    }

    public void setBackgrounded(boolean backgrounded) {
        if (this.backgrounded != backgrounded) {
            this.backgrounded = backgrounded;
            if (backgrounded) {
                this.videoTrackToRestore = getSelectedTrackIndex(0);
                selectTrack(0, -1);
                blockingClearSurface();
                return;
            }
            selectTrack(0, this.videoTrackToRestore);
        }
    }

    public void prepare() {
        if (this.rendererBuildingState == 3) {
            this.player.stop();
        }
        if (this.builderCallback != null) {
            this.builderCallback.cancel();
        }
        this.rendererBuildingState = 2;
        maybeReportPlayerState();
        this.videoFormat = null;
        this.builderCallback = new InternalRendererBuilderCallback();
        this.rendererBuilder.buildRenderers(this, this.builderCallback);
    }

    void onRenderers(String[][] trackNames, MultiTrackChunkSource[] multiTrackSources, TrackRenderer[] renderers) {
        this.builderCallback = null;
        if (trackNames == null) {
            trackNames = new String[5][];
        }
        if (multiTrackSources == null) {
            multiTrackSources = new MultiTrackChunkSource[5];
        }
        for (int i = 0; i < 5; i++) {
            if (renderers[i] == null) {
                renderers[i] = new DummyTrackRenderer();
            } else if (trackNames[i] == null) {
                int trackCount = multiTrackSources[i] == null ? 1 : multiTrackSources[i].getTrackCount();
                trackNames[i] = new String[trackCount];
            }
        }
        this.videoRenderer = renderers[0];
        this.audioRenderer = renderers[1];
        setMute(this.audioMute);
        this.trackNames = trackNames;
        this.multiTrackSources = multiTrackSources;
        this.rendererBuildingState = 3;
        pushSurface(false);
        pushTrackSelection(0, true);
        pushTrackSelection(1, true);
        pushTrackSelection(2, true);
        this.player.prepare(renderers);
    }

    void onRenderersError(Exception e) {
        this.builderCallback = null;
        if (this.internalErrorListener != null) {
            this.internalErrorListener.onRendererInitializationError(e);
        }
        for (Listener listener : this.listeners) {
            listener.onError(e);
        }
        this.rendererBuildingState = 1;
        maybeReportPlayerState();
    }

    public void setPlayWhenReady(boolean playWhenReady) {
        this.player.setPlayWhenReady(playWhenReady);
    }

    public void seekTo(long positionMs) {
        this.player.seekTo(positionMs);
    }

    public void release() {
        if (this.builderCallback != null) {
            this.builderCallback.cancel();
            this.builderCallback = null;
        }
        this.rendererBuildingState = 1;
        if (this.surface != null && Build.VERSION.SDK_INT >= 14) {
            this.surface.release();
        }
        this.surface = null;
        this.player.release();
    }

    public int getPlaybackState() {
        if (this.rendererBuildingState == 2) {
            return 2;
        }
        int playbackState = this.player.getPlaybackState();
        if (this.rendererBuildingState == 3 && this.rendererBuildingState == 1) {
            return 2;
        }
        return playbackState;
    }

    public long getCurrentPosition() {
        return this.player.getCurrentPosition();
    }

    public long getDuration() {
        return this.player.getDuration();
    }

    public int getBufferedPercentage() {
        return this.player.getBufferedPercentage();
    }

    public boolean getPlayWhenReady() {
        return this.player.getPlayWhenReady();
    }

    Looper getPlaybackLooper() {
        return this.player.getPlaybackLooper();
    }

    Handler getMainHandler() {
        return this.mainHandler;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer.Listener
    public void onPlayerStateChanged(boolean playWhenReady, int state) {
        maybeReportPlayerState();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer.Listener
    public void onPlayerError(ExoPlaybackException exception) {
        this.rendererBuildingState = 1;
        for (Listener listener : this.listeners) {
            listener.onError(exception);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.MediaCodecVideoTrackRenderer.EventListener
    public void onVideoSizeChanged(int width, int height, float pixelWidthHeightRatio) {
        for (Listener listener : this.listeners) {
            listener.onVideoSizeChanged(width, height, pixelWidthHeightRatio);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.MediaCodecVideoTrackRenderer.EventListener
    public void onDroppedFrames(int count, long elapsed) {
        if (this.infoListener != null) {
            this.infoListener.onDroppedFrames(count, elapsed);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.BandwidthMeter.EventListener
    public void onBandwidthSample(int elapsedMs, long bytes, long bitrateEstimate) {
        if (this.infoListener != null) {
            this.infoListener.onBandwidthSample(elapsedMs, bytes, bitrateEstimate);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onDownstreamFormatChanged(int sourceId, Format format, int trigger, int mediaTimeMs) {
        if (this.infoListener != null) {
            if (sourceId == 0) {
                this.videoFormat = format;
                this.infoListener.onVideoFormatEnabled(format, trigger, mediaTimeMs);
            } else if (sourceId == 1) {
                this.infoListener.onAudioFormatEnabled(format, trigger, mediaTimeMs);
            }
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.MediaCodecTrackRenderer.EventListener
    public void onDecoderInitializationError(MediaCodecTrackRenderer.DecoderInitializationException e) {
        if (this.internalErrorListener != null) {
            this.internalErrorListener.onDecoderInitializationError(e);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.MediaCodecAudioTrackRenderer.EventListener
    public void onAudioTrackInitializationError(AudioTrack.InitializationException e) {
        if (this.internalErrorListener != null) {
            this.internalErrorListener.onAudioTrackInitializationError(e);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.MediaCodecAudioTrackRenderer.EventListener
    public void onAudioTrackWriteError(AudioTrack.WriteException e) {
        if (this.internalErrorListener != null) {
            this.internalErrorListener.onAudioTrackWriteError(e);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.MediaCodecTrackRenderer.EventListener
    public void onCryptoError(MediaCodec.CryptoException e) {
        if (this.internalErrorListener != null) {
            this.internalErrorListener.onCryptoError(e);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.MediaCodecTrackRenderer.EventListener
    public void onDecoderInitialized(String decoderName, long elapsedRealtimeMs, long initializationDurationMs) {
        if (this.infoListener != null) {
            this.infoListener.onDecoderInitialized(decoderName, elapsedRealtimeMs, initializationDurationMs);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onLoadError(int sourceId, IOException e) {
        if (this.internalErrorListener != null) {
            this.internalErrorListener.onLoadError(sourceId, e);
        }
    }

    MetadataTrackRenderer.MetadataRenderer<Map<String, Object>> getId3MetadataRenderer() {
        return new MetadataTrackRenderer.MetadataRenderer<Map<String, Object>>() { // from class: com.bee7.sdk.adunit.exoplayer.DemoPlayer.1
            @Override // com.google.android.bee7.repackaged.exoplayer.metadata.MetadataTrackRenderer.MetadataRenderer
            public void onMetadata(Map<String, Object> metadata) {
                if (DemoPlayer.this.id3MetadataListener != null) {
                    DemoPlayer.this.id3MetadataListener.onId3Metadata(metadata);
                }
            }
        };
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer.Listener
    public void onPlayWhenReadyCommitted() {
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.MediaCodecVideoTrackRenderer.EventListener
    public void onDrawnToSurface(Surface surface) {
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onLoadStarted(int sourceId, long length, int type, int trigger, Format format, int mediaStartTimeMs, int mediaEndTimeMs) {
        if (this.infoListener != null) {
            this.infoListener.onLoadStarted(sourceId, length, type, trigger, format, mediaStartTimeMs, mediaEndTimeMs);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onLoadCompleted(int sourceId, long bytesLoaded, int type, int trigger, Format format, int mediaStartTimeMs, int mediaEndTimeMs, long elapsedRealtimeMs, long loadDurationMs) {
        if (this.infoListener != null) {
            this.infoListener.onLoadCompleted(sourceId, bytesLoaded, type, trigger, format, mediaStartTimeMs, mediaEndTimeMs, elapsedRealtimeMs, loadDurationMs);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onLoadCanceled(int sourceId, long bytesLoaded) {
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onUpstreamDiscarded(int sourceId, int mediaStartTimeMs, int mediaEndTimeMs) {
    }

    private void maybeReportPlayerState() {
        boolean playWhenReady = this.player.getPlayWhenReady();
        int playbackState = getPlaybackState();
        if (this.lastReportedPlayWhenReady != playWhenReady || this.lastReportedPlaybackState != playbackState) {
            for (Listener listener : this.listeners) {
                listener.onStateChanged(playWhenReady, playbackState);
            }
            this.lastReportedPlayWhenReady = playWhenReady;
            this.lastReportedPlaybackState = playbackState;
        }
    }

    private void pushSurface(boolean blockForSurfacePush) {
        if (this.rendererBuildingState == 3) {
            if (blockForSurfacePush) {
                this.player.blockingSendMessage(this.videoRenderer, 1, this.surface);
            } else {
                this.player.sendMessage(this.videoRenderer, 1, this.surface);
            }
        }
    }

    private void pushTrackSelection(int type, boolean allowRendererEnable) {
        if (this.rendererBuildingState == 3) {
            int trackIndex = this.selectedTracks[type];
            if (trackIndex == -1) {
                this.player.setRendererEnabled(type, false);
                return;
            }
            if (this.multiTrackSources[type] == null) {
                this.player.setRendererEnabled(type, allowRendererEnable);
                return;
            }
            boolean playWhenReady = this.player.getPlayWhenReady();
            this.player.setPlayWhenReady(false);
            this.player.setRendererEnabled(type, false);
            this.player.sendMessage(this.multiTrackSources[type], 1, Integer.valueOf(trackIndex));
            this.player.setRendererEnabled(type, allowRendererEnable);
            this.player.setPlayWhenReady(playWhenReady);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class InternalRendererBuilderCallback implements RendererBuilderCallback {
        private boolean canceled;

        private InternalRendererBuilderCallback() {
        }

        public void cancel() {
            this.canceled = true;
        }

        @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.RendererBuilderCallback
        public void onRenderers(String[][] trackNames, MultiTrackChunkSource[] multiTrackSources, TrackRenderer[] renderers) {
            if (!this.canceled) {
                DemoPlayer.this.onRenderers(trackNames, multiTrackSources, renderers);
            }
        }

        @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.RendererBuilderCallback
        public void onRenderersError(Exception e) {
            if (!this.canceled) {
                DemoPlayer.this.onRenderersError(e);
            }
        }
    }

    public void setMute(boolean toMute) {
        if (this.audioRenderer != null) {
            if (toMute) {
                this.player.sendMessage(this.audioRenderer, 1, Float.valueOf(0.0f));
            } else {
                this.player.sendMessage(this.audioRenderer, 1, Float.valueOf(1.0f));
            }
        }
    }
}
