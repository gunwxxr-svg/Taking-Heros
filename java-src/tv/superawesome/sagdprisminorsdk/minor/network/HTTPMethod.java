package tv.superawesome.sagdprisminorsdk.minor.network;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class HTTPMethod {
    private static final /* synthetic */ HTTPMethod[] $VALUES = null;
    public static final HTTPMethod GET = null;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sagdprisminorsdk/minor/network/HTTPMethod;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sagdprisminorsdk/minor/network/HTTPMethod;-><clinit>()V");
        safedk_HTTPMethod_clinit_bfdf77d769c67ed2b0d07d61a9849ca4();
        startTimeStats.stopMeasure("Ltv/superawesome/sagdprisminorsdk/minor/network/HTTPMethod;-><clinit>()V");
    }

    private HTTPMethod(String str, int i) {
        super(str, i);
    }

    public static HTTPMethod valueOf(String name) {
        return (HTTPMethod) Enum.valueOf(HTTPMethod.class, name);
    }

    public static HTTPMethod[] values() {
        return (HTTPMethod[]) $VALUES.clone();
    }

    static void safedk_HTTPMethod_clinit_bfdf77d769c67ed2b0d07d61a9849ca4() {
        GET = new HTTPMethod(Values.GET, 0);
        $VALUES = new HTTPMethod[]{GET};
    }
}
