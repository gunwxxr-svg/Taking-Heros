package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: FailedInitializationException.java */
/* JADX INFO: loaded from: classes3.dex */
public class dj extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public dj() {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/dj;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Liqzone/dj;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private dj(StartTimeStats p1) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/dj;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/dj;-><init>()V")) {
            return;
        }
    }
}
