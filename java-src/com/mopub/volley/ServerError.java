package com.mopub.volley;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class ServerError extends VolleyError {
    /* JADX WARN: Illegal instructions before constructor call */
    public ServerError() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ServerError;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/ServerError;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ServerError(NetworkResponse networkResponse) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ServerError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(networkResponse, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/ServerError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ServerError(NetworkResponse p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ServerError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/ServerError;-><init>(Lcom/mopub/volley/NetworkResponse;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ServerError(StartTimeStats p1) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/ServerError;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/ServerError;-><init>()V")) {
            return;
        }
    }
}
