package com.unity3d.ads.broadcast;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class BroadcastEvent {
    private static final /* synthetic */ BroadcastEvent[] $VALUES = null;
    public static final BroadcastEvent ACTION = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/broadcast/BroadcastEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/broadcast/BroadcastEvent;-><clinit>()V");
        safedk_BroadcastEvent_clinit_ee9ec44da418537dbed06f095d864e87();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/broadcast/BroadcastEvent;-><clinit>()V");
    }

    private BroadcastEvent(String str, int i) {
        super(str, i);
    }

    public static BroadcastEvent valueOf(String name) {
        return (BroadcastEvent) Enum.valueOf(BroadcastEvent.class, name);
    }

    public static BroadcastEvent[] values() {
        return (BroadcastEvent[]) $VALUES.clone();
    }

    static void safedk_BroadcastEvent_clinit_ee9ec44da418537dbed06f095d864e87() {
        ACTION = new BroadcastEvent("ACTION", 0);
        $VALUES = new BroadcastEvent[]{ACTION};
    }
}
