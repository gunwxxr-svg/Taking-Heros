package com.appnext.core;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static final int lw = 0;
    private static String lx;
    private static String ly;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/f;-><clinit>()V");
            safedk_f_clinit_c51cd13dfb16884c3930aa3bcf2d53c1();
            startTimeStats.stopMeasure("Lcom/appnext/core/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_c51cd13dfb16884c3930aa3bcf2d53c1() {
        lx = "com.google.android.gms.common.GooglePlayServicesUtil";
        ly = "com.google.android.gms.ads.identifier.AdvertisingIdClient";
    }

    static boolean t(Context context) {
        try {
            Object objDf = new h.a(null, "isGooglePlayServicesAvailable").b(Class.forName(lx)).a(Context.class, context).df();
            return objDf != null && ((Integer) objDf).intValue() == 0;
        } catch (Throwable th) {
            return false;
        }
    }

    static String b(Context context, boolean z) {
        if (!t(context) || (z && q(context))) {
            return "";
        }
        try {
            Object objDf = new h.a(null, "getAdvertisingIdInfo").b(Class.forName(ly)).a(Context.class, context).df();
            if (objDf != null) {
                return a(objDf, (String) null);
            }
        } catch (Throwable th) {
        }
        return "";
    }

    public static boolean q(Context context) {
        if (!t(context)) {
            return false;
        }
        try {
            Object objDf = new h.a(null, "getAdvertisingIdInfo").b(Class.forName(ly)).a(Context.class, context).df();
            if (objDf != null) {
                return a(objDf, false);
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    static String a(Object obj, String str) {
        try {
            return (String) new h.a(obj, "getId").df();
        } catch (Throwable th) {
            return str;
        }
    }

    static boolean a(Object obj, boolean z) {
        try {
            Boolean bool = (Boolean) new h.a(obj, "isLimitAdTrackingEnabled").df();
            return bool != null ? bool.booleanValue() : z;
        } catch (Throwable th) {
            return z;
        }
    }

    @Deprecated
    public static void cY() {
        lx = "java.lang.Class";
        ly = "java.lang.Class";
    }
}
