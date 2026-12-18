package com.mopub.volley;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class VolleyError extends Exception {
    public final NetworkResponse networkResponse;
    private long networkTimeMs;

    /* JADX WARN: Illegal instructions before constructor call */
    public VolleyError() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/VolleyError;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VolleyError(NetworkResponse response) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(response, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/VolleyError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VolleyError(String exceptionMessage) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(exceptionMessage, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VolleyError(String exceptionMessage, Throwable reason) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(exceptionMessage, reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VolleyError(Throwable cause) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cause, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/Throwable;)V");
    }

    public long getNetworkTimeMs() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;->getNetworkTimeMs()J");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/VolleyError;->getNetworkTimeMs()J");
        long jSafedk_VolleyError_getNetworkTimeMs_73398ff9c96ae4de2301045df43b719e = safedk_VolleyError_getNetworkTimeMs_73398ff9c96ae4de2301045df43b719e();
        startTimeStats.stopMeasure("Lcom/mopub/volley/VolleyError;->getNetworkTimeMs()J");
        return jSafedk_VolleyError_getNetworkTimeMs_73398ff9c96ae4de2301045df43b719e;
    }

    void setNetworkTimeMs(long networkTimeMs) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;->setNetworkTimeMs(J)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/VolleyError;->setNetworkTimeMs(J)V");
            safedk_VolleyError_setNetworkTimeMs_b59311cde47af359056b5ddb9c1f8c1d(networkTimeMs);
            startTimeStats.stopMeasure("Lcom/mopub/volley/VolleyError;->setNetworkTimeMs(J)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VolleyError(StartTimeStats p1) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/VolleyError;-><init>()V")) {
            this.networkResponse = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VolleyError(NetworkResponse p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/VolleyError;-><init>(Lcom/mopub/volley/NetworkResponse;)V")) {
            this.networkResponse = p1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VolleyError(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/String;)V")) {
        } else {
            super(p1);
            this.networkResponse = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VolleyError(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
        } else {
            super(p1, p2);
            this.networkResponse = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VolleyError(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/Throwable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/VolleyError;-><init>(Ljava/lang/Throwable;)V")) {
        } else {
            super(p1);
            this.networkResponse = null;
        }
    }

    void safedk_VolleyError_setNetworkTimeMs_b59311cde47af359056b5ddb9c1f8c1d(long p0) {
        this.networkTimeMs = p0;
    }

    public long safedk_VolleyError_getNetworkTimeMs_73398ff9c96ae4de2301045df43b719e() {
        return this.networkTimeMs;
    }
}
