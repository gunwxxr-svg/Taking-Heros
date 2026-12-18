package com.google.obf;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class am implements al, dh.a, u, u.a {
    private static final List<Class<? extends aj>> a = new ArrayList();
    private long A;
    private long B;
    private dh C;
    private b D;
    private IOException E;
    private int F;
    private long G;
    private boolean H;
    private int I;
    private int J;
    private final c b;
    private final cx c;
    private final int d;
    private final SparseArray<d> e;
    private final int f;
    private final Uri g;
    private final da h;
    private final Handler i;
    private final a j;
    private final int k;
    private volatile boolean l;
    private volatile aq m;
    private volatile ab n;
    private boolean o;
    private int p;
    private q[] q;
    private long r;
    private boolean[] s;
    private boolean[] t;
    private boolean[] u;
    private int v;
    private long w;
    private long x;
    private long y;
    private boolean z;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        void a(int i, IOException iOException);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class e extends s {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(aj[] ajVarArr) {
            String strA = ea.a(ajVarArr);
            super(new StringBuilder(String.valueOf(strA).length() + 58).append("None of the available extractors (").append(strA).append(") could read the stream.").toString());
        }
    }

    public am(Uri uri, da daVar, cx cxVar, int i, Handler handler, a aVar, int i2, aj... ajVarArr) {
        this(uri, daVar, cxVar, i, -1, handler, aVar, i2, ajVarArr);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private class d extends ah {
        public d(cx cxVar) {
            super(cxVar);
        }

        @Override // com.google.obf.ah, com.google.obf.ar
        public void a(long j, int i, int i2, int i3, byte[] bArr) {
            super.a(j, i, i2, i3, bArr);
            am.d(am.this);
        }
    }

    public am(Uri uri, da daVar, cx cxVar, int i, int i2, Handler handler, a aVar, int i3, aj... ajVarArr) {
        this.g = uri;
        this.h = daVar;
        this.j = aVar;
        this.i = handler;
        this.k = i3;
        this.c = cxVar;
        this.d = i;
        this.f = i2;
        if (ajVarArr == null || ajVarArr.length == 0) {
            ajVarArr = new aj[a.size()];
            int i4 = 0;
            while (true) {
                int i5 = i4;
                if (i5 >= ajVarArr.length) {
                    break;
                }
                try {
                    ajVarArr[i5] = a.get(i5).newInstance();
                    i4 = i5 + 1;
                } catch (IllegalAccessException e2) {
                    throw new IllegalStateException("Unexpected error creating default extractor", e2);
                } catch (InstantiationException e3) {
                    throw new IllegalStateException("Unexpected error creating default extractor", e3);
                }
            }
        }
        this.b = new c(ajVarArr, this);
        this.e = new SparseArray<>();
        this.y = Long.MIN_VALUE;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class c {
        private final aj[] a;
        private final al b;
        private aj c;

        public c(aj[] ajVarArr, al alVar) {
            this.a = ajVarArr;
            this.b = alVar;
        }

        public aj a(ak akVar) throws InterruptedException, IOException {
            if (this.c != null) {
                return this.c;
            }
            for (aj ajVar : this.a) {
                try {
                    if (ajVar.a(akVar)) {
                        this.c = ajVar;
                        akVar.a();
                        break;
                    }
                    akVar.a();
                } catch (EOFException e) {
                    akVar.a();
                } catch (Throwable th) {
                    akVar.a();
                    throw th;
                }
            }
            if (this.c == null) {
                throw new e(this.a);
            }
            this.c.a(this.b);
            return this.c;
        }

        public void a() {
            if (this.c != null) {
                this.c.c();
                this.c = null;
            }
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static class b implements dh.c {
        private final Uri a;
        private final da b;
        private final c c;
        private final cx d;
        private final int e;
        private final ao f = new ao();
        private volatile boolean g;
        private boolean h;

        public b(Uri uri, da daVar, c cVar, cx cxVar, int i, long j) {
            this.a = (Uri) dl.a(uri);
            this.b = (da) dl.a(daVar);
            this.c = (c) dl.a(cVar);
            this.d = (cx) dl.a(cxVar);
            this.e = i;
            this.f.a = j;
            this.h = true;
        }

        @Override // com.google.obf.dh.c
        public void a() {
            this.g = true;
        }

        @Override // com.google.obf.dh.c
        public boolean b() {
            return this.g;
        }

        @Override // com.google.obf.dh.c
        public void c() throws Throwable {
            Throwable th;
            ag agVar;
            int i;
            int i2;
            int i3 = 0;
            while (i3 == 0 && !this.g) {
                try {
                    long j = this.f.a;
                    long jA = this.b.a(new db(this.a, j, -1L, null));
                    if (jA != -1) {
                        jA += j;
                    }
                    ag agVar2 = new ag(this.b, j, jA);
                    try {
                        aj ajVarA = this.c.a(agVar2);
                        if (this.h) {
                            ajVarA.b();
                            this.h = false;
                        }
                        int iA = i3;
                        while (iA == 0) {
                            try {
                                if (this.g) {
                                    break;
                                }
                                this.d.b(this.e);
                                iA = ajVarA.a(agVar2, this.f);
                            } catch (Throwable th2) {
                                th = th2;
                                agVar = agVar2;
                                i = iA;
                                if (i != 1 && agVar != null) {
                                    this.f.a = agVar.c();
                                }
                                ea.a(this.b);
                                throw th;
                            }
                        }
                        if (iA == 1) {
                            i2 = 0;
                        } else {
                            if (agVar2 != null) {
                                this.f.a = agVar2.c();
                            }
                            i2 = iA;
                        }
                        ea.a(this.b);
                        i3 = i2;
                    } catch (Throwable th3) {
                        th = th3;
                        agVar = agVar2;
                        i = i3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    agVar = null;
                    i = i3;
                }
            }
        }
    }

    @Override // com.google.obf.u
    public u.a a() {
        this.v++;
        return this;
    }

    @Override // com.google.obf.u.a
    public boolean a(long j) {
        if (this.o) {
            return true;
        }
        if (this.C == null) {
            this.C = new dh("Loader:ExtractorSampleSource");
        }
        g();
        if (this.m == null || !this.l || !i()) {
            return false;
        }
        int size = this.e.size();
        this.u = new boolean[size];
        this.t = new boolean[size];
        this.s = new boolean[size];
        this.q = new q[size];
        this.r = -1L;
        for (int i = 0; i < size; i++) {
            q qVarC = this.e.valueAt(i).c();
            this.q[i] = qVarC;
            if (qVarC.e != -1 && qVarC.e > this.r) {
                this.r = qVarC.e;
            }
        }
        this.o = true;
        return true;
    }

    @Override // com.google.obf.u.a
    public int c() {
        return this.e.size();
    }

    @Override // com.google.obf.u.a
    public q a(int i) {
        dl.b(this.o);
        return this.q[i];
    }

    @Override // com.google.obf.u.a
    public void a(int i, long j) {
        dl.b(this.o);
        dl.b(!this.u[i]);
        this.p++;
        this.u[i] = true;
        this.s[i] = true;
        this.t[i] = false;
        if (this.p == 1) {
            if (!this.m.a()) {
                j = 0;
            }
            this.w = j;
            this.x = j;
            c(j);
        }
    }

    @Override // com.google.obf.u.a
    public void c(int i) {
        dl.b(this.o);
        dl.b(this.u[i]);
        this.p--;
        this.u[i] = false;
        if (this.p == 0) {
            this.w = Long.MIN_VALUE;
            if (this.C.a()) {
                this.C.b();
            } else {
                j();
                this.c.a(0);
            }
        }
    }

    @Override // com.google.obf.u.a
    public boolean b(int i, long j) {
        dl.b(this.o);
        dl.b(this.u[i]);
        this.w = j;
        e(this.w);
        if (this.H) {
            return true;
        }
        g();
        if (k()) {
            return false;
        }
        return !this.e.valueAt(i).e();
    }

    @Override // com.google.obf.u.a
    public long b(int i) {
        if (!this.t[i]) {
            return Long.MIN_VALUE;
        }
        this.t[i] = false;
        return this.x;
    }

    @Override // com.google.obf.u.a
    public int a(int i, long j, r rVar, t tVar) {
        this.w = j;
        if (this.t[i] || k()) {
            return -2;
        }
        d dVarValueAt = this.e.valueAt(i);
        if (this.s[i]) {
            rVar.a = dVarValueAt.c();
            rVar.b = this.n;
            this.s[i] = false;
            return -4;
        }
        if (!dVarValueAt.a(tVar)) {
            return this.H ? -1 : -2;
        }
        tVar.d = (tVar.e < this.x ? C.SAMPLE_FLAG_DECODE_ONLY : 0) | tVar.d;
        if (this.z) {
            this.B = this.A - tVar.e;
            this.z = false;
        }
        tVar.e += this.B;
        return -3;
    }

    @Override // com.google.obf.u.a
    public void b() throws IOException {
        int i;
        if (this.E != null) {
            if (l()) {
                throw this.E;
            }
            if (this.f != -1) {
                i = this.f;
            } else if (this.m != null && !this.m.a()) {
                i = 6;
            } else {
                i = 3;
            }
            if (this.F > i) {
                throw this.E;
            }
        }
    }

    @Override // com.google.obf.u.a
    public void b(long j) {
        dl.b(this.o);
        dl.b(this.p > 0);
        if (!this.m.a()) {
            j = 0;
        }
        long j2 = k() ? this.y : this.w;
        this.w = j;
        this.x = j;
        if (j2 != j) {
            boolean zB = !k();
            for (int i = 0; zB && i < this.e.size(); i++) {
                zB &= this.e.valueAt(i).b(j);
            }
            if (!zB) {
                c(j);
            }
            for (int i2 = 0; i2 < this.t.length; i2++) {
                this.t[i2] = true;
            }
        }
    }

    @Override // com.google.obf.u.a
    public long d() {
        if (this.H) {
            return -3L;
        }
        if (k()) {
            return this.y;
        }
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.e.size(); i++) {
            jMax = Math.max(jMax, this.e.valueAt(i).d());
        }
        return jMax == Long.MIN_VALUE ? this.w : jMax;
    }

    @Override // com.google.obf.u.a
    public void e() {
        dl.b(this.v > 0);
        int i = this.v - 1;
        this.v = i;
        if (i == 0 && this.C != null) {
            this.C.a(new Runnable() { // from class: com.google.obf.am.1
                @Override // java.lang.Runnable
                public void run() {
                    am.this.b.a();
                }
            });
            this.C = null;
        }
    }

    @Override // com.google.obf.dh.a
    public void a(dh.c cVar) {
        this.H = true;
    }

    @Override // com.google.obf.dh.a
    public void b(dh.c cVar) {
        if (this.p > 0) {
            c(this.y);
        } else {
            j();
            this.c.a(0);
        }
    }

    @Override // com.google.obf.dh.a
    public void a(dh.c cVar, IOException iOException) {
        this.E = iOException;
        this.F = this.I > this.J ? 1 : this.F + 1;
        this.G = SystemClock.elapsedRealtime();
        a(iOException);
        g();
    }

    @Override // com.google.obf.al
    public ar d(int i) {
        d dVar = this.e.get(i);
        if (dVar == null) {
            d dVar2 = new d(this.c);
            this.e.put(i, dVar2);
            return dVar2;
        }
        return dVar;
    }

    @Override // com.google.obf.al
    public void f() {
        this.l = true;
    }

    @Override // com.google.obf.al
    public void a(aq aqVar) {
        this.m = aqVar;
    }

    @Override // com.google.obf.al
    public void a(ab abVar) {
        this.n = abVar;
    }

    private void c(long j) {
        this.y = j;
        this.H = false;
        if (this.C.a()) {
            this.C.b();
        } else {
            j();
            g();
        }
    }

    private void g() {
        int i = 0;
        if (!this.H && !this.C.a()) {
            if (this.E != null) {
                if (!l()) {
                    dl.b(this.D != null);
                    if (SystemClock.elapsedRealtime() - this.G >= f(this.F)) {
                        this.E = null;
                        if (!this.o) {
                            while (i < this.e.size()) {
                                this.e.valueAt(i).a();
                                i++;
                            }
                            this.D = h();
                        } else if (!this.m.a() && this.r == -1) {
                            while (i < this.e.size()) {
                                this.e.valueAt(i).a();
                                i++;
                            }
                            this.D = h();
                            this.A = this.w;
                            this.z = true;
                        }
                        this.J = this.I;
                        this.C.a(this.D, this);
                        return;
                    }
                    return;
                }
                return;
            }
            this.B = 0L;
            this.z = false;
            if (!this.o) {
                this.D = h();
            } else {
                dl.b(k());
                if (this.r != -1 && this.y >= this.r) {
                    this.H = true;
                    this.y = Long.MIN_VALUE;
                    return;
                } else {
                    this.D = d(this.y);
                    this.y = Long.MIN_VALUE;
                }
            }
            this.J = this.I;
            this.C.a(this.D, this);
        }
    }

    private b h() {
        return new b(this.g, this.h, this.b, this.c, this.d, 0L);
    }

    private b d(long j) {
        return new b(this.g, this.h, this.b, this.c, this.d, this.m.b(j));
    }

    private boolean i() {
        for (int i = 0; i < this.e.size(); i++) {
            if (!this.e.valueAt(i).b()) {
                return false;
            }
        }
        return true;
    }

    private void e(long j) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.u.length) {
                if (!this.u[i2]) {
                    this.e.valueAt(i2).a(j);
                }
                i = i2 + 1;
            } else {
                return;
            }
        }
    }

    private void j() {
        for (int i = 0; i < this.e.size(); i++) {
            this.e.valueAt(i).a();
        }
        this.D = null;
        this.E = null;
        this.F = 0;
    }

    private boolean k() {
        return this.y != Long.MIN_VALUE;
    }

    private boolean l() {
        return this.E instanceof e;
    }

    private long f(long j) {
        return Math.min((j - 1) * 1000, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    private void a(final IOException iOException) {
        if (this.i != null && this.j != null) {
            this.i.post(new Runnable() { // from class: com.google.obf.am.2
                @Override // java.lang.Runnable
                public void run() {
                    am.this.j.a(am.this.k, iOException);
                }
            });
        }
    }

    static /* synthetic */ int d(am amVar) {
        int i = amVar.I;
        amVar.I = i + 1;
        return i;
    }

    static {
        try {
            a.add(Class.forName("com.google.obf.cu").asSubclass(aj.class));
        } catch (ClassNotFoundException e2) {
        }
        try {
            a.add(Class.forName("com.google.obf.bg").asSubclass(aj.class));
        } catch (ClassNotFoundException e3) {
        }
        try {
            a.add(Class.forName("com.google.obf.bh").asSubclass(aj.class));
        } catch (ClassNotFoundException e4) {
        }
        try {
            a.add(Class.forName("com.google.obf.az").asSubclass(aj.class));
        } catch (ClassNotFoundException e5) {
        }
        try {
            a.add(Class.forName("com.google.obf.by").asSubclass(aj.class));
        } catch (ClassNotFoundException e6) {
        }
        try {
            a.add(Class.forName("com.google.obf.cl").asSubclass(aj.class));
        } catch (ClassNotFoundException e7) {
        }
        try {
            a.add(Class.forName("com.google.obf.at").asSubclass(aj.class));
        } catch (ClassNotFoundException e8) {
        }
        try {
            a.add(Class.forName("com.google.obf.bp").asSubclass(aj.class));
        } catch (ClassNotFoundException e9) {
        }
        try {
            a.add(Class.forName("com.google.obf.ci").asSubclass(aj.class));
        } catch (ClassNotFoundException e10) {
        }
        try {
            a.add(Class.forName("com.google.obf.cm").asSubclass(aj.class));
        } catch (ClassNotFoundException e11) {
        }
        try {
            a.add(Class.forName("com.google.ads.interactivemedia.v3.exoplayer.ext.flac.FlacExtractor").asSubclass(aj.class));
        } catch (ClassNotFoundException e12) {
        }
    }
}
