package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: InvalidAndroidVersionException.java */
/* JADX INFO: loaded from: classes3.dex */
public class dk extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public dk() {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/dk;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Liqzone/dk;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private dk(StartTimeStats p1) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/dk;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/dk;-><init>()V")) {
            return;
        }
    }
}
