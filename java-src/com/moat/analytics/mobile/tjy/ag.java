package com.moat.analytics.mobile.tjy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class ag implements bc {
    private static final com.moat.analytics.mobile.tjy.base.functional.a a = null;
    private static final com.moat.analytics.mobile.tjy.base.functional.a b = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/ag;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/ag;-><clinit>()V");
            safedk_ag_clinit_9bbe84ab76c09dd5476a9a84c0081db1();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/ag;-><clinit>()V");
        }
    }

    ag() {
    }

    static void safedk_ag_clinit_9bbe84ab76c09dd5476a9a84c0081db1() {
        com.moat.analytics.mobile.tjy.base.functional.a aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA2 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        try {
            Method method = NativeDisplayTracker.class.getMethod("track", Map.class);
            Method method2 = NativeDisplayTracker.class.getMethod("stopTracking", new Class[0]);
            aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a(method);
            aVarA2 = com.moat.analytics.mobile.tjy.base.functional.a.a(method2);
        } catch (NoSuchMethodException e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
        a = aVarA;
        b = aVarA2;
    }

    @Override // com.moat.analytics.mobile.tjy.bc
    public Class a() {
        return NativeDisplayTracker.class;
    }
}
