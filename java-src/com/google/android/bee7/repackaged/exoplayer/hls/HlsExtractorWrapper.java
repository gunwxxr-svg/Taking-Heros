package com.google.android.bee7.repackaged.exoplayer.hls;

import android.util.SparseArray;
import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.SampleHolder;
import com.google.android.bee7.repackaged.exoplayer.chunk.Format;
import com.google.android.bee7.repackaged.exoplayer.extractor.DefaultTrackOutput;
import com.google.android.bee7.repackaged.exoplayer.extractor.Extractor;
import com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorInput;
import com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorOutput;
import com.google.android.bee7.repackaged.exoplayer.extractor.SeekMap;
import com.google.android.bee7.repackaged.exoplayer.extractor.TrackOutput;
import com.google.android.bee7.repackaged.exoplayer.upstream.Allocator;
import com.google.android.bee7.repackaged.exoplayer.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class HlsExtractorWrapper implements ExtractorOutput {
    private Allocator allocator;
    private final Extractor extractor;
    public final Format format;
    private boolean prepared;
    private final SparseArray<DefaultTrackOutput> sampleQueues = new SparseArray<>();
    private final boolean shouldSpliceIn;
    private boolean spliceConfigured;
    public final long startTimeUs;
    private volatile boolean tracksBuilt;
    public final int trigger;

    public HlsExtractorWrapper(int trigger, Format format, long startTimeUs, Extractor extractor, boolean shouldSpliceIn) {
        this.trigger = trigger;
        this.format = format;
        this.startTimeUs = startTimeUs;
        this.extractor = extractor;
        this.shouldSpliceIn = shouldSpliceIn;
    }

    public void init(Allocator allocator) {
        this.allocator = allocator;
        this.extractor.init(this);
    }

    public final void configureSpliceTo(HlsExtractorWrapper nextExtractor) {
        if (!this.spliceConfigured && nextExtractor.shouldSpliceIn && nextExtractor.isPrepared()) {
            boolean spliceConfigured = true;
            int trackCount = getTrackCount();
            for (int i = 0; i < trackCount; i++) {
                DefaultTrackOutput currentSampleQueue = this.sampleQueues.valueAt(i);
                DefaultTrackOutput nextSampleQueue = nextExtractor.sampleQueues.valueAt(i);
                spliceConfigured &= currentSampleQueue.configureSpliceTo(nextSampleQueue);
            }
            this.spliceConfigured = spliceConfigured;
        }
    }

    public int getTrackCount() {
        return this.sampleQueues.size();
    }

    public MediaFormat getMediaFormat(int track) {
        return this.sampleQueues.valueAt(track).getFormat();
    }

    public boolean isPrepared() {
        if (!this.prepared && this.tracksBuilt) {
            for (int i = 0; i < this.sampleQueues.size(); i++) {
                if (!this.sampleQueues.valueAt(i).hasFormat()) {
                    return false;
                }
            }
            this.prepared = true;
        }
        return this.prepared;
    }

    public void clear() {
        for (int i = 0; i < this.sampleQueues.size(); i++) {
            this.sampleQueues.valueAt(i).clear();
        }
    }

    public long getLargestParsedTimestampUs() {
        long largestParsedTimestampUs = Long.MIN_VALUE;
        for (int i = 0; i < this.sampleQueues.size(); i++) {
            largestParsedTimestampUs = Math.max(largestParsedTimestampUs, this.sampleQueues.valueAt(i).getLargestParsedTimestampUs());
        }
        return largestParsedTimestampUs;
    }

    public boolean getSample(int track, SampleHolder holder) {
        Assertions.checkState(isPrepared());
        return this.sampleQueues.valueAt(track).getSample(holder);
    }

    public void discardUntil(int track, long timeUs) {
        Assertions.checkState(isPrepared());
        this.sampleQueues.valueAt(track).discardUntil(timeUs);
    }

    public boolean hasSamples(int track) {
        Assertions.checkState(isPrepared());
        return !this.sampleQueues.valueAt(track).isEmpty();
    }

    public int read(ExtractorInput input) throws InterruptedException, IOException {
        int result = this.extractor.read(input, null);
        Assertions.checkState(result != 1);
        return result;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorOutput
    public TrackOutput track(int id) {
        DefaultTrackOutput sampleQueue = new DefaultTrackOutput(this.allocator);
        this.sampleQueues.put(id, sampleQueue);
        return sampleQueue;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorOutput
    public void endTracks() {
        this.tracksBuilt = true;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorOutput
    public void seekMap(SeekMap seekMap) {
    }
}
