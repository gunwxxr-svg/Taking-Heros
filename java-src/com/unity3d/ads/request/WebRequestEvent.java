package com.unity3d.ads.request;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class WebRequestEvent {
    private static final /* synthetic */ WebRequestEvent[] $VALUES = null;
    public static final WebRequestEvent COMPLETE = null;
    public static final WebRequestEvent FAILED = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/request/WebRequestEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/request/WebRequestEvent;-><clinit>()V");
        safedk_WebRequestEvent_clinit_2788de62422ed7ad157ff412224f8dcb();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/request/WebRequestEvent;-><clinit>()V");
    }

    private WebRequestEvent(String str, int i) {
        super(str, i);
    }

    public static WebRequestEvent valueOf(String name) {
        return (WebRequestEvent) Enum.valueOf(WebRequestEvent.class, name);
    }

    public static WebRequestEvent[] values() {
        return (WebRequestEvent[]) $VALUES.clone();
    }

    static void safedk_WebRequestEvent_clinit_2788de62422ed7ad157ff412224f8dcb() {
        COMPLETE = new WebRequestEvent("COMPLETE", 0);
        FAILED = new WebRequestEvent("FAILED", 1);
        $VALUES = new WebRequestEvent[]{COMPLETE, FAILED};
    }
}
