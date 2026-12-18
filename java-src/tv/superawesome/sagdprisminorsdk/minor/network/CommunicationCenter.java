package tv.superawesome.sagdprisminorsdk.minor.network;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class CommunicationCenter {
    public static String baseURL;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sagdprisminorsdk/minor/network/CommunicationCenter;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sagdprisminorsdk/minor/network/CommunicationCenter;-><clinit>()V");
            safedk_CommunicationCenter_clinit_c7bc0dd4d2b8b97b5a02b0e452fe3e2c();
            startTimeStats.stopMeasure("Ltv/superawesome/sagdprisminorsdk/minor/network/CommunicationCenter;-><clinit>()V");
        }
    }

    static void safedk_CommunicationCenter_clinit_c7bc0dd4d2b8b97b5a02b0e452fe3e2c() {
        baseURL = "https://kwsapi.superawesome.tv/";
    }
}
