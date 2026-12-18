package com.outfit7.talkingfriends.ad.video.instream.ima;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class VideoPlayerController implements AdErrorEvent.AdErrorListener, AdsLoader.AdsLoadedListener, AdEvent.AdEventListener {
    private String adUrl;
    private AdDisplayContainer mAdDisplayContainer;
    private AdsLoader mAdsLoader;
    private AdsManager mAdsManager;
    private ImaSdkFactory mSdkFactory = safedk_ImaSdkFactory_getInstance_58aece73bcedec27047a1e00c32e008f();
    private O7VideoAdPlayer player;
    private RelativeLayout uiContainer;

    public interface O7VideoAdPlayer extends VideoAdPlayer {
        void adError();

        void adLoaded();

        void adStarted();

        void allAdsCompleted();

        void pauseContent();

        void resumeContent();
    }

    public static void safedk_AdDisplayContainer_setAdContainer_8747f5e2620eba4eb155d524314db579(AdDisplayContainer p0, ViewGroup p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->setAdContainer(Landroid/view/ViewGroup;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->setAdContainer(Landroid/view/ViewGroup;)V");
            p0.setAdContainer(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->setAdContainer(Landroid/view/ViewGroup;)V");
        }
    }

    public static void safedk_AdDisplayContainer_setPlayer_3f570c20a6bba5b242c151f04ee8b7fa(AdDisplayContainer p0, VideoAdPlayer p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->setPlayer(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->setPlayer(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;)V");
            p0.setPlayer(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;->setPlayer(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;)V");
        }
    }

    public static AdError safedk_AdErrorEvent_getError_174661061f65522e3ef2d0462e4a889c(AdErrorEvent p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent;->getError()Lcom/google/ads/interactivemedia/v3/api/AdError;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdError) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent;->getError()Lcom/google/ads/interactivemedia/v3/api/AdError;");
        AdError error = p0.getError();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent;->getError()Lcom/google/ads/interactivemedia/v3/api/AdError;");
        return error;
    }

    public static int safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(AdEvent.AdEventType p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ordinal()I");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ordinal()I");
        int iOrdinal = p0.ordinal();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ordinal()I");
        return iOrdinal;
    }

    public static AdEvent.AdEventType safedk_AdEvent_getType_52bcf76c3016acff69cc1c5ced4fbdd4(AdEvent p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdEvent;->getType()Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent;->getType()Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType type = p0.getType();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent;->getType()Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return type;
    }

    public static void safedk_AdsLoader_addAdErrorListener_f7f12ec2342a62bf879430cb9dda159b(AdsLoader p0, AdErrorEvent.AdErrorListener p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->addAdErrorListener(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->addAdErrorListener(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;)V");
            p0.addAdErrorListener(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->addAdErrorListener(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;)V");
        }
    }

    public static void safedk_AdsLoader_addAdsLoadedListener_0d9c859915d920f390198439398677b8(AdsLoader p0, AdsLoader.AdsLoadedListener p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->addAdsLoadedListener(Lcom/google/ads/interactivemedia/v3/api/AdsLoader$AdsLoadedListener;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->addAdsLoadedListener(Lcom/google/ads/interactivemedia/v3/api/AdsLoader$AdsLoadedListener;)V");
            p0.addAdsLoadedListener(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->addAdsLoadedListener(Lcom/google/ads/interactivemedia/v3/api/AdsLoader$AdsLoadedListener;)V");
        }
    }

    public static void safedk_AdsLoader_contentComplete_2c1216cad4f1d308af6ed183d89babf1(AdsLoader p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->contentComplete()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->contentComplete()V");
            p0.contentComplete();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->contentComplete()V");
        }
    }

    public static void safedk_AdsLoader_requestAds_43b108892a16153f7ffc7bb207e81f6f(AdsLoader p0, AdsRequest p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->requestAds(Lcom/google/ads/interactivemedia/v3/api/AdsRequest;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->requestAds(Lcom/google/ads/interactivemedia/v3/api/AdsRequest;)V");
            p0.requestAds(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsLoader;->requestAds(Lcom/google/ads/interactivemedia/v3/api/AdsRequest;)V");
        }
    }

    public static AdsManager safedk_AdsManagerLoadedEvent_getAdsManager_159b0832b0d4d57294c95c91f0ffc161(AdsManagerLoadedEvent p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;->getAdsManager()Lcom/google/ads/interactivemedia/v3/api/AdsManager;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;->getAdsManager()Lcom/google/ads/interactivemedia/v3/api/AdsManager;");
        AdsManager adsManager = p0.getAdsManager();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsManagerLoadedEvent;->getAdsManager()Lcom/google/ads/interactivemedia/v3/api/AdsManager;");
        return adsManager;
    }

    public static void safedk_AdsManager_addAdErrorListener_33c357c708de572f7547f0774a730792(AdsManager p0, AdErrorEvent.AdErrorListener p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsManager;->addAdErrorListener(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsManager;->addAdErrorListener(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;)V");
            p0.addAdErrorListener(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsManager;->addAdErrorListener(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;)V");
        }
    }

    public static void safedk_AdsManager_addAdEventListener_37dd6289fe5a32b5e704282f127d21ac(AdsManager p0, AdEvent.AdEventListener p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsManager;->addAdEventListener(Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventListener;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsManager;->addAdEventListener(Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventListener;)V");
            p0.addAdEventListener(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsManager;->addAdEventListener(Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventListener;)V");
        }
    }

    public static void safedk_AdsManager_destroy_bed867f75024c8ff41bd35c6818c0da3(AdsManager p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsManager;->destroy()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsManager;->destroy()V");
            p0.destroy();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsManager;->destroy()V");
        }
    }

    public static void safedk_AdsManager_init_65e1985c19b0d89842771119e919ebe0(AdsManager p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsManager;->init()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsManager;->init()V");
            p0.init();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsManager;->init()V");
        }
    }

    public static void safedk_AdsManager_pause_3fbf3910f47693d6d3a15cba2c4ef933(AdsManager p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsManager;->pause()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsManager;->pause()V");
            p0.pause();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsManager;->pause()V");
        }
    }

    public static void safedk_AdsManager_resume_75402a6bccc1d221bb901fa44e6e22f0(AdsManager p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsManager;->resume()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsManager;->resume()V");
            p0.resume();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsManager;->resume()V");
        }
    }

    public static void safedk_AdsManager_start_12138ce7d0a3177e83828fcc1553be93(AdsManager p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsManager;->start()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsManager;->start()V");
            p0.start();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsManager;->start()V");
        }
    }

    public static void safedk_AdsRequest_setAdDisplayContainer_e001cad662aa711b14341c45fa880313(AdsRequest p0, AdDisplayContainer p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->setAdDisplayContainer(Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->setAdDisplayContainer(Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;)V");
            p0.setAdDisplayContainer(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRequest;->setAdDisplayContainer(Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;)V");
        }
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

    public static AdDisplayContainer safedk_ImaSdkFactory_createAdDisplayContainer_c41cad544426cc6b81dcab9efc7d190c(ImaSdkFactory p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;");
        AdDisplayContainer adDisplayContainerCreateAdDisplayContainer = p0.createAdDisplayContainer();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdDisplayContainer()Lcom/google/ads/interactivemedia/v3/api/AdDisplayContainer;");
        return adDisplayContainerCreateAdDisplayContainer;
    }

    public static AdsLoader safedk_ImaSdkFactory_createAdsLoader_2edf7909f1b151f989375a10ca7bd9b7(ImaSdkFactory p0, Context p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdsLoader(Landroid/content/Context;)Lcom/google/ads/interactivemedia/v3/api/AdsLoader;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdsLoader(Landroid/content/Context;)Lcom/google/ads/interactivemedia/v3/api/AdsLoader;");
        AdsLoader adsLoaderCreateAdsLoader = p0.createAdsLoader(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdsLoader(Landroid/content/Context;)Lcom/google/ads/interactivemedia/v3/api/AdsLoader;");
        return adsLoaderCreateAdsLoader;
    }

    public static AdsRequest safedk_ImaSdkFactory_createAdsRequest_fcc34b5d2d7c35e7c3e75e1a2b5584e5(ImaSdkFactory p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdsRequest()Lcom/google/ads/interactivemedia/v3/api/AdsRequest;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdsRequest()Lcom/google/ads/interactivemedia/v3/api/AdsRequest;");
        AdsRequest adsRequestCreateAdsRequest = p0.createAdsRequest();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/ImaSdkFactory;->createAdsRequest()Lcom/google/ads/interactivemedia/v3/api/AdsRequest;");
        return adsRequestCreateAdsRequest;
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

    public VideoPlayerController(Context context, VideoAdPlayer player, RelativeLayout uiContainer, String adUrl) {
        this.mAdsLoader = safedk_ImaSdkFactory_createAdsLoader_2edf7909f1b151f989375a10ca7bd9b7(this.mSdkFactory, context);
        safedk_AdsLoader_addAdErrorListener_f7f12ec2342a62bf879430cb9dda159b(this.mAdsLoader, this);
        safedk_AdsLoader_addAdsLoadedListener_0d9c859915d920f390198439398677b8(this.mAdsLoader, this);
        this.player = (O7VideoAdPlayer) player;
        this.uiContainer = uiContainer;
        this.adUrl = adUrl;
    }

    private void requestAds() {
        requestAds(this.adUrl);
    }

    private void requestAds(String adTagUrl) {
        com.outfit7.funnetworks.util.Logger.debug("==344==", "requestAds = %s", (Object) adTagUrl);
        this.mAdDisplayContainer = safedk_ImaSdkFactory_createAdDisplayContainer_c41cad544426cc6b81dcab9efc7d190c(this.mSdkFactory);
        safedk_AdDisplayContainer_setPlayer_3f570c20a6bba5b242c151f04ee8b7fa(this.mAdDisplayContainer, this.player);
        safedk_AdDisplayContainer_setAdContainer_8747f5e2620eba4eb155d524314db579(this.mAdDisplayContainer, this.uiContainer);
        AdsRequest request = safedk_ImaSdkFactory_createAdsRequest_fcc34b5d2d7c35e7c3e75e1a2b5584e5(this.mSdkFactory);
        safedk_AdsRequest_setAdTagUrl_5889e8e514478f7c65efca9f25d20c9e(request, adTagUrl);
        safedk_AdsRequest_setAdDisplayContainer_e001cad662aa711b14341c45fa880313(request, this.mAdDisplayContainer);
        safedk_AdsLoader_requestAds_43b108892a16153f7ffc7bb207e81f6f(this.mAdsLoader, request);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader.AdsLoadedListener
    public void onAdsManagerLoaded(AdsManagerLoadedEvent adsManagerLoadedEvent) {
        com.outfit7.funnetworks.util.Logger.debug("==344==", "onAdsManagerLoaded = %s", (Object) adsManagerLoadedEvent);
        this.mAdsManager = safedk_AdsManagerLoadedEvent_getAdsManager_159b0832b0d4d57294c95c91f0ffc161(adsManagerLoadedEvent);
        safedk_AdsManager_addAdErrorListener_33c357c708de572f7547f0774a730792(this.mAdsManager, this);
        safedk_AdsManager_addAdEventListener_37dd6289fe5a32b5e704282f127d21ac(this.mAdsManager, this);
        this.player.adLoaded();
    }

    public void initAdsManager() {
        safedk_AdsManager_init_65e1985c19b0d89842771119e919ebe0(this.mAdsManager);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
    public void onAdEvent(AdEvent adEvent) {
        com.outfit7.funnetworks.util.Logger.info("ImaExample", "Event: %s", (Object) safedk_AdEvent_getType_52bcf76c3016acff69cc1c5ced4fbdd4(adEvent));
        com.outfit7.funnetworks.util.Logger.debug("==344==", "onAdEvent = %s", (Object) safedk_AdEvent_getType_52bcf76c3016acff69cc1c5ced4fbdd4(adEvent));
        switch (AnonymousClass1.$SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_AdEvent_getType_52bcf76c3016acff69cc1c5ced4fbdd4(adEvent))]) {
            case 1:
                safedk_AdsManager_start_12138ce7d0a3177e83828fcc1553be93(this.mAdsManager);
                break;
            case 2:
                this.player.pauseContent();
                break;
            case 3:
                this.player.resumeContent();
                break;
            case 4:
                if (this.mAdsManager != null) {
                    safedk_AdsManager_destroy_bed867f75024c8ff41bd35c6818c0da3(this.mAdsManager);
                    this.mAdsManager = null;
                }
                this.player.allAdsCompleted();
                break;
            case 5:
                this.player.adStarted();
                break;
        }
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.video.instream.ima.VideoPlayerController$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType = new int[AdEvent.AdEventType.values().length];

        public static int safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(AdEvent.AdEventType p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ordinal()I");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ordinal()I");
            int iOrdinal = p0.ordinal();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ordinal()I");
            return iOrdinal;
        }

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_ALL_ADS_COMPLETED_2a0c4473958d394b94e956f6f5e5bb01() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ALL_ADS_COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ALL_ADS_COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.ALL_ADS_COMPLETED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ALL_ADS_COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_CONTENT_PAUSE_REQUESTED_de54139f1fa53539c394e1be6be0155e() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_PAUSE_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_PAUSE_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.CONTENT_PAUSE_REQUESTED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_PAUSE_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_CONTENT_RESUME_REQUESTED_95ec4ea3b666e94a75c0fd27528c9f5c() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_RESUME_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_RESUME_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.CONTENT_RESUME_REQUESTED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_RESUME_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_LOADED_bd072c119b5040bb1b1d84d6901b6016() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->LOADED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->LOADED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.LOADED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->LOADED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_STARTED_26025926dd009c542d5fcbb1658749de() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.STARTED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }

        static {
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_LOADED_bd072c119b5040bb1b1d84d6901b6016())] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_CONTENT_PAUSE_REQUESTED_de54139f1fa53539c394e1be6be0155e())] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_CONTENT_RESUME_REQUESTED_95ec4ea3b666e94a75c0fd27528c9f5c())] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_ALL_ADS_COMPLETED_2a0c4473958d394b94e956f6f5e5bb01())] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_STARTED_26025926dd009c542d5fcbb1658749de())] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public void onAdError(AdErrorEvent adErrorEvent) {
        com.outfit7.funnetworks.util.Logger.error("ImaExample", "Ad Error: %s", (Object) safedk_AdErrorEvent_getError_174661061f65522e3ef2d0462e4a889c(adErrorEvent).getMessage());
        com.outfit7.funnetworks.util.Logger.debug("==344==", "onAdError = %s", (Object) safedk_AdErrorEvent_getError_174661061f65522e3ef2d0462e4a889c(adErrorEvent).getMessage());
        this.player.adError();
    }

    public void onContentComplete() {
        safedk_AdsLoader_contentComplete_2c1216cad4f1d308af6ed183d89babf1(this.mAdsLoader);
    }

    public void setContentVideo(String videoPath) {
    }

    public void play() {
        requestAds();
    }

    public void resume() {
        if (this.mAdsManager != null) {
            safedk_AdsManager_resume_75402a6bccc1d221bb901fa44e6e22f0(this.mAdsManager);
        }
    }

    public void pause() {
        if (this.mAdsManager != null) {
            safedk_AdsManager_pause_3fbf3910f47693d6d3a15cba2c4ef933(this.mAdsManager);
        }
    }

    public void quit() {
        if (this.mAdsManager != null) {
            safedk_AdsManager_destroy_bed867f75024c8ff41bd35c6818c0da3(this.mAdsManager);
            this.mAdsManager = null;
        }
    }

    public boolean isSkippable() {
        return this.mAdsManager == null;
    }
}
