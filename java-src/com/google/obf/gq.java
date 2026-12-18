package com.google.obf;

import android.content.Context;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class gq extends gy implements AdsManager {
    private List<CompanionData> g;
    private List<Float> h;

    /* JADX INFO: renamed from: com.google.obf.gq$1, reason: invalid class name */
    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] b = new int[AdEvent.AdEventType.values().length];

        static {
            try {
                b[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(safedk_getSField_AdEvent$AdEventType_ALL_ADS_COMPLETED_2a0c4473958d394b94e956f6f5e5bb01())] = 1;
            } catch (NoSuchFieldError e) {
            }
            a = new int[hj.a.values().length];
            try {
                a[hj.a.webViewUi.ordinal()] = 1;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[hj.a.nativeUi.ordinal()] = 2;
            } catch (NoSuchFieldError e3) {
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
    }

    gq(String str, hk hkVar, hm hmVar, BaseDisplayContainer baseDisplayContainer, ContentProgressProvider contentProgressProvider, List<Float> list, SortedSet<Float> sortedSet, Context context, boolean z) throws AdError {
        this(str, hkVar, hmVar, baseDisplayContainer, contentProgressProvider, list, sortedSet, null, null, null, context, z);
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

    public static AdError.AdErrorCode safedk_getSField_AdError$AdErrorCode_PLAYLIST_NO_CONTENT_TRACKING_3cffea1b34f800edee5b35d329370be3() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->PLAYLIST_NO_CONTENT_TRACKING:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdError.AdErrorCode) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->PLAYLIST_NO_CONTENT_TRACKING:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        AdError.AdErrorCode adErrorCode = AdError.AdErrorCode.PLAYLIST_NO_CONTENT_TRACKING;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->PLAYLIST_NO_CONTENT_TRACKING:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        return adErrorCode;
    }

    public static AdError.AdErrorType safedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->PLAY:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdError.AdErrorType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->PLAY:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        AdError.AdErrorType adErrorType = AdError.AdErrorType.PLAY;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->PLAY:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        return adErrorType;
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

    gq(String str, hk hkVar, hm hmVar, BaseDisplayContainer baseDisplayContainer, ContentProgressProvider contentProgressProvider, List<Float> list, SortedSet<Float> sortedSet, hu huVar, hc hcVar, gi giVar, Context context, boolean z) throws AdError {
        super(str, hkVar, hmVar, baseDisplayContainer, giVar, context, z);
        this.h = list;
        if (sortedSet != null && !sortedSet.isEmpty()) {
            if (contentProgressProvider == null) {
                throw new AdError(safedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64(), safedk_getSField_AdError$AdErrorCode_PLAYLIST_NO_CONTENT_TRACKING_3cffea1b34f800edee5b35d329370be3(), "Unable to handle cue points, no content progress provider configured.");
            }
            if (hcVar != null) {
                this.e = hcVar;
            } else {
                this.e = new hc(contentProgressProvider, hmVar.a());
            }
            this.d = new hb(hkVar, sortedSet, str);
            this.e.a(this.d);
            this.e.b();
        }
        if (huVar != null) {
            this.c = huVar;
        } else {
            hj.a aVarB = hmVar.b();
            switch (aVarB) {
                case webViewUi:
                case nativeUi:
                    this.c = new hn(str, hmVar, hkVar, this, (AdDisplayContainer) baseDisplayContainer, context);
                    break;
                default:
                    AdError.AdErrorType adErrorTypeSafedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64 = safedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64();
                    AdError.AdErrorCode adErrorCodeSafedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99 = safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99();
                    String strValueOf = String.valueOf(aVarB.name());
                    throw new AdError(adErrorTypeSafedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64, adErrorCodeSafedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99, strValueOf.length() != 0 ? "UI style not supported: ".concat(strValueOf) : new String("UI style not supported: "));
            }
        }
        addAdErrorListener(this.c);
        hkVar.a(this.c, str);
    }

    @Override // com.google.obf.gy
    protected void a() {
        this.g = null;
        super.a();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void discardAdBreak() {
        a(hj.c.discardAdBreak);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void requestNextAdBreak() {
        if (this.e != null) {
            this.a.b(new hj(hj.b.contentTimeUpdate, hj.c.contentTimeUpdate, this.b, this.e.a()));
            a(hj.c.requestNextAdBreak);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void start() {
        a(hj.c.start);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void pause() {
        a(hj.c.pause);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void resume() {
        a(hj.c.resume);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void skip() {
        a(hj.c.skip);
    }

    @Override // com.google.obf.gy, com.google.ads.interactivemedia.v3.api.BaseManager
    public boolean isCustomPlaybackUsed() {
        return this.c.e();
    }

    private List<CompanionData> getCurrentCompanions() {
        return this.g;
    }

    private void onCompanionRendered(String str) {
        this.a.a(str, this.b);
    }

    private void b(Map<String, CompanionData> map) {
        if (map != null) {
            this.g = jk.a(map.values());
        } else {
            this.g = null;
        }
    }

    @Override // com.google.obf.gy, com.google.obf.hk.d
    public void a(hk.c cVar) {
        AdEvent.AdEventType adEventType = cVar.a;
        switch (AnonymousClass1.b[safedk_AdEvent$AdEventType_ordinal_5f9ef889d4dddfd270fcc03283eef5e8(adEventType)]) {
            case 1:
                a();
                if (!this.f) {
                    a(hj.c.destroy);
                }
                break;
        }
        if (adEventType == safedk_getSField_AdEvent$AdEventType_COMPLETED_44ef3bc31912079805f53f65b999fb1f() || adEventType == safedk_getSField_AdEvent$AdEventType_SKIPPED_e1b75de1befacb3e16c4aa310a354d97()) {
            b(null);
        }
        super.a(cVar);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public List<Float> getAdCuePoints() {
        return this.h;
    }

    @Override // com.google.obf.gy, com.google.obf.hk.d
    public void a(Map<String, CompanionData> map) {
        b(map);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void clicked() {
        this.a.b(new hj(hj.b.adsManager, hj.c.click, this.b));
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void destroy() {
        if (this.e != null) {
            this.e.c();
        }
        a(hj.c.destroy);
        this.f = true;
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
