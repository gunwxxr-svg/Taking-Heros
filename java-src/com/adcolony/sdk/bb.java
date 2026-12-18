package com.adcolony.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class bb extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public bb(String str) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/bb;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/bb;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bb(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.jirbo.adcolony has been disabled");
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/bb;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/bb;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
