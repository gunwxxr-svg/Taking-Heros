package com.google.ads.interactivemedia.v3.api.player;

import com.google.obf.iy;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class VideoProgressUpdate {
    public static final VideoProgressUpdate VIDEO_TIME_NOT_READY = null;
    private float currentTime;
    private float duration;

    static {
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><clinit>()V");
            safedk_VideoProgressUpdate_clinit_9c846838c44de4b5226398d283b242bf();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><clinit>()V");
        }
    }

    public VideoProgressUpdate(long j, long j2) {
        this.currentTime = j / 1000.0f;
        this.duration = j2 / 1000.0f;
    }

    public float getCurrentTime() {
        return this.currentTime;
    }

    public float getDuration() {
        return this.duration;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VideoProgressUpdate videoProgressUpdate = (VideoProgressUpdate) obj;
            return Float.floatToIntBits(this.currentTime) == Float.floatToIntBits(videoProgressUpdate.currentTime) && Float.floatToIntBits(this.duration) == Float.floatToIntBits(videoProgressUpdate.duration);
        }
        return false;
    }

    public int hashCode() {
        return iy.a(Float.valueOf(this.currentTime), Float.valueOf(this.duration));
    }

    public String toString() {
        float f = this.currentTime;
        return new StringBuilder(75).append("VideoProgressUpdate [currentTime=").append(f).append(", duration=").append(this.duration).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }

    static void safedk_VideoProgressUpdate_clinit_9c846838c44de4b5226398d283b242bf() {
        VIDEO_TIME_NOT_READY = new VideoProgressUpdate(-1L, -1L);
    }
}
