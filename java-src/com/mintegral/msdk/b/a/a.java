package com.mintegral.msdk.b.a;

import com.mintegral.msdk.MIntegralConstans;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: SettingConst.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/b/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/a/a;-><clinit>()V");
            safedk_a_clinit_96548dfe6686d61abb2cd99da99a588b();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/a/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_96548dfe6686d61abb2cd99da99a588b() {
        a = MIntegralConstans.AUTHORITY_DEFAULT_INFO_URL;
    }
}
