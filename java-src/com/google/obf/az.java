package com.google.obf;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class az implements aj {
    private static final int a = ea.c("Xing");
    private static final int b = ea.c("Info");
    private static final int c = ea.c("VBRI");
    private final long d;
    private final dw e;
    private final dt f;
    private al g;
    private ar h;
    private int i;
    private an j;
    private a k;
    private long l;
    private long m;
    private int n;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    interface a extends aq {
        long a(long j);

        long b();
    }

    public az() {
        this(-1L);
    }

    public az(long j) {
        this.d = j;
        this.e = new dw(4);
        this.f = new dt();
        this.l = -1L;
    }

    @Override // com.google.obf.aj
    public boolean a(ak akVar) throws InterruptedException, IOException {
        return a(akVar, true);
    }

    @Override // com.google.obf.aj
    public void a(al alVar) {
        this.g = alVar;
        this.h = alVar.d(0);
        alVar.f();
    }

    @Override // com.google.obf.aj
    public void b() {
        this.i = 0;
        this.m = 0L;
        this.l = -1L;
        this.n = 0;
    }

    @Override // com.google.obf.aj
    public void c() {
    }

    @Override // com.google.obf.aj
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        if (this.i == 0 && !d(akVar)) {
            return -1;
        }
        if (this.k == null) {
            e(akVar);
            this.g.a(this.k);
            q qVarA = q.a(null, this.f.b, -1, 4096, this.k.b(), this.f.e, this.f.d, null, null);
            if (this.j != null) {
                qVarA = qVarA.a(this.j.a, this.j.b);
            }
            this.h.a(qVarA);
        }
        return b(akVar);
    }

    private int b(ak akVar) throws InterruptedException, IOException {
        if (this.n == 0) {
            if (!c(akVar)) {
                return -1;
            }
            if (this.l == -1) {
                this.l = this.k.a(akVar.c());
                if (this.d != -1) {
                    this.l = (this.d - this.k.a(0L)) + this.l;
                }
            }
            this.n = this.f.c;
        }
        int iA = this.h.a(akVar, this.n, true);
        if (iA == -1) {
            return -1;
        }
        this.n -= iA;
        if (this.n > 0) {
            return 0;
        }
        this.h.a(((this.m * 1000000) / ((long) this.f.d)) + this.l, 1, this.f.c, 0, null);
        this.m += (long) this.f.g;
        this.n = 0;
        return 0;
    }

    private boolean c(ak akVar) throws InterruptedException, IOException {
        akVar.a();
        if (!akVar.b(this.e.a, 0, 4, true)) {
            return false;
        }
        this.e.c(0);
        int iM = this.e.m();
        if ((iM & (-128000)) == (this.i & (-128000)) && dt.a(iM) != -1) {
            dt.a(iM, this.f);
            return true;
        }
        this.i = 0;
        akVar.b(1);
        return d(akVar);
    }

    private boolean d(ak akVar) throws InterruptedException, IOException {
        try {
            return a(akVar, false);
        } catch (EOFException e) {
            return false;
        }
    }

    private boolean a(ak akVar, boolean z) throws InterruptedException, IOException {
        int i;
        int iA;
        int i2 = 0;
        akVar.a();
        if (akVar.c() == 0) {
            this.j = ay.a(akVar);
            int iB = (int) akVar.b();
            if (!z) {
                akVar.b(iB);
            }
            i = iB;
        } else {
            i = 0;
        }
        while (true) {
            if (z && i2 == 4096) {
                return false;
            }
            if (!z && i2 == 131072) {
                throw new s("Searched too many bytes.");
            }
            if (!akVar.b(this.e.a, 0, 4, true)) {
                return false;
            }
            this.e.c(0);
            int iM = this.e.m();
            if ((i2 != 0 && (iM & (-128000)) != (i2 & (-128000))) || (iA = dt.a(iM)) == -1) {
                int i3 = i2 + 1;
                if (z) {
                    akVar.a();
                    akVar.c(i + i3);
                    iM = 0;
                    i2 = 0;
                    i2 = i3;
                } else {
                    akVar.b(1);
                    iM = 0;
                    i2 = 0;
                    i2 = i3;
                }
            } else {
                i2++;
                if (i2 == 1) {
                    dt.a(iM, this.f);
                } else {
                    if (i2 == 4) {
                        if (z) {
                            akVar.b(i + i2);
                        } else {
                            akVar.a();
                        }
                        this.i = i2;
                        return true;
                    }
                    iM = i2;
                }
                akVar.c(iA - 4);
            }
            i2 = iM;
        }
    }

    private void e(ak akVar) throws InterruptedException, IOException {
        int iM;
        int i = 21;
        dw dwVar = new dw(this.f.c);
        akVar.c(dwVar.a, 0, this.f.c);
        long jC = akVar.c();
        long jD = akVar.d();
        if ((this.f.a & 1) != 0) {
            if (this.f.e != 1) {
                i = 36;
            }
        } else if (this.f.e == 1) {
            i = 13;
        }
        if (dwVar.c() >= i + 4) {
            dwVar.c(i);
            iM = dwVar.m();
        } else {
            iM = 0;
        }
        if (iM == a || iM == b) {
            this.k = bb.a(this.f, dwVar, jC, jD);
            if (this.k != null && this.j == null) {
                akVar.a();
                akVar.c(i + 141);
                akVar.c(this.e.a, 0, 3);
                this.e.c(0);
                this.j = an.a(this.e.j());
            }
            akVar.b(this.f.c);
        } else if (dwVar.c() >= 40) {
            dwVar.c(36);
            if (dwVar.m() == c) {
                this.k = ba.a(this.f, dwVar, jC, jD);
                akVar.b(this.f.c);
            }
        }
        if (this.k == null) {
            akVar.a();
            akVar.c(this.e.a, 0, 4);
            this.e.c(0);
            dt.a(this.e.m(), this.f);
            this.k = new ax(akVar.c(), this.f.f, jD);
        }
    }
}
