package okio.hyprmx;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
final class b implements BufferedSink {
    public final Buffer a = new Buffer();
    public final Sink b;
    boolean c;

    b(Sink sink) {
        if (sink == null) {
            throw new NullPointerException("sink == null");
        }
        this.b = sink;
    }

    @Override // okio.hyprmx.BufferedSink, okio.hyprmx.BufferedSource
    public final Buffer buffer() {
        return this.a;
    }

    @Override // okio.hyprmx.Sink
    public final void write(Buffer source, long byteCount) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(source, byteCount);
        emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink write(ByteString byteString) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(byteString);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeUtf8(String string) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeUtf8(string);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeUtf8(String string, int beginIndex, int endIndex) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeUtf8(string, beginIndex, endIndex);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeUtf8CodePoint(int codePoint) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeUtf8CodePoint(codePoint);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeString(String string, Charset charset) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeString(string, charset);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeString(String string, int beginIndex, int endIndex, Charset charset) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeString(string, beginIndex, endIndex, charset);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink write(byte[] source) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(source);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink write(byte[] source, int offset, int byteCount) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(source, offset, byteCount);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final long writeAll(Source source) throws IOException {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = source.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j2 != -1) {
                j += j2;
                emitCompleteSegments();
            } else {
                return j;
            }
        }
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink write(Source source, long byteCount) throws IOException {
        while (byteCount > 0) {
            long j = source.read(this.a, byteCount);
            if (j == -1) {
                throw new EOFException();
            }
            byteCount -= j;
            emitCompleteSegments();
        }
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeByte(int b) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeByte(b);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeShort(int s) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeShort(s);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeShortLe(int s) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeShortLe(s);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeInt(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeInt(i);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeIntLe(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeIntLe(i);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeLong(long v) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeLong(v);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeLongLe(long v) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeLongLe(v);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeDecimalLong(long v) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeDecimalLong(v);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink writeHexadecimalUnsignedLong(long v) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeHexadecimalUnsignedLong(v);
        return emitCompleteSegments();
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink emitCompleteSegments() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jCompleteSegmentByteCount = this.a.completeSegmentByteCount();
        if (jCompleteSegmentByteCount > 0) {
            this.b.write(this.a, jCompleteSegmentByteCount);
        }
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink emit() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long size = this.a.size();
        if (size > 0) {
            this.b.write(this.a, size);
        }
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final OutputStream outputStream() {
        return new OutputStream() { // from class: okio.hyprmx.b.1
            @Override // java.io.OutputStream
            public final void write(int b) throws IOException {
                if (b.this.c) {
                    throw new IOException("closed");
                }
                b.this.a.writeByte((int) ((byte) b));
                b.this.emitCompleteSegments();
            }

            @Override // java.io.OutputStream
            public final void write(byte[] data, int offset, int byteCount) throws IOException {
                if (b.this.c) {
                    throw new IOException("closed");
                }
                b.this.a.write(data, offset, byteCount);
                b.this.emitCompleteSegments();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() throws IOException {
                if (!b.this.c) {
                    b.this.flush();
                }
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws Throwable {
                b.this.close();
            }

            public final String toString() {
                return b.this + ".outputStream()";
            }
        };
    }

    @Override // okio.hyprmx.BufferedSink, okio.hyprmx.Sink, java.io.Flushable
    public final void flush() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b > 0) {
            this.b.write(this.a, this.a.b);
        }
        this.b.flush();
    }

    @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (!this.c) {
            Throwable th = null;
            try {
                if (this.a.b > 0) {
                    this.b.write(this.a, this.a.b);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.b.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.c = true;
            if (th != null) {
                g.a(th);
            }
        }
    }

    @Override // okio.hyprmx.Sink
    public final Timeout timeout() {
        return this.b.timeout();
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }
}
