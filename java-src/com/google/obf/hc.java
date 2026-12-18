package com.google.obf;

import android.util.Log;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hc extends ho {
    protected final ContentProgressProvider a;

    public hc(ContentProgressProvider contentProgressProvider, long j) {
        super(j);
        this.a = contentProgressProvider;
    }

    public static VideoProgressUpdate safedk_ContentProgressProvider_getContentProgress_15ddbd7fdd6d602d448f1121d85309fc(ContentProgressProvider p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/ContentProgressProvider;->getContentProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/ContentProgressProvider;->getContentProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        VideoProgressUpdate contentProgress = p0.getContentProgress();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/ContentProgressProvider;->getContentProgress()Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        return contentProgress;
    }

    public static VideoProgressUpdate safedk_getSField_VideoProgressUpdate_VIDEO_TIME_NOT_READY_60b9190afe561fcaf8ad8339132d4a68() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        VideoProgressUpdate videoProgressUpdate = VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
        return videoProgressUpdate;
    }

    @Override // com.google.obf.ho
    public VideoProgressUpdate a() {
        VideoProgressUpdate videoProgressUpdateSafedk_ContentProgressProvider_getContentProgress_15ddbd7fdd6d602d448f1121d85309fc = safedk_ContentProgressProvider_getContentProgress_15ddbd7fdd6d602d448f1121d85309fc(this.a);
        if (videoProgressUpdateSafedk_ContentProgressProvider_getContentProgress_15ddbd7fdd6d602d448f1121d85309fc == null) {
            Log.w("IMASDK", "ContentProgressProvider.getContentProgress() is null. Use VideoProgressUpdate.VIDEO_TIME_NOT_READY instead.");
            return safedk_getSField_VideoProgressUpdate_VIDEO_TIME_NOT_READY_60b9190afe561fcaf8ad8339132d4a68();
        }
        return videoProgressUpdateSafedk_ContentProgressProvider_getContentProgress_15ddbd7fdd6d602d448f1121d85309fc;
    }
}
