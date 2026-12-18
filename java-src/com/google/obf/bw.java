package com.google.obf;

import android.util.Log;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bw {

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final int b;
        public final long[] c;
        public final int d;
        public final boolean e;

        public a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = jArr;
            this.d = i3;
            this.e = z;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b {
        public final String a;
        public final String[] b;
        public final int c;

        public b(String str, String[] strArr, int i) {
            this.a = str;
            this.b = strArr;
            this.c = i;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class c {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;

        public c(boolean z, int i, int i2, int i3) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class d {
        public final long a;
        public final int b;
        public final long c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final byte[] j;

        public d(long j, int i, long j2, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.a = j;
            this.b = i;
            this.c = j2;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = i6;
            this.i = z;
            this.j = bArr;
        }
    }

    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static d a(dw dwVar) throws s {
        a(1, dwVar, false);
        long jL = dwVar.l();
        int iF = dwVar.f();
        long jL2 = dwVar.l();
        int iN = dwVar.n();
        int iN2 = dwVar.n();
        int iN3 = dwVar.n();
        int iF2 = dwVar.f();
        return new d(jL, iF, jL2, iN, iN2, iN3, (int) Math.pow(2.0d, iF2 & 15), (int) Math.pow(2.0d, (iF2 & PsExtractor.VIDEO_STREAM_MASK) >> 4), (dwVar.f() & 1) > 0, Arrays.copyOf(dwVar.a, dwVar.c()));
    }

    public static b b(dw dwVar) throws s {
        a(3, dwVar, false);
        String strE = dwVar.e((int) dwVar.l());
        int length = strE.length() + 11;
        long jL = dwVar.l();
        String[] strArr = new String[(int) jL];
        int length2 = length + 4;
        for (int i = 0; i < jL; i++) {
            strArr[i] = dwVar.e((int) dwVar.l());
            length2 = length2 + 4 + strArr[i].length();
        }
        if ((dwVar.f() & 1) == 0) {
            throw new s("framing bit expected to be set");
        }
        return new b(strE, strArr, length2 + 1);
    }

    public static boolean a(int i, dw dwVar, boolean z) throws s {
        if (dwVar.f() != i) {
            if (z) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i));
            throw new s(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "));
        }
        if (dwVar.f() != 118 || dwVar.f() != 111 || dwVar.f() != 114 || dwVar.f() != 98 || dwVar.f() != 105 || dwVar.f() != 115) {
            if (z) {
                return false;
            }
            throw new s("expected characters 'vorbis'");
        }
        return true;
    }

    public static c[] a(dw dwVar, int i) throws s {
        a(5, dwVar, false);
        int iF = dwVar.f() + 1;
        bu buVar = new bu(dwVar.a);
        buVar.b(dwVar.d() * 8);
        for (int i2 = 0; i2 < iF; i2++) {
            d(buVar);
        }
        int iA = buVar.a(6) + 1;
        for (int i3 = 0; i3 < iA; i3++) {
            if (buVar.a(16) != 0) {
                throw new s("placeholder of time domain transforms not zeroed out");
            }
        }
        c(buVar);
        b(buVar);
        a(i, buVar);
        c[] cVarArrA = a(buVar);
        if (!buVar.a()) {
            throw new s("framing bit after modes not set as expected");
        }
        return cVarArrA;
    }

    private static c[] a(bu buVar) {
        int iA = buVar.a(6) + 1;
        c[] cVarArr = new c[iA];
        for (int i = 0; i < iA; i++) {
            cVarArr[i] = new c(buVar.a(), buVar.a(16), buVar.a(16), buVar.a(8));
        }
        return cVarArr;
    }

    private static void a(int i, bu buVar) throws s {
        int iA = buVar.a(6) + 1;
        for (int i2 = 0; i2 < iA; i2++) {
            int iA2 = buVar.a(16);
            switch (iA2) {
                case 0:
                    int iA3 = buVar.a() ? buVar.a(4) + 1 : 1;
                    if (buVar.a()) {
                        int iA4 = buVar.a(8) + 1;
                        for (int i3 = 0; i3 < iA4; i3++) {
                            buVar.b(a(i - 1));
                            buVar.b(a(i - 1));
                        }
                    }
                    if (buVar.a(2) != 0) {
                        throw new s("to reserved bits must be zero after mapping coupling steps");
                    }
                    if (iA3 > 1) {
                        for (int i4 = 0; i4 < i; i4++) {
                            buVar.b(4);
                        }
                    }
                    for (int i5 = 0; i5 < iA3; i5++) {
                        buVar.b(8);
                        buVar.b(8);
                        buVar.b(8);
                    }
                    break;
                    break;
                default:
                    Log.e("VorbisUtil", new StringBuilder(52).append("mapping type other than 0 not supported: ").append(iA2).toString());
                    break;
            }
        }
    }

    private static void b(bu buVar) throws s {
        int iA = buVar.a(6) + 1;
        for (int i = 0; i < iA; i++) {
            if (buVar.a(16) > 2) {
                throw new s("residueType greater than 2 is not decodable");
            }
            buVar.b(24);
            buVar.b(24);
            buVar.b(24);
            int iA2 = buVar.a(6) + 1;
            buVar.b(8);
            int[] iArr = new int[iA2];
            for (int i2 = 0; i2 < iA2; i2++) {
                iArr[i2] = ((buVar.a() ? buVar.a(5) : 0) * 8) + buVar.a(3);
            }
            for (int i3 = 0; i3 < iA2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        buVar.b(8);
                    }
                }
            }
        }
    }

    private static void c(bu buVar) throws s {
        int iA = buVar.a(6) + 1;
        for (int i = 0; i < iA; i++) {
            int iA2 = buVar.a(16);
            switch (iA2) {
                case 0:
                    buVar.b(8);
                    buVar.b(16);
                    buVar.b(16);
                    buVar.b(6);
                    buVar.b(8);
                    int iA3 = buVar.a(4) + 1;
                    for (int i2 = 0; i2 < iA3; i2++) {
                        buVar.b(8);
                    }
                    break;
                case 1:
                    int iA4 = buVar.a(5);
                    int i3 = -1;
                    int[] iArr = new int[iA4];
                    for (int i4 = 0; i4 < iA4; i4++) {
                        iArr[i4] = buVar.a(4);
                        if (iArr[i4] > i3) {
                            i3 = iArr[i4];
                        }
                    }
                    int[] iArr2 = new int[i3 + 1];
                    for (int i5 = 0; i5 < iArr2.length; i5++) {
                        iArr2[i5] = buVar.a(3) + 1;
                        int iA5 = buVar.a(2);
                        if (iA5 > 0) {
                            buVar.b(8);
                        }
                        for (int i6 = 0; i6 < (1 << iA5); i6++) {
                            buVar.b(8);
                        }
                    }
                    buVar.b(2);
                    int iA6 = buVar.a(4);
                    int i7 = 0;
                    int i8 = 0;
                    for (int i9 = 0; i9 < iA4; i9++) {
                        i8 += iArr2[iArr[i9]];
                        while (i7 < i8) {
                            buVar.b(iA6);
                            i7++;
                        }
                    }
                    break;
                default:
                    throw new s(new StringBuilder(52).append("floor type greater than 1 not decodable: ").append(iA2).toString());
            }
        }
    }

    private static a d(bu buVar) throws s {
        long jA;
        if (buVar.a(24) != 5653314) {
            throw new s(new StringBuilder(66).append("expected code book to start with [0x56, 0x43, 0x42] at ").append(buVar.b()).toString());
        }
        int iA = buVar.a(16);
        int iA2 = buVar.a(24);
        long[] jArr = new long[iA2];
        boolean zA = buVar.a();
        if (!zA) {
            boolean zA2 = buVar.a();
            for (int i = 0; i < jArr.length; i++) {
                if (zA2) {
                    if (buVar.a()) {
                        jArr[i] = buVar.a(5) + 1;
                    } else {
                        jArr[i] = 0;
                    }
                } else {
                    jArr[i] = buVar.a(5) + 1;
                }
            }
        } else {
            int iA3 = buVar.a(5) + 1;
            int i2 = 0;
            while (i2 < jArr.length) {
                int iA4 = buVar.a(a(iA2 - i2));
                for (int i3 = 0; i3 < iA4 && i2 < jArr.length; i3++) {
                    jArr[i2] = iA3;
                    i2++;
                }
                iA3++;
            }
        }
        int iA5 = buVar.a(4);
        if (iA5 > 2) {
            throw new s(new StringBuilder(53).append("lookup type greater than 2 not decodable: ").append(iA5).toString());
        }
        if (iA5 == 1 || iA5 == 2) {
            buVar.b(32);
            buVar.b(32);
            int iA6 = buVar.a(4) + 1;
            buVar.b(1);
            if (iA5 == 1) {
                if (iA != 0) {
                    jA = a(iA2, iA);
                } else {
                    jA = 0;
                }
            } else {
                jA = iA2 * iA;
            }
            buVar.b((int) (jA * ((long) iA6)));
        }
        return new a(iA, iA2, jArr, iA5, zA);
    }

    private static long a(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }
}
