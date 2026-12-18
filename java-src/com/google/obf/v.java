package com.google.obf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class v extends x {
    private final u.a[] a;
    private int[] b;
    private int[] c;
    private u.a d;
    private int e;
    private long f;

    public v(u... uVarArr) {
        this.a = new u.a[uVarArr.length];
        for (int i = 0; i < uVarArr.length; i++) {
            this.a[i] = uVarArr[i].a();
        }
    }

    protected abstract void a(long j) throws g;

    protected abstract void a(long j, long j2, boolean z) throws g;

    protected abstract boolean a(q qVar) throws o.b;

    @Override // com.google.obf.x
    protected final boolean c(long j) throws g {
        boolean zA = true;
        for (int i = 0; i < this.a.length; i++) {
            zA &= this.a[i].a(j);
        }
        if (!zA) {
            return false;
        }
        int iC = 0;
        for (int i2 = 0; i2 < this.a.length; i2++) {
            iC += this.a[i2].c();
        }
        long jMax = 0;
        int i3 = 0;
        int[] iArr = new int[iC];
        int[] iArr2 = new int[iC];
        int length = this.a.length;
        for (int i4 = 0; i4 < length; i4++) {
            u.a aVar = this.a[i4];
            int iC2 = aVar.c();
            for (int i5 = 0; i5 < iC2; i5++) {
                q qVarA = aVar.a(i5);
                try {
                    if (a(qVarA)) {
                        iArr[i3] = i4;
                        iArr2[i3] = i5;
                        i3++;
                        if (jMax != -1) {
                            long j2 = qVarA.e;
                            if (j2 == -1) {
                                jMax = -1;
                            } else if (j2 != -2) {
                                jMax = Math.max(jMax, j2);
                            }
                        }
                    }
                } catch (o.b e) {
                    throw new g(e);
                }
            }
        }
        this.f = jMax;
        this.b = Arrays.copyOf(iArr, i3);
        this.c = Arrays.copyOf(iArr2, i3);
        return true;
    }

    @Override // com.google.obf.x
    protected void a(int i, long j, boolean z) throws g {
        long jE = e(j);
        this.d = this.a[this.b[i]];
        this.e = this.c[i];
        this.d.a(this.e, jE);
        a(jE);
    }

    @Override // com.google.obf.x
    protected void d(long j) throws g {
        long jE = e(j);
        this.d.b(jE);
        b(jE);
    }

    @Override // com.google.obf.x
    protected final void b(long j, long j2) throws g {
        long jE = e(j);
        a(b(jE), j2, this.d.b(this.e, jE));
    }

    @Override // com.google.obf.x
    protected long q() {
        return this.d.d();
    }

    @Override // com.google.obf.x
    protected long r() {
        return this.f;
    }

    @Override // com.google.obf.x
    protected void s() throws g {
        if (this.d != null) {
            a(this.d);
            return;
        }
        int length = this.a.length;
        for (int i = 0; i < length; i++) {
            a(this.a[i]);
        }
    }

    @Override // com.google.obf.x
    protected void g() throws g {
        this.d.c(this.e);
        this.d = null;
    }

    @Override // com.google.obf.x
    protected void t() throws g {
        int length = this.a.length;
        for (int i = 0; i < length; i++) {
            this.a[i].e();
        }
    }

    @Override // com.google.obf.x
    protected final int u() {
        return this.c.length;
    }

    @Override // com.google.obf.x
    protected final q b(int i) {
        return this.a[this.b[i]].a(this.c[i]);
    }

    protected long e(long j) {
        return j;
    }

    protected final int a(long j, r rVar, t tVar) {
        return this.d.a(this.e, j, rVar, tVar);
    }

    private long b(long j) throws g {
        long jB = this.d.b(this.e);
        if (jB != Long.MIN_VALUE) {
            a(jB);
            return jB;
        }
        return j;
    }

    private void a(u.a aVar) throws g {
        try {
            aVar.b();
        } catch (IOException e) {
            throw new g(e);
        }
    }
}
