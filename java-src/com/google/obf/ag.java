package com.google.obf;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class ag implements ak {
    private static final byte[] a = new byte[4096];
    private final da b;
    private final long c;
    private long d;
    private byte[] e = new byte[8192];
    private int f;
    private int g;

    public ag(da daVar, long j, long j2) {
        this.b = daVar;
        this.d = j;
        this.c = j2;
    }

    @Override // com.google.obf.ak
    public int a(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int iD = d(bArr, i, i2);
        if (iD == 0) {
            iD = a(bArr, i, i2, 0, true);
        }
        g(iD);
        return iD;
    }

    @Override // com.google.obf.ak
    public boolean a(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, IOException {
        int iD = d(bArr, i, i2);
        while (iD < i2 && iD != -1) {
            iD = a(bArr, i, i2, iD, z);
        }
        g(iD);
        return iD != -1;
    }

    @Override // com.google.obf.ak
    public void b(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        a(bArr, i, i2, false);
    }

    @Override // com.google.obf.ak
    public int a(int i) throws InterruptedException, IOException {
        int iE = e(i);
        if (iE == 0) {
            iE = a(a, 0, Math.min(i, a.length), 0, true);
        }
        g(iE);
        return iE;
    }

    public boolean a(int i, boolean z) throws InterruptedException, IOException {
        int iE = e(i);
        while (iE < i && iE != -1) {
            iE = a(a, -iE, Math.min(i, a.length + iE), iE, z);
        }
        g(iE);
        return iE != -1;
    }

    @Override // com.google.obf.ak
    public void b(int i) throws InterruptedException, IOException {
        a(i, false);
    }

    @Override // com.google.obf.ak
    public boolean b(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, IOException {
        if (!b(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // com.google.obf.ak
    public void c(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        b(bArr, i, i2, false);
    }

    public boolean b(int i, boolean z) throws InterruptedException, IOException {
        d(i);
        int iMin = Math.min(this.g - this.f, i);
        while (iMin < i) {
            iMin = a(this.e, this.f, i, iMin, z);
            if (iMin == -1) {
                return false;
            }
        }
        this.f += i;
        this.g = Math.max(this.g, this.f);
        return true;
    }

    @Override // com.google.obf.ak
    public void c(int i) throws InterruptedException, IOException {
        b(i, false);
    }

    @Override // com.google.obf.ak
    public void a() {
        this.f = 0;
    }

    @Override // com.google.obf.ak
    public long b() {
        return this.d + ((long) this.f);
    }

    @Override // com.google.obf.ak
    public long c() {
        return this.d;
    }

    @Override // com.google.obf.ak
    public long d() {
        return this.c;
    }

    private void d(int i) {
        int i2 = this.f + i;
        if (i2 > this.e.length) {
            this.e = Arrays.copyOf(this.e, Math.max(this.e.length * 2, i2));
        }
    }

    private int e(int i) {
        int iMin = Math.min(this.g, i);
        f(iMin);
        return iMin;
    }

    private int d(byte[] bArr, int i, int i2) {
        if (this.g == 0) {
            return 0;
        }
        int iMin = Math.min(this.g, i2);
        System.arraycopy(this.e, 0, bArr, i, iMin);
        f(iMin);
        return iMin;
    }

    private void f(int i) {
        this.g -= i;
        this.f = 0;
        System.arraycopy(this.e, i, this.e, 0, this.g);
    }

    private int a(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, IOException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        int iA = this.b.a(bArr, i + i3, i2 - i3);
        if (iA == -1) {
            if (i3 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        return i3 + iA;
    }

    private void g(int i) {
        if (i != -1) {
            this.d += (long) i;
        }
    }
}
