package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class cg extends cb {
    private final dw b;
    private final dt c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private long h;
    private int i;
    private long j;

    public cg(ar arVar) {
        super(arVar);
        this.d = 0;
        this.b = new dw(4);
        this.b.a[0] = -1;
        this.c = new dt();
    }

    @Override // com.google.obf.cb
    public void a() {
        this.d = 0;
        this.e = 0;
        this.g = false;
    }

    @Override // com.google.obf.cb
    public void a(long j, boolean z) {
        this.j = j;
    }

    @Override // com.google.obf.cb
    public void a(dw dwVar) {
        while (dwVar.b() > 0) {
            switch (this.d) {
                case 0:
                    b(dwVar);
                    break;
                case 1:
                    c(dwVar);
                    break;
                case 2:
                    d(dwVar);
                    break;
            }
        }
    }

    @Override // com.google.obf.cb
    public void b() {
    }

    private void b(dw dwVar) {
        byte[] bArr = dwVar.a;
        int iD = dwVar.d();
        int iC = dwVar.c();
        for (int i = iD; i < iC; i++) {
            boolean z = (bArr[i] & 255) == 255;
            boolean z2 = this.g && (bArr[i] & 224) == 224;
            this.g = z;
            if (z2) {
                dwVar.c(i + 1);
                this.g = false;
                this.b.a[1] = bArr[i];
                this.e = 2;
                this.d = 1;
                return;
            }
        }
        dwVar.c(iC);
    }

    private void c(dw dwVar) {
        int iMin = Math.min(dwVar.b(), 4 - this.e);
        dwVar.a(this.b.a, this.e, iMin);
        this.e = iMin + this.e;
        if (this.e >= 4) {
            this.b.c(0);
            if (!dt.a(this.b.m(), this.c)) {
                this.e = 0;
                this.d = 1;
                return;
            }
            this.i = this.c.c;
            if (!this.f) {
                this.h = (1000000 * ((long) this.c.g)) / ((long) this.c.d);
                this.a.a(q.a(null, this.c.b, -1, 4096, -1L, this.c.e, this.c.d, null, null));
                this.f = true;
            }
            this.b.c(0);
            this.a.a(this.b, 4);
            this.d = 2;
        }
    }

    private void d(dw dwVar) {
        int iMin = Math.min(dwVar.b(), this.i - this.e);
        this.a.a(dwVar, iMin);
        this.e = iMin + this.e;
        if (this.e >= this.i) {
            this.a.a(this.j, 1, this.i, 0, null);
            this.j += this.h;
            this.e = 0;
            this.d = 0;
        }
    }
}
