package com.p002iqzone.p003postitial;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class CoreValues {
    private static int a;
    private static String b;

    static {
        Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/postitial/CoreValues;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/postitial/CoreValues;-><clinit>()V");
            safedk_CoreValues_clinit_1044ad930626a06240867458f9c9be78();
            startTimeStats.stopMeasure("Lcom/iqzone/postitial/CoreValues;-><clinit>()V");
        }
    }

    static void safedk_CoreValues_clinit_1044ad930626a06240867458f9c9be78() {
        a = 199;
        b = "2117";
    }

    public static String getCV() {
        return b;
    }

    public static int getPI() {
        return a;
    }
}
