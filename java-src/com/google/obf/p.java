package com.google.obf;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public class p extends n {
    private final y c;
    private final a d;
    private final long e;
    private final int f;
    private final int g;
    private Surface h;
    private boolean i;
    private boolean j;
    private long k;
    private long l;
    private int m;
    private int n;
    private int o;
    private float p;
    private int q;
    private int r;
    private int s;
    private float t;
    private int u;
    private int v;
    private int w;
    private float x;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a extends n.b {
        void a(int i, int i2, int i3, float f);

        void a(int i, long j);

        void a(Surface surface);
    }

    public p(Context context, u uVar, m mVar, int i, long j, Handler handler, a aVar, int i2) {
        this(context, uVar, mVar, i, j, null, false, handler, aVar, i2);
    }

    public p(Context context, u uVar, m mVar, int i, long j, ac<ae> acVar, boolean z, Handler handler, a aVar, int i2) {
        super(uVar, mVar, acVar, z, handler, aVar);
        this.c = new y(context);
        this.f = i;
        this.e = 1000 * j;
        this.d = aVar;
        this.g = i2;
        this.k = -1L;
        this.q = -1;
        this.r = -1;
        this.t = -1.0f;
        this.p = -1.0f;
        this.u = -1;
        this.v = -1;
        this.x = -1.0f;
    }

    @Override // com.google.obf.n
    protected boolean a(m mVar, q qVar) throws o.b {
        String str = qVar.b;
        if (ds.b(str)) {
            return MimeTypes.VIDEO_UNKNOWN.equals(str) || mVar.a(str, false) != null;
        }
        return false;
    }

    @Override // com.google.obf.v, com.google.obf.x
    protected void a(int i, long j, boolean z) throws g {
        super.a(i, j, z);
        if (z && this.e > 0) {
            this.k = (SystemClock.elapsedRealtime() * 1000) + this.e;
        }
        this.c.a();
    }

    @Override // com.google.obf.n, com.google.obf.v
    protected void a(long j) throws g {
        super.a(j);
        this.j = false;
        this.n = 0;
        this.k = -1L;
    }

    @Override // com.google.obf.n, com.google.obf.x
    protected boolean f() {
        if (super.f() && (this.j || !l() || o() == 2)) {
            this.k = -1L;
            return true;
        }
        if (this.k == -1) {
            return false;
        }
        if (SystemClock.elapsedRealtime() * 1000 < this.k) {
            return true;
        }
        this.k = -1L;
        return false;
    }

    @Override // com.google.obf.n, com.google.obf.x
    protected void c() {
        super.c();
        this.m = 0;
        this.l = SystemClock.elapsedRealtime();
    }

    @Override // com.google.obf.n, com.google.obf.x
    protected void d() {
        this.k = -1L;
        A();
        super.d();
    }

    @Override // com.google.obf.n, com.google.obf.v, com.google.obf.x
    protected void g() throws g {
        this.q = -1;
        this.r = -1;
        this.t = -1.0f;
        this.p = -1.0f;
        this.u = -1;
        this.v = -1;
        this.x = -1.0f;
        this.c.b();
        super.g();
    }

    @Override // com.google.obf.x, com.google.obf.h.a
    public void a(int i, Object obj) throws g {
        if (i == 1) {
            a((Surface) obj);
        } else {
            super.a(i, obj);
        }
    }

    private void a(Surface surface) throws g {
        if (this.h != surface) {
            this.h = surface;
            this.i = false;
            int iV = v();
            if (iV == 2 || iV == 3) {
                m();
                j();
            }
        }
    }

    @Override // com.google.obf.n
    protected boolean k() {
        return super.k() && this.h != null && this.h.isValid();
    }

    @Override // com.google.obf.n
    protected void a(MediaCodec mediaCodec, boolean z, MediaFormat mediaFormat, MediaCrypto mediaCrypto) {
        a(mediaFormat, z);
        mediaCodec.configure(mediaFormat, this.h, mediaCrypto, 0);
    }

    @Override // com.google.obf.n
    protected void a(r rVar) throws g {
        super.a(rVar);
        this.p = rVar.a.m == -1.0f ? 1.0f : rVar.a.m;
        this.o = rVar.a.l == -1 ? 0 : rVar.a.l;
    }

    @Override // com.google.obf.n
    protected void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        if (z) {
            integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        this.q = integer;
        if (z) {
            integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        this.r = integer2;
        this.t = this.p;
        if (ea.a >= 21) {
            if (this.o == 90 || this.o == 270) {
                int i = this.q;
                this.q = this.r;
                this.r = i;
                this.t = 1.0f / this.t;
            }
        } else {
            this.s = this.o;
        }
        mediaCodec.setVideoScalingMode(this.f);
    }

    @Override // com.google.obf.n
    protected boolean a(MediaCodec mediaCodec, boolean z, q qVar, q qVar2) {
        return qVar2.b.equals(qVar.b) && (z || (qVar.h == qVar2.h && qVar.i == qVar2.i));
    }

    @Override // com.google.obf.n
    protected boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i, boolean z) {
        if (z) {
            a(mediaCodec, i);
            this.n = 0;
            return true;
        }
        if (!this.j) {
            if (ea.a >= 21) {
                a(mediaCodec, i, System.nanoTime());
            } else {
                c(mediaCodec, i);
            }
            this.n = 0;
            return true;
        }
        if (v() != 3) {
            return false;
        }
        long jElapsedRealtime = (bufferInfo.presentationTimeUs - j) - ((SystemClock.elapsedRealtime() * 1000) - j2);
        long jNanoTime = System.nanoTime();
        long jA = this.c.a(bufferInfo.presentationTimeUs, (jElapsedRealtime * 1000) + jNanoTime);
        long j3 = (jA - jNanoTime) / 1000;
        if (a(j3, j2)) {
            b(mediaCodec, i);
            return true;
        }
        if (ea.a >= 21) {
            if (j3 < 50000) {
                a(mediaCodec, i, jA);
                this.n = 0;
                return true;
            }
        } else if (j3 < 30000) {
            if (j3 > 11000) {
                try {
                    Thread.sleep((j3 - 10000) / 1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            c(mediaCodec, i);
            this.n = 0;
            return true;
        }
        return false;
    }

    protected boolean a(long j, long j2) {
        return j < -30000;
    }

    protected void a(MediaCodec mediaCodec, int i) {
        dz.a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        dz.a();
        this.a.g++;
    }

    protected void b(MediaCodec mediaCodec, int i) {
        dz.a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        dz.a();
        this.a.h++;
        this.m++;
        this.n++;
        this.a.i = Math.max(this.n, this.a.i);
        if (this.m == this.g) {
            A();
        }
    }

    protected void c(MediaCodec mediaCodec, int i) {
        a();
        dz.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        dz.a();
        this.a.f++;
        this.j = true;
        i();
    }

    @TargetApi(21)
    protected void a(MediaCodec mediaCodec, int i, long j) {
        a();
        dz.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j);
        dz.a();
        this.a.f++;
        this.j = true;
        i();
    }

    @SuppressLint({"InlinedApi"})
    private void a(MediaFormat mediaFormat, boolean z) {
        int i;
        int i2;
        if (!mediaFormat.containsKey("max-input-size")) {
            int integer = mediaFormat.getInteger("height");
            if (z && mediaFormat.containsKey("max-height")) {
                integer = Math.max(integer, mediaFormat.getInteger("max-height"));
            }
            int integer2 = mediaFormat.getInteger("width");
            if (z && mediaFormat.containsKey("max-width")) {
                integer2 = Math.max(integer, mediaFormat.getInteger("max-width"));
            }
            switch (mediaFormat.getString("mime")) {
                case "video/3gpp":
                case "video/mp4v-es":
                    i = integer2 * integer;
                    i2 = 2;
                    break;
                case "video/avc":
                    if (!"BRAVIA 4K 2015".equals(ea.d)) {
                        i = ((integer + 15) / 16) * ((integer2 + 15) / 16) * 16 * 16;
                        i2 = 2;
                        break;
                    } else {
                        return;
                    }
                    break;
                case "video/x-vnd.on2.vp8":
                    i = integer2 * integer;
                    i2 = 2;
                    break;
                case "video/hevc":
                case "video/x-vnd.on2.vp9":
                    i = integer2 * integer;
                    i2 = 4;
                    break;
                default:
                    return;
            }
            mediaFormat.setInteger("max-input-size", (i * 3) / (i2 * 2));
        }
    }

    private void a() {
        if (this.b == null || this.d == null) {
            return;
        }
        if (this.u != this.q || this.v != this.r || this.w != this.s || this.x != this.t) {
            final int i = this.q;
            final int i2 = this.r;
            final int i3 = this.s;
            final float f = this.t;
            this.b.post(new Runnable() { // from class: com.google.obf.p.1
                @Override // java.lang.Runnable
                public void run() {
                    p.this.d.a(i, i2, i3, f);
                }
            });
            this.u = i;
            this.v = i2;
            this.w = i3;
            this.x = f;
        }
    }

    private void i() {
        if (this.b != null && this.d != null && !this.i) {
            final Surface surface = this.h;
            this.b.post(new Runnable() { // from class: com.google.obf.p.2
                @Override // java.lang.Runnable
                public void run() {
                    p.this.d.a(surface);
                }
            });
            this.i = true;
        }
    }

    private void A() {
        if (this.b != null && this.d != null && this.m != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final int i = this.m;
            final long j = jElapsedRealtime - this.l;
            this.b.post(new Runnable() { // from class: com.google.obf.p.3
                @Override // java.lang.Runnable
                public void run() {
                    p.this.d.a(i, j);
                }
            });
            this.m = 0;
            this.l = jElapsedRealtime;
        }
    }
}
