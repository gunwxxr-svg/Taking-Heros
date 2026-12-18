package com.google.android.bee7.repackaged.exoplayer.chunk;

import com.google.android.bee7.repackaged.exoplayer.upstream.DataSource;
import com.google.android.bee7.repackaged.exoplayer.upstream.DataSpec;
import com.google.android.bee7.repackaged.exoplayer.util.Assertions;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaChunk extends Chunk {
    public final int chunkIndex;
    public final long endTimeUs;
    public final boolean isLastChunk;
    public final long startTimeUs;

    public MediaChunk(DataSource dataSource, DataSpec dataSpec, int trigger, Format format, long startTimeUs, long endTimeUs, int chunkIndex, boolean isLastChunk) {
        super(dataSource, dataSpec, 1, trigger, format);
        Assertions.checkNotNull(format);
        this.startTimeUs = startTimeUs;
        this.endTimeUs = endTimeUs;
        this.chunkIndex = chunkIndex;
        this.isLastChunk = isLastChunk;
    }
}
