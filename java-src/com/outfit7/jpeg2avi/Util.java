package com.outfit7.jpeg2avi;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
class Util {
    Util() {
    }

    public static void writeInt(RandomAccessFile out, int n) throws IOException {
        out.write((byte) (n & 255));
        out.write((byte) ((n >> 8) & 255));
        out.write((byte) ((n >> 16) & 255));
        out.write((byte) ((n >> 24) & 255));
    }

    public static void writeShort(RandomAccessFile out, int n) throws IOException {
        out.write((byte) (n & 255));
        out.write((byte) ((n >> 8) & 255));
    }

    public static void writeChars(RandomAccessFile out, String s) throws IOException {
        out.writeBytes(s);
    }
}
