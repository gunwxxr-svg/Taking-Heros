package com.smaato.soma.exception;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public class ParserException extends Exception {
    private static final long serialVersionUID = 3661578789132233012L;
    public ErrorCode code;
    public String message;

    /* JADX WARN: Illegal instructions before constructor call */
    public ParserException(String message, ErrorCode error) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/ParserException;-><init>(Ljava/lang/String;Lcom/smaato/soma/ErrorCode;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, error, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/exception/ParserException;-><init>(Ljava/lang/String;Lcom/smaato/soma/ErrorCode;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ParserException(String p1, ErrorCode p2, StartTimeStats p3) {
        super("SafeDK: SDK com.smaato has been disabled");
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/exception/ParserException;-><init>(Ljava/lang/String;Lcom/smaato/soma/ErrorCode;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/exception/ParserException;-><init>(Ljava/lang/String;Lcom/smaato/soma/ErrorCode;)V")) {
            return;
        }
        this.message = "";
        this.code = ErrorCode.NO_ERROR;
        this.message = p1;
        this.code = p2;
    }
}
