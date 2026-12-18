package tv.superawesome.sdk.publisher;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class SAVersion {
    private static String sdk;
    private static String version;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAVersion;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAVersion;-><clinit>()V");
            safedk_SAVersion_clinit_d76c228c72aac7da3c436eead04c8d87();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAVersion;-><clinit>()V");
        }
    }

    static void safedk_SAVersion_clinit_d76c228c72aac7da3c436eead04c8d87() {
        version = "7.0.3";
        sdk = "android";
    }

    private static String getVersion() {
        return version;
    }

    private static String getSdk() {
        return sdk;
    }

    public static String getSDKVersion() {
        return getSdk() + "_" + getVersion();
    }

    public static void overrideVersion(String version2) {
        version = version2;
    }

    public static void overrideSdk(String sdk2) {
        sdk = sdk2;
    }
}
