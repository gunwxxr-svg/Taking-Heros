package com.facebook.ads.internal.v.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class l extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public l(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/b/l;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/v/b/l;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private l(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.facebook.ads has been disabled");
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/b/l;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/v/b/l;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(String str, Throwable th) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/b/l;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, th, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/v/b/l;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private l(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK com.facebook.ads has been disabled");
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/b/l;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/v/b/l;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }
}
