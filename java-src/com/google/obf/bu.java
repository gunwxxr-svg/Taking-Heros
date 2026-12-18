package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bu {
    public final byte[] a;
    private int b;
    private int c;
    private int d;

    public bu(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public bu(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i * 8;
    }

    public boolean a() {
        return a(1) == 1;
    }

    public int a(int i) {
        int iMin;
        int i2;
        dl.b(b() + i <= this.b);
        if (i == 0) {
            return 0;
        }
        if (this.d != 0) {
            iMin = Math.min(i, 8 - this.d);
            i2 = (255 >>> (8 - iMin)) & (this.a[this.c] >>> this.d);
            this.d += iMin;
            if (this.d == 8) {
                this.c++;
                this.d = 0;
            }
        } else {
            iMin = 0;
            i2 = 0;
        }
        if (i - iMin > 7) {
            int i3 = (i - iMin) / 8;
            for (int i4 = 0; i4 < i3; i4++) {
                long j = i2;
                byte[] bArr = this.a;
                int i5 = this.c;
                this.c = i5 + 1;
                i2 = (int) (j | ((((long) bArr[i5]) & 255) << iMin));
                iMin += 8;
            }
        }
        int i6 = iMin;
        if (i > i6) {
            int i7 = i - i6;
            i2 |= ((255 >>> (8 - i7)) & this.a[this.c]) << i6;
            this.d += i7;
        }
        return i2;
    }

    public void b(int i) {
        dl.b(b() + i <= this.b);
        this.c += i / 8;
        this.d += i % 8;
        if (this.d > 7) {
            this.c++;
            this.d -= 8;
        }
    }

    public int b() {
        return (this.c * 8) + this.d;
    }
}
