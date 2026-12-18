package com.google.obf;

import android.annotation.TargetApi;
import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.StrictMode;
import android.provider.Settings;
import android.util.Log;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.UUID;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class gp implements AdsLoader {
    hk.b a;
    private final hk b;
    private final Context c;
    private final he d;
    private final List<AdsLoader.AdsLoadedListener> e;
    private final Map<String, AdsRequest> f;
    private final Map<String, StreamRequest> g;
    private il h;
    private final Object i;
    private ImaSdkSettings j;
    private TestingConfiguration k;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class b {
        public abstract int appVersion();

        public abstract String packageName();

        public static b create(int i, String str) {
            return new gv(i, str);
        }
    }

    public gp(Context context, Uri uri, ImaSdkSettings imaSdkSettings) {
        this(context, uri, imaSdkSettings, null);
        this.b.a();
    }

    public static ViewGroup safedk_AdDisplayContainer_getAdContainer_cc4ddfbc5b8cdbec096ab02ad6ea852e(AdDisplayContainer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->getAdContainer()Landroid/view/ViewGroup;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (ViewGroup) DexBridge.generateEmptyObject("Landroid/view/ViewGroup;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->getAdContainer()Landroid/view/ViewGroup;");
        ViewGroup adContainer = p0.getAdContainer();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->getAdContainer()Landroid/view/ViewGroup;");
        return adContainer;
    }

    public static VideoAdPlayer safedk_AdDisplayContainer_getPlayer_2e2ad4a99db9f01e8de54ef6d778dde7(AdDisplayContainer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->getPlayer()Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->getPlayer()Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;");
        VideoAdPlayer player = p0.getPlayer();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->getPlayer()Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;");
        return player;
    }

    public static void safedk_AdsLoader$AdsLoadedListener_onAdsManagerLoaded_9fc1c0fbfc6c8ff40933ec2c013665e4(AdsLoader.AdsLoadedListener p0, AdsManagerLoadedEvent p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsLoader$AdsLoadedListener;->onAdsManagerLoaded(Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsLoader$AdsLoadedListener;->onAdsManagerLoaded(Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;)V");
            p0.onAdsManagerLoaded(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsLoader$AdsLoadedListener;->onAdsManagerLoaded(Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;)V");
        }
    }

    public static AdDisplayContainer safedk_AdsRequest_getAdDisplayContainer_a0995c16294d0aa7133c8797025e1552(AdsRequest p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;");
        AdDisplayContainer adDisplayContainer = p0.getAdDisplayContainer();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;");
        return adDisplayContainer;
    }

    public static String safedk_AdsRequest_getAdTagUrl_95509d0bec85a4819f12f72a6e2a9704(AdsRequest p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdTagUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdTagUrl()Ljava/lang/String;");
        String adTagUrl = p0.getAdTagUrl();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdTagUrl()Ljava/lang/String;");
        return adTagUrl;
    }

    public static String safedk_AdsRequest_getAdsResponse_b0b28021d013c6e6d0009d96e5bdad8e(AdsRequest p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdsResponse()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdsResponse()Ljava/lang/String;");
        String adsResponse = p0.getAdsResponse();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdsResponse()Ljava/lang/String;");
        return adsResponse;
    }

    public static ImaSdkSettings safedk_ImaSdkFactory_createImaSdkSettings_2b5cee54a15d6b0e2be29994fbc2d868(ImaSdkFactory p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createImaSdkSettings()Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createImaSdkSettings()Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;");
        ImaSdkSettings imaSdkSettingsCreateImaSdkSettings = p0.createImaSdkSettings();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createImaSdkSettings()Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;");
        return imaSdkSettingsCreateImaSdkSettings;
    }

    public static ImaSdkFactory safedk_ImaSdkFactory_getInstance_58aece73bcedec27047a1e00c32e008f() {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->getInstance()Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->getInstance()Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;");
        ImaSdkFactory imaSdkFactory = ImaSdkFactory.getInstance();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->getInstance()Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;");
        return imaSdkFactory;
    }

    public static VideoStreamPlayer safedk_StreamDisplayContainer_getVideoStreamPlayer_aff412928994c1c84b41396948037241(StreamDisplayContainer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/StreamDisplayContainer;->getVideoStreamPlayer()Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/StreamDisplayContainer;->getVideoStreamPlayer()Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;");
        VideoStreamPlayer videoStreamPlayer = p0.getVideoStreamPlayer();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/StreamDisplayContainer;->getVideoStreamPlayer()Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;");
        return videoStreamPlayer;
    }

    public static StreamDisplayContainer safedk_StreamRequest_getStreamDisplayContainer_295fd90a54138d33a43ed6c2753c7815(StreamRequest p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/StreamRequest;->getStreamDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/StreamDisplayContainer;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/StreamRequest;->getStreamDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/StreamDisplayContainer;");
        StreamDisplayContainer streamDisplayContainer = p0.getStreamDisplayContainer();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/StreamRequest;->getStreamDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/StreamDisplayContainer;");
        return streamDisplayContainer;
    }

    public static boolean safedk_TestingConfiguration_forceTvMode_0ede76526fe65ab30ae6a5637c66b0e7(TestingConfiguration p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/TestingConfiguration;->forceTvMode()Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/TestingConfiguration;->forceTvMode()Z");
        boolean zForceTvMode = p0.forceTvMode();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/TestingConfiguration;->forceTvMode()Z");
        return zForceTvMode;
    }

    public static boolean safedk_TestingConfiguration_ignoreStrictModeFalsePositives_9e978352fc6cf167941b2aa39922c4ae(TestingConfiguration p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/TestingConfiguration;->ignoreStrictModeFalsePositives()Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/TestingConfiguration;->ignoreStrictModeFalsePositives()Z");
        boolean zIgnoreStrictModeFalsePositives = p0.ignoreStrictModeFalsePositives();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/TestingConfiguration;->ignoreStrictModeFalsePositives()Z");
        return zIgnoreStrictModeFalsePositives;
    }

    public static AdError.AdErrorCode safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->INVALID_ARGUMENTS:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdError.AdErrorCode) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->INVALID_ARGUMENTS:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        AdError.AdErrorCode adErrorCode = AdError.AdErrorCode.INVALID_ARGUMENTS;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->INVALID_ARGUMENTS:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        return adErrorCode;
    }

    public static AdError.AdErrorType safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->LOAD:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdError.AdErrorType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->LOAD:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        AdError.AdErrorType adErrorType = AdError.AdErrorType.LOAD;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->LOAD:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        return adErrorType;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    private class a extends AsyncTask<String, Void, String> {
        private AdsRequest b;
        private String c;

        public a(AdsRequest adsRequest, String str) {
            this.b = adsRequest;
            this.c = str;
        }

        public static void safedk_AdsRequest_setAdTagUrl_5889e8e514478f7c65efca9f25d20c9e(AdsRequest p0, String p1) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->setAdTagUrl(Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->setAdTagUrl(Ljava/lang/String;)V");
                p0.setAdTagUrl(p1);
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->setAdTagUrl(Ljava/lang/String;)V");
            }
        }

        public static com.google.ads.interactivemedia.v3.impl.data.k safedk_k_create_059f3e70e13765261dc5a09d84c2b323(AdsRequest p0, String p1, String p2, ImaSdkSettings p3, b p4, boolean p5) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/k;->create(Lcom/google/ads/interactivemedia/v3/api/AdsRequest;Ljava/lang/String;Ljava/lang/String;Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;Lcom/google/obf/gp$b;Z)Lcom/google/ads/interactivemedia/v3/impl/data/k;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/k;->create(Lcom/google/ads/interactivemedia/v3/api/AdsRequest;Ljava/lang/String;Ljava/lang/String;Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;Lcom/google/obf/gp$b;Z)Lcom/google/ads/interactivemedia/v3/impl/data/k;");
            com.google.ads.interactivemedia.v3.impl.data.k kVarCreate = com.google.ads.interactivemedia.v3.impl.data.k.create(p0, p1, p2, p3, p4, p5);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/k;->create(Lcom/google/ads/interactivemedia/v3/api/AdsRequest;Ljava/lang/String;Ljava/lang/String;Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;Lcom/google/obf/gp$b;Z)Lcom/google/ads/interactivemedia/v3/impl/data/k;");
            return kVarCreate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... strArr) {
            String string = strArr[0];
            synchronized (gp.this.i) {
                if (gp.this.h == null) {
                    gp.this.h = new il(ik.a("a.3.8.2", gp.this.c));
                }
                if (string != null) {
                    Uri uri = Uri.parse(string);
                    if (gp.this.h.b(uri)) {
                        try {
                            string = gp.this.h.a(uri, gp.this.c).toString();
                        } catch (im e) {
                        }
                    }
                }
            }
            return string;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            safedk_AdsRequest_setAdTagUrl_5889e8e514478f7c65efca9f25d20c9e(this.b, str);
            gp.this.b.b(new hj(hj.b.adsLoader, hj.c.requestAds, this.c, safedk_k_create_059f3e70e13765261dc5a09d84c2b323(this.b, gp.this.c(), gp.this.d(), gp.this.j, gp.this.e(), gp.this.f())));
        }
    }

    public gp(Context context, Uri uri, ImaSdkSettings imaSdkSettings, TestingConfiguration testingConfiguration) {
        this(new hk(context, uri, imaSdkSettings, testingConfiguration), context);
        this.j = imaSdkSettings;
        this.k = testingConfiguration;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    private class c extends AsyncTask<Void, Void, String> {
        private StreamRequest b;
        private String c;
        private String d = "";
        private String e = "";
        private String f = "";

        public c(StreamRequest streamRequest, String str) {
            this.b = streamRequest;
            this.c = str;
        }

        public static com.google.ads.interactivemedia.v3.impl.data.k safedk_k_createFromStreamRequest_a0924467822b0f44628cc60762c4e5d0(StreamRequest p0, String p1, String p2, ImaSdkSettings p3, b p4, boolean p5, String p6, String p7, String p8, String p9) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/k;->createFromStreamRequest(Lcom/google/ads/interactivemedia/v3/api/StreamRequest;Ljava/lang/String;Ljava/lang/String;Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;Lcom/google/obf/gp$b;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/k;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/k;->createFromStreamRequest(Lcom/google/ads/interactivemedia/v3/api/StreamRequest;Ljava/lang/String;Ljava/lang/String;Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;Lcom/google/obf/gp$b;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/k;");
            com.google.ads.interactivemedia.v3.impl.data.k kVarCreateFromStreamRequest = com.google.ads.interactivemedia.v3.impl.data.k.createFromStreamRequest(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/k;->createFromStreamRequest(Lcom/google/ads/interactivemedia/v3/api/StreamRequest;Ljava/lang/String;Ljava/lang/String;Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;Lcom/google/obf/gp$b;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/k;");
            return kVarCreateFromStreamRequest;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(Void... voidArr) {
            String strA;
            synchronized (gp.this.i) {
                if (gp.this.h == null) {
                    gp.this.h = new il(ik.a("a.3.8.2", gp.this.c));
                }
                strA = gp.this.h.a().a(gp.this.c);
            }
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(gp.this.c);
                this.d = advertisingIdInfo.getId();
                this.e = "adid";
                this.f = advertisingIdInfo.isLimitAdTrackingEnabled() ? "1" : "0";
            } catch (Exception e) {
                try {
                    ContentResolver contentResolver = gp.this.c.getContentResolver();
                    this.d = Settings.Secure.getString(contentResolver, "advertising_id");
                    this.e = "uuid";
                    this.f = Settings.Secure.getInt(contentResolver, "limit_ad_tracking") == 0 ? "0" : "1";
                } catch (Settings.SettingNotFoundException e2) {
                    Log.w("IMASDK", "Failed to get advertising ID.");
                    this.d = "";
                    this.e = "";
                    this.f = "";
                }
            }
            return strA;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            gp.this.b.b(new hj(hj.b.adsLoader, hj.c.requestStream, this.c, safedk_k_createFromStreamRequest_a0924467822b0f44628cc60762c4e5d0(this.b, gp.this.c(), gp.this.d(), gp.this.j, gp.this.e(), gp.this.f(), str, this.d, this.e, this.f)));
        }
    }

    public gp(hk hkVar, Context context) {
        this.a = new hk.b() { // from class: com.google.obf.gp.1
            public static AdDisplayContainer safedk_AdsRequest_getAdDisplayContainer_a0995c16294d0aa7133c8797025e1552(AdsRequest p0) {
                Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;");
                if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;");
                AdDisplayContainer adDisplayContainer = p0.getAdDisplayContainer();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;");
                return adDisplayContainer;
            }

            public static ContentProgressProvider safedk_AdsRequest_getContentProgressProvider_24f1455b41df5274d52f7aceac14b391(AdsRequest p0) {
                Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getContentProgressProvider()Lcom/google/ads/interactivemedia/v3/api/player/ContentProgressProvider;");
                if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getContentProgressProvider()Lcom/google/ads/interactivemedia/v3/api/player/ContentProgressProvider;");
                ContentProgressProvider contentProgressProvider = p0.getContentProgressProvider();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getContentProgressProvider()Lcom/google/ads/interactivemedia/v3/api/player/ContentProgressProvider;");
                return contentProgressProvider;
            }

            public static Object safedk_AdsRequest_getUserRequestContext_dc2b77fb06ca687ef7af9267fa3134b5(AdsRequest p0) {
                Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getUserRequestContext()Ljava/lang/Object;");
                if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                    return DexBridge.generateEmptyObject("Ljava/lang/Object;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getUserRequestContext()Ljava/lang/Object;");
                Object userRequestContext = p0.getUserRequestContext();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->getUserRequestContext()Ljava/lang/Object;");
                return userRequestContext;
            }

            public static Object safedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9(StreamRequest p0) {
                Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/StreamRequest;->getUserRequestContext()Ljava/lang/Object;");
                if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                    return DexBridge.generateEmptyObject("Ljava/lang/Object;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/StreamRequest;->getUserRequestContext()Ljava/lang/Object;");
                Object userRequestContext = p0.getUserRequestContext();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/StreamRequest;->getUserRequestContext()Ljava/lang/Object;");
                return userRequestContext;
            }

            @Override // com.google.obf.hk.b
            public void a(String str, hm hmVar, List<Float> list, SortedSet<Float> sortedSet, boolean z) {
                AdsRequest adsRequest = (AdsRequest) gp.this.f.get(str);
                try {
                    gp.this.a(new gr(new gq(str, gp.this.b, hmVar, safedk_AdsRequest_getAdDisplayContainer_a0995c16294d0aa7133c8797025e1552(adsRequest), safedk_AdsRequest_getContentProgressProvider_24f1455b41df5274d52f7aceac14b391(adsRequest), list, sortedSet, gp.this.c, z), safedk_AdsRequest_getUserRequestContext_dc2b77fb06ca687ef7af9267fa3134b5(adsRequest)));
                } catch (AdError e) {
                    gp.this.d.a(new gk(e, safedk_AdsRequest_getUserRequestContext_dc2b77fb06ca687ef7af9267fa3134b5(adsRequest)));
                }
            }

            @Override // com.google.obf.hk.b
            public void a(String str, hm hmVar, String str2, boolean z) {
                StreamRequest streamRequest = (StreamRequest) gp.this.g.get(str);
                try {
                    gp.this.a(new gr(new hr(str, gp.this.b, hmVar, streamRequest, gp.this.c, str2, z), safedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9(streamRequest)));
                } catch (AdError e) {
                    gp.this.d.a(new gk(e, safedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9(streamRequest)));
                }
            }

            @Override // com.google.obf.hk.b
            public void a(String str, AdError.AdErrorType adErrorType, int i, String str2) {
                Object objSafedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9;
                if (gp.this.f.get(str) != null) {
                    objSafedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9 = safedk_AdsRequest_getUserRequestContext_dc2b77fb06ca687ef7af9267fa3134b5((AdsRequest) gp.this.f.get(str));
                } else {
                    objSafedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9 = safedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9((StreamRequest) gp.this.g.get(str));
                }
                gp.this.d.a(new gk(new AdError(adErrorType, i, str2), objSafedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9));
            }

            @Override // com.google.obf.hk.b
            public void a(String str, AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str2) {
                Object objSafedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9;
                if (gp.this.f.get(str) != null) {
                    objSafedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9 = safedk_AdsRequest_getUserRequestContext_dc2b77fb06ca687ef7af9267fa3134b5((AdsRequest) gp.this.f.get(str));
                } else {
                    objSafedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9 = safedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9((StreamRequest) gp.this.g.get(str));
                }
                gp.this.d.a(new gk(new AdError(adErrorType, adErrorCode, str2), objSafedk_StreamRequest_getUserRequestContext_8ff0ae7a22cea2455b3df3664d9721a9));
            }
        };
        this.d = new he();
        this.e = new ArrayList(1);
        this.f = new HashMap();
        this.g = new HashMap();
        this.i = new Object();
        this.b = hkVar;
        this.c = context;
        this.j = safedk_ImaSdkFactory_createImaSdkSettings_2b5cee54a15d6b0e2be29994fbc2d868(safedk_ImaSdkFactory_getInstance_58aece73bcedec27047a1e00c32e008f());
    }

    public void a() {
        this.b.a();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void contentComplete() {
        this.b.b(new hj(hj.b.adsLoader, hj.c.contentComplete, InterstitialTransitionScene.SCENE_WILDCARD));
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void requestAds(AdsRequest adsRequest) {
        a(adsRequest, b());
    }

    void a(AdsRequest adsRequest, String str) {
        if (a(adsRequest)) {
            this.f.put(str, adsRequest);
            this.b.a(this.a, str);
            this.b.a(safedk_AdsRequest_getAdDisplayContainer_a0995c16294d0aa7133c8797025e1552(adsRequest), str);
            new a(adsRequest, str).execute(safedk_AdsRequest_getAdTagUrl_95509d0bec85a4819f12f72a6e2a9704(adsRequest));
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public String requestStream(StreamRequest streamRequest) {
        String strB = b();
        a(streamRequest, strB);
        return strB;
    }

    void a(StreamRequest streamRequest, String str) {
        if (a(streamRequest)) {
            this.g.put(str, streamRequest);
            this.b.a(this.a, str);
            this.b.a(safedk_StreamRequest_getStreamDisplayContainer_295fd90a54138d33a43ed6c2753c7815(streamRequest), str);
            new c(streamRequest, str).execute(new Void[0]);
        }
    }

    private String b() {
        if (this.k == null || !safedk_TestingConfiguration_ignoreStrictModeFalsePositives_9e978352fc6cf167941b2aa39922c4ae(this.k)) {
            return UUID.randomUUID().toString();
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
        String string = UUID.randomUUID().toString();
        StrictMode.setThreadPolicy(threadPolicy);
        return string;
    }

    private boolean a(AdsRequest adsRequest) {
        if (adsRequest == null) {
            this.d.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "AdsRequest cannot be null.")));
            return false;
        }
        AdDisplayContainer adDisplayContainerSafedk_AdsRequest_getAdDisplayContainer_a0995c16294d0aa7133c8797025e1552 = safedk_AdsRequest_getAdDisplayContainer_a0995c16294d0aa7133c8797025e1552(adsRequest);
        if (adDisplayContainerSafedk_AdsRequest_getAdDisplayContainer_a0995c16294d0aa7133c8797025e1552 == null) {
            this.d.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "Ad display container must be provided in the AdsRequest.")));
            return false;
        }
        if (safedk_AdDisplayContainer_getAdContainer_cc4ddfbc5b8cdbec096ab02ad6ea852e(adDisplayContainerSafedk_AdsRequest_getAdDisplayContainer_a0995c16294d0aa7133c8797025e1552) == null) {
            this.d.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "Ad display container must have a UI container.")));
            return false;
        }
        if (this.b.c() != null && this.b.c().b() == hj.a.nativeUi && safedk_AdDisplayContainer_getPlayer_2e2ad4a99db9f01e8de54ef6d778dde7(adDisplayContainerSafedk_AdsRequest_getAdDisplayContainer_a0995c16294d0aa7133c8797025e1552) == null) {
            this.d.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "Ad Player was not provided.")));
            return false;
        }
        if (jc.a(safedk_AdsRequest_getAdTagUrl_95509d0bec85a4819f12f72a6e2a9704(adsRequest)) && jc.a(safedk_AdsRequest_getAdsResponse_b0b28021d013c6e6d0009d96e5bdad8e(adsRequest))) {
            this.d.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "Ad tag url must non-null and non empty.")));
            return false;
        }
        return true;
    }

    private boolean a(StreamRequest streamRequest) {
        if (streamRequest == null) {
            this.d.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "StreamRequest cannot be null.")));
            return false;
        }
        StreamDisplayContainer streamDisplayContainerSafedk_StreamRequest_getStreamDisplayContainer_295fd90a54138d33a43ed6c2753c7815 = safedk_StreamRequest_getStreamDisplayContainer_295fd90a54138d33a43ed6c2753c7815(streamRequest);
        if (streamDisplayContainerSafedk_StreamRequest_getStreamDisplayContainer_295fd90a54138d33a43ed6c2753c7815 == null) {
            this.d.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "Ad display container must be provided in the StreamRequest.")));
            return false;
        }
        if (safedk_StreamDisplayContainer_getVideoStreamPlayer_aff412928994c1c84b41396948037241(streamDisplayContainerSafedk_StreamRequest_getStreamDisplayContainer_295fd90a54138d33a43ed6c2753c7815) == null) {
            this.d.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "Stream requests must specify a player.")));
            return false;
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public ImaSdkSettings getSettings() {
        return this.j;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void addAdsLoadedListener(AdsLoader.AdsLoadedListener adsLoadedListener) {
        this.e.add(adsLoadedListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void removeAdsLoadedListener(AdsLoader.AdsLoadedListener adsLoadedListener) {
        this.e.remove(adsLoadedListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void addAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.d.a(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.d.b(adErrorListener);
    }

    void a(AdsManagerLoadedEvent adsManagerLoadedEvent) {
        Iterator<AdsLoader.AdsLoadedListener> it = this.e.iterator();
        while (it.hasNext()) {
            safedk_AdsLoader$AdsLoadedListener_onAdsManagerLoaded_9fc1c0fbfc6c8ff40933ec2c013665e4(it.next(), adsManagerLoadedEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return String.format("android%s:%s:%s", Build.VERSION.RELEASE, "3.8.2", this.c.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d() {
        if (this.c.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            Log.w("IMASDK", "Host application doesn't have ACCESS_NETWORK_STATE permission");
            return "android:0";
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.c.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo == null ? "android:0" : String.format(Locale.US, "android:%d:%d", Integer.valueOf(activeNetworkInfo.getType()), Integer.valueOf(activeNetworkInfo.getSubtype()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e() {
        ActivityInfo activityInfo;
        PackageManager packageManager = this.c.getPackageManager();
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.ads.interactivemedia.v3")), 65536);
        if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(activityInfo.packageName, 0);
            if (packageInfo != null) {
                return b.create(packageInfo.versionCode, activityInfo.packageName);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(13)
    public boolean f() {
        if (this.k != null && safedk_TestingConfiguration_forceTvMode_0ede76526fe65ab30ae6a5637c66b0e7(this.k)) {
            return true;
        }
        if (Build.VERSION.SDK_INT <= 12) {
            return false;
        }
        UiModeManager uiModeManager = (UiModeManager) this.c.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }
}
