package com.google.android.bee7.repackaged.exoplayer.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.audio.AudioCapabilities;
import com.google.android.bee7.repackaged.exoplayer.chunk.BaseChunkSampleSourceEventListener;
import com.google.android.bee7.repackaged.exoplayer.chunk.Chunk;
import com.google.android.bee7.repackaged.exoplayer.chunk.DataChunk;
import com.google.android.bee7.repackaged.exoplayer.chunk.Format;
import com.google.android.bee7.repackaged.exoplayer.extractor.Extractor;
import com.google.android.bee7.repackaged.exoplayer.extractor.ts.AdtsExtractor;
import com.google.android.bee7.repackaged.exoplayer.extractor.ts.TsExtractor;
import com.google.android.bee7.repackaged.exoplayer.upstream.BandwidthMeter;
import com.google.android.bee7.repackaged.exoplayer.upstream.DataSource;
import com.google.android.bee7.repackaged.exoplayer.upstream.DataSpec;
import com.google.android.bee7.repackaged.exoplayer.upstream.HttpDataSource;
import com.google.android.bee7.repackaged.exoplayer.util.Assertions;
import com.google.android.bee7.repackaged.exoplayer.util.UriUtil;
import com.google.android.bee7.repackaged.exoplayer.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class HlsChunkSource {
    private static final String AAC_FILE_EXTENSION = ".aac";
    public static final int ADAPTIVE_MODE_ABRUPT = 3;
    public static final int ADAPTIVE_MODE_NONE = 0;
    public static final int ADAPTIVE_MODE_SPLICE = 1;
    private static final float BANDWIDTH_FRACTION = 0.8f;
    public static final long DEFAULT_PLAYLIST_BLACKLIST_MS = 60000;
    private static final String TAG = "HlsChunkSource";
    private final int adaptiveMode;
    private final AudioCapabilities audioCapabilities;
    private final BandwidthMeter bandwidthMeter;
    private final String baseUri;
    private final DataSource dataSource;
    long durationUs;
    private final Format[] enabledFormats;
    private int formatIndex;
    final long[] lastMediaPlaylistLoadTimesMs;
    boolean live;
    private final long maxBufferDurationToSwitchDownUs;
    private final int maxHeight;
    private final int maxWidth;
    final long[] mediaPlaylistBlacklistTimesMs;
    final HlsMediaPlaylist[] mediaPlaylists;
    private final long minBufferDurationToSwitchUpUs;
    private final HlsPlaylistParser playlistParser;
    byte[] scratchSpace;
    private final List<Variant> variants;

    public interface EventListener extends BaseChunkSampleSourceEventListener {
    }

    public static int safedk_GameWallConfiguration$VideoPrequalGlobalConfig_getMaxBufferToSwitchDownMillis_ac3af5716637ea49bfb6bc95c9ee781b(GameWallConfiguration.VideoPrequalGlobalConfig p0) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/sdk/publisher/GameWallConfiguration$VideoPrequalGlobalConfig;->getMaxBufferToSwitchDownMillis()I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/GameWallConfiguration$VideoPrequalGlobalConfig;->getMaxBufferToSwitchDownMillis()I");
        int maxBufferToSwitchDownMillis = p0.getMaxBufferToSwitchDownMillis();
        startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/GameWallConfiguration$VideoPrequalGlobalConfig;->getMaxBufferToSwitchDownMillis()I");
        return maxBufferToSwitchDownMillis;
    }

    public static int safedk_GameWallConfiguration$VideoPrequalGlobalConfig_getMinBufferToSwitchUpMillis_051aa1da203dfc95176582aa8ef3e969(GameWallConfiguration.VideoPrequalGlobalConfig p0) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/sdk/publisher/GameWallConfiguration$VideoPrequalGlobalConfig;->getMinBufferToSwitchUpMillis()I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/GameWallConfiguration$VideoPrequalGlobalConfig;->getMinBufferToSwitchUpMillis()I");
        int minBufferToSwitchUpMillis = p0.getMinBufferToSwitchUpMillis();
        startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/GameWallConfiguration$VideoPrequalGlobalConfig;->getMinBufferToSwitchUpMillis()I");
        return minBufferToSwitchUpMillis;
    }

    public HlsChunkSource(DataSource dataSource, String playlistUrl, HlsPlaylist playlist, BandwidthMeter bandwidthMeter, int[] variantIndices, int adaptiveMode, AudioCapabilities audioCapabilities, GameWallConfiguration.VideoPrequalGlobalConfig videoPrequalGlobalConfig) {
        this(dataSource, playlistUrl, playlist, bandwidthMeter, variantIndices, adaptiveMode, safedk_GameWallConfiguration$VideoPrequalGlobalConfig_getMinBufferToSwitchUpMillis_051aa1da203dfc95176582aa8ef3e969(videoPrequalGlobalConfig), safedk_GameWallConfiguration$VideoPrequalGlobalConfig_getMaxBufferToSwitchDownMillis_ac3af5716637ea49bfb6bc95c9ee781b(videoPrequalGlobalConfig), audioCapabilities);
    }

    public HlsChunkSource(DataSource dataSource, String playlistUrl, HlsPlaylist playlist, BandwidthMeter bandwidthMeter, int[] variantIndices, int adaptiveMode, long minBufferDurationToSwitchUpMs, long maxBufferDurationToSwitchDownMs, AudioCapabilities audioCapabilities) {
        this.dataSource = dataSource;
        this.bandwidthMeter = bandwidthMeter;
        this.adaptiveMode = adaptiveMode;
        this.audioCapabilities = audioCapabilities;
        this.minBufferDurationToSwitchUpUs = 1000 * minBufferDurationToSwitchUpMs;
        this.maxBufferDurationToSwitchDownUs = 1000 * maxBufferDurationToSwitchDownMs;
        this.baseUri = playlist.baseUri;
        this.playlistParser = new HlsPlaylistParser();
        if (playlist.type == 1) {
            this.variants = Collections.singletonList(new Variant(0, playlistUrl, 0, null, -1, -1));
            variantIndices = null;
            this.mediaPlaylists = new HlsMediaPlaylist[1];
            this.mediaPlaylistBlacklistTimesMs = new long[1];
            this.lastMediaPlaylistLoadTimesMs = new long[1];
            setMediaPlaylist(0, (HlsMediaPlaylist) playlist);
        } else {
            this.variants = ((HlsMasterPlaylist) playlist).variants;
            int variantCount = this.variants.size();
            this.mediaPlaylists = new HlsMediaPlaylist[variantCount];
            this.mediaPlaylistBlacklistTimesMs = new long[variantCount];
            this.lastMediaPlaylistLoadTimesMs = new long[variantCount];
        }
        this.enabledFormats = buildEnabledFormats(this.variants, variantIndices);
        int maxWidth = -1;
        int maxHeight = -1;
        int minEnabledVariantIndex = Integer.MAX_VALUE;
        for (int i = 0; i < this.enabledFormats.length; i++) {
            int variantIndex = getVariantIndex(this.enabledFormats[i]);
            if (variantIndex < minEnabledVariantIndex) {
                minEnabledVariantIndex = variantIndex;
                this.formatIndex = i;
            }
            maxWidth = Math.max(this.enabledFormats[i].width, maxWidth);
            maxHeight = Math.max(this.enabledFormats[i].height, maxHeight);
        }
        this.maxWidth = maxWidth <= 0 ? 1920 : maxWidth;
        this.maxHeight = maxHeight <= 0 ? 1080 : maxHeight;
    }

    public long getDurationUs() {
        if (this.live) {
            return -1L;
        }
        return this.durationUs;
    }

    public void getMaxVideoDimensions(MediaFormat out) {
        out.setMaxVideoDimensions(this.maxWidth, this.maxHeight);
    }

    public Chunk getChunkOperation(TsChunk previousTsChunk, long seekPositionUs, long playbackPositionUs) {
        int nextFormatIndex;
        boolean switchingVariantSpliced;
        int chunkMediaSequence;
        long startTimeUs;
        HlsExtractorWrapper extractorWrapper;
        if (this.adaptiveMode == 0) {
            nextFormatIndex = this.formatIndex;
            switchingVariantSpliced = false;
        } else {
            nextFormatIndex = getNextFormatIndex(previousTsChunk, playbackPositionUs);
            switchingVariantSpliced = nextFormatIndex != this.formatIndex && this.adaptiveMode == 1;
        }
        int variantIndex = getVariantIndex(this.enabledFormats[nextFormatIndex]);
        HlsMediaPlaylist mediaPlaylist = this.mediaPlaylists[variantIndex];
        if (mediaPlaylist == null) {
            return newMediaPlaylistChunk(variantIndex);
        }
        this.formatIndex = nextFormatIndex;
        boolean liveDiscontinuity = false;
        if (this.live) {
            if (previousTsChunk == null) {
                chunkMediaSequence = getLiveStartChunkMediaSequence(variantIndex);
            } else {
                chunkMediaSequence = switchingVariantSpliced ? previousTsChunk.chunkIndex : previousTsChunk.chunkIndex + 1;
                if (chunkMediaSequence < mediaPlaylist.mediaSequence) {
                    chunkMediaSequence = getLiveStartChunkMediaSequence(variantIndex);
                    liveDiscontinuity = true;
                }
            }
        } else if (previousTsChunk == null) {
            chunkMediaSequence = Util.binarySearchFloor(mediaPlaylist.segments, Long.valueOf(seekPositionUs), true, true) + mediaPlaylist.mediaSequence;
        } else {
            chunkMediaSequence = switchingVariantSpliced ? previousTsChunk.chunkIndex : previousTsChunk.chunkIndex + 1;
        }
        int chunkIndex = chunkMediaSequence - mediaPlaylist.mediaSequence;
        if (chunkIndex >= mediaPlaylist.segments.size()) {
            if (mediaPlaylist.live && shouldRerequestMediaPlaylist(variantIndex)) {
                return newMediaPlaylistChunk(variantIndex);
            }
            return null;
        }
        HlsMediaPlaylist.Segment segment = mediaPlaylist.segments.get(chunkIndex);
        Uri chunkUri = UriUtil.resolveToUri(mediaPlaylist.baseUri, segment.url);
        DataSpec dataSpec = new DataSpec(chunkUri, segment.byterangeOffset, segment.byterangeLength, null);
        if (this.live) {
            if (previousTsChunk == null) {
                startTimeUs = 0;
            } else if (switchingVariantSpliced) {
                startTimeUs = previousTsChunk.startTimeUs;
            } else {
                startTimeUs = previousTsChunk.endTimeUs;
            }
        } else {
            startTimeUs = segment.startTimeUs;
        }
        long endTimeUs = startTimeUs + ((long) (segment.durationSecs * 1000000.0d));
        boolean isLastChunk = !mediaPlaylist.live && chunkIndex == mediaPlaylist.segments.size() + (-1);
        Format format = this.enabledFormats[this.formatIndex];
        if (previousTsChunk == null || segment.discontinuity || !format.equals(previousTsChunk.format) || liveDiscontinuity) {
            Extractor extractor = chunkUri.getLastPathSegment().endsWith(".aac") ? new AdtsExtractor(startTimeUs) : new TsExtractor(startTimeUs, this.audioCapabilities);
            extractorWrapper = new HlsExtractorWrapper(0, format, startTimeUs, extractor, switchingVariantSpliced);
        } else {
            extractorWrapper = previousTsChunk.extractorWrapper;
        }
        return new TsChunk(this.dataSource, dataSpec, 0, format, startTimeUs, endTimeUs, chunkMediaSequence, isLastChunk, extractorWrapper);
    }

    public void onChunkLoadCompleted(Chunk chunk) {
        if (chunk instanceof MediaPlaylistChunk) {
            MediaPlaylistChunk mediaPlaylistChunk = (MediaPlaylistChunk) chunk;
            this.scratchSpace = mediaPlaylistChunk.getDataHolder();
            setMediaPlaylist(mediaPlaylistChunk.variantIndex, mediaPlaylistChunk.getResult());
        } else if (chunk instanceof EncryptionKeyChunk) {
            EncryptionKeyChunk encryptionKeyChunk = (EncryptionKeyChunk) chunk;
            this.scratchSpace = encryptionKeyChunk.getDataHolder();
            setEncryptionData(encryptionKeyChunk.dataSpec.uri, encryptionKeyChunk.iv, encryptionKeyChunk.getResult());
        }
    }

    public boolean onChunkLoadError(Chunk chunk, IOException e) {
        if (chunk.bytesLoaded() != 0 || !(chunk instanceof MediaPlaylistChunk) || !(e instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        HttpDataSource.InvalidResponseCodeException responseCodeException = (HttpDataSource.InvalidResponseCodeException) e;
        int responseCode = responseCodeException.responseCode;
        if (responseCode != 404 && responseCode != 410) {
            return false;
        }
        MediaPlaylistChunk playlistChunk = (MediaPlaylistChunk) chunk;
        this.mediaPlaylistBlacklistTimesMs[playlistChunk.variantIndex] = SystemClock.elapsedRealtime();
        if (!allPlaylistsBlacklisted()) {
            Log.w(TAG, "Blacklisted playlist (" + responseCode + "): " + playlistChunk.dataSpec.uri);
            return true;
        }
        Log.w(TAG, "Final playlist not blacklisted (" + responseCode + "): " + playlistChunk.dataSpec.uri);
        this.mediaPlaylistBlacklistTimesMs[playlistChunk.variantIndex] = 0;
        return false;
    }

    private int getNextFormatIndex(TsChunk previousTsChunk, long playbackPositionUs) {
        clearStaleBlacklistedPlaylists();
        if (previousTsChunk == null) {
            return this.formatIndex;
        }
        long bitrateEstimate = this.bandwidthMeter.getBitrateEstimate();
        if (bitrateEstimate == -1) {
            return this.formatIndex;
        }
        int idealFormatIndex = getFormatIndexForBandwidth((int) (bitrateEstimate * BANDWIDTH_FRACTION));
        if (idealFormatIndex == this.formatIndex) {
            return this.formatIndex;
        }
        long bufferedPositionUs = this.adaptiveMode == 1 ? previousTsChunk.startTimeUs : previousTsChunk.endTimeUs;
        long bufferedUs = bufferedPositionUs - playbackPositionUs;
        if (this.mediaPlaylistBlacklistTimesMs[this.formatIndex] != 0) {
            return idealFormatIndex;
        }
        if (idealFormatIndex <= this.formatIndex || bufferedUs >= this.maxBufferDurationToSwitchDownUs) {
            return (idealFormatIndex >= this.formatIndex || bufferedUs <= this.minBufferDurationToSwitchUpUs) ? this.formatIndex : idealFormatIndex;
        }
        return idealFormatIndex;
    }

    private int getFormatIndexForBandwidth(int bitrate) {
        int lowestQualityEnabledFormatIndex = -1;
        for (int i = 0; i < this.enabledFormats.length; i++) {
            int variantIndex = getVariantIndex(this.enabledFormats[i]);
            if (this.mediaPlaylistBlacklistTimesMs[variantIndex] == 0) {
                if (this.enabledFormats[i].bitrate > bitrate) {
                    lowestQualityEnabledFormatIndex = i;
                } else {
                    return i;
                }
            }
        }
        Assertions.checkState(lowestQualityEnabledFormatIndex != -1);
        int i2 = lowestQualityEnabledFormatIndex;
        return i2;
    }

    private boolean shouldRerequestMediaPlaylist(int variantIndex) {
        HlsMediaPlaylist mediaPlaylist = this.mediaPlaylists[variantIndex];
        long timeSinceLastMediaPlaylistLoadMs = SystemClock.elapsedRealtime() - this.lastMediaPlaylistLoadTimesMs[variantIndex];
        return timeSinceLastMediaPlaylistLoadMs >= ((long) ((mediaPlaylist.targetDurationSecs * 1000) / 2));
    }

    private int getLiveStartChunkMediaSequence(int variantIndex) {
        HlsMediaPlaylist mediaPlaylist = this.mediaPlaylists[variantIndex];
        int chunkIndex = mediaPlaylist.segments.size() > 3 ? mediaPlaylist.segments.size() - 3 : 0;
        return mediaPlaylist.mediaSequence + chunkIndex;
    }

    private MediaPlaylistChunk newMediaPlaylistChunk(int variantIndex) {
        Uri mediaPlaylistUri = UriUtil.resolveToUri(this.baseUri, this.variants.get(variantIndex).url);
        DataSpec dataSpec = new DataSpec(mediaPlaylistUri, 0L, -1L, null, 1);
        return new MediaPlaylistChunk(this.dataSource, dataSpec, this.scratchSpace, this.playlistParser, variantIndex, mediaPlaylistUri.toString());
    }

    void setEncryptionData(Uri keyUri, String iv, byte[] secretKey) {
        String trimmedIv;
        if (iv.toLowerCase(Locale.getDefault()).startsWith("0x")) {
            trimmedIv = iv.substring(2);
        } else {
            trimmedIv = iv;
        }
        byte[] ivData = new BigInteger(trimmedIv, 16).toByteArray();
        byte[] ivDataWithPadding = new byte[16];
        int offset = ivData.length > 16 ? ivData.length - 16 : 0;
        System.arraycopy(ivData, offset, ivDataWithPadding, (ivDataWithPadding.length - ivData.length) + offset, ivData.length - offset);
    }

    void setMediaPlaylist(int variantIndex, HlsMediaPlaylist mediaPlaylist) {
        this.lastMediaPlaylistLoadTimesMs[variantIndex] = SystemClock.elapsedRealtime();
        this.mediaPlaylists[variantIndex] = mediaPlaylist;
        this.live |= mediaPlaylist.live;
        this.durationUs = mediaPlaylist.durationUs;
    }

    private static Format[] buildEnabledFormats(List<Variant> variants, int[] variantIndices) {
        ArrayList<Variant> enabledVariants = new ArrayList<>();
        if (variantIndices != null) {
            for (int i : variantIndices) {
                enabledVariants.add(variants.get(i));
            }
        } else {
            enabledVariants.addAll(variants);
        }
        ArrayList<Variant> definiteVideoVariants = new ArrayList<>();
        ArrayList<Variant> definiteAudioOnlyVariants = new ArrayList<>();
        for (int i2 = 0; i2 < enabledVariants.size(); i2++) {
            Variant variant = enabledVariants.get(i2);
            if (variant.format.height > 0 || variantHasExplicitCodecWithPrefix(variant, "avc")) {
                definiteVideoVariants.add(variant);
            } else if (variantHasExplicitCodecWithPrefix(variant, "mp4a")) {
                definiteAudioOnlyVariants.add(variant);
            }
        }
        if (!definiteVideoVariants.isEmpty()) {
            enabledVariants = definiteVideoVariants;
        } else if (definiteAudioOnlyVariants.size() < enabledVariants.size()) {
            enabledVariants.removeAll(definiteAudioOnlyVariants);
        }
        Format[] enabledFormats = new Format[enabledVariants.size()];
        for (int i3 = 0; i3 < enabledFormats.length; i3++) {
            enabledFormats[i3] = enabledVariants.get(i3).format;
        }
        Arrays.sort(enabledFormats, new Format.DecreasingBandwidthComparator());
        return enabledFormats;
    }

    private static boolean variantHasExplicitCodecWithPrefix(Variant variant, String prefix) {
        String codecs = variant.format.codecs;
        if (TextUtils.isEmpty(codecs)) {
            return false;
        }
        String[] codecArray = codecs.split("(\\s*,\\s*)|(\\s*$)");
        for (String str : codecArray) {
            if (str.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }

    private boolean allPlaylistsBlacklisted() {
        for (int i = 0; i < this.mediaPlaylistBlacklistTimesMs.length; i++) {
            if (this.mediaPlaylistBlacklistTimesMs[i] == 0) {
                return false;
            }
        }
        return true;
    }

    private void clearStaleBlacklistedPlaylists() {
        long currentTime = SystemClock.elapsedRealtime();
        for (int i = 0; i < this.mediaPlaylistBlacklistTimesMs.length; i++) {
            if (this.mediaPlaylistBlacklistTimesMs[i] != 0 && currentTime - this.mediaPlaylistBlacklistTimesMs[i] > 60000) {
                this.mediaPlaylistBlacklistTimesMs[i] = 0;
            }
        }
    }

    private int getVariantIndex(Format format) {
        for (int i = 0; i < this.variants.size(); i++) {
            if (this.variants.get(i).format.equals(format)) {
                return i;
            }
        }
        throw new IllegalStateException("Invalid format: " + format);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class MediaPlaylistChunk extends DataChunk {
        private final HlsPlaylistParser playlistParser;
        private final String playlistUrl;
        private HlsMediaPlaylist result;
        public final int variantIndex;

        public MediaPlaylistChunk(DataSource dataSource, DataSpec dataSpec, byte[] scratchSpace, HlsPlaylistParser playlistParser, int variantIndex, String playlistUrl) {
            super(dataSource, dataSpec, 4, 0, null, scratchSpace);
            this.variantIndex = variantIndex;
            this.playlistParser = playlistParser;
            this.playlistUrl = playlistUrl;
        }

        @Override // com.google.android.bee7.repackaged.exoplayer.chunk.DataChunk
        protected void consume(byte[] data, int limit) throws IOException {
            this.result = (HlsMediaPlaylist) this.playlistParser.parse(this.playlistUrl, (InputStream) new ByteArrayInputStream(data, 0, limit));
        }

        public HlsMediaPlaylist getResult() {
            return this.result;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class EncryptionKeyChunk extends DataChunk {
        public final String iv;
        private byte[] result;

        public EncryptionKeyChunk(DataSource dataSource, DataSpec dataSpec, byte[] scratchSpace, String iv) {
            super(dataSource, dataSpec, 3, 0, null, scratchSpace);
            this.iv = iv;
        }

        @Override // com.google.android.bee7.repackaged.exoplayer.chunk.DataChunk
        protected void consume(byte[] data, int limit) throws IOException {
            this.result = Arrays.copyOf(data, limit);
        }

        public byte[] getResult() {
            return this.result;
        }
    }
}
