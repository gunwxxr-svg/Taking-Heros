package com.inmobi.ads;

import android.app.Application;
import android.view.View;
import android.webkit.WebView;
import com.moat.analytics.mobile.inm.MoatAnalytics;
import com.moat.analytics.mobile.inm.MoatFactory;
import com.moat.analytics.mobile.inm.MoatOptions;
import com.moat.analytics.mobile.inm.MoatPlugin;
import com.moat.analytics.mobile.inm.NativeDisplayTracker;
import com.moat.analytics.mobile.inm.ReactiveVideoTracker;
import com.moat.analytics.mobile.inm.ReactiveVideoTrackerPlugin;
import com.moat.analytics.mobile.inm.WebAdTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: compiled from: InMobiMoatFactory.java */
/* JADX INFO: loaded from: classes2.dex */
class u {
    private static final String a = null;
    private static final boolean b = false;
    private static boolean c;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/u;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/u;-><clinit>()V");
            safedk_u_clinit_08499731651a204c26bd4bc472f7c4fd();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/u;-><clinit>()V");
        }
    }

    public static MoatAnalytics safedk_MoatAnalytics_getInstance_40159c321aa594e2761a1235841df124() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/inm/MoatAnalytics;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/inm/MoatAnalytics;");
        MoatAnalytics moatAnalytics = MoatAnalytics.getInstance();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/inm/MoatAnalytics;");
        return moatAnalytics;
    }

    public static void safedk_MoatAnalytics_prepareNativeDisplayTracking_99d50fe6d22e29d4ad3dc5359211f5b8(MoatAnalytics p0, String p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatAnalytics;->prepareNativeDisplayTracking(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAnalytics;->prepareNativeDisplayTracking(Ljava/lang/String;)V");
            p0.prepareNativeDisplayTracking(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAnalytics;->prepareNativeDisplayTracking(Ljava/lang/String;)V");
        }
    }

    public static void safedk_MoatAnalytics_start_6564db97d2fee473ac6d35f556aeb4b3(MoatAnalytics p0, MoatOptions p1, Application p2) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatAnalytics;->start(Lcom/moat/analytics/mobile/inm/MoatOptions;Landroid/app/Application;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAnalytics;->start(Lcom/moat/analytics/mobile/inm/MoatOptions;Landroid/app/Application;)V");
            p0.start(p1, p2);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAnalytics;->start(Lcom/moat/analytics/mobile/inm/MoatOptions;Landroid/app/Application;)V");
        }
    }

    public static Object safedk_MoatFactory_createCustomTracker_701d15143970b39facfafb4cae4a1d3e(MoatFactory p0, MoatPlugin p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/inm/MoatPlugin;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (ReactiveVideoTracker) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/inm/MoatPlugin;)Ljava/lang/Object;");
        Object objCreateCustomTracker = p0.createCustomTracker(p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/inm/MoatPlugin;)Ljava/lang/Object;");
        return objCreateCustomTracker;
    }

    public static NativeDisplayTracker safedk_MoatFactory_createNativeDisplayTracker_d1de96061a23368c3b49d779dc2332b9(MoatFactory p0, View p1, Map p2) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatFactory;->createNativeDisplayTracker(Landroid/view/View;Ljava/util/Map;)Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatFactory;->createNativeDisplayTracker(Landroid/view/View;Ljava/util/Map;)Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;");
        NativeDisplayTracker nativeDisplayTrackerCreateNativeDisplayTracker = p0.createNativeDisplayTracker(p1, p2);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatFactory;->createNativeDisplayTracker(Landroid/view/View;Ljava/util/Map;)Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;");
        return nativeDisplayTrackerCreateNativeDisplayTracker;
    }

    public static WebAdTracker safedk_MoatFactory_createWebAdTracker_f45192bd871022f90e65e22e9c309753(MoatFactory p0, WebView p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/inm/WebAdTracker;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/inm/WebAdTracker;");
        WebAdTracker webAdTrackerCreateWebAdTracker = p0.createWebAdTracker(p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/inm/WebAdTracker;");
        return webAdTrackerCreateWebAdTracker;
    }

    public static MoatFactory safedk_MoatFactory_create_6a7339560563aeb24b2f440e3f98eab3() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatFactory;->create()Lcom/moat/analytics/mobile/inm/MoatFactory;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatFactory;->create()Lcom/moat/analytics/mobile/inm/MoatFactory;");
        MoatFactory moatFactoryCreate = MoatFactory.create();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatFactory;->create()Lcom/moat/analytics/mobile/inm/MoatFactory;");
        return moatFactoryCreate;
    }

    public static MoatOptions safedk_MoatOptions_init_81d0bbdde15cc312a720c02b6dd2b402() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatOptions;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatOptions;-><init>()V");
        MoatOptions moatOptions = new MoatOptions();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatOptions;-><init>()V");
        return moatOptions;
    }

    public static ReactiveVideoTrackerPlugin safedk_ReactiveVideoTrackerPlugin_init_830cc142a016007360273778eb77348f(String p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        ReactiveVideoTrackerPlugin reactiveVideoTrackerPlugin = new ReactiveVideoTrackerPlugin(p0);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        return reactiveVideoTrackerPlugin;
    }

    public static void safedk_putField_Z_disableAdIdCollection_b919eeeaf232c51c9396a4adf8eadd71(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/inm/MoatOptions;->disableAdIdCollection:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatOptions;->disableAdIdCollection:Z");
            pObj.disableAdIdCollection = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatOptions;->disableAdIdCollection:Z");
        }
    }

    public static void safedk_putField_Z_disableLocationServices_ab0dfbe6e004fecb158cec4181334634(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/inm/MoatOptions;->disableLocationServices:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatOptions;->disableLocationServices:Z");
            pObj.disableLocationServices = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatOptions;->disableLocationServices:Z");
        }
    }

    public static void safedk_putField_Z_loggingEnabled_da30d079a866a4b1a3c23b11e437a7d1(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/inm/MoatOptions;->loggingEnabled:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatOptions;->loggingEnabled:Z");
            pObj.loggingEnabled = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatOptions;->loggingEnabled:Z");
        }
    }

    u() {
    }

    static void safedk_u_clinit_08499731651a204c26bd4bc472f7c4fd() {
        a = u.class.getSimpleName();
        "row".contains("staging");
        b = false;
        c = false;
    }

    static void a(Application application) {
        if (!c) {
            try {
                MoatOptions moatOptionsSafedk_MoatOptions_init_81d0bbdde15cc312a720c02b6dd2b402 = safedk_MoatOptions_init_81d0bbdde15cc312a720c02b6dd2b402();
                safedk_putField_Z_loggingEnabled_da30d079a866a4b1a3c23b11e437a7d1(moatOptionsSafedk_MoatOptions_init_81d0bbdde15cc312a720c02b6dd2b402, b);
                safedk_putField_Z_disableLocationServices_ab0dfbe6e004fecb158cec4181334634(moatOptionsSafedk_MoatOptions_init_81d0bbdde15cc312a720c02b6dd2b402, com.inmobi.signals.p.a().a.a.a() ? false : true);
                com.inmobi.commons.core.utilities.uid.c.a();
                Boolean boolG = com.inmobi.commons.core.utilities.uid.c.g();
                if (boolG == null || boolG.booleanValue()) {
                    safedk_putField_Z_disableAdIdCollection_b919eeeaf232c51c9396a4adf8eadd71(moatOptionsSafedk_MoatOptions_init_81d0bbdde15cc312a720c02b6dd2b402, true);
                }
                safedk_MoatAnalytics_start_6564db97d2fee473ac6d35f556aeb4b3(safedk_MoatAnalytics_getInstance_40159c321aa594e2761a1235841df124(), moatOptionsSafedk_MoatOptions_init_81d0bbdde15cc312a720c02b6dd2b402, application);
                c = true;
            } catch (Exception e) {
                new StringBuilder("Exception in initializing the Moat library : ").append(e.getMessage());
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
        }
    }

    static WebAdTracker a(Application application, WebView webView) {
        if (!c) {
            a(application);
        }
        return safedk_MoatFactory_createWebAdTracker_f45192bd871022f90e65e22e9c309753(safedk_MoatFactory_create_6a7339560563aeb24b2f440e3f98eab3(), webView);
    }

    static NativeDisplayTracker a(Application application, String str, View view, Map<String, String> map) {
        if (!c) {
            a(application);
        }
        safedk_MoatAnalytics_prepareNativeDisplayTracking_99d50fe6d22e29d4ad3dc5359211f5b8(safedk_MoatAnalytics_getInstance_40159c321aa594e2761a1235841df124(), str);
        return safedk_MoatFactory_createNativeDisplayTracker_d1de96061a23368c3b49d779dc2332b9(safedk_MoatFactory_create_6a7339560563aeb24b2f440e3f98eab3(), view, map);
    }

    static ReactiveVideoTracker a(Application application, String str) {
        if (!c) {
            a(application);
        }
        return (ReactiveVideoTracker) safedk_MoatFactory_createCustomTracker_701d15143970b39facfafb4cae4a1d3e(safedk_MoatFactory_create_6a7339560563aeb24b2f440e3f98eab3(), safedk_ReactiveVideoTrackerPlugin_init_830cc142a016007360273778eb77348f(str));
    }
}
