package com.unity3d.ads.device;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class StorageEvent {
    private static final /* synthetic */ StorageEvent[] $VALUES = null;
    public static final StorageEvent CLEAR = null;
    public static final StorageEvent DELETE = null;
    public static final StorageEvent INIT = null;
    public static final StorageEvent READ = null;
    public static final StorageEvent SET = null;
    public static final StorageEvent WRITE = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/device/StorageEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/device/StorageEvent;-><clinit>()V");
        safedk_StorageEvent_clinit_2aa661b31673f9ff914ba54f3f73a9f9();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/device/StorageEvent;-><clinit>()V");
    }

    private StorageEvent(String str, int i) {
        super(str, i);
    }

    public static StorageEvent valueOf(String name) {
        return (StorageEvent) Enum.valueOf(StorageEvent.class, name);
    }

    public static StorageEvent[] values() {
        return (StorageEvent[]) $VALUES.clone();
    }

    static void safedk_StorageEvent_clinit_2aa661b31673f9ff914ba54f3f73a9f9() {
        SET = new StorageEvent("SET", 0);
        DELETE = new StorageEvent("DELETE", 1);
        CLEAR = new StorageEvent("CLEAR", 2);
        WRITE = new StorageEvent("WRITE", 3);
        READ = new StorageEvent("READ", 4);
        INIT = new StorageEvent("INIT", 5);
        $VALUES = new StorageEvent[]{SET, DELETE, CLEAR, WRITE, READ, INIT};
    }
}
