package com.facebook.ads.internal.adapters;

import android.view.View;
import com.facebook.ads.AdError;

/* JADX INFO: loaded from: classes2.dex */
public interface BannerAdapterListener {
    void onBannerAdClicked(e eVar);

    void onBannerAdLoaded(e eVar, View view);

    void onBannerError(e eVar, AdError adError);

    void onBannerLoggingImpression(e eVar);
}
