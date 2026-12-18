package com.mopub.volley;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class ParseError extends VolleyError {
    /* JADX WARN: Illegal instructions before constructor call */
    public ParseError() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ParseError;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/ParseError;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ParseError(NetworkResponse networkResponse) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ParseError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(networkResponse, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/ParseError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ParseError(Throwable cause) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ParseError;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cause, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/ParseError;-><init>(Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ParseError(StartTimeStats p1) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ParseError;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/ParseError;-><init>()V")) {
            return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ParseError(NetworkResponse p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ParseError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/ParseError;-><init>(Lcom/mopub/volley/NetworkResponse;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ParseError(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ParseError;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/ParseError;-><init>(Ljava/lang/Throwable;)V")) {
            super(p1);
        }
    }
}
