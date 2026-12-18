package com.bee7.sdk.common;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class NotEnabledException extends RuntimeException implements NonObfuscatable {
    /* JADX WARN: Illegal instructions before constructor call */
    public NotEnabledException(String detailMessage) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/NotEnabledException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/NotEnabledException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NotEnabledException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/NotEnabledException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/common/NotEnabledException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
