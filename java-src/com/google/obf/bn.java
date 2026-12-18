package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bn {
    public final int a;
    public final long[] b;
    public final int[] c;
    public final int d;
    public final long[] e;
    public final int[] f;

    bn(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2) {
        dl.a(iArr.length == jArr2.length);
        dl.a(jArr.length == jArr2.length);
        dl.a(iArr2.length == jArr2.length);
        this.b = jArr;
        this.c = iArr;
        this.d = i;
        this.e = jArr2;
        this.f = iArr2;
        this.a = jArr.length;
    }

    public int a(long j) {
        for (int iA = ea.a(this.e, j, true, false); iA >= 0; iA--) {
            if ((this.f[iA] & 1) != 0) {
                return iA;
            }
        }
        return -1;
    }

    public int b(long j) {
        for (int iB = ea.b(this.e, j, true, false); iB < this.e.length; iB++) {
            if ((this.f[iB] & 1) != 0) {
                return iB;
            }
        }
        return -1;
    }
}
