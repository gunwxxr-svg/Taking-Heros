package com.outfit7.jpeg2avi;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
class VideoStreamFormat {
    short bitsPerPixel;
    int colorsImportant;
    int colorsUsed;
    int compressionType;
    int headerSize;
    int height;
    int imageSize;
    short numPlanes;
    int[] palette;
    int paletteCount;
    int width;
    int xPelsPerMeter;
    int yPelsPerMeter;

    VideoStreamFormat() {
    }

    public void write(RandomAccessFile out) throws IOException {
        out.writeBytes("strf");
        long marker = out.getFilePointer();
        Util.writeInt(out, 0);
        Util.writeInt(out, this.headerSize);
        Util.writeInt(out, this.width);
        Util.writeInt(out, this.height);
        Util.writeShort(out, this.numPlanes);
        Util.writeShort(out, this.bitsPerPixel);
        Util.writeInt(out, this.compressionType);
        Util.writeInt(out, this.imageSize);
        Util.writeInt(out, this.xPelsPerMeter);
        Util.writeInt(out, this.yPelsPerMeter);
        Util.writeInt(out, this.colorsUsed);
        Util.writeInt(out, this.colorsImportant);
        if (this.colorsUsed != 0) {
            for (int i = 0; i < this.colorsUsed; i++) {
                out.write(this.palette[i] & 255);
                out.write((this.palette[i] >> 8) & 255);
                out.write((this.palette[i] >> 16) & 255);
                out.write(0);
            }
        }
        long t = out.getFilePointer();
        out.seek(marker);
        Util.writeInt(out, (int) ((t - marker) - 4));
        out.seek(t);
    }
}
