package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class cg extends RuntimeException {
    public final int a;

    /* JADX WARN: Illegal instructions before constructor call */
    public cg(int i, String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/cg;-><init>(ILjava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(i, str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/cg;-><init>(ILjava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cg(int p1, String p2, StartTimeStats p3) {
        super("SafeDK: SDK com.tapjoy has been disabled");
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/cg;-><init>(ILjava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/cg;-><init>(ILjava/lang/String;)V")) {
        } else {
            super(p2);
            this.a = p1;
        }
    }
}
