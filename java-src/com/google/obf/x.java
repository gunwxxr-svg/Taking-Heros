package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class x implements h.a {
    private int a;

    protected abstract q b(int i);

    protected abstract void b(long j, long j2) throws g;

    protected abstract boolean c(long j) throws g;

    protected abstract void d(long j) throws g;

    protected abstract boolean e();

    protected abstract boolean f();

    protected abstract long q();

    protected abstract long r();

    protected abstract void s() throws g;

    protected abstract int u();

    protected k b() {
        return null;
    }

    protected final int v() {
        return this.a;
    }

    final int f(long j) throws g {
        dl.b(this.a == 0);
        this.a = c(j) ? 1 : 0;
        return this.a;
    }

    final void b(int i, long j, boolean z) throws g {
        dl.b(this.a == 1);
        this.a = 2;
        a(i, j, z);
    }

    protected void a(int i, long j, boolean z) throws g {
    }

    final void w() throws g {
        dl.b(this.a == 2);
        this.a = 3;
        c();
    }

    protected void c() throws g {
    }

    final void x() throws g {
        dl.b(this.a == 3);
        this.a = 2;
        d();
    }

    protected void d() throws g {
    }

    final void y() throws g {
        dl.b(this.a == 2);
        this.a = 1;
        g();
    }

    protected void g() throws g {
    }

    final void z() throws g {
        dl.b((this.a == 2 || this.a == 3 || this.a == -1) ? false : true);
        this.a = -1;
        t();
    }

    protected void t() throws g {
    }

    @Override // com.google.obf.h.a
    public void a(int i, Object obj) throws g {
    }
}
