package com.chartboost.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class g {
    private static g a;

    static {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/g;-><clinit>()V");
            safedk_g_clinit_6bb6bdc53d38b13c3a7aea461f4ff6e3();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_6bb6bdc53d38b13c3a7aea461f4ff6e3() {
        a = new g();
    }

    public static g a() {
        return a;
    }

    public <T> T a(T t) {
        return t;
    }
}
