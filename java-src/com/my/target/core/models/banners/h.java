package com.my.target.core.models.banners;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.aj;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: InterstitialAdPromoBanner.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends d {

    @Nullable
    private ImageData playIcon;

    @Nullable
    private ImageData storeIcon;
    private int style;

    @Nullable
    private aj<VideoData> videoBanner;
    private int footerColor = -39322;
    private int ctaButtonColor = -16733198;
    private int ctaButtonTouchColor = -16746839;
    private int ctaButtonTextColor = -1;

    @NonNull
    private final List<e> interstitialAdCards = new ArrayList();

    @NonNull
    public static h newBanner() {
        return new h();
    }

    private h() {
    }

    public final void setVideoBanner(@Nullable aj<VideoData> videoBanner) {
        this.videoBanner = videoBanner;
    }

    @Nullable
    public final aj<VideoData> getVideoBanner() {
        return this.videoBanner;
    }

    @Nullable
    public final ImageData getPlayIcon() {
        return this.playIcon;
    }

    public final void setPlayIcon(@Nullable ImageData playIcon) {
        this.playIcon = playIcon;
    }

    @Nullable
    public final ImageData getStoreIcon() {
        return this.storeIcon;
    }

    public final void setStoreIcon(@Nullable ImageData storeIcon) {
        this.storeIcon = storeIcon;
    }

    public final void setFooterColor(int footerColor) {
        this.footerColor = footerColor;
    }

    public final void setCtaButtonColor(int ctaButtonColor) {
        this.ctaButtonColor = ctaButtonColor;
    }

    public final void setCtaButtonTouchColor(int ctaButtonTouchColor) {
        this.ctaButtonTouchColor = ctaButtonTouchColor;
    }

    public final void setCtaButtonTextColor(int ctaButtonTextColor) {
        this.ctaButtonTextColor = ctaButtonTextColor;
    }

    public final int getFooterColor() {
        return this.footerColor;
    }

    public final int getCtaButtonColor() {
        return this.ctaButtonColor;
    }

    public final int getCtaButtonTouchColor() {
        return this.ctaButtonTouchColor;
    }

    public final int getCtaButtonTextColor() {
        return this.ctaButtonTextColor;
    }

    @NonNull
    public final List<e> getInterstitialAdCards() {
        return this.interstitialAdCards;
    }

    public final void addInterstitialAdCard(@NonNull e card) {
        this.interstitialAdCards.add(card);
    }

    public final int getStyle() {
        return this.style;
    }

    public final void setStyle(int style) {
        this.style = style;
    }
}
