package com.google.android.bee7.repackaged.exoplayer.extractor.ts;

import com.google.android.bee7.repackaged.exoplayer.extractor.Extractor;
import com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorInput;
import com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorOutput;
import com.google.android.bee7.repackaged.exoplayer.extractor.PositionHolder;
import com.google.android.bee7.repackaged.exoplayer.extractor.SeekMap;
import com.google.android.bee7.repackaged.exoplayer.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class AdtsExtractor implements Extractor, SeekMap {
    private static final int MAX_PACKET_SIZE = 200;
    private AdtsReader adtsReader;
    private final long firstSampleTimestampUs;
    private final ParsableByteArray packetBuffer = new ParsableByteArray(200);
    private boolean firstPacket = true;

    public AdtsExtractor(long firstSampleTimestampUs) {
        this.firstSampleTimestampUs = firstSampleTimestampUs;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.Extractor
    public void init(ExtractorOutput output) {
        this.adtsReader = new AdtsReader(output.track(0));
        output.endTracks();
        output.seekMap(this);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.Extractor
    public void seek() {
        this.firstPacket = true;
        this.adtsReader.seek();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.Extractor
    public int read(ExtractorInput input, PositionHolder seekPosition) throws InterruptedException, IOException {
        int bytesRead = input.read(this.packetBuffer.data, 0, 200);
        if (bytesRead == -1) {
            return -1;
        }
        this.packetBuffer.setPosition(0);
        this.packetBuffer.setLimit(bytesRead);
        this.adtsReader.consume(this.packetBuffer, this.firstSampleTimestampUs, this.firstPacket);
        this.firstPacket = false;
        return 0;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
        return false;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.SeekMap
    public long getPosition(long timeUs) {
        return 0L;
    }
}
