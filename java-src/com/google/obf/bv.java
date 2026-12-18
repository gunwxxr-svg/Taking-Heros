package com.google.obf;

import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bv extends bt implements aq {
    private a e;
    private int g;
    private long h;
    private boolean i;
    private final br j = new br();
    private long k = -1;
    private bw.d l;
    private bw.b m;
    private long n;
    private long o;
    private long p;
    private long q;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a {
        public final bw.d a;
        public final bw.b b;
        public final byte[] c;
        public final bw.c[] d;
        public final int e;

        public a(bw.d dVar, bw.b bVar, byte[] bArr, bw.c[] cVarArr, int i) {
            this.a = dVar;
            this.b = bVar;
            this.c = bArr;
            this.d = cVarArr;
            this.e = i;
        }
    }

    bv() {
    }

    static boolean a(dw dwVar) {
        try {
            return bw.a(1, dwVar, true);
        } catch (s e) {
            return false;
        }
    }

    @Override // com.google.obf.bt
    public void b() {
        super.b();
        this.g = 0;
        this.h = 0L;
        this.i = false;
    }

    @Override // com.google.obf.bt
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        if (this.p == 0) {
            if (this.e == null) {
                this.n = akVar.d();
                this.e = a(akVar, this.a);
                this.o = akVar.c();
                this.d.a(this);
                if (this.n != -1) {
                    aoVar.a = Math.max(0L, akVar.d() - 8000);
                    return 1;
                }
            }
            this.p = this.n == -1 ? -1L : this.b.a(akVar);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.e.a.j);
            arrayList.add(this.e.c);
            this.q = this.n == -1 ? -1L : (this.p * 1000000) / this.e.a.c;
            this.c.a(q.a(null, MimeTypes.AUDIO_VORBIS, this.e.a.e, OggPageHeader.MAX_PAGE_PAYLOAD, this.q, this.e.a.b, (int) this.e.a.c, arrayList, null));
            if (this.n != -1) {
                this.j.a(this.n - this.o, this.p);
                aoVar.a = this.o;
                return 1;
            }
        }
        if (!this.i && this.k > -1) {
            bs.a(akVar);
            long jA = this.j.a(this.k, akVar);
            if (jA != -1) {
                aoVar.a = jA;
                return 1;
            }
            this.h = this.b.a(akVar, this.k);
            this.g = this.l.g;
            this.i = true;
        }
        if (this.b.a(akVar, this.a)) {
            if ((this.a.a[0] & 1) != 1) {
                int iA = a(this.a.a[0], this.e);
                int i = this.i ? (this.g + iA) / 4 : 0;
                if (this.h + ((long) i) >= this.k) {
                    a(this.a, i);
                    long j = (this.h * 1000000) / this.e.a.c;
                    this.c.a(this.a, this.a.c());
                    this.c.a(j, 1, this.a.c(), 0, null);
                    this.k = -1L;
                }
                this.i = true;
                this.h = ((long) i) + this.h;
                this.g = iA;
            }
            this.a.a();
            return 0;
        }
        return -1;
    }

    a a(ak akVar, dw dwVar) throws InterruptedException, IOException {
        if (this.l == null) {
            this.b.a(akVar, dwVar);
            this.l = bw.a(dwVar);
            dwVar.a();
        }
        if (this.m == null) {
            this.b.a(akVar, dwVar);
            this.m = bw.b(dwVar);
            dwVar.a();
        }
        this.b.a(akVar, dwVar);
        byte[] bArr = new byte[dwVar.c()];
        System.arraycopy(dwVar.a, 0, bArr, 0, dwVar.c());
        bw.c[] cVarArrA = bw.a(dwVar, this.l.b);
        int iA = bw.a(cVarArrA.length - 1);
        dwVar.a();
        return new a(this.l, this.m, bArr, cVarArrA, iA);
    }

    static void a(dw dwVar, long j) {
        dwVar.b(dwVar.c() + 4);
        dwVar.a[dwVar.c() - 4] = (byte) (j & 255);
        dwVar.a[dwVar.c() - 3] = (byte) ((j >>> 8) & 255);
        dwVar.a[dwVar.c() - 2] = (byte) ((j >>> 16) & 255);
        dwVar.a[dwVar.c() - 1] = (byte) ((j >>> 24) & 255);
    }

    private static int a(byte b, a aVar) {
        if (!aVar.d[bs.a(b, aVar.e, 1)].a) {
            return aVar.a.g;
        }
        return aVar.a.h;
    }

    @Override // com.google.obf.aq
    public boolean a() {
        return (this.e == null || this.n == -1) ? false : true;
    }

    @Override // com.google.obf.aq
    public long b(long j) {
        if (j == 0) {
            this.k = -1L;
            return this.o;
        }
        this.k = (this.e.a.c * j) / 1000000;
        return Math.max(this.o, (((this.n - this.o) * j) / this.q) - 4000);
    }
}
