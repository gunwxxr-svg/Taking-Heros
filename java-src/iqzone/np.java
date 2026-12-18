package iqzone;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: compiled from: SeansStringReader.java */
/* JADX INFO: loaded from: classes4.dex */
public class np extends Reader {
    private String a;
    private int b;
    private int c;
    private int d;

    public np(String s) {
        super(new Object());
        this.c = 0;
        this.d = 0;
        this.a = s;
        this.b = s.length();
    }

    private void a() throws IOException {
        if (this.a == null) {
            throw new IOException("Stream closed");
        }
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        int iCharAt;
        synchronized (this.lock) {
            a();
            if (this.c >= this.b) {
                iCharAt = -1;
            } else {
                String str = this.a;
                int i = this.c;
                this.c = i + 1;
                iCharAt = str.charAt(i);
            }
        }
        return iCharAt;
    }

    @Override // java.io.Reader
    public int read(char[] cbuf, int off, int len) throws IOException {
        int n;
        synchronized (this.lock) {
            a();
            if (off < 0 || off > cbuf.length || len < 0 || off + len > cbuf.length || off + len < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (len == 0) {
                n = 0;
            } else if (this.c >= this.b) {
                n = -1;
            } else {
                n = Math.min(this.b - this.c, len);
                this.a.getChars(this.c, this.c + n, cbuf, off);
                this.c += n;
            }
            return n;
        }
    }

    @Override // java.io.Reader
    public long skip(long ns) throws IOException {
        long n;
        synchronized (this.lock) {
            a();
            if (this.c >= this.b) {
                n = 0;
            } else {
                n = Math.max(-this.c, Math.min(this.b - this.c, ns));
                this.c = (int) (((long) this.c) + n);
            }
        }
        return n;
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        synchronized (this.lock) {
            a();
        }
        return true;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public void mark(int readAheadLimit) throws IOException {
        if (readAheadLimit < 0) {
            throw new IllegalArgumentException("Read-ahead limit < 0");
        }
        synchronized (this.lock) {
            a();
            this.d = this.c;
        }
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        synchronized (this.lock) {
            a();
            this.c = this.d;
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a = null;
    }
}
