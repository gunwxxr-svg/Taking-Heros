package com.avocarrot.sdk.nativead.listeners;

import android.support.annotation.NonNull;
import com.avocarrot.sdk.mediation.ResponseStatus;
import com.avocarrot.sdk.nativead.NativeAd;

/* JADX INFO: loaded from: classes4.dex */
public interface NativeAdCallback {
    void onAdClicked(@NonNull NativeAd nativeAd);

    void onAdClosed(@NonNull NativeAd nativeAd);

    void onAdCompleted(@NonNull NativeAd nativeAd);

    void onAdFailed(@NonNull NativeAd nativeAd, @NonNull ResponseStatus responseStatus);

    void onAdLoaded(@NonNull NativeAd nativeAd);

    void onAdOpened(@NonNull NativeAd nativeAd);
}
