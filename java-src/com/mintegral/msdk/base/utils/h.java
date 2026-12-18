package com.mintegral.msdk.base.utils;

import android.util.Log;
import com.mintegral.msdk.MIntegralConstans;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CommonLogUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static boolean a;
    public static boolean b;
    private static boolean c;
    private static boolean d;
    private static boolean e;
    private static boolean f;
    private static boolean g;
    private static boolean h;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;-><clinit>()V");
            safedk_h_clinit_23cca263cb22db650860db8c473e75ea();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_23cca263cb22db650860db8c473e75ea() {
        c = true;
        d = true;
        e = true;
        f = true;
        g = true;
        a = false;
        b = true;
        h = false;
        if (!MIntegralConstans.DEBUG) {
            c = false;
            d = false;
            e = false;
            f = false;
            g = false;
            a = false;
            b = false;
            h = false;
        }
    }

    public static void a(String str, String str2) {
        if (d) {
            Log.d(str, str2);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (d) {
            Log.d(str, str2, th);
        }
    }

    public static void b(String str, String str2) {
        if (e) {
            Log.i(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (f) {
            Log.w(str, str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (f) {
            Log.w(str, str2, th);
        }
    }

    public static void a(String str, Throwable th) {
        if (f) {
            Log.w(str, th);
        }
    }

    public static void d(String str, String str2) {
        if (g && str2 != null) {
            Log.e(str, str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (g && str2 != null && th != null) {
            Log.e(str, str2, th);
        }
        if (!h) {
        }
    }
}
