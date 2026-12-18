package com.unity3d.ads.request;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class WebRequestError {
    private static final /* synthetic */ WebRequestError[] $VALUES = null;
    public static final WebRequestError MAPPING_HEADERS_FAILED = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/request/WebRequestError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/request/WebRequestError;-><clinit>()V");
        safedk_WebRequestError_clinit_71a60b791ca9d6bd2a627bfc8717bb39();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/request/WebRequestError;-><clinit>()V");
    }

    private WebRequestError(String str, int i) {
        super(str, i);
    }

    public static WebRequestError valueOf(String name) {
        return (WebRequestError) Enum.valueOf(WebRequestError.class, name);
    }

    public static WebRequestError[] values() {
        return (WebRequestError[]) $VALUES.clone();
    }

    static void safedk_WebRequestError_clinit_71a60b791ca9d6bd2a627bfc8717bb39() {
        MAPPING_HEADERS_FAILED = new WebRequestError("MAPPING_HEADERS_FAILED", 0);
        $VALUES = new WebRequestError[]{MAPPING_HEADERS_FAILED};
    }
}
