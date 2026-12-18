package com.unity3d.ads.cache;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class CacheEvent {
    private static final /* synthetic */ CacheEvent[] $VALUES = null;
    public static final CacheEvent DOWNLOAD_END = null;
    public static final CacheEvent DOWNLOAD_ERROR = null;
    public static final CacheEvent DOWNLOAD_PROGRESS = null;
    public static final CacheEvent DOWNLOAD_STARTED = null;
    public static final CacheEvent DOWNLOAD_STOPPED = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/cache/CacheEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/cache/CacheEvent;-><clinit>()V");
        safedk_CacheEvent_clinit_40d50b8d43d7cd74d2b898ef1003e40d();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/cache/CacheEvent;-><clinit>()V");
    }

    private CacheEvent(String str, int i) {
        super(str, i);
    }

    public static CacheEvent valueOf(String name) {
        return (CacheEvent) Enum.valueOf(CacheEvent.class, name);
    }

    public static CacheEvent[] values() {
        return (CacheEvent[]) $VALUES.clone();
    }

    static void safedk_CacheEvent_clinit_40d50b8d43d7cd74d2b898ef1003e40d() {
        DOWNLOAD_STARTED = new CacheEvent("DOWNLOAD_STARTED", 0);
        DOWNLOAD_PROGRESS = new CacheEvent("DOWNLOAD_PROGRESS", 1);
        DOWNLOAD_END = new CacheEvent("DOWNLOAD_END", 2);
        DOWNLOAD_STOPPED = new CacheEvent("DOWNLOAD_STOPPED", 3);
        DOWNLOAD_ERROR = new CacheEvent("DOWNLOAD_ERROR", 4);
        $VALUES = new CacheEvent[]{DOWNLOAD_STARTED, DOWNLOAD_PROGRESS, DOWNLOAD_END, DOWNLOAD_STOPPED, DOWNLOAD_ERROR};
    }
}
