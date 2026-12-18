package com.inmobi.ads;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import com.moat.analytics.mobile.inm.MoatAdEvent;
import com.moat.analytics.mobile.inm.MoatAdEventType;
import com.moat.analytics.mobile.inm.ReactiveVideoTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MoatTrackedNativeVideoAd.java */
/* JADX INFO: loaded from: classes2.dex */
class ab extends bv {
    private static final String d = null;

    @NonNull
    private final WeakReference<Activity> e;
    private ReactiveVideoTracker f;

    @NonNull
    private Map<String, Object> g;

    @NonNull
    private bw h;
    private boolean i;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ab;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ab;-><clinit>()V");
            safedk_ab_clinit_758b142afca63822976b97a137e378e5();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ab;-><clinit>()V");
        }
    }

    public static MoatAdEvent safedk_MoatAdEvent_init_676ac74eeb761edbe0d0b2ea7ba31e79(MoatAdEventType p0, Integer p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/inm/MoatAdEventType;Ljava/lang/Integer;)V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/inm/MoatAdEventType;Ljava/lang/Integer;)V");
        MoatAdEvent moatAdEvent = new MoatAdEvent(p0, p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/inm/MoatAdEventType;Ljava/lang/Integer;)V");
        return moatAdEvent;
    }

    public static MoatAdEvent safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(MoatAdEventType p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/inm/MoatAdEventType;)V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/inm/MoatAdEventType;)V");
        MoatAdEvent moatAdEvent = new MoatAdEvent(p0);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/inm/MoatAdEventType;)V");
        return moatAdEvent;
    }

    public static void safedk_ReactiveVideoTracker_changeTargetView_5d6600b1581f8d6bf744bd698f56388b(ReactiveVideoTracker p0, View p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->changeTargetView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->changeTargetView(Landroid/view/View;)V");
            p0.changeTargetView(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->changeTargetView(Landroid/view/View;)V");
        }
    }

    public static void safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(ReactiveVideoTracker p0, MoatAdEvent p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/inm/MoatAdEvent;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/inm/MoatAdEvent;)V");
            p0.dispatchEvent(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/inm/MoatAdEvent;)V");
        }
    }

    public static void safedk_ReactiveVideoTracker_setPlayerVolume_cf9b28d2b6c0e517d54dbb92a2362b18(ReactiveVideoTracker p0, Double p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->setPlayerVolume(Ljava/lang/Double;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->setPlayerVolume(Ljava/lang/Double;)V");
            p0.setPlayerVolume(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->setPlayerVolume(Ljava/lang/Double;)V");
        }
    }

    public static void safedk_ReactiveVideoTracker_stopTracking_1b72cf77845d46ffcf2aaf1a53ce2276(ReactiveVideoTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->stopTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->stopTracking()V");
            p0.stopTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->stopTracking()V");
        }
    }

    public static boolean safedk_ReactiveVideoTracker_trackVideoAd_58b9ee15b058873f9f4514203d0040db(ReactiveVideoTracker p0, Map p1, Integer p2, View p3) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
        boolean zTrackVideoAd = p0.trackVideoAd(p1, p2, p3);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
        return zTrackVideoAd;
    }

    public static Double safedk_getSField_Double_VOLUME_MUTED_68b8b9730bc39309b23c45833926a0fc() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEvent;->VOLUME_MUTED:Ljava/lang/Double;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (Double) DexBridge.generateEmptyObject("Ljava/lang/Double;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEvent;->VOLUME_MUTED:Ljava/lang/Double;");
        Double d2 = MoatAdEvent.VOLUME_MUTED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEvent;->VOLUME_MUTED:Ljava/lang/Double;");
        return d2;
    }

    public static Double safedk_getSField_Double_VOLUME_UNMUTED_a7115d2026aaca69fa2d04b8a5d3611e() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEvent;->VOLUME_UNMUTED:Ljava/lang/Double;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (Double) DexBridge.generateEmptyObject("Ljava/lang/Double;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEvent;->VOLUME_UNMUTED:Ljava/lang/Double;");
        Double d2 = MoatAdEvent.VOLUME_UNMUTED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEvent;->VOLUME_UNMUTED:Ljava/lang/Double;");
        return d2;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_d29084d7c993a8f5fc1cf275853cc746() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_COMPLETE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_ENTER_FULLSCREEN_a6515ff576ef8c2abccf349c02726d53() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_ENTER_FULLSCREEN:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_ENTER_FULLSCREEN:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_ENTER_FULLSCREEN;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_ENTER_FULLSCREEN:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_EXIT_FULLSCREEN_1929b3a862f8998ff51199da1bcd7863() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_EXIT_FULLSCREEN:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_EXIT_FULLSCREEN:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_EXIT_FULLSCREEN;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_EXIT_FULLSCREEN:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_FIRST_QUARTILE_a5cd56f99f035cb38647fd16835f3843() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_FIRST_QUARTILE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_MID_POINT_1b3aa598286edb5f6307c3642c76ecaf() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_MID_POINT;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_PAUSED_2f0fc0d0e02f53a8ff4522d1150cfc49() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_PAUSED:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_PAUSED:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_PAUSED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_PAUSED:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_PLAYING_0a7a2890e116f95529ef1e38c2c465fe() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_PLAYING:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_PLAYING:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_PLAYING;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_PLAYING:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_SKIPPED_edaf59492ac960e1237d2dcfb94baf3d() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_SKIPPED:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_SKIPPED:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_SKIPPED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_SKIPPED:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_START_ad2d9ef0c924f34705f11101484a70e1() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_START;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_STOPPED_e10d211f089e2591f688308a7596ca0c() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_STOPPED:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_STOPPED:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_STOPPED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_STOPPED:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_THIRD_QUARTILE_374df85d430dd46db9c14e14e5b9d592() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_THIRD_QUARTILE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/inm/MoatAdEventType;");
        return moatAdEventType;
    }

    static void safedk_ab_clinit_758b142afca63822976b97a137e378e5() {
        d = ab.class.getSimpleName();
    }

    ab(@NonNull Activity activity, @NonNull bw bwVar, @NonNull ba baVar, @NonNull Map<String, Object> map) {
        super(baVar);
        this.i = false;
        this.e = new WeakReference<>(activity);
        this.h = bwVar;
        this.g = map;
        this.f = (ReactiveVideoTracker) map.get("moatTracker");
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return this.h.a(view, viewGroup, z);
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View b() {
        return this.h.b();
    }

    @Override // com.inmobi.ads.bw
    @NonNull
    final b c() {
        return this.h.c();
    }

    @Override // com.inmobi.ads.bw
    public final void a(@Nullable View... viewArr) {
        try {
            Activity activity = this.e.get();
            b.k kVar = this.h.c().o;
            if (activity != null && (this.a instanceof ba) && kVar.i && ((Boolean) this.g.get("enabled")).booleanValue() && this.f == null) {
                this.f = u.a(activity.getApplication(), (String) this.g.get(TJAdUnitConstants.String.PARTNER_CODE));
                this.g.put("moatTracker", this.f);
                this.i = true;
            }
        } catch (Exception e) {
            new StringBuilder("Exception in startTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.h.a(viewArr);
        }
    }

    @Override // com.inmobi.ads.bw
    @SuppressLint({"SwitchIntDef"})
    public final void a(int i) {
        try {
            if (this.f != null) {
                new StringBuilder("Received event : ").append(i).append(" for VideoTracker(").append(this.f.hashCode()).append(")");
                switch (i) {
                    case 1:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_ENTER_FULLSCREEN_a6515ff576ef8c2abccf349c02726d53()));
                        break;
                    case 2:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_EXIT_FULLSCREEN_1929b3a862f8998ff51199da1bcd7863()));
                        break;
                    case 3:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_STOPPED_e10d211f089e2591f688308a7596ca0c()));
                        break;
                    case 5:
                    case 16:
                        NativeVideoWrapper nativeVideoWrapper = (NativeVideoWrapper) this.a.getVideoContainerView();
                        if (nativeVideoWrapper != null && this.f != null) {
                            NativeVideoView videoView = nativeVideoWrapper.getVideoView();
                            if (this.i) {
                                ReactiveVideoTracker reactiveVideoTracker = this.f;
                                HashMap<String, String> mapA = j.c.a("level", "slicer", (JSONArray) this.g.get("clientLevels"), (JSONArray) this.g.get("clientSlicers"), (JSONObject) this.g.get("zMoatExtras"));
                                mapA.put("zMoatVASTIDs", (String) this.g.get("zMoatVASTIDs"));
                                safedk_ReactiveVideoTracker_trackVideoAd_58b9ee15b058873f9f4514203d0040db(reactiveVideoTracker, mapA, Integer.valueOf(videoView.getDuration()), nativeVideoWrapper);
                                this.i = false;
                            } else {
                                safedk_ReactiveVideoTracker_changeTargetView_5d6600b1581f8d6bf744bd698f56388b(this.f, nativeVideoWrapper);
                            }
                        }
                        break;
                    case 6:
                        NativeVideoWrapper nativeVideoWrapper2 = (NativeVideoWrapper) this.a.getVideoContainerView();
                        if (nativeVideoWrapper2 != null) {
                            safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_676ac74eeb761edbe0d0b2ea7ba31e79(safedk_getSField_MoatAdEventType_AD_EVT_START_ad2d9ef0c924f34705f11101484a70e1(), Integer.valueOf(nativeVideoWrapper2.getVideoView().getMediaPlayer().getCurrentPosition())));
                        }
                        break;
                    case 7:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_PAUSED_2f0fc0d0e02f53a8ff4522d1150cfc49()));
                        break;
                    case 8:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_PLAYING_0a7a2890e116f95529ef1e38c2c465fe()));
                        break;
                    case 9:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_FIRST_QUARTILE_a5cd56f99f035cb38647fd16835f3843()));
                        break;
                    case 10:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_MID_POINT_1b3aa598286edb5f6307c3642c76ecaf()));
                        break;
                    case 11:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_THIRD_QUARTILE_374df85d430dd46db9c14e14e5b9d592()));
                        break;
                    case 12:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_d29084d7c993a8f5fc1cf275853cc746()));
                        break;
                    case 13:
                        safedk_ReactiveVideoTracker_setPlayerVolume_cf9b28d2b6c0e517d54dbb92a2362b18(this.f, safedk_getSField_Double_VOLUME_MUTED_68b8b9730bc39309b23c45833926a0fc());
                        break;
                    case 14:
                        safedk_ReactiveVideoTracker_setPlayerVolume_cf9b28d2b6c0e517d54dbb92a2362b18(this.f, safedk_getSField_Double_VOLUME_UNMUTED_a7115d2026aaca69fa2d04b8a5d3611e());
                        break;
                    case 15:
                        safedk_ReactiveVideoTracker_dispatchEvent_ed07ecc2445acd30bb655486e40d0261(this.f, safedk_MoatAdEvent_init_aae17b40d3ec6f22ee21484215f83491(safedk_getSField_MoatAdEventType_AD_EVT_SKIPPED_edaf59492ac960e1237d2dcfb94baf3d()));
                        break;
                }
            }
        } catch (Exception e) {
            new StringBuilder("Exception in onAdEvent with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.h.a(i);
        }
    }

    @Override // com.inmobi.ads.bw
    public final void a(Context context, int i) {
        this.h.a(context, i);
    }

    @Override // com.inmobi.ads.bw
    public final void e() {
        this.f = null;
        this.e.clear();
        super.e();
        this.h.e();
    }

    @Override // com.inmobi.ads.bw
    public final void d() {
        try {
            if (!((ba) this.a).i() && this.f != null) {
                safedk_ReactiveVideoTracker_stopTracking_1b72cf77845d46ffcf2aaf1a53ce2276(this.f);
            }
        } catch (Exception e) {
            new StringBuilder("Exception in stopTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.h.d();
        }
    }
}
