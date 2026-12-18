package okio.hyprmx;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class f extends ByteString {
    final transient byte[][] e;
    final transient int[] f;

    f(Buffer buffer, int i) {
        super(null);
        g.a(buffer.b, 0L, i);
        d dVar = buffer.a;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            if (dVar.c == dVar.b) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += dVar.c - dVar.b;
            i2++;
            dVar = dVar.f;
        }
        this.e = new byte[i2][];
        this.f = new int[i2 * 2];
        d dVar2 = buffer.a;
        int i4 = 0;
        int i5 = 0;
        while (i5 < i) {
            this.e[i4] = dVar2.a;
            int i6 = (dVar2.c - dVar2.b) + i5;
            if (i6 > i) {
                i6 = i;
            }
            this.f[i4] = i6;
            this.f[this.e.length + i4] = dVar2.b;
            dVar2.d = true;
            i4++;
            dVar2 = dVar2.f;
            i5 = i6;
        }
    }

    @Override // okio.hyprmx.ByteString
    public final String utf8() {
        return b().utf8();
    }

    @Override // okio.hyprmx.ByteString
    public final String string(Charset charset) {
        return b().string(charset);
    }

    @Override // okio.hyprmx.ByteString
    public final String base64() {
        return b().base64();
    }

    @Override // okio.hyprmx.ByteString
    public final String hex() {
        return b().hex();
    }

    @Override // okio.hyprmx.ByteString
    public final ByteString toAsciiLowercase() {
        return b().toAsciiLowercase();
    }

    @Override // okio.hyprmx.ByteString
    public final ByteString toAsciiUppercase() {
        return b().toAsciiUppercase();
    }

    @Override // okio.hyprmx.ByteString
    public final ByteString md5() {
        return b().md5();
    }

    @Override // okio.hyprmx.ByteString
    public final ByteString sha1() {
        return b().sha1();
    }

    @Override // okio.hyprmx.ByteString
    public final ByteString sha256() {
        return b().sha256();
    }

    @Override // okio.hyprmx.ByteString
    public final ByteString hmacSha1(ByteString key) {
        return b().hmacSha1(key);
    }

    @Override // okio.hyprmx.ByteString
    public final ByteString hmacSha256(ByteString key) {
        return b().hmacSha256(key);
    }

    @Override // okio.hyprmx.ByteString
    public final String base64Url() {
        return b().base64Url();
    }

    @Override // okio.hyprmx.ByteString
    public final ByteString substring(int beginIndex) {
        return b().substring(beginIndex);
    }

    @Override // okio.hyprmx.ByteString
    public final ByteString substring(int beginIndex, int endIndex) {
        return b().substring(beginIndex, endIndex);
    }

    @Override // okio.hyprmx.ByteString
    public final byte getByte(int pos) {
        g.a(this.f[this.e.length - 1], pos, 1L);
        int iA = a(pos);
        return this.e[iA][(pos - (iA == 0 ? 0 : this.f[iA - 1])) + this.f[this.e.length + iA]];
    }

    private int a(int i) {
        int iBinarySearch = Arrays.binarySearch(this.f, 0, this.e.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    @Override // okio.hyprmx.ByteString
    public final int size() {
        return this.f[this.e.length - 1];
    }

    @Override // okio.hyprmx.ByteString
    public final byte[] toByteArray() {
        byte[] bArr = new byte[this.f[this.e.length - 1]];
        int length = this.e.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = this.f[length + i];
            int i4 = this.f[i];
            System.arraycopy(this.e[i], i3, bArr, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr;
    }

    @Override // okio.hyprmx.ByteString
    public final ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // okio.hyprmx.ByteString
    public final void write(OutputStream out) throws IOException {
        if (out == null) {
            throw new IllegalArgumentException("out == null");
        }
        int length = this.e.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = this.f[length + i];
            int i4 = this.f[i];
            out.write(this.e[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
    }

    @Override // okio.hyprmx.ByteString
    final void a(Buffer buffer) {
        int length = this.e.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = this.f[length + i];
            int i4 = this.f[i];
            d dVar = new d(this.e[i], i3, (i3 + i4) - i2);
            if (buffer.a == null) {
                dVar.g = dVar;
                dVar.f = dVar;
                buffer.a = dVar;
            } else {
                buffer.a.g.a(dVar);
            }
            i++;
            i2 = i4;
        }
        buffer.b += (long) i2;
    }

    @Override // okio.hyprmx.ByteString
    public final boolean rangeEquals(int offset, ByteString other, int otherOffset, int byteCount) {
        if (offset < 0 || offset > size() - byteCount) {
            return false;
        }
        int iA = a(offset);
        while (byteCount > 0) {
            int i = iA == 0 ? 0 : this.f[iA - 1];
            int iMin = Math.min(byteCount, ((this.f[iA] - i) + i) - offset);
            if (!other.rangeEquals(otherOffset, this.e[iA], (offset - i) + this.f[this.e.length + iA], iMin)) {
                return false;
            }
            offset += iMin;
            otherOffset += iMin;
            byteCount -= iMin;
            iA++;
        }
        return true;
    }

    @Override // okio.hyprmx.ByteString
    public final boolean rangeEquals(int offset, byte[] other, int otherOffset, int byteCount) {
        if (offset < 0 || offset > size() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int iA = a(offset);
        while (byteCount > 0) {
            int i = iA == 0 ? 0 : this.f[iA - 1];
            int iMin = Math.min(byteCount, ((this.f[iA] - i) + i) - offset);
            if (!g.a(this.e[iA], (offset - i) + this.f[this.e.length + iA], other, otherOffset, iMin)) {
                return false;
            }
            offset += iMin;
            otherOffset += iMin;
            byteCount -= iMin;
            iA++;
        }
        return true;
    }

    @Override // okio.hyprmx.ByteString
    public final int indexOf(byte[] other, int fromIndex) {
        return b().indexOf(other, fromIndex);
    }

    @Override // okio.hyprmx.ByteString
    public final int lastIndexOf(byte[] other, int fromIndex) {
        return b().lastIndexOf(other, fromIndex);
    }

    private ByteString b() {
        return new ByteString(toByteArray());
    }

    @Override // okio.hyprmx.ByteString
    final byte[] a() {
        return toByteArray();
    }

    @Override // okio.hyprmx.ByteString
    public final boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        return (o instanceof ByteString) && ((ByteString) o).size() == size() && rangeEquals(0, (ByteString) o, 0, size());
    }

    @Override // okio.hyprmx.ByteString
    public final int hashCode() {
        int i = this.c;
        if (i == 0) {
            i = 1;
            int length = this.e.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                byte[] bArr = this.e[i2];
                int i4 = this.f[length + i2];
                int i5 = this.f[i2];
                int i6 = i4 + (i5 - i3);
                int i7 = i;
                while (i4 < i6) {
                    i7 = bArr[i4] + (i7 * 31);
                    i4++;
                }
                i2++;
                i3 = i5;
                i = i7;
            }
            this.c = i;
        }
        return i;
    }

    @Override // okio.hyprmx.ByteString
    public final String toString() {
        return b().toString();
    }
}
