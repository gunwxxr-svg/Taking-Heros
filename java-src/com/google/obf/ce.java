package com.google.obf;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class ce extends cb {
    private boolean b;
    private final ck c;
    private final boolean[] d;
    private final ch e;
    private final ch f;
    private final ch g;
    private final ch h;
    private final ch i;
    private final a j;
    private long k;
    private long l;
    private final dw m;

    public ce(ar arVar, ck ckVar) {
        super(arVar);
        this.c = ckVar;
        this.d = new boolean[3];
        this.e = new ch(32, 128);
        this.f = new ch(33, 128);
        this.g = new ch(34, 128);
        this.h = new ch(39, 128);
        this.i = new ch(40, 128);
        this.j = new a(arVar);
        this.m = new dw();
    }

    /* JADX INFO: compiled from: IMASDK */
    private static final class a {
        private final ar a;
        private long b;
        private boolean c;
        private int d;
        private long e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private long k;
        private long l;
        private boolean m;

        public a(ar arVar) {
            this.a = arVar;
        }

        public void a() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public void a(long j, int i, int i2, long j2) {
            this.g = false;
            this.h = false;
            this.e = j2;
            this.d = 0;
            this.b = j;
            if (i2 >= 32) {
                if (!this.j && this.i) {
                    a(i);
                    this.i = false;
                }
                if (i2 <= 34) {
                    this.h = !this.j;
                    this.j = true;
                }
            }
            this.c = i2 >= 16 && i2 <= 21;
            this.f = this.c || i2 <= 9;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.f) {
                int i3 = (i + 2) - this.d;
                if (i3 < i2) {
                    this.g = (bArr[i3] & 128) != 0;
                    this.f = false;
                } else {
                    this.d += i2 - i;
                }
            }
        }

        public void a(long j, int i) {
            if (this.j && this.g) {
                this.m = this.c;
                this.j = false;
            } else if (this.h || this.g) {
                if (this.i) {
                    a(((int) (j - this.b)) + i);
                }
                this.k = this.b;
                this.l = this.e;
                this.i = true;
                this.m = this.c;
            }
        }

        private void a(int i) {
            this.a.a(this.l, this.m ? 1 : 0, (int) (this.b - this.k), i, null);
        }
    }

    @Override // com.google.obf.cb
    public void a() {
        du.a(this.d);
        this.e.a();
        this.f.a();
        this.g.a();
        this.h.a();
        this.i.a();
        this.j.a();
        this.k = 0L;
    }

    @Override // com.google.obf.cb
    public void a(long j, boolean z) {
        this.l = j;
    }

    @Override // com.google.obf.cb
    public void a(dw dwVar) {
        while (dwVar.b() > 0) {
            int iD = dwVar.d();
            int iC = dwVar.c();
            byte[] bArr = dwVar.a;
            this.k += (long) dwVar.b();
            this.a.a(dwVar, dwVar.b());
            while (iD < iC) {
                int iA = du.a(bArr, iD, iC, this.d);
                if (iA == iC) {
                    a(bArr, iD, iC);
                    return;
                }
                int iC2 = du.c(bArr, iA);
                int i = iA - iD;
                if (i > 0) {
                    a(bArr, iD, iA);
                }
                int i2 = iC - iA;
                long j = this.k - ((long) i2);
                b(j, i2, i < 0 ? -i : 0, this.l);
                a(j, i2, iC2, this.l);
                iD = iA + 3;
            }
        }
    }

    @Override // com.google.obf.cb
    public void b() {
    }

    private void a(long j, int i, int i2, long j2) {
        if (this.b) {
            this.j.a(j, i, i2, j2);
        } else {
            this.e.a(i2);
            this.f.a(i2);
            this.g.a(i2);
        }
        this.h.a(i2);
        this.i.a(i2);
    }

    private void a(byte[] bArr, int i, int i2) {
        if (this.b) {
            this.j.a(bArr, i, i2);
        } else {
            this.e.a(bArr, i, i2);
            this.f.a(bArr, i, i2);
            this.g.a(bArr, i, i2);
        }
        this.h.a(bArr, i, i2);
        this.i.a(bArr, i, i2);
    }

    private void b(long j, int i, int i2, long j2) {
        if (this.b) {
            this.j.a(j, i);
        } else {
            this.e.b(i2);
            this.f.b(i2);
            this.g.b(i2);
            if (this.e.b() && this.f.b() && this.g.b()) {
                this.a.a(a(this.e, this.f, this.g));
                this.b = true;
            }
        }
        if (this.h.b(i2)) {
            this.m.a(this.h.a, du.a(this.h.a, this.h.b));
            this.m.d(5);
            this.c.a(j2, this.m);
        }
        if (this.i.b(i2)) {
            this.m.a(this.i.a, du.a(this.i.a, this.i.b));
            this.m.d(5);
            this.c.a(j2, this.m);
        }
    }

    private static q a(ch chVar, ch chVar2, ch chVar3) {
        float f;
        byte[] bArr = new byte[chVar.b + chVar2.b + chVar3.b];
        System.arraycopy(chVar.a, 0, bArr, 0, chVar.b);
        System.arraycopy(chVar2.a, 0, bArr, chVar.b, chVar2.b);
        System.arraycopy(chVar3.a, 0, bArr, chVar.b + chVar2.b, chVar3.b);
        du.a(chVar2.a, chVar2.b);
        dv dvVar = new dv(chVar2.a);
        dvVar.b(44);
        int iC = dvVar.c(3);
        dvVar.b(1);
        dvVar.b(88);
        dvVar.b(8);
        int i = 0;
        for (int i2 = 0; i2 < iC; i2++) {
            if (dvVar.b()) {
                i += 89;
            }
            if (dvVar.b()) {
                i += 8;
            }
        }
        dvVar.b(i);
        if (iC > 0) {
            dvVar.b((8 - iC) * 2);
        }
        dvVar.d();
        int iD = dvVar.d();
        if (iD == 3) {
            dvVar.b(1);
        }
        int iD2 = dvVar.d();
        int iD3 = dvVar.d();
        if (dvVar.b()) {
            int iD4 = dvVar.d();
            int iD5 = dvVar.d();
            int iD6 = dvVar.d();
            int iD7 = dvVar.d();
            iD2 -= ((iD == 1 || iD == 2) ? 2 : 1) * (iD4 + iD5);
            iD3 -= (iD == 1 ? 2 : 1) * (iD6 + iD7);
        }
        dvVar.d();
        dvVar.d();
        int iD8 = dvVar.d();
        for (int i3 = dvVar.b() ? 0 : iC; i3 <= iC; i3++) {
            dvVar.d();
            dvVar.d();
            dvVar.d();
        }
        dvVar.d();
        dvVar.d();
        dvVar.d();
        dvVar.d();
        dvVar.d();
        dvVar.d();
        if (dvVar.b() && dvVar.b()) {
            a(dvVar);
        }
        dvVar.b(2);
        if (dvVar.b()) {
            dvVar.b(8);
            dvVar.d();
            dvVar.d();
            dvVar.b(1);
        }
        b(dvVar);
        if (dvVar.b()) {
            for (int i4 = 0; i4 < dvVar.d(); i4++) {
                dvVar.b(iD8 + 4 + 1);
            }
        }
        dvVar.b(2);
        float f2 = 1.0f;
        if (!dvVar.b() || !dvVar.b()) {
            f = 1.0f;
        } else {
            int iC2 = dvVar.c(8);
            if (iC2 == 255) {
                int iC3 = dvVar.c(16);
                int iC4 = dvVar.c(16);
                if (iC3 != 0 && iC4 != 0) {
                    f2 = iC3 / iC4;
                }
                f = f2;
            } else if (iC2 < du.b.length) {
                f = du.b[iC2];
            } else {
                Log.w("H265Reader", new StringBuilder(46).append("Unexpected aspect_ratio_idc value: ").append(iC2).toString());
                f = 1.0f;
            }
        }
        return q.a((String) null, MimeTypes.VIDEO_H265, -1, -1, -1L, iD2, iD3, (List<byte[]>) Collections.singletonList(bArr), -1, f);
    }

    private static void a(dv dvVar) {
        int i = 0;
        while (i < 4) {
            for (int i2 = 0; i2 < 6; i2 = (i == 3 ? 3 : 1) + i2) {
                if (!dvVar.b()) {
                    dvVar.d();
                } else {
                    int iMin = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        dvVar.e();
                    }
                    for (int i3 = 0; i3 < iMin; i3++) {
                        dvVar.e();
                    }
                }
            }
            i++;
        }
    }

    private static void b(dv dvVar) {
        int iD = dvVar.d();
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (i < iD) {
            boolean zB = i != 0 ? dvVar.b() : z;
            if (zB) {
                dvVar.b(1);
                dvVar.d();
                for (int i3 = 0; i3 <= i2; i3++) {
                    if (dvVar.b()) {
                        dvVar.b(1);
                    }
                }
            } else {
                int iD2 = dvVar.d();
                int iD3 = dvVar.d();
                i2 = iD2 + iD3;
                for (int i4 = 0; i4 < iD2; i4++) {
                    dvVar.d();
                    dvVar.b(1);
                }
                for (int i5 = 0; i5 < iD3; i5++) {
                    dvVar.d();
                    dvVar.b(1);
                }
            }
            i++;
            z = zB;
        }
    }
}
