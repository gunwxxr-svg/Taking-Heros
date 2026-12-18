package com.soomla.traceback.integrations.inmobi;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static int[] m1664(char[] cArr, int[] iArr, boolean z) {
        int i = (cArr[0] << 16) + cArr[1];
        int i2 = cArr[3] + (cArr[2] << 16);
        if (!z) {
            m1662(iArr);
        }
        int i3 = 0;
        int iM1663 = i;
        while (i3 < 16) {
            int i4 = iArr[i3] ^ iM1663;
            iM1663 = m1663(i4) ^ i2;
            i3++;
            i2 = i4;
        }
        int i5 = iArr[16] ^ iM1663;
        int i6 = i2 ^ iArr[17];
        int[] iArr2 = {i6, i5};
        cArr[0] = (char) (i6 >>> 16);
        cArr[1] = (char) i6;
        cArr[2] = (char) (i5 >>> 16);
        cArr[3] = (char) i5;
        if (!z) {
            m1662(iArr);
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static void m1662(int[] iArr) {
        for (int i = 0; i < iArr.length / 2; i++) {
            int i2 = iArr[i];
            iArr[i] = iArr[(iArr.length - i) - 1];
            iArr[(iArr.length - i) - 1] = i2;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int m1663(int i) {
        e eVar = e.f2142;
        return eVar.f2143[3][i & 255] + ((eVar.f2143[0][i >>> 24] + eVar.f2143[1][(i >>> 16) & 255]) ^ eVar.f2143[2][(i >>> 8) & 255]);
    }
}
