package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: HashBlobException.java */
/* JADX INFO: loaded from: classes4.dex */
public class lm extends Exception {
    private static final long serialVersionUID = 8197261382035106729L;

    /* JADX WARN: Illegal instructions before constructor call */
    public lm(String msg) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lm;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/lm;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private lm(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lm;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/lm;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
