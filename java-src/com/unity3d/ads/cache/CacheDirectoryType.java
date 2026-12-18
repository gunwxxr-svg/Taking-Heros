package com.unity3d.ads.cache;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class CacheDirectoryType {
    private static final /* synthetic */ CacheDirectoryType[] $VALUES = null;
    public static final CacheDirectoryType EXTERNAL = null;
    public static final CacheDirectoryType INTERNAL = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/cache/CacheDirectoryType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/cache/CacheDirectoryType;-><clinit>()V");
        safedk_CacheDirectoryType_clinit_9dc5813e5e09327d591a94bc4e2371e9();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/cache/CacheDirectoryType;-><clinit>()V");
    }

    private CacheDirectoryType(String str, int i) {
        super(str, i);
    }

    public static CacheDirectoryType valueOf(String name) {
        return (CacheDirectoryType) Enum.valueOf(CacheDirectoryType.class, name);
    }

    public static CacheDirectoryType[] values() {
        return (CacheDirectoryType[]) $VALUES.clone();
    }

    static void safedk_CacheDirectoryType_clinit_9dc5813e5e09327d591a94bc4e2371e9() {
        EXTERNAL = new CacheDirectoryType("EXTERNAL", 0);
        INTERNAL = new CacheDirectoryType("INTERNAL", 1);
        $VALUES = new CacheDirectoryType[]{EXTERNAL, INTERNAL};
    }
}
