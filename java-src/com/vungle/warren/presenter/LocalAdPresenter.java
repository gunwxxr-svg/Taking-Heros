package com.vungle.warren.presenter;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.webkit.WebViewClient;
import android.widget.VideoView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moat.analytics.mobile.vng.MoatAdEvent;
import com.moat.analytics.mobile.vng.MoatAdEventType;
import com.moat.analytics.mobile.vng.MoatFactory;
import com.moat.analytics.mobile.vng.MoatOptions;
import com.moat.analytics.mobile.vng.MoatPlugin;
import com.moat.analytics.mobile.vng.ReactiveVideoTracker;
import com.moat.analytics.mobile.vng.ReactiveVideoTrackerPlugin;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.safedk.android.internal.partials.VungleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.warren.DirectDownloadAdapter;
import com.vungle.warren.Storage;
import com.vungle.warren.download.APKDirectDownloadManager;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Cookie;
import com.vungle.warren.model.Placement;
import com.vungle.warren.model.Report;
import com.vungle.warren.network.VungleApiClient;
import com.vungle.warren.ui.AdView;
import com.vungle.warren.ui.VungleWebClient;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
public class LocalAdPresenter implements AdvertisementPresenter {
    private static final String EXTRA_INCENTIVIZED_SENT = "incentivized_sent";
    private static final String EXTRA_IN_POST = "in_post_roll";
    private static final String EXTRA_REPORT = "saved_report";
    private static final String TAG = "LocalAdPresenter";
    private HashMap<String, String> adIds;
    private AdView adView;
    private Advertisement advertisement;
    private File assetDir;
    private AdvertisementPresenter.EventListener bus;
    private Advertisement.Checkpoint checkpoint;
    private byte checkpointReached;
    private boolean directDownloadApkEnabled;
    private int duration;
    private boolean inPost;
    private Queue<Pair<Integer, MoatAdEventType>> moatQuartileTrackers;
    private boolean muted;
    private Placement placement;
    private Report report;
    private Storage storage;
    private boolean userExitEnabled;
    private String userID;
    private ReactiveVideoTracker videoTracker;
    private VideoView videoView;
    private VungleWebClient webClient;
    private Handler handler = new Handler(Looper.getMainLooper());
    private String dialogTitle = "Are you sure?";
    private String dialogBody = "If you exit now, you will not get your reward";
    private String dialogContinue = "Continue";
    private String dialogClose = "Close";
    private AtomicBoolean sendReportIncentivized = new AtomicBoolean(false);
    private AtomicBoolean isDestroying = new AtomicBoolean(false);

    public static void safedk_Call_enqueue_e306c584720f847a912558313ac465e2(Call p0, Callback p1) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
        if (DexBridge.isSDKEnabled("retrofit2")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("retrofit2", "Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
            VungleNetworkBridge.retrofitCall_enqueue(p0, p1);
            startTimeStats.stopMeasure("Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
        }
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static String safedk_Intent_toUri_0192da4da273a352b1f8f47098b75e42(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->toUri(I)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.toUri(p1);
    }

    public static MoatAdEvent safedk_MoatAdEvent_init_72511a86bdfe9e1ded3b02f6bbd412df(MoatAdEventType p0, Integer p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/vng/MoatAdEventType;Ljava/lang/Integer;)V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/vng/MoatAdEventType;Ljava/lang/Integer;)V");
        MoatAdEvent moatAdEvent = new MoatAdEvent(p0, p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/vng/MoatAdEventType;Ljava/lang/Integer;)V");
        return moatAdEvent;
    }

    public static Object safedk_MoatFactory_createCustomTracker_364e121049eeb79edf9233ee122e2f6e(MoatFactory p0, MoatPlugin p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/vng/MoatPlugin;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (ReactiveVideoTracker) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/vng/MoatPlugin;)Ljava/lang/Object;");
        Object objCreateCustomTracker = p0.createCustomTracker(p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/vng/MoatPlugin;)Ljava/lang/Object;");
        return objCreateCustomTracker;
    }

    public static MoatFactory safedk_MoatFactory_create_785b064480ee781350748cdc4852d95d() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/MoatFactory;->create()Lcom/moat/analytics/mobile/vng/MoatFactory;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatFactory;->create()Lcom/moat/analytics/mobile/vng/MoatFactory;");
        MoatFactory moatFactoryCreate = MoatFactory.create();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatFactory;->create()Lcom/moat/analytics/mobile/vng/MoatFactory;");
        return moatFactoryCreate;
    }

    public static MoatOptions safedk_MoatOptions_init_29e47b77b5e0b0570487f98bd40efac5() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/MoatOptions;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatOptions;-><init>()V");
        MoatOptions moatOptions = new MoatOptions();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatOptions;-><init>()V");
        return moatOptions;
    }

    public static ReactiveVideoTrackerPlugin safedk_ReactiveVideoTrackerPlugin_init_20b25b3069cba7cb0fd1f18061c53071(String p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        ReactiveVideoTrackerPlugin reactiveVideoTrackerPlugin = new ReactiveVideoTrackerPlugin(p0);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        return reactiveVideoTrackerPlugin;
    }

    public static void safedk_ReactiveVideoTracker_dispatchEvent_2766e96b1b7877227e9da55950950927(ReactiveVideoTracker p0, MoatAdEvent p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/vng/MoatAdEvent;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/vng/MoatAdEvent;)V");
            p0.dispatchEvent(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/vng/MoatAdEvent;)V");
        }
    }

    public static void safedk_ReactiveVideoTracker_setPlayerVolume_5e67153b36be5ba3e709f7e322a066ab(ReactiveVideoTracker p0, Double p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->setPlayerVolume(Ljava/lang/Double;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->setPlayerVolume(Ljava/lang/Double;)V");
            p0.setPlayerVolume(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->setPlayerVolume(Ljava/lang/Double;)V");
        }
    }

    public static void safedk_ReactiveVideoTracker_stopTracking_8b1f4dc490ff5eba2948d874d4ac44d6(ReactiveVideoTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->stopTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->stopTracking()V");
            p0.stopTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->stopTracking()V");
        }
    }

    public static boolean safedk_ReactiveVideoTracker_trackVideoAd_7a7ba815357233d2f9f622fca127e745(ReactiveVideoTracker p0, Map p1, Integer p2, View p3) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
        boolean zTrackVideoAd = p0.trackVideoAd(p1, p2, p3);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
        return zTrackVideoAd;
    }

    public static Double safedk_getSField_Double_VOLUME_MUTED_7b0d0ff9085ad6a7c2bca28e622d2ddc() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/vng/MoatAdEvent;->VOLUME_MUTED:Ljava/lang/Double;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (Double) DexBridge.generateEmptyObject("Ljava/lang/Double;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEvent;->VOLUME_MUTED:Ljava/lang/Double;");
        Double d = MoatAdEvent.VOLUME_MUTED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEvent;->VOLUME_MUTED:Ljava/lang/Double;");
        return d;
    }

    public static Double safedk_getSField_Double_VOLUME_UNMUTED_eba6809c55739d7a94a6c118b46a4dea() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/vng/MoatAdEvent;->VOLUME_UNMUTED:Ljava/lang/Double;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (Double) DexBridge.generateEmptyObject("Ljava/lang/Double;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEvent;->VOLUME_UNMUTED:Ljava/lang/Double;");
        Double d = MoatAdEvent.VOLUME_UNMUTED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEvent;->VOLUME_UNMUTED:Ljava/lang/Double;");
        return d;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_cfa97022de41cf3e87c426b14327c71c() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_COMPLETE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_FIRST_QUARTILE_f4b313f7fc1b760ba70dbe20f4010557() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_FIRST_QUARTILE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_MID_POINT_ecbe8d4b16a5f0930d6743bd9fdacb87() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_MID_POINT;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_START_ab83eb91d8ab20639555e4f07b2b5712() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_START;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_STOPPED_5a1ae0262488284078309c3a13858db8() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_STOPPED:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_STOPPED:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_STOPPED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_STOPPED:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_THIRD_QUARTILE_abfbb0fd8f4f21b18d72d0d672b3800d() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_THIRD_QUARTILE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/vng/MoatAdEventType;");
        return moatAdEventType;
    }

    public static void safedk_putField_Z_disableAdIdCollection_b6cf6bcc532164c891ade045a5eb6af2(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/vng/MoatOptions;->disableAdIdCollection:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatOptions;->disableAdIdCollection:Z");
            pObj.disableAdIdCollection = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatOptions;->disableAdIdCollection:Z");
        }
    }

    public static void safedk_putField_Z_disableLocationServices_8ef5448a3478da0b094602c486815293(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/vng/MoatOptions;->disableLocationServices:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatOptions;->disableLocationServices:Z");
            pObj.disableLocationServices = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatOptions;->disableLocationServices:Z");
        }
    }

    public static void safedk_putField_Z_loggingEnabled_ca680613093a2679e67693aefc4349ad(MoatOptions pObj, boolean pField) {
        Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/vng/MoatOptions;->loggingEnabled:Z");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatOptions;->loggingEnabled:Z");
            pObj.loggingEnabled = pField;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatOptions;->loggingEnabled:Z");
        }
    }

    public LocalAdPresenter(Advertisement advertisement, Placement placement, Storage storage, File assetDir, String userId) {
        this.advertisement = advertisement;
        this.placement = placement;
        this.storage = storage;
        this.userID = userId;
        this.assetDir = assetDir;
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void setEventListener(AdvertisementPresenter.EventListener listener) {
        this.bus = listener;
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void setDirectDownloadAdapter(DirectDownloadAdapter directDownloadAdapter) {
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void reportError(String error) {
        this.report.recordError(error);
        this.storage.save(this.report);
        if (!this.inPost && this.advertisement.hasPostroll()) {
            playPost();
            return;
        }
        if (this.bus != null) {
            this.bus.onError(new Throwable(error));
        }
        this.adView.close();
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void reportAction(String action, @Nullable String value) {
        if (action.equals(TJAdUnitConstants.String.VIDEO_LENGTH)) {
            this.duration = Integer.parseInt(value);
            this.report.setAdDuration(this.duration);
            this.storage.save(this.report);
            return;
        }
        if (action.equals("mute")) {
            for (String url : this.advertisement.getTpatUrls("mute")) {
                VungleApiClient.pingTPAT(url);
            }
        }
        if (action.equals("unmute")) {
            for (String url2 : this.advertisement.getTpatUrls("unmute")) {
                VungleApiClient.pingTPAT(url2);
            }
        }
        if (action.equals("video_close")) {
            for (String url3 : this.advertisement.getTpatUrls("video_close")) {
                VungleApiClient.pingTPAT(url3);
            }
        }
        this.report.recordAction(action, value, System.currentTimeMillis());
        this.storage.save(this.report);
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public WebViewClient getWebViewClient() {
        if (this.webClient == null) {
            this.webClient = new VungleWebClient(this.advertisement, this.placement, null);
        }
        return this.webClient;
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void notifyPropertiesChanged() {
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void initializeViewabilityTracker(int videoDuration, VideoView videoView) {
        if (this.advertisement.getMoatEnabled() && VungleApiClient.getMoatEnabled() && this.videoTracker != null && this.adIds != null) {
            this.videoView = videoView;
            Log.d(TAG, "initializeViewabilityTracker");
            safedk_ReactiveVideoTracker_trackVideoAd_7a7ba815357233d2f9f622fca127e745(this.videoTracker, this.adIds, Integer.valueOf(videoDuration), videoView);
        }
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void stopViewabilityTracker() {
        if (this.advertisement.getMoatEnabled() && VungleApiClient.getMoatEnabled() && this.videoTracker != null) {
            int currentVideoPosition = this.videoView != null ? this.videoView.getCurrentPosition() : 0;
            Log.d(TAG, "stopViewabilityTracker: " + currentVideoPosition);
            safedk_ReactiveVideoTracker_dispatchEvent_2766e96b1b7877227e9da55950950927(this.videoTracker, safedk_MoatAdEvent_init_72511a86bdfe9e1ded3b02f6bbd412df(safedk_getSField_MoatAdEventType_AD_EVT_STOPPED_5a1ae0262488284078309c3a13858db8(), Integer.valueOf(currentVideoPosition)));
            safedk_ReactiveVideoTracker_stopTracking_8b1f4dc490ff5eba2948d874d4ac44d6(this.videoTracker);
            Log.d(TAG, "stopViewabilityTracker: Success !!");
        }
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void attach(AdView adView) {
        this.isDestroying.set(false);
        this.adView = adView;
        int settings = this.advertisement.getAdConfig().getSettings();
        if (settings > 0) {
            this.muted = (settings & 1) == 1;
            this.userExitEnabled = (settings & 2) == 2;
            this.directDownloadApkEnabled = (settings & 32) == 32;
        }
        int requestedOrientation = -1;
        if ((this.advertisement.getAdConfig().getSettings() & 16) != 16) {
            switch (this.advertisement.getOrientation()) {
                case 0:
                    requestedOrientation = 1;
                    break;
                case 1:
                    requestedOrientation = 0;
                    break;
                case 2:
                    requestedOrientation = 4;
                    break;
            }
        } else {
            requestedOrientation = 4;
        }
        Log.d(TAG, "requested orientation " + requestedOrientation);
        adView.setOrientation(requestedOrientation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playPost() {
        if (isPostRollPresent()) {
            File post = new File(VungleFilesBridge.fileGetPath(this.assetDir) + File.separator + Advertisement.POSTROLL_UNZIP);
            File indexHtml = new File(VungleFilesBridge.fileGetPath(post) + File.separator + "index.html");
            if (!VungleFilesBridge.fileExists(indexHtml)) {
                if (this.bus != null) {
                    this.bus.onError(new VungleException(10));
                }
                this.adView.close();
                return;
            }
            this.adView.showWebsite("file://" + VungleFilesBridge.fileGetPath(indexHtml));
        }
        for (String url : this.advertisement.getTpatUrls("postroll_view")) {
            VungleApiClient.pingTPAT(url);
        }
        this.inPost = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPostRollPresent() {
        File postRoll = new File(VungleFilesBridge.fileGetPath(this.assetDir) + File.separator + Advertisement.POSTROLL_UNZIP);
        return VungleFilesBridge.fileExists(postRoll);
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void prepare(Bundle savedState) {
        if (this.bus != null) {
            this.bus.onNext("start", null);
        }
        Cookie incentivizedCookie = (Cookie) this.storage.load(Cookie.INCENTIVIZED_TEXT_COOKIE, Cookie.class);
        String userIdFromCookie = incentivizedCookie == null ? null : incentivizedCookie.getString("userID");
        this.report = new Report(this.advertisement, this.placement, System.currentTimeMillis(), userIdFromCookie);
        if (this.advertisement.getCheckpoints() != null && !this.advertisement.getCheckpoints().isEmpty()) {
            this.checkpoint = this.advertisement.getCheckpoints().get(0);
        }
        if (this.advertisement.getMoatEnabled() && VungleApiClient.getMoatEnabled()) {
            MoatOptions options = safedk_MoatOptions_init_29e47b77b5e0b0570487f98bd40efac5();
            safedk_putField_Z_disableAdIdCollection_b6cf6bcc532164c891ade045a5eb6af2(options, true);
            safedk_putField_Z_disableLocationServices_8ef5448a3478da0b094602c486815293(options, true);
            safedk_putField_Z_loggingEnabled_ca680613093a2679e67693aefc4349ad(options, false);
            this.moatQuartileTrackers = new LinkedList();
            this.moatQuartileTrackers.add(new Pair<>(0, safedk_getSField_MoatAdEventType_AD_EVT_START_ab83eb91d8ab20639555e4f07b2b5712()));
            this.moatQuartileTrackers.add(new Pair<>(25, safedk_getSField_MoatAdEventType_AD_EVT_FIRST_QUARTILE_f4b313f7fc1b760ba70dbe20f4010557()));
            this.moatQuartileTrackers.add(new Pair<>(50, safedk_getSField_MoatAdEventType_AD_EVT_MID_POINT_ecbe8d4b16a5f0930d6743bd9fdacb87()));
            this.moatQuartileTrackers.add(new Pair<>(75, safedk_getSField_MoatAdEventType_AD_EVT_THIRD_QUARTILE_abfbb0fd8f4f21b18d72d0d672b3800d()));
            this.adIds = new HashMap<>();
            if (!this.advertisement.getMoatVastExtra().isEmpty()) {
                this.adIds.put("zMoatVASTIDs", this.advertisement.getMoatVastExtra());
            }
            String advertiserAppId = this.advertisement.getAppID();
            String rawAppIdJson = this.advertisement.getAppID();
            if (rawAppIdJson != null) {
                try {
                    JSONObject appIdJson = new JSONObject(rawAppIdJson.substring(3));
                    advertiserAppId = appIdJson.isNull("app_id") ? null : appIdJson.optString("app_id", null);
                } catch (JSONException e) {
                    Log.e(TAG, "JsonException : ", e);
                }
            }
            String campaignId = null;
            String creativeId = null;
            String campaign = this.advertisement.getCampaign();
            int firstBar = campaign.indexOf(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
            if (firstBar != -1) {
                int secondBar = campaign.indexOf(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, firstBar + 1);
                campaignId = campaign.substring(0, firstBar);
                if (secondBar != -1) {
                    creativeId = campaign.substring(firstBar + 1, secondBar);
                }
            }
            HashMap<String, String> map = this.adIds;
            if (advertiserAppId == null || advertiserAppId.isEmpty()) {
                advertiserAppId = this.advertisement.getId();
            }
            map.put("level1", advertiserAppId);
            HashMap<String, String> map2 = this.adIds;
            if (campaignId == null || campaignId.isEmpty()) {
                campaignId = this.advertisement.getId();
            }
            map2.put("level2", campaignId);
            HashMap<String, String> map3 = this.adIds;
            if (creativeId == null || creativeId.isEmpty()) {
                creativeId = this.advertisement.getId();
            }
            map3.put("level3", creativeId);
            this.adIds.put("level4", this.placement.getId());
            Cookie appIdCookie = (Cookie) this.storage.load("appId", Cookie.class);
            if (appIdCookie != null && !TextUtils.isEmpty(appIdCookie.getString("appId"))) {
                this.adIds.put("slicer1", appIdCookie.getString("appId"));
            }
            MoatFactory factory = safedk_MoatFactory_create_785b064480ee781350748cdc4852d95d();
            this.videoTracker = (ReactiveVideoTracker) safedk_MoatFactory_createCustomTracker_364e121049eeb79edf9233ee122e2f6e(factory, safedk_ReactiveVideoTrackerPlugin_init_20b25b3069cba7cb0fd1f18061c53071("vunglenativevideo893259554489"));
        }
        this.adView.updateWindow(false);
        if (this.advertisement.isCtaOverlayEnabled()) {
            if (this.advertisement.isCtaShowOnClick()) {
                this.adView.showCTAOverlay(this.advertisement.isCtaShowOnClick(), true, this.advertisement.getCtaClickArea());
            } else {
                this.handler.postDelayed(new Runnable() { // from class: com.vungle.warren.presenter.LocalAdPresenter.1
                    @Override // java.lang.Runnable
                    public void run() {
                        LocalAdPresenter.this.adView.showCTAOverlay(LocalAdPresenter.this.advertisement.isCtaShowOnClick(), false, LocalAdPresenter.this.advertisement.getCtaClickArea());
                    }
                }, this.advertisement.getCtaTimeShow());
                this.handler.postDelayed(new Runnable() { // from class: com.vungle.warren.presenter.LocalAdPresenter.2
                    @Override // java.lang.Runnable
                    public void run() {
                        LocalAdPresenter.this.adView.showCTAOverlay(LocalAdPresenter.this.advertisement.isCtaShowOnClick(), true, LocalAdPresenter.this.advertisement.getCtaClickArea());
                    }
                }, this.advertisement.getCtaTimeEnabled());
            }
        }
        final Cookie gdprConsent = (Cookie) this.storage.load(Cookie.CONSENT_COOKIE, Cookie.class);
        if (gdprConsent != null && gdprConsent.getBoolean("is_country_data_protected").booleanValue() && "unknown".equals(gdprConsent.getString("consent_status"))) {
            DialogInterface.OnClickListener listener = new DialogInterface.OnClickListener() { // from class: com.vungle.warren.presenter.LocalAdPresenter.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String consented = "opted_out_by_timeout";
                    switch (i) {
                        case -2:
                            consented = "opted_out";
                            break;
                        case -1:
                            consented = "opted_in";
                            break;
                    }
                    gdprConsent.putValue("consent_status", consented);
                    gdprConsent.putValue("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
                    gdprConsent.putValue("consent_source", "vungle_modal");
                    LocalAdPresenter.this.storage.save(gdprConsent);
                    LocalAdPresenter.this.play();
                }
            };
            gdprConsent.putValue("consent_status", "opted_out_by_timeout");
            gdprConsent.putValue("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
            gdprConsent.putValue("consent_source", "vungle_modal");
            this.storage.save(gdprConsent);
            this.adView.showDialog(gdprConsent.getString("consent_title"), gdprConsent.getString("consent_message"), gdprConsent.getString("button_accept"), gdprConsent.getString("button_deny"), listener);
            return;
        }
        play();
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public boolean handleExit(String flexViewCloseApiPlacementID) {
        if (this.inPost) {
            closeAndReport();
            return true;
        }
        if (!this.userExitEnabled) {
            return false;
        }
        if (this.placement.isIncentivized()) {
            Cookie incentivizedText = (Cookie) this.storage.load(Cookie.INCENTIVIZED_TEXT_COOKIE, Cookie.class);
            String titleText = this.dialogTitle;
            String bodyText = this.dialogBody;
            String continueText = this.dialogContinue;
            String closeText = this.dialogClose;
            if (incentivizedText != null) {
                titleText = incentivizedText.getString("title") == null ? this.dialogTitle : incentivizedText.getString("title");
                bodyText = incentivizedText.getString(TtmlNode.TAG_BODY) == null ? this.dialogBody : incentivizedText.getString(TtmlNode.TAG_BODY);
                continueText = incentivizedText.getString("continue") == null ? this.dialogContinue : incentivizedText.getString("continue");
                closeText = incentivizedText.getString("close") == null ? this.dialogClose : incentivizedText.getString("close");
            }
            this.adView.showDialog(titleText, bodyText, continueText, closeText, new DialogInterface.OnClickListener() { // from class: com.vungle.warren.presenter.LocalAdPresenter.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    if (which == -2) {
                        LocalAdPresenter.this.reportAction("video_close", null);
                        if (LocalAdPresenter.this.advertisement.hasPostroll()) {
                            if (LocalAdPresenter.this.isPostRollPresent()) {
                                LocalAdPresenter.this.playPost();
                                return;
                            } else {
                                LocalAdPresenter.this.closeAndReport();
                                return;
                            }
                        }
                        LocalAdPresenter.this.closeAndReport();
                    }
                }
            });
            return false;
        }
        reportAction("video_close", null);
        if (this.advertisement.hasPostroll()) {
            if (!isPostRollPresent()) {
                return false;
            }
            playPost();
            return false;
        }
        closeAndReport();
        return true;
    }

    private boolean isWebPageBlank() {
        String url = this.adView.getWebsiteUrl();
        return TextUtils.isEmpty(url) || "about:blank".equalsIgnoreCase(url);
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void play() {
        if (this.inPost) {
            if (isWebPageBlank()) {
                playPost();
                return;
            }
            return;
        }
        File video = new File(VungleFilesBridge.fileGetPath(this.assetDir) + File.separator + "video");
        this.adView.playVideo(Uri.fromFile(video), this.muted);
        int delayInMillis = this.advertisement.getShowCloseDelay(this.placement.isIncentivized());
        if (delayInMillis > 0) {
            this.handler.postDelayed(new Runnable() { // from class: com.vungle.warren.presenter.LocalAdPresenter.5
                @Override // java.lang.Runnable
                public void run() {
                    LocalAdPresenter.this.userExitEnabled = true;
                    if (!LocalAdPresenter.this.inPost) {
                        LocalAdPresenter.this.adView.showCloseButton();
                    }
                }
            }, delayInMillis);
        } else {
            this.userExitEnabled = true;
            this.adView.showCloseButton();
        }
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void stop(boolean isChangingConfigurations, boolean isFinishing) {
        if (!isChangingConfigurations && isFinishing) {
            if (!this.isDestroying.getAndSet(true)) {
                reportAction("close", null);
                this.handler.removeCallbacksAndMessages(null);
                if (this.bus != null) {
                    this.bus.onNext(TtmlNode.END, this.report.isCTAClicked() ? "isCTAClicked" : null);
                }
                this.adView.close();
                return;
            }
            return;
        }
        if (this.inPost || isFinishing) {
            this.adView.showWebsite("about:blank");
        }
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void setAdVisibility(boolean isViewable) {
    }

    public void reportMute(boolean muted) {
        if (muted) {
            if (this.advertisement.getMoatEnabled() && VungleApiClient.getMoatEnabled()) {
                safedk_ReactiveVideoTracker_setPlayerVolume_5e67153b36be5ba3e709f7e322a066ab(this.videoTracker, safedk_getSField_Double_VOLUME_UNMUTED_eba6809c55739d7a94a6c118b46a4dea());
                return;
            }
            return;
        }
        if (this.advertisement.getMoatEnabled() && VungleApiClient.getMoatEnabled()) {
            safedk_ReactiveVideoTracker_setPlayerVolume_5e67153b36be5ba3e709f7e322a066ab(this.videoTracker, safedk_getSField_Double_VOLUME_MUTED_7b0d0ff9085ad6a7c2bca28e622d2ddc());
        }
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void onProgressUpdate(int progress) {
        if (this.bus != null) {
            this.bus.onNext("percentViewed:" + progress, null);
        }
        List<Advertisement.Checkpoint> checkpoints = this.advertisement.getCheckpoints();
        if (progress == 100) {
            int checkPointIndex = checkpoints.size() - 1;
            if (checkPointIndex > 0) {
                Advertisement.Checkpoint checkpoint = checkpoints.get(checkPointIndex);
                if (checkpoint.getPercentage() == 100) {
                    for (String url : checkpoint.getUrls()) {
                        VungleApiClient.pingTPAT(url);
                    }
                }
            }
            if (this.advertisement.getMoatEnabled() && VungleApiClient.getMoatEnabled()) {
                if (this.videoView != null) {
                    safedk_ReactiveVideoTracker_dispatchEvent_2766e96b1b7877227e9da55950950927(this.videoTracker, safedk_MoatAdEvent_init_72511a86bdfe9e1ded3b02f6bbd412df(safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_cfa97022de41cf3e87c426b14327c71c(), Integer.valueOf(this.videoView.getCurrentPosition())));
                }
                safedk_ReactiveVideoTracker_stopTracking_8b1f4dc490ff5eba2948d874d4ac44d6(this.videoTracker);
            }
            if (this.advertisement.hasPostroll()) {
                if (isPostRollPresent()) {
                    playPost();
                } else {
                    closeAndReport();
                }
            }
        }
        this.report.recordProgress((int) (this.duration * (progress / 100.0f)));
        this.storage.save(this.report);
        if (this.checkpoint != null && progress > this.checkpoint.getPercentage()) {
            for (String url2 : this.checkpoint.getUrls()) {
                VungleApiClient.pingTPAT(url2);
            }
            this.checkpoint = null;
            if (this.checkpointReached < checkpoints.size() - 1) {
                byte b = (byte) (this.checkpointReached + 1);
                this.checkpointReached = b;
                this.checkpoint = checkpoints.get(b);
            }
        }
        if (this.advertisement.getMoatEnabled() && VungleApiClient.getMoatEnabled() && !this.moatQuartileTrackers.isEmpty() && progress >= ((Integer) this.moatQuartileTrackers.peek().first).intValue()) {
            MoatAdEvent event = safedk_MoatAdEvent_init_72511a86bdfe9e1ded3b02f6bbd412df((MoatAdEventType) this.moatQuartileTrackers.poll().second, Integer.valueOf(progress));
            safedk_ReactiveVideoTracker_dispatchEvent_2766e96b1b7877227e9da55950950927(this.videoTracker, event);
        }
        Cookie configCookie = (Cookie) this.storage.load(Cookie.CONFIG_COOKIE, Cookie.class);
        if (this.placement.isIncentivized() && progress > 75 && configCookie != null && configCookie.getBoolean("isReportIncentivizedEnabled").booleanValue() && !this.sendReportIncentivized.getAndSet(true)) {
            JsonObject body = new JsonObject();
            body.add("placement_reference_id", new JsonPrimitive(this.placement.getId()));
            body.add("app_id", new JsonPrimitive(this.advertisement.getAppID()));
            body.add("adStartTime", new JsonPrimitive((Number) Long.valueOf(this.report.getAdStartTime())));
            body.add("user", new JsonPrimitive(this.report.getUserID()));
            safedk_Call_enqueue_e306c584720f847a912558313ac465e2(VungleApiClient.ri(body), new Callback<JsonObject>() { // from class: com.vungle.warren.presenter.LocalAdPresenter.6
                @Override // retrofit2.Callback
                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                    Log.d(LocalAdPresenter.TAG, "send RI success");
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<JsonObject> call, Throwable t) {
                    Log.d(LocalAdPresenter.TAG, "send RI Failure");
                }
            });
        }
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void generateSaveState(Bundle savedState) {
        if (savedState != null) {
            this.storage.save(this.report);
            savedState.putString(EXTRA_REPORT, this.report.getId());
            savedState.putBoolean(EXTRA_INCENTIVIZED_SENT, this.sendReportIncentivized.get());
            savedState.putBoolean(EXTRA_IN_POST, this.inPost);
        }
    }

    @Override // com.vungle.warren.presenter.AdvertisementPresenter
    public void restoreFromSave(Bundle savedState) {
        if (savedState != null) {
            boolean isIncentivizedShown = savedState.getBoolean(EXTRA_INCENTIVIZED_SENT, false);
            if (isIncentivizedShown) {
                this.sendReportIncentivized.set(true);
            }
            String reportId = savedState.getString(EXTRA_REPORT);
            this.report = TextUtils.isEmpty(reportId) ? null : (Report) this.storage.load(reportId, Report.class);
            if (this.report == null) {
                this.adView.close();
            } else {
                this.inPost = savedState.getBoolean(EXTRA_IN_POST, false);
            }
        }
    }

    @Override // com.vungle.warren.ui.JavascriptBridge.ActionHandler
    public void handleAction(String action) {
        switch (action) {
            case "close":
                closeAndReport();
                return;
            case "download":
                try {
                    for (String str : this.advertisement.getTpatUrls("postroll_click")) {
                        VungleApiClient.pingTPAT(str);
                    }
                    for (String str2 : this.advertisement.getTpatUrls("click_url")) {
                        VungleApiClient.pingTPAT(str2);
                    }
                    reportAction("download", null);
                    closeAndReport();
                    String url = this.advertisement.getCTAURL(false);
                    String tpatURL = this.advertisement.getCTAURL(true);
                    if (!TextUtils.isEmpty(tpatURL)) {
                        VungleApiClient.pingTPAT(tpatURL);
                    }
                    if (APKDirectDownloadManager.isDirectDownloadEnabled(this.directDownloadApkEnabled, this.advertisement.isRequiresNonMarketInstall())) {
                        APKDirectDownloadManager.download(url);
                        return;
                    }
                    Intent i = new Intent("android.intent.action.VIEW");
                    safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse(url));
                    this.adView.open(safedk_Intent_toUri_0192da4da273a352b1f8f47098b75e42(i, 0));
                    return;
                } catch (ActivityNotFoundException e) {
                    this.handler.removeCallbacksAndMessages(null);
                    this.adView.close();
                    return;
                }
            case "privacy":
                return;
            default:
                throw new IllegalArgumentException("Unknown action " + action);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeAndReport() {
        reportAction("close", null);
        this.handler.removeCallbacksAndMessages(null);
        this.adView.close();
    }
}
