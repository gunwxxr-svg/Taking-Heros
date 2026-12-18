package com.tapjoy.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {
    public static Object a(bg bgVar) {
        int i = 1;
        while (true) {
            try {
                return bgVar.call();
            } catch (OutOfMemoryError e) {
                if (i >= 10) {
                    throw e;
                }
                System.gc();
                i++;
            }
        }
    }
}
