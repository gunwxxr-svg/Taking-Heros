package com.google.android.bee7.repackaged.exoplayer.chunk;

import android.os.Handler;
import android.os.SystemClock;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.google.android.bee7.repackaged.exoplayer.LoadControl;
import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.MediaFormatHolder;
import com.google.android.bee7.repackaged.exoplayer.SampleHolder;
import com.google.android.bee7.repackaged.exoplayer.SampleSource;
import com.google.android.bee7.repackaged.exoplayer.TrackInfo;
import com.google.android.bee7.repackaged.exoplayer.extractor.DefaultTrackOutput;
import com.google.android.bee7.repackaged.exoplayer.upstream.Loader;
import com.google.android.bee7.repackaged.exoplayer.util.Assertions;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ChunkSampleSource implements SampleSource, Loader.Callback {
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT = 3;
    private static final int NO_RESET_PENDING = -1;
    private static final int STATE_ENABLED = 2;
    private static final int STATE_PREPARED = 1;
    private static final int STATE_UNPREPARED = 0;
    private final int bufferSizeContribution;
    private final ChunkSource chunkSource;
    private long currentLoadStartTimeMs;
    private IOException currentLoadableException;
    private int currentLoadableExceptionCount;
    private boolean currentLoadableExceptionFatal;
    private long currentLoadableExceptionTimestamp;
    private Format downstreamFormat;
    private MediaFormat downstreamMediaFormat;
    private long downstreamPositionUs;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private final int eventSourceId;
    private final boolean frameAccurateSeeking;
    private long lastPerformedBufferOperation;
    private long lastSeekPositionUs;
    private final LoadControl loadControl;
    private Loader loader;
    private boolean loadingFinished;
    private final int minLoadableRetryCount;
    private boolean pendingDiscontinuity;
    private final DefaultTrackOutput sampleQueue;
    private final ChunkOperationHolder currentLoadableHolder = new ChunkOperationHolder();
    private final LinkedList<BaseMediaChunk> mediaChunks = new LinkedList<>();
    private final List<BaseMediaChunk> readOnlyMediaChunks = Collections.unmodifiableList(this.mediaChunks);
    private int state = 0;
    private long pendingResetPositionUs = -1;

    public interface EventListener extends BaseChunkSampleSourceEventListener {
    }

    public ChunkSampleSource(ChunkSource chunkSource, LoadControl loadControl, int bufferSizeContribution, boolean frameAccurateSeeking, Handler eventHandler, EventListener eventListener, int eventSourceId, int minLoadableRetryCount) {
        this.chunkSource = chunkSource;
        this.loadControl = loadControl;
        this.bufferSizeContribution = bufferSizeContribution;
        this.frameAccurateSeeking = frameAccurateSeeking;
        this.eventHandler = eventHandler;
        this.eventListener = eventListener;
        this.eventSourceId = eventSourceId;
        this.minLoadableRetryCount = minLoadableRetryCount;
        this.sampleQueue = new DefaultTrackOutput(loadControl.getAllocator());
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public boolean prepare(long positionUs) {
        Assertions.checkState(this.state == 0);
        this.loader = new Loader("Loader:" + this.chunkSource.getTrackInfo().mimeType);
        this.state = 1;
        return true;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public int getTrackCount() {
        Assertions.checkState(this.state != 0);
        return 1;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public TrackInfo getTrackInfo(int track) {
        Assertions.checkState(this.state != 0);
        Assertions.checkState(track == 0);
        return this.chunkSource.getTrackInfo();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public void enable(int track, long positionUs) {
        Assertions.checkState(this.state == 1);
        Assertions.checkState(track == 0);
        this.state = 2;
        this.chunkSource.enable();
        this.loadControl.register(this, this.bufferSizeContribution);
        this.downstreamFormat = null;
        this.downstreamMediaFormat = null;
        this.downstreamPositionUs = positionUs;
        this.lastSeekPositionUs = positionUs;
        restartFrom(positionUs);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public void disable(int track) {
        Assertions.checkState(this.state == 2);
        Assertions.checkState(track == 0);
        this.pendingDiscontinuity = false;
        this.state = 1;
        try {
            this.chunkSource.disable(this.mediaChunks);
        } finally {
            this.loadControl.unregister(this);
            if (this.loader.isLoading()) {
                this.loader.cancelLoading();
            } else {
                this.sampleQueue.clear();
                this.mediaChunks.clear();
                clearCurrentLoadable();
                this.loadControl.trimAllocator();
            }
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public boolean continueBuffering(long positionUs) throws IOException {
        Assertions.checkState(this.state == 2);
        this.downstreamPositionUs = positionUs;
        this.chunkSource.continueBuffering(positionUs);
        updateLoadControl();
        boolean haveSamples = !this.sampleQueue.isEmpty();
        if (!haveSamples) {
            maybeThrowLoadableException();
        }
        return this.loadingFinished || haveSamples;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public int readData(int track, long positionUs, MediaFormatHolder formatHolder, SampleHolder sampleHolder, boolean onlyReadDiscontinuity) throws IOException {
        MediaFormat mediaFormat;
        Assertions.checkState(this.state == 2);
        Assertions.checkState(track == 0);
        this.downstreamPositionUs = positionUs;
        if (this.pendingDiscontinuity) {
            this.pendingDiscontinuity = false;
            return -5;
        }
        if (onlyReadDiscontinuity) {
            return -2;
        }
        if (isPendingReset()) {
            maybeThrowLoadableException();
            return -2;
        }
        boolean haveSamples = !this.sampleQueue.isEmpty();
        BaseMediaChunk currentChunk = this.mediaChunks.getFirst();
        while (haveSamples && this.mediaChunks.size() > 1 && this.mediaChunks.get(1).getFirstSampleIndex() == this.sampleQueue.getReadIndex()) {
            this.mediaChunks.removeFirst();
            BaseMediaChunk currentChunk2 = this.mediaChunks.getFirst();
            currentChunk = currentChunk2;
        }
        if (this.downstreamFormat == null || !this.downstreamFormat.equals(currentChunk.format)) {
            notifyDownstreamFormatChanged(currentChunk.format, currentChunk.trigger, currentChunk.startTimeUs);
            this.downstreamFormat = currentChunk.format;
        }
        if ((haveSamples || currentChunk.isFormatFinal) && (mediaFormat = currentChunk.getMediaFormat()) != null && !mediaFormat.equals(this.downstreamMediaFormat, true)) {
            this.chunkSource.getMaxVideoDimensions(mediaFormat);
            formatHolder.format = mediaFormat;
            this.downstreamMediaFormat = mediaFormat;
            return -4;
        }
        if (!haveSamples) {
            if (this.loadingFinished) {
                return -1;
            }
            maybeThrowLoadableException();
            return -2;
        }
        if (this.sampleQueue.getSample(sampleHolder)) {
            boolean decodeOnly = this.frameAccurateSeeking && sampleHolder.timeUs < this.lastSeekPositionUs;
            sampleHolder.flags = (decodeOnly ? C.SAMPLE_FLAG_DECODE_ONLY : 0) | sampleHolder.flags;
            onSampleRead(currentChunk, sampleHolder);
            return -3;
        }
        maybeThrowLoadableException();
        return -2;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public void seekToUs(long positionUs) {
        Assertions.checkState(this.state == 2);
        this.lastSeekPositionUs = positionUs;
        if ((isPendingReset() ? this.pendingResetPositionUs : this.downstreamPositionUs) != positionUs) {
            this.downstreamPositionUs = positionUs;
            boolean seekInsideBuffer = !isPendingReset() && this.sampleQueue.skipToKeyframeBefore(positionUs);
            if (seekInsideBuffer) {
                boolean haveSamples = !this.sampleQueue.isEmpty();
                while (haveSamples && this.mediaChunks.size() > 1 && this.mediaChunks.get(1).getFirstSampleIndex() <= this.sampleQueue.getReadIndex()) {
                    this.mediaChunks.removeFirst();
                }
            } else {
                restartFrom(positionUs);
            }
            this.pendingDiscontinuity = true;
        }
    }

    private void maybeThrowLoadableException() throws IOException {
        IOException chunkSourceException;
        if (this.currentLoadableException != null && (this.currentLoadableExceptionFatal || this.currentLoadableExceptionCount > this.minLoadableRetryCount)) {
            throw this.currentLoadableException;
        }
        if (this.sampleQueue.isEmpty() && this.currentLoadableHolder.chunk == null && (chunkSourceException = this.chunkSource.getError()) != null) {
            throw chunkSourceException;
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public long getBufferedPositionUs() {
        Assertions.checkState(this.state == 2);
        if (isPendingReset()) {
            return this.pendingResetPositionUs;
        }
        if (this.loadingFinished) {
            return -3L;
        }
        long largestParsedTimestampUs = this.sampleQueue.getLargestParsedTimestampUs();
        return largestParsedTimestampUs == Long.MIN_VALUE ? this.downstreamPositionUs : largestParsedTimestampUs;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.SampleSource
    public void release() {
        Assertions.checkState(this.state != 2);
        if (this.loader != null) {
            this.loader.release();
            this.loader = null;
        }
        this.state = 0;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
    public void onLoadCompleted(Loader.Loadable loadable) {
        long now = SystemClock.elapsedRealtime();
        long loadDurationMs = now - this.currentLoadStartTimeMs;
        Chunk currentLoadable = this.currentLoadableHolder.chunk;
        this.chunkSource.onChunkLoadCompleted(currentLoadable);
        if (isMediaChunk(currentLoadable)) {
            MediaChunk mediaChunk = (MediaChunk) currentLoadable;
            notifyLoadCompleted(currentLoadable.bytesLoaded(), mediaChunk.type, mediaChunk.trigger, mediaChunk.format, mediaChunk.startTimeUs, mediaChunk.endTimeUs, now, loadDurationMs);
            this.loadingFinished = ((BaseMediaChunk) currentLoadable).isLastChunk;
        } else {
            notifyLoadCompleted(currentLoadable.bytesLoaded(), currentLoadable.type, currentLoadable.trigger, currentLoadable.format, -1L, -1L, now, loadDurationMs);
        }
        clearCurrentLoadable();
        updateLoadControl();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
    public void onLoadCanceled(Loader.Loadable loadable) {
        Chunk currentLoadable = this.currentLoadableHolder.chunk;
        notifyLoadCanceled(currentLoadable.bytesLoaded());
        clearCurrentLoadable();
        if (this.state == 2) {
            restartFrom(this.pendingResetPositionUs);
            return;
        }
        this.sampleQueue.clear();
        this.mediaChunks.clear();
        clearCurrentLoadable();
        this.loadControl.trimAllocator();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Callback
    public void onLoadError(Loader.Loadable loadable, IOException e) {
        this.currentLoadableException = e;
        this.currentLoadableExceptionCount++;
        this.currentLoadableExceptionTimestamp = SystemClock.elapsedRealtime();
        notifyLoadError(e);
        this.chunkSource.onChunkLoadError(this.currentLoadableHolder.chunk, e);
        updateLoadControl();
    }

    protected void onSampleRead(MediaChunk mediaChunk, SampleHolder sampleHolder) {
    }

    private void restartFrom(long positionUs) {
        this.pendingResetPositionUs = positionUs;
        this.loadingFinished = false;
        if (this.loader.isLoading()) {
            this.loader.cancelLoading();
            return;
        }
        this.sampleQueue.clear();
        this.mediaChunks.clear();
        clearCurrentLoadable();
        updateLoadControl();
    }

    private void clearCurrentLoadable() {
        this.currentLoadableHolder.chunk = null;
        clearCurrentLoadableException();
    }

    private void clearCurrentLoadableException() {
        this.currentLoadableException = null;
        this.currentLoadableExceptionCount = 0;
        this.currentLoadableExceptionFatal = false;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    private void updateLoadControl() {
        long nextLoadPositionUs;
        if (this.currentLoadableExceptionFatal) {
            this.loadControl.update(this, this.downstreamPositionUs, -1L, false, true);
            return;
        }
        long now = SystemClock.elapsedRealtime();
        long nextLoadPositionUs2 = getNextLoadPositionUs();
        boolean isBackedOff = this.currentLoadableException != null;
        boolean loadingOrBackedOff = this.loader.isLoading() || isBackedOff;
        if (loadingOrBackedOff || ((this.currentLoadableHolder.chunk != null || nextLoadPositionUs2 == -1) && now - this.lastPerformedBufferOperation <= 2000)) {
            nextLoadPositionUs = nextLoadPositionUs2;
        } else {
            this.lastPerformedBufferOperation = now;
            this.currentLoadableHolder.queueSize = this.readOnlyMediaChunks.size();
            this.chunkSource.getChunkOperation(this.readOnlyMediaChunks, this.pendingResetPositionUs, this.downstreamPositionUs, this.currentLoadableHolder);
            boolean chunksDiscarded = discardUpstreamMediaChunks(this.currentLoadableHolder.queueSize);
            if (this.currentLoadableHolder.chunk == null) {
                nextLoadPositionUs = -1;
            } else if (chunksDiscarded) {
                nextLoadPositionUs = getNextLoadPositionUs();
            } else {
                nextLoadPositionUs = nextLoadPositionUs2;
            }
        }
        boolean nextLoader = this.loadControl.update(this, this.downstreamPositionUs, nextLoadPositionUs, loadingOrBackedOff, false);
        if (isBackedOff) {
            long elapsedMillis = now - this.currentLoadableExceptionTimestamp;
            if (elapsedMillis >= getRetryDelayMillis(this.currentLoadableExceptionCount)) {
                resumeFromBackOff();
                return;
            }
            return;
        }
        if (!this.loader.isLoading() && nextLoader) {
            maybeStartLoading();
        }
    }

    private long getNextLoadPositionUs() {
        if (isPendingReset()) {
            return this.pendingResetPositionUs;
        }
        BaseMediaChunk lastMediaChunk = this.mediaChunks.getLast();
        if (lastMediaChunk.isLastChunk) {
            return -1L;
        }
        return lastMediaChunk.endTimeUs;
    }

    private void resumeFromBackOff() {
        this.currentLoadableException = null;
        Chunk backedOffChunk = this.currentLoadableHolder.chunk;
        if (!isMediaChunk(backedOffChunk)) {
            this.currentLoadableHolder.queueSize = this.readOnlyMediaChunks.size();
            this.chunkSource.getChunkOperation(this.readOnlyMediaChunks, this.pendingResetPositionUs, this.downstreamPositionUs, this.currentLoadableHolder);
            discardUpstreamMediaChunks(this.currentLoadableHolder.queueSize);
            if (this.currentLoadableHolder.chunk == backedOffChunk) {
                this.loader.startLoading(backedOffChunk, this);
                return;
            } else {
                notifyLoadCanceled(backedOffChunk.bytesLoaded());
                maybeStartLoading();
                return;
            }
        }
        if (backedOffChunk == this.mediaChunks.getFirst()) {
            this.loader.startLoading(backedOffChunk, this);
            return;
        }
        BaseMediaChunk removedChunk = this.mediaChunks.removeLast();
        Assertions.checkState(backedOffChunk == removedChunk);
        this.currentLoadableHolder.queueSize = this.readOnlyMediaChunks.size();
        this.chunkSource.getChunkOperation(this.readOnlyMediaChunks, this.pendingResetPositionUs, this.downstreamPositionUs, this.currentLoadableHolder);
        this.mediaChunks.add(removedChunk);
        if (this.currentLoadableHolder.chunk == backedOffChunk) {
            this.loader.startLoading(backedOffChunk, this);
            return;
        }
        notifyLoadCanceled(backedOffChunk.bytesLoaded());
        discardUpstreamMediaChunks(this.currentLoadableHolder.queueSize);
        clearCurrentLoadableException();
        maybeStartLoading();
    }

    private void maybeStartLoading() {
        Chunk currentLoadable = this.currentLoadableHolder.chunk;
        if (currentLoadable != null) {
            this.currentLoadStartTimeMs = SystemClock.elapsedRealtime();
            if (isMediaChunk(currentLoadable)) {
                BaseMediaChunk mediaChunk = (BaseMediaChunk) currentLoadable;
                mediaChunk.init(this.sampleQueue);
                this.mediaChunks.add(mediaChunk);
                if (isPendingReset()) {
                    this.pendingResetPositionUs = -1L;
                }
                notifyLoadStarted(mediaChunk.dataSpec.length, mediaChunk.type, mediaChunk.trigger, mediaChunk.format, mediaChunk.startTimeUs, mediaChunk.endTimeUs);
            } else {
                notifyLoadStarted(currentLoadable.dataSpec.length, currentLoadable.type, currentLoadable.trigger, currentLoadable.format, -1L, -1L);
            }
            this.loader.startLoading(currentLoadable, this);
        }
    }

    private boolean discardUpstreamMediaChunks(int queueLength) {
        if (this.mediaChunks.size() <= queueLength) {
            return false;
        }
        long startTimeUs = 0;
        long endTimeUs = this.mediaChunks.getLast().endTimeUs;
        BaseMediaChunk removed = null;
        while (this.mediaChunks.size() > queueLength) {
            BaseMediaChunk removed2 = this.mediaChunks.removeLast();
            removed = removed2;
            startTimeUs = removed.startTimeUs;
        }
        this.sampleQueue.discardUpstreamSamples(removed.getFirstSampleIndex());
        notifyUpstreamDiscarded(startTimeUs, endTimeUs);
        return true;
    }

    private boolean isMediaChunk(Chunk chunk) {
        return chunk instanceof BaseMediaChunk;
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
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.chunk.ChunkSampleSource.1
                @Override // java.lang.Runnable
                public void run() {
                    ChunkSampleSource.this.eventListener.onLoadStarted(ChunkSampleSource.this.eventSourceId, length, type, trigger, format, ChunkSampleSource.this.usToMs(mediaStartTimeUs), ChunkSampleSource.this.usToMs(mediaEndTimeUs));
                }
            });
        }
    }

    private void notifyLoadCompleted(final long bytesLoaded, final int type, final int trigger, final Format format, final long mediaStartTimeUs, final long mediaEndTimeUs, final long elapsedRealtimeMs, final long loadDurationMs) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.chunk.ChunkSampleSource.2
                @Override // java.lang.Runnable
                public void run() {
                    ChunkSampleSource.this.eventListener.onLoadCompleted(ChunkSampleSource.this.eventSourceId, bytesLoaded, type, trigger, format, ChunkSampleSource.this.usToMs(mediaStartTimeUs), ChunkSampleSource.this.usToMs(mediaEndTimeUs), elapsedRealtimeMs, loadDurationMs);
                }
            });
        }
    }

    private void notifyLoadCanceled(final long bytesLoaded) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.chunk.ChunkSampleSource.3
                @Override // java.lang.Runnable
                public void run() {
                    ChunkSampleSource.this.eventListener.onLoadCanceled(ChunkSampleSource.this.eventSourceId, bytesLoaded);
                }
            });
        }
    }

    private void notifyLoadError(final IOException e) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.chunk.ChunkSampleSource.4
                @Override // java.lang.Runnable
                public void run() {
                    ChunkSampleSource.this.eventListener.onLoadError(ChunkSampleSource.this.eventSourceId, e);
                }
            });
        }
    }

    private void notifyUpstreamDiscarded(final long mediaStartTimeUs, final long mediaEndTimeUs) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.chunk.ChunkSampleSource.5
                @Override // java.lang.Runnable
                public void run() {
                    ChunkSampleSource.this.eventListener.onUpstreamDiscarded(ChunkSampleSource.this.eventSourceId, ChunkSampleSource.this.usToMs(mediaStartTimeUs), ChunkSampleSource.this.usToMs(mediaEndTimeUs));
                }
            });
        }
    }

    private void notifyDownstreamFormatChanged(final Format format, final int trigger, final long positionUs) {
        if (this.eventHandler != null && this.eventListener != null) {
            this.eventHandler.post(new Runnable() { // from class: com.google.android.bee7.repackaged.exoplayer.chunk.ChunkSampleSource.6
                @Override // java.lang.Runnable
                public void run() {
                    ChunkSampleSource.this.eventListener.onDownstreamFormatChanged(ChunkSampleSource.this.eventSourceId, format, trigger, ChunkSampleSource.this.usToMs(positionUs));
                }
            });
        }
    }
}
