package com.google.android.bee7.repackaged.exoplayer.chunk;

import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.TrackInfo;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface ChunkSource {
    void continueBuffering(long j);

    void disable(List<? extends MediaChunk> list);

    void enable();

    void getChunkOperation(List<? extends MediaChunk> list, long j, long j2, ChunkOperationHolder chunkOperationHolder);

    IOException getError();

    void getMaxVideoDimensions(MediaFormat mediaFormat);

    TrackInfo getTrackInfo();

    void onChunkLoadCompleted(Chunk chunk);

    void onChunkLoadError(Chunk chunk, Exception exc);
}
