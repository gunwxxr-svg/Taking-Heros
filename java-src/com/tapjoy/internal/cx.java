package com.tapjoy.internal;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class cx {
    static final cq.a a = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/cx;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/cx;-><clinit>()V");
            safedk_cx_clinit_069cf76ceb4c04b79f363c7904e058f5();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/cx;-><clinit>()V");
        }
    }

    public static HashMap a() {
        return new HashMap();
    }

    public static LinkedHashMap b() {
        return new LinkedHashMap();
    }

    static void safedk_cx_clinit_069cf76ceb4c04b79f363c7904e058f5() {
        a = new cq.a(cv.a, Constants.RequestParameters.EQUAL, (byte) 0);
    }
}
