package com.tonyodev.fetch.exception;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class NotUsableException extends RuntimeException {
    private final int errorCode;

    /* JADX WARN: Illegal instructions before constructor call */
    public NotUsableException(String message, int errorCode) {
        Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/exception/NotUsableException;-><init>(Ljava/lang/String;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, errorCode, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/exception/NotUsableException;-><init>(Ljava/lang/String;I)V");
    }

    public int getErrorCode() {
        Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/exception/NotUsableException;->getErrorCode()I");
        if (!DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/exception/NotUsableException;->getErrorCode()I");
        int iSafedk_NotUsableException_getErrorCode_a3c75a675a48eccdba29f44bfefad8c6 = safedk_NotUsableException_getErrorCode_a3c75a675a48eccdba29f44bfefad8c6();
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/exception/NotUsableException;->getErrorCode()I");
        return iSafedk_NotUsableException_getErrorCode_a3c75a675a48eccdba29f44bfefad8c6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NotUsableException(String p1, int p2, StartTimeStats p3) {
        super("SafeDK: SDK com.tonyodev.fetch has been disabled");
        Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/exception/NotUsableException;-><init>(Ljava/lang/String;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/exception/NotUsableException;-><init>(Ljava/lang/String;I)V")) {
        } else {
            super(p1);
            this.errorCode = p2;
        }
    }

    public int safedk_NotUsableException_getErrorCode_a3c75a675a48eccdba29f44bfefad8c6() {
        return this.errorCode;
    }
}
