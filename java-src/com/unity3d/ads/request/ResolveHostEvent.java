package com.unity3d.ads.request;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class ResolveHostEvent {
    private static final /* synthetic */ ResolveHostEvent[] $VALUES = null;
    public static final ResolveHostEvent COMPLETE = null;
    public static final ResolveHostEvent FAILED = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/request/ResolveHostEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/request/ResolveHostEvent;-><clinit>()V");
        safedk_ResolveHostEvent_clinit_9117ffe255600e8aaa04344558a901c5();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/request/ResolveHostEvent;-><clinit>()V");
    }

    private ResolveHostEvent(String str, int i) {
        super(str, i);
    }

    public static ResolveHostEvent valueOf(String name) {
        return (ResolveHostEvent) Enum.valueOf(ResolveHostEvent.class, name);
    }

    public static ResolveHostEvent[] values() {
        return (ResolveHostEvent[]) $VALUES.clone();
    }

    static void safedk_ResolveHostEvent_clinit_9117ffe255600e8aaa04344558a901c5() {
        COMPLETE = new ResolveHostEvent("COMPLETE", 0);
        FAILED = new ResolveHostEvent("FAILED", 1);
        $VALUES = new ResolveHostEvent[]{COMPLETE, FAILED};
    }
}
