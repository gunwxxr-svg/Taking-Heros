package com.applovin.impl.sdk;

import com.applovin.nativeAds.AppLovinNativeAd;
import com.applovin.nativeAds.AppLovinNativeAdLoadListener;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class dn implements AppLovinNativeAdLoadListener {
    final /* synthetic */ List a;
    final /* synthetic */ AppLovinNativeAdLoadListener b;
    final /* synthetic */ List c;
    final /* synthetic */ dj d;

    dn(dj djVar, List list, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, List list2) {
        this.d = djVar;
        this.a = list;
        this.b = appLovinNativeAdLoadListener;
        this.c = list2;
    }

    @Override // com.applovin.nativeAds.AppLovinNativeAdLoadListener
    public void onNativeAdsFailedToLoad(int i) {
        if (this.b != null) {
            this.b.onNativeAdsFailedToLoad(i);
        }
    }

    @Override // com.applovin.nativeAds.AppLovinNativeAdLoadListener
    public void onNativeAdsLoaded(List<AppLovinNativeAd> list) {
        this.d.c(this.a, new Cdo(this));
    }
}
