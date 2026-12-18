package com.bee7.sdk.common;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class ClaimRewardException extends Exception implements NonObfuscatable {
    private Reward reward;

    /* JADX WARN: Illegal instructions before constructor call */
    public ClaimRewardException(String detailMessage) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ClaimRewardException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/ClaimRewardException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ClaimRewardException(String detailMessage, Reward reward) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ClaimRewardException;-><init>(Ljava/lang/String;Lcom/bee7/sdk/common/Reward;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, reward, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/ClaimRewardException;-><init>(Ljava/lang/String;Lcom/bee7/sdk/common/Reward;)V");
    }

    public Reward getReward() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ClaimRewardException;->getReward()Lcom/bee7/sdk/common/Reward;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/ClaimRewardException;->getReward()Lcom/bee7/sdk/common/Reward;");
        Reward rewardSafedk_ClaimRewardException_getReward_f4f9c3de0b24c5aee3a0e2fa9763cb02 = safedk_ClaimRewardException_getReward_f4f9c3de0b24c5aee3a0e2fa9763cb02();
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/ClaimRewardException;->getReward()Lcom/bee7/sdk/common/Reward;");
        return rewardSafedk_ClaimRewardException_getReward_f4f9c3de0b24c5aee3a0e2fa9763cb02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ClaimRewardException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ClaimRewardException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/common/ClaimRewardException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ClaimRewardException(String p1, Reward p2, StartTimeStats p3) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ClaimRewardException;-><init>(Ljava/lang/String;Lcom/bee7/sdk/common/Reward;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/common/ClaimRewardException;-><init>(Ljava/lang/String;Lcom/bee7/sdk/common/Reward;)V")) {
        } else {
            super(p1);
            this.reward = p2;
        }
    }

    public Reward safedk_ClaimRewardException_getReward_f4f9c3de0b24c5aee3a0e2fa9763cb02() {
        return this.reward;
    }
}
