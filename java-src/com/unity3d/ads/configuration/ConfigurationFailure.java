package com.unity3d.ads.configuration;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class ConfigurationFailure {
    private static final /* synthetic */ ConfigurationFailure[] $VALUES = null;
    public static final ConfigurationFailure INVALID_DATA = null;
    public static final ConfigurationFailure NETWORK_FAILURE = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/configuration/ConfigurationFailure;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/configuration/ConfigurationFailure;-><clinit>()V");
        safedk_ConfigurationFailure_clinit_b70315b37cafe806cd977e3bd5463167();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/configuration/ConfigurationFailure;-><clinit>()V");
    }

    private ConfigurationFailure(String str, int i) {
        super(str, i);
    }

    public static ConfigurationFailure valueOf(String name) {
        return (ConfigurationFailure) Enum.valueOf(ConfigurationFailure.class, name);
    }

    public static ConfigurationFailure[] values() {
        return (ConfigurationFailure[]) $VALUES.clone();
    }

    static void safedk_ConfigurationFailure_clinit_b70315b37cafe806cd977e3bd5463167() {
        NETWORK_FAILURE = new ConfigurationFailure("NETWORK_FAILURE", 0);
        INVALID_DATA = new ConfigurationFailure("INVALID_DATA", 1);
        $VALUES = new ConfigurationFailure[]{NETWORK_FAILURE, INVALID_DATA};
    }
}
