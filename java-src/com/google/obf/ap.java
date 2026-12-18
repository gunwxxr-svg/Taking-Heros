package com.google.obf;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class ap {
    private final cx a;
    private final int b;
    private final a c = new a();
    private final LinkedBlockingDeque<cw> d = new LinkedBlockingDeque<>();
    private final b e = new b();
    private final dw f = new dw(32);
    private long g;
    private long h;
    private cw i;
    private int j;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class b {
        public long a;
        public byte[] b;

        private b() {
        }
    }

    public ap(cx cxVar) {
        this.a = cxVar;
        this.b = cxVar.b();
        this.j = this.b;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a {
        private int g;
        private int h;
        private int i;
        private int j;
        private int a = 1000;
        private long[] b = new long[this.a];
        private long[] e = new long[this.a];
        private int[] d = new int[this.a];
        private int[] c = new int[this.a];
        private byte[][] f = new byte[this.a][];

        public void a() {
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.g = 0;
        }

        public synchronized boolean a(t tVar, b bVar) {
            boolean z;
            if (this.g == 0) {
                z = false;
            } else {
                tVar.e = this.e[this.i];
                tVar.c = this.c[this.i];
                tVar.d = this.d[this.i];
                bVar.a = this.b[this.i];
                bVar.b = this.f[this.i];
                z = true;
            }
            return z;
        }

        public synchronized long b() {
            long j;
            this.g--;
            int i = this.i;
            this.i = i + 1;
            this.h++;
            if (this.i == this.a) {
                this.i = 0;
            }
            if (this.g > 0) {
                j = this.b[this.i];
            } else {
                j = this.b[i] + ((long) this.c[i]);
            }
            return j;
        }

        public synchronized long a(long j) {
            long j2 = -1;
            synchronized (this) {
                if (this.g != 0 && j >= this.e[this.i]) {
                    if (j <= this.e[(this.j == 0 ? this.a : this.j) - 1]) {
                        int i = 0;
                        int i2 = this.i;
                        int i3 = -1;
                        while (i2 != this.j && this.e[i2] <= j) {
                            if ((this.d[i2] & 1) != 0) {
                                i3 = i;
                            }
                            i2 = (i2 + 1) % this.a;
                            i++;
                        }
                        if (i3 != -1) {
                            this.g -= i3;
                            this.i = (this.i + i3) % this.a;
                            this.h += i3;
                            j2 = this.b[this.i];
                        }
                    }
                }
            }
            return j2;
        }

        public synchronized void a(long j, int i, long j2, int i2, byte[] bArr) {
            this.e[this.j] = j;
            this.b[this.j] = j2;
            this.c[this.j] = i2;
            this.d[this.j] = i;
            this.f[this.j] = bArr;
            this.g++;
            if (this.g == this.a) {
                int i3 = this.a + 1000;
                long[] jArr = new long[i3];
                long[] jArr2 = new long[i3];
                int[] iArr = new int[i3];
                int[] iArr2 = new int[i3];
                byte[][] bArr2 = new byte[i3][];
                int i4 = this.a - this.i;
                System.arraycopy(this.b, this.i, jArr, 0, i4);
                System.arraycopy(this.e, this.i, jArr2, 0, i4);
                System.arraycopy(this.d, this.i, iArr, 0, i4);
                System.arraycopy(this.c, this.i, iArr2, 0, i4);
                System.arraycopy(this.f, this.i, bArr2, 0, i4);
                int i5 = this.i;
                System.arraycopy(this.b, 0, jArr, i4, i5);
                System.arraycopy(this.e, 0, jArr2, i4, i5);
                System.arraycopy(this.d, 0, iArr, i4, i5);
                System.arraycopy(this.c, 0, iArr2, i4, i5);
                System.arraycopy(this.f, 0, bArr2, i4, i5);
                this.b = jArr;
                this.e = jArr2;
                this.d = iArr;
                this.c = iArr2;
                this.f = bArr2;
                this.i = 0;
                this.j = this.a;
                this.g = this.a;
                this.a = i3;
            } else {
                this.j++;
                if (this.j == this.a) {
                    this.j = 0;
                }
            }
        }
    }

    public void a() {
        this.c.a();
        this.a.a((cw[]) this.d.toArray(new cw[this.d.size()]));
        this.d.clear();
        this.g = 0L;
        this.h = 0L;
        this.i = null;
        this.j = this.b;
    }

    public boolean a(t tVar) {
        return this.c.a(tVar, this.e);
    }

    public void b() {
        b(this.c.b());
    }

    public boolean a(long j) {
        long jA = this.c.a(j);
        if (jA == -1) {
            return false;
        }
        b(jA);
        return true;
    }

    public boolean b(t tVar) {
        if (!this.c.a(tVar, this.e)) {
            return false;
        }
        if (tVar.a()) {
            a(tVar, this.e);
        }
        tVar.a(tVar.c);
        a(this.e.a, tVar.b, tVar.c);
        b(this.c.b());
        return true;
    }

    private void a(t tVar, b bVar) {
        int iG;
        long j;
        long j2 = bVar.a;
        a(j2, this.f.a, 1);
        long j3 = 1 + j2;
        byte b2 = this.f.a[0];
        boolean z = (b2 & 128) != 0;
        int i = b2 & 127;
        if (tVar.a.a == null) {
            tVar.a.a = new byte[16];
        }
        a(j3, tVar.a.a, i);
        long j4 = j3 + ((long) i);
        if (z) {
            a(j4, this.f.a, 2);
            this.f.c(0);
            iG = this.f.g();
            j = j4 + 2;
        } else {
            iG = 1;
            j = j4;
        }
        int[] iArr = tVar.a.d;
        if (iArr == null || iArr.length < iG) {
            iArr = new int[iG];
        }
        int[] iArr2 = tVar.a.e;
        if (iArr2 == null || iArr2.length < iG) {
            iArr2 = new int[iG];
        }
        if (z) {
            int i2 = iG * 6;
            b(this.f, i2);
            a(j, this.f.a, i2);
            j += (long) i2;
            this.f.c(0);
            for (int i3 = 0; i3 < iG; i3++) {
                iArr[i3] = this.f.g();
                iArr2[i3] = this.f.s();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = tVar.c - ((int) (j - bVar.a));
        }
        tVar.a.a(iG, iArr, iArr2, bVar.b, tVar.a.a, 1);
        int i4 = (int) (j - bVar.a);
        bVar.a += (long) i4;
        tVar.c -= i4;
    }

    private void a(long j, ByteBuffer byteBuffer, int i) {
        while (i > 0) {
            b(j);
            int i2 = (int) (j - this.g);
            int iMin = Math.min(i, this.b - i2);
            cw cwVarPeek = this.d.peek();
            byteBuffer.put(cwVarPeek.a, cwVarPeek.a(i2), iMin);
            j += (long) iMin;
            i -= iMin;
        }
    }

    private void a(long j, byte[] bArr, int i) {
        int i2 = 0;
        while (i2 < i) {
            b(j);
            int i3 = (int) (j - this.g);
            int iMin = Math.min(i - i2, this.b - i3);
            cw cwVarPeek = this.d.peek();
            System.arraycopy(cwVarPeek.a, cwVarPeek.a(i3), bArr, i2, iMin);
            j += (long) iMin;
            i2 += iMin;
        }
    }

    private void b(long j) {
        int i = ((int) (j - this.g)) / this.b;
        for (int i2 = 0; i2 < i; i2++) {
            this.a.a(this.d.remove());
            this.g += (long) this.b;
        }
    }

    private static void b(dw dwVar, int i) {
        if (dwVar.c() < i) {
            dwVar.a(new byte[i], i);
        }
    }

    public long c() {
        return this.h;
    }

    public int a(ak akVar, int i, boolean z) throws InterruptedException, IOException {
        int iA = akVar.a(this.i.a, this.i.a(this.j), a(i));
        if (iA == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        this.j += iA;
        this.h += (long) iA;
        return iA;
    }

    public void a(dw dwVar, int i) {
        while (i > 0) {
            int iA = a(i);
            dwVar.a(this.i.a, this.i.a(this.j), iA);
            this.j += iA;
            this.h += (long) iA;
            i -= iA;
        }
    }

    public void a(long j, int i, long j2, int i2, byte[] bArr) {
        this.c.a(j, i, j2, i2, bArr);
    }

    private int a(int i) {
        if (this.j == this.b) {
            this.j = 0;
            this.i = this.a.a();
            this.d.add(this.i);
        }
        return Math.min(i, this.b - this.j);
    }
}
