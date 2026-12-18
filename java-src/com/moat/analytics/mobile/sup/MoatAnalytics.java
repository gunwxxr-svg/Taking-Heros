package com.moat.analytics.mobile.sup;

import android.app.Application;
import android.support.annotation.UiThread;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class MoatAnalytics {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static MoatAnalytics f456;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/MoatAnalytics;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAnalytics;-><clinit>()V");
            safedk_MoatAnalytics_clinit_0d35b9f1d3b663a54d694d65f9acb567();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAnalytics;-><clinit>()V");
        }
    }

    @UiThread
    public abstract void prepareNativeDisplayTracking(String str);

    public abstract void start(Application application);

    public abstract void start(MoatOptions moatOptions, Application application);

    static void safedk_MoatAnalytics_clinit_0d35b9f1d3b663a54d694d65f9acb567() {
        f456 = null;
    }

    public static synchronized MoatAnalytics getInstance() {
        if (f456 == null) {
            try {
                f456 = new i();
            } catch (Exception e) {
                l.m495(e);
                f456 = new NoOp.MoatAnalytics();
            }
        }
        return f456;
    }
}
