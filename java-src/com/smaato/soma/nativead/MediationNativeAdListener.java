package com.smaato.soma.nativead;

import com.smaato.soma.ErrorCode;
import com.smaato.soma.internal.nativead.BannerNativeAd;

/* JADX INFO: loaded from: classes5.dex */
public interface MediationNativeAdListener {
    void onAdClicked();

    void onAdLoaded(BannerNativeAd bannerNativeAd);

    void onError(ErrorCode errorCode, String str);

    void onLoggingImpression();
}
