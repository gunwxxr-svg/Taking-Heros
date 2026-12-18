package com.facebook.ads.internal.v.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class m extends Exception {
    private static final long serialVersionUID = -2413629666163901633L;
    private n a;

    /* JADX WARN: Illegal instructions before constructor call */
    public m(Exception exc, n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/a/m;-><init>(Ljava/lang/Exception;Lcom/facebook/ads/internal/v/a/n;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(exc, nVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/v/a/m;-><init>(Ljava/lang/Exception;Lcom/facebook/ads/internal/v/a/n;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private m(Exception p1, n p2, StartTimeStats p3) {
        super("SafeDK: SDK com.facebook.ads has been disabled");
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/a/m;-><init>(Ljava/lang/Exception;Lcom/facebook/ads/internal/v/a/n;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/v/a/m;-><init>(Ljava/lang/Exception;Lcom/facebook/ads/internal/v/a/n;)V")) {
        } else {
            super(p1);
            this.a = p2;
        }
    }

    public n a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/a/m;->a()Lcom/facebook/ads/internal/v/a/n;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/v/a/m;->a()Lcom/facebook/ads/internal/v/a/n;");
        n nVarSafedk_m_a_2af03ea81fc9555963fe8d540175dab3 = safedk_m_a_2af03ea81fc9555963fe8d540175dab3();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/v/a/m;->a()Lcom/facebook/ads/internal/v/a/n;");
        return nVarSafedk_m_a_2af03ea81fc9555963fe8d540175dab3;
    }

    public n safedk_m_a_2af03ea81fc9555963fe8d540175dab3() {
        return this.a;
    }
}
