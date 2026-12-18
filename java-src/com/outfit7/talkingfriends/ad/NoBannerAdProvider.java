package com.outfit7.talkingfriends.ad;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class NoBannerAdProvider extends AdProviderBase {
    public NoBannerAdProvider(BaseAdManager adManager) {
        super(adManager);
        this.name = BaseAdManager.AD_PROVIDER_NO_BANNER;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected View getAdView() {
        return null;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean requestFreshAd() {
        return false;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected BaseAdManager.GridParams newGridParams() {
        return new BaseAdManager.GridParams() { // from class: com.outfit7.talkingfriends.ad.NoBannerAdProvider.1
        };
    }
}
