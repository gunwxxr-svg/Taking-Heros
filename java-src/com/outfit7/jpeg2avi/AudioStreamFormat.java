package com.outfit7.jpeg2avi;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
class AudioStreamFormat {
    short bitsPerSample;
    short blockAlign;
    int bytesPerSecond;
    short channels;
    short formatType;
    int sampleRate;
    short size;

    AudioStreamFormat() {
    }

    public void write(RandomAccessFile out) throws IOException {
        out.writeBytes("strf");
        long marker = out.getFilePointer();
        Util.writeInt(out, 0);
        Util.writeShort(out, this.formatType);
        Util.writeShort(out, this.channels);
        Util.writeInt(out, this.sampleRate);
        Util.writeInt(out, this.bytesPerSecond);
        Util.writeShort(out, this.blockAlign);
        Util.writeShort(out, this.bitsPerSample);
        Util.writeShort(out, this.size);
        long t = out.getFilePointer();
        out.seek(marker);
        Util.writeInt(out, (int) ((t - marker) - 4));
        out.seek(t);
    }
}
