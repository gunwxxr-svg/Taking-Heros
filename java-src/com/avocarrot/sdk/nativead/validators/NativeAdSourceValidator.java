package com.avocarrot.sdk.nativead.validators;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.avocarrot.sdk.base.validators.AdSourceValidator;
import com.avocarrot.sdk.logger.Logger;
import com.avocarrot.sdk.nativead.NativeAd;
import com.avocarrot.sdk.nativead.NativeAdView;

/* JADX INFO: loaded from: classes2.dex */
public class NativeAdSourceValidator implements AdSourceValidator<NativeAd> {

    @Nullable
    private final NativeAdView.Attributes adViewAttributes;

    @Nullable
    private final NativeAdView.Builder adViewBuilder;

    @NonNull
    private final Context context;

    public NativeAdSourceValidator(@NonNull Context context, @Nullable NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes) {
        this.context = context;
        this.adViewBuilder = adViewBuilder;
        this.adViewAttributes = adViewAttributes;
    }

    public boolean isValid(@NonNull NativeAd ad) {
        if (ad.getContext() != this.context) {
            Logger.warn("Ad is already initialized for different context. Possible memory leak may occur.", new String[0]);
            return false;
        }
        if (ad.getAdViewBuilder() != null && this.adViewBuilder != null && ad.getAdViewBuilder() != this.adViewBuilder) {
            Logger.warn("Ad is already initialized with different NativeAdView.Builder.", new String[0]);
            return false;
        }
        if (ad.getAdViewAttributes() != null && this.adViewAttributes != null && ad.getAdViewAttributes() != this.adViewAttributes) {
            Logger.warn("Ad is already initialized with different NativeAdView.Attributes.", new String[0]);
            return false;
        }
        return true;
    }
}
