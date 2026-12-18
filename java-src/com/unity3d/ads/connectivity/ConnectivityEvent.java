package com.unity3d.ads.connectivity;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class ConnectivityEvent {
    private static final /* synthetic */ ConnectivityEvent[] $VALUES = null;
    public static final ConnectivityEvent CONNECTED = null;
    public static final ConnectivityEvent DISCONNECTED = null;
    public static final ConnectivityEvent NETWORK_CHANGE = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/connectivity/ConnectivityEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/connectivity/ConnectivityEvent;-><clinit>()V");
        safedk_ConnectivityEvent_clinit_69de14372567a3207d5628dfe8f2bbca();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/connectivity/ConnectivityEvent;-><clinit>()V");
    }

    private ConnectivityEvent(String str, int i) {
        super(str, i);
    }

    public static ConnectivityEvent valueOf(String name) {
        return (ConnectivityEvent) Enum.valueOf(ConnectivityEvent.class, name);
    }

    public static ConnectivityEvent[] values() {
        return (ConnectivityEvent[]) $VALUES.clone();
    }

    static void safedk_ConnectivityEvent_clinit_69de14372567a3207d5628dfe8f2bbca() {
        CONNECTED = new ConnectivityEvent("CONNECTED", 0);
        DISCONNECTED = new ConnectivityEvent("DISCONNECTED", 1);
        NETWORK_CHANGE = new ConnectivityEvent("NETWORK_CHANGE", 2);
        $VALUES = new ConnectivityEvent[]{CONNECTED, DISCONNECTED, NETWORK_CHANGE};
    }
}
