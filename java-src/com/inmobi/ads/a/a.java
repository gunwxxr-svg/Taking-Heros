package com.inmobi.ads.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: EarlyRequestException.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/a/a;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/a/a;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.inmobi has been disabled");
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/a/a;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/a/a;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
