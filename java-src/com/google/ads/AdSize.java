package com.google.ads;

import android.content.Context;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class AdSize {
    public static final int AUTO_HEIGHT = -2;
    public static final AdSize BANNER = null;
    public static final int FULL_WIDTH = -1;
    public static final AdSize IAB_BANNER = null;
    public static final AdSize IAB_LEADERBOARD = null;
    public static final AdSize IAB_MRECT = null;
    public static final AdSize IAB_WIDE_SKYSCRAPER = null;
    public static final int LANDSCAPE_AD_HEIGHT = 32;
    public static final int LARGE_AD_HEIGHT = 90;
    public static final int PORTRAIT_AD_HEIGHT = 50;
    public static final AdSize SMART_BANNER = null;
    private final com.google.android.gms.ads.AdSize zzcn;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/AdSize;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/AdSize;-><clinit>()V");
            safedk_AdSize_clinit_43be1591793242feea6df174b7e4d6a9();
            startTimeStats.stopMeasure("Lcom/google/ads/AdSize;-><clinit>()V");
        }
    }

    public AdSize(int i, int i2) {
        this(new com.google.android.gms.ads.AdSize(i, i2));
    }

    private AdSize(int i, int i2, String str) {
        this(new com.google.android.gms.ads.AdSize(i, i2));
    }

    public AdSize(com.google.android.gms.ads.AdSize adSize) {
        this.zzcn = adSize;
    }

    static void safedk_AdSize_clinit_43be1591793242feea6df174b7e4d6a9() {
        SMART_BANNER = new AdSize(-1, -2, "mb");
        BANNER = new AdSize(FetchService.ACTION_LOGGING, 50, "mb");
        IAB_MRECT = new AdSize(c.a, 250, "as");
        IAB_BANNER = new AdSize(468, 60, "as");
        IAB_LEADERBOARD = new AdSize(728, 90, "as");
        IAB_WIDE_SKYSCRAPER = new AdSize(GridNativeAdView.MIN_CELL_SIZE_IN_DP, 600, "as");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AdSize) {
            return this.zzcn.equals(((AdSize) obj).zzcn);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public final AdSize findBestSize(AdSize... adSizeArr) {
        float f;
        AdSize adSize = null;
        if (adSizeArr != null) {
            float f2 = 0.0f;
            int width = getWidth();
            int height = getHeight();
            int length = adSizeArr.length;
            int i = 0;
            while (i < length) {
                AdSize adSize2 = adSizeArr[i];
                int width2 = adSize2.getWidth();
                int height2 = adSize2.getHeight();
                if (isSizeAppropriate(width2, height2)) {
                    f = (width2 * height2) / (width * height);
                    if (f > 1.0f) {
                        f = 1.0f / f;
                    }
                    if (f <= f2) {
                        f = f2;
                        adSize2 = adSize;
                    }
                } else {
                    f = f2;
                    adSize2 = adSize;
                }
                i++;
                f2 = f;
                adSize = adSize2;
            }
        }
        return adSize;
    }

    public final int getHeight() {
        return this.zzcn.getHeight();
    }

    public final int getHeightInPixels(Context context) {
        return this.zzcn.getHeightInPixels(context);
    }

    public final int getWidth() {
        return this.zzcn.getWidth();
    }

    public final int getWidthInPixels(Context context) {
        return this.zzcn.getWidthInPixels(context);
    }

    public final int hashCode() {
        return this.zzcn.hashCode();
    }

    public final boolean isAutoHeight() {
        return this.zzcn.isAutoHeight();
    }

    public final boolean isCustomAdSize() {
        return false;
    }

    public final boolean isFullWidth() {
        return this.zzcn.isFullWidth();
    }

    public final boolean isSizeAppropriate(int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        return ((float) i) <= ((float) width) * 1.25f && ((float) i) >= ((float) width) * 0.8f && ((float) i2) <= ((float) height) * 1.25f && ((float) i2) >= ((float) height) * 0.8f;
    }

    public final String toString() {
        return this.zzcn.toString();
    }
}
