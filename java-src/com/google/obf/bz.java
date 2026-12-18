package com.google.obf;

import android.support.v4.app.FrameMetricsAggregator;
import android.util.Log;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bz extends cb {
    private static final byte[] b = {73, 68, 51};
    private final dv c;
    private final dw d;
    private final ar e;
    private int f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    private long k;
    private int l;
    private long m;
    private ar n;
    private long o;

    public bz(ar arVar, ar arVar2) {
        super(arVar);
        this.e = arVar2;
        arVar2.a(q.a());
        this.c = new dv(new byte[7]);
        this.d = new dw(Arrays.copyOf(b, 10));
        c();
    }

    @Override // com.google.obf.cb
    public void a() {
        c();
    }

    @Override // com.google.obf.cb
    public void a(long j, boolean z) {
        this.m = j;
    }

    @Override // com.google.obf.cb
    public void a(dw dwVar) {
        while (dwVar.b() > 0) {
            switch (this.f) {
                case 0:
                    b(dwVar);
                    break;
                case 1:
                    if (a(dwVar, this.d.a, 10)) {
                        f();
                    }
                    break;
                case 2:
                    if (a(dwVar, this.c.a, this.i ? 7 : 5)) {
                        g();
                    }
                    break;
                case 3:
                    c(dwVar);
                    break;
            }
        }
    }

    @Override // com.google.obf.cb
    public void b() {
    }

    private boolean a(dw dwVar, byte[] bArr, int i) {
        int iMin = Math.min(dwVar.b(), i - this.g);
        dwVar.a(bArr, this.g, iMin);
        this.g = iMin + this.g;
        return this.g == i;
    }

    private void c() {
        this.f = 0;
        this.g = 0;
        this.h = 256;
    }

    private void d() {
        this.f = 1;
        this.g = b.length;
        this.l = 0;
        this.d.c(0);
    }

    private void a(ar arVar, long j, int i, int i2) {
        this.f = 3;
        this.g = i;
        this.n = arVar;
        this.o = j;
        this.l = i2;
    }

    private void e() {
        this.f = 2;
        this.g = 0;
    }

    private void b(dw dwVar) {
        byte[] bArr = dwVar.a;
        int iD = dwVar.d();
        int iC = dwVar.c();
        while (iD < iC) {
            int i = iD + 1;
            int i2 = bArr[iD] & 255;
            if (this.h == 512 && i2 >= 240 && i2 != 255) {
                this.i = (i2 & 1) == 0;
                e();
                dwVar.c(i);
                return;
            }
            switch (i2 | this.h) {
                case 329:
                    this.h = 768;
                    iD = i;
                    break;
                case FrameMetricsAggregator.EVERY_DURATION /* 511 */:
                    this.h = 512;
                    iD = i;
                    break;
                case 836:
                    this.h = 1024;
                    iD = i;
                    break;
                case 1075:
                    d();
                    dwVar.c(i);
                    return;
                default:
                    if (this.h == 256) {
                        iD = i;
                    } else {
                        this.h = 256;
                        iD = i - 1;
                    }
                    break;
            }
        }
        dwVar.c(iD);
    }

    private void f() {
        this.e.a(this.d, 10);
        this.d.c(6);
        a(this.e, 0L, 10, this.d.r() + 10);
    }

    private void g() {
        int i = 2;
        this.c.a(0);
        if (!this.j) {
            int iC = this.c.c(2) + 1;
            if (iC != 2) {
                Log.w("AdtsReader", new StringBuilder(61).append("Detected audio object type: ").append(iC).append(", but assuming AAC LC.").toString());
            } else {
                i = iC;
            }
            int iC2 = this.c.c(4);
            this.c.b(1);
            byte[] bArrA = dm.a(i, iC2, this.c.c(3));
            Pair<Integer, Integer> pairA = dm.a(bArrA);
            q qVarA = q.a(null, "audio/mp4a-latm", -1, -1, -1L, ((Integer) pairA.second).intValue(), ((Integer) pairA.first).intValue(), Collections.singletonList(bArrA), null);
            this.k = 1024000000 / ((long) qVarA.r);
            this.a.a(qVarA);
            this.j = true;
        } else {
            this.c.b(10);
        }
        this.c.b(4);
        int iC3 = (this.c.c(13) - 2) - 5;
        if (this.i) {
            iC3 -= 2;
        }
        a(this.a, this.k, 0, iC3);
    }

    private void c(dw dwVar) {
        int iMin = Math.min(dwVar.b(), this.l - this.g);
        this.n.a(dwVar, iMin);
        this.g = iMin + this.g;
        if (this.g == this.l) {
            this.n.a(this.m, 1, this.l, 0, null);
            this.m += this.o;
            c();
        }
    }
}
