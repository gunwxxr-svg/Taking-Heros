package com.google.obf;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class gs implements ho.b {
    private final String a;
    private hk b;
    private BaseDisplayContainer c;
    private ia d;
    private ib e;
    private Context f;
    private com.google.ads.interactivemedia.v3.impl.data.b g;
    private a h;
    private hm i;

    /* JADX INFO: compiled from: IMASDK */
    private class a implements ia.a {
        private a() {
        }

        @Override // com.google.obf.ia.a
        public void a() {
            gs.this.b.b(new hj(hj.b.videoDisplay, hj.c.skip, gs.this.a));
        }

        @Override // com.google.obf.ia.a
        public void b() {
            gs.this.b.b(new hj(hj.b.videoDisplay, hj.c.skipShown, gs.this.a));
        }

        @Override // com.google.obf.hw.a
        public void c() {
            gs.this.b.b(new hj(hj.b.videoDisplay, hj.c.click, gs.this.a));
        }
    }

    public gs(String str, hm hmVar, hk hkVar, BaseDisplayContainer baseDisplayContainer, Context context) throws AdError {
        if (hmVar.b() != hj.a.nativeUi && hmVar.b() != hj.a.webViewUi) {
            AdError.AdErrorType adErrorTypeSafedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64 = safedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64();
            AdError.AdErrorCode adErrorCodeSafedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99 = safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99();
            String strValueOf = String.valueOf(hmVar.b());
            throw new AdError(adErrorTypeSafedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64, adErrorCodeSafedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99, new StringBuilder(String.valueOf(strValueOf).length() + 50).append("AdsManagerUi is used for an unsupported UI style: ").append(strValueOf).toString());
        }
        this.i = hmVar;
        this.b = hkVar;
        this.f = context;
        this.a = str;
        this.c = baseDisplayContainer;
        this.h = new a();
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

    public static boolean safedk_b_isLinear_6637b29605c31b472c2a7035253f68b0(com.google.ads.interactivemedia.v3.impl.data.b p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/b;->isLinear()Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/b;->isLinear()Z");
        boolean zIsLinear = p0.isLinear();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/b;->isLinear()Z");
        return zIsLinear;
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

    public void a(com.google.ads.interactivemedia.v3.impl.data.b bVar) {
        if (this.g != null) {
            b();
        }
        if (safedk_b_isLinear_6637b29605c31b472c2a7035253f68b0(bVar)) {
            this.g = bVar;
            a((Ad) bVar);
        }
    }

    public void a() {
        if (this.d != null) {
            this.d.b();
            safedk_BaseDisplayContainer_getAdContainer_a65999b57a313d8a072d99b0edaa5d8c(this.c).removeView(this.d.a());
            this.d = null;
            this.b.a(this.a);
        } else if (this.e != null) {
            this.e.b();
        }
        this.g = null;
    }

    public void b() {
        a();
        if (this.e != null) {
            this.e.c();
        }
        this.e = null;
    }

    private void a(Ad ad) {
        if (this.i.b() == hj.a.nativeUi) {
            this.d = new ia(this.f, hz.a(ad), this.b, this.a);
            this.b.a(this.d, this.a);
            this.d.a(this.h);
            ViewGroup viewGroupSafedk_BaseDisplayContainer_getAdContainer_a65999b57a313d8a072d99b0edaa5d8c = safedk_BaseDisplayContainer_getAdContainer_a65999b57a313d8a072d99b0edaa5d8c(this.c);
            View viewA = this.d.a();
            if (viewA != null) {
                viewGroupSafedk_BaseDisplayContainer_getAdContainer_a65999b57a313d8a072d99b0edaa5d8c.addView(viewA);
            }
            this.d.a(ad);
            return;
        }
        this.e = new ib(this.b, safedk_BaseDisplayContainer_getAdContainer_a65999b57a313d8a072d99b0edaa5d8c(this.c));
        this.e.a();
    }

    @Override // com.google.obf.ho.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (this.d != null) {
            this.d.a(videoProgressUpdate);
        }
    }
}
