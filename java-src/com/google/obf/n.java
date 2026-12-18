package com.google.obf;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public abstract class n extends v {
    private static final byte[] c = ea.d("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    private ByteBuffer[] A;
    private long B;
    private int C;
    private int D;
    private boolean E;
    private boolean F;
    private int G;
    private int H;
    private boolean I;
    private boolean J;
    private int K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    public final c a;
    protected final Handler b;
    private final m d;
    private final ac<ae> e;
    private final boolean f;
    private final t g;
    private final r h;
    private final List<Long> i;
    private final MediaCodec.BufferInfo j;
    private final b k;
    private final boolean l;
    private q m;
    private ab n;
    private MediaCodec o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private ByteBuffer[] z;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b {
        void a(MediaCodec.CryptoException cryptoException);

        void a(a aVar);

        void a(String str, long j, long j2);
    }

    public n(u uVar, m mVar, ac<ae> acVar, boolean z, Handler handler, b bVar) {
        this(new u[]{uVar}, mVar, acVar, z, handler, bVar);
    }

    protected abstract void a(MediaCodec mediaCodec, boolean z, MediaFormat mediaFormat, MediaCrypto mediaCrypto);

    protected abstract boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i, boolean z) throws g;

    protected abstract boolean a(m mVar, q qVar) throws o.b;

    public n(u[] uVarArr, m mVar, ac<ae> acVar, boolean z, Handler handler, b bVar) {
        super(uVarArr);
        dl.b(ea.a >= 16);
        this.d = (m) dl.a(mVar);
        this.e = acVar;
        this.f = z;
        this.b = handler;
        this.k = bVar;
        this.l = B();
        this.a = new c();
        this.g = new t(0);
        this.h = new r();
        this.i = new ArrayList();
        this.j = new MediaCodec.BufferInfo();
        this.G = 0;
        this.H = 0;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a extends Exception {
        public final String a;
        public final boolean b;
        public final String c;
        public final String d;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(q qVar, Throwable th, boolean z, int i) {
            String strValueOf = String.valueOf(qVar);
            super(new StringBuilder(String.valueOf(strValueOf).length() + 36).append("Decoder init failed: [").append(i).append("], ").append(strValueOf).toString(), th);
            this.a = qVar.b;
            this.b = z;
            this.c = null;
            this.d = a(i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(q qVar, Throwable th, boolean z, String str) {
            String strValueOf = String.valueOf(qVar);
            super(new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(strValueOf).length()).append("Decoder init failed: ").append(str).append(", ").append(strValueOf).toString(), th);
            this.a = qVar.b;
            this.b = z;
            this.c = str;
            this.d = ea.a >= 21 ? a(th) : null;
        }

        @TargetApi(21)
        private static String a(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        private static String a(int i) {
            String str = i < 0 ? "neg_" : "";
            return new StringBuilder(String.valueOf(str).length() + 64).append("com.google.ads.interactivemedia.v3.exoplayer.MediaCodecTrackRenderer_").append(str).append(Math.abs(i)).toString();
        }
    }

    @Override // com.google.obf.v
    protected final boolean a(q qVar) throws o.b {
        return a(this.d, qVar);
    }

    protected f a(m mVar, String str, boolean z) throws o.b {
        return mVar.a(str, z);
    }

    protected final void j() throws g {
        boolean zA;
        MediaCrypto mediaCrypto;
        f fVarA;
        boolean z = false;
        if (k()) {
            String str = this.m.b;
            if (this.n == null) {
                zA = false;
                mediaCrypto = null;
            } else {
                if (this.e == null) {
                    throw new g("Media requires a DrmSessionManager");
                }
                if (!this.E) {
                    this.e.a(this.n);
                    this.E = true;
                }
                int iB = this.e.b();
                if (iB == 0) {
                    throw new g(this.e.d());
                }
                if (iB == 3 || iB == 4) {
                    MediaCrypto mediaCryptoA = ((ae) this.e.c()).a();
                    zA = this.e.a(str);
                    mediaCrypto = mediaCryptoA;
                } else {
                    return;
                }
            }
            try {
                fVarA = a(this.d, str, zA);
            } catch (o.b e) {
                a(new a(this.m, e, zA, -49998));
                fVarA = null;
            }
            if (fVarA == null) {
                a(new a(this.m, (Throwable) null, zA, -49999));
            }
            String str2 = fVarA.a;
            if (fVarA.c && !f(str2)) {
                z = true;
            }
            this.p = z;
            this.q = a(str2, this.m);
            this.r = a(str2);
            this.s = b(str2);
            this.t = c(str2);
            this.u = d(str2);
            this.v = e(str2);
            this.w = b(str2, this.m);
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                dz.a(new StringBuilder(String.valueOf(str2).length() + 19).append("createByCodecName(").append(str2).append(")").toString());
                this.o = MediaCodec.createByCodecName(str2);
                dz.a();
                dz.a("configureCodec");
                a(this.o, fVarA.c, b(this.m), mediaCrypto);
                dz.a();
                dz.a("codec.start()");
                this.o.start();
                dz.a();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                a(str2, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
                this.z = this.o.getInputBuffers();
                this.A = this.o.getOutputBuffers();
            } catch (Exception e2) {
                a(new a(this.m, e2, zA, str2));
            }
            this.B = v() == 3 ? SystemClock.elapsedRealtime() : -1L;
            this.C = -1;
            this.D = -1;
            this.O = true;
            this.a.a++;
        }
    }

    private void a(a aVar) throws g {
        b(aVar);
        throw new g(aVar);
    }

    protected boolean k() {
        return this.o == null && this.m != null;
    }

    protected final boolean l() {
        return this.o != null;
    }

    @Override // com.google.obf.v, com.google.obf.x
    protected void g() throws g {
        this.m = null;
        this.n = null;
        try {
            m();
            try {
                if (this.E) {
                    this.e.a();
                    this.E = false;
                }
            } finally {
                super.g();
            }
        } catch (Throwable th) {
            try {
                if (this.E) {
                    this.e.a();
                    this.E = false;
                }
                throw th;
            } finally {
                super.g();
            }
        }
    }

    protected void m() {
        if (this.o != null) {
            this.B = -1L;
            this.C = -1;
            this.D = -1;
            this.N = false;
            this.i.clear();
            this.z = null;
            this.A = null;
            this.F = false;
            this.I = false;
            this.p = false;
            this.q = false;
            this.r = false;
            this.s = false;
            this.t = false;
            this.u = false;
            this.w = false;
            this.x = false;
            this.y = false;
            this.J = false;
            this.G = 0;
            this.H = 0;
            this.a.b++;
            try {
                this.o.stop();
                try {
                    this.o.release();
                } finally {
                    this.o = null;
                }
            } catch (Throwable th) {
                try {
                    this.o.release();
                    throw th;
                } finally {
                    this.o = null;
                }
            }
        }
    }

    @Override // com.google.obf.v
    protected void a(long j) throws g {
        this.K = 0;
        this.L = false;
        this.M = false;
        if (this.o != null) {
            n();
        }
    }

    @Override // com.google.obf.x
    protected void c() {
    }

    @Override // com.google.obf.x
    protected void d() {
    }

    @Override // com.google.obf.v
    protected void a(long j, long j2, boolean z) throws g {
        int i;
        if (z) {
            i = this.K == 0 ? 1 : this.K;
        } else {
            i = 0;
        }
        this.K = i;
        if (this.m == null) {
            g(j);
        }
        j();
        if (this.o != null) {
            dz.a("drainAndFeed");
            while (a(j, j2)) {
            }
            if (a(j, true)) {
                while (a(j, false)) {
                }
            }
            dz.a();
        }
        this.a.a();
    }

    private void g(long j) throws g {
        if (a(j, this.h, (t) null) == -4) {
            a(this.h);
        }
    }

    protected void n() throws g {
        this.B = -1L;
        this.C = -1;
        this.D = -1;
        this.O = true;
        this.N = false;
        this.i.clear();
        this.x = false;
        this.y = false;
        if (this.r || ((this.u && this.J) || this.H != 0)) {
            m();
            j();
        } else {
            this.o.flush();
            this.I = false;
        }
        if (this.F && this.m != null) {
            this.G = 1;
        }
    }

    private boolean a(long j, boolean z) throws g {
        int iA;
        if (this.L || this.H == 2) {
            return false;
        }
        if (this.C < 0) {
            this.C = this.o.dequeueInputBuffer(0L);
            if (this.C < 0) {
                return false;
            }
            this.g.b = this.z[this.C];
            this.g.d();
        }
        if (this.H == 1) {
            if (!this.t) {
                this.J = true;
                this.o.queueInputBuffer(this.C, 0, 0, 0L, 4);
                this.C = -1;
            }
            this.H = 2;
            return false;
        }
        if (this.x) {
            this.x = false;
            this.g.b.put(c);
            this.o.queueInputBuffer(this.C, 0, c.length, 0L, 0);
            this.C = -1;
            this.I = true;
            return true;
        }
        if (this.N) {
            iA = -3;
        } else {
            if (this.G == 1) {
                int i = 0;
                while (true) {
                    int i2 = i;
                    if (i2 >= this.m.f.size()) {
                        break;
                    }
                    this.g.b.put(this.m.f.get(i2));
                    i = i2 + 1;
                }
                this.G = 2;
            }
            iA = a(j, this.h, this.g);
            if (z && this.K == 1 && iA == -2) {
                this.K = 2;
            }
        }
        if (iA == -2) {
            return false;
        }
        if (iA == -4) {
            if (this.G == 2) {
                this.g.d();
                this.G = 1;
            }
            a(this.h);
            return true;
        }
        if (iA == -1) {
            if (this.G == 2) {
                this.g.d();
                this.G = 1;
            }
            this.L = true;
            if (!this.I) {
                A();
                return false;
            }
            try {
                if (!this.t) {
                    this.J = true;
                    this.o.queueInputBuffer(this.C, 0, 0, 0L, 4);
                    this.C = -1;
                }
                return false;
            } catch (MediaCodec.CryptoException e) {
                a(e);
                throw new g(e);
            }
        }
        if (this.O) {
            if (!this.g.c()) {
                this.g.d();
                if (this.G == 2) {
                    this.G = 1;
                }
                return true;
            }
            this.O = false;
        }
        boolean zA = this.g.a();
        this.N = a(zA);
        if (this.N) {
            return false;
        }
        if (this.q && !zA) {
            du.a(this.g.b);
            if (this.g.b.position() == 0) {
                return true;
            }
            this.q = false;
        }
        try {
            int iPosition = this.g.b.position();
            int i3 = iPosition - this.g.c;
            long j2 = this.g.e;
            if (this.g.b()) {
                this.i.add(Long.valueOf(j2));
            }
            a(j2, this.g.b, iPosition, zA);
            if (zA) {
                this.o.queueSecureInputBuffer(this.C, 0, a(this.g, i3), j2, 0);
            } else {
                this.o.queueInputBuffer(this.C, 0, iPosition, j2, 0);
            }
            this.C = -1;
            this.I = true;
            this.G = 0;
            this.a.c++;
            return true;
        } catch (MediaCodec.CryptoException e2) {
            a(e2);
            throw new g(e2);
        }
    }

    private static MediaCodec.CryptoInfo a(t tVar, int i) {
        MediaCodec.CryptoInfo cryptoInfoA = tVar.a.a();
        if (i != 0) {
            if (cryptoInfoA.numBytesOfClearData == null) {
                cryptoInfoA.numBytesOfClearData = new int[1];
            }
            int[] iArr = cryptoInfoA.numBytesOfClearData;
            iArr[0] = iArr[0] + i;
        }
        return cryptoInfoA;
    }

    private MediaFormat b(q qVar) {
        MediaFormat mediaFormatB = qVar.b();
        if (this.l) {
            mediaFormatB.setInteger("auto-frc", 0);
        }
        return mediaFormatB;
    }

    private boolean a(boolean z) throws g {
        if (!this.E) {
            return false;
        }
        int iB = this.e.b();
        if (iB == 0) {
            throw new g(this.e.d());
        }
        if (iB != 4) {
            return z || !this.f;
        }
        return false;
    }

    protected void a(r rVar) throws g {
        q qVar = this.m;
        this.m = rVar.a;
        this.n = rVar.b;
        boolean z = (this.n == null || this.E) ? false : true;
        if (!ea.a(this.m, qVar) || z) {
            if (this.o != null && !z && a(this.o, this.p, qVar, this.m)) {
                this.F = true;
                this.G = 1;
                this.x = this.s && this.m.h == qVar.h && this.m.i == qVar.i;
            } else if (this.I) {
                this.H = 1;
            } else {
                m();
                j();
            }
        }
    }

    protected void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws g {
    }

    protected void h() {
    }

    protected void a(long j, ByteBuffer byteBuffer, int i, boolean z) {
    }

    protected void b(long j) {
    }

    protected boolean a(MediaCodec mediaCodec, boolean z, q qVar, q qVar2) {
        return false;
    }

    @Override // com.google.obf.x
    protected boolean e() {
        return this.M;
    }

    @Override // com.google.obf.x
    protected boolean f() {
        return (this.m == null || this.N || (this.K == 0 && this.D < 0 && !a())) ? false : true;
    }

    protected final int o() {
        return this.K;
    }

    private boolean a() {
        return SystemClock.elapsedRealtime() < this.B + 1000;
    }

    protected long p() {
        return 0L;
    }

    private boolean a(long j, long j2) throws g {
        boolean zA;
        if (this.M) {
            return false;
        }
        if (this.D < 0) {
            if (this.v && this.J) {
                try {
                    this.D = this.o.dequeueOutputBuffer(this.j, p());
                } catch (IllegalStateException e) {
                    A();
                    if (this.M) {
                        m();
                    }
                    return false;
                }
            } else {
                this.D = this.o.dequeueOutputBuffer(this.j, p());
            }
        }
        if (this.D == -2) {
            i();
            return true;
        }
        if (this.D == -3) {
            this.A = this.o.getOutputBuffers();
            this.a.e++;
            return true;
        }
        if (this.D < 0) {
            if (this.t && (this.L || this.H == 2)) {
                A();
                return true;
            }
            return false;
        }
        if (this.y) {
            this.y = false;
            this.o.releaseOutputBuffer(this.D, false);
            this.D = -1;
            return true;
        }
        if ((this.j.flags & 4) != 0) {
            A();
            return false;
        }
        int iH = h(this.j.presentationTimeUs);
        if (this.v && this.J) {
            try {
                zA = a(j, j2, this.o, this.A[this.D], this.j, this.D, iH != -1);
            } catch (IllegalStateException e2) {
                A();
                if (this.M) {
                    m();
                }
                return false;
            }
        } else {
            zA = a(j, j2, this.o, this.A[this.D], this.j, this.D, iH != -1);
        }
        if (zA) {
            b(this.j.presentationTimeUs);
            if (iH != -1) {
                this.i.remove(iH);
            }
            this.D = -1;
            return true;
        }
        return false;
    }

    private void i() throws g {
        MediaFormat outputFormat = this.o.getOutputFormat();
        if (this.s && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.y = true;
            return;
        }
        if (this.w) {
            outputFormat.setInteger("channel-count", 1);
        }
        a(this.o, outputFormat);
        this.a.d++;
    }

    private void A() throws g {
        if (this.H == 2) {
            m();
            j();
        } else {
            this.M = true;
            h();
        }
    }

    private void b(final a aVar) {
        if (this.b != null && this.k != null) {
            this.b.post(new Runnable() { // from class: com.google.obf.n.1
                @Override // java.lang.Runnable
                public void run() {
                    n.this.k.a(aVar);
                }
            });
        }
    }

    private void a(final MediaCodec.CryptoException cryptoException) {
        if (this.b != null && this.k != null) {
            this.b.post(new Runnable() { // from class: com.google.obf.n.2
                @Override // java.lang.Runnable
                public void run() {
                    n.this.k.a(cryptoException);
                }
            });
        }
    }

    private void a(final String str, final long j, final long j2) {
        if (this.b != null && this.k != null) {
            this.b.post(new Runnable() { // from class: com.google.obf.n.3
                @Override // java.lang.Runnable
                public void run() {
                    n.this.k.a(str, j, j2);
                }
            });
        }
    }

    private int h(long j) {
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            if (this.i.get(i).longValue() == j) {
                return i;
            }
        }
        return -1;
    }

    private static boolean a(String str) {
        return ea.a < 18 || (ea.a == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (ea.a == 19 && ea.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    private static boolean b(String str) {
        return ea.a < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) && (ea.b.equals("flounder") || ea.b.equals("flounder_lte") || ea.b.equals("grouper") || ea.b.equals("tilapia"));
    }

    private static boolean a(String str, q qVar) {
        return ea.a < 21 && qVar.f.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private static boolean c(String str) {
        return ea.a <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str));
    }

    private static boolean d(String str) {
        return (ea.a <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (ea.a <= 19 && "hb2000".equals(ea.b) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
    }

    private static boolean e(String str) {
        return ea.a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean b(String str, q qVar) {
        return ea.a <= 18 && qVar.q == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    private static boolean f(String str) {
        return ea.a <= 19 && ea.d.equals("ODROID-XU3") && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str));
    }

    private static boolean B() {
        return ea.a <= 22 && "foster".equals(ea.b) && "NVIDIA".equals(ea.c);
    }
}
