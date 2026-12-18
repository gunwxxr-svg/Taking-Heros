package com.google.obf;

import android.content.Context;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.CuePoint;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamManager;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hr extends gy implements StreamManager {
    private final String g;
    private List<CuePoint> h;
    private AdProgressInfo i;

    /* JADX INFO: renamed from: com.google.obf.hr$1, reason: invalid class name */
    /* JADX INFO: compiled from: IMASDK */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = new int[AdEvent.AdEventType.values().length];

        static {
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_AD_BREAK_STARTED_8cacf2fc8bfa250c9f77b8d467be96d0())] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_AD_BREAK_ENDED_010a04944c3aefd5c4c8f6db5513762b())] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_CUEPOINTS_CHANGED_21eec3a83d1ef05e53434d44ba0c071d())] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_AD_PROGRESS_7702273a8dbc335d0a97c80094d831fc())] = 4;
            } catch (NoSuchFieldError e4) {
            }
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

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_AD_BREAK_ENDED_010a04944c3aefd5c4c8f6db5513762b() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_ENDED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_ENDED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.AD_BREAK_ENDED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_ENDED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_AD_BREAK_STARTED_8cacf2fc8bfa250c9f77b8d467be96d0() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.AD_BREAK_STARTED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_AD_PROGRESS_7702273a8dbc335d0a97c80094d831fc() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_PROGRESS:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_PROGRESS:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.AD_PROGRESS;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_PROGRESS:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_CUEPOINTS_CHANGED_21eec3a83d1ef05e53434d44ba0c071d() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CUEPOINTS_CHANGED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CUEPOINTS_CHANGED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.CUEPOINTS_CHANGED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CUEPOINTS_CHANGED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }
    }

    hr(String str, hk hkVar, hm hmVar, StreamRequest streamRequest, Context context, String str2, boolean z) throws AdError {
        this(str, hkVar, hmVar, safedk_StreamRequest_getStreamDisplayContainer_295fd90a54138d33a43ed6c2753c7815(streamRequest), safedk_StreamDisplayContainer_getVideoStreamPlayer_aff412928994c1c84b41396948037241(safedk_StreamRequest_getStreamDisplayContainer_295fd90a54138d33a43ed6c2753c7815(streamRequest)), safedk_StreamRequest_getManifestSuffix_ab382afb6a9bf39cb803aa3fdb494f60(streamRequest), null, null, null, context, str2, z);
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

    public static double safedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a(CuePoint p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/CuePoint;->getEndTime()D");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/CuePoint;->getEndTime()D");
        double endTime = p0.getEndTime();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/CuePoint;->getEndTime()D");
        return endTime;
    }

    public static double safedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0(CuePoint p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/CuePoint;->getStartTime()D");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/CuePoint;->getStartTime()D");
        double startTime = p0.getStartTime();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/CuePoint;->getStartTime()D");
        return startTime;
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

    public static String safedk_StreamRequest_getManifestSuffix_ab382afb6a9bf39cb803aa3fdb494f60(StreamRequest p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/StreamRequest;->getManifestSuffix()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/StreamRequest;->getManifestSuffix()Ljava/lang/String;");
        String manifestSuffix = p0.getManifestSuffix();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/StreamRequest;->getManifestSuffix()Ljava/lang/String;");
        return manifestSuffix;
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

    hr(String str, hk hkVar, hm hmVar, StreamDisplayContainer streamDisplayContainer, ContentProgressProvider contentProgressProvider, String str2, hu huVar, hc hcVar, gi giVar, Context context, String str3, boolean z) throws AdError {
        super(str, hkVar, hmVar, streamDisplayContainer, giVar, context, z);
        this.h = new ArrayList();
        this.g = str3;
        if (huVar != null) {
            this.c = huVar;
        } else {
            this.c = new ht(str, hmVar, hkVar, this, streamDisplayContainer, str2, context);
            ((ht) this.c).f();
        }
        addAdErrorListener(this.c);
        hkVar.a(this.c, str);
    }

    @Override // com.google.obf.gy, com.google.obf.hk.d
    public void a(hk.c cVar) {
        switch (AnonymousClass1.a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(cVar.a)]) {
            case 1:
                this.c.b();
                break;
            case 2:
                this.c.c();
                this.i = null;
                break;
            case 3:
                this.h = cVar.d;
                break;
            case 4:
                this.i = cVar.e;
                break;
        }
        super.a(cVar);
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public String getStreamId() {
        return this.g;
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.BaseManager
    public boolean isCustomPlaybackUsed() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public List<CuePoint> getCuePoints() {
        return Collections.unmodifiableList(this.h);
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public AdProgressInfo getAdProgressInfo() {
        return this.i;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public double getStreamTimeForContentTime(double d) {
        double dSafedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0 = 0.0d;
        double dSafedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a = 0.0d;
        double dSafedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a2 = d;
        for (CuePoint cuePoint : this.h) {
            if (safedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0(cuePoint) > safedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a(cuePoint)) {
                return 0.0d;
            }
            dSafedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0 += safedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0(cuePoint) - dSafedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a;
            if (dSafedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0 <= d) {
                dSafedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a2 += safedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a(cuePoint) - safedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0(cuePoint);
                dSafedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a = safedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a(cuePoint);
            } else {
                return dSafedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a2;
            }
        }
        return dSafedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a2;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public double getContentTimeForStreamTime(double d) {
        double dSafedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0 = d;
        for (CuePoint cuePoint : this.h) {
            if (safedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0(cuePoint) > safedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a(cuePoint)) {
                return 0.0d;
            }
            if (d >= safedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a(cuePoint)) {
                dSafedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0 -= safedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a(cuePoint) - safedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0(cuePoint);
            } else if (d < safedk_CuePoint_getEndTime_8c7f008e8186a7c8d1f47e9a1335724a(cuePoint) && d > safedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0(cuePoint)) {
                dSafedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0 -= d - safedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0(cuePoint);
            }
            dSafedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0 = dSafedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0;
        }
        return dSafedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamManager
    public CuePoint getPreviousCuePointForStreamTime(double d) {
        CuePoint cuePoint = null;
        for (CuePoint cuePoint2 : this.h) {
            if (safedk_CuePoint_getStartTime_94ca67cb173c4b61798fc5763bdab2a0(cuePoint2) >= d) {
                cuePoint2 = cuePoint;
            }
            cuePoint = cuePoint2;
        }
        return cuePoint;
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void destroy() {
        a(hj.c.contentComplete);
        this.f = true;
        a();
    }

    @Override // com.google.obf.gy, com.google.obf.hk.d
    public /* bridge */ /* synthetic */ void a(Map map) {
        super.a((Map<String, CompanionData>) map);
    }

    @Override // com.google.obf.gy, com.google.obf.hk.d
    public /* bridge */ /* synthetic */ void a(AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str) {
        super.a(adErrorType, adErrorCode, str);
    }

    @Override // com.google.obf.gy, com.google.obf.hk.d
    public /* bridge */ /* synthetic */ void a(AdError.AdErrorType adErrorType, int i, String str) {
        super.a(adErrorType, i, str);
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.BaseManager
    public /* bridge */ /* synthetic */ void removeAdEventListener(AdEvent.AdEventListener adEventListener) {
        super.removeAdEventListener(adEventListener);
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.BaseManager
    public /* bridge */ /* synthetic */ void addAdEventListener(AdEvent.AdEventListener adEventListener) {
        super.addAdEventListener(adEventListener);
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.BaseManager
    public /* bridge */ /* synthetic */ void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        super.removeAdErrorListener(adErrorListener);
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.BaseManager
    public /* bridge */ /* synthetic */ void addAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        super.addAdErrorListener(adErrorListener);
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.BaseManager
    public /* bridge */ /* synthetic */ Ad getCurrentAd() {
        return super.getCurrentAd();
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public /* bridge */ /* synthetic */ VideoProgressUpdate getAdProgress() {
        return super.getAdProgress();
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.BaseManager
    public /* bridge */ /* synthetic */ void init(AdsRenderingSettings adsRenderingSettings) {
        super.init(adsRenderingSettings);
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.BaseManager
    public /* bridge */ /* synthetic */ void init() {
        super.init();
    }
}
