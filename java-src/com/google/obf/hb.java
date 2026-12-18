package com.google.obf;

import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.SortedSet;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hb implements ho.b {
    private final SortedSet<Float> a;
    private hk b;
    private String c;
    private float d = 0.0f;

    public hb(hk hkVar, SortedSet<Float> sortedSet, String str) {
        this.b = hkVar;
        this.c = str;
        this.a = sortedSet;
    }

    public static float safedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e(VideoProgressUpdate p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getCurrentTime()F");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getCurrentTime()F");
        float currentTime = p0.getCurrentTime();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getCurrentTime()F");
        return currentTime;
    }

    public static float safedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc(VideoProgressUpdate p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getDuration()F");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getDuration()F");
        float duration = p0.getDuration();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getDuration()F");
        return duration;
    }

    @Override // com.google.obf.ho.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (videoProgressUpdate != null && safedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc(videoProgressUpdate) >= 0.0f) {
            boolean z = !a(safedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e(videoProgressUpdate)).isEmpty();
            this.d = safedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e(videoProgressUpdate);
            if (z) {
                this.b.b(new hj(hj.b.contentTimeUpdate, hj.c.contentTimeUpdate, this.c, videoProgressUpdate));
            }
        }
    }

    private SortedSet<Float> a(float f) {
        return this.d < f ? this.a.subSet(Float.valueOf(this.d), Float.valueOf(f)) : this.a.subSet(Float.valueOf(f), Float.valueOf(this.d));
    }
}
