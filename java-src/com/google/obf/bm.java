package com.google.obf;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bm {
    public be a;
    public long b;
    public long c;
    public int d;
    public int[] e;
    public int[] f;
    public long[] g;
    public boolean[] h;
    public boolean i;
    public boolean[] j;
    public int k;
    public dw l;
    public boolean m;
    public bl n;
    public long o;

    bm() {
    }

    public void a() {
        this.d = 0;
        this.o = 0L;
        this.i = false;
        this.m = false;
        this.n = null;
    }

    public void a(int i) {
        this.d = i;
        if (this.e == null || this.e.length < this.d) {
            int i2 = (i * 125) / 100;
            this.e = new int[i2];
            this.f = new int[i2];
            this.g = new long[i2];
            this.h = new boolean[i2];
            this.j = new boolean[i2];
        }
    }

    public void b(int i) {
        if (this.l == null || this.l.c() < i) {
            this.l = new dw(i);
        }
        this.k = i;
        this.i = true;
        this.m = true;
    }

    public void a(ak akVar) throws InterruptedException, IOException {
        akVar.b(this.l.a, 0, this.k);
        this.l.c(0);
        this.m = false;
    }

    public void a(dw dwVar) {
        dwVar.a(this.l.a, 0, this.k);
        this.l.c(0);
        this.m = false;
    }

    public long c(int i) {
        return this.g[i] + ((long) this.f[i]);
    }
}
