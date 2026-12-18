package com.facebook.ads.internal.v.b;

/* JADX INFO: loaded from: classes2.dex */
final class j {
    static <T> T a(T t) {
        if (t == null) {
            throw new NullPointerException();
        }
        return t;
    }

    static void a(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }
}
