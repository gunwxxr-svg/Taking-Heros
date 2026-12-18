package com.applovin.impl.adview;

import android.content.Context;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ci extends ak {
    private float c;
    private float d;

    /* JADX WARN: Illegal instructions before constructor call */
    public ci(AppLovinSdk appLovinSdk, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ci;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(appLovinSdk, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ci;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ci(AppLovinSdk p1, Context p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ci;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/ci;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V")) {
            return;
        }
        super(p1, p2);
        this.c = 30.0f;
        this.d = 1.0f;
    }

    public void a(float f) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ci;->a(F)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ci;->a(F)V");
            safedk_ci_a_ec4759e500831c538496dbe7c2091d19(f);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ci;->a(F)V");
        }
    }

    @Override // com.applovin.impl.adview.ak
    public void a(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ci;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ci;->a(I)V");
            safedk_ci_a_ef29eacb3873c816ed370f7e5f505280(i);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ci;->a(I)V");
        }
    }

    @Override // com.applovin.impl.adview.ak, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_ci_a_ec4759e500831c538496dbe7c2091d19(float p0) {
        this.d = p0;
    }

    public void safedk_ci_a_ef29eacb3873c816ed370f7e5f505280(int p0) {
        a(p0 / this.c);
    }
}
