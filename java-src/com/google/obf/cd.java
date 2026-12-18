package com.google.obf;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class cd extends cb {
    private boolean b;
    private final ck c;
    private final boolean[] d;
    private final a e;
    private final ch f;
    private final ch g;
    private final ch h;
    private long i;
    private long j;
    private final dw k;

    public cd(ar arVar, ck ckVar, boolean z, boolean z2) {
        super(arVar);
        this.c = ckVar;
        this.d = new boolean[3];
        this.e = new a(arVar, z, z2);
        this.f = new ch(7, 128);
        this.g = new ch(8, 128);
        this.h = new ch(6, 128);
        this.k = new dw();
    }

    @Override // com.google.obf.cb
    public void a() {
        du.a(this.d);
        this.f.a();
        this.g.a();
        this.h.a();
        this.e.b();
        this.i = 0L;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class a {
        private final ar a;
        private final boolean b;
        private final boolean c;
        private int h;
        private int i;
        private long j;
        private boolean k;
        private long l;
        private C0078a m;
        private C0078a n;
        private boolean o;
        private long p;
        private long q;
        private boolean r;
        private final SparseArray<du.b> e = new SparseArray<>();
        private final SparseArray<du.a> f = new SparseArray<>();
        private final dv d = new dv();
        private byte[] g = new byte[128];

        /* JADX INFO: renamed from: com.google.obf.cd$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IMASDK */
        /* JADX INFO: loaded from: classes4.dex */
        private static final class C0078a {
            private boolean a;
            private boolean b;
            private du.b c;
            private int d;
            private int e;
            private int f;
            private int g;
            private boolean h;
            private boolean i;
            private boolean j;
            private boolean k;
            private int l;
            private int m;
            private int n;
            private int o;
            private int p;

            private C0078a() {
            }

            public void a() {
                this.b = false;
                this.a = false;
            }

            public void a(int i) {
                this.e = i;
                this.b = true;
            }

            public void a(du.b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.c = bVar;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = z;
                this.i = z2;
                this.j = z3;
                this.k = z4;
                this.l = i5;
                this.m = i6;
                this.n = i7;
                this.o = i8;
                this.p = i9;
                this.a = true;
                this.b = true;
            }

            public boolean b() {
                return this.b && (this.e == 7 || this.e == 2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean a(C0078a c0078a) {
                if (this.a) {
                    if (!c0078a.a || this.f != c0078a.f || this.g != c0078a.g || this.h != c0078a.h) {
                        return true;
                    }
                    if (this.i && c0078a.i && this.j != c0078a.j) {
                        return true;
                    }
                    if (this.d != c0078a.d && (this.d == 0 || c0078a.d == 0)) {
                        return true;
                    }
                    if (this.c.h == 0 && c0078a.c.h == 0 && (this.m != c0078a.m || this.n != c0078a.n)) {
                        return true;
                    }
                    if ((this.c.h == 1 && c0078a.c.h == 1 && (this.o != c0078a.o || this.p != c0078a.p)) || this.k != c0078a.k) {
                        return true;
                    }
                    if (this.k && c0078a.k && this.l != c0078a.l) {
                        return true;
                    }
                }
                return false;
            }
        }

        public a(ar arVar, boolean z, boolean z2) {
            this.a = arVar;
            this.b = z;
            this.c = z2;
            this.m = new C0078a();
            this.n = new C0078a();
            b();
        }

        public boolean a() {
            return this.c;
        }

        public void a(du.b bVar) {
            this.e.append(bVar.a, bVar);
        }

        public void a(du.a aVar) {
            this.f.append(aVar.a, aVar);
        }

        public void b() {
            this.k = false;
            this.o = false;
            this.n.a();
        }

        public void a(long j, int i, long j2) {
            this.i = i;
            this.l = j2;
            this.j = j;
            if (!this.b || this.i != 1) {
                if (!this.c) {
                    return;
                }
                if (this.i != 5 && this.i != 1 && this.i != 2) {
                    return;
                }
            }
            C0078a c0078a = this.m;
            this.m = this.n;
            this.n = c0078a;
            this.n.a();
            this.h = 0;
            this.k = true;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.k) {
                int i3 = i2 - i;
                if (this.g.length < this.h + i3) {
                    this.g = Arrays.copyOf(this.g, (this.h + i3) * 2);
                }
                System.arraycopy(bArr, i, this.g, this.h, i3);
                this.h = i3 + this.h;
                this.d.a(this.g, this.h);
                if (this.d.a() >= 8) {
                    this.d.b(1);
                    int iC = this.d.c(2);
                    this.d.b(5);
                    if (this.d.c()) {
                        this.d.d();
                        if (this.d.c()) {
                            int iD = this.d.d();
                            if (!this.c) {
                                this.k = false;
                                this.n.a(iD);
                                return;
                            }
                            if (this.d.c()) {
                                int iD2 = this.d.d();
                                if (this.f.indexOfKey(iD2) < 0) {
                                    this.k = false;
                                    return;
                                }
                                du.a aVar = this.f.get(iD2);
                                du.b bVar = this.e.get(aVar.b);
                                if (bVar.e) {
                                    if (this.d.a() >= 2) {
                                        this.d.b(2);
                                    } else {
                                        return;
                                    }
                                }
                                if (this.d.a() >= bVar.g) {
                                    boolean zB = false;
                                    boolean z = false;
                                    boolean zB2 = false;
                                    int iC2 = this.d.c(bVar.g);
                                    if (!bVar.f) {
                                        if (this.d.a() >= 1) {
                                            zB = this.d.b();
                                            if (zB) {
                                                if (this.d.a() >= 1) {
                                                    zB2 = this.d.b();
                                                    z = true;
                                                } else {
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                    boolean z2 = this.i == 5;
                                    int iD3 = 0;
                                    if (z2) {
                                        if (this.d.c()) {
                                            iD3 = this.d.d();
                                        } else {
                                            return;
                                        }
                                    }
                                    int iC3 = 0;
                                    int iE = 0;
                                    int iE2 = 0;
                                    int iE3 = 0;
                                    if (bVar.h == 0) {
                                        if (this.d.a() >= bVar.i) {
                                            iC3 = this.d.c(bVar.i);
                                            if (aVar.c && !zB) {
                                                if (this.d.c()) {
                                                    iE = this.d.e();
                                                } else {
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    } else if (bVar.h == 1 && !bVar.j) {
                                        if (this.d.c()) {
                                            iE2 = this.d.e();
                                            if (aVar.c && !zB) {
                                                if (this.d.c()) {
                                                    iE3 = this.d.e();
                                                } else {
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                    this.n.a(bVar, iC, iD, iC2, iD2, zB, z, zB2, z2, iD3, iC3, iE, iE2, iE3);
                                    this.k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public void a(long j, int i) {
            boolean z = false;
            if (this.i == 9 || (this.c && this.n.a(this.m))) {
                if (this.o) {
                    a(((int) (j - this.j)) + i);
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.o = true;
            }
            boolean z2 = this.r;
            if (this.i == 5 || (this.b && this.i == 1 && this.n.b())) {
                z = true;
            }
            this.r = z | z2;
        }

        private void a(int i) {
            this.a.a(this.q, this.r ? 1 : 0, (int) (this.j - this.p), i, null);
        }
    }

    @Override // com.google.obf.cb
    public void a(long j, boolean z) {
        this.j = j;
    }

    @Override // com.google.obf.cb
    public void a(dw dwVar) {
        if (dwVar.b() > 0) {
            int iD = dwVar.d();
            int iC = dwVar.c();
            byte[] bArr = dwVar.a;
            this.i += (long) dwVar.b();
            this.a.a(dwVar, dwVar.b());
            while (true) {
                int iA = du.a(bArr, iD, iC, this.d);
                if (iA == iC) {
                    a(bArr, iD, iC);
                    return;
                }
                int iB = du.b(bArr, iA);
                int i = iA - iD;
                if (i > 0) {
                    a(bArr, iD, iA);
                }
                int i2 = iC - iA;
                long j = this.i - ((long) i2);
                a(j, i2, i < 0 ? -i : 0, this.j);
                a(j, iB, this.j);
                iD = iA + 3;
            }
        }
    }

    @Override // com.google.obf.cb
    public void b() {
    }

    private void a(long j, int i, long j2) {
        if (!this.b || this.e.a()) {
            this.f.a(i);
            this.g.a(i);
        }
        this.h.a(i);
        this.e.a(j, i, j2);
    }

    private void a(byte[] bArr, int i, int i2) {
        if (!this.b || this.e.a()) {
            this.f.a(bArr, i, i2);
            this.g.a(bArr, i, i2);
        }
        this.h.a(bArr, i, i2);
        this.e.a(bArr, i, i2);
    }

    private void a(long j, int i, int i2, long j2) {
        if (!this.b || this.e.a()) {
            this.f.b(i2);
            this.g.b(i2);
            if (!this.b) {
                if (this.f.b() && this.g.b()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.f.a, this.f.b));
                    arrayList.add(Arrays.copyOf(this.g.a, this.g.b));
                    du.b bVarA = du.a(a(this.f));
                    du.a aVarB = du.b(a(this.g));
                    this.a.a(q.a((String) null, "video/avc", -1, -1, -1L, bVarA.b, bVarA.c, arrayList, -1, bVarA.d));
                    this.b = true;
                    this.e.a(bVarA);
                    this.e.a(aVarB);
                    this.f.a();
                    this.g.a();
                }
            } else if (this.f.b()) {
                this.e.a(du.a(a(this.f)));
                this.f.a();
            } else if (this.g.b()) {
                this.e.a(du.b(a(this.g)));
                this.g.a();
            }
        }
        if (this.h.b(i2)) {
            this.k.a(this.h.a, du.a(this.h.a, this.h.b));
            this.k.c(4);
            this.c.a(j2, this.k);
        }
        this.e.a(j, i);
    }

    private static dv a(ch chVar) {
        dv dvVar = new dv(chVar.a, du.a(chVar.a, chVar.b));
        dvVar.b(32);
        return dvVar;
    }
}
