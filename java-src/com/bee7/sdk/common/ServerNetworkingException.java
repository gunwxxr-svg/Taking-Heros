package com.bee7.sdk.common;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class ServerNetworkingException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public ServerNetworkingException(Throwable throwable) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ServerNetworkingException;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(throwable, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/ServerNetworkingException;-><init>(Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ServerNetworkingException(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ServerNetworkingException;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/common/ServerNetworkingException;-><init>(Ljava/lang/Throwable;)V")) {
            super(p1);
        }
    }
}
