package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dv {
    public byte[] a;
    private int b;
    private int c;
    private int d;

    public dv() {
    }

    public dv(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public dv(byte[] bArr, int i) {
        this.a = bArr;
        this.d = i;
    }

    public void a(byte[] bArr) {
        a(bArr, bArr.length);
    }

    public void a(byte[] bArr, int i) {
        this.a = bArr;
        this.b = 0;
        this.c = 0;
        this.d = i;
    }

    public int a() {
        return ((this.d - this.b) * 8) - this.c;
    }

    public void a(int i) {
        this.b = i / 8;
        this.c = i - (this.b * 8);
        g();
    }

    public void b(int i) {
        this.b += i / 8;
        this.c += i % 8;
        if (this.c > 7) {
            this.b++;
            this.c -= 8;
        }
        g();
    }

    public boolean b() {
        return c(1) == 1;
    }

    public int c(int i) {
        int i2;
        int i3 = 0;
        if (i != 0) {
            int i4 = i / 8;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                if (this.c != 0) {
                    i2 = ((this.a[this.b] & 255) << this.c) | ((this.a[this.b + 1] & 255) >>> (8 - this.c));
                } else {
                    i2 = this.a[this.b];
                }
                i -= 8;
                i5 |= (i2 & 255) << i;
                this.b++;
            }
            if (i > 0) {
                int i7 = this.c + i;
                byte b = (byte) (255 >> (8 - i));
                if (i7 > 8) {
                    i3 = (b & (((this.a[this.b] & 255) << (i7 - 8)) | ((this.a[this.b + 1] & 255) >> (16 - i7)))) | i5;
                    this.b++;
                } else {
                    i3 = (b & ((this.a[this.b] & 255) >> (8 - i7))) | i5;
                    if (i7 == 8) {
                        this.b++;
                    }
                }
                this.c = i7 % 8;
            } else {
                i3 = i5;
            }
            g();
        }
        return i3;
    }

    public boolean c() {
        int i = this.b;
        int i2 = this.c;
        int i3 = 0;
        while (this.b < this.d && !b()) {
            i3++;
        }
        boolean z = this.b == this.d;
        this.b = i;
        this.c = i2;
        return !z && a() >= (i3 * 2) + 1;
    }

    public int d() {
        return f();
    }

    public int e() {
        int iF = f();
        return (iF % 2 == 0 ? -1 : 1) * ((iF + 1) / 2);
    }

    private int f() {
        int i = 0;
        while (!b()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? c(i) : 0);
    }

    private void g() {
        dl.b(this.b >= 0 && this.c >= 0 && this.c < 8 && (this.b < this.d || (this.b == this.d && this.c == 0)));
    }
}
