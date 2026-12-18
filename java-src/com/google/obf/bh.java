package com.google.obf;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Stack;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class bh implements aj, aq {
    private static final int a = ea.c("qt  ");
    private int g;
    private int h;
    private long i;
    private int j;
    private dw k;
    private int l;
    private int m;
    private int n;
    private al o;
    private a[] p;
    private boolean q;
    private final dw d = new dw(16);
    private final Stack<bc.a> e = new Stack<>();
    private final dw b = new dw(du.a);
    private final dw c = new dw(4);

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a {
        public final bk a;
        public final bn b;
        public final ar c;
        public int d;

        public a(bk bkVar, bn bnVar, ar arVar) {
            this.a = bkVar;
            this.b = bnVar;
            this.c = arVar;
        }
    }

    public bh() {
        d();
    }

    @Override // com.google.obf.aj
    public boolean a(ak akVar) throws InterruptedException, IOException {
        return bj.b(akVar);
    }

    @Override // com.google.obf.aj
    public void a(al alVar) {
        this.o = alVar;
    }

    @Override // com.google.obf.aj
    public void b() {
        this.e.clear();
        this.j = 0;
        this.m = 0;
        this.n = 0;
        this.g = 0;
    }

    @Override // com.google.obf.aj
    public void c() {
    }

    @Override // com.google.obf.aj
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        while (true) {
            switch (this.g) {
                case 0:
                    if (akVar.c() == 0) {
                        d();
                    } else {
                        this.g = 3;
                    }
                    break;
                case 1:
                    if (!b(akVar)) {
                        return -1;
                    }
                    break;
                    break;
                case 2:
                    if (b(akVar, aoVar)) {
                        return 1;
                    }
                    break;
                default:
                    return c(akVar, aoVar);
            }
        }
    }

    @Override // com.google.obf.aq
    public boolean a() {
        return true;
    }

    @Override // com.google.obf.aq
    public long b(long j) {
        long j2 = Long.MAX_VALUE;
        for (int i = 0; i < this.p.length; i++) {
            bn bnVar = this.p[i].b;
            int iA = bnVar.a(j);
            if (iA == -1) {
                iA = bnVar.b(j);
            }
            this.p[i].d = iA;
            long j3 = bnVar.b[iA];
            if (j3 < j2) {
                j2 = j3;
            }
        }
        return j2;
    }

    private void d() {
        this.g = 1;
        this.j = 0;
    }

    private boolean b(ak akVar) throws InterruptedException, IOException {
        if (this.j == 0) {
            if (!akVar.a(this.d.a, 0, 8, true)) {
                return false;
            }
            this.j = 8;
            this.d.c(0);
            this.i = this.d.k();
            this.h = this.d.m();
        }
        if (this.i == 1) {
            akVar.b(this.d.a, 8, 8);
            this.j += 8;
            this.i = this.d.u();
        }
        if (b(this.h)) {
            long jC = (akVar.c() + this.i) - ((long) this.j);
            this.e.add(new bc.a(this.h, jC));
            if (this.i == this.j) {
                a(jC);
            } else {
                d();
            }
        } else if (a(this.h)) {
            dl.b(this.j == 8);
            dl.b(this.i <= 2147483647L);
            this.k = new dw((int) this.i);
            System.arraycopy(this.d.a, 0, this.k.a, 0, 8);
            this.g = 2;
        } else {
            this.k = null;
            this.g = 2;
        }
        return true;
    }

    private boolean b(ak akVar, ao aoVar) throws InterruptedException, IOException {
        boolean z;
        long j = this.i - ((long) this.j);
        long jC = akVar.c() + j;
        if (this.k != null) {
            akVar.b(this.k.a, this.j, (int) j);
            if (this.h == bc.a) {
                this.q = a(this.k);
                z = false;
            } else if (this.e.isEmpty()) {
                z = false;
            } else {
                this.e.peek().a(new bc.b(this.h, this.k));
                z = false;
            }
        } else if (j < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            akVar.b((int) j);
            z = false;
        } else {
            aoVar.a = j + akVar.c();
            z = true;
        }
        a(jC);
        return z && this.g != 3;
    }

    private void a(long j) throws s {
        while (!this.e.isEmpty() && this.e.peek().aP == j) {
            bc.a aVarPop = this.e.pop();
            if (aVarPop.aO == bc.B) {
                a(aVarPop);
                this.e.clear();
                this.g = 3;
            } else if (!this.e.isEmpty()) {
                this.e.peek().a(aVarPop);
            }
        }
        if (this.g != 3) {
            d();
        }
    }

    private static boolean a(dw dwVar) {
        dwVar.c(8);
        if (dwVar.m() == a) {
            return true;
        }
        dwVar.d(4);
        while (dwVar.b() > 0) {
            if (dwVar.m() == a) {
                return true;
            }
        }
        return false;
    }

    private void a(bc.a aVar) throws s {
        an anVarA;
        bk bkVarA;
        ArrayList arrayList = new ArrayList();
        long j = Long.MAX_VALUE;
        bc.b bVarD = aVar.d(bc.az);
        if (bVarD == null) {
            anVarA = null;
        } else {
            anVarA = bd.a(bVarD, this.q);
        }
        for (int i = 0; i < aVar.aR.size(); i++) {
            bc.a aVar2 = aVar.aR.get(i);
            if (aVar2.aO == bc.D && (bkVarA = bd.a(aVar2, aVar.d(bc.C), -1L, this.q)) != null) {
                bn bnVarA = bd.a(bkVarA, aVar2.e(bc.E).e(bc.F).e(bc.G));
                if (bnVarA.a != 0) {
                    a aVar3 = new a(bkVarA, bnVarA, this.o.d(i));
                    q qVarA = bkVarA.l.a(bnVarA.d + 30);
                    if (anVarA != null) {
                        qVarA = qVarA.a(anVarA.a, anVarA.b);
                    }
                    aVar3.c.a(qVarA);
                    arrayList.add(aVar3);
                    long j2 = bnVarA.b[0];
                    if (j2 < j) {
                        j = j2;
                    }
                }
            }
        }
        this.p = (a[]) arrayList.toArray(new a[0]);
        this.o.f();
        this.o.a(this);
    }

    private int c(ak akVar, ao aoVar) throws InterruptedException, IOException {
        int iE = e();
        if (iE == -1) {
            return -1;
        }
        a aVar = this.p[iE];
        ar arVar = aVar.c;
        int i = aVar.d;
        long j = aVar.b.b[i];
        long jC = (j - akVar.c()) + ((long) this.m);
        if (jC < 0 || jC >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            aoVar.a = j;
            return 1;
        }
        akVar.b((int) jC);
        this.l = aVar.b.c[i];
        if (aVar.a.p != -1) {
            byte[] bArr = this.c.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i2 = aVar.a.p;
            int i3 = 4 - aVar.a.p;
            while (this.m < this.l) {
                if (this.n == 0) {
                    akVar.b(this.c.a, i3, i2);
                    this.c.c(0);
                    this.n = this.c.s();
                    this.b.c(0);
                    arVar.a(this.b, 4);
                    this.m += 4;
                    this.l += i3;
                } else {
                    int iA = arVar.a(akVar, this.n, false);
                    this.m += iA;
                    this.n -= iA;
                }
            }
        } else {
            while (this.m < this.l) {
                int iA2 = arVar.a(akVar, this.l - this.m, false);
                this.m += iA2;
                this.n -= iA2;
            }
        }
        arVar.a(aVar.b.e[i], aVar.b.f[i], this.l, 0, null);
        aVar.d++;
        this.m = 0;
        this.n = 0;
        return 0;
    }

    private int e() {
        int i = -1;
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < this.p.length; i2++) {
            a aVar = this.p[i2];
            int i3 = aVar.d;
            if (i3 != aVar.b.a) {
                long j2 = aVar.b.b[i3];
                if (j2 < j) {
                    j = j2;
                    i = i2;
                }
            }
        }
        return i;
    }

    private static boolean a(int i) {
        return i == bc.R || i == bc.C || i == bc.S || i == bc.T || i == bc.am || i == bc.an || i == bc.ao || i == bc.Q || i == bc.ap || i == bc.aq || i == bc.ar || i == bc.as || i == bc.at || i == bc.O || i == bc.a || i == bc.az;
    }

    private static boolean b(int i) {
        return i == bc.B || i == bc.D || i == bc.E || i == bc.F || i == bc.G || i == bc.P;
    }
}
