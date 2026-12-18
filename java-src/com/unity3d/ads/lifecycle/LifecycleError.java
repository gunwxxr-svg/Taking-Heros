package com.unity3d.ads.lifecycle;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class LifecycleError {
    private static final /* synthetic */ LifecycleError[] $VALUES = null;
    public static final LifecycleError APPLICATION_NULL = null;
    public static final LifecycleError JSON_ERROR = null;
    public static final LifecycleError LISTENER_NOT_NULL = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/lifecycle/LifecycleError;-><clinit>()V");
        safedk_LifecycleError_clinit_8d7fc2422fa6d828399cfed3d06341bd();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleError;-><clinit>()V");
    }

    private LifecycleError(String str, int i) {
        super(str, i);
    }

    public static LifecycleError valueOf(String name) {
        return (LifecycleError) Enum.valueOf(LifecycleError.class, name);
    }

    public static LifecycleError[] values() {
        return (LifecycleError[]) $VALUES.clone();
    }

    static void safedk_LifecycleError_clinit_8d7fc2422fa6d828399cfed3d06341bd() {
        APPLICATION_NULL = new LifecycleError("APPLICATION_NULL", 0);
        LISTENER_NOT_NULL = new LifecycleError("LISTENER_NOT_NULL", 1);
        JSON_ERROR = new LifecycleError("JSON_ERROR", 2);
        $VALUES = new LifecycleError[]{APPLICATION_NULL, LISTENER_NOT_NULL, JSON_ERROR};
    }
}
