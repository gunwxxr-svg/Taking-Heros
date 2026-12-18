package com.mopub.exceptions;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class UrlParseException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public UrlParseException(String detailMessage) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/exceptions/UrlParseException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/exceptions/UrlParseException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UrlParseException(Throwable throwable) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/exceptions/UrlParseException;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(throwable, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/exceptions/UrlParseException;-><init>(Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UrlParseException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/exceptions/UrlParseException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/exceptions/UrlParseException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UrlParseException(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/exceptions/UrlParseException;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/exceptions/UrlParseException;-><init>(Ljava/lang/Throwable;)V")) {
            super(p1);
        }
    }
}
