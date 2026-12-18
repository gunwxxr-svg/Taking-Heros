package tv.superawesome.lib.samoatevents;

import android.app.Application;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.VideoView;
import com.moat.analytics.mobile.sup.MoatAdEvent;
import com.moat.analytics.mobile.sup.MoatAdEventType;
import com.moat.analytics.mobile.sup.MoatAnalytics;
import com.moat.analytics.mobile.sup.MoatFactory;
import com.moat.analytics.mobile.sup.MoatOptions;
import com.moat.analytics.mobile.sup.ReactiveVideoTracker;
import com.moat.analytics.mobile.sup.ReactiveVideoTrackerPlugin;
import com.moat.analytics.mobile.sup.TrackerListener;
import com.moat.analytics.mobile.sup.VideoTrackerListener;
import com.moat.analytics.mobile.sup.WebAdTracker;
import com.moat.analytics.mobile.sup.o;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.b.c;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class SAMoatEvents implements TrackerListener, VideoTrackerListener {
    private static final String MOAT_DISPLAY_PARTNER_CODE = "superawesomeinappdisplay731223424656";
    private static final String MOAT_SERVER = "https://z.moatads.com";
    private static final String MOAT_URL = "moatad.js";
    private static final String MOAT_VIDEO_PARTNER_CODE = "superawesomeinappvideo467548716573";
    private static String TAG;
    private MoatFactory factory;
    private ReactiveVideoTracker videoTracker;
    private WebAdTracker webTracker;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samoatevents/SAMoatEvents;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samoatevents/SAMoatEvents;-><clinit>()V");
            safedk_SAMoatEvents_clinit_7451e7ed4f6b278f1a9c6ed0f33a5c37();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samoatevents/SAMoatEvents;-><clinit>()V");
        }
    }

    public static MoatAdEvent safedk_MoatAdEvent_init_f8a0b21ccccfeaaa02fc4bfce11534fc(MoatAdEventType p0, Integer p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/sup/MoatAdEventType;Ljava/lang/Integer;)V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/sup/MoatAdEventType;Ljava/lang/Integer;)V");
        MoatAdEvent moatAdEvent = new MoatAdEvent(p0, p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/sup/MoatAdEventType;Ljava/lang/Integer;)V");
        return moatAdEvent;
    }

    public static MoatAnalytics safedk_MoatAnalytics_getInstance_a71693f72774c7f90512766389fc74fc() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/sup/MoatAnalytics;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/sup/MoatAnalytics;");
        MoatAnalytics moatAnalytics = MoatAnalytics.getInstance();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/sup/MoatAnalytics;");
        return moatAnalytics;
    }

    public static void safedk_MoatAnalytics_start_29f4cfc0a807232aa80d29c6d68f7960(MoatAnalytics p0, MoatOptions p1, Application p2) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/MoatAnalytics;->start(Lcom/moat/analytics/mobile/sup/MoatOptions;Landroid/app/Application;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAnalytics;->start(Lcom/moat/analytics/mobile/sup/MoatOptions;Landroid/app/Application;)V");
            p0.start(p1, p2);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAnalytics;->start(Lcom/moat/analytics/mobile/sup/MoatOptions;Landroid/app/Application;)V");
        }
    }

    public static Object safedk_MoatFactory_createCustomTracker_c6dac0a924dd57202619046da17163bf(MoatFactory p0, o p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/sup/o;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (ReactiveVideoTracker) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/sup/o;)Ljava/lang/Object;");
        Object objCreateCustomTracker = p0.createCustomTracker(p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/sup/o;)Ljava/lang/Object;");
        return objCreateCustomTracker;
    }

    public static WebAdTracker safedk_MoatFactory_createWebAdTracker_55bf2347a951a57d2fa5dcc2bc8cb972(MoatFactory p0, WebView p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/sup/WebAdTracker;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/sup/WebAdTracker;");
        WebAdTracker webAdTrackerCreateWebAdTracker = p0.createWebAdTracker(p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/sup/WebAdTracker;");
        return webAdTrackerCreateWebAdTracker;
    }

    public static MoatFactory safedk_MoatFactory_create_c338eb8b2f42c11d7143c163556a30fb() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/MoatFactory;->create()Lcom/moat/analytics/mobile/sup/MoatFactory;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatFactory;->create()Lcom/moat/analytics/mobile/sup/MoatFactory;");
        MoatFactory moatFactoryCreate = MoatFactory.create();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatFactory;->create()Lcom/moat/analytics/mobile/sup/MoatFactory;");
        return moatFactoryCreate;
    }

    public static MoatOptions safedk_MoatOptions_init_03eeb7011b6de3b1105a102076985e6d() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/MoatOptions;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatOptions;-><init>()V");
        MoatOptions moatOptions = new MoatOptions();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatOptions;-><init>()V");
        return moatOptions;
    }

    public static ReactiveVideoTrackerPlugin safedk_ReactiveVideoTrackerPlugin_init_8b883f34022e2b42ee7b0f9f3c7521f9(String p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        ReactiveVideoTrackerPlugin reactiveVideoTrackerPlugin = new ReactiveVideoTrackerPlugin(p0);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        return reactiveVideoTrackerPlugin;
    }

    public static void safedk_ReactiveVideoTracker_dispatchEvent_c60ee0820b1e31c8070374d47f9c5470(ReactiveVideoTracker p0, MoatAdEvent p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/sup/MoatAdEvent;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/sup/MoatAdEvent;)V");
            p0.dispatchEvent(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/sup/MoatAdEvent;)V");
        }
    }

    public static void safedk_ReactiveVideoTracker_setListener_d6a26a81ce21ca71cc6cdb9eef37906b(ReactiveVideoTracker p0, TrackerListener p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->setListener(Lcom/moat/analytics/mobile/sup/TrackerListener;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->setListener(Lcom/moat/analytics/mobile/sup/TrackerListener;)V");
            p0.setListener(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->setListener(Lcom/moat/analytics/mobile/sup/TrackerListener;)V");
        }
    }

    public static void safedk_ReactiveVideoTracker_setVideoListener_9826a503981f293d78483e6a3aa8d51b(ReactiveVideoTracker p0, VideoTrackerListener p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->setVideoListener(Lcom/moat/analytics/mobile/sup/VideoTrackerListener;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->setVideoListener(Lcom/moat/analytics/mobile/sup/VideoTrackerListener;)V");
            p0.setVideoListener(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->setVideoListener(Lcom/moat/analytics/mobile/sup/VideoTrackerListener;)V");
        }
    }

    public static void safedk_ReactiveVideoTracker_stopTracking_1045a4e4cc2870ee025d11bc29a4f694(ReactiveVideoTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->stopTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->stopTracking()V");
            p0.stopTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->stopTracking()V");
        }
    }

    public static boolean safedk_ReactiveVideoTracker_trackVideoAd_147eacd5c4a32101e84679d3a62fc61a(ReactiveVideoTracker p0, Map p1, Integer p2, View p3) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
        boolean zTrackVideoAd = p0.trackVideoAd(p1, p2, p3);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
        return zTrackVideoAd;
    }

    public static void safedk_WebAdTracker_setListener_089d3a7114fd06d53e6e8a40a9e55ee0(WebAdTracker p0, TrackerListener p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/WebAdTracker;->setListener(Lcom/moat/analytics/mobile/sup/TrackerListener;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/WebAdTracker;->setListener(Lcom/moat/analytics/mobile/sup/TrackerListener;)V");
            p0.setListener(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/WebAdTracker;->setListener(Lcom/moat/analytics/mobile/sup/TrackerListener;)V");
        }
    }

    public static void safedk_WebAdTracker_startTracking_a76fd7932320b9bcfdd9c62992cca950(WebAdTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/WebAdTracker;->startTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/WebAdTracker;->startTracking()V");
            p0.startTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/WebAdTracker;->startTracking()V");
        }
    }

    public static void safedk_WebAdTracker_stopTracking_6c68bdfc4c5a03fa24fef6011daee50f(WebAdTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sup/WebAdTracker;->stopTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/WebAdTracker;->stopTracking()V");
            p0.stopTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/WebAdTracker;->stopTracking()V");
        }
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_daef2b3946f2e88727e39b6fce9f1c13() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_COMPLETE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_FIRST_QUARTILE_0efd72804031f70d92b37028803ef8ef() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_FIRST_QUARTILE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_MID_POINT_7bf4d93ee6548a280afc91f5aa72c228() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_MID_POINT;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_PLAYING_ad62c51bb41c1174c38f799cf7459e54() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_PLAYING:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_PLAYING:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_PLAYING;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_PLAYING:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_START_affc2e5f45ba064d9eb5f2b5626d9ab7() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_START;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_THIRD_QUARTILE_814aecfe838304733a886f54584c01b7() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_THIRD_QUARTILE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/sup/MoatAdEventType;");
        return moatAdEventType;
    }

    public static void safedk_putField_Z_disableAdIdCollection_ace6fdd8a84db1a2cef13e20bfe002f7(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/sup/MoatOptions;->disableAdIdCollection:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatOptions;->disableAdIdCollection:Z");
            pObj.disableAdIdCollection = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatOptions;->disableAdIdCollection:Z");
        }
    }

    public static void safedk_putField_Z_disableLocationServices_a2bb8a980d106e4142c10a527fb44a5e(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/sup/MoatOptions;->disableLocationServices:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatOptions;->disableLocationServices:Z");
            pObj.disableLocationServices = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatOptions;->disableLocationServices:Z");
        }
    }

    public static void safedk_putField_Z_loggingEnabled_1356dcd7999dcfcf53218213cf2d0ed7(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/sup/MoatOptions;->loggingEnabled:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/MoatOptions;->loggingEnabled:Z");
            pObj.loggingEnabled = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/MoatOptions;->loggingEnabled:Z");
        }
    }

    static void safedk_SAMoatEvents_clinit_7451e7ed4f6b278f1a9c6ed0f33a5c37() {
        TAG = "SuperAwesome-Moat";
    }

    public static void initMoat(Application application, boolean loggingEnabled) {
        MoatOptions options = safedk_MoatOptions_init_03eeb7011b6de3b1105a102076985e6d();
        safedk_putField_Z_disableAdIdCollection_ace6fdd8a84db1a2cef13e20bfe002f7(options, true);
        safedk_putField_Z_disableLocationServices_a2bb8a980d106e4142c10a527fb44a5e(options, true);
        safedk_putField_Z_loggingEnabled_1356dcd7999dcfcf53218213cf2d0ed7(options, loggingEnabled);
        safedk_MoatAnalytics_start_29f4cfc0a807232aa80d29c6d68f7960(safedk_MoatAnalytics_getInstance_a71693f72774c7f90512766389fc74fc(), options, application);
    }

    public String startMoatTrackingForDisplay(WebView webView, HashMap<String, String> adDetails) {
        if (this.factory == null) {
            this.factory = safedk_MoatFactory_create_c338eb8b2f42c11d7143c163556a30fb();
        }
        this.webTracker = safedk_MoatFactory_createWebAdTracker_55bf2347a951a57d2fa5dcc2bc8cb972(this.factory, webView);
        safedk_WebAdTracker_setListener_089d3a7114fd06d53e6e8a40a9e55ee0(this.webTracker, this);
        if (this.webTracker == null) {
            Log.e(TAG, "Could not start tracking web view since webTracker is null");
            return "";
        }
        String moatQuery = (((((("moatClientLevel1=" + adDetails.get("advertiserId")) + "&moatClientLevel2=" + adDetails.get("campaignId")) + "&moatClientLevel3=" + adDetails.get("lineItemId")) + "&moatClientLevel4=" + adDetails.get(c.c)) + "&moatClientSlicer1=" + adDetails.get("app")) + "&moatClientSlicer2=" + adDetails.get("placementId")) + "&moatClientSlicer3=" + adDetails.get("publisherId");
        safedk_WebAdTracker_startTracking_a76fd7932320b9bcfdd9c62992cca950(this.webTracker);
        Log.d(TAG, "Trying to start tracking web with query " + moatQuery);
        return "<script src=\"https://z.moatads.com/superawesomeinappdisplay731223424656/moatad.js?" + moatQuery + "\" type=\"text/javascript\"></script>";
    }

    public boolean stopMoatTrackingForDisplay() {
        if (this.webTracker != null) {
            safedk_WebAdTracker_stopTracking_6c68bdfc4c5a03fa24fef6011daee50f(this.webTracker);
            this.webTracker = null;
            return true;
        }
        Log.e(TAG, "Could not stop tracking display since webTracker is null");
        return false;
    }

    public boolean startMoatTrackingForVideoPlayer(VideoView videoView, HashMap<String, String> adDetails, int duration) {
        if (this.factory == null) {
            this.factory = safedk_MoatFactory_create_c338eb8b2f42c11d7143c163556a30fb();
        }
        this.videoTracker = (ReactiveVideoTracker) safedk_MoatFactory_createCustomTracker_c6dac0a924dd57202619046da17163bf(this.factory, safedk_ReactiveVideoTrackerPlugin_init_8b883f34022e2b42ee7b0f9f3c7521f9(MOAT_VIDEO_PARTNER_CODE));
        safedk_ReactiveVideoTracker_setListener_d6a26a81ce21ca71cc6cdb9eef37906b(this.videoTracker, this);
        safedk_ReactiveVideoTracker_setVideoListener_9826a503981f293d78483e6a3aa8d51b(this.videoTracker, this);
        if (this.videoTracker == null) {
            Log.e(TAG, "Could not start tracking video with duration " + duration + " since videoTracker is null");
            return false;
        }
        HashMap<String, String> adIds = new HashMap<>();
        adIds.put("level1", "" + adDetails.get("advertiserId"));
        adIds.put("level2", "" + adDetails.get("campaignId"));
        adIds.put("level3", "" + adDetails.get("lineItemId"));
        adIds.put("level4", "" + adDetails.get(c.c));
        adIds.put("slicer1", "" + adDetails.get("app"));
        adIds.put("slicer2", "" + adDetails.get("placementId"));
        adIds.put("slicer3", "" + adDetails.get("publisherId"));
        Log.d(TAG, "Trying to start tracking video for duration " + duration + " and level/slicer info " + adIds.toString());
        return safedk_ReactiveVideoTracker_trackVideoAd_147eacd5c4a32101e84679d3a62fc61a(this.videoTracker, adIds, Integer.valueOf(duration), videoView);
    }

    public boolean sendPlayingEvent(int position) {
        if (this.videoTracker == null) {
            Log.e(TAG, "Could not send sendPlayingEvent to Moat since videoTracker is null");
            return false;
        }
        safedk_ReactiveVideoTracker_dispatchEvent_c60ee0820b1e31c8070374d47f9c5470(this.videoTracker, safedk_MoatAdEvent_init_f8a0b21ccccfeaaa02fc4bfce11534fc(safedk_getSField_MoatAdEventType_AD_EVT_PLAYING_ad62c51bb41c1174c38f799cf7459e54(), Integer.valueOf(position)));
        return true;
    }

    public boolean sendStartEvent(int position) {
        if (this.videoTracker == null) {
            Log.e(TAG, "Could not send sendStartEvent to Moat since videoTracker is null");
            return false;
        }
        safedk_ReactiveVideoTracker_dispatchEvent_c60ee0820b1e31c8070374d47f9c5470(this.videoTracker, safedk_MoatAdEvent_init_f8a0b21ccccfeaaa02fc4bfce11534fc(safedk_getSField_MoatAdEventType_AD_EVT_START_affc2e5f45ba064d9eb5f2b5626d9ab7(), Integer.valueOf(position)));
        return true;
    }

    public boolean sendFirstQuartileEvent(int position) {
        if (this.videoTracker == null) {
            Log.e(TAG, "Could not send sendFirstQuartileEvent to Moat since videoTracker is null");
            return false;
        }
        safedk_ReactiveVideoTracker_dispatchEvent_c60ee0820b1e31c8070374d47f9c5470(this.videoTracker, safedk_MoatAdEvent_init_f8a0b21ccccfeaaa02fc4bfce11534fc(safedk_getSField_MoatAdEventType_AD_EVT_FIRST_QUARTILE_0efd72804031f70d92b37028803ef8ef(), Integer.valueOf(position)));
        return true;
    }

    public boolean sendMidpointEvent(int position) {
        if (this.videoTracker == null) {
            Log.e(TAG, "Could not send sendMidpointEvent to Moat since videoTracker is null");
            return false;
        }
        safedk_ReactiveVideoTracker_dispatchEvent_c60ee0820b1e31c8070374d47f9c5470(this.videoTracker, safedk_MoatAdEvent_init_f8a0b21ccccfeaaa02fc4bfce11534fc(safedk_getSField_MoatAdEventType_AD_EVT_MID_POINT_7bf4d93ee6548a280afc91f5aa72c228(), Integer.valueOf(position)));
        return true;
    }

    public boolean sendThirdQuartileEvent(int position) {
        if (this.videoTracker == null) {
            Log.e(TAG, "Could not send sendThirdQuartileEvent to Moat since videoTracker is null");
            return false;
        }
        safedk_ReactiveVideoTracker_dispatchEvent_c60ee0820b1e31c8070374d47f9c5470(this.videoTracker, safedk_MoatAdEvent_init_f8a0b21ccccfeaaa02fc4bfce11534fc(safedk_getSField_MoatAdEventType_AD_EVT_THIRD_QUARTILE_814aecfe838304733a886f54584c01b7(), Integer.valueOf(position)));
        return true;
    }

    public boolean sendCompleteEvent(int position) {
        if (this.videoTracker == null) {
            Log.e(TAG, "Could not send sendCompleteEvent to Moat since videoTracker is null");
            return false;
        }
        safedk_ReactiveVideoTracker_dispatchEvent_c60ee0820b1e31c8070374d47f9c5470(this.videoTracker, safedk_MoatAdEvent_init_f8a0b21ccccfeaaa02fc4bfce11534fc(safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_daef2b3946f2e88727e39b6fce9f1c13(), Integer.valueOf(position)));
        return true;
    }

    public boolean stopMoatTrackingForVideoPlayer() {
        if (this.videoTracker != null) {
            safedk_ReactiveVideoTracker_stopTracking_1045a4e4cc2870ee025d11bc29a4f694(this.videoTracker);
            return true;
        }
        Log.e(TAG, "Could not stop tracking video since videoTracker is null");
        return false;
    }

    @Override // com.moat.analytics.mobile.sup.TrackerListener
    public void onTrackingStarted(String s) {
        Log.d(TAG, "Started tracking: " + s);
    }

    @Override // com.moat.analytics.mobile.sup.TrackerListener
    public void onTrackingFailedToStart(String s) {
        Log.e(TAG, "Failed to start tracking: " + s);
    }

    @Override // com.moat.analytics.mobile.sup.TrackerListener
    public void onTrackingStopped(String s) {
        Log.d(TAG, "Stopped tracking: " + s);
    }

    @Override // com.moat.analytics.mobile.sup.VideoTrackerListener
    public void onVideoEventReported(MoatAdEventType moatAdEventType) {
        Log.d(TAG, "Video event " + moatAdEventType);
    }
}
