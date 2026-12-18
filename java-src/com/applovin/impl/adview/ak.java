package com.applovin.impl.adview;

import android.content.Context;
import android.view.View;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class ak extends View {
    protected final AppLovinSdk a;
    protected final Context b;

    /* JADX WARN: Illegal instructions before constructor call */
    ak(AppLovinSdk appLovinSdk, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ak;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(appLovinSdk, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ak;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ak(AppLovinSdk p1, Context p2, StartTimeStats p3) {
        super(p2);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ak;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/ak;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V")) {
            return;
        }
        super(p2);
        this.b = p2;
        this.a = p1;
    }

    public static ak a(AppLovinSdk appLovinSdk, Context context, al alVar) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ak;->a(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Lcom/applovin/impl/adview/al;)Lcom/applovin/impl/adview/ak;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return (ak) DexBridge.generateEmptyObject("Lcom/applovin/impl/adview/ak;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ak;->a(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Lcom/applovin/impl/adview/al;)Lcom/applovin/impl/adview/ak;");
        ak akVarSafedk_ak_a_ad2e4b8d549a2910725b90fccc59a0e1 = safedk_ak_a_ad2e4b8d549a2910725b90fccc59a0e1(appLovinSdk, context, alVar);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ak;->a(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Lcom/applovin/impl/adview/al;)Lcom/applovin/impl/adview/ak;");
        return akVarSafedk_ak_a_ad2e4b8d549a2910725b90fccc59a0e1;
    }

    public static ak safedk_ak_a_ad2e4b8d549a2910725b90fccc59a0e1(AppLovinSdk p0, Context p1, al p2) {
        if (p2.equals(al.c)) {
            return new ci(p0, p1);
        }
        return p2.equals(al.b) ? new cl(p0, p1) : new ct(p0, p1);
    }

    public abstract void a(int i);

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }
}
