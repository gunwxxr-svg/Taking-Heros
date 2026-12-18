package com.smaato.soma.internal.nativead;

import com.facebook.ads.NativeAd;
import com.smaato.soma.mediation.CSMAdFormat;
import java.util.Collection;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public class BannerNativeAd {
    Vector<String> beacons = new Vector<>();
    Vector<String> carouselImagesURLs = new Vector<>();
    String clickToActionText;
    String clickToActionUrl;
    String iconImageUrl;
    private CSMAdFormat mCSMAdFormat;
    NativeAd mFBNativeAd;
    String mainImageUrl;
    private Map<String, String> moatParams;
    float starrating;
    String text;
    String title;

    public Vector<String> getCarouselImagesURLs() {
        return this.carouselImagesURLs;
    }

    public void setBeacons(Vector<String> beacons) {
        this.beacons = beacons;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String title) {
        this.title = title;
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String text) {
        this.text = text;
    }

    public final String getIconImageUrl() {
        return this.iconImageUrl;
    }

    public final void setIconImageUrl(String iconImageUrl) {
        this.iconImageUrl = iconImageUrl;
    }

    public final String getMainImageUrl() {
        return this.mainImageUrl;
    }

    public final void setMainImageUrl(String mainImageUrl) {
        this.mainImageUrl = mainImageUrl;
    }

    public final String getClickToActionUrl() {
        return this.clickToActionUrl;
    }

    public final void setClickToActionUrl(String clickToActionUrl) {
        this.clickToActionUrl = clickToActionUrl;
    }

    public final String getClickToActionText() {
        return this.clickToActionText;
    }

    public final void setClickToActionText(String clickToActionText) {
        this.clickToActionText = clickToActionText;
    }

    public final float getStarrating() {
        return this.starrating;
    }

    public final void setStarrating(float starrating) {
        this.starrating = starrating;
    }

    public final Vector<String> getBeacons() {
        return this.beacons;
    }

    public final void addBeacon(String beacon) {
        this.beacons.add(beacon);
    }

    public final void addCarouselImages(Collection<String> urls) {
        this.carouselImagesURLs.addAll(urls);
    }

    public NativeAd getFBNativeAd() {
        return this.mFBNativeAd;
    }

    public void setFBNativeAd(NativeAd mFBNativeAd) {
        this.mFBNativeAd = mFBNativeAd;
    }

    public CSMAdFormat getCSMAdFormat() {
        return this.mCSMAdFormat;
    }

    public void setCSMAdFormat(CSMAdFormat mCSMAdFormat) {
        this.mCSMAdFormat = mCSMAdFormat;
    }

    public Map<String, String> getMoatParams() {
        return this.moatParams;
    }

    public void setMoatParams(Map<String, String> moatParams) {
        this.moatParams = moatParams;
    }
}
