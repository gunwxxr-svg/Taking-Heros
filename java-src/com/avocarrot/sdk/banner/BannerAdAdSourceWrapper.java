package com.avocarrot.sdk.banner;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.ViewGroup;
import com.avocarrot.sdk.banner.listeners.BannerAdCallback;
import com.avocarrot.sdk.base.AdSource;
import com.avocarrot.sdk.base.AdSourceWrapper;
import com.avocarrot.sdk.mediation.BannerSize;

/* JADX INFO: loaded from: classes.dex */
class BannerAdAdSourceWrapper extends AdSourceWrapper<BannerAd> implements BannerAd {
    BannerAdAdSourceWrapper(@NonNull BannerAd ad, @NonNull AdSource<BannerAd, ? extends BannerAd> adSource) {
        super(ad, adSource);
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    public boolean isAutoRefreshEnabled() {
        return ((BannerAd) this.ad).isAutoRefreshEnabled();
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    public void setAutoRefreshEnabled(boolean enable) {
        ((BannerAd) this.ad).setAutoRefreshEnabled(enable);
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    @Nullable
    public BannerAdCallback getCallback() {
        return ((BannerAd) this.ad).getCallback();
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    public void setCallback(@Nullable BannerAdCallback callback) {
        ((BannerAd) this.ad).setCallback(callback);
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    @NonNull
    public ViewGroup getContainerView() {
        return ((BannerAd) this.ad).getContainerView();
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    @NonNull
    public BannerSize getBannerSize() {
        return ((BannerAd) this.ad).getBannerSize();
    }
}
