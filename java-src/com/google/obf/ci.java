package com.google.obf;

import android.support.v4.view.InputDeviceCompat;
import android.util.SparseArray;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class ci implements aj {
    private final cj a;
    private final SparseArray<a> b;
    private final dw c;
    private boolean d;
    private boolean e;
    private boolean f;
    private al g;

    public ci() {
        this(new cj(0L));
    }

    public ci(cj cjVar) {
        this.a = cjVar;
        this.c = new dw(4096);
        this.b = new SparseArray<>();
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a {
        private final cb a;
        private final cj b;
        private final dv c = new dv(new byte[64]);
        private boolean d;
        private boolean e;
        private boolean f;
        private int g;
        private long h;

        public a(cb cbVar, cj cjVar) {
            this.a = cbVar;
            this.b = cjVar;
        }

        public void a() {
            this.f = false;
            this.a.a();
        }

        public void a(dw dwVar, al alVar) {
            dwVar.a(this.c.a, 0, 3);
            this.c.a(0);
            b();
            dwVar.a(this.c.a, 0, this.g);
            this.c.a(0);
            c();
            this.a.a(this.h, true);
            this.a.a(dwVar);
            this.a.b();
        }

        private void b() {
            this.c.b(8);
            this.d = this.c.b();
            this.e = this.c.b();
            this.c.b(6);
            this.g = this.c.c(8);
        }

        private void c() {
            this.h = 0L;
            if (this.d) {
                this.c.b(4);
                long jC = ((long) this.c.c(3)) << 30;
                this.c.b(1);
                long jC2 = jC | ((long) (this.c.c(15) << 15));
                this.c.b(1);
                long jC3 = jC2 | ((long) this.c.c(15));
                this.c.b(1);
                if (!this.f && this.e) {
                    this.c.b(4);
                    long jC4 = ((long) this.c.c(3)) << 30;
                    this.c.b(1);
                    long jC5 = jC4 | ((long) (this.c.c(15) << 15));
                    this.c.b(1);
                    long jC6 = jC5 | ((long) this.c.c(15));
                    this.c.b(1);
                    this.b.a(jC6);
                    this.f = true;
                }
                this.h = this.b.a(jC3);
            }
        }
    }

    @Override // com.google.obf.aj
    public boolean a(ak akVar) throws InterruptedException, IOException {
        byte[] bArr = new byte[14];
        akVar.c(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        akVar.c(bArr[13] & 7);
        akVar.c(bArr, 0, 3);
        return 1 == ((bArr[2] & 255) | (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)));
    }

    @Override // com.google.obf.aj
    public void a(al alVar) {
        this.g = alVar;
        alVar.a(aq.f);
    }

    @Override // com.google.obf.aj
    public void b() {
        this.a.a();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.b.size()) {
                this.b.valueAt(i2).a();
                i = i2 + 1;
            } else {
                return;
            }
        }
    }

    @Override // com.google.obf.aj
    public void c() {
    }

    @Override // com.google.obf.aj
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        if (!akVar.b(this.c.a, 0, 4, true)) {
            return -1;
        }
        this.c.c(0);
        int iM = this.c.m();
        if (iM == 441) {
            return -1;
        }
        if (iM == 442) {
            akVar.c(this.c.a, 0, 10);
            this.c.c(0);
            this.c.d(9);
            akVar.b((this.c.f() & 7) + 14);
            return 0;
        }
        if (iM == 443) {
            akVar.c(this.c.a, 0, 2);
            this.c.c(0);
            akVar.b(this.c.g() + 6);
            return 0;
        }
        if (((iM & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            akVar.b(1);
            return 0;
        }
        int i = iM & 255;
        a aVar = this.b.get(i);
        if (!this.d) {
            if (aVar == null) {
                cb ccVar = null;
                if (!this.e && i == 189) {
                    ccVar = new bx(this.g.d(i), false);
                    this.e = true;
                } else if (!this.e && (i & 224) == 192) {
                    ccVar = new cg(this.g.d(i));
                    this.e = true;
                } else if (!this.f && (i & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    ccVar = new cc(this.g.d(i));
                    this.f = true;
                }
                if (ccVar != null) {
                    aVar = new a(ccVar, this.a);
                    this.b.put(i, aVar);
                }
            }
            if ((this.e && this.f) || akVar.c() > 1048576) {
                this.d = true;
                this.g.f();
            }
        }
        akVar.c(this.c.a, 0, 2);
        this.c.c(0);
        int iG = this.c.g() + 6;
        if (aVar == null) {
            akVar.b(iG);
        } else {
            if (this.c.e() < iG) {
                this.c.a(new byte[iG], iG);
            }
            akVar.b(this.c.a, 0, iG);
            this.c.c(6);
            this.c.b(iG);
            aVar.a(this.c, this.g);
            this.c.b(this.c.e());
        }
        return 0;
    }
}
