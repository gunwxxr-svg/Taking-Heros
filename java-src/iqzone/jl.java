package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: ServiceDAOException.java */
/* JADX INFO: loaded from: classes4.dex */
public class jl extends Exception {
    private static final long serialVersionUID = -3900204194491633131L;

    /* JADX WARN: Illegal instructions before constructor call */
    public jl(String message) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/jl;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/jl;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private jl(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/jl;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/jl;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
