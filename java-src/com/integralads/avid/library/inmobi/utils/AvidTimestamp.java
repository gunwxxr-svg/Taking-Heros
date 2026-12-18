package com.integralads.avid.library.inmobi.utils;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AvidTimestamp {
    private static double NANOSEC_PER_MILLISEC;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/utils/AvidTimestamp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/utils/AvidTimestamp;-><clinit>()V");
            safedk_AvidTimestamp_clinit_4eaff2716d25fd690c6dbf4ef9c852fd();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/utils/AvidTimestamp;-><clinit>()V");
        }
    }

    static void safedk_AvidTimestamp_clinit_4eaff2716d25fd690c6dbf4ef9c852fd() {
        NANOSEC_PER_MILLISEC = 1000000.0d;
    }

    public static double getCurrentTime() {
        return System.nanoTime() / NANOSEC_PER_MILLISEC;
    }
}
