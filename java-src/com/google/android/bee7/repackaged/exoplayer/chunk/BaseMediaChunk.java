package com.google.android.bee7.repackaged.exoplayer.chunk;

import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.extractor.DefaultTrackOutput;
import com.google.android.bee7.repackaged.exoplayer.upstream.DataSource;
import com.google.android.bee7.repackaged.exoplayer.upstream.DataSpec;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseMediaChunk extends MediaChunk {
    private int firstSampleIndex;
    public final boolean isFormatFinal;
    private DefaultTrackOutput output;

    public abstract MediaFormat getMediaFormat();

    public BaseMediaChunk(DataSource dataSource, DataSpec dataSpec, int trigger, Format format, long startTimeUs, long endTimeUs, int chunkIndex, boolean isLastChunk, boolean isFormatFinal) {
        super(dataSource, dataSpec, trigger, format, startTimeUs, endTimeUs, chunkIndex, isLastChunk);
        this.isFormatFinal = isFormatFinal;
    }

    public void init(DefaultTrackOutput output) {
        this.output = output;
        this.firstSampleIndex = output.getWriteIndex();
    }

    public final int getFirstSampleIndex() {
        return this.firstSampleIndex;
    }

    protected final DefaultTrackOutput getOutput() {
        return this.output;
    }
}
