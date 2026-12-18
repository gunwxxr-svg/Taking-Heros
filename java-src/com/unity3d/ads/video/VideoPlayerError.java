package com.unity3d.ads.video;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class VideoPlayerError {
    private static final /* synthetic */ VideoPlayerError[] $VALUES = null;
    public static final VideoPlayerError API_LEVEL_ERROR = null;
    public static final VideoPlayerError PREPARE = null;
    public static final VideoPlayerError VIDEOVIEW_NULL = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerError;-><clinit>()V");
        safedk_VideoPlayerError_clinit_85c5f55db0c6c934e722d6ecc176ea64();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerError;-><clinit>()V");
    }

    private VideoPlayerError(String str, int i) {
        super(str, i);
    }

    public static VideoPlayerError valueOf(String name) {
        return (VideoPlayerError) Enum.valueOf(VideoPlayerError.class, name);
    }

    public static VideoPlayerError[] values() {
        return (VideoPlayerError[]) $VALUES.clone();
    }

    static void safedk_VideoPlayerError_clinit_85c5f55db0c6c934e722d6ecc176ea64() {
        VIDEOVIEW_NULL = new VideoPlayerError("VIDEOVIEW_NULL", 0);
        PREPARE = new VideoPlayerError("PREPARE", 1);
        API_LEVEL_ERROR = new VideoPlayerError("API_LEVEL_ERROR", 2);
        $VALUES = new VideoPlayerError[]{VIDEOVIEW_NULL, PREPARE, API_LEVEL_ERROR};
    }
}
