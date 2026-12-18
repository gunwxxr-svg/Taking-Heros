package com.mopub.volley;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class NoConnectionError extends NetworkError {
    /* JADX WARN: Illegal instructions before constructor call */
    public NoConnectionError() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/NoConnectionError;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/NoConnectionError;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NoConnectionError(Throwable reason) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/NoConnectionError;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/NoConnectionError;-><init>(Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NoConnectionError(StartTimeStats p1) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/NoConnectionError;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/NoConnectionError;-><init>()V")) {
            return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NoConnectionError(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/NoConnectionError;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/NoConnectionError;-><init>(Ljava/lang/Throwable;)V")) {
            super(p1);
        }
    }
}
