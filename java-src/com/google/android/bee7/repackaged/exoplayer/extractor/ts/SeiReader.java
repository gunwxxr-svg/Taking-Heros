package com.google.android.bee7.repackaged.exoplayer.extractor.ts;

import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.extractor.TrackOutput;
import com.google.android.bee7.repackaged.exoplayer.util.ParsableByteArray;

/* JADX INFO: loaded from: classes2.dex */
class SeiReader extends ElementaryStreamReader {
    public SeiReader(TrackOutput output) {
        super(output);
        output.format(MediaFormat.createEia608Format());
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray seiBuffer, long pesTimeUs, boolean startOfPacket) {
        int b;
        int b2;
        seiBuffer.skipBytes(4);
        while (seiBuffer.bytesLeft() > 1) {
            int payloadType = 0;
            do {
                b = seiBuffer.readUnsignedByte();
                payloadType += b;
            } while (b == 255);
            int payloadSize = 0;
            do {
                b2 = seiBuffer.readUnsignedByte();
                payloadSize += b2;
            } while (b2 == 255);
            seiBuffer.skipBytes(payloadSize);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }
}
