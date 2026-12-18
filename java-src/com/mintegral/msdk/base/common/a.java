package com.mintegral.msdk.base.common;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CommonConst.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static String a;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;
    public static String g;
    public static String h;
    public static String i;
    public static String j;
    public static String k;
    public static String l;
    public static String m;
    public static boolean n;
    public static boolean o;
    public static boolean p;
    public static boolean q;
    public static String r;
    public static int s;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/a;-><clinit>()V");
            safedk_a_clinit_7b2a61280afbbbb0d7381f6381a9af4c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_7b2a61280afbbbb0d7381f6381a9af4c() {
        a = "mintegral";
        b = "";
        c = "";
        d = "";
        e = "";
        f = "http://analytics.rayjump.com";
        g = "http://net.rayjump.com";
        h = g + "/openapi/ad/v3";
        i = g + "/openapi/ad/v4";
        j = "http://setting.rayjump.com";
        k = j + "/setting";
        l = j + "/rewardsetting";
        m = j + "/mapping";
        n = false;
        o = false;
        p = false;
        q = false;
        r = "2";
        s = 8;
    }
}
