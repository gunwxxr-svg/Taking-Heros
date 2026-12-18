package com.outfit7.jpeg2avi;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes5.dex */
class AviHeader {
    int bufferSize;
    int dataLength;
    int dataRate;
    int dataStreams;
    int flags;
    int height;
    int initialFrames;
    int numberOfFrames;
    int playbackDataRate;
    int reserved;
    int startingTime;
    int timeDelay;
    int timeScale;
    int width;

    AviHeader() {
    }

    public void write(RandomAccessFile out) throws IOException {
        out.writeBytes("avih");
        long marker = out.getFilePointer();
        Util.writeInt(out, 0);
        Util.writeInt(out, this.timeDelay);
        Util.writeInt(out, this.dataRate);
        Util.writeInt(out, this.reserved);
        Util.writeInt(out, this.flags);
        Util.writeInt(out, this.numberOfFrames);
        Util.writeInt(out, this.initialFrames);
        Util.writeInt(out, this.dataStreams);
        Util.writeInt(out, this.bufferSize);
        Util.writeInt(out, this.width);
        Util.writeInt(out, this.height);
        Util.writeInt(out, this.timeScale);
        Util.writeInt(out, this.playbackDataRate);
        Util.writeInt(out, this.startingTime);
        Util.writeInt(out, this.dataLength);
        long t = out.getFilePointer();
        out.seek(marker);
        Util.writeInt(out, (int) ((t - marker) - 4));
        out.seek(t);
    }
}
