package com.mopub.volley;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class TimeoutError extends VolleyError {
    /* JADX WARN: Illegal instructions before constructor call */
    public TimeoutError() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/TimeoutError;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/TimeoutError;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TimeoutError(StartTimeStats p1) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/TimeoutError;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/TimeoutError;-><init>()V")) {
            return;
        }
    }
}
