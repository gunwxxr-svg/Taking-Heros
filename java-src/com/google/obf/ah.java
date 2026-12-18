package com.google.obf;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class ah implements ar {
    private final ap a;
    private final t b = new t(0);
    private boolean c = true;
    private long d = Long.MIN_VALUE;
    private long e = Long.MIN_VALUE;
    private volatile long f = Long.MIN_VALUE;
    private volatile q g;

    public ah(cx cxVar) {
        this.a = new ap(cxVar);
    }

    public void a() {
        this.a.a();
        this.c = true;
        this.d = Long.MIN_VALUE;
        this.e = Long.MIN_VALUE;
        this.f = Long.MIN_VALUE;
    }

    public boolean b() {
        return this.g != null;
    }

    public q c() {
        return this.g;
    }

    public long d() {
        return this.f;
    }

    public boolean e() {
        return !f();
    }

    public boolean a(t tVar) {
        if (!f()) {
            return false;
        }
        this.a.b(tVar);
        this.c = false;
        this.d = tVar.e;
        return true;
    }

    public void a(long j) {
        while (this.a.a(this.b) && this.b.e < j) {
            this.a.b();
            this.c = true;
        }
        this.d = Long.MIN_VALUE;
    }

    public boolean b(long j) {
        return this.a.a(j);
    }

    private boolean f() {
        boolean zA = this.a.a(this.b);
        if (this.c) {
            while (zA && !this.b.c()) {
                this.a.b();
                zA = this.a.a(this.b);
            }
        }
        if (zA) {
            return this.e == Long.MIN_VALUE || this.b.e < this.e;
        }
        return false;
    }

    @Override // com.google.obf.ar
    public void a(q qVar) {
        this.g = qVar;
    }

    @Override // com.google.obf.ar
    public int a(ak akVar, int i, boolean z) throws InterruptedException, IOException {
        return this.a.a(akVar, i, z);
    }

    @Override // com.google.obf.ar
    public void a(dw dwVar, int i) {
        this.a.a(dwVar, i);
    }

    @Override // com.google.obf.ar
    public void a(long j, int i, int i2, int i3, byte[] bArr) {
        this.f = Math.max(this.f, j);
        this.a.a(j, i, (this.a.c() - ((long) i2)) - ((long) i3), i2, bArr);
    }
}
