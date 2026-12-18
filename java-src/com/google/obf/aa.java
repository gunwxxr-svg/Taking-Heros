package com.google.obf;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import com.applovin.sdk.AppLovinErrorCodes;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.games.GamesStatusCodes;
import com.ironsource.sdk.constants.Constants;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public final class aa {
    public static boolean a = false;
    public static boolean b = false;
    private int A;
    private int B;
    private long C;
    private long D;
    private long E;
    private float F;
    private byte[] G;
    private int H;
    private int I;
    private ByteBuffer J;
    private boolean K;
    private final z c;
    private final ConditionVariable d;
    private final long[] e;
    private final a f;
    private AudioTrack g;
    private AudioTrack h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private int o;
    private int p;
    private long q;
    private int r;
    private int s;
    private long t;
    private long u;
    private boolean v;
    private long w;
    private Method x;
    private long y;
    private long z;

    /* JADX INFO: compiled from: IMASDK */
    private static class a {
        protected AudioTrack a;
        private boolean b;
        private int c;
        private long d;
        private long e;
        private long f;
        private long g;
        private long h;
        private long i;
        private long j;

        private a() {
        }

        public void a(AudioTrack audioTrack, boolean z) {
            this.a = audioTrack;
            this.b = z;
            this.g = -1L;
            this.h = -1L;
            this.d = 0L;
            this.e = 0L;
            this.f = 0L;
            if (audioTrack != null) {
                this.c = audioTrack.getSampleRate();
            }
        }

        public void a(long j) {
            this.i = b();
            this.g = SystemClock.elapsedRealtime() * 1000;
            this.j = j;
            this.a.stop();
        }

        public void a() {
            if (this.g == -1) {
                this.a.pause();
            }
        }

        public boolean b(long j) {
            return this.h != -1 && j > 0 && SystemClock.elapsedRealtime() - this.h >= 200;
        }

        public long b() {
            if (this.g != -1) {
                return Math.min(this.j, ((((SystemClock.elapsedRealtime() * 1000) - this.g) * ((long) this.c)) / 1000000) + this.i);
            }
            int playState = this.a.getPlayState();
            if (playState == 1) {
                return 0L;
            }
            long playbackHeadPosition = 4294967295L & ((long) this.a.getPlaybackHeadPosition());
            if (this.b) {
                if (playState == 2 && playbackHeadPosition == 0) {
                    this.f = this.d;
                }
                playbackHeadPosition += this.f;
            }
            if (ea.a <= 26) {
                if (playbackHeadPosition == 0 && this.d > 0 && playState == 3) {
                    if (this.h == -1) {
                        this.h = SystemClock.elapsedRealtime();
                    }
                    return this.d;
                }
                this.h = -1L;
            }
            if (this.d > playbackHeadPosition) {
                this.e++;
            }
            this.d = playbackHeadPosition;
            return playbackHeadPosition + (this.e << 32);
        }

        public long c() {
            return (b() * 1000000) / ((long) this.c);
        }

        public boolean d() {
            return false;
        }

        public long e() {
            throw new UnsupportedOperationException();
        }

        public long f() {
            throw new UnsupportedOperationException();
        }

        public void a(PlaybackParams playbackParams) {
            throw new UnsupportedOperationException();
        }

        public float g() {
            return 1.0f;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    public static final class d extends Exception {
        public final int a;

        public d(int i, int i2, int i3, int i4) {
            super(new StringBuilder(82).append("AudioTrack init failed: ").append(i).append(", Config(").append(i2).append(", ").append(i3).append(", ").append(i4).append(")").toString());
            this.a = i;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    public static final class e extends RuntimeException {
        public e(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    public static final class f extends Exception {
        public final int a;

        public f(int i) {
            super(new StringBuilder(36).append("AudioTrack write failed: ").append(i).toString());
            this.a = i;
        }
    }

    public aa() {
        this(null, 3);
    }

    /* JADX INFO: compiled from: IMASDK */
    @TargetApi(19)
    private static class b extends a {
        private final AudioTimestamp b;
        private long c;
        private long d;
        private long e;

        public b() {
            super();
            this.b = new AudioTimestamp();
        }

        @Override // com.google.obf.aa.a
        public void a(AudioTrack audioTrack, boolean z) {
            super.a(audioTrack, z);
            this.c = 0L;
            this.d = 0L;
            this.e = 0L;
        }

        @Override // com.google.obf.aa.a
        public boolean d() {
            boolean timestamp = this.a.getTimestamp(this.b);
            if (timestamp) {
                long j = this.b.framePosition;
                if (this.d > j) {
                    this.c++;
                }
                this.d = j;
                this.e = j + (this.c << 32);
            }
            return timestamp;
        }

        @Override // com.google.obf.aa.a
        public long e() {
            return this.b.nanoTime;
        }

        @Override // com.google.obf.aa.a
        public long f() {
            return this.e;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    @TargetApi(23)
    private static class c extends b {
        private PlaybackParams b;
        private float c = 1.0f;

        @Override // com.google.obf.aa.b, com.google.obf.aa.a
        public void a(AudioTrack audioTrack, boolean z) {
            super.a(audioTrack, z);
            h();
        }

        @Override // com.google.obf.aa.a
        public void a(PlaybackParams playbackParams) {
            if (playbackParams == null) {
                playbackParams = new PlaybackParams();
            }
            PlaybackParams playbackParamsAllowDefaults = playbackParams.allowDefaults();
            this.b = playbackParamsAllowDefaults;
            this.c = playbackParamsAllowDefaults.getSpeed();
            h();
        }

        @Override // com.google.obf.aa.a
        public float g() {
            return this.c;
        }

        private void h() {
            if (this.a != null && this.b != null) {
                this.a.setPlaybackParams(this.b);
            }
        }
    }

    public aa(z zVar, int i) {
        this.c = zVar;
        this.d = new ConditionVariable(true);
        if (ea.a >= 18) {
            try {
                this.x = AudioTrack.class.getMethod("getLatency", (Class[]) null);
            } catch (NoSuchMethodException e2) {
            }
        }
        if (ea.a >= 23) {
            this.f = new c();
        } else if (ea.a >= 19) {
            this.f = new b();
        } else {
            this.f = new a();
        }
        this.e = new long[10];
        this.k = i;
        this.F = 1.0f;
        this.B = 0;
    }

    public boolean a(String str) {
        return this.c != null && this.c.a(b(str));
    }

    public boolean a() {
        return this.h != null;
    }

    public long a(boolean z) {
        long jC;
        if (!n()) {
            return Long.MIN_VALUE;
        }
        if (this.h.getPlayState() == 3) {
            o();
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (this.v) {
            return b(c((long) ((jNanoTime - (this.f.e() / 1000)) * this.f.g())) + this.f.f()) + this.C;
        }
        if (this.s == 0) {
            jC = this.f.c() + this.C;
        } else {
            jC = jNanoTime + this.t + this.C;
        }
        if (!z) {
            return jC - this.E;
        }
        return jC;
    }

    public void a(String str, int i, int i2, int i3) {
        a(str, i, i2, i3, 0);
    }

    public void a(String str, int i, int i2, int i3, int i4) {
        int i5;
        switch (i) {
            case 1:
                i5 = 4;
                break;
            case 2:
                i5 = 12;
                break;
            case 3:
                i5 = 28;
                break;
            case 4:
                i5 = AppLovinErrorCodes.NO_FILL;
                break;
            case 5:
                i5 = 220;
                break;
            case 6:
                i5 = 252;
                break;
            case 7:
                i5 = 1276;
                break;
            case 8:
                i5 = com.google.obf.b.a;
                break;
            default:
                throw new IllegalArgumentException(new StringBuilder(38).append("Unsupported channel count: ").append(i).toString());
        }
        if (ea.a <= 23 && "foster".equals(ea.b) && "NVIDIA".equals(ea.c)) {
            switch (i) {
                case 3:
                case 5:
                    i5 = 252;
                    break;
                case 7:
                    i5 = com.google.obf.b.a;
                    break;
            }
        }
        boolean z = !MimeTypes.AUDIO_RAW.equals(str);
        if (ea.a <= 25 && "fugu".equals(ea.b) && z && i == 1) {
            i5 = 12;
        }
        if (z) {
            i3 = b(str);
        } else if (i3 != 3 && i3 != 2 && i3 != Integer.MIN_VALUE && i3 != 1073741824) {
            throw new IllegalArgumentException(new StringBuilder(37).append("Unsupported PCM encoding: ").append(i3).toString());
        }
        if (!a() || this.l != i3 || this.i != i2 || this.j != i5) {
            j();
            this.l = i3;
            this.n = z;
            this.i = i2;
            this.j = i5;
            if (!z) {
                i3 = 2;
            }
            this.m = i3;
            this.o = i * 2;
            if (i4 != 0) {
                this.p = i4;
            } else if (z) {
                if (this.m == 5 || this.m == 6) {
                    this.p = CacheDataSink.DEFAULT_BUFFER_SIZE;
                } else {
                    this.p = 49152;
                }
            } else {
                int minBufferSize = AudioTrack.getMinBufferSize(i2, i5, this.m);
                dl.b(minBufferSize != -2);
                int i6 = minBufferSize * 4;
                int iC = ((int) c(250000L)) * this.o;
                int iMax = (int) Math.max(minBufferSize, c(750000L) * ((long) this.o));
                if (i6 >= iC) {
                    iC = i6 > iMax ? iMax : i6;
                }
                this.p = iC;
            }
            this.q = z ? -1L : b(a(this.p));
        }
    }

    public int b() throws d {
        return a(0);
    }

    public int a(int i) throws d {
        this.d.block();
        if (i == 0) {
            this.h = new AudioTrack(this.k, this.i, this.j, this.m, this.p, 1);
        } else {
            this.h = new AudioTrack(this.k, this.i, this.j, this.m, this.p, 1, i);
        }
        p();
        int audioSessionId = this.h.getAudioSessionId();
        if (a && ea.a < 21) {
            if (this.g != null && audioSessionId != this.g.getAudioSessionId()) {
                m();
            }
            if (this.g == null) {
                this.g = new AudioTrack(this.k, GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND, 4, 2, 2, 0, audioSessionId);
            }
        }
        this.f.a(this.h, s());
        l();
        return audioSessionId;
    }

    public int c() {
        return this.p;
    }

    public long d() {
        return this.q;
    }

    public void e() {
        if (a()) {
            this.D = System.nanoTime() / 1000;
            this.h.play();
        }
    }

    public void f() {
        if (this.B == 1) {
            this.B = 2;
        }
    }

    public int a(ByteBuffer byteBuffer, int i, int i2, long j) throws f {
        int i3;
        if (s()) {
            if (this.h.getPlayState() == 2) {
                return 0;
            }
            if (this.h.getPlayState() == 1 && this.f.b() != 0) {
                return 0;
            }
        }
        if (this.I != 0) {
            i3 = 0;
        } else {
            if (i2 == 0) {
                return 2;
            }
            this.K = this.m != this.l;
            if (this.K) {
                dl.b(this.m == 2);
                this.J = a(byteBuffer, i, i2, this.l, this.J);
                byteBuffer = this.J;
                i = this.J.position();
                i2 = this.J.limit();
            }
            this.I = i2;
            byteBuffer.position(i);
            if (this.n && this.A == 0) {
                this.A = a(this.m, byteBuffer);
            }
            if (this.B == 0) {
                this.C = Math.max(0L, j);
                this.B = 1;
                i3 = 0;
            } else {
                long jB = this.C + b(q());
                if (this.B == 1 && Math.abs(jB - j) > 200000) {
                    Log.e("AudioTrack", new StringBuilder(80).append("Discontinuity detected [expected ").append(jB).append(", got ").append(j).append(Constants.RequestParameters.RIGHT_BRACKETS).toString());
                    this.B = 2;
                }
                if (this.B != 2) {
                    i3 = 0;
                } else {
                    this.C += j - jB;
                    this.B = 1;
                    i3 = 1;
                }
            }
            if (ea.a < 21) {
                if (this.G == null || this.G.length < i2) {
                    this.G = new byte[i2];
                }
                byteBuffer.get(this.G, 0, i2);
                this.H = 0;
            }
        }
        int iA = 0;
        if (ea.a < 21) {
            int iB = this.p - ((int) (this.y - (this.f.b() * ((long) this.o))));
            if (iB > 0) {
                iA = this.h.write(this.G, this.H, Math.min(this.I, iB));
                if (iA >= 0) {
                    this.H += iA;
                }
            }
        } else {
            if (this.K) {
                byteBuffer = this.J;
            }
            iA = a(this.h, byteBuffer, this.I);
        }
        if (iA < 0) {
            throw new f(iA);
        }
        this.I -= iA;
        if (!this.n) {
            this.y += (long) iA;
        }
        if (this.I == 0) {
            if (this.n) {
                this.z += (long) this.A;
            }
            i3 |= 2;
        }
        if (this.f.b(q())) {
            Log.w("AudioTrack", "Resetting stalled audio track");
            j();
            return i3 | 2;
        }
        return i3;
    }

    public void g() {
        if (a()) {
            this.f.a(q());
        }
    }

    public boolean h() {
        return a() && (q() > this.f.b() || t());
    }

    public void a(PlaybackParams playbackParams) {
        this.f.a(playbackParams);
    }

    public boolean b(int i) {
        if (this.k == i) {
            return false;
        }
        this.k = i;
        j();
        return true;
    }

    public void a(float f2) {
        if (this.F != f2) {
            this.F = f2;
            l();
        }
    }

    private void l() {
        if (a()) {
            if (ea.a >= 21) {
                a(this.h, this.F);
            } else {
                b(this.h, this.F);
            }
        }
    }

    public void i() {
        if (a()) {
            r();
            this.f.a();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.obf.aa$1] */
    public void j() {
        if (a()) {
            this.y = 0L;
            this.z = 0L;
            this.A = 0;
            this.I = 0;
            this.B = 0;
            this.E = 0L;
            r();
            if (this.h.getPlayState() == 3) {
                this.h.pause();
            }
            final AudioTrack audioTrack = this.h;
            this.h = null;
            this.f.a(null, false);
            this.d.close();
            new Thread() { // from class: com.google.obf.aa.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                    } finally {
                        aa.this.d.open();
                    }
                }
            }.start();
        }
    }

    public void k() {
        j();
        m();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.obf.aa$2] */
    private void m() {
        if (this.g != null) {
            final AudioTrack audioTrack = this.g;
            this.g = null;
            new Thread(this) { // from class: com.google.obf.aa.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    audioTrack.release();
                }
            }.start();
        }
    }

    private boolean n() {
        return a() && this.B != 0;
    }

    private void o() {
        long jC = this.f.c();
        if (jC != 0) {
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - this.u >= 30000) {
                this.e[this.r] = jC - jNanoTime;
                this.r = (this.r + 1) % 10;
                if (this.s < 10) {
                    this.s++;
                }
                this.u = jNanoTime;
                this.t = 0L;
                for (int i = 0; i < this.s; i++) {
                    this.t += this.e[i] / ((long) this.s);
                }
            }
            if (!s() && jNanoTime - this.w >= 500000) {
                this.v = this.f.d();
                if (this.v) {
                    long jE = this.f.e() / 1000;
                    long jF = this.f.f();
                    if (jE < this.D) {
                        this.v = false;
                    } else if (Math.abs(jE - jNanoTime) > 5000000) {
                        String string = new StringBuilder(136).append("Spurious audio timestamp (system clock mismatch): ").append(jF).append(", ").append(jE).append(", ").append(jNanoTime).append(", ").append(jC).toString();
                        if (b) {
                            throw new e(string);
                        }
                        Log.w("AudioTrack", string);
                        this.v = false;
                    } else if (Math.abs(b(jF) - jC) > 5000000) {
                        String string2 = new StringBuilder(TsExtractor.TS_STREAM_TYPE_DTS).append("Spurious audio timestamp (frame position mismatch): ").append(jF).append(", ").append(jE).append(", ").append(jNanoTime).append(", ").append(jC).toString();
                        if (b) {
                            throw new e(string2);
                        }
                        Log.w("AudioTrack", string2);
                        this.v = false;
                    }
                }
                if (this.x != null && !this.n) {
                    try {
                        this.E = (((long) ((Integer) this.x.invoke(this.h, (Object[]) null)).intValue()) * 1000) - this.q;
                        this.E = Math.max(this.E, 0L);
                        if (this.E > 5000000) {
                            Log.w("AudioTrack", new StringBuilder(61).append("Ignoring impossibly large audio latency: ").append(this.E).toString());
                            this.E = 0L;
                        }
                    } catch (Exception e2) {
                        this.x = null;
                    }
                }
                this.w = jNanoTime;
            }
        }
    }

    private void p() throws d {
        int state = this.h.getState();
        if (state == 1) {
            return;
        }
        try {
            this.h.release();
        } catch (Exception e2) {
        } finally {
            this.h = null;
        }
        throw new d(state, this.i, this.j, this.p);
    }

    private long a(long j) {
        return j / ((long) this.o);
    }

    private long b(long j) {
        return (1000000 * j) / ((long) this.i);
    }

    private long c(long j) {
        return (((long) this.i) * j) / 1000000;
    }

    private long q() {
        return this.n ? this.z : a(this.y);
    }

    private void r() {
        this.t = 0L;
        this.s = 0;
        this.r = 0;
        this.u = 0L;
        this.v = false;
        this.w = 0L;
    }

    private boolean s() {
        return ea.a < 23 && (this.m == 5 || this.m == 6);
    }

    private boolean t() {
        return s() && this.h.getPlayState() == 2 && this.h.getPlaybackHeadPosition() == 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static ByteBuffer a(ByteBuffer byteBuffer, int i, int i2, int i3, ByteBuffer byteBuffer2) {
        int i4;
        switch (i3) {
            case Integer.MIN_VALUE:
                i4 = (i2 / 3) * 2;
                break;
            case 3:
                i4 = i2 * 2;
                break;
            case 1073741824:
                i4 = i2 / 2;
                break;
            default:
                throw new IllegalStateException();
        }
        if (byteBuffer2 == null || byteBuffer2.capacity() < i4) {
            byteBuffer2 = ByteBuffer.allocateDirect(i4);
        }
        byteBuffer2.position(0);
        byteBuffer2.limit(i4);
        int i5 = i + i2;
        switch (i3) {
            case Integer.MIN_VALUE:
                while (i < i5) {
                    byteBuffer2.put(byteBuffer.get(i + 1));
                    byteBuffer2.put(byteBuffer.get(i + 2));
                    i += 3;
                }
                byteBuffer2.position(0);
                return byteBuffer2;
            case 3:
                while (i < i5) {
                    byteBuffer2.put((byte) 0);
                    byteBuffer2.put((byte) ((byteBuffer.get(i) & 255) - 128));
                    i++;
                }
                byteBuffer2.position(0);
                return byteBuffer2;
            case 1073741824:
                while (i < i5) {
                    byteBuffer2.put(byteBuffer.get(i + 2));
                    byteBuffer2.put(byteBuffer.get(i + 3));
                    i += 4;
                }
                byteBuffer2.position(0);
                return byteBuffer2;
            default:
                throw new IllegalStateException();
        }
    }

    private static int b(String str) {
        switch (str) {
            case "audio/ac3":
                return 5;
            case "audio/eac3":
                return 6;
            case "audio/vnd.dts":
                return 7;
            case "audio/vnd.dts.hd":
                return 8;
            default:
                return 0;
        }
    }

    private static int a(int i, ByteBuffer byteBuffer) {
        if (i == 7 || i == 8) {
            return dn.a(byteBuffer);
        }
        if (i == 5) {
            return dk.a();
        }
        if (i == 6) {
            return dk.a(byteBuffer);
        }
        throw new IllegalStateException(new StringBuilder(38).append("Unexpected audio encoding: ").append(i).toString());
    }

    @TargetApi(21)
    private static int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @TargetApi(21)
    private static void a(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }

    private static void b(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }
}
