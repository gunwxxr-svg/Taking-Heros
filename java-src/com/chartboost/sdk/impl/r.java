package com.chartboost.sdk.impl;

import android.app.Application;
import android.webkit.WebView;
import com.chartboost.sdk.Libraries.CBLogging;
import com.moat.analytics.mobile.cha.MoatAnalytics;
import com.moat.analytics.mobile.cha.MoatFactory;
import com.moat.analytics.mobile.cha.MoatOptions;
import com.moat.analytics.mobile.cha.WebAdTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class r implements q {
    private static String b;
    WebAdTracker a = null;

    static {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/r;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/r;-><clinit>()V");
            safedk_r_clinit_306b87877f58713bf4efc40474fe9417();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/r;-><clinit>()V");
        }
    }

    public static MoatAnalytics safedk_MoatAnalytics_getInstance_a2aa6035b28259ba4f0ef539d68815d3() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/cha/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/cha/MoatAnalytics;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/cha/MoatAnalytics;");
        MoatAnalytics moatAnalytics = MoatAnalytics.getInstance();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/cha/MoatAnalytics;");
        return moatAnalytics;
    }

    public static void safedk_MoatAnalytics_start_12c6ea4e10cc4ba14a23a4964f718c31(MoatAnalytics p0, MoatOptions p1, Application p2) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/cha/MoatAnalytics;->start(Lcom/moat/analytics/mobile/cha/MoatOptions;Landroid/app/Application;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatAnalytics;->start(Lcom/moat/analytics/mobile/cha/MoatOptions;Landroid/app/Application;)V");
            p0.start(p1, p2);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatAnalytics;->start(Lcom/moat/analytics/mobile/cha/MoatOptions;Landroid/app/Application;)V");
        }
    }

    public static WebAdTracker safedk_MoatFactory_createWebAdTracker_ede07f92806749b3f32fd2183c53fcd0(MoatFactory p0, WebView p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/cha/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/cha/WebAdTracker;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/cha/WebAdTracker;");
        WebAdTracker webAdTrackerCreateWebAdTracker = p0.createWebAdTracker(p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/cha/WebAdTracker;");
        return webAdTrackerCreateWebAdTracker;
    }

    public static MoatFactory safedk_MoatFactory_create_9a481134dee76e067938babaaf54b0a4() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/cha/MoatFactory;->create()Lcom/moat/analytics/mobile/cha/MoatFactory;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatFactory;->create()Lcom/moat/analytics/mobile/cha/MoatFactory;");
        MoatFactory moatFactoryCreate = MoatFactory.create();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatFactory;->create()Lcom/moat/analytics/mobile/cha/MoatFactory;");
        return moatFactoryCreate;
    }

    public static MoatOptions safedk_MoatOptions_init_0c3dd703a7d2323e6efc3eba06178c58() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/cha/MoatOptions;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatOptions;-><init>()V");
        MoatOptions moatOptions = new MoatOptions();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatOptions;-><init>()V");
        return moatOptions;
    }

    public static void safedk_WebAdTracker_startTracking_2c47436f1bf6cf112ba52ee91883b054(WebAdTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/cha/WebAdTracker;->startTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/WebAdTracker;->startTracking()V");
            p0.startTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/WebAdTracker;->startTracking()V");
        }
    }

    public static void safedk_WebAdTracker_stopTracking_d9b6c0b356184c49a2267c15207a5352(WebAdTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/cha/WebAdTracker;->stopTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/WebAdTracker;->stopTracking()V");
            p0.stopTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/WebAdTracker;->stopTracking()V");
        }
    }

    public static void safedk_putField_Z_disableAdIdCollection_45d7ea94c8f52b0d0f6c28722660f8a0(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/cha/MoatOptions;->disableAdIdCollection:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatOptions;->disableAdIdCollection:Z");
            pObj.disableAdIdCollection = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatOptions;->disableAdIdCollection:Z");
        }
    }

    public static void safedk_putField_Z_disableLocationServices_65654511be869e1f80f300c28c6ea880(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/cha/MoatOptions;->disableLocationServices:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatOptions;->disableLocationServices:Z");
            pObj.disableLocationServices = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatOptions;->disableLocationServices:Z");
        }
    }

    public static void safedk_putField_Z_loggingEnabled_e253b01d90e6af14bba9e22d9098fae0(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/cha/MoatOptions;->loggingEnabled:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/MoatOptions;->loggingEnabled:Z");
            pObj.loggingEnabled = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/MoatOptions;->loggingEnabled:Z");
        }
    }

    static void safedk_r_clinit_306b87877f58713bf4efc40474fe9417() {
        b = r.class.getSimpleName();
    }

    @Override // com.chartboost.sdk.impl.q
    public void a(Application application, boolean z, boolean z2, boolean z3) {
        CBLogging.a(b, "start MOAT provider, Debugging Enabled: " + z + "Location Enabled:" + (!z2) + "idfaCollectionEnabled:" + (z3 ? false : true));
        MoatOptions moatOptionsSafedk_MoatOptions_init_0c3dd703a7d2323e6efc3eba06178c58 = safedk_MoatOptions_init_0c3dd703a7d2323e6efc3eba06178c58();
        safedk_putField_Z_disableLocationServices_65654511be869e1f80f300c28c6ea880(moatOptionsSafedk_MoatOptions_init_0c3dd703a7d2323e6efc3eba06178c58, z2);
        safedk_putField_Z_disableAdIdCollection_45d7ea94c8f52b0d0f6c28722660f8a0(moatOptionsSafedk_MoatOptions_init_0c3dd703a7d2323e6efc3eba06178c58, z3);
        safedk_putField_Z_loggingEnabled_e253b01d90e6af14bba9e22d9098fae0(moatOptionsSafedk_MoatOptions_init_0c3dd703a7d2323e6efc3eba06178c58, z);
        safedk_MoatAnalytics_start_12c6ea4e10cc4ba14a23a4964f718c31(safedk_MoatAnalytics_getInstance_a2aa6035b28259ba4f0ef539d68815d3(), moatOptionsSafedk_MoatOptions_init_0c3dd703a7d2323e6efc3eba06178c58, application);
    }

    @Override // com.chartboost.sdk.impl.p
    public void a(WebView webView) {
        this.a = safedk_MoatFactory_createWebAdTracker_ede07f92806749b3f32fd2183c53fcd0(safedk_MoatFactory_create_9a481134dee76e067938babaaf54b0a4(), webView);
    }

    @Override // com.chartboost.sdk.impl.p
    public void a() {
        if (this.a != null) {
            CBLogging.a(b, "start MOAT tracker");
            safedk_WebAdTracker_startTracking_2c47436f1bf6cf112ba52ee91883b054(this.a);
        }
    }

    @Override // com.chartboost.sdk.impl.p
    public void b() {
        if (this.a != null) {
            CBLogging.a(b, "stop MOAT tracker");
            safedk_WebAdTracker_stopTracking_d9b6c0b356184c49a2267c15207a5352(this.a);
            this.a = null;
        }
    }
}
