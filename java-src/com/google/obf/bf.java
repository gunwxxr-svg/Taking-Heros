package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bf {

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        public final long[] a;
        public final int[] b;
        public final int c;
        public final long[] d;
        public final int[] e;

        public a(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2) {
            this.a = jArr;
            this.b = iArr;
            this.c = i;
            this.d = jArr2;
            this.e = iArr2;
        }
    }

    public static a a(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int iA = ea.a(iArr[i3], i2) + i4;
            i3++;
            i4 = iA;
        }
        long[] jArr2 = new long[i4];
        int[] iArr2 = new int[i4];
        int iMax = 0;
        long[] jArr3 = new long[i4];
        int[] iArr3 = new int[i4];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            int i8 = iArr[i7];
            long j2 = jArr[i7];
            while (i8 > 0) {
                int iMin = Math.min(i2, i8);
                jArr2[i6] = j2;
                iArr2[i6] = i * iMin;
                iMax = Math.max(iMax, iArr2[i6]);
                jArr3[i6] = ((long) i5) * j;
                iArr3[i6] = 1;
                j2 += (long) iArr2[i6];
                i5 += iMin;
                i8 -= iMin;
                i6++;
            }
        }
        return new a(jArr2, iArr2, iMax, jArr3, iArr3);
    }
}
