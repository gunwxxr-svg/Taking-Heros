package okio.hyprmx;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class Buffer implements Cloneable, BufferedSink, BufferedSource {
    private static final byte[] c = null;

    @Nullable
    d a;
    long b;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lokio/hyprmx/Buffer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;-><clinit>()V");
            safedk_Buffer_clinit_83125eb9a0e5807f45341668e48b5959();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;-><clinit>()V");
        }
    }

    static void safedk_Buffer_clinit_83125eb9a0e5807f45341668e48b5959() {
        c = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    }

    public final long size() {
        return this.b;
    }

    @Override // okio.hyprmx.BufferedSink, okio.hyprmx.BufferedSource
    public final Buffer buffer() {
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final OutputStream outputStream() {
        return new OutputStream() { // from class: okio.hyprmx.Buffer.1
            @Override // java.io.OutputStream
            public final void write(int b) {
                Buffer.this.writeByte((int) ((byte) b));
            }

            @Override // java.io.OutputStream
            public final void write(byte[] data, int offset, int byteCount) {
                Buffer.this.write(data, offset, byteCount);
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() {
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            public final String toString() {
                return Buffer.this + ".outputStream()";
            }
        };
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer emitCompleteSegments() {
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink emit() {
        return this;
    }

    @Override // okio.hyprmx.BufferedSource
    public final boolean exhausted() {
        return this.b == 0;
    }

    @Override // okio.hyprmx.BufferedSource
    public final void require(long byteCount) throws EOFException {
        if (this.b < byteCount) {
            throw new EOFException();
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final boolean request(long byteCount) {
        return this.b >= byteCount;
    }

    @Override // okio.hyprmx.BufferedSource
    public final InputStream inputStream() {
        return new InputStream() { // from class: okio.hyprmx.Buffer.2
            @Override // java.io.InputStream
            public final int read() {
                if (Buffer.this.b > 0) {
                    return Buffer.this.readByte() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public final int read(byte[] sink, int offset, int byteCount) {
                return Buffer.this.read(sink, offset, byteCount);
            }

            @Override // java.io.InputStream
            public final int available() {
                return (int) Math.min(Buffer.this.b, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            public final String toString() {
                return Buffer.this + ".inputStream()";
            }
        };
    }

    public final Buffer copyTo(OutputStream out) throws IOException {
        return copyTo(out, 0L, this.b);
    }

    public final Buffer copyTo(OutputStream out, long offset, long byteCount) throws IOException {
        if (out == null) {
            throw new IllegalArgumentException("out == null");
        }
        g.a(this.b, offset, byteCount);
        if (byteCount != 0) {
            d dVar = this.a;
            while (offset >= dVar.c - dVar.b) {
                offset -= (long) (dVar.c - dVar.b);
                dVar = dVar.f;
            }
            while (byteCount > 0) {
                int i = (int) (((long) dVar.b) + offset);
                int iMin = (int) Math.min(dVar.c - i, byteCount);
                out.write(dVar.a, i, iMin);
                byteCount -= (long) iMin;
                offset = 0;
                dVar = dVar.f;
            }
        }
        return this;
    }

    public final Buffer copyTo(Buffer out, long offset, long byteCount) {
        if (out == null) {
            throw new IllegalArgumentException("out == null");
        }
        g.a(this.b, offset, byteCount);
        if (byteCount != 0) {
            out.b += byteCount;
            d dVar = this.a;
            while (offset >= dVar.c - dVar.b) {
                offset -= (long) (dVar.c - dVar.b);
                dVar = dVar.f;
            }
            while (byteCount > 0) {
                d dVar2 = new d(dVar);
                dVar2.b = (int) (((long) dVar2.b) + offset);
                dVar2.c = Math.min(dVar2.b + ((int) byteCount), dVar2.c);
                if (out.a == null) {
                    dVar2.g = dVar2;
                    dVar2.f = dVar2;
                    out.a = dVar2;
                } else {
                    out.a.g.a(dVar2);
                }
                byteCount -= (long) (dVar2.c - dVar2.b);
                offset = 0;
                dVar = dVar.f;
            }
        }
        return this;
    }

    public final Buffer writeTo(OutputStream out) throws IOException {
        return writeTo(out, this.b);
    }

    public final Buffer writeTo(OutputStream out, long byteCount) throws IOException {
        d dVarA;
        if (out == null) {
            throw new IllegalArgumentException("out == null");
        }
        g.a(this.b, 0L, byteCount);
        d dVar = this.a;
        while (byteCount > 0) {
            int iMin = (int) Math.min(byteCount, dVar.c - dVar.b);
            out.write(dVar.a, dVar.b, iMin);
            dVar.b += iMin;
            this.b -= (long) iMin;
            byteCount -= (long) iMin;
            if (dVar.b == dVar.c) {
                dVarA = dVar.a();
                this.a = dVarA;
                e.a(dVar);
            } else {
                dVarA = dVar;
            }
            dVar = dVarA;
        }
        return this;
    }

    public final Buffer readFrom(InputStream in) throws IOException {
        a(in, Long.MAX_VALUE, true);
        return this;
    }

    public final Buffer readFrom(InputStream in, long byteCount) throws IOException {
        if (byteCount < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + byteCount);
        }
        a(in, byteCount, false);
        return this;
    }

    private void a(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        while (true) {
            if (j > 0 || z) {
                d dVarA = a(1);
                int i = inputStream.read(dVarA.a, dVarA.c, (int) Math.min(j, 8192 - dVarA.c));
                if (i == -1) {
                    if (!z) {
                        throw new EOFException();
                    }
                    return;
                } else {
                    dVarA.c += i;
                    this.b += (long) i;
                    j -= (long) i;
                }
            } else {
                return;
            }
        }
    }

    public final long completeSegmentByteCount() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        d dVar = this.a.g;
        if (dVar.c < 8192 && dVar.e) {
            return j - ((long) (dVar.c - dVar.b));
        }
        return j;
    }

    @Override // okio.hyprmx.BufferedSource
    public final byte readByte() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        d dVar = this.a;
        int i = dVar.b;
        int i2 = dVar.c;
        int i3 = i + 1;
        byte b = dVar.a[i];
        this.b--;
        if (i3 == i2) {
            this.a = dVar.a();
            e.a(dVar);
        } else {
            dVar.b = i3;
        }
        return b;
    }

    public final byte getByte(long pos) {
        g.a(this.b, pos, 1L);
        d dVar = this.a;
        while (true) {
            int i = dVar.c - dVar.b;
            if (pos < i) {
                return dVar.a[dVar.b + ((int) pos)];
            }
            pos -= (long) i;
            dVar = dVar.f;
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final short readShort() {
        if (this.b < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        d dVar = this.a;
        int i = dVar.b;
        int i2 = dVar.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = dVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.b -= 2;
        if (i4 == i2) {
            this.a = dVar.a();
            e.a(dVar);
        } else {
            dVar.b = i4;
        }
        return (short) i5;
    }

    @Override // okio.hyprmx.BufferedSource
    public final int readInt() {
        if (this.b < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        d dVar = this.a;
        int i = dVar.b;
        int i2 = dVar.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = dVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.b -= 4;
        if (i8 == i2) {
            this.a = dVar.a();
            e.a(dVar);
            return i9;
        }
        dVar.b = i8;
        return i9;
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readLong() {
        if (this.b < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        d dVar = this.a;
        int i = dVar.b;
        int i2 = dVar.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (((long) readInt()) & 4294967295L);
        }
        byte[] bArr = dVar.a;
        int i3 = i + 1;
        long j = (((long) bArr[i]) & 255) << 56;
        int i4 = i3 + 1;
        long j2 = ((((long) bArr[i3]) & 255) << 48) | j;
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i5 + 1;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i7 + 1;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i8 + 1;
        int i10 = i9 + 1;
        long j7 = (((long) bArr[i9]) & 255) | j6 | ((((long) bArr[i8]) & 255) << 8);
        this.b -= 8;
        if (i10 == i2) {
            this.a = dVar.a();
            e.a(dVar);
            return j7;
        }
        dVar.b = i10;
        return j7;
    }

    @Override // okio.hyprmx.BufferedSource
    public final short readShortLe() {
        return g.a(readShort());
    }

    @Override // okio.hyprmx.BufferedSource
    public final int readIntLe() {
        return g.a(readInt());
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readLongLe() {
        return g.a(readLong());
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readDecimalLong() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        long j = 0;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        long j2 = -7;
        do {
            d dVar = this.a;
            byte[] bArr = dVar.a;
            int i2 = dVar.b;
            int i3 = dVar.c;
            while (i2 < i3) {
                byte b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j < -922337203685477580L || (j == -922337203685477580L && i4 < j2)) {
                        Buffer bufferWriteByte = new Buffer().writeDecimalLong(j).writeByte((int) b);
                        if (!z) {
                            bufferWriteByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + bufferWriteByte.readUtf8());
                    }
                    j = (j * 10) + ((long) i4);
                } else if (b == 45 && i == 0) {
                    z = true;
                    j2--;
                } else {
                    if (i == 0) {
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b));
                    }
                    z2 = true;
                    break;
                }
                i2++;
                i++;
            }
            if (i2 == i3) {
                this.a = dVar.a();
                e.a(dVar);
            } else {
                dVar.b = i2;
            }
            if (z2) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i;
        return z ? j : -j;
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readHexadecimalUnsignedLong() {
        int i;
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        boolean z = false;
        int i2 = 0;
        long j = 0;
        while (true) {
            d dVar = this.a;
            byte[] bArr = dVar.a;
            int i3 = dVar.b;
            int i4 = dVar.c;
            int i5 = i2;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = (b - 97) + 10;
                } else if (b >= 65 && b <= 70) {
                    i = (b - 65) + 10;
                } else {
                    if (i5 == 0) {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b));
                    }
                    z = true;
                    break;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new Buffer().writeHexadecimalUnsignedLong(j).writeByte((int) b).readUtf8());
                }
                j = (j << 4) | ((long) i);
                i5++;
                i3++;
            }
            if (i3 == i4) {
                this.a = dVar.a();
                e.a(dVar);
            } else {
                dVar.b = i3;
            }
            if (z || this.a == null) {
                this.b -= (long) i5;
                return j;
            }
            i2 = i5;
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final ByteString readByteString() {
        return new ByteString(readByteArray());
    }

    @Override // okio.hyprmx.BufferedSource
    public final ByteString readByteString(long byteCount) throws EOFException {
        return new ByteString(readByteArray(byteCount));
    }

    @Override // okio.hyprmx.BufferedSource
    public final int select(Options options) {
        d dVar = this.a;
        if (dVar == null) {
            return options.indexOf(ByteString.EMPTY);
        }
        ByteString[] byteStringArr = options.a;
        int length = byteStringArr.length;
        for (int i = 0; i < length; i++) {
            ByteString byteString = byteStringArr[i];
            if (this.b >= byteString.size() && a(dVar, dVar.b, byteString, 0, byteString.size())) {
                try {
                    skip(byteString.size());
                    return i;
                } catch (EOFException e) {
                    throw new AssertionError(e);
                }
            }
        }
        return -1;
    }

    final int a(Options options) {
        d dVar = this.a;
        ByteString[] byteStringArr = options.a;
        int length = byteStringArr.length;
        int i = 0;
        while (i < length) {
            ByteString byteString = byteStringArr[i];
            int iMin = (int) Math.min(this.b, byteString.size());
            if (iMin != 0 && !a(dVar, dVar.b, byteString, 0, iMin)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // okio.hyprmx.BufferedSource
    public final void readFully(Buffer sink, long byteCount) throws EOFException {
        if (this.b < byteCount) {
            sink.write(this, this.b);
            throw new EOFException();
        }
        sink.write(this, byteCount);
    }

    @Override // okio.hyprmx.BufferedSource
    public final long readAll(Sink sink) throws IOException {
        long j = this.b;
        if (j > 0) {
            sink.write(this, j);
        }
        return j;
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readUtf8() {
        try {
            return readString(this.b, g.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readUtf8(long byteCount) throws EOFException {
        return readString(byteCount, g.a);
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readString(Charset charset) {
        try {
            return readString(this.b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readString(long byteCount, Charset charset) throws EOFException {
        g.a(this.b, 0L, byteCount);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (byteCount > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + byteCount);
        }
        if (byteCount == 0) {
            return "";
        }
        d dVar = this.a;
        if (((long) dVar.b) + byteCount > dVar.c) {
            return new String(readByteArray(byteCount), charset);
        }
        String str = new String(dVar.a, dVar.b, (int) byteCount, charset);
        dVar.b = (int) (((long) dVar.b) + byteCount);
        this.b -= byteCount;
        if (dVar.b == dVar.c) {
            this.a = dVar.a();
            e.a(dVar);
            return str;
        }
        return str;
    }

    @Override // okio.hyprmx.BufferedSource
    @Nullable
    public final String readUtf8Line() throws EOFException {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return a(jIndexOf);
        }
        if (this.b != 0) {
            return readUtf8(this.b);
        }
        return null;
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readUtf8LineStrict() throws EOFException {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.hyprmx.BufferedSource
    public final String readUtf8LineStrict(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException("limit < 0: " + limit);
        }
        long j = limit != Long.MAX_VALUE ? limit + 1 : Long.MAX_VALUE;
        long jIndexOf = indexOf((byte) 10, 0L, j);
        if (jIndexOf != -1) {
            return a(jIndexOf);
        }
        if (j < size() && getByte(j - 1) == 13 && getByte(j) == 10) {
            return a(j);
        }
        Buffer buffer = new Buffer();
        copyTo(buffer, 0L, Math.min(32L, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), limit) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    final String a(long j) throws EOFException {
        if (j > 0 && getByte(j - 1) == 13) {
            String utf8 = readUtf8(j - 1);
            skip(2L);
            return utf8;
        }
        String utf9 = readUtf8(j);
        skip(1L);
        return utf9;
    }

    @Override // okio.hyprmx.BufferedSource
    public final int readUtf8CodePoint() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.b == 0) {
            throw new EOFException();
        }
        byte b = getByte(0L);
        if ((b & 128) == 0) {
            i = b & 127;
            i3 = 0;
            i2 = 1;
        } else if ((b & 224) == 192) {
            i = b & 31;
            i2 = 2;
            i3 = 128;
        } else if ((b & 240) == 224) {
            i = b & 15;
            i2 = 3;
            i3 = 2048;
        } else if ((b & 248) == 240) {
            i = b & 7;
            i2 = 4;
            i3 = 65536;
        } else {
            skip(1L);
            return 65533;
        }
        if (this.b < i2) {
            throw new EOFException("size < " + i2 + ": " + this.b + " (to read code point prefixed 0x" + Integer.toHexString(b) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            byte b2 = getByte(i4);
            if ((b2 & 192) == 128) {
                i = (i << 6) | (b2 & 63);
            } else {
                skip(i4);
                return 65533;
            }
        }
        skip(i2);
        if (i > 1114111) {
            return 65533;
        }
        if ((i < 55296 || i > 57343) && i >= i3) {
            return i;
        }
        return 65533;
    }

    @Override // okio.hyprmx.BufferedSource
    public final byte[] readByteArray() {
        try {
            return readByteArray(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final byte[] readByteArray(long byteCount) throws EOFException {
        g.a(this.b, 0L, byteCount);
        if (byteCount > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + byteCount);
        }
        byte[] bArr = new byte[(int) byteCount];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.hyprmx.BufferedSource
    public final int read(byte[] sink) {
        return read(sink, 0, sink.length);
    }

    @Override // okio.hyprmx.BufferedSource
    public final void readFully(byte[] sink) throws EOFException {
        int i = 0;
        while (i < sink.length) {
            int i2 = read(sink, i, sink.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final int read(byte[] sink, int offset, int byteCount) {
        g.a(sink.length, offset, byteCount);
        d dVar = this.a;
        if (dVar == null) {
            return -1;
        }
        int iMin = Math.min(byteCount, dVar.c - dVar.b);
        System.arraycopy(dVar.a, dVar.b, sink, offset, iMin);
        dVar.b += iMin;
        this.b -= (long) iMin;
        if (dVar.b == dVar.c) {
            this.a = dVar.a();
            e.a(dVar);
            return iMin;
        }
        return iMin;
    }

    public final void clear() {
        try {
            skip(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final void skip(long byteCount) throws EOFException {
        while (byteCount > 0) {
            if (this.a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(byteCount, this.a.c - this.a.b);
            this.b -= (long) iMin;
            byteCount -= (long) iMin;
            d dVar = this.a;
            dVar.b = iMin + dVar.b;
            if (this.a.b == this.a.c) {
                d dVar2 = this.a;
                this.a = dVar2.a();
                e.a(dVar2);
            }
        }
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer write(ByteString byteString) {
        if (byteString == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        byteString.a(this);
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeUtf8(String string) {
        return writeUtf8(string, 0, string.length());
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeUtf8(String string, int beginIndex, int endIndex) {
        if (string == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (beginIndex < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + beginIndex);
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + endIndex + " < " + beginIndex);
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + endIndex + " > " + string.length());
        }
        while (beginIndex < endIndex) {
            char cCharAt = string.charAt(beginIndex);
            if (cCharAt < 128) {
                d dVarA = a(1);
                byte[] bArr = dVarA.a;
                int i = dVarA.c - beginIndex;
                int iMin = Math.min(endIndex, 8192 - i);
                int i2 = beginIndex + 1;
                bArr[i + beginIndex] = (byte) cCharAt;
                while (i2 < iMin) {
                    char cCharAt2 = string.charAt(i2);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i2 + i] = (byte) cCharAt2;
                    i2++;
                }
                int i3 = (i2 + i) - dVarA.c;
                dVarA.c += i3;
                this.b += (long) i3;
                beginIndex = i2;
            } else if (cCharAt < 2048) {
                writeByte((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                writeByte((cCharAt & '?') | 128);
                beginIndex++;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                writeByte((cCharAt >> '\f') | 224);
                writeByte(((cCharAt >> 6) & 63) | 128);
                writeByte((cCharAt & '?') | 128);
                beginIndex++;
            } else {
                char cCharAt3 = beginIndex + 1 < endIndex ? string.charAt(beginIndex + 1) : (char) 0;
                if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                    writeByte(63);
                    beginIndex++;
                } else {
                    int i4 = ((cCharAt3 & 9215) | ((cCharAt & 10239) << 10)) + 65536;
                    writeByte((i4 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                    writeByte(((i4 >> 12) & 63) | 128);
                    writeByte(((i4 >> 6) & 63) | 128);
                    writeByte((i4 & 63) | 128);
                    beginIndex += 2;
                }
            }
        }
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeUtf8CodePoint(int codePoint) {
        if (codePoint < 128) {
            writeByte(codePoint);
        } else if (codePoint < 2048) {
            writeByte((codePoint >> 6) | PsExtractor.AUDIO_STREAM);
            writeByte((codePoint & 63) | 128);
        } else if (codePoint < 65536) {
            if (codePoint >= 55296 && codePoint <= 57343) {
                writeByte(63);
            } else {
                writeByte((codePoint >> 12) | 224);
                writeByte(((codePoint >> 6) & 63) | 128);
                writeByte((codePoint & 63) | 128);
            }
        } else if (codePoint <= 1114111) {
            writeByte((codePoint >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            writeByte(((codePoint >> 12) & 63) | 128);
            writeByte(((codePoint >> 6) & 63) | 128);
            writeByte((codePoint & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(codePoint));
        }
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeString(String string, Charset charset) {
        return writeString(string, 0, string.length(), charset);
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeString(String string, int beginIndex, int endIndex, Charset charset) {
        if (string == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (beginIndex < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + beginIndex);
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + endIndex + " < " + beginIndex);
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + endIndex + " > " + string.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(g.a)) {
            return writeUtf8(string, beginIndex, endIndex);
        }
        byte[] bytes = string.substring(beginIndex, endIndex).getBytes(charset);
        return write(bytes, 0, bytes.length);
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer write(byte[] source) {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        return write(source, 0, source.length);
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer write(byte[] source, int offset, int byteCount) {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        g.a(source.length, offset, byteCount);
        int i = offset + byteCount;
        while (offset < i) {
            d dVarA = a(1);
            int iMin = Math.min(i - offset, 8192 - dVarA.c);
            System.arraycopy(source, offset, dVarA.a, dVarA.c, iMin);
            offset += iMin;
            dVarA.c = iMin + dVarA.c;
        }
        this.b += (long) byteCount;
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final long writeAll(Source source) throws IOException {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = source.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j2 != -1) {
                j += j2;
            } else {
                return j;
            }
        }
    }

    @Override // okio.hyprmx.BufferedSink
    public final BufferedSink write(Source source, long byteCount) throws IOException {
        while (byteCount > 0) {
            long j = source.read(this, byteCount);
            if (j == -1) {
                throw new EOFException();
            }
            byteCount -= j;
        }
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeByte(int b) {
        d dVarA = a(1);
        byte[] bArr = dVarA.a;
        int i = dVarA.c;
        dVarA.c = i + 1;
        bArr[i] = (byte) b;
        this.b++;
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeShort(int s) {
        d dVarA = a(2);
        byte[] bArr = dVarA.a;
        int i = dVarA.c;
        int i2 = i + 1;
        bArr[i] = (byte) ((s >>> 8) & 255);
        bArr[i2] = (byte) (s & 255);
        dVarA.c = i2 + 1;
        this.b += 2;
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeShortLe(int s) {
        return writeShort((int) g.a((short) s));
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeInt(int i) {
        d dVarA = a(4);
        byte[] bArr = dVarA.a;
        int i2 = dVarA.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        dVarA.c = i5 + 1;
        this.b += 4;
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeIntLe(int i) {
        return writeInt(g.a(i));
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeLong(long v) {
        d dVarA = a(8);
        byte[] bArr = dVarA.a;
        int i = dVarA.c;
        int i2 = i + 1;
        bArr[i] = (byte) ((v >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((v >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((v >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((v >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((v >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((v >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((v >>> 8) & 255);
        bArr[i8] = (byte) (v & 255);
        dVarA.c = i8 + 1;
        this.b += 8;
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeLongLe(long v) {
        return writeLong(g.a(v));
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeDecimalLong(long v) {
        boolean z;
        int i = 1;
        if (v == 0) {
            return writeByte(48);
        }
        if (v >= 0) {
            z = false;
        } else {
            v = -v;
            if (v < 0) {
                return writeUtf8("-9223372036854775808");
            }
            z = true;
        }
        if (v < 100000000) {
            if (v < 10000) {
                if (v >= 100) {
                    i = v < 1000 ? 3 : 4;
                } else if (v >= 10) {
                    i = 2;
                }
            } else if (v < 1000000) {
                i = v < 100000 ? 5 : 6;
            } else {
                i = v < 10000000 ? 7 : 8;
            }
        } else if (v < 1000000000000L) {
            if (v < 10000000000L) {
                i = v < C.NANOS_PER_SECOND ? 9 : 10;
            } else {
                i = v < 100000000000L ? 11 : 12;
            }
        } else if (v < 1000000000000000L) {
            if (v < 10000000000000L) {
                i = 13;
            } else {
                i = v < 100000000000000L ? 14 : 15;
            }
        } else if (v < 100000000000000000L) {
            i = v < 10000000000000000L ? 16 : 17;
        } else {
            i = v < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        d dVarA = a(i);
        byte[] bArr = dVarA.a;
        int i2 = dVarA.c + i;
        while (v != 0) {
            i2--;
            bArr[i2] = c[(int) (v % 10)];
            v /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        dVarA.c += i;
        this.b = ((long) i) + this.b;
        return this;
    }

    @Override // okio.hyprmx.BufferedSink
    public final Buffer writeHexadecimalUnsignedLong(long v) {
        if (v == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(v)) / 4) + 1;
        d dVarA = a(iNumberOfTrailingZeros);
        byte[] bArr = dVarA.a;
        int i = dVarA.c;
        for (int i2 = (dVarA.c + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & v)];
            v >>>= 4;
        }
        dVarA.c += iNumberOfTrailingZeros;
        this.b = ((long) iNumberOfTrailingZeros) + this.b;
        return this;
    }

    final d a(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        if (this.a == null) {
            this.a = e.a();
            d dVar = this.a;
            d dVar2 = this.a;
            d dVar3 = this.a;
            dVar2.g = dVar3;
            dVar.f = dVar3;
            return dVar3;
        }
        d dVar4 = this.a.g;
        if (dVar4.c + i > 8192 || !dVar4.e) {
            return dVar4.a(e.a());
        }
        return dVar4;
    }

    @Override // okio.hyprmx.Sink
    public final void write(Buffer source, long byteCount) {
        d dVarA;
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        g.a(source.b, 0L, byteCount);
        while (byteCount > 0) {
            if (byteCount < source.a.c - source.a.b) {
                d dVar = this.a != null ? this.a.g : null;
                if (dVar != null && dVar.e) {
                    if ((((long) dVar.c) + byteCount) - ((long) (dVar.d ? 0 : dVar.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        source.a.a(dVar, (int) byteCount);
                        source.b -= byteCount;
                        this.b += byteCount;
                        return;
                    }
                }
                d dVar2 = source.a;
                int i = (int) byteCount;
                if (i <= 0 || i > dVar2.c - dVar2.b) {
                    throw new IllegalArgumentException();
                }
                if (i >= 1024) {
                    dVarA = new d(dVar2);
                } else {
                    dVarA = e.a();
                    System.arraycopy(dVar2.a, dVar2.b, dVarA.a, 0, i);
                }
                dVarA.c = dVarA.b + i;
                dVar2.b = i + dVar2.b;
                dVar2.g.a(dVarA);
                source.a = dVarA;
            }
            d dVar3 = source.a;
            long j = dVar3.c - dVar3.b;
            source.a = dVar3.a();
            if (this.a == null) {
                this.a = dVar3;
                d dVar4 = this.a;
                d dVar5 = this.a;
                d dVar6 = this.a;
                dVar5.g = dVar6;
                dVar4.f = dVar6;
            } else {
                d dVarA2 = this.a.g.a(dVar3);
                if (dVarA2.g == dVarA2) {
                    throw new IllegalStateException();
                }
                if (dVarA2.g.e) {
                    int i2 = dVarA2.c - dVarA2.b;
                    if (i2 <= (dVarA2.g.d ? 0 : dVarA2.g.b) + (8192 - dVarA2.g.c)) {
                        dVarA2.a(dVarA2.g, i2);
                        dVarA2.a();
                        e.a(dVarA2);
                    }
                }
            }
            source.b -= j;
            this.b += j;
            byteCount -= j;
        }
    }

    @Override // okio.hyprmx.Source
    public final long read(Buffer sink, long byteCount) {
        if (sink == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + byteCount);
        }
        if (this.b == 0) {
            return -1L;
        }
        if (byteCount > this.b) {
            byteCount = this.b;
        }
        sink.write(this, byteCount);
        return byteCount;
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(byte b) {
        return indexOf(b, 0L, Long.MAX_VALUE);
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(byte b, long fromIndex) {
        return indexOf(b, fromIndex, Long.MAX_VALUE);
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(byte b, long fromIndex, long toIndex) {
        d dVar;
        long j;
        d dVar2;
        if (fromIndex < 0 || toIndex < fromIndex) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(fromIndex), Long.valueOf(toIndex)));
        }
        if (toIndex > this.b) {
            toIndex = this.b;
        }
        if (fromIndex == toIndex || (dVar = this.a) == null) {
            return -1L;
        }
        if (this.b - fromIndex < fromIndex) {
            j = this.b;
            dVar2 = dVar;
            while (j > fromIndex) {
                dVar2 = dVar2.g;
                j -= (long) (dVar2.c - dVar2.b);
            }
        } else {
            j = 0;
            dVar2 = dVar;
            while (true) {
                long j2 = ((long) (dVar2.c - dVar2.b)) + j;
                if (j2 >= fromIndex) {
                    break;
                }
                dVar2 = dVar2.f;
                j = j2;
            }
        }
        long j3 = j;
        while (true) {
            long fromIndex2 = fromIndex;
            if (j3 < toIndex) {
                byte[] bArr = dVar2.a;
                int iMin = (int) Math.min(dVar2.c, (((long) dVar2.b) + toIndex) - j3);
                for (int i = (int) ((((long) dVar2.b) + fromIndex2) - j3); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - dVar2.b)) + j3;
                    }
                }
                fromIndex = j3 + ((long) (dVar2.c - dVar2.b));
                dVar2 = dVar2.f;
                j3 = fromIndex;
            } else {
                return -1L;
            }
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(ByteString bytes) throws IOException {
        return indexOf(bytes, 0L);
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOf(ByteString bytes, long fromIndex) throws IOException {
        long j;
        d dVar;
        if (bytes.size() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        if (fromIndex < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        d dVar2 = this.a;
        if (dVar2 == null) {
            return -1L;
        }
        if (this.b - fromIndex < fromIndex) {
            j = this.b;
            dVar = dVar2;
            while (j > fromIndex) {
                dVar = dVar.g;
                j -= (long) (dVar.c - dVar.b);
            }
        } else {
            j = 0;
            dVar = dVar2;
            while (true) {
                long j2 = ((long) (dVar.c - dVar.b)) + j;
                if (j2 >= fromIndex) {
                    break;
                }
                dVar = dVar.f;
                j = j2;
            }
        }
        byte b = bytes.getByte(0);
        int size = bytes.size();
        long j3 = 1 + (this.b - ((long) size));
        long j4 = j;
        while (true) {
            long fromIndex2 = fromIndex;
            if (j4 < j3) {
                byte[] bArr = dVar.a;
                int iMin = (int) Math.min(dVar.c, (((long) dVar.b) + j3) - j4);
                for (int i = (int) ((((long) dVar.b) + fromIndex2) - j4); i < iMin; i++) {
                    if (bArr[i] == b && a(dVar, i + 1, bytes, 1, size)) {
                        return ((long) (i - dVar.b)) + j4;
                    }
                }
                fromIndex = j4 + ((long) (dVar.c - dVar.b));
                dVar = dVar.f;
                j4 = fromIndex;
            } else {
                return -1L;
            }
        }
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOfElement(ByteString targetBytes) {
        return indexOfElement(targetBytes, 0L);
    }

    @Override // okio.hyprmx.BufferedSource
    public final long indexOfElement(ByteString targetBytes, long fromIndex) {
        long j;
        d dVar;
        if (fromIndex < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        d dVar2 = this.a;
        if (dVar2 == null) {
            return -1L;
        }
        if (this.b - fromIndex < fromIndex) {
            j = this.b;
            dVar = dVar2;
            while (j > fromIndex) {
                dVar = dVar.g;
                j -= (long) (dVar.c - dVar.b);
            }
        } else {
            j = 0;
            dVar = dVar2;
            while (true) {
                long j2 = ((long) (dVar.c - dVar.b)) + j;
                if (j2 >= fromIndex) {
                    break;
                }
                dVar = dVar.f;
                j = j2;
            }
        }
        if (targetBytes.size() == 2) {
            byte b = targetBytes.getByte(0);
            byte b2 = targetBytes.getByte(1);
            while (j < this.b) {
                byte[] bArr = dVar.a;
                int i = dVar.c;
                for (int i2 = (int) ((((long) dVar.b) + fromIndex) - j); i2 < i; i2++) {
                    byte b3 = bArr[i2];
                    if (b3 == b || b3 == b2) {
                        return j + ((long) (i2 - dVar.b));
                    }
                }
                long fromIndex2 = j + ((long) (dVar.c - dVar.b));
                dVar = dVar.f;
                j = fromIndex2;
                fromIndex = fromIndex2;
            }
        } else {
            byte[] bArrA = targetBytes.a();
            while (j < this.b) {
                byte[] bArr2 = dVar.a;
                int i3 = (int) ((((long) dVar.b) + fromIndex) - j);
                int i4 = dVar.c;
                for (int i5 = i3; i5 < i4; i5++) {
                    byte b4 = bArr2[i5];
                    for (byte b5 : bArrA) {
                        if (b4 == b5) {
                            return j + ((long) (i5 - dVar.b));
                        }
                    }
                }
                long fromIndex3 = j + ((long) (dVar.c - dVar.b));
                dVar = dVar.f;
                j = fromIndex3;
                fromIndex = fromIndex3;
            }
        }
        return -1L;
    }

    @Override // okio.hyprmx.BufferedSource
    public final boolean rangeEquals(long offset, ByteString bytes) {
        return rangeEquals(offset, bytes, 0, bytes.size());
    }

    @Override // okio.hyprmx.BufferedSource
    public final boolean rangeEquals(long offset, ByteString bytes, int bytesOffset, int byteCount) {
        if (offset < 0 || bytesOffset < 0 || byteCount < 0 || this.b - offset < byteCount || bytes.size() - bytesOffset < byteCount) {
            return false;
        }
        for (int i = 0; i < byteCount; i++) {
            if (getByte(((long) i) + offset) != bytes.getByte(bytesOffset + i)) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(d dVar, int i, ByteString byteString, int i2, int i3) {
        int i4 = dVar.c;
        byte[] bArr = dVar.a;
        int i5 = i;
        d dVar2 = dVar;
        while (i2 < i3) {
            if (i5 == i4) {
                dVar2 = dVar2.f;
                bArr = dVar2.a;
                i5 = dVar2.b;
                i4 = dVar2.c;
            }
            if (bArr[i5] != byteString.getByte(i2)) {
                return false;
            }
            i5++;
            i2++;
        }
        return true;
    }

    @Override // okio.hyprmx.BufferedSink, okio.hyprmx.Sink, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // okio.hyprmx.Sink
    public final Timeout timeout() {
        return Timeout.NONE;
    }

    public final ByteString md5() {
        return a(CommonMD5.TAG);
    }

    public final ByteString sha1() {
        return a("SHA-1");
    }

    public final ByteString sha256() {
        return a("SHA-256");
    }

    public final ByteString sha512() {
        return a(AndroidUtilsLight.DIGEST_ALGORITHM_SHA512);
    }

    private ByteString a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (this.a != null) {
                messageDigest.update(this.a.a, this.a.b, this.a.c - this.a.b);
                for (d dVar = this.a.f; dVar != this.a; dVar = dVar.f) {
                    messageDigest.update(dVar.a, dVar.b, dVar.c - dVar.b);
                }
            }
            return ByteString.of(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError();
        }
    }

    public final ByteString hmacSha1(ByteString key) {
        return a("HmacSHA1", key);
    }

    public final ByteString hmacSha256(ByteString key) {
        return a("HmacSHA256", key);
    }

    public final ByteString hmacSha512(ByteString key) {
        return a("HmacSHA512", key);
    }

    private ByteString a(String str, ByteString byteString) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            if (this.a != null) {
                mac.update(this.a.a, this.a.b, this.a.c - this.a.b);
                for (d dVar = this.a.f; dVar != this.a; dVar = dVar.f) {
                    mac.update(dVar.a, dVar.b, dVar.c - dVar.b);
                }
            }
            return ByteString.of(mac.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError();
        }
    }

    public final boolean equals(Object o) {
        long j = 0;
        if (this == o) {
            return true;
        }
        if (!(o instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) o;
        if (this.b != buffer.b) {
            return false;
        }
        if (this.b == 0) {
            return true;
        }
        d dVar = this.a;
        d dVar2 = buffer.a;
        int i = dVar.b;
        int i2 = dVar2.b;
        while (j < this.b) {
            long jMin = Math.min(dVar.c - i, dVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (dVar.a[i] != dVar2.a[i2]) {
                    return false;
                }
                i3++;
                i2 = i5;
                i = i4;
            }
            if (i == dVar.c) {
                dVar = dVar.f;
                i = dVar.b;
            }
            if (i2 == dVar2.c) {
                dVar2 = dVar2.f;
                i2 = dVar2.b;
            }
            j += jMin;
        }
        return true;
    }

    public final int hashCode() {
        d dVar = this.a;
        if (dVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = dVar.c;
            for (int i3 = dVar.b; i3 < i2; i3++) {
                i = (i * 31) + dVar.a[i3];
            }
            dVar = dVar.f;
        } while (dVar != this.a);
        return i;
    }

    public final String toString() {
        return snapshot().toString();
    }

    public final Buffer clone() {
        Buffer buffer = new Buffer();
        if (this.b == 0) {
            return buffer;
        }
        buffer.a = new d(this.a);
        d dVar = buffer.a;
        d dVar2 = buffer.a;
        d dVar3 = buffer.a;
        dVar2.g = dVar3;
        dVar.f = dVar3;
        for (d dVar4 = this.a.f; dVar4 != this.a; dVar4 = dVar4.f) {
            buffer.a.g.a(new d(dVar4));
        }
        buffer.b = this.b;
        return buffer;
    }

    public final ByteString snapshot() {
        if (this.b > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
        }
        return snapshot((int) this.b);
    }

    public final ByteString snapshot(int byteCount) {
        return byteCount == 0 ? ByteString.EMPTY : new f(this, byteCount);
    }
}
