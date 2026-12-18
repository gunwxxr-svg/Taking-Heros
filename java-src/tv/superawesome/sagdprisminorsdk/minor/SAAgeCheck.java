package tv.superawesome.sagdprisminorsdk.minor;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import tv.superawesome.sagdprisminorsdk.minor.network.CommunicationCenter;
import tv.superawesome.sagdprisminorsdk.minor.process.GetIsMinorInterface;
import tv.superawesome.sagdprisminorsdk.minor.process.GetIsMinorProcess;

/* JADX INFO: loaded from: classes4.dex */
public class SAAgeCheck {
    public static SAAgeCheck sdk;
    private GetIsMinorProcess isMinorProcess = new GetIsMinorProcess();

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sagdprisminorsdk/minor/SAAgeCheck;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sagdprisminorsdk/minor/SAAgeCheck;-><clinit>()V");
            safedk_SAAgeCheck_clinit_013f830dfd6a491f35b8de2cc80237b4();
            startTimeStats.stopMeasure("Ltv/superawesome/sagdprisminorsdk/minor/SAAgeCheck;-><clinit>()V");
        }
    }

    static void safedk_SAAgeCheck_clinit_013f830dfd6a491f35b8de2cc80237b4() {
        sdk = new SAAgeCheck();
    }

    private SAAgeCheck() {
    }

    public void getIsMinor(Context context, String dateOfBirth, GetIsMinorInterface listener) {
        String bundleId = context.getApplicationContext().getPackageName();
        this.isMinorProcess.getIsMinor(context, dateOfBirth, bundleId, listener);
    }

    public void shutdown() {
        this.isMinorProcess = null;
    }

    public String getURL() {
        return CommunicationCenter.baseURL;
    }
}
