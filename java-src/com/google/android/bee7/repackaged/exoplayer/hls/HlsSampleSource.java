package com.google.android.bee7.repackaged.exoplayer.hls;

import android.os.Handler;
import android.os.SystemClock;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.MediaFormatHolder;
import com.google.android.bee7.repackaged.exoplayer.SampleHolder;
import com.google.android.bee7.repackaged.exoplayer.SampleSource;
import com.google.android.bee7.repackaged.exoplayer.TrackInfo;
import com.google.android.bee7.repackaged.exoplayer.chunk.BaseChunkSampleSourceEventListener;
import com.google.android.bee7.repackaged.exoplayer.chunk.Chunk;
import com.google.android.bee7.repackaged.exoplayer.chunk.Format;
import com.google.android.bee7.repackaged.exoplayer.upstream.Allocator;
import com.google.android.bee7.repackaged.exoplayer.upstream.DefaultAllocator;
import com.google.android.bee7.repackaged.exoplayer.upstream.Loader;
import com.google.android.bee7.repackaged.exoplayer.util.Assertions;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public class HlsSampleSource implements SampleSource, Loader.Callback {
    private static final int BUFFER_FRAGMENT_LENGTH = 262144;
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT = 3;
    private static final int NO_RESET_PENDING = -1;
    private final Allocator allocator;
    private final HlsChunkSource chunkSource;
    private long currentLoadStartTimeMs;
    private Chunk currentLoadable;
    private IOException currentLoadableException;
    private int currentLoadableExceptionCount;
    private boolean currentLoadableExceptionFatal;
    private long currentLoadableExceptionTimestamp;
    private Format downstreamFormat;
    private MediaFormat[] downstreamMediaFormats;
    private long downstreamPositionUs;
    private int enabledTrackCount;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private final int eventSourceId;
    private final LinkedList<HlsExtractorWrapper> extractors;
    private final boolean frameAccurateSeeking;
    private long lastSeekPositionUs;
    private Loader loader;
    private boolean loadingFinished;
    private final int minLoadableRetryCount;
    private boolean[] pendingDiscontinuities;
    private long pendingResetPositionUs;
    private boolean prepared;
    private TsChunk previousTsLoadable;
    private int remainingReleaseCount;
    private final long requestedBufferDurationUs;
    private final int requestedBufferSize;
    private int trackCount;
    private boolean[] trackEnabledStates;
    private TrackInfo[] trackInfos;

    /* JADX INFO: loaded from: classes.dex */
    public interface EventListener extends BaseChunkSampleSourceEventListener {
    }

    public HlsSampleSource(HlsChunkSource chunkSource, boolean frameAccurateSeeking, int downstreamRendererCount, int requestedBufferSize, long requestedBufferDurationMs, Handler eventHandler, EventListener eventListener, int eventSourceId) {
        this(chunkSource, frameAccurateSeeking, downstreamRendererCount, requestedBufferSize, requestedBufferDurationMs, eventHandler, eventListener, eventSourceId, 3);
    }

    public HlsSampleSource(HlsChunkSource chunkSource, boolean frameAccurateSeeking, int downstreamRendererCount, int requestedBufferSize, long requestedBufferDurationMs, Handler eventHandler, EventListener eventListener, int eventSourceId, int minLoadableRetryCount) {
        this.chunkSource = chunkSource;
        this.frameAccurateSeeking = frameAccurateSeeking;
        this.remainingReleaseCount = downstreamRendererCount;
        this.requestedBufferSize = requestedBufferSize;
        this.requestedBufferDurationUs = 1000 * requestedBufferDurationMs;
        this.minLoadableRetryCount = minLoadableRetryCount;
        this.eventHandler = eventHandler;
        this.eventListener = eventListener;
        this.eventSourceId = eventSourceId;
        this.pendingResetPositionUs = -1L;
        this.extractors = new LinkedList<>();
        this.allocator = new DefaultAllocator(262144);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public boolean prepare(long positionUs) throws IOException {
        if (this.prepared) {
            return true;
        }
        if (!this.extractors.isEmpty()) {
            HlsExtractorWrapper extractor = this.extractors.getFirst();
            if (extractor.isPrepared()) {
                this.trackCount = extractor.getTrackCount();
                this.trackEnabledStates = new boolean[this.trackCount];
                this.pendingDiscontinuities = new boolean[this.trackCount];
                this.downstreamMediaFormats = new MediaFormat[this.trackCount];
                this.trackInfos = new TrackInfo[this.trackCount];
                for (int i = 0; i < this.trackCount; i++) {
                    MediaFormat format = extractor.getMediaFormat(i);
                    this.trackInfos[i] = new TrackInfo(format.mimeType, this.chunkSource.getDurationUs());
                }
                this.prepared = true;
                return true;
            }
        }
        if (this.loader == null) {
            this.loader = new Loader("Loader:HLS");
        }
        if (!this.loader.isLoading()) {
            this.pendingResetPositionUs = positionUs;
            this.downstreamPositionUs = positionUs;
        }
        maybeStartLoading();
        maybeThrowLoadableException();
        return false;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public int getTrackCount() {
        Assertions.checkState(this.prepared);
        return this.trackCount;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public TrackInfo getTrackInfo(int track) {
        Assertions.checkState(this.prepared);
        return this.trackInfos[track];
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public void enable(int track, long positionUs) {
        Assertions.checkState(this.prepared);
        Assertions.checkState(!this.trackEnabledStates[track]);
        this.enabledTrackCount++;
        this.trackEnabledStates[track] = true;
        this.downstreamMediaFormats[track] = null;
        this.downstreamFormat = null;
        if (this.enabledTrackCount == 1) {
            seekToUs(positionUs);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public void disable(int track) {
        Assertions.checkState(this.prepared);
        Assertions.checkState(this.trackEnabledStates[track]);
        this.enabledTrackCount--;
        this.trackEnabledStates[track] = false;
        this.pendingDiscontinuities[track] = false;
        if (this.enabledTrackCount == 0) {
            if (this.loader.isLoading()) {
                this.loader.cancelLoading();
            } else {
                clearState();
                this.allocator.trim(0);
            }
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public boolean continueBuffering(long playbackPositionUs) throws IOException {
        Assertions.checkState(this.prepared);
        Assertions.checkState(this.enabledTrackCount > 0);
        this.downstreamPositionUs = playbackPositionUs;
        if (!this.extractors.isEmpty()) {
            discardSamplesForDisabledTracks(this.extractors.getFirst(), this.downstreamPositionUs);
        }
        return this.loadingFinished || continueBufferingInternal();
    }

    private boolean continueBufferingInternal() throws IOException {
        boolean haveSamples = false;
        maybeStartLoading();
        if (!isPendingReset() && !this.extractors.isEmpty()) {
            if (this.prepared && haveSamplesForEnabledTracks(getCurrentExtractor())) {
                haveSamples = true;
            }
            if (!haveSamples) {
                maybeThrowLoadableException();
            }
        }
        return haveSamples;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public int readData(int track, long playbackPositionUs, MediaFormatHolder formatHolder, SampleHolder sampleHolder, boolean onlyReadDiscontinuity) throws IOException {
        Assertions.checkState(this.prepared);
        this.downstreamPositionUs = playbackPositionUs;
        if (this.pendingDiscontinuities[track]) {
            this.pendingDiscontinuities[track] = false;
            return -5;
        }
        if (onlyReadDiscontinuity) {
            return -2;
        }
        if (isPendingReset()) {
            maybeThrowLoadableException();
            return -2;
        }
        HlsExtractorWrapper extractor = getCurrentExtractor();
        if (this.downstreamFormat == null || !this.downstreamFormat.equals(extractor.format)) {
            notifyDownstreamFormatChanged(extractor.format, extractor.trigger, extractor.startTimeUs);
            this.downstreamFormat = extractor.format;
        }
        if (this.extractors.size() > 1) {
            extractor.configureSpliceTo(this.extractors.get(1));
        }
        int extractorIndex = 0;
        while (this.extractors.size() > extractorIndex + 1 && !extractor.hasSamples(track)) {
            extractorIndex++;
            extractor = this.extractors.get(extractorIndex);
        }
        if (!extractor.isPrepared()) {
            maybeThrowLoadableException();
            return -2;
        }
        MediaFormat mediaFormat = extractor.getMediaFormat(track);
        if (mediaFormat != null && !mediaFormat.equals(this.downstreamMediaFormats[track], true)) {
            this.chunkSource.getMaxVideoDimensions(mediaFormat);
            formatHolder.format = mediaFormat;
            this.downstreamMediaFormats[track] = mediaFormat;
            return -4;
        }
        if (extractor.getSample(track, sampleHolder)) {
            boolean decodeOnly = this.frameAccurateSeeking && sampleHolder.timeUs < this.lastSeekPositionUs;
            sampleHolder.flags = (decodeOnly ? C.SAMPLE_FLAG_DECODE_ONLY : 0) | sampleHolder.flags;
            return -3;
        }
        if (this.loadingFinished) {
            return -1;
        }
        maybeThrowLoadableException();
        return -2;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public void seekToUs(long positionUs) {
        Assertions.checkState(this.prepared);
        Assertions.checkState(this.enabledTrackCount > 0);
        this.lastSeekPositionUs = positionUs;
        if ((isPendingReset() ? this.pendingResetPositionUs : this.downstreamPositionUs) != positionUs) {
            this.downstreamPositionUs = positionUs;
            for (int i = 0; i < this.pendingDiscontinuities.length; i++) {
                this.pendingDiscontinuities[i] = true;
            }
            restartFrom(positionUs);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public long getBufferedPositionUs() {
        Assertions.checkState(this.prepared);
        Assertions.checkState(this.enabledTrackCount > 0);
        if (isPendingReset()) {
            return this.pendingResetPositionUs;
        }
        if (this.loadingFinished) {
            return -3L;
        }
        long largestParsedTimestampUs = this.extractors.getLast().getLargestParsedTimestampUs();
        return largestParsedTimestampUs == Long.MIN_VALUE ? this.downstreamPositionUs : largestParsedTimestampUs;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public void release() {
        Assertions.checkState(this.remainingReleaseCount > 0);
        int i = this.remainingReleaseCount - 1;
        this.remainingReleaseCount = i;
        if (i == 0 && this.loader != null) {
            this.loader.release();
            this.loader = null;
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
    public void onLoadCompleted(Loader.Loadable loadable) {
        long now = SystemClock.elapsedRealtime();
        long loadDurationMs = now - this.currentLoadStartTimeMs;
        this.chunkSource.onChunkLoadCompleted(this.currentLoadable);
        if (isTsChunk(this.currentLoadable)) {
            TsChunk tsChunk = (TsChunk) loadable;
            this.loadingFinished = tsChunk.isLastChunk;
            notifyLoadCompleted(this.currentLoadable.bytesLoaded(), tsChunk.type, tsChunk.trigger, tsChunk.format, tsChunk.startTimeUs, tsChunk.endTimeUs, now, loadDurationMs);
        } else {
            notifyLoadCompleted(this.currentLoadable.bytesLoaded(), this.currentLoadable.type, this.currentLoadable.trigger, this.currentLoadable.format, -1L, -1L, now, loadDurationMs);
        }
        if (!this.currentLoadableExceptionFatal) {
            clearCurrentLoadable();
        }
        if (this.enabledTrackCount > 0) {
            maybeStartLoading();
        } else {
            clearState();
            this.allocator.trim(0);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
    public void onLoadCanceled(Loader.Loadable loadable) {
        notifyLoadCanceled(this.currentLoadable.bytesLoaded());
        if (this.enabledTrackCount > 0) {
            restartFrom(this.pendingResetPositionUs);
        } else {
            clearState();
            this.allocator.trim(0);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
    public void onLoadError(Loader.Loadable loadable, IOException e) {
        if (this.chunkSource.onChunkLoadError(this.currentLoadable, e)) {
            clearCurrentLoadable();
        } else {
            this.currentLoadableException = e;
            this.currentLoadableExceptionCount++;
            this.currentLoadableExceptionTimestamp = SystemClock.elapsedRealtime();
        }
        notifyLoadError(e);
        maybeStartLoading();
    }

    private HlsExtractorWrapper getCurrentExtractor() {
        HlsExtractorWrapper extractor;
        HlsExtractorWrapper extractor2 = this.extractors.getFirst();
        while (true) {
            extractor = extractor2;
            if (this.extractors.size() <= 1 || haveSamplesForEnabledTracks(extractor)) {
                break;
            }
            this.extractors.removeFirst().clear();
            extractor2 = this.extractors.getFirst();
        }
        return extractor;
    }

    private void discardSamplesForDisabledTracks(HlsExtractorWrapper extractor, long timeUs) {
        if (extractor.isPrepared()) {
            for (int i = 0; i < this.trackEnabledStates.length; i++) {
                if (!this.trackEnabledStates[i]) {
                    extractor.discardUntil(i, timeUs);
                }
            }
        }
    }

    private boolean haveSamplesForEnabledTracks(HlsExtractorWrapper extractor) {
        if (!extractor.isPrepared()) {
            return false;
        }
        for (int i = 0; i < this.trackEnabledStates.length; i++) {
            if (this.trackEnabledStates[i] && extractor.hasSamples(i)) {
                return true;
            }
        }
        return false;
    }

    private void maybeThrowLoadableException() throws IOException {
        if (this.currentLoadableException != null) {
            if (this.currentLoadableExceptionFatal || this.currentLoadableExceptionCount > this.minLoadableRetryCount) {
                throw this.currentLoadableException;
            }
        }
    }

    private void restartFrom(long positionUs) {
        this.pendingResetPositionUs = positionUs;
        this.loadingFinished = false;
        if (this.loader.isLoading()) {
            this.loader.cancelLoading();
        } else {
            clearState();
            maybeStartLoading();
        }
    }

    private void clearState() {
        for (int i = 0; i < this.extractors.size(); i++) {
            this.extractors.get(i).clear();
        }
        this.extractors.clear();
        clearCurrentLoadable();
        this.previousTsLoadable = null;
    }

    private void clearCurrentLoadable() {
        this.currentLoadable = null;
        this.currentLoadableException = null;
        this.currentLoadableExceptionCount = 0;
        this.currentLoadableExceptionFatal = false;
    }

    private void maybeStartLoading() {
        Chunk nextLoadable;
        if (!this.currentLoadableExceptionFatal && !this.loadingFinished && !this.loader.isLoading()) {
            boolean isBackedOff = this.currentLoadableException != null;
            if (isBackedOff) {
                long elapsedMillis = SystemClock.elapsedRealtime() - this.currentLoadableExceptionTimestamp;
                if (elapsedMillis >= getRetryDelayMillis(this.currentLoadableExceptionCount)) {
                    this.currentLoadableException = null;
                    this.loader.startLoading(this.currentLoadable, this);
                    return;
                }
                return;
            }
            if ((this.previousTsLoadable == null || (this.previousTsLoadable.endTimeUs - this.downstreamPositionUs < this.requestedBufferDurationUs && this.allocator.getTotalBytesAllocated() < this.requestedBufferSize)) && (nextLoadable = this.chunkSource.getChunkOperation(this.previousTsLoadable, this.pendingResetPositionUs, this.downstreamPositionUs)) != null) {
                this.currentLoadStartTimeMs = SystemClock.elapsedRealtime();
                this.currentLoadable = nextLoadable;
                if (isTsChunk(this.currentLoadable)) {
                    TsChunk tsChunk = (TsChunk) this.currentLoadable;
                    if (isPendingReset()) {
                        this.pendingResetPositionUs = -1L;
                    }
                    HlsExtractorWrapper extractorWrapper = tsChunk.extractorWrapper;
                    if (this.extractors.isEmpty() || this.extractors.getLast() != extractorWrapper) {
                        extractorWrapper.init(this.allocator);
                        this.extractors.addLast(extractorWrapper);
                    }
                    notifyLoadStarted(tsChunk.dataSpec.length, tsChunk.type, tsChunk.trigger, tsChunk.format, tsChunk.startTimeUs, tsChunk.endTimeUs);
                    this.previousTsLoadable = tsChunk;
                } else {
                    notifyLoadStarted(this.currentLoadable.dataSpec.length, this.currentLoadable.type, this.currentLoadable.trigger, this.currentLoadable.format, -1L, -1L);
                }
                this.loader.startLoading(this.currentLoadable, this);
            }
        }
    }

    private boolean isTsChunk(Chunk chunk) {
        return chunk instanceof TsChunk;
    }

    private boolean isPendingReset() {
        return this.pendingResetPositionUs != -1;
    }

    private long getRetryDelayMillis(long errorCount) {
        return Math.min((errorCount - 1) * 1000, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    protected final int usToMs(long timeUs) {
        return (int) (timeUs / 1000);
    }

    private void notifyLoadStarted(final long length, final int type, final int trigger, final Format format, final long mediaStartTimeUs, final long mediaEndTimeUs) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.hls.HlsSampleSource.1
                @Override // java.lang.Runnable
                public void run() {
                    HlsSampleSource.this.eventListener.onLoadStarted(HlsSampleSource.this.eventSourceId, length, type, trigger, format, HlsSampleSource.this.usToMs(mediaStartTimeUs), HlsSampleSource.this.usToMs(mediaEndTimeUs));
                }
            });
        }
    }

    private void notifyLoadCompleted(final long bytesLoaded, final int type, final int trigger, final Format format, final long mediaStartTimeUs, final long mediaEndTimeUs, final long elapsedRealtimeMs, final long loadDurationMs) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.hls.HlsSampleSource.2
                @Override // java.lang.Runnable
                public void run() {
                    HlsSampleSource.this.eventListener.onLoadCompleted(HlsSampleSource.this.eventSourceId, bytesLoaded, type, trigger, format, HlsSampleSource.this.usToMs(mediaStartTimeUs), HlsSampleSource.this.usToMs(mediaEndTimeUs), elapsedRealtimeMs, loadDurationMs);
                }
            });
        }
    }

    private void notifyLoadCanceled(final long bytesLoaded) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.hls.HlsSampleSource.3
                @Override // java.lang.Runnable
                public void run() {
                    HlsSampleSource.this.eventListener.onLoadCanceled(HlsSampleSource.this.eventSourceId, bytesLoaded);
                }
            });
        }
    }

    private void notifyLoadError(final IOException e) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.hls.HlsSampleSource.4
                @Override // java.lang.Runnable
                public void run() {
                    HlsSampleSource.this.eventListener.onLoadError(HlsSampleSource.this.eventSourceId, e);
                }
            });
        }
    }

    private void notifyDownstreamFormatChanged(final Format format, final int trigger, final long positionUs) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.hls.HlsSampleSource.5
                @Override // java.lang.Runnable
                public void run() {
                    HlsSampleSource.this.eventListener.onDownstreamFormatChanged(HlsSampleSource.this.eventSourceId, format, trigger, HlsSampleSource.this.usToMs(positionUs));
                }
            });
        }
    }
}
