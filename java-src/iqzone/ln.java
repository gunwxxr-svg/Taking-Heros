package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: InvalidIndexException.java */
/* JADX INFO: loaded from: classes4.dex */
public class ln extends lm {
    /* JADX WARN: Illegal instructions before constructor call */
    public ln(String msg) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ln;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/ln;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ln(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ln;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/ln;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
