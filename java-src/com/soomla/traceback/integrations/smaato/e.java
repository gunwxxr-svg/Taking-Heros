package com.soomla.traceback.integrations.smaato;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static void m1889(char[] cArr, char[] cArr2, int i) {
        char c = (char) (((cArr[i % 4] * 32718) + cArr2[(i + 2) % 4]) % 65535);
        cArr2[(i + 3) % 4] = (char) (((cArr[(i + 3) % 4] * 32718) + cArr2[(i + 2) % 4]) / 65535);
        cArr[(i + 3) % 4] = c;
    }
}
