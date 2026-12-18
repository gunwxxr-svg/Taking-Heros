package com.applovin.impl.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class gg {
    private static String a;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/gg;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/gg;-><clinit>()V");
            safedk_gg_clinit_2da35bf6f42741ea04fb6dc31bf83970();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/gg;-><clinit>()V");
        }
    }

    public static String a() {
        return a;
    }

    public static void a(String str) {
        a = str;
    }

    static void safedk_gg_clinit_2da35bf6f42741ea04fb6dc31bf83970() {
        a = null;
    }
}
