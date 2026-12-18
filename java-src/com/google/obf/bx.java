package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bx extends cb {
    private final boolean b;
    private final dv c;
    private final dw d;
    private int e;
    private int f;
    private boolean g;
    private long h;
    private q i;
    private int j;
    private long k;

    public bx(ar arVar, boolean z) {
        super(arVar);
        this.b = z;
        this.c = new dv(new byte[8]);
        this.d = new dw(this.c.a);
        this.e = 0;
    }

    @Override // com.google.obf.cb
    public void a() {
        this.e = 0;
        this.f = 0;
        this.g = false;
    }

    @Override // com.google.obf.cb
    public void a(long j, boolean z) {
        this.k = j;
    }

    @Override // com.google.obf.cb
    public void a(dw dwVar) {
        while (dwVar.b() > 0) {
            switch (this.e) {
                case 0:
                    if (b(dwVar)) {
                        this.e = 1;
                        this.d.a[0] = 11;
                        this.d.a[1] = 119;
                        this.f = 2;
                    }
                    break;
                case 1:
                    if (a(dwVar, this.d.a, 8)) {
                        c();
                        this.d.c(0);
                        this.a.a(this.d, 8);
                        this.e = 2;
                    }
                    break;
                case 2:
                    int iMin = Math.min(dwVar.b(), this.j - this.f);
                    this.a.a(dwVar, iMin);
                    this.f = iMin + this.f;
                    if (this.f == this.j) {
                        this.a.a(this.k, 1, this.j, 0, null);
                        this.k += this.h;
                        this.e = 0;
                    }
                    break;
            }
        }
    }

    @Override // com.google.obf.cb
    public void b() {
    }

    private boolean a(dw dwVar, byte[] bArr, int i) {
        int iMin = Math.min(dwVar.b(), i - this.f);
        dwVar.a(bArr, this.f, iMin);
        this.f = iMin + this.f;
        return this.f == i;
    }

    private boolean b(dw dwVar) {
        while (dwVar.b() > 0) {
            if (!this.g) {
                this.g = dwVar.f() == 11;
            } else {
                int iF = dwVar.f();
                if (iF == 119) {
                    this.g = false;
                    return true;
                }
                this.g = iF == 11;
            }
        }
        return false;
    }

    private void c() {
        int iA;
        q qVarA;
        if (this.i == null) {
            if (this.b) {
                qVarA = dk.b(this.c, (String) null, -1L, (String) null);
            } else {
                qVarA = dk.a(this.c, (String) null, -1L, (String) null);
            }
            this.i = qVarA;
            this.a.a(this.i);
        }
        this.j = this.b ? dk.b(this.c.a) : dk.a(this.c.a);
        if (this.b) {
            iA = dk.c(this.c.a);
        } else {
            iA = dk.a();
        }
        this.h = (int) ((((long) iA) * 1000000) / ((long) this.i.r));
    }
}
