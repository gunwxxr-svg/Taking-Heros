package com.google.obf;

import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class gm implements VideoAdPlayer.VideoAdPlayerCallback, ho.b {
    private hk a;
    private String b;
    private boolean c = false;
    private boolean d = false;
    private go e;

    public gm(hk hkVar, String str, go goVar) {
        this.a = hkVar;
        this.b = str;
        this.e = goVar;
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

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onPlay() {
        this.d = false;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onPause() {
        this.e.c();
        a(hj.c.pause);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onResume() {
        this.e.b();
        a(hj.c.play);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onEnded() {
        a(hj.c.end);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onError() {
        a(hj.c.error);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer.VideoAdPlayerCallback
    public void onVolumeChanged(int i) {
        if (i == 0 && !this.c) {
            a(hj.c.mute);
            this.c = true;
        }
        if (i != 0 && this.c) {
            a(hj.c.unmute);
            this.c = false;
        }
    }

    @Override // com.google.obf.ho.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (videoProgressUpdate != null && safedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc(videoProgressUpdate) > 0.0f) {
            if (!this.d && safedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e(videoProgressUpdate) > 0.0f) {
                a(hj.c.start);
                this.d = true;
            }
            a(hj.c.timeupdate, videoProgressUpdate);
        }
    }

    void a(hj.c cVar) {
        a(cVar, null);
    }

    void a(hj.c cVar, VideoProgressUpdate videoProgressUpdate) {
        this.a.b(new hj(hj.b.videoDisplay, cVar, this.b, videoProgressUpdate));
    }
}
