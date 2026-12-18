package com.mintegral.msdk.rover;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: RoverConstans.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static String a;
    public static String b;
    public static int c;
    public static int d;
    public static int e;
    public static String f;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/rover/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/rover/a;-><clinit>()V");
            safedk_a_clinit_41eb9667400d03f9fdfdae9038f20d4d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/rover/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_41eb9667400d03f9fdfdae9038f20d4d() {
        a = "http://detect.rayjump.com/mapi/find";
        b = "http://detect.rayjump.com/mapi/result";
        c = 1;
        d = 2;
        e = 21600000;
        f = "rover_interval_time";
    }
}
