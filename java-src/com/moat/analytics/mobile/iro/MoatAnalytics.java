package com.moat.analytics.mobile.iro;

import android.app.Application;
import android.support.annotation.UiThread;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MoatAnalytics {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static MoatAnalytics f237;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/MoatAnalytics;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/MoatAnalytics;-><clinit>()V");
            safedk_MoatAnalytics_clinit_e102bd8bb519520ed72bd49ab35cac74();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/MoatAnalytics;-><clinit>()V");
        }
    }

    @UiThread
    public abstract void prepareNativeDisplayTracking(String str);

    public abstract void start(Application application);

    public abstract void start(MoatOptions moatOptions, Application application);

    static void safedk_MoatAnalytics_clinit_e102bd8bb519520ed72bd49ab35cac74() {
        f237 = null;
    }

    public static synchronized MoatAnalytics getInstance() {
        if (f237 == null) {
            try {
                f237 = new j();
            } catch (Exception e) {
                o.m337(e);
                f237 = new NoOp.MoatAnalytics();
            }
        }
        return f237;
    }
}
