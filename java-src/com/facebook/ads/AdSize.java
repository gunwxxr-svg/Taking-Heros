package com.facebook.ads;

import com.facebook.ads.internal.protocol.d;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class AdSize implements Serializable {

    @Deprecated
    public static final AdSize BANNER_320_50 = null;
    public static final AdSize BANNER_HEIGHT_50 = null;
    public static final AdSize BANNER_HEIGHT_90 = null;
    public static final AdSize INTERSTITIAL = null;
    public static final AdSize RECTANGLE_HEIGHT_250 = null;
    private final int a;
    private final int b;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdSize;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSize;-><clinit>()V");
            safedk_AdSize_clinit_b995bab7851cd659cc1c91002928e682();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdSize;-><clinit>()V");
        }
    }

    public AdSize(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    private AdSize(d dVar) {
        this.a = dVar.a();
        this.b = dVar.b();
    }

    public static AdSize fromWidthAndHeight(int i, int i2) {
        if (INTERSTITIAL.b == i2 && INTERSTITIAL.a == i) {
            return INTERSTITIAL;
        }
        if (BANNER_320_50.b == i2 && BANNER_320_50.a == i) {
            return BANNER_320_50;
        }
        if (BANNER_HEIGHT_50.b == i2 && BANNER_HEIGHT_50.a == i) {
            return BANNER_HEIGHT_50;
        }
        if (BANNER_HEIGHT_90.b == i2 && BANNER_HEIGHT_90.a == i) {
            return BANNER_HEIGHT_90;
        }
        if (RECTANGLE_HEIGHT_250.b == i2 && RECTANGLE_HEIGHT_250.a == i) {
            return RECTANGLE_HEIGHT_250;
        }
        return null;
    }

    static void safedk_AdSize_clinit_b995bab7851cd659cc1c91002928e682() {
        BANNER_320_50 = new AdSize(d.a);
        INTERSTITIAL = new AdSize(d.b);
        BANNER_HEIGHT_50 = new AdSize(d.c);
        BANNER_HEIGHT_90 = new AdSize(d.d);
        RECTANGLE_HEIGHT_250 = new AdSize(d.e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AdSize adSize = (AdSize) obj;
        return this.a == adSize.a && this.b == adSize.b;
    }

    public int getHeight() {
        return this.b;
    }

    public int getWidth() {
        return this.a;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }

    public d toInternalAdSize() {
        return d.a(this.a, this.b);
    }
}
