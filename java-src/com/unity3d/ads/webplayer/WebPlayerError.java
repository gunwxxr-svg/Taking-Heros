package com.unity3d.ads.webplayer;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class WebPlayerError {
    private static final /* synthetic */ WebPlayerError[] $VALUES = null;
    public static final WebPlayerError WEBPLAYER_NULL = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayerError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayerError;-><clinit>()V");
        safedk_WebPlayerError_clinit_ebdac3590cfacc88791550af37656670();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayerError;-><clinit>()V");
    }

    private WebPlayerError(String str, int i) {
        super(str, i);
    }

    public static WebPlayerError valueOf(String name) {
        return (WebPlayerError) Enum.valueOf(WebPlayerError.class, name);
    }

    public static WebPlayerError[] values() {
        return (WebPlayerError[]) $VALUES.clone();
    }

    static void safedk_WebPlayerError_clinit_ebdac3590cfacc88791550af37656670() {
        WEBPLAYER_NULL = new WebPlayerError("WEBPLAYER_NULL", 0);
        $VALUES = new WebPlayerError[]{WEBPLAYER_NULL};
    }
}
