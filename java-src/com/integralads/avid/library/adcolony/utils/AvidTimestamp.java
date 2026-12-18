package com.integralads.avid.library.adcolony.utils;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class AvidTimestamp {
    private static double a;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/utils/AvidTimestamp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/utils/AvidTimestamp;-><clinit>()V");
            safedk_AvidTimestamp_clinit_7ffdbe178988e07525262fe2ad44bd03();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/utils/AvidTimestamp;-><clinit>()V");
        }
    }

    static void safedk_AvidTimestamp_clinit_7ffdbe178988e07525262fe2ad44bd03() {
        a = 1000000.0d;
    }

    public static double getCurrentTime() {
        return System.nanoTime() / a;
    }
}
