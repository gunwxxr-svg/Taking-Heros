package com.google.android.gms.ads;

import android.content.Context;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class AdSize {
    public static final int AUTO_HEIGHT = -2;
    public static final AdSize BANNER = null;
    public static final AdSize FLUID = null;
    public static final AdSize FULL_BANNER = null;
    public static final int FULL_WIDTH = -1;
    public static final AdSize LARGE_BANNER = null;
    public static final AdSize LEADERBOARD = null;
    public static final AdSize MEDIUM_RECTANGLE = null;
    public static final AdSize SEARCH = null;
    public static final AdSize SMART_BANNER = null;
    public static final AdSize WIDE_SKYSCRAPER = null;
    public static final AdSize zzup = null;
    private final int zzuq;
    private final int zzur;
    private final String zzus;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdSize;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdSize;-><clinit>()V");
        safedk_AdSize_clinit_c393ca80b55ce319978920380d140685();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdSize;-><clinit>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdSize(int i, int i2) {
        String strValueOf = i == -1 ? "FULL" : String.valueOf(i);
        String strValueOf2 = i2 == -2 ? "AUTO" : String.valueOf(i2);
        this(i, i2, new StringBuilder(String.valueOf(strValueOf).length() + 4 + String.valueOf(strValueOf2).length()).append(strValueOf).append("x").append(strValueOf2).append("_as").toString());
    }

    AdSize(int i, int i2, String str) {
        if (i < 0 && i != -1 && i != -3) {
            throw new IllegalArgumentException(new StringBuilder(37).append("Invalid width for AdSize: ").append(i).toString());
        }
        if (i2 < 0 && i2 != -2 && i2 != -4) {
            throw new IllegalArgumentException(new StringBuilder(38).append("Invalid height for AdSize: ").append(i2).toString());
        }
        this.zzuq = i;
        this.zzur = i2;
        this.zzus = str;
    }

    static void safedk_AdSize_clinit_c393ca80b55ce319978920380d140685() {
        BANNER = new AdSize(FetchService.ACTION_LOGGING, 50, "320x50_mb");
        FULL_BANNER = new AdSize(468, 60, "468x60_as");
        LARGE_BANNER = new AdSize(FetchService.ACTION_LOGGING, 100, "320x100_as");
        LEADERBOARD = new AdSize(728, 90, "728x90_as");
        MEDIUM_RECTANGLE = new AdSize(c.a, 250, "300x250_as");
        WIDE_SKYSCRAPER = new AdSize(GridNativeAdView.MIN_CELL_SIZE_IN_DP, 600, "160x600_as");
        SMART_BANNER = new AdSize(-1, -2, "smart_banner");
        FLUID = new AdSize(-3, -4, "fluid");
        zzup = new AdSize(50, 50, "50x50_mb");
        SEARCH = new AdSize(-3, 0, "search_v2");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdSize)) {
            return false;
        }
        AdSize adSize = (AdSize) obj;
        return this.zzuq == adSize.zzuq && this.zzur == adSize.zzur && this.zzus.equals(adSize.zzus);
    }

    public final int getHeight() {
        return this.zzur;
    }

    public final int getHeightInPixels(Context context) {
        switch (this.zzur) {
            case -4:
            case -3:
                return -1;
            case -2:
                return zzjn.zzc(context.getResources().getDisplayMetrics());
            default:
                zzkb.zzif();
                return zzamu.zza(context, this.zzur);
        }
    }

    public final int getWidth() {
        return this.zzuq;
    }

    public final int getWidthInPixels(Context context) {
        switch (this.zzuq) {
            case -4:
            case -3:
                return -1;
            case -2:
            default:
                zzkb.zzif();
                return zzamu.zza(context, this.zzuq);
            case -1:
                return zzjn.zzb(context.getResources().getDisplayMetrics());
        }
    }

    public final int hashCode() {
        return this.zzus.hashCode();
    }

    public final boolean isAutoHeight() {
        return this.zzur == -2;
    }

    public final boolean isFluid() {
        return this.zzuq == -3 && this.zzur == -4;
    }

    public final boolean isFullWidth() {
        return this.zzuq == -1;
    }

    public final String toString() {
        return this.zzus;
    }
}
