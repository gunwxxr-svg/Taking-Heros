package com.applovin.nativeAds;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinNativeAdService {
    @Deprecated
    boolean hasPreloadedAdForZoneId(String str);

    void loadNativeAds(int i, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener);

    void loadNativeAds(int i, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener);

    void precacheResources(AppLovinNativeAd appLovinNativeAd, AppLovinNativeAdPrecacheListener appLovinNativeAdPrecacheListener);

    @Deprecated
    void preloadAdForZoneId(String str);
}
