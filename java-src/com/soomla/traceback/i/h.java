package com.soomla.traceback.i;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static int[] m1114(char[] cArr, int[] iArr, boolean z) {
        int i = (cArr[0] << 16) + cArr[1];
        int i2 = cArr[3] + (cArr[2] << 16);
        if (!z) {
            m1112(iArr);
        }
        int i3 = 0;
        int iM1113 = i;
        while (i3 < 16) {
            int i4 = iArr[i3] ^ iM1113;
            iM1113 = m1113(i4) ^ i2;
            i3++;
            i2 = i4;
        }
        int i5 = iArr[16] ^ iM1113;
        int i6 = i2 ^ iArr[17];
        int[] iArr2 = {i6, i5};
        cArr[0] = (char) (i6 >>> 16);
        cArr[1] = (char) i6;
        cArr[2] = (char) (i5 >>> 16);
        cArr[3] = (char) i5;
        if (!z) {
            m1112(iArr);
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static void m1112(int[] iArr) {
        for (int i = 0; i < iArr.length / 2; i++) {
            int i2 = iArr[i];
            iArr[i] = iArr[(iArr.length - i) - 1];
            iArr[(iArr.length - i) - 1] = i2;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int m1113(int i) {
        b bVar = b.f1125;
        return bVar.f1126[3][i & 255] + ((bVar.f1126[0][i >>> 24] + bVar.f1126[1][(i >>> 16) & 255]) ^ bVar.f1126[2][(i >>> 8) & 255]);
    }
}
