package com.avocarrot.sdk.nativead;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import com.avocarrot.sdk.base.Ad;
import com.avocarrot.sdk.nativead.listeners.NativeAdCallback;

/* JADX INFO: loaded from: classes4.dex */
public interface NativeAd extends Ad {
    void destroy();

    @Nullable
    NativeAdView.Attributes getAdViewAttributes();

    @Nullable
    NativeAdView.Builder getAdViewBuilder();

    @Nullable
    NativeAdCallback getCallback();

    @UiThread
    @Nullable
    NativeAdView renderAdView();

    @UiThread
    void renderAdView(@NonNull NativeAdView nativeAdView);

    void setCallback(@Nullable NativeAdCallback nativeAdCallback);
}
