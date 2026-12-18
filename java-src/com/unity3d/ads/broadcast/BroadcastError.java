package com.unity3d.ads.broadcast;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class BroadcastError {
    private static final /* synthetic */ BroadcastError[] $VALUES = null;
    public static final BroadcastError JSON_ERROR = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/broadcast/BroadcastError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/broadcast/BroadcastError;-><clinit>()V");
        safedk_BroadcastError_clinit_20a16355fbd3ba2a1d32fd5f9234af36();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/broadcast/BroadcastError;-><clinit>()V");
    }

    private BroadcastError(String str, int i) {
        super(str, i);
    }

    public static BroadcastError valueOf(String name) {
        return (BroadcastError) Enum.valueOf(BroadcastError.class, name);
    }

    public static BroadcastError[] values() {
        return (BroadcastError[]) $VALUES.clone();
    }

    static void safedk_BroadcastError_clinit_20a16355fbd3ba2a1d32fd5f9234af36() {
        JSON_ERROR = new BroadcastError("JSON_ERROR", 0);
        $VALUES = new BroadcastError[]{JSON_ERROR};
    }
}
