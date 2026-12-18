package com.facebook.ads.internal.w.b;

import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class q {
    public static String a(int i) {
        if (i > 0 && new Random().nextFloat() < 1.0f / i) {
            return s.a(Thread.currentThread().getStackTrace());
        }
        return null;
    }
}
