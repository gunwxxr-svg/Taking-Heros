package com.avocarrot.sdk.nativead;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import com.avocarrot.sdk.base.ActivityPausedCallback;
import com.avocarrot.sdk.base.ActivityResumedCallback;
import com.avocarrot.sdk.nativead.listeners.NativeAdCallback;

/* JADX INFO: loaded from: classes3.dex */
class NativeAdAdSourceWrapper implements NativeAd, ActivityPausedCallback, ActivityResumedCallback {

    @NonNull
    private final NativeAdImpl ad;

    @NonNull
    private final NativeAdSource adSource;

    NativeAdAdSourceWrapper(@NonNull NativeAdImpl ad, @NonNull NativeAdSource adSource) {
        this.ad = ad;
        this.adSource = adSource;
    }

    public void onActivityPaused() {
        this.ad.onActivityPaused();
    }

    public void onActivityResumed() {
        this.ad.onActivityResumed();
    }

    @NonNull
    public String getAdUnitId() {
        return this.ad.getAdUnitId();
    }

    @NonNull
    public Context getContext() {
        return this.ad.getContext();
    }

    @RequiresPermission("android.permission.INTERNET")
    public void reloadAd() {
        this.ad.reloadAd();
    }

    public boolean isReady() {
        return this.ad.isReady();
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    public void renderAdView(@NonNull NativeAdView nativeAdView) {
        this.ad.renderAdView(nativeAdView);
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    @Nullable
    public NativeAdView renderAdView() {
        return this.ad.renderAdView();
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    public void setCallback(@Nullable NativeAdCallback callback) {
        this.ad.setCallback(callback);
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    @Nullable
    public NativeAdCallback getCallback() {
        return this.ad.getCallback();
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    @Nullable
    public NativeAdView.Builder getAdViewBuilder() {
        return this.ad.getAdViewBuilder();
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    @Nullable
    public NativeAdView.Attributes getAdViewAttributes() {
        return this.ad.getAdViewAttributes();
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    public void destroy() {
        this.ad.destroy();
        this.adSource.remove(this.ad.getAdUnitId());
    }
}
