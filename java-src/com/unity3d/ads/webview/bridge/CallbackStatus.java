package com.unity3d.ads.webview.bridge;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class CallbackStatus {
    private static final /* synthetic */ CallbackStatus[] $VALUES = null;
    public static final CallbackStatus ERROR = null;
    public static final CallbackStatus OK = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webview/bridge/CallbackStatus;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webview/bridge/CallbackStatus;-><clinit>()V");
        safedk_CallbackStatus_clinit_818a151076c5063a377acf5499603d88();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webview/bridge/CallbackStatus;-><clinit>()V");
    }

    private CallbackStatus(String str, int i) {
        super(str, i);
    }

    public static CallbackStatus valueOf(String name) {
        return (CallbackStatus) Enum.valueOf(CallbackStatus.class, name);
    }

    public static CallbackStatus[] values() {
        return (CallbackStatus[]) $VALUES.clone();
    }

    static void safedk_CallbackStatus_clinit_818a151076c5063a377acf5499603d88() {
        OK = new CallbackStatus("OK", 0);
        ERROR = new CallbackStatus("ERROR", 1);
        $VALUES = new CallbackStatus[]{OK, ERROR};
    }
}
