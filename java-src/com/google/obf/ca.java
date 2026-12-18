package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class ca extends cb {
    private final dw b;
    private int c;
    private int d;
    private int e;
    private long f;
    private q g;
    private int h;
    private long i;

    public ca(ar arVar) {
        super(arVar);
        this.b = new dw(new byte[15]);
        this.b.a[0] = 127;
        this.b.a[1] = -2;
        this.b.a[2] = -128;
        this.b.a[3] = 1;
        this.c = 0;
    }

    @Override // com.google.obf.cb
    public void a() {
        this.c = 0;
        this.d = 0;
        this.e = 0;
    }

    @Override // com.google.obf.cb
    public void a(long j, boolean z) {
        this.i = j;
    }

    @Override // com.google.obf.cb
    public void a(dw dwVar) {
        while (dwVar.b() > 0) {
            switch (this.c) {
                case 0:
                    if (b(dwVar)) {
                        this.d = 4;
                        this.c = 1;
                    }
                    break;
                case 1:
                    if (a(dwVar, this.b.a, 15)) {
                        c();
                        this.b.c(0);
                        this.a.a(this.b, 15);
                        this.c = 2;
                    }
                    break;
                case 2:
                    int iMin = Math.min(dwVar.b(), this.h - this.d);
                    this.a.a(dwVar, iMin);
                    this.d = iMin + this.d;
                    if (this.d == this.h) {
                        this.a.a(this.i, 1, this.h, 0, null);
                        this.i += this.f;
                        this.c = 0;
                    }
                    break;
            }
        }
    }

    @Override // com.google.obf.cb
    public void b() {
    }

    private boolean a(dw dwVar, byte[] bArr, int i) {
        int iMin = Math.min(dwVar.b(), i - this.d);
        dwVar.a(bArr, this.d, iMin);
        this.d = iMin + this.d;
        return this.d == i;
    }

    private boolean b(dw dwVar) {
        while (dwVar.b() > 0) {
            this.e <<= 8;
            this.e |= dwVar.f();
            if (this.e == 2147385345) {
                this.e = 0;
                return true;
            }
        }
        return false;
    }

    private void c() {
        byte[] bArr = this.b.a;
        if (this.g == null) {
            this.g = dn.a(bArr, null, -1L, null);
            this.a.a(this.g);
        }
        this.h = dn.b(bArr);
        this.f = (int) ((((long) dn.a(bArr)) * 1000000) / ((long) this.g.r));
    }
}
