package com.smaato.soma.exception;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class LoadingNewBannerFailedException extends Exception {
    private static final long serialVersionUID = 1;

    /* JADX WARN: Illegal instructions before constructor call */
    public LoadingNewBannerFailedException() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LoadingNewBannerFailedException(String detailMessage) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LoadingNewBannerFailedException(String detailMessage, Throwable throwable) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, throwable, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LoadingNewBannerFailedException(Throwable throwable) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(throwable, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private LoadingNewBannerFailedException(StartTimeStats p1) {
        super("SafeDK: SDK com.smaato has been disabled");
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>()V")) {
            return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private LoadingNewBannerFailedException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.smaato has been disabled");
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private LoadingNewBannerFailedException(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.smaato has been disabled");
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/Throwable;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private LoadingNewBannerFailedException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK com.smaato has been disabled");
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/exception/LoadingNewBannerFailedException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }
}
