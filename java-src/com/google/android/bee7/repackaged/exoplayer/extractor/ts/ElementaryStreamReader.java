package com.google.android.bee7.repackaged.exoplayer.extractor.ts;

import com.google.android.bee7.repackaged.exoplayer.extractor.TrackOutput;
import com.google.android.bee7.repackaged.exoplayer.util.ParsableByteArray;

/* JADX INFO: loaded from: classes2.dex */
abstract class ElementaryStreamReader {
    protected final TrackOutput output;

    public abstract void consume(ParsableByteArray parsableByteArray, long j, boolean z);

    public abstract void packetFinished();

    public abstract void seek();

    protected ElementaryStreamReader(TrackOutput output) {
        this.output = output;
    }
}
