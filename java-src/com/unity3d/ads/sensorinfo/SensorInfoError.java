package com.unity3d.ads.sensorinfo;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class SensorInfoError {
    private static final /* synthetic */ SensorInfoError[] $VALUES = null;
    public static final SensorInfoError ACCELEROMETER_DATA_NOT_AVAILABLE = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/sensorinfo/SensorInfoError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/sensorinfo/SensorInfoError;-><clinit>()V");
        safedk_SensorInfoError_clinit_a68dc4fdae0d4395fca1b6b25bdd3812();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/sensorinfo/SensorInfoError;-><clinit>()V");
    }

    private SensorInfoError(String str, int i) {
        super(str, i);
    }

    public static SensorInfoError valueOf(String name) {
        return (SensorInfoError) Enum.valueOf(SensorInfoError.class, name);
    }

    public static SensorInfoError[] values() {
        return (SensorInfoError[]) $VALUES.clone();
    }

    static void safedk_SensorInfoError_clinit_a68dc4fdae0d4395fca1b6b25bdd3812() {
        ACCELEROMETER_DATA_NOT_AVAILABLE = new SensorInfoError("ACCELEROMETER_DATA_NOT_AVAILABLE", 0);
        $VALUES = new SensorInfoError[]{ACCELEROMETER_DATA_NOT_AVAILABLE};
    }
}
