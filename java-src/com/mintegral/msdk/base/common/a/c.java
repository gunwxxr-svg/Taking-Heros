package com.mintegral.msdk.base.common.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: StaticDataPoll.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static Map<String, Long> a;
    public static Map<String, List<String>> b;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/a/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/a/c;-><clinit>()V");
            safedk_c_clinit_12dc2a69e8c4903b1e8f92f44bb4c3b8();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/a/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_12dc2a69e8c4903b1e8f92f44bb4c3b8() {
        a = new HashMap();
        b = new HashMap();
    }
}
