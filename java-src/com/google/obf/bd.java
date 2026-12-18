package com.google.obf;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bd {
    private static final int a = ea.c(C.CENC_TYPE_cenc);

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a {
        public final List<byte[]> a;
        public final int b;
        public final float c;

        public a(List<byte[]> list, int i, float f) {
            this.a = list;
            this.b = i;
            this.c = f;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private interface c {
        int a();

        int b();

        boolean c();
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class d {
        public final bl[] a;
        public q b;
        public int c = -1;

        public d(int i) {
            this.a = new bl[i];
        }
    }

    public static bk a(bc.a aVar, bc.b bVar, long j, boolean z) {
        bc.a aVarE = aVar.e(bc.E);
        int iE = e(aVarE.d(bc.S).aP);
        if (iE != bk.b && iE != bk.a && iE != bk.c && iE != bk.d && iE != bk.e && iE != bk.f) {
            return null;
        }
        g gVarD = d(aVar.d(bc.O).aP);
        long j2 = j == -1 ? gVarD.b : j;
        long jC = c(bVar.aP);
        long jA = j2 == -1 ? -1L : ea.a(j2, 1000000L, jC);
        bc.a aVarE2 = aVarE.e(bc.F).e(bc.G);
        Pair<Long, String> pairF = f(aVarE.d(bc.R).aP);
        d dVarA = a(aVarE2.d(bc.T).aP, gVarD.a, jA, gVarD.c, (String) pairF.second, z);
        Pair<long[], long[]> pairA = a(aVar.e(bc.P));
        if (dVarA.b == null) {
            return null;
        }
        return new bk(gVarD.a, iE, ((Long) pairF.first).longValue(), jC, jA, dVarA.b, dVarA.a, dVarA.c, (long[]) pairA.first, (long[]) pairA.second);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class g {
        private final int a;
        private final long b;
        private final int c;

        public g(int i, long j, int i2) {
            this.a = i;
            this.b = j;
            this.c = i2;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    static final class e implements c {
        private final int a;
        private final int b;
        private final dw c;

        public e(bc.b bVar) {
            this.c = bVar.aP;
            this.c.c(12);
            this.a = this.c.s();
            this.b = this.c.s();
        }

        @Override // com.google.obf.bd.c
        public int a() {
            return this.b;
        }

        @Override // com.google.obf.bd.c
        public int b() {
            return this.a == 0 ? this.c.s() : this.a;
        }

        @Override // com.google.obf.bd.c
        public boolean c() {
            return this.a != 0;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    static final class f implements c {
        private final dw a;
        private final int b;
        private final int c;
        private int d;
        private int e;

        public f(bc.b bVar) {
            this.a = bVar.aP;
            this.a.c(12);
            this.c = this.a.s() & 255;
            this.b = this.a.s();
        }

        @Override // com.google.obf.bd.c
        public int a() {
            return this.b;
        }

        @Override // com.google.obf.bd.c
        public int b() {
            if (this.c == 8) {
                return this.a.f();
            }
            if (this.c == 16) {
                return this.a.g();
            }
            int i = this.d;
            this.d = i + 1;
            if (i % 2 == 0) {
                this.e = this.a.f();
                return (this.e & PsExtractor.VIDEO_STREAM_MASK) >> 4;
            }
            return this.e & 15;
        }

        @Override // com.google.obf.bd.c
        public boolean c() {
            return false;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class b {
        public final int a;
        public int b;
        public int c;
        public long d;
        private final boolean e;
        private final dw f;
        private final dw g;
        private int h;
        private int i;

        public b(dw dwVar, dw dwVar2, boolean z) {
            this.g = dwVar;
            this.f = dwVar2;
            this.e = z;
            dwVar2.c(12);
            this.a = dwVar2.s();
            dwVar.c(12);
            this.i = dwVar.s();
            dl.b(dwVar.m() == 1, "first_chunk must be 1");
            this.b = -1;
        }

        public boolean a() {
            int i = this.b + 1;
            this.b = i;
            if (i == this.a) {
                return false;
            }
            this.d = this.e ? this.f.u() : this.f.k();
            if (this.b == this.h) {
                this.c = this.g.s();
                this.g.d(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.s() - 1 : -1;
            }
            return true;
        }
    }

    public static bn a(bk bkVar, bc.a aVar) throws s {
        c fVar;
        long[] jArr;
        int[] iArr;
        int i;
        long[] jArr2;
        int[] iArr2;
        boolean z;
        int i2;
        int i3;
        int iM;
        int i4;
        int i5;
        bc.b bVarD = aVar.d(bc.aq);
        if (bVarD != null) {
            fVar = new e(bVarD);
        } else {
            bc.b bVarD2 = aVar.d(bc.ar);
            if (bVarD2 == null) {
                throw new s("Track has no sample table size information");
            }
            fVar = new f(bVarD2);
        }
        int iA = fVar.a();
        if (iA == 0) {
            return new bn(new long[0], new int[0], 0, new long[0], new int[0]);
        }
        boolean z2 = false;
        bc.b bVarD3 = aVar.d(bc.as);
        if (bVarD3 == null) {
            z2 = true;
            bVarD3 = aVar.d(bc.at);
        }
        dw dwVar = bVarD3.aP;
        dw dwVar2 = aVar.d(bc.ap).aP;
        dw dwVar3 = aVar.d(bc.am).aP;
        bc.b bVarD4 = aVar.d(bc.an);
        dw dwVar4 = bVarD4 != null ? bVarD4.aP : null;
        bc.b bVarD5 = aVar.d(bc.ao);
        dw dwVar5 = bVarD5 != null ? bVarD5.aP : null;
        b bVar = new b(dwVar2, dwVar, z2);
        dwVar3.c(12);
        int iS = dwVar3.s() - 1;
        int iS2 = dwVar3.s();
        int iS3 = dwVar3.s();
        int iS4 = 0;
        int iS5 = 0;
        int i6 = 0;
        if (dwVar5 != null) {
            dwVar5.c(12);
            iS5 = dwVar5.s();
        }
        int iS6 = -1;
        int iS7 = 0;
        if (dwVar4 != null) {
            dwVar4.c(12);
            iS7 = dwVar4.s();
            if (iS7 > 0) {
                iS6 = dwVar4.s() - 1;
            } else {
                dwVar4 = null;
            }
        }
        int i7 = 0;
        if (!(fVar.c() && MimeTypes.AUDIO_RAW.equals(bkVar.l.b) && iS == 0 && iS5 == 0 && iS7 == 0)) {
            long[] jArr3 = new long[iA];
            int[] iArr3 = new int[iA];
            long[] jArr4 = new long[iA];
            int[] iArr4 = new int[iA];
            long j = 0;
            long j2 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = iS7;
            int iS8 = iS6;
            while (i9 < iA) {
                while (i8 == 0) {
                    dl.b(bVar.a());
                    j2 = bVar.d;
                    i8 = bVar.c;
                }
                if (dwVar5 != null) {
                    iM = i6;
                    i4 = iS5;
                    while (iS4 == 0 && i4 > 0) {
                        iS4 = dwVar5.s();
                        iM = dwVar5.m();
                        i4--;
                    }
                    iS4--;
                } else {
                    iM = i6;
                    i4 = iS5;
                }
                jArr3[i9] = j2;
                iArr3[i9] = fVar.b();
                if (iArr3[i9] > i7) {
                    i7 = iArr3[i9];
                }
                jArr4[i9] = ((long) iM) + j;
                iArr4[i9] = dwVar4 == null ? 1 : 0;
                if (i9 == iS8) {
                    iArr4[i9] = 1;
                    int i11 = i10 - 1;
                    if (i11 > 0) {
                        i10 = i11;
                        iS8 = dwVar4.s() - 1;
                    } else {
                        i10 = i11;
                    }
                }
                j += (long) iS3;
                int i12 = iS2 - 1;
                if (i12 != 0 || iS <= 0) {
                    i5 = i12;
                } else {
                    int iS9 = dwVar3.s();
                    iS--;
                    iS3 = dwVar3.s();
                    i5 = iS9;
                }
                j2 += (long) iArr3[i9];
                i8--;
                i9++;
                i6 = iM;
                iS5 = i4;
                iS2 = i5;
            }
            dl.a(iS4 == 0);
            while (iS5 > 0) {
                dl.a(dwVar5.s() == 0);
                dwVar5.m();
                iS5--;
            }
            if (i10 != 0 || iS2 != 0 || i8 != 0 || iS != 0) {
                Log.w("AtomParsers", new StringBuilder(215).append("Inconsistent stbl box for track ").append(bkVar.g).append(": remainingSynchronizationSamples ").append(i10).append(", remainingSamplesAtTimestampDelta ").append(iS2).append(", remainingSamplesInChunk ").append(i8).append(", remainingTimestampDeltaChanges ").append(iS).toString());
            }
            iArr2 = iArr4;
            jArr2 = jArr4;
            i = i7;
            iArr = iArr3;
            jArr = jArr3;
        } else {
            long[] jArr5 = new long[bVar.a];
            int[] iArr5 = new int[bVar.a];
            while (bVar.a()) {
                jArr5[bVar.b] = bVar.d;
                iArr5[bVar.b] = bVar.c;
            }
            bf.a aVarA = bf.a(fVar.b(), jArr5, iArr5, iS3);
            jArr = aVarA.a;
            iArr = aVarA.b;
            i = aVarA.c;
            jArr2 = aVarA.d;
            iArr2 = aVarA.e;
        }
        if (bkVar.n == null) {
            ea.a(jArr2, 1000000L, bkVar.i);
            return new bn(jArr, iArr, i, jArr2, iArr2);
        }
        if (bkVar.n.length == 1 && bkVar.n[0] == 0) {
            for (int i13 = 0; i13 < jArr2.length; i13++) {
                jArr2[i13] = ea.a(jArr2[i13] - bkVar.o[0], 1000000L, bkVar.i);
            }
            return new bn(jArr, iArr, i, jArr2, iArr2);
        }
        int i14 = 0;
        int iB = 0;
        boolean z3 = false;
        int i15 = 0;
        while (true) {
            z = z3;
            int i16 = iB;
            i2 = i14;
            if (i15 >= bkVar.n.length) {
                break;
            }
            long j3 = bkVar.o[i15];
            if (j3 != -1) {
                long jA = ea.a(bkVar.n[i15], bkVar.i, bkVar.j);
                int iB2 = ea.b(jArr2, j3, true, true);
                iB = ea.b(jArr2, jA + j3, true, false);
                i14 = i2 + (iB - iB2);
                z3 = (i16 != iB2) | z;
            } else {
                z3 = z;
                iB = i16;
                i14 = i2;
            }
            i15++;
        }
        boolean z4 = z | (i2 != iA);
        long[] jArr6 = z4 ? new long[i2] : jArr;
        int[] iArr6 = z4 ? new int[i2] : iArr;
        if (z4) {
            i = 0;
        }
        int[] iArr7 = z4 ? new int[i2] : iArr2;
        long[] jArr7 = new long[i2];
        int i17 = 0;
        int i18 = 0;
        long j4 = 0;
        while (i17 < bkVar.n.length) {
            long j5 = bkVar.o[i17];
            long j6 = bkVar.n[i17];
            if (j5 != -1) {
                long jA2 = j5 + ea.a(j6, bkVar.i, bkVar.j);
                int iB3 = ea.b(jArr2, j5, true, true);
                int iB4 = ea.b(jArr2, jA2, true, false);
                if (z4) {
                    int i19 = iB4 - iB3;
                    System.arraycopy(jArr, iB3, jArr6, i18, i19);
                    System.arraycopy(iArr, iB3, iArr6, i18, i19);
                    System.arraycopy(iArr2, iB3, iArr7, i18, i19);
                }
                int i20 = i18;
                for (int i21 = iB3; i21 < iB4; i21++) {
                    jArr7[i20] = ea.a(jArr2[i21] - j5, 1000000L, bkVar.i) + ea.a(j4, 1000000L, bkVar.j);
                    if (z4 && iArr6[i20] > i) {
                        i = iArr[i21];
                    }
                    i20++;
                }
                i3 = i20;
            } else {
                i3 = i18;
            }
            i17++;
            i18 = i3;
            j4 = j6 + j4;
        }
        boolean z5 = false;
        for (int i22 = 0; i22 < iArr7.length && !z5; i22++) {
            z5 |= (iArr7[i22] & 1) != 0;
        }
        if (!z5) {
            throw new s("The edited sample sequence does not contain a sync sample.");
        }
        return new bn(jArr6, iArr6, i, jArr7, iArr7);
    }

    public static an a(bc.b bVar, boolean z) {
        if (z) {
            return null;
        }
        dw dwVar = bVar.aP;
        dwVar.c(8);
        while (dwVar.b() >= 8) {
            int iM = dwVar.m();
            if (dwVar.m() == bc.aA) {
                dwVar.c(dwVar.d() - 8);
                dwVar.b(dwVar.d() + iM);
                return a(dwVar);
            }
            dwVar.d(iM - 8);
        }
        return null;
    }

    private static an a(dw dwVar) {
        dwVar.d(12);
        dw dwVar2 = new dw();
        while (dwVar.b() >= 8) {
            int iM = dwVar.m() - 8;
            if (dwVar.m() == bc.aB) {
                dwVar2.a(dwVar.a, dwVar.d() + iM);
                dwVar2.c(dwVar.d());
                an anVarB = b(dwVar2);
                if (anVarB != null) {
                    return anVarB;
                }
            }
            dwVar.d(iM);
        }
        return null;
    }

    private static an b(dw dwVar) {
        while (dwVar.b() > 0) {
            int iD = dwVar.d() + dwVar.m();
            if (dwVar.m() == bc.aN) {
                String strE = null;
                String strE2 = null;
                String strE3 = null;
                while (dwVar.d() < iD) {
                    int iM = dwVar.m() - 12;
                    int iM2 = dwVar.m();
                    dwVar.d(4);
                    if (iM2 == bc.aC) {
                        strE3 = dwVar.e(iM);
                    } else if (iM2 == bc.aD) {
                        strE2 = dwVar.e(iM);
                    } else if (iM2 == bc.aE) {
                        dwVar.d(4);
                        strE = dwVar.e(iM - 4);
                    } else {
                        dwVar.d(iM);
                    }
                }
                if (strE2 != null && strE != null && "com.apple.iTunes".equals(strE3)) {
                    return an.a(strE2, strE);
                }
            } else {
                dwVar.c(iD);
            }
        }
        return null;
    }

    private static long c(dw dwVar) {
        dwVar.c(8);
        dwVar.d(bc.a(dwVar.m()) != 0 ? 16 : 8);
        return dwVar.k();
    }

    private static g d(dw dwVar) {
        long jK;
        int i;
        dwVar.c(8);
        int iA = bc.a(dwVar.m());
        dwVar.d(iA == 0 ? 8 : 16);
        int iM = dwVar.m();
        dwVar.d(4);
        boolean z = true;
        int iD = dwVar.d();
        int i2 = iA == 0 ? 4 : 8;
        for (int i3 = 0; i3 < i2; i3++) {
            if (dwVar.a[iD + i3] != -1) {
                z = false;
                break;
            }
        }
        if (z) {
            dwVar.d(i2);
            jK = -1;
        } else {
            jK = iA == 0 ? dwVar.k() : dwVar.u();
            if (jK == 0) {
                jK = -1;
            }
        }
        dwVar.d(16);
        int iM2 = dwVar.m();
        int iM3 = dwVar.m();
        dwVar.d(4);
        int iM4 = dwVar.m();
        int iM5 = dwVar.m();
        if (iM2 == 0 && iM3 == 65536 && iM4 == (-65536) && iM5 == 0) {
            i = 90;
        } else if (iM2 == 0 && iM3 == (-65536) && iM4 == 65536 && iM5 == 0) {
            i = 270;
        } else {
            i = (iM2 == (-65536) && iM3 == 0 && iM4 == 0 && iM5 == (-65536)) ? 180 : 0;
        }
        return new g(iM, jK, i);
    }

    private static int e(dw dwVar) {
        dwVar.c(16);
        return dwVar.m();
    }

    private static Pair<Long, String> f(dw dwVar) {
        dwVar.c(8);
        int iA = bc.a(dwVar.m());
        dwVar.d(iA == 0 ? 8 : 16);
        long jK = dwVar.k();
        dwVar.d(iA == 0 ? 4 : 8);
        int iG = dwVar.g();
        return Pair.create(Long.valueOf(jK), new StringBuilder(3).append((char) (((iG >> 10) & 31) + 96)).append((char) (((iG >> 5) & 31) + 96)).append((char) ((iG & 31) + 96)).toString());
    }

    private static d a(dw dwVar, int i, long j, int i2, String str, boolean z) {
        dwVar.c(12);
        int iM = dwVar.m();
        d dVar = new d(iM);
        for (int i3 = 0; i3 < iM; i3++) {
            int iD = dwVar.d();
            int iM2 = dwVar.m();
            dl.a(iM2 > 0, "childAtomSize should be positive");
            int iM3 = dwVar.m();
            if (iM3 == bc.b || iM3 == bc.c || iM3 == bc.Z || iM3 == bc.al || iM3 == bc.d || iM3 == bc.e || iM3 == bc.f || iM3 == bc.aJ || iM3 == bc.aK) {
                a(dwVar, iM3, iD, iM2, i, j, i2, dVar, i3);
            } else if (iM3 == bc.i || iM3 == bc.aa || iM3 == bc.n || iM3 == bc.p || iM3 == bc.r || iM3 == bc.u || iM3 == bc.s || iM3 == bc.t || iM3 == bc.ax || iM3 == bc.ay || iM3 == bc.l || iM3 == bc.m || iM3 == bc.j) {
                a(dwVar, iM3, iD, iM2, i, j, str, z, dVar, i3);
            } else if (iM3 == bc.aj) {
                dVar.b = q.a(Integer.toString(i), MimeTypes.APPLICATION_TTML, -1, j, str);
            } else if (iM3 == bc.au) {
                dVar.b = q.a(Integer.toString(i), MimeTypes.APPLICATION_TX3G, -1, j, str);
            } else if (iM3 == bc.av) {
                dVar.b = q.a(Integer.toString(i), "application/x-mp4vtt", -1, j, str);
            } else if (iM3 == bc.aw) {
                dVar.b = q.a(Integer.toString(i), MimeTypes.APPLICATION_TTML, -1, j, str, 0L);
            } else if (iM3 == bc.aM) {
                dVar.b = q.a(Integer.toString(i), MimeTypes.APPLICATION_CAMERA_MOTION, -1, j);
            }
            dwVar.c(iD + iM2);
        }
        return dVar;
    }

    private static void a(dw dwVar, int i, int i2, int i3, int i4, long j, int i5, d dVar, int i6) {
        dwVar.c(i2 + 8);
        dwVar.d(24);
        int iG = dwVar.g();
        int iG2 = dwVar.g();
        boolean z = false;
        float fC = 1.0f;
        dwVar.d(50);
        int iD = dwVar.d();
        if (i == bc.Z) {
            a(dwVar, i2, i3, dVar, i6);
            dwVar.c(iD);
        }
        List<byte[]> listSingletonList = null;
        String str = null;
        byte[] bArrD = null;
        int i7 = -1;
        while (true) {
            int i8 = iD;
            if (i8 - i2 < i3) {
                dwVar.c(i8);
                int iD2 = dwVar.d();
                int iM = dwVar.m();
                if (iM != 0 || dwVar.d() - i2 != i3) {
                    dl.a(iM > 0, "childAtomSize should be positive");
                    int iM2 = dwVar.m();
                    if (iM2 == bc.H) {
                        dl.b(str == null);
                        str = "video/avc";
                        a aVarA = a(dwVar, iD2);
                        listSingletonList = aVarA.a;
                        dVar.c = aVarA.b;
                        if (!z) {
                            fC = aVarA.c;
                        }
                    } else if (iM2 == bc.I) {
                        dl.b(str == null);
                        Pair<List<byte[]>, Integer> pairB = b(dwVar, iD2);
                        List<byte[]> list = (List) pairB.first;
                        dVar.c = ((Integer) pairB.second).intValue();
                        str = MimeTypes.VIDEO_H265;
                        listSingletonList = list;
                    } else if (iM2 == bc.g) {
                        dl.b(str == null);
                        str = "video/3gpp";
                    } else if (iM2 == bc.J) {
                        dl.b(str == null);
                        Pair<String, byte[]> pairD = d(dwVar, iD2);
                        String str2 = (String) pairD.first;
                        listSingletonList = Collections.singletonList((byte[]) pairD.second);
                        str = str2;
                    } else if (iM2 == bc.ai) {
                        fC = c(dwVar, iD2);
                        z = true;
                    } else if (iM2 == bc.aL) {
                        dl.b(str == null);
                        str = i == bc.aJ ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                    } else if (iM2 == bc.aH) {
                        bArrD = d(dwVar, iD2, iM);
                    } else if (iM2 == bc.aG) {
                        int iF = dwVar.f();
                        dwVar.d(3);
                        if (iF == 0) {
                            switch (dwVar.f()) {
                                case 0:
                                    i7 = 0;
                                    break;
                                case 1:
                                    i7 = 1;
                                    break;
                                case 2:
                                    i7 = 2;
                                    break;
                                case 3:
                                    i7 = 3;
                                    break;
                            }
                        }
                    }
                    iD = i8 + iM;
                }
            }
        }
        if (str != null) {
            dVar.b = q.a(Integer.toString(i4), str, -1, -1, j, iG, iG2, listSingletonList, i5, fC, bArrD, i7, null);
        }
    }

    private static a a(dw dwVar, int i) {
        dwVar.c(i + 8 + 4);
        int iF = (dwVar.f() & 3) + 1;
        if (iF == 3) {
            throw new IllegalStateException();
        }
        ArrayList arrayList = new ArrayList();
        float f2 = 1.0f;
        int iF2 = dwVar.f() & 31;
        for (int i2 = 0; i2 < iF2; i2++) {
            arrayList.add(du.a(dwVar));
        }
        int iF3 = dwVar.f();
        for (int i3 = 0; i3 < iF3; i3++) {
            arrayList.add(du.a(dwVar));
        }
        if (iF2 > 0) {
            dv dvVar = new dv((byte[]) arrayList.get(0));
            dvVar.a((iF + 1) * 8);
            f2 = du.a(dvVar).d;
        }
        return new a(arrayList, iF, f2);
    }

    private static Pair<List<byte[]>, Integer> b(dw dwVar, int i) {
        dwVar.c(i + 8 + 21);
        int iF = dwVar.f() & 3;
        int iF2 = dwVar.f();
        int iD = dwVar.d();
        int i2 = 0;
        int i3 = 0;
        while (i2 < iF2) {
            dwVar.d(1);
            int iG = dwVar.g();
            int i4 = i3;
            for (int i5 = 0; i5 < iG; i5++) {
                int iG2 = dwVar.g();
                i4 += iG2 + 4;
                dwVar.d(iG2);
            }
            i2++;
            i3 = i4;
        }
        dwVar.c(iD);
        byte[] bArr = new byte[i3];
        int i6 = 0;
        for (int i7 = 0; i7 < iF2; i7++) {
            dwVar.d(1);
            int iG3 = dwVar.g();
            for (int i8 = 0; i8 < iG3; i8++) {
                int iG4 = dwVar.g();
                System.arraycopy(du.a, 0, bArr, i6, du.a.length);
                int length = i6 + du.a.length;
                System.arraycopy(dwVar.a, dwVar.d(), bArr, length, iG4);
                i6 = length + iG4;
                dwVar.d(iG4);
            }
        }
        return Pair.create(i3 == 0 ? null : Collections.singletonList(bArr), Integer.valueOf(iF + 1));
    }

    private static Pair<long[], long[]> a(bc.a aVar) {
        bc.b bVarD;
        if (aVar == null || (bVarD = aVar.d(bc.Q)) == null) {
            return Pair.create(null, null);
        }
        dw dwVar = bVarD.aP;
        dwVar.c(8);
        int iA = bc.a(dwVar.m());
        int iS = dwVar.s();
        long[] jArr = new long[iS];
        long[] jArr2 = new long[iS];
        for (int i = 0; i < iS; i++) {
            jArr[i] = iA == 1 ? dwVar.u() : dwVar.k();
            jArr2[i] = iA == 1 ? dwVar.o() : dwVar.m();
            if (dwVar.i() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            dwVar.d(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static float c(dw dwVar, int i) {
        dwVar.c(i + 8);
        return dwVar.s() / dwVar.s();
    }

    private static void a(dw dwVar, int i, int i2, int i3, int i4, long j, String str, boolean z, d dVar, int i5) {
        int i6;
        int iQ;
        int i7;
        byte[] bArr;
        dwVar.c(i2 + 8);
        if (z) {
            dwVar.d(8);
            int iG = dwVar.g();
            dwVar.d(6);
            i6 = iG;
        } else {
            dwVar.d(16);
            i6 = 0;
        }
        if (i6 == 0 || i6 == 1) {
            int iG2 = dwVar.g();
            dwVar.d(6);
            iQ = dwVar.q();
            if (i6 == 1) {
                dwVar.d(16);
                i7 = iG2;
            } else {
                i7 = iG2;
            }
        } else if (i6 == 2) {
            dwVar.d(16);
            iQ = (int) Math.round(dwVar.v());
            int iS = dwVar.s();
            dwVar.d(20);
            i7 = iS;
        } else {
            return;
        }
        int iD = dwVar.d();
        if (i == bc.aa) {
            i = a(dwVar, i2, i3, dVar, i5);
            dwVar.c(iD);
        }
        String str2 = null;
        if (i == bc.n) {
            str2 = "audio/ac3";
        } else if (i == bc.p) {
            str2 = "audio/eac3";
        } else if (i == bc.r) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (i == bc.s || i == bc.t) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (i == bc.u) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (i == bc.ax) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else if (i == bc.ay) {
            str2 = MimeTypes.AUDIO_AMR_WB;
        } else if (i == bc.l || i == bc.m) {
            str2 = MimeTypes.AUDIO_RAW;
        } else if (i == bc.j) {
            str2 = MimeTypes.AUDIO_MPEG;
        }
        byte[] bArr2 = null;
        int iIntValue = iQ;
        int iIntValue2 = i7;
        while (iD - i2 < i3) {
            dwVar.c(iD);
            int iM = dwVar.m();
            dl.a(iM > 0, "childAtomSize should be positive");
            int iM2 = dwVar.m();
            if (iM2 == bc.J || (z && iM2 == bc.k)) {
                int iA = iM2 == bc.J ? iD : a(dwVar, iD, iM);
                if (iA != -1) {
                    Pair<String, byte[]> pairD = d(dwVar, iA);
                    str2 = (String) pairD.first;
                    bArr = (byte[]) pairD.second;
                    if ("audio/mp4a-latm".equals(str2)) {
                        Pair<Integer, Integer> pairA = dm.a(bArr);
                        iIntValue = ((Integer) pairA.first).intValue();
                        iIntValue2 = ((Integer) pairA.second).intValue();
                    }
                } else {
                    bArr = bArr2;
                }
                bArr2 = bArr;
            } else if (iM2 == bc.o) {
                dwVar.c(iD + 8);
                dVar.b = dk.a(dwVar, Integer.toString(i4), j, str);
            } else if (iM2 == bc.q) {
                dwVar.c(iD + 8);
                dVar.b = dk.b(dwVar, Integer.toString(i4), j, str);
            } else if (iM2 == bc.v) {
                dVar.b = q.a(Integer.toString(i4), str2, -1, -1, j, iIntValue2, iIntValue, null, str);
            }
            iD += iM;
        }
        if (dVar.b == null && str2 != null) {
            dVar.b = q.a(Integer.toString(i4), str2, -1, -1, j, iIntValue2, iIntValue, (List<byte[]>) (bArr2 == null ? null : Collections.singletonList(bArr2)), str, MimeTypes.AUDIO_RAW.equals(str2) ? 2 : -1);
        }
    }

    private static int a(dw dwVar, int i, int i2) {
        int iD = dwVar.d();
        while (iD - i < i2) {
            dwVar.c(iD);
            int iM = dwVar.m();
            dl.a(iM > 0, "childAtomSize should be positive");
            if (dwVar.m() == bc.J) {
                return iD;
            }
            iD += iM;
        }
        return -1;
    }

    private static Pair<String, byte[]> d(dw dwVar, int i) {
        String str = null;
        dwVar.c(i + 8 + 4);
        dwVar.d(1);
        g(dwVar);
        dwVar.d(2);
        int iF = dwVar.f();
        if ((iF & 128) != 0) {
            dwVar.d(2);
        }
        if ((iF & 64) != 0) {
            dwVar.d(dwVar.g());
        }
        if ((iF & 32) != 0) {
            dwVar.d(2);
        }
        dwVar.d(1);
        g(dwVar);
        switch (dwVar.f()) {
            case 32:
                str = MimeTypes.VIDEO_MP4V;
                break;
            case 33:
                str = "video/avc";
                break;
            case 35:
                str = MimeTypes.VIDEO_H265;
                break;
            case 64:
            case 102:
            case 103:
            case 104:
                str = "audio/mp4a-latm";
                break;
            case 107:
                return Pair.create(MimeTypes.AUDIO_MPEG, null);
            case 165:
                str = "audio/ac3";
                break;
            case 166:
                str = "audio/eac3";
                break;
            case 169:
            case 172:
                return Pair.create(MimeTypes.AUDIO_DTS, null);
            case 170:
            case 171:
                return Pair.create(MimeTypes.AUDIO_DTS_HD, null);
        }
        dwVar.d(12);
        dwVar.d(1);
        int iG = g(dwVar);
        byte[] bArr = new byte[iG];
        dwVar.a(bArr, 0, iG);
        return Pair.create(str, bArr);
    }

    private static int a(dw dwVar, int i, int i2, d dVar, int i3) {
        Pair<Integer, bl> pairB;
        int iD = dwVar.d();
        while (true) {
            int i4 = iD;
            if (i4 - i >= i2) {
                return 0;
            }
            dwVar.c(i4);
            int iM = dwVar.m();
            dl.a(iM > 0, "childAtomSize should be positive");
            if (dwVar.m() == bc.V && (pairB = b(dwVar, i4, iM)) != null) {
                dVar.a[i3] = (bl) pairB.second;
                return ((Integer) pairB.first).intValue();
            }
            iD = i4 + iM;
        }
    }

    private static Pair<Integer, bl> b(dw dwVar, int i, int i2) {
        int i3 = i + 8;
        Integer numValueOf = null;
        bl blVarC = null;
        boolean z = false;
        while (i3 - i < i2) {
            dwVar.c(i3);
            int iM = dwVar.m();
            int iM2 = dwVar.m();
            if (iM2 == bc.ab) {
                numValueOf = Integer.valueOf(dwVar.m());
            } else if (iM2 == bc.W) {
                dwVar.d(4);
                z = dwVar.m() == a;
            } else if (iM2 == bc.X) {
                blVarC = c(dwVar, i3, iM);
            }
            i3 += iM;
        }
        if (!z) {
            return null;
        }
        dl.a(numValueOf != null, "frma atom is mandatory");
        dl.a(blVarC != null, "schi->tenc atom is mandatory");
        return Pair.create(numValueOf, blVarC);
    }

    private static bl c(dw dwVar, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            dwVar.c(i3);
            int iM = dwVar.m();
            if (dwVar.m() == bc.Y) {
                dwVar.d(6);
                boolean z = dwVar.f() == 1;
                int iF = dwVar.f();
                byte[] bArr = new byte[16];
                dwVar.a(bArr, 0, bArr.length);
                return new bl(z, iF, bArr);
            }
            i3 += iM;
        }
        return null;
    }

    private static byte[] d(dw dwVar, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            dwVar.c(i3);
            int iM = dwVar.m();
            if (dwVar.m() == bc.aI) {
                return Arrays.copyOfRange(dwVar.a, i3, iM + i3);
            }
            i3 += iM;
        }
        return null;
    }

    private static int g(dw dwVar) {
        int iF = dwVar.f();
        int i = iF & 127;
        while ((iF & 128) == 128) {
            iF = dwVar.f();
            i = (i << 7) | (iF & 127);
        }
        return i;
    }
}
