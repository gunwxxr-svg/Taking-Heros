package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class bz extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public bz(String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/bz;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/bz;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bz(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.tapjoy has been disabled");
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/bz;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/bz;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
