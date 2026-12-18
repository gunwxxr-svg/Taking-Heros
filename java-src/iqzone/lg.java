package iqzone;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: SizeCountingInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
public class lg extends lh {
    private long a;

    public lg(InputStream toWrap) {
        super(toWrap);
    }

    @Override // iqzone.lh, java.io.InputStream
    public int read() throws IOException {
        int returnVal = super.read();
        this.a++;
        return returnVal;
    }

    @Override // iqzone.lh, java.io.InputStream
    public int read(byte[] b) throws IOException {
        int returnVal = super.read(b);
        this.a += (long) returnVal;
        return returnVal;
    }

    @Override // iqzone.lh, java.io.InputStream
    public int read(byte[] b, int off, int len) throws IOException {
        int returnVal = super.read(b, off, len);
        this.a += (long) returnVal;
        return returnVal;
    }

    @Override // iqzone.lh, java.io.InputStream
    public long skip(long n) throws IOException {
        long returnVal = super.skip(n);
        this.a += returnVal;
        return returnVal;
    }

    public long a() {
        return this.a;
    }
}
