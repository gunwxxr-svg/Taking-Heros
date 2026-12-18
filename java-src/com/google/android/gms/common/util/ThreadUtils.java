package com.google.android.gms.common.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadUtils {
    private ThreadUtils() {
    }

    public static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
