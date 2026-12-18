package com.google.obf;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bq {
    private final bs.b a = new bs.b();
    private final dw b = new dw(282);
    private final bs.a c = new bs.a();
    private int d = -1;
    private long e;

    bq() {
    }

    public void a() {
        this.a.a();
        this.b.a();
        this.d = -1;
    }

    public boolean a(ak akVar, dw dwVar) throws InterruptedException, IOException {
        boolean z;
        int i;
        dl.b((akVar == null || dwVar == null) ? false : true);
        for (boolean z2 = false; !z2; z2 = z) {
            if (this.d < 0) {
                if (!bs.a(akVar, this.a, this.b, true)) {
                    return false;
                }
                int i2 = this.a.h;
                if ((this.a.b & 1) == 1 && dwVar.c() == 0) {
                    bs.a(this.a, 0, this.c);
                    i = this.c.b + 0;
                    i2 += this.c.a;
                } else {
                    i = 0;
                }
                akVar.b(i2);
                this.d = i;
            }
            bs.a(this.a, this.d, this.c);
            int i3 = this.c.b + this.d;
            if (this.c.a > 0) {
                akVar.b(dwVar.a, dwVar.c(), this.c.a);
                dwVar.b(dwVar.c() + this.c.a);
                z = this.a.j[i3 + (-1)] != 255;
            } else {
                z = z2;
            }
            if (i3 == this.a.g) {
                i3 = -1;
            }
            this.d = i3;
        }
        return true;
    }

    public long a(ak akVar) throws InterruptedException, IOException {
        dl.a(akVar.d() != -1);
        bs.a(akVar);
        this.a.a();
        while ((this.a.b & 4) != 4 && akVar.c() < akVar.d()) {
            bs.a(akVar, this.a, this.b, false);
            akVar.b(this.a.h + this.a.i);
        }
        return this.a.c;
    }

    public long a(ak akVar, long j) throws InterruptedException, IOException {
        bs.a(akVar);
        bs.a(akVar, this.a, this.b, false);
        while (this.a.c < j) {
            akVar.b(this.a.h + this.a.i);
            this.e = this.a.c;
            bs.a(akVar, this.a, this.b, false);
        }
        if (this.e == 0) {
            throw new s();
        }
        akVar.a();
        long j2 = this.e;
        this.e = 0L;
        this.d = -1;
        return j2;
    }
}
