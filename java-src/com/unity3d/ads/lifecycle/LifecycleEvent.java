package com.unity3d.ads.lifecycle;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class LifecycleEvent {
    private static final /* synthetic */ LifecycleEvent[] $VALUES = null;
    public static final LifecycleEvent CREATED = null;
    public static final LifecycleEvent DESTROYED = null;
    public static final LifecycleEvent PAUSED = null;
    public static final LifecycleEvent RESUMED = null;
    public static final LifecycleEvent SAVE_INSTANCE_STATE = null;
    public static final LifecycleEvent STARTED = null;
    public static final LifecycleEvent STOPPED = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/lifecycle/LifecycleEvent;-><clinit>()V");
        safedk_LifecycleEvent_clinit_47e36ecfd412721fbd911ef17c9757f5();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleEvent;-><clinit>()V");
    }

    private LifecycleEvent(String str, int i) {
        super(str, i);
    }

    public static LifecycleEvent valueOf(String name) {
        return (LifecycleEvent) Enum.valueOf(LifecycleEvent.class, name);
    }

    public static LifecycleEvent[] values() {
        return (LifecycleEvent[]) $VALUES.clone();
    }

    static void safedk_LifecycleEvent_clinit_47e36ecfd412721fbd911ef17c9757f5() {
        CREATED = new LifecycleEvent("CREATED", 0);
        STARTED = new LifecycleEvent("STARTED", 1);
        RESUMED = new LifecycleEvent("RESUMED", 2);
        PAUSED = new LifecycleEvent("PAUSED", 3);
        STOPPED = new LifecycleEvent("STOPPED", 4);
        SAVE_INSTANCE_STATE = new LifecycleEvent("SAVE_INSTANCE_STATE", 5);
        DESTROYED = new LifecycleEvent("DESTROYED", 6);
        $VALUES = new LifecycleEvent[]{CREATED, STARTED, RESUMED, PAUSED, STOPPED, SAVE_INSTANCE_STATE, DESTROYED};
    }
}
