package com.moat.analytics.mobile.tjy;

import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class be implements bc {
    private static final com.moat.analytics.mobile.tjy.base.functional.a a = null;
    private static final com.moat.analytics.mobile.tjy.base.functional.a b = null;
    private static final com.moat.analytics.mobile.tjy.base.functional.a c = null;
    private static final com.moat.analytics.mobile.tjy.base.functional.a d = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/be;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/be;-><clinit>()V");
            safedk_be_clinit_dc8392c96f0c2331dc71f483ebd9dc69();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/be;-><clinit>()V");
        }
    }

    be() {
    }

    static void safedk_be_clinit_dc8392c96f0c2331dc71f483ebd9dc69() {
        com.moat.analytics.mobile.tjy.base.functional.a aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA2 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA3 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA4 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        try {
            Method method = ReactiveVideoTracker.class.getMethod("setDebug", Boolean.TYPE);
            Method method2 = ReactiveVideoTracker.class.getMethod("trackVideoAd", Map.class, View.class, View.class);
            Method method3 = ReactiveVideoTracker.class.getMethod("changeTargetView", View.class);
            Method method4 = ReactiveVideoTracker.class.getMethod("dispatchEvent", MoatAdEvent.class);
            aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a(method);
            aVarA2 = com.moat.analytics.mobile.tjy.base.functional.a.a(method2);
            aVarA3 = com.moat.analytics.mobile.tjy.base.functional.a.a(method3);
            aVarA4 = com.moat.analytics.mobile.tjy.base.functional.a.a(method4);
        } catch (NoSuchMethodException e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
        a = aVarA;
        b = aVarA2;
        c = aVarA3;
        d = aVarA4;
    }

    @Override // com.moat.analytics.mobile.tjy.bc
    public Class a() {
        return ReactiveVideoTracker.class;
    }
}
