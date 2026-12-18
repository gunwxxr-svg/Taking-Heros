package com.google.android.bee7.repackaged.exoplayer.extractor.ts;

import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.extractor.TrackOutput;
import com.google.android.bee7.repackaged.exoplayer.util.ParsableByteArray;

/* JADX INFO: loaded from: classes4.dex */
class Id3Reader extends ElementaryStreamReader {
    private int sampleSize;
    private long sampleTimeUs;
    private boolean writingSample;

    public Id3Reader(TrackOutput output) {
        super(output);
        output.format(MediaFormat.createId3Format());
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
        this.writingSample = false;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray data, long pesTimeUs, boolean startOfPacket) {
        if (startOfPacket) {
            this.writingSample = true;
            this.sampleTimeUs = pesTimeUs;
            this.sampleSize = 0;
        }
        if (this.writingSample) {
            this.sampleSize += data.bytesLeft();
            this.output.sampleData(data, data.bytesLeft());
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
        this.output.sampleMetadata(this.sampleTimeUs, 1, this.sampleSize, 0, null);
        this.writingSample = false;
    }
}
