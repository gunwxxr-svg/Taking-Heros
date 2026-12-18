package com.soomla.traceback.integrations.chartboost;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static char[] m1624(long j, char[] cArr) {
        int i = 0;
        char[] cArr2 = new char[cArr.length];
        int i2 = 4;
        int i3 = 0;
        while (true) {
            int i4 = i;
            if (i4 < cArr.length) {
                if ((((j >>> i4) & 1) != 1 || i3 >= 4) && i2 < cArr2.length) {
                    cArr2[i2] = cArr[i4];
                    i2++;
                } else {
                    cArr2[i3] = cArr[i4];
                    i3++;
                }
                i = i4 + 1;
            } else {
                return cArr2;
            }
        }
    }
}
