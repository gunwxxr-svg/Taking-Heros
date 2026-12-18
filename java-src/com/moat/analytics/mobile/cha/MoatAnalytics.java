package com.moat.analytics.mobile.cha;

import android.app.Application;
import android.support.annotation.UiThread;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MoatAnalytics {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static MoatAnalytics f12;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/MoatAnalytics;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatAnalytics;-><clinit>()V");
            safedk_MoatAnalytics_clinit_8237aa4d155f344e50ac5dd8ad2cafb3();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatAnalytics;-><clinit>()V");
        }
    }

    @UiThread
    public abstract void prepareNativeDisplayTracking(String str);

    public abstract void start(Application application);

    public abstract void start(MoatOptions moatOptions, Application application);

    static void safedk_MoatAnalytics_clinit_8237aa4d155f344e50ac5dd8ad2cafb3() {
        f12 = null;
    }

    public static synchronized MoatAnalytics getInstance() {
        if (f12 == null) {
            try {
                f12 = new f();
            } catch (Exception e) {
                o.m153(e);
                f12 = new NoOp.MoatAnalytics();
            }
        }
        return f12;
    }
}
