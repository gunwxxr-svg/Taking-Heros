package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: JSONException.java */
/* JADX INFO: loaded from: classes4.dex */
public class nl extends RuntimeException {
    private static final long serialVersionUID = 0;
    private Throwable a;

    /* JADX WARN: Illegal instructions before constructor call */
    public nl(String message) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/nl;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/nl;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public nl(Throwable cause) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/nl;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cause, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/nl;-><init>(Ljava/lang/Throwable;)V");
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/nl;->getCause()Ljava/lang/Throwable;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (Throwable) DexBridge.generateEmptyObject("Ljava/lang/Throwable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nl;->getCause()Ljava/lang/Throwable;");
        Throwable thSafedk_nl_getCause_f46620a7d86a2ce90a1f7ea4b0bc2300 = safedk_nl_getCause_f46620a7d86a2ce90a1f7ea4b0bc2300();
        startTimeStats.stopMeasure("Liqzone/nl;->getCause()Ljava/lang/Throwable;");
        return thSafedk_nl_getCause_f46620a7d86a2ce90a1f7ea4b0bc2300;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private nl(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/nl;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/nl;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private nl(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/nl;-><init>(Ljava/lang/Throwable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/nl;-><init>(Ljava/lang/Throwable;)V")) {
        } else {
            super(p1.getMessage());
            this.a = p1;
        }
    }

    public Throwable safedk_nl_getCause_f46620a7d86a2ce90a1f7ea4b0bc2300() {
        return this.a;
    }
}
