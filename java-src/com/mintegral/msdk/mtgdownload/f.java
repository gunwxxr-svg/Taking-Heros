package com.mintegral.msdk.mtgdownload;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: MSGMapper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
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
    public static String n;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgdownload/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgdownload/f;-><clinit>()V");
            safedk_f_clinit_1697fcd141cd8f050eb2f5dfd0f69bfa();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgdownload/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_1697fcd141cd8f050eb2f5dfd0f69bfa() {
        a = "continue";
        b = "pause";
        c = "cancel";
        d = "network error";
        e = "start download";
        f = "download:";
        g = "pause:";
        h = "update finished click to install.";
        i = "downloading.";
        j = "download finished，click to install";
        k = "download finished,click to install";
        l = "updating the installation package";
        m = "download failed";
        n = "download failed,please checkout the network";
    }
}
