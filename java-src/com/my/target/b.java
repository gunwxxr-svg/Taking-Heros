package com.my.target;

import android.support.annotation.NonNull;
import com.my.target.common.CustomParams;
import com.outfit7.funnetworks.grid.GridManager;

/* JADX INFO: compiled from: AdConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final int DEFAULT_VIDEO_QUALITY = 360;
    private int bannersCount;

    @NonNull
    private final String format;
    private final int slotId;

    @NonNull
    private final CustomParams customParams = new CustomParams();
    private long cachePeriod = GridManager.GRID_CHECK_INTERVAL_MILLIS;
    private boolean trackingLocationEnabled = true;
    private boolean trackingEnvironmentEnabled = true;
    private boolean refreshAd = true;
    private boolean autoLoadImages = false;
    private boolean autoLoadVideo = false;
    private int videoQuality = DEFAULT_VIDEO_QUALITY;

    /* JADX INFO: compiled from: AdConfig.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        public static final String f = "standard_320x50";
        public static final String g = "standard_300x250";
        public static final String h = "standard_728x90";
        public static final String i = "fullscreen";
        public static final String j = "fullscreenslider";
        public static final String k = "nativeads";
        public static final String l = "appwall";
        public static final String m = "instreamads";
        public static final String n = "instreamaudioads";
        public static final String o = "showcase";
        public static final String p = "showcaseApps";
        public static final String q = "showcaseGames";
    }

    @NonNull
    public static b newConfig(int slotId, @NonNull String format) {
        return new b(slotId, format);
    }

    public long getCachePeriod() {
        return this.cachePeriod;
    }

    public void setCachePeriod(long cachePeriod) {
        if (cachePeriod < 0) {
            this.cachePeriod = 0L;
        } else {
            this.cachePeriod = cachePeriod;
        }
    }

    @NonNull
    public CustomParams getCustomParams() {
        return this.customParams;
    }

    @NonNull
    public String getFormat() {
        return this.format;
    }

    public int getSlotId() {
        return this.slotId;
    }

    public boolean isAutoLoadImages() {
        return this.autoLoadImages;
    }

    public void setAutoLoadImages(boolean autoLoadImages) {
        this.autoLoadImages = autoLoadImages;
    }

    public boolean isAutoLoadVideo() {
        return this.autoLoadVideo;
    }

    public void setAutoLoadVideo(boolean autoLoadVideo) {
        this.autoLoadVideo = autoLoadVideo;
    }

    public boolean isTrackingEnvironmentEnabled() {
        return this.trackingEnvironmentEnabled;
    }

    public void setTrackingEnvironmentEnabled(boolean trackingEnvironmentEnabled) {
        this.trackingEnvironmentEnabled = trackingEnvironmentEnabled;
    }

    public boolean isTrackingLocationEnabled() {
        return this.trackingLocationEnabled;
    }

    public void setTrackingLocationEnabled(boolean trackingLocationEnabled) {
        this.trackingLocationEnabled = trackingLocationEnabled;
    }

    public int getVideoQuality() {
        return this.videoQuality;
    }

    public void setVideoQuality(int videoQuality) {
        this.videoQuality = videoQuality;
    }

    public boolean isRefreshAd() {
        return this.refreshAd;
    }

    public void setRefreshAd(boolean refreshAd) {
        this.refreshAd = refreshAd;
    }

    public int getBannersCount() {
        return this.bannersCount;
    }

    public void setBannersCount(int bannersCount) {
        this.bannersCount = bannersCount;
    }

    private b(int i, @NonNull String str) {
        this.slotId = i;
        this.format = str;
    }
}
