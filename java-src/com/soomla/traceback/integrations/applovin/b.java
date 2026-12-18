package com.soomla.traceback.integrations.applovin;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static int[] m1575(char[] cArr, int[] iArr, boolean z) {
        int i = (cArr[0] << 16) + cArr[1];
        int i2 = cArr[3] + (cArr[2] << 16);
        if (!z) {
            m1574(iArr);
        }
        int i3 = 0;
        int iM1573 = i;
        while (i3 < 16) {
            int i4 = iArr[i3] ^ iM1573;
            iM1573 = m1573(i4) ^ i2;
            i3++;
            i2 = i4;
        }
        int i5 = iArr[16] ^ iM1573;
        int i6 = i2 ^ iArr[17];
        int[] iArr2 = {i6, i5};
        cArr[0] = (char) (i6 >>> 16);
        cArr[1] = (char) i6;
        cArr[2] = (char) (i5 >>> 16);
        cArr[3] = (char) i5;
        if (!z) {
            m1574(iArr);
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static void m1574(int[] iArr) {
        for (int i = 0; i < iArr.length / 2; i++) {
            int i2 = iArr[i];
            iArr[i] = iArr[(iArr.length - i) - 1];
            iArr[(iArr.length - i) - 1] = i2;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int m1573(int i) {
        c cVar = c.f1964;
        return cVar.f1966[3][i & 255] + ((cVar.f1966[0][i >>> 24] + cVar.f1966[1][(i >>> 16) & 255]) ^ cVar.f1966[2][(i >>> 8) & 255]);
    }
}
