package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: ResourceException.java */
/* JADX INFO: loaded from: classes4.dex */
public class lp extends Exception {
    private static final long serialVersionUID = -9007563624704352499L;

    /* JADX WARN: Illegal instructions before constructor call */
    protected lp() {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lp;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Liqzone/lp;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public lp(String string) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lp;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(string, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/lp;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public lp(String string, Exception e) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lp;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(string, e, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/lp;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private lp(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lp;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/lp;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private lp(String p1, Exception p2, StartTimeStats p3) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lp;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/lp;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private lp(StartTimeStats p1) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/lp;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/lp;-><init>()V")) {
            return;
        }
    }
}
