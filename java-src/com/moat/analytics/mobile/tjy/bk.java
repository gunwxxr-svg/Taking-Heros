package com.moat.analytics.mobile.tjy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class bk implements bc {
    private static final com.moat.analytics.mobile.tjy.base.functional.a a = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/bk;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/bk;-><clinit>()V");
            safedk_bk_clinit_4c4f54c9c7a7a1bec2f4d1a53bd9c7d2();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/bk;-><clinit>()V");
        }
    }

    bk() {
    }

    static void safedk_bk_clinit_4c4f54c9c7a7a1bec2f4d1a53bd9c7d2() {
        com.moat.analytics.mobile.tjy.base.functional.a aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a();
        try {
            aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a(WebAdTracker.class.getMethod("track", new Class[0]));
        } catch (NoSuchMethodException e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
        a = aVarA;
    }

    @Override // com.moat.analytics.mobile.tjy.bc
    public Class a() {
        return WebAdTracker.class;
    }
}
