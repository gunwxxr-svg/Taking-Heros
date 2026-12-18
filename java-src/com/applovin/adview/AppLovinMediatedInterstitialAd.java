package com.applovin.adview;

import android.app.Activity;
import android.util.AttributeSet;
import android.view.View;
import com.applovin.impl.adview.InterstitialAdDialogCreatorImpl;
import com.applovin.impl.adview.MediatedInterstitialAdDialogCreatorImpl;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinMediatedInterstitialAd extends View {
    private AppLovinInterstitialAdDialog a;

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinMediatedInterstitialAd(Activity activity, AttributeSet attributeSet) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinMediatedInterstitialAd;-><init>(Landroid/app/Activity;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(activity, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinMediatedInterstitialAd;-><init>(Landroid/app/Activity;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinMediatedInterstitialAd(Activity activity, AttributeSet attributeSet, int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinMediatedInterstitialAd;-><init>(Landroid/app/Activity;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(activity, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinMediatedInterstitialAd;-><init>(Landroid/app/Activity;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppLovinMediatedInterstitialAd(Activity p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinMediatedInterstitialAd;-><init>(Landroid/app/Activity;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinMediatedInterstitialAd;-><init>(Landroid/app/Activity;Landroid/util/AttributeSet;I)V")) {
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
    private AppLovinMediatedInterstitialAd(Activity p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinMediatedInterstitialAd;-><init>(Landroid/app/Activity;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinMediatedInterstitialAd;-><init>(Landroid/app/Activity;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    public static AppLovinInterstitialAdDialog create(AppLovinSdk appLovinSdk, Activity activity) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/app/Activity;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/app/Activity;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogSafedk_AppLovinMediatedInterstitialAd_create_f134639a2706e06ed5572c949c691aa6 = safedk_AppLovinMediatedInterstitialAd_create_f134639a2706e06ed5572c949c691aa6(appLovinSdk, activity);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/app/Activity;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
        return appLovinInterstitialAdDialogSafedk_AppLovinMediatedInterstitialAd_create_f134639a2706e06ed5572c949c691aa6;
    }

    public static boolean isAdReadyToDisplay(Activity activity) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->isAdReadyToDisplay(Landroid/app/Activity;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->isAdReadyToDisplay(Landroid/app/Activity;)Z");
        boolean zSafedk_AppLovinMediatedInterstitialAd_isAdReadyToDisplay_506eb8c624862df0f58384ac89fe8fd4 = safedk_AppLovinMediatedInterstitialAd_isAdReadyToDisplay_506eb8c624862df0f58384ac89fe8fd4(activity);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->isAdReadyToDisplay(Landroid/app/Activity;)Z");
        return zSafedk_AppLovinMediatedInterstitialAd_isAdReadyToDisplay_506eb8c624862df0f58384ac89fe8fd4;
    }

    public static AppLovinInterstitialAdDialog safedk_AppLovinMediatedInterstitialAd_create_f134639a2706e06ed5572c949c691aa6(AppLovinSdk p0, Activity p1) {
        if (p0 == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (p1 == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        return new MediatedInterstitialAdDialogCreatorImpl().createInterstitialAdDialog(p0, p1);
    }

    public static boolean safedk_AppLovinMediatedInterstitialAd_isAdReadyToDisplay_506eb8c624862df0f58384ac89fe8fd4(Activity p0) {
        return AppLovinSdk.getInstance(p0).getAdService().hasPreloadedAd(AppLovinAdSize.INTERSTITIAL);
    }

    public static void safedk_AppLovinMediatedInterstitialAd_show_06f337387bd15c9d13f21885f6b037da(Activity p0) {
        if (p0 == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        AppLovinSdk appLovinSdk = AppLovinSdk.getInstance(p0);
        if (appLovinSdk == null || appLovinSdk.hasCriticalErrors()) {
            return;
        }
        show(appLovinSdk, p0);
    }

    @Deprecated
    public static void safedk_AppLovinMediatedInterstitialAd_show_de85b0cfddd29ec1136fa08ba8972ced(AppLovinSdk p0, Activity p1) {
        if (p0 == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (p1 == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        p1.runOnUiThread(new c(p0, p1));
    }

    public static void show(Activity activity) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->show(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->show(Landroid/app/Activity;)V");
            safedk_AppLovinMediatedInterstitialAd_show_06f337387bd15c9d13f21885f6b037da(activity);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->show(Landroid/app/Activity;)V");
        }
    }

    @Deprecated
    public static void show(AppLovinSdk appLovinSdk, Activity activity) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->show(Lcom/applovin/sdk/AppLovinSdk;Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->show(Lcom/applovin/sdk/AppLovinSdk;Landroid/app/Activity;)V");
            safedk_AppLovinMediatedInterstitialAd_show_de85b0cfddd29ec1136fa08ba8972ced(appLovinSdk, activity);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->show(Lcom/applovin/sdk/AppLovinSdk;Landroid/app/Activity;)V");
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->onAttachedToWindow()V");
        safedk_AppLovinMediatedInterstitialAd_onAttachedToWindow_a25dc7654a7da933bf0e0e2f69526af1();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinMediatedInterstitialAd;->onAttachedToWindow()V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_AppLovinMediatedInterstitialAd_onAttachedToWindow_a25dc7654a7da933bf0e0e2f69526af1() {
        super.onAttachedToWindow();
        if (this.a != null) {
            this.a.show();
        }
    }
}
