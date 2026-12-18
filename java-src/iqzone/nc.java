package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: FourOhOneException.java */
/* JADX INFO: loaded from: classes4.dex */
public class nc extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public nc() {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/nc;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Liqzone/nc;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private nc(StartTimeStats p1) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/nc;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/nc;-><init>()V")) {
            return;
        }
    }
}
