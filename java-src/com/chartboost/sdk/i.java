package com.chartboost.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    public static String a;
    public static String b;
    public static a c;
    public static Chartboost.CBFramework d;
    public static String e;
    public static String f;
    public static boolean g;
    public static String h;
    public static Chartboost.CBMediation i;
    public static String j;
    public static String k;
    public static String l;

    @SuppressLint({"StaticFieldLeak"})
    public static Context m;
    public static boolean n;
    public static boolean o;
    public static boolean p;
    public static boolean q;
    public static boolean r;
    static boolean s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static String w;
    public static Chartboost.CBPIDataUseConsent x;

    static {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/i;-><clinit>()V");
            safedk_i_clinit_3b61c0b5f3e57e1ff997f48255e4b1b2();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/i;-><clinit>()V");
        }
    }

    static void safedk_i_clinit_3b61c0b5f3e57e1ff997f48255e4b1b2() {
        a = null;
        b = null;
        d = null;
        e = null;
        f = null;
        g = true;
        h = null;
        i = null;
        j = null;
        m = null;
        n = true;
        o = true;
        p = true;
        q = true;
        r = true;
        s = false;
        t = true;
        u = true;
        v = true;
        w = "Invalid user-agent value";
        x = Chartboost.CBPIDataUseConsent.UNKNOWN;
    }
}
