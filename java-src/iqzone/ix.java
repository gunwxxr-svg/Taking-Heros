package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: AdLoadException.java */
/* JADX INFO: loaded from: classes3.dex */
public class ix extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public ix(String message) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ix;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/ix;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ix(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.IQzone has been disabled");
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ix;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/ix;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
