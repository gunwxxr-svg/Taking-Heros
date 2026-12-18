package com.tapjoy.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class ic extends hw {
    final transient byte[][] f;
    final transient int[] g;

    ic(ht htVar, int i) {
        super(null);
        ig.a(htVar.b, 0L, i);
        ia iaVar = htVar.a;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            if (iaVar.c == iaVar.b) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += iaVar.c - iaVar.b;
            i2++;
            iaVar = iaVar.f;
        }
        this.f = new byte[i2][];
        this.g = new int[i2 * 2];
        ia iaVar2 = htVar.a;
        int i4 = 0;
        int i5 = 0;
        while (i5 < i) {
            this.f[i4] = iaVar2.a;
            int i6 = (iaVar2.c - iaVar2.b) + i5;
            if (i6 > i) {
                i6 = i;
            }
            this.g[i4] = i6;
            this.g[this.f.length + i4] = iaVar2.b;
            iaVar2.d = true;
            i4++;
            iaVar2 = iaVar2.f;
            i5 = i6;
        }
    }

    @Override // com.tapjoy.internal.hw
    public final String a() {
        return e().a();
    }

    @Override // com.tapjoy.internal.hw
    public final String b() {
        return e().b();
    }

    @Override // com.tapjoy.internal.hw
    public final hw a(int i, int i2) {
        return e().a(i, i2);
    }

    @Override // com.tapjoy.internal.hw
    public final byte a(int i) {
        ig.a(this.g[this.f.length - 1], i, 1L);
        int iB = b(i);
        return this.f[iB][(i - (iB == 0 ? 0 : this.g[iB - 1])) + this.g[this.f.length + iB]];
    }

    private int b(int i) {
        int iBinarySearch = Arrays.binarySearch(this.g, 0, this.f.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    @Override // com.tapjoy.internal.hw
    public final int c() {
        return this.g[this.f.length - 1];
    }

    @Override // com.tapjoy.internal.hw
    public final byte[] d() {
        byte[] bArr = new byte[this.g[this.f.length - 1]];
        int length = this.f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = this.g[length + i];
            int i4 = this.g[i];
            System.arraycopy(this.f[i], i3, bArr, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr;
    }

    @Override // com.tapjoy.internal.hw
    final void a(ht htVar) {
        int length = this.f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = this.g[length + i];
            int i4 = this.g[i];
            ia iaVar = new ia(this.f[i], i3, (i3 + i4) - i2);
            if (htVar.a == null) {
                iaVar.g = iaVar;
                iaVar.f = iaVar;
                htVar.a = iaVar;
            } else {
                htVar.a.g.a(iaVar);
            }
            i++;
            i2 = i4;
        }
        htVar.b += (long) i2;
    }

    @Override // com.tapjoy.internal.hw
    public final boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > c() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iB = b(i);
        while (i3 > 0) {
            int i4 = iB == 0 ? 0 : this.g[iB - 1];
            int iMin = Math.min(i3, ((this.g[iB] - i4) + i4) - i);
            if (!ig.a(this.f[iB], (i - i4) + this.g[this.f.length + iB], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iB++;
        }
        return true;
    }

    private hw e() {
        return new hw(d());
    }

    @Override // com.tapjoy.internal.hw
    public final boolean equals(Object o) {
        boolean z;
        if (o == this) {
            return true;
        }
        if (!(o instanceof hw) || ((hw) o).c() != c()) {
            return false;
        }
        hw hwVar = (hw) o;
        int iC = c();
        if (c() - iC < 0) {
            z = false;
        } else {
            int iB = b(0);
            int i = 0;
            int i2 = 0;
            while (iC > 0) {
                int i3 = iB == 0 ? 0 : this.g[iB - 1];
                int iMin = Math.min(iC, ((this.g[iB] - i3) + i3) - i2);
                if (hwVar.a(i, this.f[iB], (i2 - i3) + this.g[this.f.length + iB], iMin)) {
                    i2 += iMin;
                    i += iMin;
                    iC -= iMin;
                    iB++;
                } else {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    @Override // com.tapjoy.internal.hw
    public final int hashCode() {
        int i = this.d;
        if (i == 0) {
            i = 1;
            int length = this.f.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                byte[] bArr = this.f[i2];
                int i4 = this.g[length + i2];
                int i5 = this.g[i2];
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
            this.d = i;
        }
        return i;
    }

    @Override // com.tapjoy.internal.hw
    public final String toString() {
        return e().toString();
    }
}
