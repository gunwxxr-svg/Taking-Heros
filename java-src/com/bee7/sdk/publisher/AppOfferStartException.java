package com.bee7.sdk.publisher;

import com.bee7.sdk.common.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class AppOfferStartException extends Exception implements NonObfuscatable {
    public String clickUrl;
    public int errorCode;
    public String reason;

    /* JADX WARN: Illegal instructions before constructor call */
    public AppOfferStartException(String detailMessage) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppOfferStartException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/AppOfferStartException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppOfferStartException(String detailMessage, int code, String reason, String clickUrl) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppOfferStartException;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, code, reason, clickUrl, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/AppOfferStartException;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppOfferStartException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppOfferStartException;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/publisher/AppOfferStartException;-><init>(Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.errorCode = 0;
        this.reason = "";
        this.clickUrl = "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppOfferStartException(String p1, int p2, String p3, String p4, StartTimeStats p5) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppOfferStartException;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/publisher/AppOfferStartException;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.errorCode = 0;
        this.reason = "";
        this.clickUrl = "";
        this.errorCode = p2;
        this.reason = p3;
        this.clickUrl = p4;
    }
}
