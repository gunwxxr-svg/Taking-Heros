package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: InvalidResponseException.java */
/* JADX INFO: loaded from: classes4.dex */
public class jk extends jl {
    private static final long serialVersionUID = -1981859349177343776L;

    /* JADX WARN: Illegal instructions before constructor call */
    public jk(String message) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/jk;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/jk;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private jk(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/jk;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/jk;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
