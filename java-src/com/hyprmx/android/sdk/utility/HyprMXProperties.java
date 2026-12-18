package com.hyprmx.android.sdk.utility;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class HyprMXProperties {
    private static String a = null;
    public static final boolean debug = false;
    public static final boolean isRunningAndroidTest = false;
    public static final boolean isRunningUnitTests = false;
    public static final String version = "154";

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/HyprMXProperties;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/HyprMXProperties;-><clinit>()V");
            safedk_HyprMXProperties_clinit_958ba6862168ef9d8bc9d247848420dd();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/HyprMXProperties;-><clinit>()V");
        }
    }

    static void safedk_HyprMXProperties_clinit_958ba6862168ef9d8bc9d247848420dd() {
        a = "https://marketplace-android-b154.hyprmx.com/";
    }

    public static void setApiBaseUrlForTest(String testApiBaseUrl) {
        a = testApiBaseUrl;
    }

    public static String getBaseUrl() {
        return a;
    }
}
