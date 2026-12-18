package com.google.obf;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dw {
    public byte[] a;
    private int b;
    private int c;

    public dw() {
    }

    public dw(int i) {
        this.a = new byte[i];
        this.c = this.a.length;
    }

    public dw(byte[] bArr) {
        this.a = bArr;
        this.c = bArr.length;
    }

    public dw(byte[] bArr, int i) {
        this.a = bArr;
        this.c = i;
    }

    public void a(int i) {
        a(e() < i ? new byte[i] : this.a, i);
    }

    public void a(byte[] bArr, int i) {
        this.a = bArr;
        this.c = i;
        this.b = 0;
    }

    public void a() {
        this.b = 0;
        this.c = 0;
    }

    public int b() {
        return this.c - this.b;
    }

    public int c() {
        return this.c;
    }

    public void b(int i) {
        dl.a(i >= 0 && i <= this.a.length);
        this.c = i;
    }

    public int d() {
        return this.b;
    }

    public int e() {
        if (this.a == null) {
            return 0;
        }
        return this.a.length;
    }

    public void c(int i) {
        dl.a(i >= 0 && i <= this.c);
        this.b = i;
    }

    public void d(int i) {
        c(this.b + i);
    }

    public void a(dv dvVar, int i) {
        a(dvVar.a, 0, i);
        dvVar.a(0);
    }

    public void a(byte[] bArr, int i, int i2) {
        System.arraycopy(this.a, this.b, bArr, i, i2);
        this.b += i2;
    }

    public int f() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        return bArr[i] & 255;
    }

    public int g() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        int i2 = (bArr[i] & 255) << 8;
        byte[] bArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        return i2 | (bArr2[i3] & 255);
    }

    public int h() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        int i2 = bArr[i] & 255;
        byte[] bArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        return i2 | ((bArr2[i3] & 255) << 8);
    }

    public short i() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        int i2 = (bArr[i] & 255) << 8;
        byte[] bArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        return (short) (i2 | (bArr2[i3] & 255));
    }

    public int j() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        int i2 = (bArr[i] & 255) << 16;
        byte[] bArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        int i4 = i2 | ((bArr2[i3] & 255) << 8);
        byte[] bArr3 = this.a;
        int i5 = this.b;
        this.b = i5 + 1;
        return i4 | (bArr3[i5] & 255);
    }

    public long k() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        long j = (((long) bArr[i]) & 255) << 24;
        byte[] bArr2 = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        long j2 = j | ((((long) bArr2[i2]) & 255) << 16);
        byte[] bArr3 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        long j3 = j2 | ((((long) bArr3[i3]) & 255) << 8);
        byte[] bArr4 = this.a;
        int i4 = this.b;
        this.b = i4 + 1;
        return j3 | (((long) bArr4[i4]) & 255);
    }

    public long l() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        long j = ((long) bArr[i]) & 255;
        byte[] bArr2 = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        long j2 = j | ((((long) bArr2[i2]) & 255) << 8);
        byte[] bArr3 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        long j3 = j2 | ((((long) bArr3[i3]) & 255) << 16);
        byte[] bArr4 = this.a;
        int i4 = this.b;
        this.b = i4 + 1;
        return j3 | ((((long) bArr4[i4]) & 255) << 24);
    }

    public int m() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        int i2 = (bArr[i] & 255) << 24;
        byte[] bArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        int i4 = i2 | ((bArr2[i3] & 255) << 16);
        byte[] bArr3 = this.a;
        int i5 = this.b;
        this.b = i5 + 1;
        int i6 = i4 | ((bArr3[i5] & 255) << 8);
        byte[] bArr4 = this.a;
        int i7 = this.b;
        this.b = i7 + 1;
        return i6 | (bArr4[i7] & 255);
    }

    public int n() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        int i2 = bArr[i] & 255;
        byte[] bArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        int i4 = i2 | ((bArr2[i3] & 255) << 8);
        byte[] bArr3 = this.a;
        int i5 = this.b;
        this.b = i5 + 1;
        int i6 = i4 | ((bArr3[i5] & 255) << 16);
        byte[] bArr4 = this.a;
        int i7 = this.b;
        this.b = i7 + 1;
        return i6 | ((bArr4[i7] & 255) << 24);
    }

    public long o() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        long j = (((long) bArr[i]) & 255) << 56;
        byte[] bArr2 = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        long j2 = j | ((((long) bArr2[i2]) & 255) << 48);
        byte[] bArr3 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        long j3 = j2 | ((((long) bArr3[i3]) & 255) << 40);
        byte[] bArr4 = this.a;
        int i4 = this.b;
        this.b = i4 + 1;
        long j4 = j3 | ((((long) bArr4[i4]) & 255) << 32);
        byte[] bArr5 = this.a;
        int i5 = this.b;
        this.b = i5 + 1;
        long j5 = j4 | ((((long) bArr5[i5]) & 255) << 24);
        byte[] bArr6 = this.a;
        int i6 = this.b;
        this.b = i6 + 1;
        long j6 = j5 | ((((long) bArr6[i6]) & 255) << 16);
        byte[] bArr7 = this.a;
        int i7 = this.b;
        this.b = i7 + 1;
        long j7 = j6 | ((((long) bArr7[i7]) & 255) << 8);
        byte[] bArr8 = this.a;
        int i8 = this.b;
        this.b = i8 + 1;
        return j7 | (((long) bArr8[i8]) & 255);
    }

    public long p() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        long j = ((long) bArr[i]) & 255;
        byte[] bArr2 = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        long j2 = j | ((((long) bArr2[i2]) & 255) << 8);
        byte[] bArr3 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        long j3 = j2 | ((((long) bArr3[i3]) & 255) << 16);
        byte[] bArr4 = this.a;
        int i4 = this.b;
        this.b = i4 + 1;
        long j4 = j3 | ((((long) bArr4[i4]) & 255) << 24);
        byte[] bArr5 = this.a;
        int i5 = this.b;
        this.b = i5 + 1;
        long j5 = j4 | ((((long) bArr5[i5]) & 255) << 32);
        byte[] bArr6 = this.a;
        int i6 = this.b;
        this.b = i6 + 1;
        long j6 = j5 | ((((long) bArr6[i6]) & 255) << 40);
        byte[] bArr7 = this.a;
        int i7 = this.b;
        this.b = i7 + 1;
        long j7 = j6 | ((((long) bArr7[i7]) & 255) << 48);
        byte[] bArr8 = this.a;
        int i8 = this.b;
        this.b = i8 + 1;
        return j7 | ((((long) bArr8[i8]) & 255) << 56);
    }

    public int q() {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        int i2 = (bArr[i] & 255) << 8;
        byte[] bArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        int i4 = i2 | (bArr2[i3] & 255);
        this.b += 2;
        return i4;
    }

    public int r() {
        return (f() << 21) | (f() << 14) | (f() << 7) | f();
    }

    public int s() {
        int iM = m();
        if (iM < 0) {
            throw new IllegalStateException(new StringBuilder(29).append("Top bit not zero: ").append(iM).toString());
        }
        return iM;
    }

    public int t() {
        int iN = n();
        if (iN < 0) {
            throw new IllegalStateException(new StringBuilder(29).append("Top bit not zero: ").append(iN).toString());
        }
        return iN;
    }

    public long u() {
        long jO = o();
        if (jO < 0) {
            throw new IllegalStateException(new StringBuilder(38).append("Top bit not zero: ").append(jO).toString());
        }
        return jO;
    }

    public double v() {
        return Double.longBitsToDouble(o());
    }

    public String e(int i) {
        return a(i, Charset.defaultCharset());
    }

    public String a(int i, Charset charset) {
        String str = new String(this.a, this.b, i, charset);
        this.b += i;
        return str;
    }

    public long w() {
        int i = 0;
        long j = this.a[this.b];
        for (int i2 = 7; i2 >= 0; i2--) {
            if ((((long) (1 << i2)) & j) == 0) {
                if (i2 < 6) {
                    j &= (long) ((1 << i2) - 1);
                    i = 7 - i2;
                    break;
                }
                if (i2 != 7) {
                    break;
                }
                i = 1;
                break;
            }
        }
        if (i == 0) {
            throw new NumberFormatException(new StringBuilder(55).append("Invalid UTF-8 sequence first byte: ").append(j).toString());
        }
        for (int i3 = 1; i3 < i; i3++) {
            byte b = this.a[this.b + i3];
            if ((b & 192) != 128) {
                throw new NumberFormatException(new StringBuilder(62).append("Invalid UTF-8 sequence continuation byte: ").append(j).toString());
            }
            j = (j << 6) | ((long) (b & 63));
        }
        this.b += i;
        return j;
    }
}
