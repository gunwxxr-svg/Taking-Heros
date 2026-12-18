package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class ca extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public ca(Throwable th) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ca;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(th, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/ca;-><init>(Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ca(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.tapjoy has been disabled");
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ca;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/ca;-><init>(Ljava/lang/Throwable;)V")) {
            super(p1.getMessage());
        }
    }
}
