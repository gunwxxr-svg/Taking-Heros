package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class af implements aq {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;

    public af(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.a = iArr.length;
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
    }

    public int a(long j) {
        return ea.a(this.e, j, true, true);
    }

    @Override // com.google.obf.aq
    public boolean a() {
        return true;
    }

    @Override // com.google.obf.aq
    public long b(long j) {
        return this.c[a(j)];
    }
}
