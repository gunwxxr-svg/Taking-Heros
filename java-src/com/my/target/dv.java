package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.ImageData;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialAdSection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dv extends ak {

    @Nullable
    private ImageData closeIcon;

    @Nullable
    private ImageData playIcon;

    @Nullable
    private com.my.target.core.models.banners.d s;

    @Nullable
    private ImageData storeIcon;
    private int style;

    @Nullable
    private String u;

    @Nullable
    private JSONObject v;

    @NonNull
    private final am r = am.W();
    private boolean t = true;
    private float allowCloseDelay = 0.0f;

    @NonNull
    public static dv i() {
        return new dv();
    }

    private dv() {
        this.clickArea = af.ce;
    }

    @Nullable
    public final com.my.target.core.models.banners.d j() {
        return this.s;
    }

    public final void a(@Nullable com.my.target.core.models.banners.d dVar) {
        this.s = dVar;
    }

    @NonNull
    public final am getVideoSettings() {
        return this.r;
    }

    public final void setCloseIcon(@Nullable ImageData closeIcon) {
        this.closeIcon = closeIcon;
    }

    public final void setPlayIcon(@Nullable ImageData playIcon) {
        this.playIcon = playIcon;
    }

    public final void setStoreIcon(@Nullable ImageData storeIcon) {
        this.storeIcon = storeIcon;
    }

    public final void a(boolean z) {
        this.t = z;
    }

    public final void setAllowCloseDelay(float allowCloseDelay) {
        this.allowCloseDelay = allowCloseDelay;
    }

    public final void setStyle(int style) {
        this.style = style;
    }

    @Nullable
    public final ImageData getCloseIcon() {
        return this.closeIcon;
    }

    @Nullable
    public final ImageData getPlayIcon() {
        return this.playIcon;
    }

    @Nullable
    public final ImageData getStoreIcon() {
        return this.storeIcon;
    }

    public final boolean k() {
        return this.t;
    }

    public final float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    public final int getStyle() {
        return this.style;
    }

    public final void setHtml(@Nullable String html) {
        this.u = html;
    }

    public final void setRawData(@Nullable JSONObject rawData) {
        this.v = rawData;
    }

    @Nullable
    public final String getHtml() {
        return this.u;
    }

    @Nullable
    public final JSONObject getRawData() {
        return this.v;
    }

    @Override // com.my.target.ak
    public final int getBannersCount() {
        return this.s == null ? 0 : 1;
    }
}
