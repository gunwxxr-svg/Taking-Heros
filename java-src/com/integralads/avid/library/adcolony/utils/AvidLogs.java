package com.integralads.avid.library.adcolony.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class AvidLogs {
    private static final boolean a = true;
    private static final String b = "AVID";

    public static void d(String msg) {
        if (!TextUtils.isEmpty(msg)) {
            Log.d(b, msg);
        }
    }

    public static void w(String msg) {
        if (!TextUtils.isEmpty(msg)) {
            Log.w(b, msg);
        }
    }

    public static void i(String msg) {
        if (!TextUtils.isEmpty(msg)) {
            Log.i(b, msg);
        }
    }

    public static void e(String msg) {
        if (!TextUtils.isEmpty(msg)) {
            Log.e(b, msg);
        }
    }

    public static void e(String msg, Exception e) {
        if (!TextUtils.isEmpty(msg) || e != null) {
            Log.e(b, msg, e);
        }
    }
}
