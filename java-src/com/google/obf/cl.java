package com.google.obf;

import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class cl implements aj {
    private static final long d = ea.c("AC-3");
    private static final long e = ea.c("EAC3");
    private static final long f = ea.c("HEVC");
    final SparseArray<d> a;
    final SparseBooleanArray b;
    cf c;
    private final cj g;
    private final int h;
    private final dw i;
    private final dv j;
    private final SparseIntArray k;
    private al l;
    private boolean m;
    private int n;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes5.dex */
    private static abstract class d {
        private d() {
        }

        public abstract void a();

        public abstract void a(dw dwVar, boolean z, al alVar);
    }

    public cl() {
        this(new cj(0L));
    }

    public cl(cj cjVar) {
        this(cjVar, 0);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes5.dex */
    private class a extends d {
        private final dw b;
        private final dv c;
        private int d;
        private int e;
        private int f;

        public a() {
            super();
            this.b = new dw();
            this.c = new dv(new byte[4]);
        }

        @Override // com.google.obf.cl.d
        public void a() {
        }

        @Override // com.google.obf.cl.d
        public void a(dw dwVar, boolean z, al alVar) {
            if (z) {
                dwVar.d(dwVar.f());
                dwVar.a(this.c, 3);
                this.c.b(12);
                this.d = this.c.c(12);
                this.e = 0;
                this.f = ea.a(this.c.a, 0, 3, -1);
                this.b.a(this.d);
            }
            int iMin = Math.min(dwVar.b(), this.d - this.e);
            dwVar.a(this.b.a, this.e, iMin);
            this.e = iMin + this.e;
            if (this.e >= this.d && ea.a(this.b.a, 0, this.d, this.f) == 0) {
                this.b.d(5);
                int i = (this.d - 9) / 4;
                for (int i2 = 0; i2 < i; i2++) {
                    this.b.a(this.c, 4);
                    int iC = this.c.c(16);
                    this.c.b(3);
                    if (iC == 0) {
                        this.c.b(13);
                    } else {
                        int iC2 = this.c.c(13);
                        cl.this.a.put(iC2, cl.this.new c(iC2));
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes5.dex */
    private class c extends d {
        private final dv b;
        private final dw c;
        private final int d;
        private int e;
        private int f;
        private int g;

        public c(int i) {
            super();
            this.b = new dv(new byte[5]);
            this.c = new dw();
            this.d = i;
        }

        @Override // com.google.obf.cl.d
        public void a() {
        }

        @Override // com.google.obf.cl.d
        public void a(dw dwVar, boolean z, al alVar) {
            cb cfVar;
            if (z) {
                dwVar.d(dwVar.f());
                dwVar.a(this.b, 3);
                this.b.b(12);
                this.e = this.b.c(12);
                this.f = 0;
                this.g = ea.a(this.b.a, 0, 3, -1);
                this.c.a(this.e);
            }
            int iMin = Math.min(dwVar.b(), this.e - this.f);
            dwVar.a(this.c.a, this.f, iMin);
            this.f = iMin + this.f;
            if (this.f >= this.e && ea.a(this.c.a, 0, this.e, this.g) == 0) {
                this.c.d(7);
                this.c.a(this.b, 2);
                this.b.b(4);
                int iC = this.b.c(12);
                this.c.d(iC);
                if ((cl.this.h & 16) != 0 && cl.this.c == null) {
                    cl.this.c = new cf(alVar.d(21));
                }
                int i = ((this.e - 9) - iC) - 4;
                while (i > 0) {
                    this.c.a(this.b, 5);
                    int iC2 = this.b.c(8);
                    this.b.b(3);
                    int iC3 = this.b.c(13);
                    this.b.b(4);
                    int iC4 = this.b.c(12);
                    if (iC2 == 6) {
                        iC2 = a(this.c, iC4);
                    } else {
                        this.c.d(iC4);
                    }
                    i -= iC4 + 5;
                    int i2 = (cl.this.h & 16) != 0 ? iC2 : iC3;
                    if (!cl.this.b.get(i2)) {
                        switch (iC2) {
                            case 2:
                                cfVar = new cc(alVar.d(i2));
                                break;
                            case 3:
                                cfVar = new cg(alVar.d(i2));
                                break;
                            case 4:
                                cfVar = new cg(alVar.d(i2));
                                break;
                            case 15:
                                cfVar = (cl.this.h & 2) == 0 ? new bz(alVar.d(i2), new ai()) : null;
                                break;
                            case 21:
                                if ((cl.this.h & 16) != 0) {
                                    cfVar = cl.this.c;
                                } else {
                                    cfVar = new cf(alVar.d(cl.b(cl.this)));
                                }
                                break;
                            case 27:
                                if ((cl.this.h & 4) == 0) {
                                    cfVar = new cd(alVar.d(i2), new ck(alVar.d(cl.b(cl.this))), (cl.this.h & 1) != 0, (cl.this.h & 8) != 0);
                                } else {
                                    cfVar = null;
                                }
                                break;
                            case 36:
                                cfVar = new ce(alVar.d(i2), new ck(alVar.d(cl.b(cl.this))));
                                break;
                            case 129:
                                cfVar = new bx(alVar.d(i2), false);
                                break;
                            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                cfVar = new ca(alVar.d(i2));
                                break;
                            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                cfVar = new bx(alVar.d(i2), true);
                                break;
                            default:
                                cfVar = null;
                                break;
                        }
                        if (cfVar != null) {
                            cl.this.b.put(i2, true);
                            cl.this.a.put(iC3, new b(cfVar, cl.this.g));
                        }
                    }
                }
                if ((cl.this.h & 16) == 0) {
                    cl.this.a.remove(0);
                    cl.this.a.remove(this.d);
                    alVar.f();
                } else if (!cl.this.m) {
                    alVar.f();
                }
                cl.this.m = true;
            }
        }

        private int a(dw dwVar, int i) {
            int i2 = -1;
            int iD = dwVar.d() + i;
            while (dwVar.d() < iD) {
                int iF = dwVar.f();
                int iF2 = dwVar.f();
                if (iF == 5) {
                    long jK = dwVar.k();
                    if (jK != cl.d) {
                        if (jK != cl.e) {
                            if (jK != cl.f) {
                                break;
                            }
                            i2 = 36;
                            break;
                        }
                        i2 = 135;
                        break;
                    }
                    i2 = 129;
                    break;
                }
                if (iF == 106) {
                    i2 = 129;
                } else if (iF == 122) {
                    i2 = 135;
                } else if (iF == 123) {
                    i2 = TsExtractor.TS_STREAM_TYPE_DTS;
                }
                dwVar.d(iF2);
            }
            dwVar.c(iD);
            return i2;
        }
    }

    public cl(cj cjVar, int i) {
        this.g = cjVar;
        this.h = i;
        this.i = new dw(940);
        this.j = new dv(new byte[3]);
        this.a = new SparseArray<>();
        this.b = new SparseBooleanArray();
        this.k = new SparseIntArray();
        f();
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class b extends d {
        private final cb a;
        private final cj b;
        private final dv c;
        private int d;
        private int e;
        private boolean f;
        private boolean g;
        private boolean h;
        private int i;
        private int j;
        private boolean k;
        private long l;

        public b(cb cbVar, cj cjVar) {
            super();
            this.a = cbVar;
            this.b = cjVar;
            this.c = new dv(new byte[10]);
            this.d = 0;
        }

        @Override // com.google.obf.cl.d
        public void a() {
            this.d = 0;
            this.e = 0;
            this.h = false;
            this.a.a();
        }

        @Override // com.google.obf.cl.d
        public void a(dw dwVar, boolean z, al alVar) {
            if (z) {
                switch (this.d) {
                    case 2:
                        Log.w("TsExtractor", "Unexpected start indicator reading extended header");
                        break;
                    case 3:
                        if (this.j != -1) {
                            Log.w("TsExtractor", new StringBuilder(59).append("Unexpected start indicator: expected ").append(this.j).append(" more bytes").toString());
                        }
                        this.a.b();
                        break;
                }
                a(1);
            }
            while (dwVar.b() > 0) {
                switch (this.d) {
                    case 0:
                        dwVar.d(dwVar.b());
                        break;
                    case 1:
                        if (a(dwVar, this.c.a, 9)) {
                            a(b() ? 2 : 0);
                        }
                        break;
                    case 2:
                        if (a(dwVar, this.c.a, Math.min(10, this.i)) && a(dwVar, (byte[]) null, this.i)) {
                            c();
                            this.a.a(this.l, this.k);
                            a(3);
                        }
                        break;
                    case 3:
                        int iB = dwVar.b();
                        int i = this.j == -1 ? 0 : iB - this.j;
                        if (i > 0) {
                            iB -= i;
                            dwVar.b(dwVar.d() + iB);
                        }
                        this.a.a(dwVar);
                        if (this.j != -1) {
                            this.j -= iB;
                            if (this.j == 0) {
                                this.a.b();
                                a(1);
                            }
                        }
                        break;
                }
            }
        }

        private void a(int i) {
            this.d = i;
            this.e = 0;
        }

        private boolean a(dw dwVar, byte[] bArr, int i) {
            int iMin = Math.min(dwVar.b(), i - this.e);
            if (iMin <= 0) {
                return true;
            }
            if (bArr == null) {
                dwVar.d(iMin);
            } else {
                dwVar.a(bArr, this.e, iMin);
            }
            this.e = iMin + this.e;
            return this.e == i;
        }

        private boolean b() {
            this.c.a(0);
            int iC = this.c.c(24);
            if (iC != 1) {
                Log.w("TsExtractor", new StringBuilder(41).append("Unexpected start code prefix: ").append(iC).toString());
                this.j = -1;
                return false;
            }
            this.c.b(8);
            int iC2 = this.c.c(16);
            this.c.b(5);
            this.k = this.c.b();
            this.c.b(2);
            this.f = this.c.b();
            this.g = this.c.b();
            this.c.b(6);
            this.i = this.c.c(8);
            if (iC2 == 0) {
                this.j = -1;
            } else {
                this.j = ((iC2 + 6) - 9) - this.i;
            }
            return true;
        }

        private void c() {
            this.c.a(0);
            this.l = -1L;
            if (this.f) {
                this.c.b(4);
                long jC = ((long) this.c.c(3)) << 30;
                this.c.b(1);
                long jC2 = jC | ((long) (this.c.c(15) << 15));
                this.c.b(1);
                long jC3 = jC2 | ((long) this.c.c(15));
                this.c.b(1);
                if (!this.h && this.g) {
                    this.c.b(4);
                    long jC4 = ((long) this.c.c(3)) << 30;
                    this.c.b(1);
                    long jC5 = jC4 | ((long) (this.c.c(15) << 15));
                    this.c.b(1);
                    long jC6 = jC5 | ((long) this.c.c(15));
                    this.c.b(1);
                    this.b.a(jC6);
                    this.h = true;
                }
                this.l = this.b.a(jC3);
            }
        }
    }

    @Override // com.google.obf.aj
    public boolean a(ak akVar) throws InterruptedException, IOException {
        byte[] bArr = this.i.a;
        akVar.c(bArr, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 == 5) {
                    akVar.b(i);
                    return true;
                }
                if (bArr[(i2 * 188) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // com.google.obf.aj
    public void a(al alVar) {
        this.l = alVar;
        alVar.a(aq.f);
    }

    @Override // com.google.obf.aj
    public void b() {
        this.g.a();
        this.i.a();
        this.k.clear();
        f();
    }

    @Override // com.google.obf.aj
    public void c() {
    }

    @Override // com.google.obf.aj
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        boolean z;
        d dVar;
        byte[] bArr = this.i.a;
        if (940 - this.i.d() < 188) {
            int iB = this.i.b();
            if (iB > 0) {
                System.arraycopy(bArr, this.i.d(), bArr, 0, iB);
            }
            this.i.a(bArr, iB);
        }
        while (this.i.b() < 188) {
            int iC = this.i.c();
            int iA = akVar.a(bArr, iC, 940 - iC);
            if (iA == -1) {
                return -1;
            }
            this.i.b(iC + iA);
        }
        int iC2 = this.i.c();
        int iD = this.i.d();
        while (iD < iC2 && bArr[iD] != 71) {
            iD++;
        }
        this.i.c(iD);
        int i = iD + 188;
        if (i > iC2) {
            return 0;
        }
        this.i.d(1);
        this.i.a(this.j, 3);
        if (this.j.b()) {
            this.i.c(i);
            return 0;
        }
        boolean zB = this.j.b();
        this.j.b(1);
        int iC3 = this.j.c(13);
        this.j.b(2);
        boolean zB2 = this.j.b();
        boolean zB3 = this.j.b();
        int iC4 = this.j.c(4);
        if ((this.h & 16) == 0) {
            int i2 = this.k.get(iC3, iC4 - 1);
            this.k.put(iC3, iC4);
            if (i2 == iC4) {
                if (zB3) {
                    this.i.c(i);
                    return 0;
                }
            } else if (iC4 != (i2 + 1) % 16) {
                z = true;
            }
            z = false;
        } else {
            z = false;
        }
        if (zB2) {
            this.i.d(this.i.f());
        }
        if (zB3 && (dVar = this.a.get(iC3)) != null) {
            if (z) {
                dVar.a();
            }
            this.i.b(i);
            dVar.a(this.i, zB, this.l);
            dl.b(this.i.d() <= i);
            this.i.b(iC2);
        }
        this.i.c(i);
        return 0;
    }

    private void f() {
        this.b.clear();
        this.a.clear();
        this.a.put(0, new a());
        this.c = null;
        this.n = 8192;
    }

    static /* synthetic */ int b(cl clVar) {
        int i = clVar.n;
        clVar.n = i + 1;
        return i;
    }
}
