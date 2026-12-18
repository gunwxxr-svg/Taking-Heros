package com.google.obf;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public class l extends n implements k {
    private final a c;
    private final aa d;
    private boolean e;
    private MediaFormat f;
    private int g;
    private int h;
    private long i;
    private boolean j;
    private boolean k;
    private long l;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a extends n.b {
        void a(int i, long j, long j2);

        void a(aa.d dVar);

        void a(aa.f fVar);
    }

    public l(u uVar, m mVar, ac acVar, boolean z, Handler handler, a aVar, z zVar, int i) {
        this(new u[]{uVar}, mVar, acVar, z, handler, aVar, zVar, i);
    }

    public l(u[] uVarArr, m mVar, ac acVar, boolean z, Handler handler, a aVar, z zVar, int i) {
        super(uVarArr, mVar, (ac<ae>) acVar, z, handler, aVar);
        this.c = aVar;
        this.h = 0;
        this.d = new aa(zVar, i);
    }

    @Override // com.google.obf.n
    protected boolean a(m mVar, q qVar) throws o.b {
        String str = qVar.b;
        if (ds.a(str)) {
            return MimeTypes.AUDIO_UNKNOWN.equals(str) || (a(str) && mVar.a() != null) || mVar.a(str, false) != null;
        }
        return false;
    }

    @Override // com.google.obf.n
    protected f a(m mVar, String str, boolean z) throws o.b {
        f fVarA;
        if (a(str) && (fVarA = mVar.a()) != null) {
            this.e = true;
            return fVarA;
        }
        this.e = false;
        return super.a(mVar, str, z);
    }

    protected boolean a(String str) {
        return this.d.a(str);
    }

    @Override // com.google.obf.n
    protected void a(MediaCodec mediaCodec, boolean z, MediaFormat mediaFormat, MediaCrypto mediaCrypto) {
        String string = mediaFormat.getString("mime");
        if (this.e) {
            mediaFormat.setString("mime", MimeTypes.AUDIO_RAW);
            mediaCodec.configure(mediaFormat, (Surface) null, mediaCrypto, 0);
            mediaFormat.setString("mime", string);
            this.f = mediaFormat;
            return;
        }
        mediaCodec.configure(mediaFormat, (Surface) null, mediaCrypto, 0);
        this.f = null;
    }

    @Override // com.google.obf.x
    protected k b() {
        return this;
    }

    @Override // com.google.obf.n
    protected void a(r rVar) throws g {
        super.a(rVar);
        this.g = MimeTypes.AUDIO_RAW.equals(rVar.a.b) ? rVar.a.s : 2;
    }

    @Override // com.google.obf.n
    protected void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        String string;
        boolean z = this.f != null;
        if (z) {
            string = this.f.getString("mime");
        } else {
            string = MimeTypes.AUDIO_RAW;
        }
        if (z) {
            mediaFormat = this.f;
        }
        this.d.a(string, mediaFormat.getInteger("channel-count"), mediaFormat.getInteger("sample-rate"), this.g);
    }

    protected void a(int i) {
    }

    @Override // com.google.obf.n, com.google.obf.x
    protected void c() {
        super.c();
        this.d.e();
    }

    @Override // com.google.obf.n, com.google.obf.x
    protected void d() {
        this.d.i();
        super.d();
    }

    @Override // com.google.obf.n, com.google.obf.x
    protected boolean e() {
        return super.e() && !this.d.h();
    }

    @Override // com.google.obf.n, com.google.obf.x
    protected boolean f() {
        return this.d.h() || super.f();
    }

    @Override // com.google.obf.k
    public long a() {
        long jA = this.d.a(e());
        if (jA != Long.MIN_VALUE) {
            if (!this.j) {
                jA = Math.max(this.i, jA);
            }
            this.i = jA;
            this.j = false;
        }
        return this.i;
    }

    @Override // com.google.obf.n, com.google.obf.v, com.google.obf.x
    protected void g() throws g {
        this.h = 0;
        try {
            this.d.k();
        } finally {
            super.g();
        }
    }

    @Override // com.google.obf.n, com.google.obf.v
    protected void a(long j) throws g {
        super.a(j);
        this.d.j();
        this.i = j;
        this.j = true;
    }

    @Override // com.google.obf.n
    protected boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i, boolean z) throws g {
        if (this.e && (bufferInfo.flags & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.a.g++;
            this.d.f();
            return true;
        }
        if (!this.d.a()) {
            try {
                if (this.h != 0) {
                    this.d.a(this.h);
                } else {
                    this.h = this.d.b();
                    a(this.h);
                }
                this.k = false;
                if (v() == 3) {
                    this.d.e();
                }
            } catch (aa.d e) {
                a(e);
                throw new g(e);
            }
        } else {
            boolean z2 = this.k;
            this.k = this.d.h();
            if (z2 && !this.k && v() == 3) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.l;
                long jD = this.d.d();
                a(this.d.c(), jD == -1 ? -1L : jD / 1000, jElapsedRealtime);
            }
        }
        try {
            int iA = this.d.a(byteBuffer, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs);
            this.l = SystemClock.elapsedRealtime();
            if ((iA & 1) != 0) {
                i();
                this.j = true;
            }
            if ((iA & 2) != 0) {
                mediaCodec.releaseOutputBuffer(i, false);
                this.a.f++;
                return true;
            }
            return false;
        } catch (aa.f e2) {
            a(e2);
            throw new g(e2);
        }
    }

    @Override // com.google.obf.n
    protected void h() {
        this.d.g();
    }

    protected void i() {
    }

    @Override // com.google.obf.x, com.google.obf.h.a
    public void a(int i, Object obj) throws g {
        switch (i) {
            case 1:
                this.d.a(((Float) obj).floatValue());
                break;
            case 2:
                this.d.a((PlaybackParams) obj);
                break;
            case 3:
                if (this.d.b(((Integer) obj).intValue())) {
                    this.h = 0;
                }
                break;
            default:
                super.a(i, obj);
                break;
        }
    }

    private void a(final aa.d dVar) {
        if (this.b != null && this.c != null) {
            this.b.post(new Runnable() { // from class: com.google.obf.l.1
                @Override // java.lang.Runnable
                public void run() {
                    l.this.c.a(dVar);
                }
            });
        }
    }

    private void a(final aa.f fVar) {
        if (this.b != null && this.c != null) {
            this.b.post(new Runnable() { // from class: com.google.obf.l.2
                @Override // java.lang.Runnable
                public void run() {
                    l.this.c.a(fVar);
                }
            });
        }
    }

    private void a(final int i, final long j, final long j2) {
        if (this.b != null && this.c != null) {
            this.b.post(new Runnable() { // from class: com.google.obf.l.3
                @Override // java.lang.Runnable
                public void run() {
                    l.this.c.a(i, j, j2);
                }
            });
        }
    }
}
