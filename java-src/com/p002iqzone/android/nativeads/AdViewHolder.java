package com.p002iqzone.android.nativeads;

import android.view.View;
import com.p002iqzone.p003postitial.loader.LoadedAd;

/* JADX INFO: loaded from: classes2.dex */
public class AdViewHolder {
    private final View adView;
    private final NativeAdAssets assets;
    private final LoadedAd loadedAd;

    public AdViewHolder(View adView, NativeAdAssets assets, LoadedAd loadedAd) {
        this.loadedAd = loadedAd;
        this.adView = adView;
        this.assets = assets;
    }

    public View getAdView() {
        return this.adView;
    }

    public NativeAdAssets getAssets() {
        return this.assets;
    }

    public LoadedAd getLoadedAd() {
        return this.loadedAd;
    }
}
