package com.facebook.ads.internal.protocol;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class b extends Exception {
    private final AdErrorType a;
    private final String b;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(AdErrorType adErrorType, String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/b;-><init>(Lcom/facebook/ads/internal/protocol/AdErrorType;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(adErrorType, str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/b;-><init>(Lcom/facebook/ads/internal/protocol/AdErrorType;Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(AdErrorType p1, String p2, StartTimeStats p3) {
        super("SafeDK: SDK com.facebook.ads has been disabled");
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/b;-><init>(Lcom/facebook/ads/internal/protocol/AdErrorType;Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/protocol/b;-><init>(Lcom/facebook/ads/internal/protocol/AdErrorType;Ljava/lang/String;)V")) {
            this(p1, p2, (Throwable) null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(AdErrorType adErrorType, String str, Throwable th) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/b;-><init>(Lcom/facebook/ads/internal/protocol/AdErrorType;Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(adErrorType, str, th, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/b;-><init>(Lcom/facebook/ads/internal/protocol/AdErrorType;Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(AdErrorType p1, String p2, Throwable p3, StartTimeStats p4) {
        super("SafeDK: SDK com.facebook.ads has been disabled");
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/b;-><init>(Lcom/facebook/ads/internal/protocol/AdErrorType;Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/protocol/b;-><init>(Lcom/facebook/ads/internal/protocol/AdErrorType;Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            return;
        }
        super(p2, p3);
        this.a = p1;
        this.b = p2;
    }

    public AdErrorType a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/b;->a()Lcom/facebook/ads/internal/protocol/AdErrorType;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (AdErrorType) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/protocol/AdErrorType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/protocol/b;->a()Lcom/facebook/ads/internal/protocol/AdErrorType;");
        AdErrorType adErrorTypeSafedk_b_a_a4a726204e58c8b1ffecc86bb7a42878 = safedk_b_a_a4a726204e58c8b1ffecc86bb7a42878();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/b;->a()Lcom/facebook/ads/internal/protocol/AdErrorType;");
        return adErrorTypeSafedk_b_a_a4a726204e58c8b1ffecc86bb7a42878;
    }

    public String b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/b;->b()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/protocol/b;->b()Ljava/lang/String;");
        String strSafedk_b_b_59699f856a3993c05f52b808f804d88b = safedk_b_b_59699f856a3993c05f52b808f804d88b();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/b;->b()Ljava/lang/String;");
        return strSafedk_b_b_59699f856a3993c05f52b808f804d88b;
    }

    public AdErrorType safedk_b_a_a4a726204e58c8b1ffecc86bb7a42878() {
        return this.a;
    }

    public String safedk_b_b_59699f856a3993c05f52b808f804d88b() {
        return this.b;
    }
}
