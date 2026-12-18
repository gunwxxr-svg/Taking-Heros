package iqzone;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MarkableInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
final class kc extends InputStream {
    private final InputStream a;
    private long b;
    private long c;
    private long d;
    private long e;

    public kc(InputStream in) {
        this(in, 4096);
    }

    public kc(InputStream in, int size) {
        this.e = -1L;
        this.a = in.markSupported() ? in : new BufferedInputStream(in, size);
    }

    @Override // java.io.InputStream
    public void mark(int readLimit) {
        this.e = a(readLimit);
    }

    public long a(int readLimit) {
        long offsetLimit = this.b + ((long) readLimit);
        if (this.d < offsetLimit) {
            b(offsetLimit);
        }
        return this.b;
    }

    private void b(long limit) {
        try {
            if (this.c < this.b && this.b <= this.d) {
                this.a.reset();
                this.a.mark((int) (limit - this.c));
                a(this.c, this.b);
            } else {
                this.c = this.b;
                this.a.mark((int) (limit - this.b));
            }
            this.d = limit;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to mark: " + e);
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        a(this.e);
    }

    public void a(long token) throws IOException {
        if (this.b > this.d || token < this.c) {
            throw new IOException("Cannot reset");
        }
        this.a.reset();
        a(this.c, token);
        this.b = token;
    }

    private void a(long current, long target) throws IOException {
        while (current < target) {
            long skipped = this.a.skip(target - current);
            if (skipped == 0) {
                if (read() != -1) {
                    skipped = 1;
                } else {
                    return;
                }
            }
            current += skipped;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int result = this.a.read();
        if (result != -1) {
            this.b++;
        }
        return result;
    }

    @Override // java.io.InputStream
    public int read(byte[] buffer) throws IOException {
        int count = this.a.read(buffer);
        if (count != -1) {
            this.b += (long) count;
        }
        return count;
    }

    @Override // java.io.InputStream
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int count = this.a.read(buffer, offset, length);
        if (count != -1) {
            this.b += (long) count;
        }
        return count;
    }

    @Override // java.io.InputStream
    public long skip(long byteCount) throws IOException {
        long skipped = this.a.skip(byteCount);
        this.b += skipped;
        return skipped;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.a.markSupported();
    }
}
