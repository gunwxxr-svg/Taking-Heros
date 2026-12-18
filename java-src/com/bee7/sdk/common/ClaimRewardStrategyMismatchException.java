package com.bee7.sdk.common;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class ClaimRewardStrategyMismatchException extends ClaimRewardException implements NonObfuscatable {
    /* JADX WARN: Illegal instructions before constructor call */
    public ClaimRewardStrategyMismatchException(String detailMessage) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ClaimRewardStrategyMismatchException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/ClaimRewardStrategyMismatchException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ClaimRewardStrategyMismatchException(String detailMessage, Reward reward) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ClaimRewardStrategyMismatchException;-><init>(Ljava/lang/String;Lcom/bee7/sdk/common/Reward;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, reward, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/ClaimRewardStrategyMismatchException;-><init>(Ljava/lang/String;Lcom/bee7/sdk/common/Reward;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ClaimRewardStrategyMismatchException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ClaimRewardStrategyMismatchException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/common/ClaimRewardStrategyMismatchException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ClaimRewardStrategyMismatchException(String p1, Reward p2, StartTimeStats p3) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ClaimRewardStrategyMismatchException;-><init>(Ljava/lang/String;Lcom/bee7/sdk/common/Reward;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/common/ClaimRewardStrategyMismatchException;-><init>(Ljava/lang/String;Lcom/bee7/sdk/common/Reward;)V")) {
            super(p1, p2);
        }
    }
}
