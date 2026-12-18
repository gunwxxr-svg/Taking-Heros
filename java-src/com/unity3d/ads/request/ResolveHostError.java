package com.unity3d.ads.request;

import com.google.android.gms.iid.InstanceID;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class ResolveHostError {
    private static final /* synthetic */ ResolveHostError[] $VALUES = null;
    public static final ResolveHostError INVALID_HOST = null;
    public static final ResolveHostError TIMEOUT = null;
    public static final ResolveHostError UNEXPECTED_EXCEPTION = null;
    public static final ResolveHostError UNKNOWN_HOST = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/request/ResolveHostError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/request/ResolveHostError;-><clinit>()V");
        safedk_ResolveHostError_clinit_69e53b3602d4c1a6d6fedba24b617658();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/request/ResolveHostError;-><clinit>()V");
    }

    private ResolveHostError(String str, int i) {
        super(str, i);
    }

    public static ResolveHostError valueOf(String name) {
        return (ResolveHostError) Enum.valueOf(ResolveHostError.class, name);
    }

    public static ResolveHostError[] values() {
        return (ResolveHostError[]) $VALUES.clone();
    }

    static void safedk_ResolveHostError_clinit_69e53b3602d4c1a6d6fedba24b617658() {
        INVALID_HOST = new ResolveHostError("INVALID_HOST", 0);
        UNKNOWN_HOST = new ResolveHostError("UNKNOWN_HOST", 1);
        UNEXPECTED_EXCEPTION = new ResolveHostError("UNEXPECTED_EXCEPTION", 2);
        TIMEOUT = new ResolveHostError(InstanceID.ERROR_TIMEOUT, 3);
        $VALUES = new ResolveHostError[]{INVALID_HOST, UNKNOWN_HOST, UNEXPECTED_EXCEPTION, TIMEOUT};
    }
}
