package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: BadDataException.java */
/* JADX INFO: loaded from: classes4.dex */
public class lk extends Exception {
    private static final long serialVersionUID = 1528602765971232481L;

    /* JADX WARN: Illegal instructions before constructor call */
    public lk() {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lk;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Liqzone/lk;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private lk(StartTimeStats p1) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lk;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/lk;-><init>()V")) {
            return;
        }
    }
}
