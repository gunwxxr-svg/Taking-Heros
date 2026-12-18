package com.moat.analytics.mobile.inm;

import android.app.Application;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class MoatAnalytics {
    private static MoatAnalytics a;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/MoatAnalytics;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAnalytics;-><clinit>()V");
            safedk_MoatAnalytics_clinit_0f7fa36315270a4d3a6c28a953ce4f88();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAnalytics;-><clinit>()V");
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

    static void safedk_MoatAnalytics_clinit_0f7fa36315270a4d3a6c28a953ce4f88() {
        a = null;
    }

    public abstract void prepareNativeDisplayTracking(String str);

    public abstract void start(Application application);

    public abstract void start(MoatOptions moatOptions, Application application);
}
