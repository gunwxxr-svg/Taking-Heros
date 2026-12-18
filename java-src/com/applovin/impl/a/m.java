package com.applovin.impl.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class m {
    public static final String[] a = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/a/m;-><clinit>()V");
            safedk_m_clinit_b2d688ee28b63f19717b55db3d5af5bd();
            startTimeStats.stopMeasure("Lcom/applovin/impl/a/m;-><clinit>()V");
        }
    }

    static void safedk_m_clinit_b2d688ee28b63f19717b55db3d5af5bd() {
        a = new String[]{"start", "firstQuartile", "midpoint", "thirdQuartile", "complete", "progress"};
    }
}
