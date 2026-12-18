package com.moat.analytics.mobile.tjy;

import android.media.MediaPlayer;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class ai implements bc {
    private static final com.moat.analytics.mobile.tjy.base.functional.a a = null;
    private static final com.moat.analytics.mobile.tjy.base.functional.a b = null;
    private static final com.moat.analytics.mobile.tjy.base.functional.a c = null;
    private static final com.moat.analytics.mobile.tjy.base.functional.a d = null;
    private static final com.moat.analytics.mobile.tjy.base.functional.a e = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/ai;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/ai;-><clinit>()V");
            safedk_ai_clinit_8af283ca0f8d79eaaa1dd87384f6134a();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/ai;-><clinit>()V");
        }
    }

    ai() {
    }

    static void safedk_ai_clinit_8af283ca0f8d79eaaa1dd87384f6134a() {
        com.moat.analytics.mobile.tjy.base.functional.a aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA2 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA3 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA4 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA5 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        try {
            Method method = NativeVideoTracker.class.getMethod("setDebug", Boolean.TYPE);
            Method method2 = NativeVideoTracker.class.getMethod("trackVideoAd", Map.class, MediaPlayer.class, View.class);
            Method method3 = NativeVideoTracker.class.getMethod("changeTargetView", View.class);
            Method method4 = NativeVideoTracker.class.getMethod("dispatchEvent", Map.class);
            Method method5 = NativeVideoTracker.class.getMethod("dispatchEvent", Map.class);
            aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a(method);
            aVarA2 = com.moat.analytics.mobile.tjy.base.functional.a.a(method2);
            aVarA3 = com.moat.analytics.mobile.tjy.base.functional.a.a(method3);
            aVarA5 = com.moat.analytics.mobile.tjy.base.functional.a.a(method4);
            aVarA4 = com.moat.analytics.mobile.tjy.base.functional.a.a(method5);
        } catch (NoSuchMethodException e2) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e2);
        }
        a = aVarA;
        b = aVarA2;
        c = aVarA3;
        d = aVarA5;
        e = aVarA4;
    }

    @Override // com.moat.analytics.mobile.tjy.bc
    public Class a() {
        return NativeVideoTracker.class;
    }
}
