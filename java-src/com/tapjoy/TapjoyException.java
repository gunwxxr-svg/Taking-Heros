package com.tapjoy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class TapjoyException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public TapjoyException(String message) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TapjoyException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/TapjoyException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TapjoyException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.tapjoy has been disabled");
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TapjoyException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/TapjoyException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
