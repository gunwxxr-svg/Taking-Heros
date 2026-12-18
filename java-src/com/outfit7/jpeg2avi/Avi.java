package com.outfit7.jpeg2avi;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public class Avi {
    AudioStreamFormat audioStreamFormat;
    StreamHeader audioStreamHeader;
    AviHeader aviHeader = new AviHeader();
    long marker;
    int offsetCount;
    int[] offsets;
    int offsetsLen;
    int offsetsPtr;
    long offsetsStart;
    RandomAccessFile out;
    VideoStreamFormat videoStreamFormat;
    StreamHeader videoStreamHeader;

    public Avi(String filename, int width, int height, String fourcc, int fps, AviAudio audio) throws Exception {
        this.out = new RandomAccessFile(filename, "rw");
        this.aviHeader.timeDelay = 1000000 / fps;
        this.aviHeader.dataRate = width * height * 3;
        this.aviHeader.flags = 16;
        this.aviHeader.dataStreams = audio == null ? 1 : 2;
        this.aviHeader.numberOfFrames = 0;
        this.aviHeader.width = width;
        this.aviHeader.height = height;
        this.aviHeader.bufferSize = width * height * 3;
        this.videoStreamHeader = new StreamHeader();
        this.videoStreamHeader.dataType = "vids";
        this.videoStreamHeader.codec = fourcc;
        this.videoStreamHeader.timeScale = 1;
        this.videoStreamHeader.dataRate = fps;
        this.videoStreamHeader.bufferSize = width * height * 3;
        this.videoStreamHeader.dataLength = 0;
        this.videoStreamFormat = new VideoStreamFormat();
        this.videoStreamFormat.headerSize = 40;
        this.videoStreamFormat.width = width;
        this.videoStreamFormat.height = height;
        this.videoStreamFormat.numPlanes = (short) 1;
        this.videoStreamFormat.bitsPerPixel = (short) 24;
        this.videoStreamFormat.compressionType = (fourcc.codePointAt(3) << 24) + (fourcc.codePointAt(2) << 16) + (fourcc.codePointAt(1) << 8) + fourcc.codePointAt(0);
        this.videoStreamFormat.imageSize = width * height * 3;
        this.videoStreamFormat.colorsUsed = 0;
        this.videoStreamFormat.colorsImportant = 0;
        this.videoStreamFormat.palette = null;
        this.videoStreamFormat.paletteCount = 0;
        if (this.aviHeader.dataStreams == 2) {
            this.audioStreamHeader = new StreamHeader();
            this.audioStreamHeader.dataType = "auds";
            this.audioStreamHeader.codec = "\u0001\u0000\u0000\u0000";
            this.audioStreamHeader.timeScale = 1;
            this.audioStreamHeader.dataRate = audio.samplesPerSecond;
            this.audioStreamHeader.bufferSize = audio.channels * (audio.bits / 8) * audio.samplesPerSecond;
            this.audioStreamHeader.quality = -1;
            this.audioStreamHeader.sampleSize = (audio.bits / 8) * audio.channels;
            this.audioStreamFormat = new AudioStreamFormat();
            this.audioStreamFormat.formatType = (short) 1;
            this.audioStreamFormat.channels = (short) audio.channels;
            this.audioStreamFormat.sampleRate = audio.samplesPerSecond;
            this.audioStreamFormat.bytesPerSecond = audio.channels * (audio.bits / 8) * audio.samplesPerSecond;
            this.audioStreamFormat.blockAlign = (short) (audio.channels * (audio.bits / 8));
            this.audioStreamFormat.bitsPerSample = (short) audio.bits;
            this.audioStreamFormat.size = (short) 0;
        }
        this.out.writeBytes("RIFF");
        Util.writeInt(this.out, 0);
        this.out.writeBytes("AVI ");
        writeHeaderChunk();
        this.out.writeBytes("LIST");
        this.marker = this.out.getFilePointer();
        Util.writeInt(this.out, 0);
        this.out.writeBytes("movi");
        this.offsetsLen = 1024;
        this.offsets = new int[this.offsetsLen];
        this.offsetsPtr = 0;
    }

    public void addFrame(byte[] buffer, int len) throws IOException {
        this.offsetCount++;
        this.videoStreamHeader.dataLength++;
        int maxiPad = len % 4;
        if (maxiPad > 0) {
            maxiPad = 4 - maxiPad;
        }
        if (this.offsetCount >= this.offsetsLen) {
            this.offsetsLen += 1024;
            int[] offsetsNew = new int[this.offsetsLen];
            System.arraycopy(this.offsets, 0, offsetsNew, 0, this.offsets.length);
            this.offsets = offsetsNew;
        }
        int[] iArr = this.offsets;
        int i = this.offsetsPtr;
        this.offsetsPtr = i + 1;
        iArr[i] = len + maxiPad;
        this.out.writeBytes("00dc");
        Util.writeInt(this.out, len + maxiPad);
        this.out.write(buffer, 0, len);
        for (int i2 = 0; i2 < maxiPad; i2++) {
            this.out.write(0);
        }
    }

    public void addAudio(byte[] buffer, int length) throws IOException {
        this.offsetCount++;
        int maxiPad = length % 4;
        if (maxiPad > 0) {
            maxiPad = 4 - maxiPad;
        }
        if (this.offsetCount >= this.offsetsLen) {
            this.offsetsLen += 1024;
            int[] offsetsNew = new int[this.offsetsLen];
            System.arraycopy(this.offsets, 0, offsetsNew, 0, this.offsets.length);
            this.offsets = offsetsNew;
        }
        int[] iArr = this.offsets;
        int i = this.offsetsPtr;
        this.offsetsPtr = i + 1;
        iArr[i] = (length + maxiPad) | Integer.MIN_VALUE;
        this.out.writeBytes("01wb");
        Util.writeInt(this.out, length + maxiPad);
        this.out.write(buffer, 0, length);
        for (int i2 = 0; i2 < maxiPad; i2++) {
            this.out.write(0);
        }
        this.audioStreamHeader.dataLength += length + maxiPad;
    }

    public void close() throws IOException {
        long t = this.out.getFilePointer();
        this.out.seek(this.marker);
        Util.writeInt(this.out, (int) ((t - this.marker) - 4));
        this.out.seek(t);
        writeIndex();
        this.offsets = null;
        this.aviHeader.numberOfFrames = this.videoStreamHeader.dataLength;
        long t2 = this.out.getFilePointer();
        this.out.seek(12L);
        writeHeaderChunk();
        this.out.seek(t2);
        long t3 = this.out.getFilePointer();
        this.out.seek(4L);
        Util.writeInt(this.out, (int) (t3 - 8));
        this.out.seek(t3);
        this.videoStreamFormat.palette = null;
        this.out.close();
    }

    private void writeJunkChunk() throws IOException {
        this.out.writeBytes("JUNK");
        long marker = this.out.getFilePointer();
        Util.writeInt(this.out, 0);
        int r = (int) (PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM - this.out.getFilePointer());
        int len = "JUNK IN THE CHUNK! ".length();
        int t = 0;
        int p = 0;
        while (t < r) {
            int p2 = p + 1;
            this.out.write("JUNK IN THE CHUNK! ".charAt(p));
            if (p2 >= len) {
                p2 = 0;
            }
            t++;
            p = p2;
        }
        long t2 = this.out.getFilePointer();
        this.out.seek(marker);
        Util.writeInt(this.out, (int) ((t2 - marker) - 4));
        this.out.seek(t2);
    }

    private void writeHeaderChunk() throws IOException {
        this.out.writeBytes("LIST");
        long marker = this.out.getFilePointer();
        Util.writeInt(this.out, 0);
        this.out.writeBytes("hdrl");
        this.aviHeader.write(this.out);
        this.out.writeBytes("LIST");
        long subMarker = this.out.getFilePointer();
        Util.writeInt(this.out, 0);
        this.out.writeBytes("strl");
        this.videoStreamHeader.write(this.out);
        this.videoStreamFormat.write(this.out);
        long t = this.out.getFilePointer();
        this.out.seek(subMarker);
        Util.writeInt(this.out, (int) ((t - subMarker) - 4));
        this.out.seek(t);
        if (this.aviHeader.dataStreams == 2) {
            this.out.writeBytes("LIST");
            long subMarker2 = this.out.getFilePointer();
            Util.writeInt(this.out, 0);
            this.out.writeBytes("strl");
            this.audioStreamHeader.write(this.out);
            this.audioStreamFormat.write(this.out);
            long t2 = this.out.getFilePointer();
            this.out.seek(subMarker2);
            Util.writeInt(this.out, (int) ((t2 - subMarker2) - 4));
            this.out.seek(t2);
        }
        long t3 = this.out.getFilePointer();
        this.out.seek(marker);
        Util.writeInt(this.out, (int) ((t3 - marker) - 4));
        this.out.seek(t3);
        writeJunkChunk();
    }

    private int writeIndex() throws IOException {
        int offset = 4;
        if (this.offsets == null) {
            return -1;
        }
        this.out.writeBytes("idx1");
        long marker = this.out.getFilePointer();
        Util.writeInt(this.out, 0);
        int count = this.offsetCount;
        for (int i = 0; i < count; i++) {
            if ((this.offsets[i] & Integer.MIN_VALUE) == 0) {
                Util.writeChars(this.out, "00dc");
            } else {
                Util.writeChars(this.out, "01wb");
                int[] iArr = this.offsets;
                iArr[i] = iArr[i] & Integer.MAX_VALUE;
            }
            Util.writeInt(this.out, 16);
            Util.writeInt(this.out, offset);
            Util.writeInt(this.out, this.offsets[i]);
            offset += this.offsets[i] + 8;
        }
        long t = this.out.getFilePointer();
        this.out.seek(marker);
        Util.writeInt(this.out, (int) ((t - marker) - 4));
        this.out.seek(t);
        return 0;
    }
}
