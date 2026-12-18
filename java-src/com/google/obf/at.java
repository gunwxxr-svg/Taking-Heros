package com.google.obf;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class at implements aj, aq {
    private static final int d = ea.c("FLV");
    public int a;
    public int b;
    public long c;
    private al j;
    private int l;
    private as m;
    private aw n;
    private au o;
    private final dw e = new dw(4);
    private final dw g = new dw(9);
    private final dw h = new dw(11);
    private final dw i = new dw();
    private int k = 1;

    @Override // com.google.obf.aj
    public boolean a(ak akVar) throws InterruptedException, IOException {
        akVar.c(this.e.a, 0, 3);
        this.e.c(0);
        if (this.e.j() != d) {
            return false;
        }
        akVar.c(this.e.a, 0, 2);
        this.e.c(0);
        if ((this.e.g() & 250) != 0) {
            return false;
        }
        akVar.c(this.e.a, 0, 4);
        this.e.c(0);
        int iM = this.e.m();
        akVar.a();
        akVar.c(iM);
        akVar.c(this.e.a, 0, 4);
        this.e.c(0);
        return this.e.m() == 0;
    }

    @Override // com.google.obf.aj
    public void a(al alVar) {
        this.j = alVar;
    }

    @Override // com.google.obf.aj
    public void b() {
        this.k = 1;
        this.l = 0;
    }

    @Override // com.google.obf.aj
    public void c() {
    }

    @Override // com.google.obf.aj
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        while (true) {
            switch (this.k) {
                case 1:
                    if (!b(akVar)) {
                        return -1;
                    }
                    break;
                    break;
                case 2:
                    c(akVar);
                    break;
                case 3:
                    if (!d(akVar)) {
                        return -1;
                    }
                    break;
                    break;
                case 4:
                    if (e(akVar)) {
                        return 0;
                    }
                    break;
            }
        }
    }

    private boolean b(ak akVar) throws InterruptedException, IOException {
        if (!akVar.a(this.g.a, 0, 9, true)) {
            return false;
        }
        this.g.c(0);
        this.g.d(4);
        int iF = this.g.f();
        boolean z = (iF & 4) != 0;
        boolean z2 = (iF & 1) != 0;
        if (z && this.m == null) {
            this.m = new as(this.j.d(8));
        }
        if (z2 && this.n == null) {
            this.n = new aw(this.j.d(9));
        }
        if (this.o == null) {
            this.o = new au(null);
        }
        this.j.f();
        this.j.a(this);
        this.l = (this.g.m() - 9) + 4;
        this.k = 2;
        return true;
    }

    private void c(ak akVar) throws InterruptedException, IOException {
        akVar.b(this.l);
        this.l = 0;
        this.k = 3;
    }

    private boolean d(ak akVar) throws InterruptedException, IOException {
        if (!akVar.a(this.h.a, 0, 11, true)) {
            return false;
        }
        this.h.c(0);
        this.a = this.h.f();
        this.b = this.h.j();
        this.c = this.h.j();
        this.c = (((long) (this.h.f() << 24)) | this.c) * 1000;
        this.h.d(3);
        this.k = 4;
        return true;
    }

    private boolean e(ak akVar) throws InterruptedException, IOException {
        boolean z = true;
        if (this.a == 8 && this.m != null) {
            this.m.b(f(akVar), this.c);
        } else if (this.a == 9 && this.n != null) {
            this.n.b(f(akVar), this.c);
        } else if (this.a == 18 && this.o != null) {
            this.o.b(f(akVar), this.c);
            if (this.o.a() != -1) {
                if (this.m != null) {
                    this.m.a(this.o.a());
                }
                if (this.n != null) {
                    this.n.a(this.o.a());
                }
            }
        } else {
            akVar.b(this.b);
            z = false;
        }
        this.l = 4;
        this.k = 2;
        return z;
    }

    private dw f(ak akVar) throws InterruptedException, IOException {
        if (this.b > this.i.e()) {
            this.i.a(new byte[Math.max(this.i.e() * 2, this.b)], 0);
        } else {
            this.i.c(0);
        }
        this.i.b(this.b);
        akVar.b(this.i.a, 0, this.b);
        return this.i;
    }

    @Override // com.google.obf.aq
    public boolean a() {
        return false;
    }

    @Override // com.google.obf.aq
    public long b(long j) {
        return 0L;
    }
}
