package com.outfit7.jpeg2avi;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
class StreamHeader {
    int bufferSize;
    String codec;
    int dataLength;
    int dataRate;
    String dataType;
    int flags;
    int initialFrames;
    int priority;
    int quality;
    int sampleSize;
    int startTime;
    int timeScale;

    StreamHeader() {
    }

    public void write(RandomAccessFile out) throws IOException {
        out.writeBytes("strh");
        long marker = out.getFilePointer();
        Util.writeInt(out, 0);
        out.writeBytes(this.dataType);
        out.writeBytes(this.codec);
        Util.writeInt(out, this.flags);
        Util.writeInt(out, this.priority);
        Util.writeInt(out, this.initialFrames);
        Util.writeInt(out, this.timeScale);
        Util.writeInt(out, this.dataRate);
        Util.writeInt(out, this.startTime);
        Util.writeInt(out, this.dataLength);
        Util.writeInt(out, this.bufferSize);
        Util.writeInt(out, this.quality);
        Util.writeInt(out, this.sampleSize);
        Util.writeInt(out, 0);
        Util.writeInt(out, 0);
        long t = out.getFilePointer();
        out.seek(marker);
        Util.writeInt(out, (int) ((t - marker) - 4));
        out.seek(t);
    }
}
