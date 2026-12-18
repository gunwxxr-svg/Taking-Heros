package com.smaato.soma.measurements;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class FraudesType {
    private static final /* synthetic */ FraudesType[] $VALUES = null;
    public static final FraudesType AUTO_CLICK = null;
    public static final FraudesType AUTO_DOWNLOAD = null;
    public static final FraudesType AUTO_EXPAND = null;
    public static final FraudesType AUTO_OPEN = null;
    public static final FraudesType AUTO_PLAY = null;
    public static final FraudesType AUTO_REDIRECT = null;
    public static final FraudesType BANNER_DIMENSION = null;
    public static final FraudesType BANNER_OFF_SCREEN = null;
    public static final FraudesType BANNER_OVERLAP = null;
    public static final FraudesType POP_UP = null;
    public static final FraudesType SOMAAdViolationSSLBeacon = null;
    public static final FraudesType SOMAAdViolationSSLBeaconHTTPRedirect = null;
    public static final FraudesType UBER_FREQUENT_REQUEST = null;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/measurements/FraudesType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/measurements/FraudesType;-><clinit>()V");
        safedk_FraudesType_clinit_2c91df1436fde05ce23630b7263988a6();
        startTimeStats.stopMeasure("Lcom/smaato/soma/measurements/FraudesType;-><clinit>()V");
    }

    private FraudesType(String str, int i) {
        super(str, i);
    }

    public static FraudesType valueOf(String name) {
        return (FraudesType) Enum.valueOf(FraudesType.class, name);
    }

    public static FraudesType[] values() {
        return (FraudesType[]) $VALUES.clone();
    }

    static void safedk_FraudesType_clinit_2c91df1436fde05ce23630b7263988a6() {
        UBER_FREQUENT_REQUEST = new FraudesType("UBER_FREQUENT_REQUEST", 0);
        AUTO_CLICK = new FraudesType("AUTO_CLICK", 1);
        BANNER_OFF_SCREEN = new FraudesType("BANNER_OFF_SCREEN", 2);
        BANNER_DIMENSION = new FraudesType("BANNER_DIMENSION", 3);
        BANNER_OVERLAP = new FraudesType("BANNER_OVERLAP", 4);
        AUTO_REDIRECT = new FraudesType("AUTO_REDIRECT", 5);
        AUTO_OPEN = new FraudesType("AUTO_OPEN", 6);
        AUTO_DOWNLOAD = new FraudesType("AUTO_DOWNLOAD", 7);
        AUTO_EXPAND = new FraudesType("AUTO_EXPAND", 8);
        POP_UP = new FraudesType("POP_UP", 9);
        AUTO_PLAY = new FraudesType("AUTO_PLAY", 10);
        SOMAAdViolationSSLBeacon = new FraudesType("SOMAAdViolationSSLBeacon", 11);
        SOMAAdViolationSSLBeaconHTTPRedirect = new FraudesType("SOMAAdViolationSSLBeaconHTTPRedirect", 12);
        $VALUES = new FraudesType[]{UBER_FREQUENT_REQUEST, AUTO_CLICK, BANNER_OFF_SCREEN, BANNER_DIMENSION, BANNER_OVERLAP, AUTO_REDIRECT, AUTO_OPEN, AUTO_DOWNLOAD, AUTO_EXPAND, POP_UP, AUTO_PLAY, SOMAAdViolationSSLBeacon, SOMAAdViolationSSLBeaconHTTPRedirect};
    }
}
