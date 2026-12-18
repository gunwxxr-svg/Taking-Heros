package com.bee7.sdk.adunit.exoplayer;

import android.content.Context;
import android.os.Handler;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.google.android.bee7.repackaged.exoplayer.MediaCodecAudioTrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.MediaCodecUtil;
import com.google.android.bee7.repackaged.exoplayer.MediaCodecVideoTrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.TrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.audio.AudioCapabilities;
import com.google.android.bee7.repackaged.exoplayer.chunk.VideoFormatSelectorUtil;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsChunkSource;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMasterPlaylist;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsPlaylist;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsPlaylistParser;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsSampleSource;
import com.google.android.bee7.repackaged.exoplayer.metadata.Id3Parser;
import com.google.android.bee7.repackaged.exoplayer.metadata.MetadataTrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.upstream.DataSource;
import com.google.android.bee7.repackaged.exoplayer.upstream.DefaultBandwidthMeter;
import com.google.android.bee7.repackaged.exoplayer.upstream.DefaultUriDataSource;
import com.google.android.bee7.repackaged.exoplayer.util.ManifestFetcher;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class HlsRendererBuilder implements DemoPlayer.RendererBuilder, ManifestFetcher.ManifestCallback<HlsPlaylist> {
    private static final int REQUESTED_BUFFER_SIZE = 18874368;
    private final AudioCapabilities audioCapabilities;
    private DemoPlayer.RendererBuilderCallback callback;
    private final Context context;
    private DemoPlayer player;
    private final String url;
    private final String userAgent;
    private final GameWallConfiguration.VideoPrequalGlobalConfig videoPrequalGlobalConfig;

    public HlsRendererBuilder(Context context, String userAgent, String url, AudioCapabilities audioCapabilities, GameWallConfiguration.VideoPrequalGlobalConfig videoPrequalGlobalConfig) {
        this.context = context;
        this.userAgent = userAgent;
        this.url = url;
        this.audioCapabilities = audioCapabilities;
        this.videoPrequalGlobalConfig = videoPrequalGlobalConfig;
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.RendererBuilder
    public void buildRenderers(DemoPlayer player, DemoPlayer.RendererBuilderCallback callback) {
        this.player = player;
        this.callback = callback;
        HlsPlaylistParser parser = new HlsPlaylistParser();
        ManifestFetcher<HlsPlaylist> playlistFetcher = new ManifestFetcher<>(this.url, new DefaultUriDataSource(this.context, this.userAgent), parser);
        playlistFetcher.singleLoad(player.getMainHandler().getLooper(), this);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.util.ManifestFetcher.ManifestCallback
    public void onSingleManifestError(IOException e) {
        this.callback.onRenderersError(e);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.util.ManifestFetcher.ManifestCallback
    public void onSingleManifest(HlsPlaylist manifest) {
        Handler mainHandler = this.player.getMainHandler();
        DefaultBandwidthMeter bandwidthMeter = new DefaultBandwidthMeter();
        int[] variantIndices = null;
        if (manifest instanceof HlsMasterPlaylist) {
            HlsMasterPlaylist masterPlaylist = (HlsMasterPlaylist) manifest;
            try {
                variantIndices = VideoFormatSelectorUtil.selectVideoFormatsForDefaultDisplay(this.context, masterPlaylist.variants, null, false);
            } catch (MediaCodecUtil.DecoderQueryException e) {
                this.callback.onRenderersError(e);
                return;
            }
        }
        DataSource dataSource = new DefaultUriDataSource(this.context, bandwidthMeter, this.userAgent);
        HlsChunkSource chunkSource = new HlsChunkSource(dataSource, this.url, manifest, bandwidthMeter, variantIndices, 1, this.audioCapabilities, this.videoPrequalGlobalConfig);
        HlsSampleSource sampleSource = new HlsSampleSource(chunkSource, true, 3, REQUESTED_BUFFER_SIZE, this.videoPrequalGlobalConfig.getTargetBufferDurationMillis(), mainHandler, this.player, 0);
        MediaCodecVideoTrackRenderer videoRenderer = new MediaCodecVideoTrackRenderer(sampleSource, 1, 2000L, mainHandler, this.player, 50);
        MediaCodecAudioTrackRenderer audioRenderer = new MediaCodecAudioTrackRenderer(sampleSource);
        MetadataTrackRenderer<Map<String, Object>> id3Renderer = new MetadataTrackRenderer<>(sampleSource, new Id3Parser(), this.player.getId3MetadataRenderer(), mainHandler.getLooper());
        TrackRenderer[] renderers = new TrackRenderer[5];
        renderers[0] = videoRenderer;
        renderers[1] = audioRenderer;
        renderers[3] = id3Renderer;
        this.callback.onRenderers((String[][]) null, null, renderers);
    }
}
