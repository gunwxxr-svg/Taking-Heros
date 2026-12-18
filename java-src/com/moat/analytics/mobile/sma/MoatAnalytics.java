package com.moat.analytics.mobile.sma;

import android.app.Application;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MoatAnalytics {
    private static MoatAnalytics a;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/MoatAnalytics;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatAnalytics;-><clinit>()V");
            safedk_MoatAnalytics_clinit_f4680c72f37adf1305d69f427dc23194();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatAnalytics;-><clinit>()V");
        }
    }

    public static synchronized MoatAnalytics getInstance() {
        if (a == null) {
            try {
                a = new k();
            } catch (Exception e) {
                m.a(e);
                a = new v.a();
            }
        }
        return a;
    }

    static void safedk_MoatAnalytics_clinit_f4680c72f37adf1305d69f427dc23194() {
        a = null;
    }

    public abstract void prepareNativeDisplayTracking(String str);

    public abstract void start(Application application);

    public abstract void start(MoatOptions moatOptions, Application application);
}
