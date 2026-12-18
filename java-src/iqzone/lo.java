package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: JobRunningException.java */
/* JADX INFO: loaded from: classes4.dex */
public class lo extends Exception {
    private static final long serialVersionUID = 1070360963991023109L;

    /* JADX WARN: Illegal instructions before constructor call */
    public lo(String e) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lo;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(e, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/lo;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public lo(String string, Throwable t) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lo;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(string, t, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/lo;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private lo(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lo;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/lo;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private lo(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lo;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/lo;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }
}
