package com.applovin.adview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.applovin.impl.adview.InterstitialAdDialogCreatorImpl;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinInterstitialAd extends View {
    private AppLovinInterstitialAdDialog a;

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinInterstitialAd(Context context, AttributeSet attributeSet) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinInterstitialAd(Context context, AttributeSet attributeSet, int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppLovinInterstitialAd(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinInterstitialAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.a = null;
        AppLovinSdk appLovinSdk = AppLovinSdk.getInstance(p1);
        if (appLovinSdk != null && !appLovinSdk.hasCriticalErrors()) {
            this.a = new InterstitialAdDialogCreatorImpl().createInterstitialAdDialog(appLovinSdk, p1);
        }
        setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AppLovinInterstitialAd(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinInterstitialAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    public static AppLovinInterstitialAdDialog create(AppLovinSdk appLovinSdk, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogSafedk_AppLovinInterstitialAd_create_f316b0d7b7af3069385c3345e23f4735 = safedk_AppLovinInterstitialAd_create_f316b0d7b7af3069385c3345e23f4735(appLovinSdk, context);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
        return appLovinInterstitialAdDialogSafedk_AppLovinInterstitialAd_create_f316b0d7b7af3069385c3345e23f4735;
    }

    @Deprecated
    public static boolean isAdReadyToDisplay(Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;->isAdReadyToDisplay(Landroid/content/Context;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAd;->isAdReadyToDisplay(Landroid/content/Context;)Z");
        boolean zSafedk_AppLovinInterstitialAd_isAdReadyToDisplay_4d5afd9f52981ceddaa6e9c097c1b0f7 = safedk_AppLovinInterstitialAd_isAdReadyToDisplay_4d5afd9f52981ceddaa6e9c097c1b0f7(context);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;->isAdReadyToDisplay(Landroid/content/Context;)Z");
        return zSafedk_AppLovinInterstitialAd_isAdReadyToDisplay_4d5afd9f52981ceddaa6e9c097c1b0f7;
    }

    public static AppLovinInterstitialAdDialog safedk_AppLovinInterstitialAd_create_f316b0d7b7af3069385c3345e23f4735(AppLovinSdk p0, Context p1) {
        if (p0 == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (p1 == null) {
            throw new IllegalArgumentException("No context specified");
        }
        return new InterstitialAdDialogCreatorImpl().createInterstitialAdDialog(p0, p1);
    }

    @Deprecated
    public static boolean safedk_AppLovinInterstitialAd_isAdReadyToDisplay_4d5afd9f52981ceddaa6e9c097c1b0f7(Context p0) {
        return AppLovinSdk.getInstance(p0).getAdService().hasPreloadedAd(AppLovinAdSize.INTERSTITIAL);
    }

    @Deprecated
    public static void safedk_AppLovinInterstitialAd_show_2be133ef4782daad58aa169c1180b1dc(Context p0, String p1) {
        if (p0 == null) {
            throw new IllegalArgumentException("No context specified");
        }
        AppLovinSdk appLovinSdk = AppLovinSdk.getInstance(p0);
        if (appLovinSdk == null || appLovinSdk.hasCriticalErrors()) {
            return;
        }
        show(appLovinSdk, p0, p1);
    }

    public static void safedk_AppLovinInterstitialAd_show_6e937e6f597dd60b890c23e84785d102(Context p0) {
        show(p0, null);
    }

    @Deprecated
    public static void safedk_AppLovinInterstitialAd_show_af1d2280bc853d8fdd68b0e65439f206(AppLovinSdk p0, Context p1, String p2) {
        if (p0 == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (p1 == null) {
            throw new IllegalArgumentException("No context specified");
        }
        AppLovinSdkUtils.runOnUiThread(new b(p0, p1, p2));
    }

    public static void show(Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;->show(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAd;->show(Landroid/content/Context;)V");
            safedk_AppLovinInterstitialAd_show_6e937e6f597dd60b890c23e84785d102(context);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;->show(Landroid/content/Context;)V");
        }
    }

    @Deprecated
    public static void show(Context context, String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;->show(Landroid/content/Context;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAd;->show(Landroid/content/Context;Ljava/lang/String;)V");
            safedk_AppLovinInterstitialAd_show_2be133ef4782daad58aa169c1180b1dc(context, str);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;->show(Landroid/content/Context;Ljava/lang/String;)V");
        }
    }

    @Deprecated
    public static void show(AppLovinSdk appLovinSdk, Context context, String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;->show(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAd;->show(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Ljava/lang/String;)V");
            safedk_AppLovinInterstitialAd_show_af1d2280bc853d8fdd68b0e65439f206(appLovinSdk, context, str);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;->show(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Ljava/lang/String;)V");
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialAd;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAd;->onAttachedToWindow()V");
        safedk_AppLovinInterstitialAd_onAttachedToWindow_aadd801feaaf81fde58b237a1e36aff3();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;->onAttachedToWindow()V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_AppLovinInterstitialAd_onAttachedToWindow_aadd801feaaf81fde58b237a1e36aff3() {
        super.onAttachedToWindow();
        if (this.a != null) {
            this.a.show();
        }
    }
}
