package com.applovin.adview;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.impl.adview.AdViewControllerImpl;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdView extends RelativeLayout {
    public static final String NAMESPACE = "http://schemas.applovin.com/android/1.0";
    private AdViewController a;

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinAdView(Context context, AttributeSet attributeSet) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinAdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppLovinAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            a(null, null, null, p1, p2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AppLovinAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinAdView(AppLovinAdSize appLovinAdSize, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinAdSize;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(appLovinAdSize, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinAdSize;Landroid/content/Context;)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AppLovinAdView(AppLovinAdSize p1, Context p2, StartTimeStats p3) {
        this(p1, (String) null, p2);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinAdSize;Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinAdSize;Landroid/content/Context;)V")) {
            this(p1, (String) null, p2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinAdView(AppLovinAdSize appLovinAdSize, String str, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinAdSize;Ljava/lang/String;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(appLovinAdSize, str, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinAdSize;Ljava/lang/String;Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppLovinAdView(AppLovinAdSize p1, String p2, Context p3, StartTimeStats p4) {
        super(p3);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinAdSize;Ljava/lang/String;Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinAdSize;Ljava/lang/String;Landroid/content/Context;)V")) {
        } else {
            super(p3);
            a(p1, p2, null, p3, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinAdView(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinSdk;Lcom/applovin/sdk/AppLovinAdSize;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(appLovinSdk, appLovinAdSize, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinSdk;Lcom/applovin/sdk/AppLovinAdSize;Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppLovinAdView(AppLovinSdk p1, AppLovinAdSize p2, Context p3, StartTimeStats p4) {
        super(p3);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinSdk;Lcom/applovin/sdk/AppLovinAdSize;Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinAdView;-><init>(Lcom/applovin/sdk/AppLovinSdk;Lcom/applovin/sdk/AppLovinAdSize;Landroid/content/Context;)V")) {
        } else {
            super(p3);
            a(p2, null, p1, p3, null);
        }
    }

    private void a(AttributeSet attributeSet, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->a(Landroid/util/AttributeSet;Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->a(Landroid/util/AttributeSet;Landroid/content/Context;)V");
            safedk_AppLovinAdView_a_bbf3731d361bb25ad3349b152bf8db68(attributeSet, context);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->a(Landroid/util/AttributeSet;Landroid/content/Context;)V");
        }
    }

    private void a(AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, Context context, AttributeSet attributeSet) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->a(Lcom/applovin/sdk/AppLovinAdSize;Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->a(Lcom/applovin/sdk/AppLovinAdSize;Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Landroid/util/AttributeSet;)V");
            safedk_AppLovinAdView_a_2f370cedf6e56acdd8b9abfa523a2650(appLovinAdSize, str, appLovinSdk, context, attributeSet);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->a(Lcom/applovin/sdk/AppLovinAdSize;Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Landroid/util/AttributeSet;)V");
        }
    }

    private void safedk_AppLovinAdView_a_2f370cedf6e56acdd8b9abfa523a2650(AppLovinAdSize p0, String p1, AppLovinSdk p2, Context p3, AttributeSet p4) {
        if (isInEditMode()) {
            a(p4, p3);
            return;
        }
        AdViewControllerImpl adViewControllerImpl = new AdViewControllerImpl();
        adViewControllerImpl.initializeAdView(this, p3, p0, p1, p2, p4);
        this.a = adViewControllerImpl;
    }

    private void safedk_AppLovinAdView_a_bbf3731d361bb25ad3349b152bf8db68(AttributeSet p0, Context p1) {
        DisplayMetrics displayMetrics = p1.getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int iApplyDimension = (int) TypedValue.applyDimension(1, 50.0f, displayMetrics);
        TextView textView = new TextView(p1);
        textView.setBackgroundColor(Color.rgb(220, 220, 220));
        textView.setTextColor(-16777216);
        textView.setText("AppLovin Ad");
        textView.setGravity(17);
        if (textView != null) {
            addView(textView, i, iApplyDimension);
        }
    }

    public void destroy() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->destroy()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->destroy()V");
            safedk_AppLovinAdView_destroy_d42467b9e1d85a049d94ea1e7ec6e92b();
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->destroy()V");
        }
    }

    public AdViewController getAdViewController() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->getAdViewController()Lcom/applovin/adview/AdViewController;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->getAdViewController()Lcom/applovin/adview/AdViewController;");
        AdViewController adViewControllerSafedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26 = safedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->getAdViewController()Lcom/applovin/adview/AdViewController;");
        return adViewControllerSafedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26;
    }

    public AppLovinAdSize getSize() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->getSize()Lcom/applovin/sdk/AppLovinAdSize;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->getSize()Lcom/applovin/sdk/AppLovinAdSize;");
        AppLovinAdSize appLovinAdSizeSafedk_AppLovinAdView_getSize_96aa1f02b2464e456722a65b2460cb8c = safedk_AppLovinAdView_getSize_96aa1f02b2464e456722a65b2460cb8c();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->getSize()Lcom/applovin/sdk/AppLovinAdSize;");
        return appLovinAdSizeSafedk_AppLovinAdView_getSize_96aa1f02b2464e456722a65b2460cb8c;
    }

    public String getZoneId() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->getZoneId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->getZoneId()Ljava/lang/String;");
        String strSafedk_AppLovinAdView_getZoneId_4cb0d932fd67d69b0b65e6e507f8f8a3 = safedk_AppLovinAdView_getZoneId_4cb0d932fd67d69b0b65e6e507f8f8a3();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->getZoneId()Ljava/lang/String;");
        return strSafedk_AppLovinAdView_getZoneId_4cb0d932fd67d69b0b65e6e507f8f8a3;
    }

    @Deprecated
    public boolean isAdReadyToDisplay() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->isAdReadyToDisplay()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->isAdReadyToDisplay()Z");
        boolean zSafedk_AppLovinAdView_isAdReadyToDisplay_6009a40f616defcd9795f917adbf386e = safedk_AppLovinAdView_isAdReadyToDisplay_6009a40f616defcd9795f917adbf386e();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->isAdReadyToDisplay()Z");
        return zSafedk_AppLovinAdView_isAdReadyToDisplay_6009a40f616defcd9795f917adbf386e;
    }

    public void loadNextAd() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->loadNextAd()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->loadNextAd()V");
            safedk_AppLovinAdView_loadNextAd_adc602310b4f16577bba46f8404b507b();
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->loadNextAd()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->onDetachedFromWindow()V");
        safedk_AppLovinAdView_onDetachedFromWindow_04bcedb676897227f4e23fa6d9ee2615();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->onDetachedFromWindow()V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onVisibilityChanged(view, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_AppLovinAdView_onVisibilityChanged_8d9181060ad959df576e2aa57d18c615(view, i);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    public void pause() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->pause()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->pause()V");
            safedk_AppLovinAdView_pause_87213901fcd03b34d84096557da3cb18();
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->pause()V");
        }
    }

    public void renderAd(AppLovinAd appLovinAd) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->renderAd(Lcom/applovin/sdk/AppLovinAd;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->renderAd(Lcom/applovin/sdk/AppLovinAd;)V");
            safedk_AppLovinAdView_renderAd_e12a2b7d1e94bdd3b26128f737ff4bb9(appLovinAd);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->renderAd(Lcom/applovin/sdk/AppLovinAd;)V");
        }
    }

    @Deprecated
    public void renderAd(AppLovinAd appLovinAd, String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->renderAd(Lcom/applovin/sdk/AppLovinAd;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->renderAd(Lcom/applovin/sdk/AppLovinAd;Ljava/lang/String;)V");
            safedk_AppLovinAdView_renderAd_0f38d58ff110489a39d23fdcb649545b(appLovinAd, str);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->renderAd(Lcom/applovin/sdk/AppLovinAd;Ljava/lang/String;)V");
        }
    }

    public void resume() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->resume()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->resume()V");
            safedk_AppLovinAdView_resume_aa4ea279c0ed7499556757a387f030cd();
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->resume()V");
        }
    }

    public void safedk_AppLovinAdView_destroy_d42467b9e1d85a049d94ea1e7ec6e92b() {
        if (this.a != null) {
            this.a.destroy();
        }
    }

    public AdViewController safedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26() {
        return this.a;
    }

    public AppLovinAdSize safedk_AppLovinAdView_getSize_96aa1f02b2464e456722a65b2460cb8c() {
        if (this.a != null) {
            return this.a.getSize();
        }
        return null;
    }

    public String safedk_AppLovinAdView_getZoneId_4cb0d932fd67d69b0b65e6e507f8f8a3() {
        if (this.a != null) {
            return this.a.getZoneId();
        }
        return null;
    }

    @Deprecated
    public boolean safedk_AppLovinAdView_isAdReadyToDisplay_6009a40f616defcd9795f917adbf386e() {
        return this.a != null && this.a.isAdReadyToDisplay();
    }

    public void safedk_AppLovinAdView_loadNextAd_adc602310b4f16577bba46f8404b507b() {
        if (this.a != null) {
            this.a.loadNextAd();
        } else {
            Log.i(AppLovinLogger.SDK_TAG, "Unable to load next ad: AppLovinAdView is not initialized.");
        }
    }

    protected void safedk_AppLovinAdView_onDetachedFromWindow_04bcedb676897227f4e23fa6d9ee2615() {
        if (this.a != null) {
            this.a.onDetachedFromWindow();
        }
        super.onDetachedFromWindow();
    }

    protected void safedk_AppLovinAdView_onVisibilityChanged_8d9181060ad959df576e2aa57d18c615(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        if (this.a != null) {
            this.a.onVisibilityChanged(p1);
        }
    }

    public void safedk_AppLovinAdView_pause_87213901fcd03b34d84096557da3cb18() {
        if (this.a != null) {
            this.a.pause();
        }
    }

    @Deprecated
    public void safedk_AppLovinAdView_renderAd_0f38d58ff110489a39d23fdcb649545b(AppLovinAd p0, String p1) {
        if (this.a != null) {
            this.a.renderAd(p0, p1);
        }
    }

    public void safedk_AppLovinAdView_renderAd_e12a2b7d1e94bdd3b26128f737ff4bb9(AppLovinAd p0) {
        renderAd(p0, null);
    }

    public void safedk_AppLovinAdView_resume_aa4ea279c0ed7499556757a387f030cd() {
        if (this.a != null) {
            this.a.resume();
        }
    }

    public void safedk_AppLovinAdView_setAdClickListener_96f06b20390a67687d1c7a40e76bfebd(AppLovinAdClickListener p0) {
        if (this.a != null) {
            this.a.setAdClickListener(p0);
        }
    }

    public void safedk_AppLovinAdView_setAdDisplayListener_83009c552c9136f4226435c8b4ce886f(AppLovinAdDisplayListener p0) {
        if (this.a != null) {
            this.a.setAdDisplayListener(p0);
        }
    }

    public void safedk_AppLovinAdView_setAdLoadListener_f6909a668ecce46b2b66fbba5d983aa0(AppLovinAdLoadListener p0) {
        if (this.a != null) {
            this.a.setAdLoadListener(p0);
        }
    }

    public void safedk_AppLovinAdView_setAdVideoPlaybackListener_70c55fe7d3e35f39681d5d3a167d55ff(AppLovinAdVideoPlaybackListener p0) {
        if (this.a != null) {
            this.a.setAdVideoPlaybackListener(p0);
        }
    }

    public void safedk_AppLovinAdView_setAdViewEventListener_200953ec474ee1f01373cc4d16b8171f(AppLovinAdViewEventListener p0) {
        if (this.a != null) {
            this.a.setAdViewEventListener(p0);
        }
    }

    public void safedk_AppLovinAdView_setAutoDestroy_e1865ef299b9fb29b76ae598dc5155f8(boolean p0) {
        if (this.a != null) {
            this.a.setAutoDestroy(p0);
        }
    }

    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
            safedk_AppLovinAdView_setAdClickListener_96f06b20390a67687d1c7a40e76bfebd(appLovinAdClickListener);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
        }
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
            safedk_AppLovinAdView_setAdDisplayListener_83009c552c9136f4226435c8b4ce886f(appLovinAdDisplayListener);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
        }
    }

    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->setAdLoadListener(Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAdLoadListener(Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
            safedk_AppLovinAdView_setAdLoadListener_f6909a668ecce46b2b66fbba5d983aa0(appLovinAdLoadListener);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAdLoadListener(Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
        }
    }

    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
            safedk_AppLovinAdView_setAdVideoPlaybackListener_70c55fe7d3e35f39681d5d3a167d55ff(appLovinAdVideoPlaybackListener);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
        }
    }

    public void setAdViewEventListener(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->setAdViewEventListener(Lcom/applovin/adview/AppLovinAdViewEventListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAdViewEventListener(Lcom/applovin/adview/AppLovinAdViewEventListener;)V");
            safedk_AppLovinAdView_setAdViewEventListener_200953ec474ee1f01373cc4d16b8171f(appLovinAdViewEventListener);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAdViewEventListener(Lcom/applovin/adview/AppLovinAdViewEventListener;)V");
        }
    }

    public void setAutoDestroy(boolean z) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdView;->setAutoDestroy(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->setAutoDestroy(Z)V");
            safedk_AppLovinAdView_setAutoDestroy_e1865ef299b9fb29b76ae598dc5155f8(z);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->setAutoDestroy(Z)V");
        }
    }
}
