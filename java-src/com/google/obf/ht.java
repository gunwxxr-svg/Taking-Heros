package com.google.obf;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class ht implements VideoStreamPlayer.VideoStreamPlayerCallback, ho.b, hu {
    private VideoStreamPlayer a;
    private hk b;
    private final hr c;
    private hc d;
    private gs e;
    private String f;
    private String g;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    static abstract class a {
        a() {
        }

        abstract String TXXX();

        public static a create(String str) {
            return new gw(str);
        }
    }

    public ht(String str, hm hmVar, hk hkVar, hr hrVar, StreamDisplayContainer streamDisplayContainer, String str2, Context context) throws AdError {
        this(str, hmVar, hkVar, hrVar, streamDisplayContainer, str2, null, null, context);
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

    public static void safedk_VideoStreamPlayer_addCallback_a27b1489abde21fe32cf583fe9a60817(VideoStreamPlayer p0, VideoStreamPlayer.VideoStreamPlayerCallback p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->addCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer$VideoStreamPlayerCallback;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->addCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer$VideoStreamPlayerCallback;)V");
            p0.addCallback(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->addCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer$VideoStreamPlayerCallback;)V");
        }
    }

    public static VideoProgressUpdate safedk_VideoStreamPlayer_getContentProgress_5650e28e95210db603315b6362110b50(VideoStreamPlayer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->getContentProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->getContentProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        VideoProgressUpdate contentProgress = p0.getContentProgress();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->getContentProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        return contentProgress;
    }

    public static void safedk_VideoStreamPlayer_loadUrl_be0da9e3410455846a2ca7b488c09c42(VideoStreamPlayer p0, String p1, List p2) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->loadUrl(Ljava/lang/String;Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->loadUrl(Ljava/lang/String;Ljava/util/List;)V");
            p0.loadUrl(p1, p2);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->loadUrl(Ljava/lang/String;Ljava/util/List;)V");
        }
    }

    public static void safedk_VideoStreamPlayer_onAdBreakEnded_3f7959848ead9d4ab6f7672520448e72(VideoStreamPlayer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->onAdBreakEnded()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->onAdBreakEnded()V");
            p0.onAdBreakEnded();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->onAdBreakEnded()V");
        }
    }

    public static void safedk_VideoStreamPlayer_onAdBreakStarted_88234723522c6db05c770098fbdc5a22(VideoStreamPlayer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->onAdBreakStarted()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->onAdBreakStarted()V");
            p0.onAdBreakStarted();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->onAdBreakStarted()V");
        }
    }

    public static void safedk_VideoStreamPlayer_removeCallback_54a37b734d979726c37fffa53165cd83(VideoStreamPlayer p0, VideoStreamPlayer.VideoStreamPlayerCallback p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->removeCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer$VideoStreamPlayerCallback;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->removeCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer$VideoStreamPlayerCallback;)V");
            p0.removeCallback(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer;->removeCallback(Lcom/google/ads/interactivemedia/v3/api/player/VideoStreamPlayer$VideoStreamPlayerCallback;)V");
        }
    }

    public static List safedk_getField_List_subtitles_42ec39dde0544d4fa6ed493aefea1440(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->subtitles:Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->subtitles:Ljava/util/List;");
        List<HashMap<String, String>> list = pObj.subtitles;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->subtitles:Ljava/util/List;");
        return list;
    }

    public static String safedk_getField_String_streamUrl_2cd884743c2dd2c2197293c9e2392881(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->streamUrl:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->streamUrl:Ljava/lang/String;");
        String str = pObj.streamUrl;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->streamUrl:Ljava/lang/String;");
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

    public ht(String str, hm hmVar, hk hkVar, hr hrVar, StreamDisplayContainer streamDisplayContainer, String str2, hc hcVar, gs gsVar, Context context) throws AdError {
        this.a = safedk_StreamDisplayContainer_getVideoStreamPlayer_aff412928994c1c84b41396948037241(streamDisplayContainer);
        if (this.a == null) {
            throw new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INVALID_ARGUMENTS_0fa31d909f574f3e2c21fefc6abdb72b(), "Server-side ad insertion player was not provided.");
        }
        this.c = hrVar;
        this.f = str;
        this.b = hkVar;
        this.g = str2;
        this.d = hcVar;
        if (this.d == null) {
            this.d = new hc(this.a, hmVar.a());
        }
        this.e = gsVar;
        if (this.e == null) {
            try {
                this.e = new gs(str, hmVar, hkVar, streamDisplayContainer, context);
            } catch (AdError e) {
                Log.e("IMASDK", "Error creating ad UI: ", e);
            }
        }
    }

    @Override // com.google.obf.hu
    public void a(boolean z) {
        this.d.a(this.e);
        this.d.a(this);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public VideoProgressUpdate getAdProgress() {
        return safedk_VideoStreamPlayer_getContentProgress_5650e28e95210db603315b6362110b50(this.a);
    }

    @Override // com.google.obf.hu
    public boolean a(hj.c cVar, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        switch (cVar) {
            case loadStream:
                if (lVar != null && safedk_getField_String_streamUrl_2cd884743c2dd2c2197293c9e2392881(lVar) != null) {
                    this.d.b();
                    safedk_VideoStreamPlayer_loadUrl_be0da9e3410455846a2ca7b488c09c42(this.a, a(safedk_getField_String_streamUrl_2cd884743c2dd2c2197293c9e2392881(lVar)), safedk_getField_List_subtitles_42ec39dde0544d4fa6ed493aefea1440(lVar));
                } else {
                    this.c.a(new gk(new AdError(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99(), "Load message must contain video url.")));
                }
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.obf.hu
    public boolean b(hj.c cVar, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        return false;
    }

    @Override // com.google.obf.hu
    public void a(com.google.ads.interactivemedia.v3.impl.data.b bVar) {
        this.e.a(bVar);
    }

    @Override // com.google.obf.hu
    public void a() {
        this.e.a();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public void onAdError(AdErrorEvent adErrorEvent) {
    }

    @Override // com.google.obf.hu
    public void d() {
        Log.d("SDK_DEBUG", "Destroying StreamVideoDisplay");
        g();
        this.a = null;
        this.b = null;
        if (this.d != null) {
            this.d.c();
            this.d.b(this.e);
            this.d.b(this);
        }
        this.d = null;
        this.e.b();
        this.e = null;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer.VideoStreamPlayerCallback
    public void onUserTextReceived(String str) {
        a(hj.c.timedMetadata, a.create(str));
    }

    @Override // com.google.obf.ho.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        a(hj.c.timeupdate, videoProgressUpdate);
    }

    @Override // com.google.obf.hu
    public void b() {
        safedk_VideoStreamPlayer_onAdBreakStarted_88234723522c6db05c770098fbdc5a22(this.a);
    }

    @Override // com.google.obf.hu
    public void c() {
        safedk_VideoStreamPlayer_onAdBreakEnded_3f7959848ead9d4ab6f7672520448e72(this.a);
    }

    @Override // com.google.obf.hu
    public boolean e() {
        return true;
    }

    public void f() {
        safedk_VideoStreamPlayer_addCallback_a27b1489abde21fe32cf583fe9a60817(this.a, this);
    }

    public void g() {
        safedk_VideoStreamPlayer_removeCallback_54a37b734d979726c37fffa53165cd83(this.a, this);
    }

    private void a(hj.c cVar, Object obj) {
        this.b.b(new hj(hj.b.videoDisplay, cVar, this.f, obj));
    }

    public String a(String str) {
        if (str != null && this.g != null && this.g.length() != 0) {
            String strReplaceAll = this.g.trim().replaceAll("\\s+", "");
            if (strReplaceAll.charAt(0) == '?') {
                strReplaceAll = strReplaceAll.substring(1);
            }
            if (strReplaceAll.length() != 0) {
                Map<String, String> mapA = ie.a(Uri.parse(str));
                HashMap map = new HashMap();
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                builderBuildUpon.clearQuery();
                String strValueOf = String.valueOf(strReplaceAll);
                Map<String, String> mapA2 = ie.a(Uri.parse(strValueOf.length() != 0 ? "http://www.dom.com/path?".concat(strValueOf) : new String("http://www.dom.com/path?")));
                map.putAll(mapA2);
                if (!mapA.isEmpty()) {
                    for (String str2 : mapA.keySet()) {
                        if (!mapA2.containsKey(str2)) {
                            map.put(str2, mapA.get(str2));
                        }
                    }
                }
                builderBuildUpon.encodedQuery(ie.a(map));
                return builderBuildUpon.build().toString();
            }
            return str;
        }
        return str;
    }
}
