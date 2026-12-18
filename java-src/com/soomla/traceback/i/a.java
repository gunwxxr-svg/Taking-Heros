package com.soomla.traceback.i;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m575(char[] cArr, char[] cArr2, int i) {
        char c = (char) (((cArr[i % 4] * 32718) + cArr2[(i + 2) % 4]) % 65535);
        cArr2[(i + 3) % 4] = (char) (((cArr[(i + 3) % 4] * 32718) + cArr2[(i + 2) % 4]) / 65535);
        cArr[(i + 3) % 4] = c;
    }
}
