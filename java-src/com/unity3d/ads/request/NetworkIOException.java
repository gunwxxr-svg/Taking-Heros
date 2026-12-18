package com.unity3d.ads.request;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkIOException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkIOException(String message) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/request/NetworkIOException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/request/NetworkIOException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NetworkIOException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.unity3d.ads has been disabled");
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/request/NetworkIOException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/request/NetworkIOException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
