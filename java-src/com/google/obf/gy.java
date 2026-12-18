package com.google.obf;

import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.BaseManager;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
abstract class gy implements BaseManager, hk.d {
    protected final hk a;
    protected final String b;
    protected hu c;
    protected hb d;
    protected hc e;
    protected boolean f = false;
    private final List<AdEvent.AdEventListener> g = new ArrayList(1);
    private final he h = new he();
    private com.google.ads.interactivemedia.v3.impl.data.b i;
    private gi j;

    /* JADX INFO: renamed from: com.google.obf.gy$1, reason: invalid class name */
    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = new int[AdEvent.AdEventType.values().length];

        static {
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_LOADED_bd072c119b5040bb1b1d84d6901b6016())] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_STARTED_26025926dd009c542d5fcbb1658749de())] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_COMPLETED_44ef3bc31912079805f53f65b999fb1f())] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_SKIPPED_e1b75de1befacb3e16c4aa310a354d97())] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_CONTENT_PAUSE_REQUESTED_de54139f1fa53539c394e1be6be0155e())] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_CONTENT_RESUME_REQUESTED_95ec4ea3b666e94a75c0fd27528c9f5c())] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_CLICKED_16ae0a0f006c9714a7c35825ea6eebab())] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_ICON_TAPPED_4c1e2fdec42adad135352f835dfa05f4())] = 8;
            } catch (NoSuchFieldError e8) {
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

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_CLICKED_16ae0a0f006c9714a7c35825ea6eebab() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CLICKED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CLICKED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.CLICKED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CLICKED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            return adEventType;
        }

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_COMPLETED_44ef3bc31912079805f53f65b999fb1f() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.COMPLETED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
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

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_ICON_TAPPED_4c1e2fdec42adad135352f835dfa05f4() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ICON_TAPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ICON_TAPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.ICON_TAPPED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ICON_TAPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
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

        public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_SKIPPED_e1b75de1befacb3e16c4aa310a354d97() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->SKIPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->SKIPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.SKIPPED;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->SKIPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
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
    }

    protected gy(String str, hk hkVar, hm hmVar, BaseDisplayContainer baseDisplayContainer, gi giVar, Context context, boolean z) throws AdError {
        this.b = str;
        this.a = hkVar;
        if (giVar != null) {
            this.j = giVar;
        } else {
            this.j = new gi(str, hkVar, safedk_BaseDisplayContainer_getAdContainer_a65999b57a313d8a072d99b0edaa5d8c(baseDisplayContainer));
        }
        this.j.a(z);
        hkVar.a(this, str);
        this.j.a();
    }

    public static void safedk_AdEvent$AdEventListener_onAdEvent_6211be52809e11f481dcac9f5023c250(AdEvent.AdEventListener p0, AdEvent p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventListener;->onAdEvent(Lcom/google/ads/interactivemedia/v3/api/AdEvent;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventListener;->onAdEvent(Lcom/google/ads/interactivemedia/v3/api/AdEvent;)V");
            p0.onAdEvent(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventListener;->onAdEvent(Lcom/google/ads/interactivemedia/v3/api/AdEvent;)V");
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

    public static boolean safedk_AdsRenderingSettings_getDisableUi_1b9b1603ac4d67ce916e58ee0aedb36b(AdsRenderingSettings p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRenderingSettings;->getDisableUi()Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRenderingSettings;->getDisableUi()Z");
        boolean disableUi = p0.getDisableUi();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRenderingSettings;->getDisableUi()Z");
        return disableUi;
    }

    public static ViewGroup safedk_BaseDisplayContainer_getAdContainer_a65999b57a313d8a072d99b0edaa5d8c(BaseDisplayContainer p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/BaseDisplayContainer;->getAdContainer()Landroid/view/ViewGroup;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (ViewGroup) DexBridge.generateEmptyObject("Landroid/view/ViewGroup;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/BaseDisplayContainer;->getAdContainer()Landroid/view/ViewGroup;");
        ViewGroup adContainer = p0.getAdContainer();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/BaseDisplayContainer;->getAdContainer()Landroid/view/ViewGroup;");
        return adContainer;
    }

    public static boolean safedk_VideoProgressUpdate_equals_e9012243cc3a36fdadb97c3d1c931f13(VideoProgressUpdate p0, Object p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->equals(Ljava/lang/Object;)Z");
        return zEquals;
    }

    public static float safedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e(VideoProgressUpdate p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getCurrentTime()F");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getCurrentTime()F");
        float currentTime = p0.getCurrentTime();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getCurrentTime()F");
        return currentTime;
    }

    public static String safedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d(com.google.ads.interactivemedia.v3.impl.data.b p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/b;->getClickThruUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/b;->getClickThruUrl()Ljava/lang/String;");
        String clickThruUrl = p0.getClickThruUrl();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/b;->getClickThruUrl()Ljava/lang/String;");
        return clickThruUrl;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_COMPLETED_44ef3bc31912079805f53f65b999fb1f() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.COMPLETED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_SKIPPED_e1b75de1befacb3e16c4aa310a354d97() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->SKIPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->SKIPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.SKIPPED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->SKIPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static VideoProgressUpdate safedk_getSField_VideoProgressUpdate_VIDEO_TIME_NOT_READY_60b9190afe561fcaf8ad8339132d4a68() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        VideoProgressUpdate videoProgressUpdate = VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        return videoProgressUpdate;
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public abstract boolean isCustomPlaybackUsed();

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void init() {
        init(null);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void init(AdsRenderingSettings adsRenderingSettings) {
        HashMap map = new HashMap();
        map.put("adsRenderingSettings", adsRenderingSettings == null ? new gt() : adsRenderingSettings);
        if (this.e != null) {
            VideoProgressUpdate videoProgressUpdateA = this.e.a();
            if (!safedk_VideoProgressUpdate_equals_e9012243cc3a36fdadb97c3d1c931f13(videoProgressUpdateA, safedk_getSField_VideoProgressUpdate_VIDEO_TIME_NOT_READY_60b9190afe561fcaf8ad8339132d4a68())) {
                double dSafedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e = safedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e(videoProgressUpdateA);
                Log.d("IMASDK", new StringBuilder(68).append("AdsManager.init -> Setting contentStartTime ").append(dSafedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e).toString());
                map.put("contentStartTime", Double.valueOf(dSafedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e));
            }
        }
        if (!isCustomPlaybackUsed()) {
            map.put("sdkOwnedPlayer", true);
        }
        this.c.a(adsRenderingSettings != null ? safedk_AdsRenderingSettings_getDisableUi_1b9b1603ac4d67ce916e58ee0aedb36b(adsRenderingSettings) : false);
        this.a.a(adsRenderingSettings);
        this.a.b(new hj(hj.b.adsManager, hj.c.init, this.b, map));
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public VideoProgressUpdate getAdProgress() {
        return this.f ? safedk_getSField_VideoProgressUpdate_VIDEO_TIME_NOT_READY_60b9190afe561fcaf8ad8339132d4a68() : this.c.getAdProgress();
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public Ad getCurrentAd() {
        return this.i;
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void addAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.h.a(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.h.b(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void addAdEventListener(AdEvent.AdEventListener adEventListener) {
        this.g.add(adEventListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void removeAdEventListener(AdEvent.AdEventListener adEventListener) {
        this.g.remove(adEventListener);
    }

    protected void a() {
        this.c.d();
        if (this.e != null) {
            this.e.c();
        }
        this.j.b();
        this.a.c(this.b);
        this.i = null;
    }

    protected void a(hj.c cVar) {
        this.a.b(new hj(hj.b.adsManager, cVar, this.b));
    }

    private void a(AdEvent.AdEventType adEventType) {
        a(adEventType, null);
    }

    private void a(AdEvent.AdEventType adEventType, Map<String, String> map) {
        gl glVar = new gl(adEventType, this.i, map);
        Iterator<AdEvent.AdEventListener> it = this.g.iterator();
        while (it.hasNext()) {
            safedk_AdEvent$AdEventListener_onAdEvent_6211be52809e11f481dcac9f5023c250(it.next(), glVar);
        }
    }

    void a(AdErrorEvent adErrorEvent) {
        this.h.a(adErrorEvent);
    }

    void a(com.google.ads.interactivemedia.v3.impl.data.b bVar) {
        this.i = bVar;
    }

    public void a(hk.c cVar) {
        AdEvent.AdEventType adEventType = cVar.a;
        com.google.ads.interactivemedia.v3.impl.data.b bVar = cVar.b;
        switch (AnonymousClass1.a[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(adEventType)]) {
            case 1:
                a(bVar);
                break;
            case 2:
                if (bVar != null) {
                    a(bVar);
                }
                this.c.a(bVar);
                break;
            case 3:
            case 4:
                this.c.a();
                break;
            case 5:
                if (this.e != null) {
                    this.e.c();
                }
                this.j.c();
                break;
            case 6:
                if (this.e != null) {
                    this.e.b();
                }
                this.j.d();
                break;
            case 7:
                String strSafedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d = safedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d(bVar);
                if (!id.a(strSafedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d)) {
                    this.a.d(strSafedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d);
                }
                break;
            case 8:
                if (!id.a(cVar.f)) {
                    this.a.d(cVar.f);
                }
                break;
        }
        if (cVar.c != null) {
            a(adEventType, cVar.c);
        } else {
            a(adEventType);
        }
        if (adEventType == safedk_getSField_AdEvent$AdEventType_COMPLETED_44ef3bc31912079805f53f65b999fb1f() || adEventType == safedk_getSField_AdEvent$AdEventType_SKIPPED_e1b75de1befacb3e16c4aa310a354d97()) {
            a((com.google.ads.interactivemedia.v3.impl.data.b) null);
        }
    }

    public void a(AdError.AdErrorType adErrorType, int i, String str) {
        a(new gk(new AdError(adErrorType, i, str)));
    }

    public void a(AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str) {
        a(new gk(new AdError(adErrorType, adErrorCode, str)));
    }

    public void a(Map<String, CompanionData> map) {
    }
}
