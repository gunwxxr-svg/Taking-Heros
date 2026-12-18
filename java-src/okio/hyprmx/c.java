package okio.hyprmx;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class c implements BufferedSource {
    public final Buffer a = new Buffer();
    public final Source b;
    boolean c;

    c(Source source) {
        if (source == null) {
            throw new NullPointerException("source == null");
        }
        this.b = source;
    }

    @Override // okio.hyprmx.BufferedSource
    public final Buffer buffer() {
        return this.a;
    }

    @Override // okio.hyprmx.Source
    public final long read(Buffer sink, long byteCount) throws IOException {
        if (sink == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + byteCount);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b == 0 && this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.a.read(sink, Math.min(byteCount, this.a.b));
    }

    @Override // okio.hyprmx.BufferedSource
    public final boolean exhausted() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.exhausted() && this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // okio.hyprmx.BufferedSource
    public final void require(long byteCount) throws IOException {
        if (!request(byteCount)) {
            throw new EOFException();
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final boolean request(long byteCount) throws IOException {
        if (byteCount < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + byteCount);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (this.a.b < byteCount) {
            if (this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.hyprmx.BufferedSource
    public final byte readByte() throws IOException {
        require(1L);
        return this.a.readByte();
    }

    @Override // okio.hyprmx.BufferedSource
    public final ByteString readByteString() throws IOException {
        this.a.writeAll(this.b);
        return this.a.readByteString();
    }

    @Override // okio.hyprmx.BufferedSource
    public final ByteString readByteString(long byteCount) throws IOException {
        require(byteCount);
        return this.a.readByteString(byteCount);
    }

    @Override // okio.hyprmx.BufferedSource
    public final int select(Options options) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iA = this.a.a(options);
            if (iA == -1) {
                return -1;
            }
            int size = options.a[iA].size();
            if (size <= this.a.b) {
                this.a.skip(size);
                return iA;
            }
        } while (this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return -1;
    }

    @Override // okio.hyprmx.BufferedSource
    public final byte[] readByteArray() throws IOException {
        this.a.writeAll(this.b);
        return this.a.readByteArray();
    }

    @Override // okio.hyprmx.BufferedSource
    public final byte[] readByteArray(long byteCount) throws IOException {
        require(byteCount);
        return this.a.readByteArray(byteCount);
    }

    @Override // okio.hyprmx.BufferedSource
    public final int read(byte[] sink) throws IOException {
        return read(sink, 0, sink.length);
    }

    @Override // okio.hyprmx.BufferedSource
    public final void readFully(byte[] sink) throws IOException {
        try {
            require(sink.length);
            this.a.readFully(sink);
        } catch (EOFException e) {
            int i = 0;
            while (this.a.b > 0) {
                int i2 = this.a.read(sink, i, (int) this.a.b);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
            throw e;
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final int read(byte[] sink, int offset, int byteCount) throws IOException {
        g.a(sink.length, offset, byteCount);
        if (this.a.b == 0 && this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.a.read(sink, offset, (int) Math.min(byteCount, this.a.b));
    }

    @Override // okio.hyprmx.BufferedSource
    public final void readFully(Buffer sink, long byteCount) throws IOException {
        try {
            require(byteCount);
            this.a.readFully(sink, byteCount);
        } catch (EOFException e) {
            sink.writeAll(this.a);
            throw e;
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readAll(Sink sink) throws IOException {
        if (sink == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j = 0;
        while (this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long jCompleteSegmentByteCount = this.a.completeSegmentByteCount();
            if (jCompleteSegmentByteCount > 0) {
                j += jCompleteSegmentByteCount;
                sink.write(this.a, jCompleteSegmentByteCount);
            }
        }
        if (this.a.size() > 0) {
            long size = j + this.a.size();
            sink.write(this.a, this.a.size());
            return size;
        }
        return j;
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readUtf8() throws IOException {
        this.a.writeAll(this.b);
        return this.a.readUtf8();
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readUtf8(long byteCount) throws IOException {
        require(byteCount);
        return this.a.readUtf8(byteCount);
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readString(Charset charset) throws IOException {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.a.writeAll(this.b);
        return this.a.readString(charset);
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readString(long byteCount, Charset charset) throws IOException {
        require(byteCount);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        return this.a.readString(byteCount, charset);
    }

    @Override // okio.hyprmx.BufferedSource
    @Nullable
    public final String readUtf8Line() throws IOException {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return this.a.a(jIndexOf);
        }
        if (this.a.b != 0) {
            return readUtf8(this.a.b);
        }
        return null;
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readUtf8LineStrict() throws IOException {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readUtf8LineStrict(long limit) throws IOException {
        if (limit < 0) {
            throw new IllegalArgumentException("limit < 0: " + limit);
        }
        long j = limit == Long.MAX_VALUE ? Long.MAX_VALUE : limit + 1;
        long jIndexOf = indexOf((byte) 10, 0L, j);
        if (jIndexOf != -1) {
            return this.a.a(jIndexOf);
        }
        if (j < Long.MAX_VALUE && request(j) && this.a.getByte(j - 1) == 13 && request(1 + j) && this.a.getByte(j) == 10) {
            return this.a.a(j);
        }
        Buffer buffer = new Buffer();
        this.a.copyTo(buffer, 0L, Math.min(32L, this.a.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.a.size(), limit) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    @Override // okio.hyprmx.BufferedSource
    public final int readUtf8CodePoint() throws IOException {
        require(1L);
        byte b = this.a.getByte(0L);
        if ((b & 224) == 192) {
            require(2L);
        } else if ((b & 240) == 224) {
            require(3L);
        } else if ((b & 248) == 240) {
            require(4L);
        }
        return this.a.readUtf8CodePoint();
    }

    @Override // okio.hyprmx.BufferedSource
    public final short readShort() throws IOException {
        require(2L);
        return this.a.readShort();
    }

    @Override // okio.hyprmx.BufferedSource
    public final short readShortLe() throws IOException {
        require(2L);
        return this.a.readShortLe();
    }

    @Override // okio.hyprmx.BufferedSource
    public final int readInt() throws IOException {
        require(4L);
        return this.a.readInt();
    }

    @Override // okio.hyprmx.BufferedSource
    public final int readIntLe() throws IOException {
        require(4L);
        return this.a.readIntLe();
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readLong() throws IOException {
        require(8L);
        return this.a.readLong();
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readLongLe() throws IOException {
        require(8L);
        return this.a.readLongLe();
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readDecimalLong() throws IOException {
        require(1L);
        for (int i = 0; request(i + 1); i++) {
            byte b = this.a.getByte(i);
            if ((b < 48 || b > 57) && (i != 0 || b != 45)) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(b)));
            }
        }
        return this.a.readDecimalLong();
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readHexadecimalUnsignedLong() throws IOException {
        require(1L);
        for (int i = 0; request(i + 1); i++) {
            byte b = this.a.getByte(i);
            if ((b < 48 || b > 57) && ((b < 97 || b > 102) && (b < 65 || b > 70))) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(b)));
            }
        }
        return this.a.readHexadecimalUnsignedLong();
    }

    @Override // okio.hyprmx.BufferedSource
    public final void skip(long byteCount) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (byteCount > 0) {
            if (this.a.b == 0 && this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(byteCount, this.a.size());
            this.a.skip(jMin);
            byteCount -= jMin;
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(byte b) throws IOException {
        return indexOf(b, 0L, Long.MAX_VALUE);
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(byte b, long fromIndex) throws IOException {
        return indexOf(b, fromIndex, Long.MAX_VALUE);
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(byte b, long fromIndex, long toIndex) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (fromIndex < 0 || toIndex < fromIndex) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(fromIndex), Long.valueOf(toIndex)));
        }
        while (fromIndex < toIndex) {
            long jIndexOf = this.a.indexOf(b, fromIndex, toIndex);
            if (jIndexOf == -1) {
                long j = this.a.b;
                if (j >= toIndex || this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1L;
                }
                fromIndex = Math.max(fromIndex, j);
            } else {
                return jIndexOf;
            }
        }
        return -1L;
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(ByteString bytes) throws IOException {
        return indexOf(bytes, 0L);
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(ByteString bytes, long fromIndex) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jIndexOf = this.a.indexOf(bytes, fromIndex);
            if (jIndexOf == -1) {
                long j = this.a.b;
                if (this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1L;
                }
                fromIndex = Math.max(fromIndex, (j - ((long) bytes.size())) + 1);
            } else {
                return jIndexOf;
            }
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOfElement(ByteString targetBytes) throws IOException {
        return indexOfElement(targetBytes, 0L);
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOfElement(ByteString targetBytes, long fromIndex) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jIndexOfElement = this.a.indexOfElement(targetBytes, fromIndex);
            if (jIndexOfElement == -1) {
                long j = this.a.b;
                if (this.b.read(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1L;
                }
                fromIndex = Math.max(fromIndex, j);
            } else {
                return jIndexOfElement;
            }
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final boolean rangeEquals(long offset, ByteString bytes) throws IOException {
        return rangeEquals(offset, bytes, 0, bytes.size());
    }

    @Override // okio.hyprmx.BufferedSource
    public final boolean rangeEquals(long offset, ByteString bytes, int bytesOffset, int byteCount) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (offset < 0 || bytesOffset < 0 || byteCount < 0 || bytes.size() - bytesOffset < byteCount) {
            return false;
        }
        for (int i = 0; i < byteCount; i++) {
            long j = ((long) i) + offset;
            if (!request(1 + j) || this.a.getByte(j) != bytes.getByte(bytesOffset + i)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.hyprmx.BufferedSource
    public final InputStream inputStream() {
        return new InputStream() { // from class: okio.hyprmx.c.1
            @Override // java.io.InputStream
            public final int read() throws IOException {
                if (c.this.c) {
                    throw new IOException("closed");
                }
                if (c.this.a.b == 0 && c.this.b.read(c.this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return c.this.a.readByte() & 255;
            }

            @Override // java.io.InputStream
            public final int read(byte[] data, int offset, int byteCount) throws IOException {
                if (c.this.c) {
                    throw new IOException("closed");
                }
                g.a(data.length, offset, byteCount);
                if (c.this.a.b == 0 && c.this.b.read(c.this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return c.this.a.read(data, offset, byteCount);
            }

            @Override // java.io.InputStream
            public final int available() throws IOException {
                if (c.this.c) {
                    throw new IOException("closed");
                }
                return (int) Math.min(c.this.a.b, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                c.this.close();
            }

            public final String toString() {
                return c.this + ".inputStream()";
            }
        };
    }

    @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.c) {
            this.c = true;
            this.b.close();
            this.a.clear();
        }
    }

    @Override // okio.hyprmx.Source
    public final Timeout timeout() {
        return this.b.timeout();
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }
}
