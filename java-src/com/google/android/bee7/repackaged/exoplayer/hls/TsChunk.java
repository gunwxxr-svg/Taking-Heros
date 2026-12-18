package com.google.android.bee7.repackaged.exoplayer.hls;

import com.google.android.bee7.repackaged.exoplayer.chunk.Format;
import com.google.android.bee7.repackaged.exoplayer.chunk.MediaChunk;
import com.google.android.bee7.repackaged.exoplayer.extractor.DefaultExtractorInput;
import com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorInput;
import com.google.android.bee7.repackaged.exoplayer.upstream.DataSource;
import com.google.android.bee7.repackaged.exoplayer.upstream.DataSpec;
import com.google.android.bee7.repackaged.exoplayer.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class TsChunk extends MediaChunk {
    private int bytesLoaded;
    public final HlsExtractorWrapper extractorWrapper;
    private volatile boolean loadCanceled;

    public TsChunk(DataSource dataSource, DataSpec dataSpec, int trigger, Format format, long startTimeUs, long endTimeUs, int chunkIndex, boolean isLastChunk, HlsExtractorWrapper extractorWrapper) {
        super(buildDataSource(dataSource), dataSpec, trigger, format, startTimeUs, endTimeUs, chunkIndex, isLastChunk);
        this.extractorWrapper = extractorWrapper;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.chunk.Chunk
    public long bytesLoaded() {
        return this.bytesLoaded;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Loadable
    public void cancelLoad() {
        this.loadCanceled = true;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Loadable
    public boolean isLoadCanceled() {
        return this.loadCanceled;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.Loader.Loadable
    public void load() throws InterruptedException, IOException {
        DataSpec loadDataSpec = Util.getRemainderDataSpec(this.dataSpec, this.bytesLoaded);
        try {
            ExtractorInput input = new DefaultExtractorInput(this.dataSource, loadDataSpec.absoluteStreamPosition, this.dataSource.open(loadDataSpec));
            if (0 != 0) {
                input.skipFully(this.bytesLoaded);
            }
            int result = 0;
            while (result == 0) {
                try {
                    if (this.loadCanceled) {
                        break;
                    } else {
                        result = this.extractorWrapper.read(input);
                    }
                } catch (Throwable th) {
                    this.bytesLoaded = (int) (input.getPosition() - this.dataSpec.absoluteStreamPosition);
                    throw th;
                }
            }
            this.bytesLoaded = (int) (input.getPosition() - this.dataSpec.absoluteStreamPosition);
            this.dataSource.close();
        } catch (Throwable th2) {
            this.dataSource.close();
            throw th2;
        }
    }

    private static DataSource buildDataSource(DataSource dataSource) {
        return dataSource;
    }
}
