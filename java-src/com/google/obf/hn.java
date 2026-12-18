package com.google.obf;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hn implements hu {
    private final VideoAdPlayer a;
    private final go b;
    private final gq c;
    private final gs d;
    private final gm e;
    private boolean f;
    private boolean g;

    public hn(String str, hm hmVar, hk hkVar, gq gqVar, AdDisplayContainer adDisplayContainer, Context context) throws AdError {
        this(str, hmVar, hkVar, gqVar, adDisplayContainer, null, null, context);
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

    public static void safedk_VideoAdPlayer_addCallback_1ce114ec00b7a84bbbd4fa372768b0ed(VideoAdPlayer p0, VideoAdPlayer.VideoAdPlayerCallback p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->addCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->addCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;)V");
            p0.addCallback(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->addCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;)V");
        }
    }

    public static VideoProgressUpdate safedk_VideoAdPlayer_getAdProgress_afbd9ed89ae65a73f0b9d556790a0fba(VideoAdPlayer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->getAdProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->getAdProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        VideoProgressUpdate adProgress = p0.getAdProgress();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->getAdProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        return adProgress;
    }

    public static void safedk_VideoAdPlayer_loadAd_38ec4ebf3a116296f255437bbde61c86(VideoAdPlayer p0, String p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->loadAd(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->loadAd(Ljava/lang/String;)V");
            p0.loadAd(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->loadAd(Ljava/lang/String;)V");
        }
    }

    public static void safedk_VideoAdPlayer_pauseAd_707b62b2fba88c944be3146359084226(VideoAdPlayer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->pauseAd()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->pauseAd()V");
            p0.pauseAd();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->pauseAd()V");
        }
    }

    public static void safedk_VideoAdPlayer_playAd_73dffa9ec4c96c5065d017dc90d39b45(VideoAdPlayer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->playAd()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->playAd()V");
            p0.playAd();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->playAd()V");
        }
    }

    public static void safedk_VideoAdPlayer_removeCallback_d176bb3b5b9f0836fb16d00f96d6d666(VideoAdPlayer p0, VideoAdPlayer.VideoAdPlayerCallback p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->removeCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->removeCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;)V");
            p0.removeCallback(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->removeCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;)V");
        }
    }

    public static void safedk_VideoAdPlayer_resumeAd_2aaa4fffd76ee0b7ff57d835c79e5017(VideoAdPlayer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->resumeAd()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->resumeAd()V");
            p0.resumeAd();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->resumeAd()V");
        }
    }

    public static void safedk_VideoAdPlayer_stopAd_7b4ca7df82870c83b3bc5448b8bb089e(VideoAdPlayer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->stopAd()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->stopAd()V");
            p0.stopAd();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer;->stopAd()V");
        }
    }

    public static boolean safedk_b_canDisableUi_809970a5abf77969c972b1abc8da4377(com.google.ads.interactivemedia.v3.impl.data.b p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/b;->canDisableUi()Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/b;->canDisableUi()Z");
        boolean zCanDisableUi = p0.canDisableUi();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/b;->canDisableUi()Z");
        return zCanDisableUi;
    }

    public static void safedk_b_setUiDisabled_0cc70af001426d77fa6928ccd33679bb(com.google.ads.interactivemedia.v3.impl.data.b p0, boolean p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/b;->setUiDisabled(Z)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/b;->setUiDisabled(Z)V");
            p0.setUiDisabled(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/b;->setUiDisabled(Z)V");
        }
    }

    public static String safedk_getField_String_videoUrl_582228ca3469f89f85c67aa3a27e5bdf(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->videoUrl:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->videoUrl:Ljava/lang/String;");
        String str = pObj.videoUrl;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->videoUrl:Ljava/lang/String;");
        return str;
    }

    public static AdError.AdErrorCode safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->INTERNAL_ERROR:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdError.AdErrorCode) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->INTERNAL_ERROR:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        AdError.AdErrorCode adErrorCode = AdError.AdErrorCode.INTERNAL_ERROR;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->INTERNAL_ERROR:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        return adErrorCode;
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

    public hn(String str, hm hmVar, hk hkVar, gq gqVar, AdDisplayContainer adDisplayContainer, go goVar, gs gsVar, Context context) throws AdError {
        this.g = false;
        if (safedk_AdDisplayContainer_getPlayer_2e2ad4a99db9f01e8de54ef6d778dde7(adDisplayContainer) != null) {
            this.a = safedk_AdDisplayContainer_getPlayer_2e2ad4a99db9f01e8de54ef6d778dde7(adDisplayContainer);
            this.f = true;
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.a = new hf(context, safedk_AdDisplayContainer_getAdContainer_cc4ddfbc5b8cdbec096ab02ad6ea852e(adDisplayContainer));
            this.f = false;
        } else {
            throw new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "Ad Player was not provided. SDK-owned ad playback requires API 16+");
        }
        if (goVar != null) {
            this.b = goVar;
        } else {
            this.b = new go(this.a, hmVar.a());
        }
        this.c = gqVar;
        if (gsVar != null) {
            this.d = gsVar;
        } else {
            this.d = new gs(str, hmVar, hkVar, adDisplayContainer, context);
        }
        this.e = new gm(hkVar, str, this.b);
    }

    @Override // com.google.obf.hu
    public void a(boolean z) {
        this.b.a(this.d);
        this.b.a(this.e);
        this.g = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public VideoProgressUpdate getAdProgress() {
        return safedk_VideoAdPlayer_getAdProgress_afbd9ed89ae65a73f0b9d556790a0fba(this.a);
    }

    @Override // com.google.obf.hu
    public boolean a(hj.c cVar, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        switch (cVar) {
            case play:
                safedk_VideoAdPlayer_playAd_73dffa9ec4c96c5065d017dc90d39b45(this.a);
                return true;
            case pause:
                safedk_VideoAdPlayer_pauseAd_707b62b2fba88c944be3146359084226(this.a);
                return true;
            case resume:
                safedk_VideoAdPlayer_resumeAd_2aaa4fffd76ee0b7ff57d835c79e5017(this.a);
                return true;
            case load:
                if (lVar != null && safedk_getField_String_videoUrl_582228ca3469f89f85c67aa3a27e5bdf(lVar) != null) {
                    safedk_VideoAdPlayer_loadAd_38ec4ebf3a116296f255437bbde61c86(this.a, safedk_getField_String_videoUrl_582228ca3469f89f85c67aa3a27e5bdf(lVar));
                } else {
                    this.c.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99(), "Load message must contain video url.")));
                }
                return true;
            case startTracking:
                this.b.b();
                return true;
            case stopTracking:
                this.b.c();
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.obf.hu
    public boolean b(hj.c cVar, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        switch (cVar) {
            case showVideo:
                if (!this.f) {
                    ((hp) this.a).a();
                }
                safedk_VideoAdPlayer_addCallback_1ce114ec00b7a84bbbd4fa372768b0ed(this.a, this.e);
                return true;
            case hide:
                if (!this.f) {
                    ((hp) this.a).b();
                }
                safedk_VideoAdPlayer_removeCallback_d176bb3b5b9f0836fb16d00f96d6d666(this.a, this.e);
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.obf.hu
    public void a(com.google.ads.interactivemedia.v3.impl.data.b bVar) {
        if (this.g && safedk_b_canDisableUi_809970a5abf77969c972b1abc8da4377(bVar)) {
            safedk_b_setUiDisabled_0cc70af001426d77fa6928ccd33679bb(bVar, true);
        } else {
            safedk_b_setUiDisabled_0cc70af001426d77fa6928ccd33679bb(bVar, false);
            this.d.a(bVar);
        }
    }

    @Override // com.google.obf.hu
    public void a() {
        safedk_VideoAdPlayer_stopAd_7b4ca7df82870c83b3bc5448b8bb089e(this.a);
        this.d.a();
    }

    @Override // com.google.obf.hu
    public void b() {
    }

    @Override // com.google.obf.hu
    public void c() {
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public void onAdError(AdErrorEvent adErrorEvent) {
        this.d.a();
    }

    @Override // com.google.obf.hu
    public void d() {
        Log.d("SDK_DEBUG", "Destroying NativeVideoDisplay");
        this.b.c();
        this.b.b(this.d);
        this.b.b(this.e);
        this.d.b();
        safedk_VideoAdPlayer_removeCallback_d176bb3b5b9f0836fb16d00f96d6d666(this.a, this.e);
        if (this.a instanceof hp) {
            ((hp) this.a).c();
        }
    }

    @Override // com.google.obf.hu
    public boolean e() {
        return this.f;
    }
}
