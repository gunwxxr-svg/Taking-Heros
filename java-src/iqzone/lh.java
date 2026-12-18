package iqzone;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: WrappingInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class lh extends InputStream {
    private InputStream a;

    public lh(InputStream toWrap) {
        if (toWrap == null) {
            throw new NullPointerException("ToWrap must not be null");
        }
        this.a = toWrap;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.a.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] b) throws IOException {
        return this.a.read(b);
    }

    @Override // java.io.InputStream
    public int read(byte[] b, int off, int len) throws IOException {
        return this.a.read(b, off, len);
    }

    @Override // java.io.InputStream
    public long skip(long n) throws IOException {
        return this.a.skip(n);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
        this.a = new InputStream() { // from class: iqzone.lh.1
            @Override // java.io.InputStream
            public int read() throws IOException {
                return 0;
            }
        };
    }

    @Override // java.io.InputStream
    public synchronized void mark(int readlimit) {
        this.a.mark(readlimit);
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.a.reset();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.a.markSupported();
    }
}
