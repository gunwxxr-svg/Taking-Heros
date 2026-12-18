package tv.superawesome.sdk.publisher;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import tv.superawesome.lib.saevents.SAEvents;
import tv.superawesome.lib.sanetwork.file.SAFileDownloader;
import tv.superawesome.sagdprisminorsdk.minor.SAAgeCheck;
import tv.superawesome.sagdprisminorsdk.minor.process.GetIsMinorInterface;

/* JADX INFO: loaded from: classes4.dex */
public class AwesomeAds {
    private static boolean isInitialised;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/AwesomeAds;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/AwesomeAds;-><clinit>()V");
            safedk_AwesomeAds_clinit_412afac0df6b88b7d194c5c62fb721cb();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/AwesomeAds;-><clinit>()V");
        }
    }

    static void safedk_AwesomeAds_clinit_412afac0df6b88b7d194c5c62fb721cb() {
        isInitialised = false;
    }

    public static void init(Application application, boolean loggingEnabled) {
        if (!isInitialised) {
            Log.d("SuperAwesome", "Initialising AwesomeAds!");
            SAEvents.initMoat(application, loggingEnabled);
            SAFileDownloader.cleanup(application);
            isInitialised = true;
            return;
        }
        Log.d("SuperAwesome", "Already initialised AwesomeAds!");
    }

    public static void triggerAgeCheck(Context context, String dateOfBirth, GetIsMinorInterface listener) {
        SAAgeCheck.sdk.getIsMinor(context, dateOfBirth, listener);
    }
}
