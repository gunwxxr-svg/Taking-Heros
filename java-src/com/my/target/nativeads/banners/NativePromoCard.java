package com.my.target.nativeads.banners;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import com.my.target.core.models.banners.b;

/* JADX INFO: loaded from: classes3.dex */
public class NativePromoCard {

    @Nullable
    private final String ctaText;

    @Nullable
    private final String description;

    @Nullable
    private final ImageData image;

    @Nullable
    private final String title;

    @NonNull
    static NativePromoCard newCard(@NonNull b nativeAdCard) {
        return new NativePromoCard(nativeAdCard);
    }

    private NativePromoCard(@NonNull b nativeAdCard) {
        if (!TextUtils.isEmpty(nativeAdCard.getTitle())) {
            this.title = nativeAdCard.getTitle();
        } else {
            this.title = null;
        }
        if (!TextUtils.isEmpty(nativeAdCard.getDescription())) {
            this.description = nativeAdCard.getDescription();
        } else {
            this.description = null;
        }
        if (!TextUtils.isEmpty(nativeAdCard.getCtaText())) {
            this.ctaText = nativeAdCard.getCtaText();
        } else {
            this.ctaText = null;
        }
        this.image = nativeAdCard.getImage();
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    public ImageData getImage() {
        return this.image;
    }
}
