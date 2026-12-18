package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CorruptedDataException.java */
/* JADX INFO: loaded from: classes4.dex */
public class ll extends lm {
    /* JADX WARN: Illegal instructions before constructor call */
    public ll(String msg) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ll;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/ll;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ll(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ll;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/ll;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
