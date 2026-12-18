package com.unity3d.ads.video;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.vungle.warren.DirectDownloadAdapter;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class VideoPlayerEvent {
    private static final /* synthetic */ VideoPlayerEvent[] $VALUES = null;
    public static final VideoPlayerEvent COMPLETED = null;
    public static final VideoPlayerEvent GENERIC_ERROR = null;
    public static final VideoPlayerEvent ILLEGAL_STATE = null;
    public static final VideoPlayerEvent INFO = null;
    public static final VideoPlayerEvent PAUSE = null;
    public static final VideoPlayerEvent PAUSE_ERROR = null;
    public static final VideoPlayerEvent PLAY = null;
    public static final VideoPlayerEvent PREPARED = null;
    public static final VideoPlayerEvent PREPARE_ERROR = null;
    public static final VideoPlayerEvent PREPARE_TIMEOUT = null;
    public static final VideoPlayerEvent PROGRESS = null;
    public static final VideoPlayerEvent SEEKTO = null;
    public static final VideoPlayerEvent SEEKTO_ERROR = null;
    public static final VideoPlayerEvent STOP = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerEvent;-><clinit>()V");
        safedk_VideoPlayerEvent_clinit_fd04d20aa31c1042ee6c846f31dcd291();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerEvent;-><clinit>()V");
    }

    private VideoPlayerEvent(String str, int i) {
        super(str, i);
    }

    public static VideoPlayerEvent valueOf(String name) {
        return (VideoPlayerEvent) Enum.valueOf(VideoPlayerEvent.class, name);
    }

    public static VideoPlayerEvent[] values() {
        return (VideoPlayerEvent[]) $VALUES.clone();
    }

    static void safedk_VideoPlayerEvent_clinit_fd04d20aa31c1042ee6c846f31dcd291() {
        GENERIC_ERROR = new VideoPlayerEvent("GENERIC_ERROR", 0);
        PROGRESS = new VideoPlayerEvent(DirectDownloadAdapter.PROGRESS, 1);
        INFO = new VideoPlayerEvent("INFO", 2);
        COMPLETED = new VideoPlayerEvent("COMPLETED", 3);
        PREPARED = new VideoPlayerEvent("PREPARED", 4);
        PREPARE_ERROR = new VideoPlayerEvent("PREPARE_ERROR", 5);
        PREPARE_TIMEOUT = new VideoPlayerEvent("PREPARE_TIMEOUT", 6);
        PLAY = new VideoPlayerEvent("PLAY", 7);
        PAUSE_ERROR = new VideoPlayerEvent("PAUSE_ERROR", 8);
        PAUSE = new VideoPlayerEvent("PAUSE", 9);
        SEEKTO_ERROR = new VideoPlayerEvent("SEEKTO_ERROR", 10);
        SEEKTO = new VideoPlayerEvent("SEEKTO", 11);
        STOP = new VideoPlayerEvent("STOP", 12);
        ILLEGAL_STATE = new VideoPlayerEvent("ILLEGAL_STATE", 13);
        $VALUES = new VideoPlayerEvent[]{GENERIC_ERROR, PROGRESS, INFO, COMPLETED, PREPARED, PREPARE_ERROR, PREPARE_TIMEOUT, PLAY, PAUSE_ERROR, PAUSE, SEEKTO_ERROR, SEEKTO, STOP, ILLEGAL_STATE};
    }
}
