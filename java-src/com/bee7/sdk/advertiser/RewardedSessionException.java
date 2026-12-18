package com.bee7.sdk.advertiser;

import com.bee7.sdk.common.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class RewardedSessionException extends Exception implements NonObfuscatable {
    /* JADX WARN: Illegal instructions before constructor call */
    public RewardedSessionException(String detailMessage) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/advertiser/RewardedSessionException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/advertiser/RewardedSessionException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RewardedSessionException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/advertiser/RewardedSessionException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/advertiser/RewardedSessionException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
