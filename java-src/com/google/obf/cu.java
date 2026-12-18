package com.google.obf;

import android.util.Pair;
import android.util.SparseArray;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.FirebaseError;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class cu implements aj {
    private static final byte[] a = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] b = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final UUID c = new UUID(72057594037932032L, -9223371306706625679L);
    private long A;
    private boolean B;
    private long C;
    private long D;
    private long E;
    private dr F;
    private dr G;
    private boolean H;
    private int I;
    private long J;
    private long K;
    private int L;
    private int M;
    private int[] N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private byte W;
    private int X;
    private int Y;
    private int Z;
    private boolean aa;
    private boolean ab;
    private al ac;
    private final cq d;
    private final ct e;
    private final SparseArray<b> f;
    private final boolean g;
    private final dw h;
    private final dw i;
    private final dw j;
    private final dw k;
    private final dw l;
    private final dw m;
    private final dw n;
    private final dw o;
    private final dw p;
    private ByteBuffer q;
    private long r;
    private long s;
    private long t;
    private long u;
    private long v;
    private b w;
    private boolean x;
    private boolean y;
    private int z;

    /* JADX INFO: compiled from: IMASDK */
    private final class a implements cr {
        private a() {
        }

        @Override // com.google.obf.cr
        public int a(int i) {
            return cu.this.a(i);
        }

        @Override // com.google.obf.cr
        public boolean b(int i) {
            return cu.this.b(i);
        }

        @Override // com.google.obf.cr
        public void a(int i, long j, long j2) throws s {
            cu.this.a(i, j, j2);
        }

        @Override // com.google.obf.cr
        public void c(int i) throws s {
            cu.this.c(i);
        }

        @Override // com.google.obf.cr
        public void a(int i, long j) throws s {
            cu.this.a(i, j);
        }

        @Override // com.google.obf.cr
        public void a(int i, double d) throws s {
            cu.this.a(i, d);
        }

        @Override // com.google.obf.cr
        public void a(int i, String str) throws s {
            cu.this.a(i, str);
        }

        @Override // com.google.obf.cr
        public void a(int i, int i2, ak akVar) throws InterruptedException, IOException {
            cu.this.a(i, i2, akVar);
        }
    }

    public cu() {
        this(new cp(), 0);
    }

    cu(cq cqVar, int i) {
        this.r = -1L;
        this.s = -1L;
        this.t = -1L;
        this.u = -1L;
        this.v = -1L;
        this.C = -1L;
        this.D = -1L;
        this.E = -1L;
        this.d = cqVar;
        this.d.a(new a());
        this.g = (i & 1) == 0;
        this.e = new ct();
        this.f = new SparseArray<>();
        this.j = new dw(4);
        this.k = new dw(ByteBuffer.allocate(4).putInt(-1).array());
        this.l = new dw(4);
        this.h = new dw(du.a);
        this.i = new dw(4);
        this.m = new dw();
        this.n = new dw();
        this.o = new dw(8);
        this.p = new dw();
    }

    @Override // com.google.obf.aj
    public boolean a(ak akVar) throws InterruptedException, IOException {
        return new cs().a(akVar);
    }

    @Override // com.google.obf.aj
    public void a(al alVar) {
        this.ac = alVar;
    }

    /* JADX INFO: compiled from: IMASDK */
    private static final class b {
        public float A;
        public float B;
        public float C;
        public float D;
        public float E;
        public int F;
        public int G;
        public int H;
        public long I;
        public long J;
        public ar K;
        public int L;
        private String M;
        public String a;
        public int b;
        public int c;
        public int d;
        public boolean e;
        public byte[] f;
        public byte[] g;
        public byte[] h;
        public int i;
        public int j;
        public int k;
        public int l;
        public int m;
        public byte[] n;
        public int o;
        public boolean p;
        public int q;
        public int r;
        public int s;
        public int t;
        public int u;
        public float v;
        public float w;
        public float x;
        public float y;
        public float z;

        private b() {
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = 0;
            this.n = null;
            this.o = -1;
            this.p = false;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = 1000;
            this.u = 200;
            this.v = -1.0f;
            this.w = -1.0f;
            this.x = -1.0f;
            this.y = -1.0f;
            this.z = -1.0f;
            this.A = -1.0f;
            this.B = -1.0f;
            this.C = -1.0f;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 1;
            this.G = -1;
            this.H = 8000;
            this.I = 0L;
            this.J = 0L;
            this.M = "eng";
        }

        /* JADX WARN: Code duplicated, block: B:123:0x02fe  */
        /* JADX WARN: Code duplicated, block: B:125:0x0304  */
        /* JADX WARN: Code duplicated, block: B:127:0x030a  */
        /* JADX WARN: Code duplicated, block: B:129:0x0311  */
        /* JADX WARN: Code duplicated, block: B:132:0x0320  */
        /* JADX WARN: Code duplicated, block: B:136:0x0331  */
        /* JADX WARN: Code duplicated, block: B:141:0x0355  */
        /* JADX WARN: Code duplicated, block: B:143:0x0388  */
        /* JADX WARN: Code duplicated, block: B:144:0x038d  */
        /* JADX WARN: Code duplicated, block: B:145:0x0392  */
        /* JADX WARN: Code duplicated, block: B:147:0x039a  */
        /* JADX WARN: Code duplicated, block: B:148:0x03ab  */
        /* JADX WARN: Code duplicated, block: B:150:0x03b3  */
        /* JADX WARN: Code duplicated, block: B:85:0x013d  */
        public void a(al alVar, int i, long j) throws s {
            String str;
            List<byte[]> listSingletonList;
            q qVarA;
            float f;
            d dVar;
            int i2;
            int i3;
            int i4 = -1;
            int iA = -1;
            switch (this.a) {
                case "V_VP8":
                    str = MimeTypes.VIDEO_VP8;
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else if (ds.b(str)) {
                        if (this.m == 0) {
                            if (this.k == -1) {
                                i2 = this.i;
                            } else {
                                i2 = this.k;
                            }
                            this.k = i2;
                            if (this.l == -1) {
                                i3 = this.j;
                            } else {
                                i3 = this.l;
                            }
                            this.l = i3;
                        }
                        f = -1.0f;
                        if (this.k != -1 && this.l != -1) {
                            f = (this.j * this.k) / (this.i * this.l);
                        }
                        dVar = null;
                        if (this.p) {
                            dVar = new d(this.q, this.s, this.r, a());
                        }
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                    } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                    } else if (!MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                    } else {
                        throw new s("Unexpected MIME type.");
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "V_VP9":
                    str = MimeTypes.VIDEO_VP9;
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "V_MPEG2":
                    str = MimeTypes.VIDEO_MPEG2;
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "V_MPEG4/ISO/SP":
                case "V_MPEG4/ISO/ASP":
                case "V_MPEG4/ISO/AP":
                    str = MimeTypes.VIDEO_MP4V;
                    listSingletonList = this.h == null ? null : Collections.singletonList(this.h);
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "V_MPEG4/ISO/AVC":
                    Pair<List<byte[]>, Integer> pairB = b(new dw(this.h));
                    List<byte[]> list = (List) pairB.first;
                    this.L = ((Integer) pairB.second).intValue();
                    listSingletonList = list;
                    str = "video/avc";
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "V_MPEGH/ISO/HEVC":
                    Pair<List<byte[]>, Integer> pairC = c(new dw(this.h));
                    List<byte[]> list2 = (List) pairC.first;
                    this.L = ((Integer) pairC.second).intValue();
                    listSingletonList = list2;
                    str = MimeTypes.VIDEO_H265;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "V_MS/VFW/FOURCC":
                    str = MimeTypes.VIDEO_VC1;
                    listSingletonList = a(new dw(this.h));
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_VORBIS":
                    str = MimeTypes.AUDIO_VORBIS;
                    i4 = 8192;
                    listSingletonList = a(this.h);
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_OPUS":
                    str = MimeTypes.AUDIO_OPUS;
                    i4 = 5760;
                    ArrayList arrayList = new ArrayList(3);
                    arrayList.add(this.h);
                    arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.I).array());
                    arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.J).array());
                    listSingletonList = arrayList;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_AAC":
                    str = "audio/mp4a-latm";
                    listSingletonList = Collections.singletonList(this.h);
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_MPEG/L3":
                    str = MimeTypes.AUDIO_MPEG;
                    i4 = 4096;
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_AC3":
                    str = "audio/ac3";
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_EAC3":
                    str = "audio/eac3";
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_TRUEHD":
                    str = MimeTypes.AUDIO_TRUEHD;
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_DTS":
                case "A_DTS/EXPRESS":
                    str = MimeTypes.AUDIO_DTS;
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_DTS/LOSSLESS":
                    str = MimeTypes.AUDIO_DTS_HD;
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_FLAC":
                    str = "audio/x-flac";
                    listSingletonList = Collections.singletonList(this.h);
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_MS/ACM":
                    str = MimeTypes.AUDIO_RAW;
                    if (!d(new dw(this.h))) {
                        throw new s("Non-PCM MS/ACM is unsupported");
                    }
                    iA = ea.a(this.G);
                    if (iA == 0) {
                        throw new s(new StringBuilder(38).append("Unsupported PCM bit depth: ").append(this.G).toString());
                    }
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "A_PCM/INT/LIT":
                    str = MimeTypes.AUDIO_RAW;
                    iA = ea.a(this.G);
                    if (iA == 0) {
                        throw new s(new StringBuilder(38).append("Unsupported PCM bit depth: ").append(this.G).toString());
                    }
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "S_TEXT/UTF8":
                    str = MimeTypes.APPLICATION_SUBRIP;
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "S_VOBSUB":
                    str = MimeTypes.APPLICATION_VOBSUB;
                    listSingletonList = Collections.singletonList(this.h);
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                case "S_HDMV/PGS":
                    str = MimeTypes.APPLICATION_PGS;
                    listSingletonList = null;
                    if (ds.a(str)) {
                        qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.F, this.H, listSingletonList, this.M, iA);
                    } else {
                        if (ds.b(str)) {
                            if (this.m == 0) {
                                if (this.k == -1) {
                                    i2 = this.i;
                                } else {
                                    i2 = this.k;
                                }
                                this.k = i2;
                                if (this.l == -1) {
                                    i3 = this.j;
                                } else {
                                    i3 = this.l;
                                }
                                this.l = i3;
                            }
                            f = -1.0f;
                            if (this.k != -1) {
                                f = (this.j * this.k) / (this.i * this.l);
                            }
                            dVar = null;
                            if (this.p) {
                                dVar = new d(this.q, this.s, this.r, a());
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, i4, j, this.i, this.j, listSingletonList, -1, f, this.n, this.o, dVar);
                        } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                            qVarA = q.a(Integer.toString(i), str, -1, j, this.M);
                        } else {
                            if (!MimeTypes.APPLICATION_VOBSUB.equals(str)) {
                            }
                            qVarA = q.a(Integer.toString(i), str, -1, j, listSingletonList, this.M);
                        }
                        break;
                    }
                    this.K = alVar.d(this.b);
                    this.K.a(qVarA);
                    return;
                default:
                    throw new s("Unrecognized codec identifier.");
            }
        }

        private byte[] a() {
            if (this.v == -1.0f || this.w == -1.0f || this.x == -1.0f || this.y == -1.0f || this.z == -1.0f || this.A == -1.0f || this.B == -1.0f || this.C == -1.0f || this.D == -1.0f || this.E == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.put((byte) 0);
            byteBufferWrap.putShort((short) ((this.v * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.w * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.x * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.y * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.z * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.A * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.B * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) ((this.C * 50000.0f) + 0.5f));
            byteBufferWrap.putShort((short) (this.D + 0.5f));
            byteBufferWrap.putShort((short) (this.E + 0.5f));
            byteBufferWrap.putShort((short) this.t);
            byteBufferWrap.putShort((short) this.u);
            return bArr;
        }

        private static List<byte[]> a(dw dwVar) throws s {
            try {
                dwVar.d(16);
                long jL = dwVar.l();
                if (jL != 826496599) {
                    throw new s(new StringBuilder(57).append("Unsupported FourCC compression type: ").append(jL).toString());
                }
                byte[] bArr = dwVar.a;
                for (int iD = dwVar.d() + 20; iD < bArr.length - 4; iD++) {
                    if (bArr[iD] == 0 && bArr[iD + 1] == 0 && bArr[iD + 2] == 1 && bArr[iD + 3] == 15) {
                        return Collections.singletonList(Arrays.copyOfRange(bArr, iD, bArr.length));
                    }
                }
                throw new s("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new s("Error parsing FourCC VC1 codec private");
            }
        }

        private static Pair<List<byte[]>, Integer> b(dw dwVar) throws s {
            try {
                dwVar.c(4);
                int iF = (dwVar.f() & 3) + 1;
                if (iF == 3) {
                    throw new s();
                }
                ArrayList arrayList = new ArrayList();
                int iF2 = dwVar.f() & 31;
                for (int i = 0; i < iF2; i++) {
                    arrayList.add(du.a(dwVar));
                }
                int iF3 = dwVar.f();
                for (int i2 = 0; i2 < iF3; i2++) {
                    arrayList.add(du.a(dwVar));
                }
                return Pair.create(arrayList, Integer.valueOf(iF));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new s("Error parsing AVC codec private");
            }
        }

        private static Pair<List<byte[]>, Integer> c(dw dwVar) throws s {
            try {
                dwVar.c(21);
                int iF = dwVar.f() & 3;
                int iF2 = dwVar.f();
                int iD = dwVar.d();
                int i = 0;
                int i2 = 0;
                while (i < iF2) {
                    dwVar.d(1);
                    int iG = dwVar.g();
                    int i3 = i2;
                    for (int i4 = 0; i4 < iG; i4++) {
                        int iG2 = dwVar.g();
                        i3 += iG2 + 4;
                        dwVar.d(iG2);
                    }
                    i++;
                    i2 = i3;
                }
                dwVar.c(iD);
                byte[] bArr = new byte[i2];
                int i5 = 0;
                for (int i6 = 0; i6 < iF2; i6++) {
                    dwVar.d(1);
                    int iG3 = dwVar.g();
                    for (int i7 = 0; i7 < iG3; i7++) {
                        int iG4 = dwVar.g();
                        System.arraycopy(du.a, 0, bArr, i5, du.a.length);
                        int length = i5 + du.a.length;
                        System.arraycopy(dwVar.a, dwVar.d(), bArr, length, iG4);
                        i5 = length + iG4;
                        dwVar.d(iG4);
                    }
                }
                return Pair.create(i2 == 0 ? null : Collections.singletonList(bArr), Integer.valueOf(iF + 1));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new s("Error parsing HEVC codec private");
            }
        }

        private static List<byte[]> a(byte[] bArr) throws s {
            int i = 0;
            try {
                if (bArr[0] != 2) {
                    throw new s("Error parsing vorbis codec private");
                }
                int i2 = 0;
                int i3 = 1;
                while (bArr[i3] == -1) {
                    i3++;
                    i2 += 255;
                }
                int i4 = i3 + 1;
                int i5 = i2 + bArr[i3];
                while (bArr[i4] == -1) {
                    i += 255;
                    i4++;
                }
                int i6 = i4 + 1;
                int i7 = i + bArr[i4];
                if (bArr[i6] != 1) {
                    throw new s("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i5];
                System.arraycopy(bArr, i6, bArr2, 0, i5);
                int i8 = i5 + i6;
                if (bArr[i8] != 3) {
                    throw new s("Error parsing vorbis codec private");
                }
                int i9 = i7 + i8;
                if (bArr[i9] != 5) {
                    throw new s("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i9];
                System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new s("Error parsing vorbis codec private");
            }
        }

        private static boolean d(dw dwVar) throws s {
            try {
                int iH = dwVar.h();
                if (iH == 1) {
                    return true;
                }
                if (iH != 65534) {
                    return false;
                }
                dwVar.c(24);
                return dwVar.o() == cu.c.getMostSignificantBits() && dwVar.o() == cu.c.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new s("Error parsing MS/ACM codec private");
            }
        }
    }

    @Override // com.google.obf.aj
    public void b() {
        this.E = -1L;
        this.I = 0;
        this.d.a();
        this.e.a();
        d();
    }

    @Override // com.google.obf.aj
    public void c() {
    }

    @Override // com.google.obf.aj
    public int a(ak akVar, ao aoVar) throws InterruptedException, IOException {
        this.aa = false;
        boolean zA = true;
        while (zA && !this.aa) {
            zA = this.d.a(akVar);
            if (zA && a(aoVar, akVar.c())) {
                return 1;
            }
        }
        return !zA ? -1 : 0;
    }

    int a(int i) {
        switch (i) {
            case 131:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 241:
            case 251:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 22186:
            case 22203:
            case 25188:
            case 2352003:
            case 2807729:
                return 2;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case FirebaseError.ERROR_WEAK_PASSWORD /* 17026 */:
            case 2274716:
                return 3;
            case GridNativeAdView.MIN_CELL_SIZE_IN_DP /* 160 */:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
                return 5;
            default:
                return 0;
        }
    }

    boolean b(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    void a(int i, long j, long j2) throws s {
        switch (i) {
            case GridNativeAdView.MIN_CELL_SIZE_IN_DP /* 160 */:
                this.ab = false;
                return;
            case 174:
                this.w = new b();
                return;
            case 187:
                this.H = false;
                return;
            case 19899:
                this.z = -1;
                this.A = -1L;
                return;
            case 20533:
                this.w.e = true;
                return;
            case 21968:
                this.w.p = true;
                return;
            case 25152:
            default:
                return;
            case 408125543:
                if (this.r != -1 && this.r != j) {
                    throw new s("Multiple Segment elements not supported");
                }
                this.r = j;
                this.s = j2;
                return;
            case 475249515:
                this.F = new dr();
                this.G = new dr();
                return;
            case 524531317:
                if (!this.y) {
                    if (this.g && this.C != -1) {
                        this.B = true;
                        return;
                    } else {
                        this.ac.a(aq.f);
                        this.y = true;
                        return;
                    }
                }
                return;
        }
    }

    void c(int i) throws s {
        switch (i) {
            case GridNativeAdView.MIN_CELL_SIZE_IN_DP /* 160 */:
                if (this.I == 2) {
                    if (!this.ab) {
                        this.Q |= 1;
                    }
                    a(this.f.get(this.O), this.J);
                    this.I = 0;
                    return;
                }
                return;
            case 174:
                if (a(this.w.a)) {
                    this.w.a(this.ac, this.w.b, this.v);
                    this.f.put(this.w.b, this.w);
                }
                this.w = null;
                return;
            case 19899:
                if (this.z == -1 || this.A == -1) {
                    throw new s("Mandatory element SeekID or SeekPosition not found");
                }
                if (this.z == 475249515) {
                    this.C = this.A;
                    return;
                }
                return;
            case 25152:
                if (this.w.e) {
                    if (this.w.g == null) {
                        throw new s("Encrypted Track found but ContentEncKeyID was not found");
                    }
                    if (!this.x) {
                        this.ac.a(new ab.c(new ab.b(MimeTypes.VIDEO_WEBM, this.w.g)));
                        this.x = true;
                        return;
                    }
                    return;
                }
                return;
            case 28032:
                if (this.w.e && this.w.f != null) {
                    throw new s("Combining encryption and compression is not supported");
                }
                return;
            case 357149030:
                if (this.t == -1) {
                    this.t = 1000000L;
                }
                if (this.u != -1) {
                    this.v = a(this.u);
                    return;
                }
                return;
            case 374648427:
                if (this.f.size() == 0) {
                    throw new s("No valid tracks were found");
                }
                this.ac.f();
                return;
            case 475249515:
                if (!this.y) {
                    this.ac.a(e());
                    this.y = true;
                    return;
                }
                return;
            default:
                return;
        }
    }

    void a(int i, long j) throws s {
        switch (i) {
            case 131:
                this.w.c = (int) j;
                return;
            case 155:
                this.K = a(j);
                return;
            case 159:
                this.w.F = (int) j;
                return;
            case 176:
                this.w.i = (int) j;
                return;
            case 179:
                this.F.a(a(j));
                return;
            case 186:
                this.w.j = (int) j;
                return;
            case 215:
                this.w.b = (int) j;
                return;
            case 231:
                this.E = a(j);
                return;
            case 241:
                if (!this.H) {
                    this.G.a(j);
                    this.H = true;
                    return;
                }
                return;
            case 251:
                this.ab = true;
                return;
            case 16980:
                if (j != 3) {
                    throw new s(new StringBuilder(50).append("ContentCompAlgo ").append(j).append(" not supported").toString());
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw new s(new StringBuilder(53).append("DocTypeReadVersion ").append(j).append(" not supported").toString());
                }
                return;
            case 17143:
                if (j != 1) {
                    throw new s(new StringBuilder(50).append("EBMLReadVersion ").append(j).append(" not supported").toString());
                }
                return;
            case 18401:
                if (j != 5) {
                    throw new s(new StringBuilder(49).append("ContentEncAlgo ").append(j).append(" not supported").toString());
                }
                return;
            case 18408:
                if (j != 1) {
                    throw new s(new StringBuilder(56).append("AESSettingsCipherMode ").append(j).append(" not supported").toString());
                }
                return;
            case 20529:
                if (j != 0) {
                    throw new s(new StringBuilder(55).append("ContentEncodingOrder ").append(j).append(" not supported").toString());
                }
                return;
            case 20530:
                if (j != 1) {
                    throw new s(new StringBuilder(55).append("ContentEncodingScope ").append(j).append(" not supported").toString());
                }
                return;
            case 21420:
                this.A = this.r + j;
                return;
            case 21432:
                switch ((int) j) {
                    case 0:
                        this.w.o = 0;
                        return;
                    case 1:
                        this.w.o = 2;
                        return;
                    case 3:
                        this.w.o = 1;
                        return;
                    case 15:
                        this.w.o = 3;
                        return;
                    default:
                        return;
                }
            case 21680:
                this.w.k = (int) j;
                return;
            case 21682:
                this.w.m = (int) j;
                return;
            case 21690:
                this.w.l = (int) j;
                return;
            case 21945:
                switch ((int) j) {
                    case 1:
                        this.w.s = 2;
                        return;
                    case 2:
                        this.w.s = 1;
                        return;
                    default:
                        return;
                }
            case 21946:
                switch ((int) j) {
                    case 1:
                    case 6:
                    case 7:
                        this.w.r = 3;
                        return;
                    case 16:
                        this.w.r = 6;
                        return;
                    case 18:
                        this.w.r = 7;
                        return;
                    default:
                        return;
                }
            case 21947:
                this.w.p = true;
                switch ((int) j) {
                    case 1:
                        this.w.q = 1;
                        return;
                    case 2:
                    case 3:
                    case 8:
                    default:
                        return;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        this.w.q = 2;
                        return;
                    case 9:
                        this.w.q = 6;
                        return;
                }
            case 21948:
                this.w.t = (int) j;
                return;
            case 21949:
                this.w.u = (int) j;
                return;
            case 22186:
                this.w.I = j;
                return;
            case 22203:
                this.w.J = j;
                return;
            case 25188:
                this.w.G = (int) j;
                return;
            case 2352003:
                this.w.d = (int) j;
                return;
            case 2807729:
                this.t = j;
                return;
            default:
                return;
        }
    }

    void a(int i, double d) {
        switch (i) {
            case 181:
                this.w.H = (int) d;
                break;
            case 17545:
                this.u = (long) d;
                break;
            case 21969:
                this.w.v = (float) d;
                break;
            case 21970:
                this.w.w = (float) d;
                break;
            case 21971:
                this.w.x = (float) d;
                break;
            case 21972:
                this.w.y = (float) d;
                break;
            case 21973:
                this.w.z = (float) d;
                break;
            case 21974:
                this.w.A = (float) d;
                break;
            case 21975:
                this.w.B = (float) d;
                break;
            case 21976:
                this.w.C = (float) d;
                break;
            case 21977:
                this.w.D = (float) d;
                break;
            case 21978:
                this.w.E = (float) d;
                break;
        }
    }

    void a(int i, String str) throws s {
        switch (i) {
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                this.w.a = str;
                return;
            case FirebaseError.ERROR_WEAK_PASSWORD /* 17026 */:
                if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw new s(new StringBuilder(String.valueOf(str).length() + 22).append("DocType ").append(str).append(" not supported").toString());
                }
                return;
            case 2274716:
                this.w.M = str;
                return;
            default:
                return;
        }
    }

    void a(int i, int i2, ak akVar) throws InterruptedException, IOException {
        int i3;
        switch (i) {
            case 161:
            case 163:
                if (this.I == 0) {
                    this.O = (int) this.e.a(akVar, false, true, 8);
                    this.P = this.e.b();
                    this.K = -1L;
                    this.I = 1;
                    this.j.a();
                }
                b bVar = this.f.get(this.O);
                if (bVar == null) {
                    akVar.b(i2 - this.P);
                    this.I = 0;
                    return;
                }
                if (this.I == 1) {
                    a(akVar, 3);
                    int i4 = (this.j.a[2] & 6) >> 1;
                    if (i4 == 0) {
                        this.M = 1;
                        this.N = a(this.N, 1);
                        this.N[0] = (i2 - this.P) - 3;
                    } else {
                        if (i != 163) {
                            throw new s("Lacing only supported in SimpleBlocks.");
                        }
                        a(akVar, 4);
                        this.M = (this.j.a[3] & 255) + 1;
                        this.N = a(this.N, this.M);
                        if (i4 == 2) {
                            Arrays.fill(this.N, 0, this.M, ((i2 - this.P) - 4) / this.M);
                        } else if (i4 == 1) {
                            int i5 = 0;
                            int i6 = 4;
                            for (int i7 = 0; i7 < this.M - 1; i7++) {
                                this.N[i7] = 0;
                                do {
                                    i6++;
                                    a(akVar, i6);
                                    i3 = this.j.a[i6 - 1] & 255;
                                    int[] iArr = this.N;
                                    iArr[i7] = iArr[i7] + i3;
                                } while (i3 == 255);
                                i5 += this.N[i7];
                            }
                            this.N[this.M - 1] = ((i2 - this.P) - i6) - i5;
                        } else if (i4 == 3) {
                            int i8 = 0;
                            int i9 = 4;
                            for (int i10 = 0; i10 < this.M - 1; i10++) {
                                this.N[i10] = 0;
                                i9++;
                                a(akVar, i9);
                                if (this.j.a[i9 - 1] == 0) {
                                    throw new s("No valid varint length mask found");
                                }
                                long j = 0;
                                int i11 = 0;
                                while (true) {
                                    int i12 = i11;
                                    if (i12 < 8) {
                                        int i13 = 1 << (7 - i12);
                                        if ((this.j.a[i9 - 1] & i13) != 0) {
                                            int i14 = i9 - 1;
                                            i9 += i12;
                                            a(akVar, i9);
                                            j = this.j.a[i14] & 255 & (i13 ^ (-1));
                                            for (int i15 = i14 + 1; i15 < i9; i15++) {
                                                j = (j << 8) | ((long) (this.j.a[i15] & 255));
                                            }
                                            if (i10 > 0) {
                                                j -= (1 << ((i12 * 7) + 6)) - 1;
                                            }
                                        } else {
                                            i11 = i12 + 1;
                                        }
                                    }
                                }
                                if (j < -2147483648L || j > 2147483647L) {
                                    throw new s("EBML lacing sample size out of range.");
                                }
                                int i16 = (int) j;
                                int[] iArr2 = this.N;
                                if (i10 != 0) {
                                    i16 += this.N[i10 - 1];
                                }
                                iArr2[i10] = i16;
                                i8 += this.N[i10];
                            }
                            this.N[this.M - 1] = ((i2 - this.P) - i9) - i8;
                        } else {
                            throw new s(new StringBuilder(36).append("Unexpected lacing value: ").append(i4).toString());
                        }
                    }
                    this.J = this.E + a((this.j.a[0] << 8) | (this.j.a[1] & 255));
                    this.Q = ((this.j.a[2] & 8) == 8 ? C.SAMPLE_FLAG_DECODE_ONLY : 0) | (bVar.c == 2 || (i == 163 && (this.j.a[2] & 128) == 128) ? 1 : 0);
                    this.I = 2;
                    this.L = 0;
                }
                if (i == 163) {
                    while (this.L < this.M) {
                        a(akVar, bVar, this.N[this.L]);
                        a(bVar, this.J + ((long) ((this.L * bVar.d) / 1000)));
                        this.L++;
                    }
                    this.I = 0;
                    return;
                }
                a(akVar, bVar, this.N[0]);
                return;
            case 16981:
                this.w.f = new byte[i2];
                akVar.b(this.w.f, 0, i2);
                return;
            case 18402:
                this.w.g = new byte[i2];
                akVar.b(this.w.g, 0, i2);
                return;
            case 21419:
                Arrays.fill(this.l.a, (byte) 0);
                akVar.b(this.l.a, 4 - i2, i2);
                this.l.c(0);
                this.z = (int) this.l.k();
                return;
            case 25506:
                this.w.h = new byte[i2];
                akVar.b(this.w.h, 0, i2);
                return;
            case 30322:
                this.w.n = new byte[i2];
                akVar.b(this.w.n, 0, i2);
                return;
            default:
                throw new s(new StringBuilder(26).append("Unexpected id: ").append(i).toString());
        }
    }

    private void a(b bVar, long j) {
        if ("S_TEXT/UTF8".equals(bVar.a)) {
            a(bVar);
        }
        bVar.K.a(j, this.Q, this.Z, 0, bVar.g);
        this.aa = true;
        d();
    }

    private void d() {
        this.R = 0;
        this.Z = 0;
        this.Y = 0;
        this.S = false;
        this.T = false;
        this.V = false;
        this.X = 0;
        this.W = (byte) 0;
        this.U = false;
        this.m.a();
    }

    private void a(ak akVar, int i) throws InterruptedException, IOException {
        if (this.j.c() < i) {
            if (this.j.e() < i) {
                this.j.a(Arrays.copyOf(this.j.a, Math.max(this.j.a.length * 2, i)), this.j.c());
            }
            akVar.b(this.j.a, this.j.c(), i - this.j.c());
            this.j.b(i);
        }
    }

    private void a(ak akVar, b bVar, int i) throws InterruptedException, IOException {
        if ("S_TEXT/UTF8".equals(bVar.a)) {
            int length = a.length + i;
            if (this.n.e() < length) {
                this.n.a = Arrays.copyOf(a, length + i);
            }
            akVar.b(this.n.a, a.length, i);
            this.n.c(0);
            this.n.b(length);
            return;
        }
        ar arVar = bVar.K;
        if (!this.S) {
            if (bVar.e) {
                this.Q &= -3;
                if (!this.T) {
                    akVar.b(this.j.a, 0, 1);
                    this.R++;
                    if ((this.j.a[0] & 128) == 128) {
                        throw new s("Extension bit is set in signal byte");
                    }
                    this.W = this.j.a[0];
                    this.T = true;
                }
                if ((this.W & 1) == 1) {
                    boolean z = (this.W & 2) == 2;
                    this.Q |= 2;
                    if (!this.U) {
                        akVar.b(this.o.a, 0, 8);
                        this.R += 8;
                        this.U = true;
                        this.j.a[0] = (byte) ((z ? 128 : 0) | 8);
                        this.j.c(0);
                        arVar.a(this.j, 1);
                        this.Z++;
                        this.o.c(0);
                        arVar.a(this.o, 8);
                        this.Z += 8;
                    }
                    if (z) {
                        if (!this.V) {
                            akVar.b(this.j.a, 0, 1);
                            this.R++;
                            this.j.c(0);
                            this.X = this.j.f();
                            this.V = true;
                        }
                        int i2 = this.X * 4;
                        if (this.j.c() < i2) {
                            this.j.a(new byte[i2], i2);
                        }
                        akVar.b(this.j.a, 0, i2);
                        this.R += i2;
                        this.j.c(0);
                        this.j.b(i2);
                        short s = (short) ((this.X / 2) + 1);
                        int i3 = (s * 6) + 2;
                        if (this.q == null || this.q.capacity() < i3) {
                            this.q = ByteBuffer.allocate(i3);
                        }
                        this.q.position(0);
                        this.q.putShort(s);
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < this.X) {
                            int iS = this.j.s();
                            if (i4 % 2 == 0) {
                                this.q.putShort((short) (iS - i5));
                            } else {
                                this.q.putInt(iS - i5);
                            }
                            i4++;
                            i5 = iS;
                        }
                        int i6 = (i - this.R) - i5;
                        if (this.X % 2 == 1) {
                            this.q.putInt(i6);
                        } else {
                            this.q.putShort((short) i6);
                            this.q.putInt(0);
                        }
                        this.p.a(this.q.array(), i3);
                        arVar.a(this.p, i3);
                        this.Z += i3;
                    }
                }
            } else if (bVar.f != null) {
                this.m.a(bVar.f, bVar.f.length);
            }
            this.S = true;
        }
        int iC = this.m.c() + i;
        if ("V_MPEG4/ISO/AVC".equals(bVar.a) || "V_MPEGH/ISO/HEVC".equals(bVar.a)) {
            byte[] bArr = this.i.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i7 = bVar.L;
            int i8 = 4 - bVar.L;
            while (this.R < iC) {
                if (this.Y == 0) {
                    a(akVar, bArr, i8, i7);
                    this.i.c(0);
                    this.Y = this.i.s();
                    this.h.c(0);
                    arVar.a(this.h, 4);
                    this.Z += 4;
                } else {
                    this.Y -= a(akVar, arVar, this.Y);
                }
            }
        } else {
            while (this.R < iC) {
                a(akVar, arVar, iC - this.R);
            }
        }
        if ("A_VORBIS".equals(bVar.a)) {
            this.k.c(0);
            arVar.a(this.k, 4);
            this.Z += 4;
        }
    }

    private void a(b bVar) {
        a(this.n.a, this.K);
        bVar.K.a(this.n, this.n.c());
        this.Z += this.n.c();
    }

    private static void a(byte[] bArr, long j) {
        byte[] bytes;
        if (j == -1) {
            bytes = b;
        } else {
            int i = (int) (j / 3600000000L);
            long j2 = j - (((long) i) * 3600000000L);
            int i2 = (int) (j2 / 60000000);
            long j3 = j2 - ((long) (60000000 * i2));
            int i3 = (int) (j3 / 1000000);
            bytes = String.format(Locale.US, "%02d:%02d:%02d,%03d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j3 - ((long) (1000000 * i3))) / 1000))).getBytes();
        }
        System.arraycopy(bytes, 0, bArr, 19, 12);
    }

    private void a(ak akVar, byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int iMin = Math.min(i2, this.m.b());
        akVar.b(bArr, i + iMin, i2 - iMin);
        if (iMin > 0) {
            this.m.a(bArr, i, iMin);
        }
        this.R += i2;
    }

    private int a(ak akVar, ar arVar, int i) throws InterruptedException, IOException {
        int iA;
        int iB = this.m.b();
        if (iB > 0) {
            iA = Math.min(i, iB);
            arVar.a(this.m, iA);
        } else {
            iA = arVar.a(akVar, i, false);
        }
        this.R += iA;
        this.Z += iA;
        return iA;
    }

    private aq e() {
        if (this.r == -1 || this.v == -1 || this.F == null || this.F.a() == 0 || this.G == null || this.G.a() != this.F.a()) {
            this.F = null;
            this.G = null;
            return aq.f;
        }
        int iA = this.F.a();
        int[] iArr = new int[iA];
        long[] jArr = new long[iA];
        long[] jArr2 = new long[iA];
        long[] jArr3 = new long[iA];
        for (int i = 0; i < iA; i++) {
            jArr3[i] = this.F.a(i);
            jArr[i] = this.r + this.G.a(i);
        }
        for (int i2 = 0; i2 < iA - 1; i2++) {
            iArr[i2] = (int) (jArr[i2 + 1] - jArr[i2]);
            jArr2[i2] = jArr3[i2 + 1] - jArr3[i2];
        }
        iArr[iA - 1] = (int) ((this.r + this.s) - jArr[iA - 1]);
        jArr2[iA - 1] = this.v - jArr3[iA - 1];
        this.F = null;
        this.G = null;
        return new af(iArr, jArr, jArr2, jArr3);
    }

    private boolean a(ao aoVar, long j) {
        if (this.B) {
            this.D = j;
            aoVar.a = this.C;
            this.B = false;
            return true;
        }
        if (!this.y || this.D == -1) {
            return false;
        }
        aoVar.a = this.D;
        this.D = -1L;
        return true;
    }

    private long a(long j) throws s {
        if (this.t == -1) {
            throw new s("Can't scale timecode prior to timecodeScale being set.");
        }
        return ea.a(j, this.t, 1000L);
    }

    private static boolean a(String str) {
        return "V_VP8".equals(str) || "V_VP9".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str);
    }

    private static int[] a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length < i ? new int[Math.max(iArr.length * 2, i)] : iArr;
    }
}
