package com.vungle.warren;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleCameraBridge;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.safedk.android.internal.partials.VungleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.warren.download.APKDirectDownloadManager;
import com.vungle.warren.error.VungleError;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Cookie;
import com.vungle.warren.model.JsonUtil;
import com.vungle.warren.model.Placement;
import com.vungle.warren.network.Downloader;
import com.vungle.warren.network.FetchDownloader;
import com.vungle.warren.network.VungleApiClient;
import com.vungle.warren.persistence.FilePersistor;
import com.vungle.warren.persistence.GraphicDesigner;
import com.vungle.warren.presenter.AdvertisementPresenter;
import com.vungle.warren.tasks.CleanupJob;
import com.vungle.warren.tasks.DownloadJob;
import com.vungle.warren.tasks.ReconfigJob;
import com.vungle.warren.tasks.SendReportsJob;
import com.vungle.warren.tasks.VungleJobCreator;
import com.vungle.warren.ui.VungleActivity;
import com.vungle.warren.ui.VungleFlexViewActivity;
import com.vungle.warren.ui.VungleNativeView;
import com.vungle.warren.utility.FileUtility;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public class Vungle {
    private static final String COM_VUNGLE_SDK = "com.vungle.sdk";
    private static final String TAG = null;
    static final Vungle _instance = null;
    private static Handler handler;
    private static AtomicBoolean isDepInit;
    private static boolean isInitialized;
    private static AtomicBoolean isInitializing;
    private String appID;
    private Context context;
    private Downloader downloader;
    private HeaderBiddingCallback headerBiddingCallback;
    private InitCallback initCallback;
    private VungleJobRunner jobRunner;
    private Map<String, Boolean> loadOperations = new ConcurrentHashMap();
    private Map<String, Boolean> playOperations = new ConcurrentHashMap();
    private PublisherDirectDownload publisherDirectDownload;
    private boolean shouldTransmitIMEI;
    Storage storage;
    private Consent tempConsent;
    private String tempConsentVersion;
    private String userIMEI;

    /* JADX INFO: loaded from: classes2.dex */
    interface DownloadCallback {
        void onDownloadCompleted(File file, String str);

        void onDownloadFailed(Throwable th, String str);
    }

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/Vungle;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Vungle;-><clinit>()V");
            safedk_Vungle_clinit_ac1d37d9d8fa5c70a35e7f325ce66d01();
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;-><clinit>()V");
        }
    }

    public static void safedk_Call_enqueue_e306c584720f847a912558313ac465e2(Call p0, Callback p1) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
        if (DexBridge.isSDKEnabled("retrofit2")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("retrofit2", "Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
            VungleNetworkBridge.retrofitCall_enqueue(p0, p1);
            startTimeStats.stopMeasure("Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
        }
    }

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.b);
        VungleCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static void safedk_Vungle_clinit_ac1d37d9d8fa5c70a35e7f325ce66d01() {
        TAG = Vungle.class.getCanonicalName();
        _instance = new Vungle();
        handler = new Handler(Looper.getMainLooper());
        isInitialized = false;
        isInitializing = new AtomicBoolean(false);
        isDepInit = new AtomicBoolean(false);
    }

    private Vungle() {
    }

    @Deprecated
    public static void init(@NonNull Collection<String> placements, @NonNull String appId, @NonNull Context context, @NonNull InitCallback callback, PublisherDirectDownload publisherDirectDownload) throws IllegalArgumentException {
        init(appId, context, callback, publisherDirectDownload);
    }

    public static void init(@NonNull String appId, @NonNull Context context, @NonNull InitCallback callback, PublisherDirectDownload publisherDirectDownload) throws IllegalArgumentException {
        if (callback == null) {
            throw new IllegalArgumentException("A valid InitCallback required to ensure API calls are being made after initialize is successful");
        }
        if (context == null || appId == null || appId.isEmpty()) {
            callback.onError(new VungleException(6));
            return;
        }
        if (!(context instanceof Application)) {
            callback.onError(new VungleException(7));
            return;
        }
        if (isInitialized()) {
            Log.d(TAG, "init already complete");
            callback.onSuccess();
            return;
        }
        if (isInitializing.getAndSet(true)) {
            Log.d(TAG, "init ongoing");
            callback.onError(new VungleException(8));
            return;
        }
        if (!isDepInit.getAndSet(true)) {
            GraphicDesigner designer = new GraphicDesigner(context.getCacheDir());
            Storage storage = Storage.makeInstance(new FilePersistor(context.getFilesDir()), designer);
            _instance.context = context;
            _instance.appID = appId;
            _instance.downloader = new FetchDownloader(context);
            _instance.storage = storage;
            _instance.jobRunner = new VungleJobRunner(new VungleJobCreator(_instance.storage, designer, new ReconfigJob.ReconfigCall() { // from class: com.vungle.warren.Vungle.1
                @Override // com.vungle.warren.tasks.ReconfigJob.ReconfigCall
                public void reConfigVungle() {
                    Vungle.reConfigure();
                }
            }));
            storage.init(1);
            VungleApiClient.init(context, appId, VungleFilesBridge.fileGetPath(designer.getCacheDirectory()), storage);
            if (!TextUtils.isEmpty(_instance.userIMEI)) {
                VungleApiClient.updateIMEI(_instance.userIMEI, _instance.shouldTransmitIMEI);
            }
            if (_instance.tempConsent != null && !TextUtils.isEmpty(_instance.tempConsentVersion)) {
                updateConsentStatus(_instance.tempConsent, _instance.tempConsentVersion);
            }
            Cookie appIdCookie = (Cookie) _instance.storage.load("appId", Cookie.class);
            if (appIdCookie == null) {
                appIdCookie = new Cookie("appId");
            }
            appIdCookie.putValue("appId", appId);
            _instance.storage.save(appIdCookie);
        }
        _instance.initCallback = callback;
        _instance.publisherDirectDownload = publisherDirectDownload;
        _instance.configure(callback);
    }

    static void reConfigure() {
        if (isInitialized()) {
            _instance.configure(_instance.initCallback);
        } else {
            init(_instance.appID, _instance.context, _instance.initCallback, _instance.publisherDirectDownload);
        }
    }

    @Deprecated
    public static void init(@NonNull Collection<String> placements, @NonNull String appId, @NonNull Context context, @NonNull InitCallback callback) throws IllegalArgumentException {
        init(appId, context, callback, (PublisherDirectDownload) null);
    }

    public static void init(@NonNull String appId, @NonNull Context context, @NonNull InitCallback callback) throws IllegalArgumentException {
        init(appId, context, callback, (PublisherDirectDownload) null);
    }

    private void configure(@NonNull final InitCallback callback) {
        VungleApiClient.config(new Callback<JsonObject>() { // from class: com.vungle.warren.Vungle.2
            public static void safedk_Call_enqueue_e306c584720f847a912558313ac465e2(Call p0, Callback p1) {
                Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
                if (DexBridge.isSDKEnabled("retrofit2")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
                    VungleNetworkBridge.retrofitCall_enqueue(p0, p1);
                    startTimeStats.stopMeasure("Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
                }
            }

            public static Object safedk_Response_body_cb963e9d0d653612c1acdb1b4b01b3bf(Response p0) {
                Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->body()Ljava/lang/Object;");
                if (!DexBridge.isSDKEnabled("retrofit2")) {
                    return (JsonObject) DexBridge.generateEmptyObject("Lcom/google/gson/JsonObject;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->body()Ljava/lang/Object;");
                Object objBody = p0.body();
                startTimeStats.stopMeasure("Lretrofit2/Response;->body()Ljava/lang/Object;");
                return objBody;
            }

            public static boolean safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(Response p0) {
                Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->isSuccessful()Z");
                if (!DexBridge.isSDKEnabled("retrofit2")) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->isSuccessful()Z");
                boolean zIsSuccessful = p0.isSuccessful();
                startTimeStats.stopMeasure("Lretrofit2/Response;->isSuccessful()Z");
                return zIsSuccessful;
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response == null) {
                    callback.onError(new VungleException(2));
                    Vungle.isInitializing.set(false);
                    return;
                }
                if (safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(response)) {
                    if (!Vungle.this.context.getSharedPreferences(Vungle.COM_VUNGLE_SDK, 0).getBoolean("reported", false)) {
                        safedk_Call_enqueue_e306c584720f847a912558313ac465e2(VungleApiClient.reportNew(), new Callback<JsonObject>() { // from class: com.vungle.warren.Vungle.2.1
                            public static boolean safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(Response p0) {
                                Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->isSuccessful()Z");
                                if (!DexBridge.isSDKEnabled("retrofit2")) {
                                    return false;
                                }
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->isSuccessful()Z");
                                boolean zIsSuccessful = p0.isSuccessful();
                                startTimeStats.stopMeasure("Lretrofit2/Response;->isSuccessful()Z");
                                return zIsSuccessful;
                            }

                            @Override // retrofit2.Callback
                            public void onResponse(Call<JsonObject> call2, Response<JsonObject> response2) {
                                if (safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(response2)) {
                                    SharedPreferences.Editor editor = Vungle.this.context.getSharedPreferences(Vungle.COM_VUNGLE_SDK, 0).edit();
                                    editor.putBoolean("reported", true);
                                    editor.apply();
                                    Log.d(Vungle.TAG, "Saving reported state to shared preferences");
                                }
                            }

                            @Override // retrofit2.Callback
                            public void onFailure(Call<JsonObject> call2, Throwable throwable) {
                            }
                        });
                    }
                    JsonObject jsonObject = (JsonObject) safedk_Response_body_cb963e9d0d653612c1acdb1b4b01b3bf(response);
                    JsonArray placementsData = jsonObject.getAsJsonArray("placements");
                    if (placementsData.size() != 0) {
                        Vungle.this.playOperations.clear();
                        Vungle.this.loadOperations.clear();
                        List<Placement> newPlacements = new ArrayList<>();
                        for (JsonElement jsonElement : placementsData) {
                            newPlacements.add(new Placement(jsonElement.getAsJsonObject()));
                        }
                        Vungle._instance.storage.setValidPlacements(newPlacements);
                        if (jsonObject.has("gdpr")) {
                            Cookie gdprConsent = (Cookie) Vungle._instance.storage.load(Cookie.CONSENT_COOKIE, Cookie.class);
                            if (gdprConsent == null) {
                                gdprConsent = new Cookie(Cookie.CONSENT_COOKIE);
                                gdprConsent.putValue("consent_status", "unknown");
                                gdprConsent.putValue("consent_source", "no_interaction");
                                gdprConsent.putValue("timestamp", 0L);
                            }
                            JsonObject gdprJsonObject = jsonObject.getAsJsonObject("gdpr");
                            boolean isCountryDataProtected = JsonUtil.hasNonNull(gdprJsonObject, "is_country_data_protected") && gdprJsonObject.get("is_country_data_protected").getAsBoolean();
                            String consentTitle = JsonUtil.hasNonNull(gdprJsonObject, "consent_title") ? gdprJsonObject.get("consent_title").getAsString() : "";
                            String consentMessage = JsonUtil.hasNonNull(gdprJsonObject, "consent_message") ? gdprJsonObject.get("consent_message").getAsString() : "";
                            String consentMessageVersion = JsonUtil.hasNonNull(gdprJsonObject, "consent_message_version") ? gdprJsonObject.get("consent_message_version").getAsString() : "";
                            String acceptText = JsonUtil.hasNonNull(gdprJsonObject, "button_accept") ? gdprJsonObject.get("button_accept").getAsString() : "";
                            String denyText = JsonUtil.hasNonNull(gdprJsonObject, "button_deny") ? gdprJsonObject.get("button_deny").getAsString() : "";
                            gdprConsent.putValue("is_country_data_protected", Boolean.valueOf(isCountryDataProtected));
                            if (TextUtils.isEmpty(consentTitle)) {
                                consentTitle = "Targeted Ads";
                            }
                            gdprConsent.putValue("consent_title", consentTitle);
                            if (TextUtils.isEmpty(consentMessage)) {
                                consentMessage = "To receive more relevant ad content based on your interactions with our ads, click \"I Consent\" below. Either way, you will see the same amount of ads.";
                            }
                            gdprConsent.putValue("consent_message", consentMessage);
                            String strGDPRCurrentSource = gdprConsent.getString("consent_source");
                            if (!Values.PUB.equalsIgnoreCase(strGDPRCurrentSource)) {
                                if (TextUtils.isEmpty(consentMessageVersion)) {
                                    consentMessageVersion = "";
                                }
                                gdprConsent.putValue("consent_message_version", consentMessageVersion);
                            }
                            if (TextUtils.isEmpty(acceptText)) {
                                acceptText = "I Consent";
                            }
                            gdprConsent.putValue("button_accept", acceptText);
                            if (TextUtils.isEmpty(denyText)) {
                                denyText = "I Do Not Consent";
                            }
                            gdprConsent.putValue("button_deny", denyText);
                            Vungle._instance.storage.save(gdprConsent);
                        }
                        if (!jsonObject.has("apk_direct_download") || !jsonObject.getAsJsonObject("apk_direct_download").has("enabled")) {
                            APKDirectDownloadManager.init(Vungle.this.context);
                            APKDirectDownloadManager.setDirectDownloadStatus(-1);
                        } else {
                            JsonObject ddObj = jsonObject.getAsJsonObject("apk_direct_download");
                            boolean isDirectDownloadEnabled = ddObj.get("enabled").getAsBoolean();
                            if (isDirectDownloadEnabled) {
                                APKDirectDownloadManager.init(Vungle.this.context);
                                APKDirectDownloadManager.setDirectDownloadStatus(isDirectDownloadEnabled ? 1 : 0);
                            }
                        }
                        if (jsonObject.has("ri")) {
                            Cookie configCookie = (Cookie) Vungle._instance.storage.load(Cookie.CONFIG_COOKIE, Cookie.class);
                            if (configCookie == null) {
                                configCookie = new Cookie(Cookie.CONFIG_COOKIE);
                            }
                            boolean isReportIncentivizedEnabled = jsonObject.getAsJsonObject("ri").get("enabled").getAsBoolean();
                            configCookie.putValue("isReportIncentivizedEnabled", Boolean.valueOf(isReportIncentivizedEnabled));
                            Vungle._instance.storage.save(configCookie);
                        }
                        if (!jsonObject.has("attribution_reporting")) {
                            Vungle.this.shouldTransmitIMEI = false;
                        } else {
                            JsonObject attributionReporting = jsonObject.getAsJsonObject("attribution_reporting");
                            if (attributionReporting.has("should_transmit_imei")) {
                                Vungle.this.shouldTransmitIMEI = attributionReporting.get("should_transmit_imei").getAsBoolean();
                            } else {
                                Vungle.this.shouldTransmitIMEI = false;
                            }
                        }
                        if (jsonObject.has("config")) {
                            long sleep = jsonObject.getAsJsonObject("config").get("refresh_time").getAsLong();
                            Vungle.this.jobRunner.execute(ReconfigJob.makeJobInfo(Vungle.this.appID).setDelay(sleep));
                        }
                        boolean unused = Vungle.isInitialized = true;
                        callback.onSuccess();
                        Vungle.isInitializing.set(false);
                        Collection<Placement> placements = Vungle.this.storage.loadValidPlacements();
                        Vungle.this.jobRunner.execute(CleanupJob.makeJobInfo());
                        if (placements != null) {
                            for (Placement placement : placements) {
                                if (placement.isAutoCached()) {
                                    Log.d(Vungle.TAG, "starting jobs for autocached advs");
                                    Vungle.this.jobRunner.execute(DownloadJob.makeJobInfo(placement.getId(), true));
                                }
                            }
                        }
                        Vungle.this.jobRunner.execute(SendReportsJob.makeJobInfo());
                        return;
                    }
                    callback.onError(new VungleException(0));
                    Vungle.isInitializing.set(false);
                    return;
                }
                long retryAfterHeaderValue = VungleApiClient.getRetryAfterHeaderValue(response);
                if (retryAfterHeaderValue > 0) {
                    Vungle.this.jobRunner.execute(ReconfigJob.makeJobInfo(Vungle._instance.appID).setDelay(retryAfterHeaderValue));
                    callback.onError(new VungleException(14));
                    Vungle.isInitializing.set(false);
                } else {
                    callback.onError(new VungleException(3));
                    Vungle.isInitializing.set(false);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<JsonObject> call, Throwable throwable) {
                boolean unused = Vungle.isInitialized = false;
                Vungle.isInitializing.set(false);
                Log.e(Vungle.TAG, Log.getStackTraceString(throwable));
                if (throwable instanceof HttpException) {
                    callback.onError(new VungleException(3));
                }
                callback.onError(new VungleException(2));
            }
        });
    }

    public static boolean isInitialized() {
        return (!isInitialized || _instance.storage == null || _instance.storage.getValidPlacements() == null || _instance.storage.getValidPlacements().size() <= 0 || _instance.context == null) ? false : true;
    }

    public static void setIncentivizedFields(@Nullable String userID, @Nullable String title, @Nullable String body, @Nullable String keepWatching, @Nullable String close) {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized");
            return;
        }
        Cookie incentivizedCookie = (Cookie) _instance.storage.load(Cookie.INCENTIVIZED_TEXT_COOKIE, Cookie.class);
        if (incentivizedCookie == null) {
            incentivizedCookie = new Cookie(Cookie.INCENTIVIZED_TEXT_COOKIE);
        }
        boolean changed = false;
        if (!TextUtils.isEmpty(title)) {
            changed = true;
            incentivizedCookie.putValue("title", title);
        }
        if (!TextUtils.isEmpty(body)) {
            changed = true;
            incentivizedCookie.putValue(TtmlNode.TAG_BODY, body);
        }
        if (!TextUtils.isEmpty(keepWatching)) {
            changed = true;
            incentivizedCookie.putValue("continue", keepWatching);
        }
        if (!TextUtils.isEmpty(close)) {
            changed = true;
            incentivizedCookie.putValue("close", close);
        }
        if (!TextUtils.isEmpty(userID)) {
            changed = true;
            incentivizedCookie.putValue("userID", userID);
        }
        if (changed) {
            _instance.storage.save(incentivizedCookie);
        }
    }

    public static boolean canPlayAd(@NonNull String id) {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized");
            return false;
        }
        Advertisement advertisement = _instance.storage.findValidAdvertisementForPlacement(id);
        return canPlayAd(advertisement);
    }

    static boolean canPlayAd(Advertisement advertisement) {
        if (advertisement == null) {
            return false;
        }
        boolean canPlay = advertisement.getState() == 1 && _instance.storage.hasValidAssets(advertisement);
        return canPlay;
    }

    public static void playAd(@NonNull final String id, final AdConfig settings, @Nullable final PlayAdCallback listener) {
        if (!isInitialized()) {
            if (listener != null) {
                listener.onError(id, new VungleException(9));
                return;
            }
            return;
        }
        Placement placement = (Placement) _instance.storage.load(id, Placement.class);
        Exception exception = null;
        if (Boolean.TRUE.equals(_instance.playOperations.get(id)) || Boolean.TRUE.equals(_instance.loadOperations.get(id))) {
            exception = new VungleException(8);
        }
        if (placement == null) {
            exception = new VungleException(13);
        }
        if (exception != null) {
            if (listener != null) {
                listener.onError(id, exception);
                return;
            }
            return;
        }
        boolean streamingOnly = false;
        final Advertisement advertisement = _instance.storage.findValidAdvertisementForPlacement(id);
        if (!canPlayAd(advertisement)) {
            streamingOnly = true;
            if (advertisement != null && advertisement.getState() == 1) {
                _instance.storage.saveAndApplyState(advertisement, id, 4);
                if (placement.isAutoCached()) {
                    _instance.jobRunner.execute(DownloadJob.makeJobInfo(placement.getId(), true));
                }
            }
            if (listener != null) {
                listener.onError(id, new VungleException(10));
            }
        } else {
            advertisement.configure(settings);
            _instance.storage.save(advertisement);
        }
        if (_instance.context != null) {
            final boolean finalStreamingOnly = streamingOnly;
            safedk_Call_enqueue_e306c584720f847a912558313ac465e2(VungleApiClient.willPlayAd(placement.getId(), placement.isAutoCached(), streamingOnly ? "" : advertisement.getAdToken()), new Callback<JsonObject>() { // from class: com.vungle.warren.Vungle.3
                public static Object safedk_Response_body_cb963e9d0d653612c1acdb1b4b01b3bf(Response p0) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->body()Ljava/lang/Object;");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return (JsonObject) DexBridge.generateEmptyObject("Lcom/google/gson/JsonObject;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->body()Ljava/lang/Object;");
                    Object objBody = p0.body();
                    startTimeStats.stopMeasure("Lretrofit2/Response;->body()Ljava/lang/Object;");
                    return objBody;
                }

                public static boolean safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(Response p0) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->isSuccessful()Z");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->isSuccessful()Z");
                    boolean zIsSuccessful = p0.isSuccessful();
                    startTimeStats.stopMeasure("Lretrofit2/Response;->isSuccessful()Z");
                    return zIsSuccessful;
                }

                @Override // retrofit2.Callback
                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                    Advertisement advReplace = null;
                    if (safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(response)) {
                        JsonObject responseBody = (JsonObject) safedk_Response_body_cb963e9d0d653612c1acdb1b4b01b3bf(response);
                        if (responseBody.has(AppleConstantsExtended.kEventSmsOpenedAd)) {
                            try {
                                JsonObject adJson = responseBody.getAsJsonObject(AppleConstantsExtended.kEventSmsOpenedAd);
                                Advertisement advReplace2 = new Advertisement(adJson);
                                try {
                                    advReplace2.configure(settings);
                                    Vungle._instance.storage.saveAndApplyState(advReplace2, id, 0);
                                    advReplace = advReplace2;
                                } catch (VungleError e) {
                                    vungleError = e;
                                    advReplace = advReplace2;
                                    if (vungleError.getErrorCode() == 6) {
                                        Log.e(Vungle.TAG, "will_play_ad was disabled by the configuration settings. This is expected.");
                                    } else {
                                        Log.e("Vungle", "Error using will_play_ad!", vungleError);
                                    }
                                } catch (IllegalArgumentException e2) {
                                    advReplace = advReplace2;
                                    Log.v("Vungle", "Will Play Ad did not respond with a replacement. Move on.");
                                } catch (Exception e3) {
                                    e = e3;
                                    advReplace = advReplace2;
                                    Log.e("Vungle", "Error using will_play_ad!", e);
                                }
                            } catch (VungleError e4) {
                                vungleError = e4;
                            } catch (IllegalArgumentException e5) {
                            } catch (Exception e6) {
                                e = e6;
                            }
                        }
                    }
                    if (!finalStreamingOnly) {
                        Vungle.renderAd(id, listener, id, advertisement);
                    } else if (advReplace != null) {
                        Vungle.renderAd(id, listener, id, advReplace);
                    } else if (listener != null) {
                        listener.onError(id, new VungleException(1));
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<JsonObject> call, Throwable throwable) {
                    if (!finalStreamingOnly) {
                        Vungle.renderAd(id, listener, id, advertisement);
                    } else if (listener != null) {
                        listener.onError(id, new VungleException(1));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void renderAd(@NonNull final String id, @Nullable final PlayAdCallback listener, final String placementId, final Advertisement advertisement) {
        _instance.playOperations.put(id, true);
        VungleActivity.setEventListener(new AdvertisementPresenter.EventListener() { // from class: com.vungle.warren.Vungle.4
            boolean succesfulView = false;
            int percentViewed = -1;

            @Override // com.vungle.warren.presenter.AdvertisementPresenter.EventListener
            public void onNext(String event, String value) {
                if (event.equals("start")) {
                    Vungle._instance.storage.saveAndApplyState(advertisement, id, 2);
                    if (listener != null) {
                        listener.onAdStart(id);
                    }
                    this.percentViewed = 0;
                    Placement placement = (Placement) Vungle._instance.storage.load(placementId, Placement.class);
                    if (placement != null && placement.isAutoCached()) {
                        Vungle._instance.jobRunner.execute(DownloadJob.makeJobInfo(placementId, true));
                        return;
                    }
                    return;
                }
                if (event.equals(TtmlNode.END)) {
                    Log.d("Vungle", "Cleaning up metadata and assets for placement " + id + " and advertisement " + advertisement.getId());
                    Vungle._instance.storage.saveAndApplyState(advertisement, id, 3);
                    Vungle._instance.playOperations.put(id, false);
                    Vungle._instance.jobRunner.execute(SendReportsJob.makeJobInfo());
                    if (listener != null) {
                        listener.onAdEnd(id, this.succesfulView || this.percentViewed >= 80, value != null && value.equals("isCTAClicked"));
                        return;
                    }
                    return;
                }
                if (event.equals("successfulView")) {
                    this.succesfulView = true;
                    return;
                }
                if (event.startsWith("percentViewed")) {
                    String[] tokens = event.split(":");
                    if (tokens.length == 2) {
                        String percentString = tokens[1];
                        this.percentViewed = Integer.parseInt(percentString);
                    }
                }
            }

            @Override // com.vungle.warren.presenter.AdvertisementPresenter.EventListener
            public void onError(Throwable throwable) {
                Vungle._instance.storage.saveAndApplyState(advertisement, id, 4);
                Vungle._instance.playOperations.put(id, false);
                if (listener != null) {
                    listener.onError(id, throwable);
                }
            }
        });
        boolean isFlex = advertisement != null && "flexview".equals(advertisement.getTemplateType());
        Intent intent = new Intent(_instance.context, (Class<?>) (isFlex ? VungleFlexViewActivity.class : VungleActivity.class));
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, VungleActivity.PLACEMENT_EXTRA, id);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(_instance.context, intent);
    }

    public static void loadAd(@NonNull String id, @Nullable LoadAdCallback callback) {
        loadAd(id, callback, _instance.publisherDirectDownload);
    }

    public static void loadAd(@NonNull final String id, @Nullable final LoadAdCallback callback, final PublisherDirectDownload pubsDownloadClient) {
        if (!isInitialized()) {
            if (callback != null) {
                callback.onError(id, new VungleException(9));
                return;
            }
            return;
        }
        Placement placement = (Placement) _instance.storage.load(id, Placement.class);
        if (placement == null) {
            if (callback != null) {
                callback.onError(id, new IllegalArgumentException("Placement ID " + id + " is not valid. Please check your configuration on the vungle dashboard."));
                return;
            }
            return;
        }
        if (Boolean.TRUE.equals(_instance.loadOperations.get(id))) {
            if (callback != null) {
                callback.onError(id, new VungleException(8));
                return;
            }
            return;
        }
        final Advertisement advertisement = _instance.storage.findValidAdvertisementForPlacement(placement.getId());
        if (canPlayAd(advertisement)) {
            Log.i(TAG, "found already cached valid adv, calling onAdLoad " + id + " callback ");
            if (placement.isAutoCached()) {
                _instance.initCallback.onAutoCacheAdAvailable(id);
            }
            if (callback != null) {
                callback.onAdLoad(id);
                return;
            }
            return;
        }
        Log.i(TAG, "didn't find cached adv for " + id + " downloading ");
        if (placement.getWakeupTime() > System.currentTimeMillis()) {
            if (callback != null) {
                callback.onError(id, new VungleException(1));
                Log.w(TAG, "Placement " + placement.getId() + " is  snoozed");
            }
            if (placement.isAutoCached()) {
                Log.d(TAG, "Placement " + placement.getId() + " is sleeping rescheduling it ");
                _instance.jobRunner.execute(DownloadJob.makeJobInfo(placement.getId(), true).setDelay(placement.getWakeupTime() - System.currentTimeMillis()));
                return;
            }
            return;
        }
        _instance.loadOperations.put(id, true);
        final DownloadCallback downloadCallback = new DownloadCallback() { // from class: com.vungle.warren.Vungle.5
            @Override // com.vungle.warren.Vungle.DownloadCallback
            public void onDownloadCompleted(File file, String advertisementId) {
                Log.d(Vungle.TAG, "download completed " + id);
                Advertisement advertisement2 = advertisementId == null ? null : (Advertisement) Vungle._instance.storage.load(advertisementId, Advertisement.class);
                Placement placement2 = (Placement) Vungle._instance.storage.load(id, Placement.class);
                if (advertisement2 == null || placement2 == null) {
                    onDownloadFailed(new IllegalStateException("Didn't find adv"), id);
                    return;
                }
                Vungle._instance.storage.saveAndApplyState(advertisement2, id, 1);
                Log.d("Vungle", String.format(Locale.ENGLISH, "Downloaded assets for %s to %s", id, file.getAbsolutePath()));
                FileUtility.printDirectoryTree(file);
                Vungle._instance.loadOperations.put(id, false);
                if (Vungle._instance.headerBiddingCallback != null) {
                    Vungle._instance.headerBiddingCallback.adAvailableForBidToken(id, advertisement2.getBidToken());
                }
                if (placement2.isAutoCached()) {
                    Vungle._instance.initCallback.onAutoCacheAdAvailable(id);
                }
                if (callback != null) {
                    callback.onAdLoad(id);
                }
            }

            @Override // com.vungle.warren.Vungle.DownloadCallback
            public void onDownloadFailed(Throwable throwable, String advertisementId) {
                Advertisement advertisement2 = advertisementId == null ? null : (Advertisement) Vungle._instance.storage.load(advertisementId, Advertisement.class);
                Placement placement2 = (Placement) Vungle._instance.storage.load(id, Placement.class);
                if (advertisement2 != null && placement2 != null) {
                    Vungle._instance.storage.saveAndApplyState(advertisement2, id, 4);
                }
                Log.e("Vungle", "Failed to download assets for " + id + ". Cause:", throwable);
                Vungle._instance.loadOperations.put(id, false);
                if (callback != null) {
                    callback.onError(id, throwable);
                }
            }
        };
        if (advertisement != null && advertisement.getState() == 0) {
            Log.d(TAG, "Found valid adv but not ready - downloading content");
            handler.post(new Runnable() { // from class: com.vungle.warren.Vungle.6
                @Override // java.lang.Runnable
                public void run() {
                    Vungle._instance.downloadAdContent(id, advertisement, pubsDownloadClient, downloadCallback);
                }
            });
            return;
        }
        if (advertisement != null && advertisement.getState() == 1) {
            _instance.storage.saveAndApplyState(advertisement, id, 4);
        }
        Log.d(TAG, "No adv for placement " + placement.getId() + " getting new data ");
        _instance.fetchAdMetadata(id, pubsDownloadClient, downloadCallback, _instance.headerBiddingCallback);
    }

    private static void clearCache() {
        if (isInitialized()) {
            _instance.storage.clearAllData();
            _instance.configure(_instance.initCallback);
        } else {
            Log.e(TAG, "Vungle not initialized");
        }
    }

    private void fetchAdMetadata(final String id, final PublisherDirectDownload pubsDownloadClient, @NonNull final DownloadCallback downloadCallback, final HeaderBiddingCallback bidTokenCallBack) {
        boolean isHeaderBiddingEnable = bidTokenCallBack != null;
        safedk_Call_enqueue_e306c584720f847a912558313ac465e2(VungleApiClient.requestAd(id, isHeaderBiddingEnable), new Callback<JsonObject>() { // from class: com.vungle.warren.Vungle.7
            public static Object safedk_Response_body_cb963e9d0d653612c1acdb1b4b01b3bf(Response p0) {
                Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->body()Ljava/lang/Object;");
                if (!DexBridge.isSDKEnabled("retrofit2")) {
                    return (JsonObject) DexBridge.generateEmptyObject("Lcom/google/gson/JsonObject;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->body()Ljava/lang/Object;");
                Object objBody = p0.body();
                startTimeStats.stopMeasure("Lretrofit2/Response;->body()Ljava/lang/Object;");
                return objBody;
            }

            public static boolean safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(Response p0) {
                Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->isSuccessful()Z");
                if (!DexBridge.isSDKEnabled("retrofit2")) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->isSuccessful()Z");
                boolean zIsSuccessful = p0.isSuccessful();
                startTimeStats.stopMeasure("Lretrofit2/Response;->isSuccessful()Z");
                return zIsSuccessful;
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response == null) {
                    downloadCallback.onDownloadFailed(new VungleException(1), null);
                    return;
                }
                if (!safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(response)) {
                    long retryAfterHeaderValue = VungleApiClient.getRetryAfterHeaderValue(response);
                    Placement tempPlacement = (Placement) Vungle._instance.storage.load(id, Placement.class);
                    if (retryAfterHeaderValue <= 0 || tempPlacement == null || !tempPlacement.isAutoCached()) {
                        Log.e(Vungle.TAG, "Failed to retrieve advertisement information");
                        downloadCallback.onDownloadFailed(new VungleException(2), null);
                        return;
                    } else {
                        Vungle.this.jobRunner.execute(DownloadJob.makeJobInfo(id, true).setDelay(retryAfterHeaderValue));
                        downloadCallback.onDownloadFailed(new VungleException(14), null);
                        return;
                    }
                }
                Placement placement = (Placement) Vungle.this.storage.load(id, Placement.class);
                if (placement == null) {
                    Log.e(Vungle.TAG, "Placement metadata not found for requested advertisement.");
                    downloadCallback.onDownloadFailed(new VungleException(2), null);
                    return;
                }
                JsonObject jsonObject = (JsonObject) safedk_Response_body_cb963e9d0d653612c1acdb1b4b01b3bf(response);
                if (jsonObject != null && jsonObject.has(CampaignUnit.JSON_KEY_ADS) && !jsonObject.get(CampaignUnit.JSON_KEY_ADS).isJsonNull()) {
                    JsonArray ads = jsonObject.getAsJsonArray(CampaignUnit.JSON_KEY_ADS);
                    if (ads == null || ads.size() == 0) {
                        downloadCallback.onDownloadFailed(new VungleException(1), null);
                        return;
                    }
                    JsonObject ad = ads.get(0).getAsJsonObject();
                    try {
                        Advertisement advertisement = new Advertisement(ad);
                        if (bidTokenCallBack != null) {
                            bidTokenCallBack.onBidTokenAvailable(id, advertisement.getBidToken());
                        }
                        Vungle._instance.storage.saveAndApplyState(advertisement, id, 0);
                        Vungle.this.downloadAdContent(id, advertisement, pubsDownloadClient, downloadCallback);
                        return;
                    } catch (IllegalArgumentException e) {
                        JsonObject admarkup = ad.getAsJsonObject("ad_markup");
                        if (admarkup.has("sleep")) {
                            int sleep = admarkup.get("sleep").getAsInt();
                            placement.snooze(sleep);
                            Vungle.this.storage.save(placement);
                            if (placement.isAutoCached()) {
                                Vungle.this.jobRunner.execute(DownloadJob.makeJobInfo(id, true).setDelay(sleep * 1000));
                            }
                        }
                        downloadCallback.onDownloadFailed(new VungleException(1), null);
                        return;
                    }
                }
                downloadCallback.onDownloadFailed(new VungleError(0), null);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<JsonObject> call, Throwable throwable) {
                downloadCallback.onDownloadFailed(throwable, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadAdContent(final String placementId, final Advertisement advertisement, PublisherDirectDownload pubsDownloadClient, @NonNull final DownloadCallback downloadCallback) {
        DownloadStrategy downloadStrategy = null;
        if (pubsDownloadClient != null && !TextUtils.isEmpty(advertisement.getAdMarketId())) {
            downloadStrategy = new DirectDownloadStrategy(pubsDownloadClient);
        }
        if (downloadStrategy != null) {
            downloadStrategy.isApplicationAvailable(advertisement.getAdMarketId(), new DownloadStrategy.VerificationCallback() { // from class: com.vungle.warren.Vungle.8
                @Override // com.vungle.warren.DownloadStrategy.VerificationCallback
                public void onResult(boolean result) {
                    if (result) {
                        Log.d(Vungle.TAG, "fetchAdMetadata: downloading assets ");
                        Vungle.this.downloadAdAssets(advertisement, downloadCallback, placementId);
                    } else {
                        downloadCallback.onDownloadFailed(new VungleException(5), null);
                    }
                }
            });
        } else {
            downloadAdAssets(advertisement, downloadCallback, placementId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadAdAssets(final Advertisement advertisement, final DownloadCallback downloadCallback, final String placementId) {
        for (Map.Entry<String, String> entry : advertisement.getDownloadableUrls().entrySet()) {
            if (TextUtils.isEmpty(entry.getKey()) || TextUtils.isEmpty(entry.getValue()) || !URLUtil.isValidUrl(entry.getValue())) {
                downloadCallback.onDownloadFailed(new VungleException(11), null);
                Log.e(TAG, "Aborting, Failed to download Ad assets for: " + advertisement.getId());
                return;
            }
        }
        File destinationDir = this.storage.getAdvertisementAssetDirectory(advertisement.getId());
        final int downloadCount = advertisement.getDownloadableUrls().size();
        Downloader.Listener downloadListener = new Downloader.Listener() { // from class: com.vungle.warren.Vungle.9
            private AtomicInteger downloadsComplete = new AtomicInteger(0);

            @Override // com.vungle.warren.network.Downloader.Listener
            public void onComplete(File file) {
                if (this.downloadsComplete.incrementAndGet() == downloadCount) {
                    if (advertisement.getAdType() == 1) {
                        Log.d(Vungle.TAG, "saving MRAID for " + advertisement.getId());
                        advertisement.setMraidAssetDir(file);
                        Vungle._instance.storage.save(advertisement);
                    }
                    downloadCallback.onDownloadCompleted(file.getParentFile(), advertisement.getId());
                }
            }

            @Override // com.vungle.warren.network.Downloader.Listener
            public void onProgress(int progress) {
            }

            @Override // com.vungle.warren.network.Downloader.Listener
            public void onError(Throwable throwable) {
                Log.e(Vungle.TAG, "Download Failed");
                Vungle._instance.storage.saveAndApplyState(advertisement, placementId, 4);
                downloadCallback.onDownloadFailed(throwable, advertisement.getId());
            }
        };
        try {
            for (Map.Entry<String, String> entry2 : advertisement.getDownloadableUrls().entrySet()) {
                File dest = new File(VungleFilesBridge.fileGetPath(destinationDir) + File.separator + entry2.getKey());
                if (URLUtil.isHttpsUrl(entry2.getValue()) || URLUtil.isHttpUrl(entry2.getValue())) {
                    this.downloader.download(entry2.getValue(), dest, downloadListener);
                } else {
                    downloadCallback.onDownloadFailed(new VungleError(10), advertisement.getId());
                }
            }
        } catch (IOException e) {
            downloadCallback.onDownloadFailed(new VungleError(8), advertisement.getId());
            Log.e(TAG, Log.getStackTraceString(e));
        } catch (IllegalStateException e2) {
            downloadCallback.onDownloadFailed(new VungleError(8), advertisement.getId());
            Log.e(TAG, Log.getStackTraceString(e2));
        }
    }

    public static VungleNativeAd getNativeAd(String placementId, PlayAdCallback playAdCallback) {
        return getNativeAd(placementId, playAdCallback, null);
    }

    public static VungleNativeAd getNativeAd(final String placementId, final PlayAdCallback playAdCallback, PublisherDirectDownload pubsDownloadClient) {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized, returned VungleNativeAd = null");
            return null;
        }
        Placement placement = (Placement) _instance.storage.load(placementId, Placement.class);
        if (placement == null) {
            playAdCallback.onError(placementId, new Throwable("No placement for ID " + placementId + " found. Please use a valid placement ID"));
            return null;
        }
        final Advertisement advertisement = _instance.storage.findValidAdvertisementForPlacement(placementId);
        if (advertisement == null) {
            Log.e(TAG, "No Advertisement for ID");
            return null;
        }
        if (!canPlayAd(advertisement)) {
            if (advertisement == null || advertisement.getState() != 1) {
                return null;
            }
            _instance.storage.saveAndApplyState(advertisement, placementId, 4);
            if (!placement.isAutoCached()) {
                return null;
            }
            _instance.jobRunner.execute(DownloadJob.makeJobInfo(placement.getId(), true));
            return null;
        }
        if (Boolean.TRUE.equals(_instance.playOperations.get(placementId)) || Boolean.TRUE.equals(_instance.loadOperations.get(placementId))) {
            playAdCallback.onError(placementId, new VungleException(8));
            return null;
        }
        if (advertisement.getAdType() != 1) {
            playAdCallback.onError(placementId, new Throwable(placementId + " is not an MRAID compatible placement. Please use a valid placement ID"));
            return null;
        }
        DirectDownloadAdapter directDownloadAdapter = null;
        if (pubsDownloadClient != null) {
            directDownloadAdapter = new DirectDownloadAdapter(pubsDownloadClient, advertisement.getAdMarketId());
        }
        _instance.playOperations.put(placementId, true);
        return new VungleNativeView(_instance.context.getApplicationContext(), placementId, directDownloadAdapter, new AdvertisementPresenter.EventListener() { // from class: com.vungle.warren.Vungle.10
            boolean succesfulView = false;
            int percentViewed = -1;

            @Override // com.vungle.warren.presenter.AdvertisementPresenter.EventListener
            public void onNext(String s, String value) {
                if (s.equals("start")) {
                    Vungle._instance.storage.saveAndApplyState(advertisement, placementId, 2);
                    if (playAdCallback != null) {
                        playAdCallback.onAdStart(placementId);
                    }
                    this.percentViewed = 0;
                    Placement placement2 = (Placement) Vungle._instance.storage.load(placementId, Placement.class);
                    if (placement2 != null && placement2.isAutoCached()) {
                        Vungle._instance.jobRunner.execute(DownloadJob.makeJobInfo(placementId, true));
                        return;
                    }
                    return;
                }
                if (s.equals(TtmlNode.END)) {
                    Log.d("Vungle", "Cleaning up metadata and assets for placement " + placementId + " and advertisement " + advertisement.getId());
                    Vungle._instance.storage.saveAndApplyState(advertisement, placementId, 3);
                    Vungle._instance.jobRunner.execute(SendReportsJob.makeJobInfo());
                    Vungle._instance.playOperations.put(placementId, false);
                    if (playAdCallback != null) {
                        playAdCallback.onAdEnd(placementId, this.succesfulView || this.percentViewed >= 80, value != null && value.equals("isCTAClicked"));
                        return;
                    }
                    return;
                }
                if (s.equals("successfulView")) {
                    this.succesfulView = true;
                    return;
                }
                if (s.startsWith("percentViewed")) {
                    String[] tokens = s.split(":");
                    if (tokens.length == 2) {
                        String percentString = tokens[1];
                        this.percentViewed = Integer.parseInt(percentString);
                    }
                }
            }

            @Override // com.vungle.warren.presenter.AdvertisementPresenter.EventListener
            public void onError(Throwable throwable) {
                Vungle._instance.playOperations.put(placementId, false);
                Vungle._instance.storage.saveAndApplyState(advertisement, placementId, 4);
                if (playAdCallback != null) {
                    playAdCallback.onError(placementId, throwable);
                }
            }
        });
    }

    public static Collection<String> getValidPlacements() {
        if (isInitialized()) {
            return _instance.storage.getValidPlacements();
        }
        Log.e(TAG, "Vungle is not initialized return empty placemetns list");
        return Collections.emptyList();
    }

    static void handleApkDirectDownloads(Context context) {
        APKDirectDownloadManager.handleDownload(context);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class Consent {
        private static final /* synthetic */ Consent[] $VALUES = null;
        public static final Consent OPTED_IN = null;
        public static final Consent OPTED_OUT = null;

        static {
            Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/Vungle$Consent;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Vungle$Consent;-><clinit>()V");
            safedk_Vungle$Consent_clinit_0b99d6d7bf020f467b95f2adfeae1ebe();
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle$Consent;-><clinit>()V");
        }

        private Consent(String str, int i) {
            super(str, i);
        }

        public static Consent valueOf(String name) {
            return (Consent) Enum.valueOf(Consent.class, name);
        }

        public static Consent[] values() {
            return (Consent[]) $VALUES.clone();
        }

        static void safedk_Vungle$Consent_clinit_0b99d6d7bf020f467b95f2adfeae1ebe() {
            OPTED_IN = new Consent("OPTED_IN", 0);
            OPTED_OUT = new Consent("OPTED_OUT", 1);
            $VALUES = new Consent[]{OPTED_IN, OPTED_OUT};
        }
    }

    public static void updateConsentStatus(@NonNull Consent status, @NonNull String consentMessageVersion) {
        if (!isDepInit.get()) {
            _instance.tempConsent = status;
            _instance.tempConsentVersion = consentMessageVersion;
            return;
        }
        Cookie gdprConsent = (Cookie) _instance.storage.load(Cookie.CONSENT_COOKIE, Cookie.class);
        if (gdprConsent == null) {
            gdprConsent = new Cookie(Cookie.CONSENT_COOKIE);
        }
        gdprConsent.putValue("consent_status", status == Consent.OPTED_IN ? "opted_in" : "opted_out");
        gdprConsent.putValue("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
        gdprConsent.putValue("consent_source", Values.PUB);
        if (consentMessageVersion == null) {
            consentMessageVersion = "";
        }
        gdprConsent.putValue("consent_message_version", consentMessageVersion);
        _instance.storage.save(gdprConsent);
        _instance.tempConsent = null;
        _instance.tempConsentVersion = null;
    }

    public static Consent getConsentStatus() {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized, consent is null");
            return null;
        }
        Cookie gdprConsent = (Cookie) _instance.storage.load(Cookie.CONSENT_COOKIE, Cookie.class);
        if (gdprConsent != null) {
            return "opted_in".equals(gdprConsent.getString("consent_status")) ? Consent.OPTED_IN : Consent.OPTED_OUT;
        }
        return null;
    }

    public static String getConsentMessageVersion() {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized, please wait initialize or wait until Vungle is intialized to get Consent Message Version");
            return null;
        }
        Cookie gdprConsent = (Cookie) _instance.storage.load(Cookie.CONSENT_COOKIE, Cookie.class);
        if (gdprConsent != null) {
            return gdprConsent.getString("consent_message_version");
        }
        return null;
    }

    public static boolean closeFlexViewAd(@NonNull String placementReferenceId) {
        if (!isInitialized()) {
            Log.e(TAG, "Vungle is not initialized, can't close flex view ad");
            return false;
        }
        Intent broadcast = new Intent("AdvertisementBus");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(broadcast, VungleActivity.PLACEMENT_EXTRA, placementReferenceId);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(broadcast, TJAdUnitConstants.String.COMMAND, "closeFlex");
        safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(_instance.context, broadcast);
        return true;
    }

    public static void setUserLegacyID(String legacyId) {
        if (isInitialized() || isInitializing.get()) {
            VungleApiClient.updateIMEI(legacyId, _instance.shouldTransmitIMEI);
        } else {
            _instance.userIMEI = legacyId;
        }
    }

    public static void setHeaderBiddingCallback(HeaderBiddingCallback headerBiddingCallback) {
        _instance.headerBiddingCallback = headerBiddingCallback;
    }
}
