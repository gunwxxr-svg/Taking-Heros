package com.google.android.bee7.repackaged.exoplayer.extractor;

import com.google.android.bee7.repackaged.exoplayer.MediaFormat;
import com.google.android.bee7.repackaged.exoplayer.util.ParsableByteArray;

/* JADX INFO: loaded from: classes2.dex */
public interface TrackOutput {
    void format(MediaFormat mediaFormat);

    void sampleData(ParsableByteArray parsableByteArray, int i);

    void sampleMetadata(long j, int i, int i2, int i3, byte[] bArr);
}
