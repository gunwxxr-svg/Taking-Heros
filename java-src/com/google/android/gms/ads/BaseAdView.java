package com.google.android.gms.ads;

import android.content.Context;
import android.support.annotation.RequiresPermission;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.doubleclick.AppEventListener;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzjd;
import com.google.android.gms.internal.ads.zzly;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
class BaseAdView extends ViewGroup {
    protected final zzly zzut;

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseAdView(Context context, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BaseAdView(Context p1, int p2, StartTimeStats p3) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;I)V")) {
        } else {
            super(p1);
            this.zzut = new zzly(this, p2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseAdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseAdView(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BaseAdView(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
        } else {
            super(p1, p2, p3);
            this.zzut = new zzly(this, p2, false, p4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BaseAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/BaseAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2);
            this.zzut = new zzly(this, p2, false, p3);
        }
    }

    public void destroy() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->destroy()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->destroy()V");
            safedk_BaseAdView_destroy_5e7dffc6e8f7160499c56df81a3a50d6();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->destroy()V");
        }
    }

    public AdListener getAdListener() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        AdListener adListenerSafedk_BaseAdView_getAdListener_df2686a42b6f2e11b9754d7eca9473e5 = safedk_BaseAdView_getAdListener_df2686a42b6f2e11b9754d7eca9473e5();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        return adListenerSafedk_BaseAdView_getAdListener_df2686a42b6f2e11b9754d7eca9473e5;
    }

    public AdSize getAdSize() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        AdSize adSizeSafedk_BaseAdView_getAdSize_167afc171438b2794908fbd99b79a31d = safedk_BaseAdView_getAdSize_167afc171438b2794908fbd99b79a31d();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        return adSizeSafedk_BaseAdView_getAdSize_167afc171438b2794908fbd99b79a31d;
    }

    public String getAdUnitId() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->getAdUnitId()Ljava/lang/String;");
        String strSafedk_BaseAdView_getAdUnitId_94675bb2e711eead55cb81f88c198148 = safedk_BaseAdView_getAdUnitId_94675bb2e711eead55cb81f88c198148();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->getAdUnitId()Ljava/lang/String;");
        return strSafedk_BaseAdView_getAdUnitId_94675bb2e711eead55cb81f88c198148;
    }

    public String getMediationAdapterClassName() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->getMediationAdapterClassName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->getMediationAdapterClassName()Ljava/lang/String;");
        String strSafedk_BaseAdView_getMediationAdapterClassName_eb35386eeb2e00b55cd512784cb7d3ca = safedk_BaseAdView_getMediationAdapterClassName_eb35386eeb2e00b55cd512784cb7d3ca();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->getMediationAdapterClassName()Ljava/lang/String;");
        return strSafedk_BaseAdView_getMediationAdapterClassName_eb35386eeb2e00b55cd512784cb7d3ca;
    }

    public boolean isLoading() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->isLoading()Z");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->isLoading()Z");
        boolean zSafedk_BaseAdView_isLoading_3ac904060cb562ad5e66af2246e229a0 = safedk_BaseAdView_isLoading_3ac904060cb562ad5e66af2246e229a0();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->isLoading()Z");
        return zSafedk_BaseAdView_isLoading_3ac904060cb562ad5e66af2246e229a0;
    }

    @RequiresPermission("android.permission.INTERNET")
    public void loadAd(AdRequest adRequest) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
            safedk_BaseAdView_loadAd_94743a8b9b3b1c1a2f061d796e97371d(adRequest);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->onLayout(ZIIII)V");
            safedk_BaseAdView_onLayout_c3760278ca5324328e6f732722aef302(z, i, i2, i3, i4);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->onMeasure(II)V");
            safedk_BaseAdView_onMeasure_6916b7a32d066acd0db47429794f6459(i, i2);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->onMeasure(II)V");
        }
    }

    public void pause() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->pause()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->pause()V");
            safedk_BaseAdView_pause_7a5952881bd073829b5220a15150c447();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->pause()V");
        }
    }

    public void resume() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->resume()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->resume()V");
            safedk_BaseAdView_resume_cbfc2b1224fcdd046fd325ea64c873ca();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->resume()V");
        }
    }

    public void safedk_BaseAdView_destroy_5e7dffc6e8f7160499c56df81a3a50d6() {
        this.zzut.destroy();
    }

    public AdListener safedk_BaseAdView_getAdListener_df2686a42b6f2e11b9754d7eca9473e5() {
        return this.zzut.getAdListener();
    }

    public AdSize safedk_BaseAdView_getAdSize_167afc171438b2794908fbd99b79a31d() {
        return this.zzut.getAdSize();
    }

    public String safedk_BaseAdView_getAdUnitId_94675bb2e711eead55cb81f88c198148() {
        return this.zzut.getAdUnitId();
    }

    public String safedk_BaseAdView_getMediationAdapterClassName_eb35386eeb2e00b55cd512784cb7d3ca() {
        return this.zzut.getMediationAdapterClassName();
    }

    public boolean safedk_BaseAdView_isLoading_3ac904060cb562ad5e66af2246e229a0() {
        return this.zzut.isLoading();
    }

    @RequiresPermission("android.permission.INTERNET")
    public void safedk_BaseAdView_loadAd_94743a8b9b3b1c1a2f061d796e97371d(AdRequest p0) {
        this.zzut.zza(p0.zzay());
    }

    protected void safedk_BaseAdView_onLayout_c3760278ca5324328e6f732722aef302(boolean p0, int p1, int p2, int p3, int p4) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i = ((p3 - p1) - measuredWidth) / 2;
        int i2 = ((p4 - p2) - measuredHeight) / 2;
        childAt.layout(i, i2, measuredWidth + i, measuredHeight + i2);
    }

    protected void safedk_BaseAdView_onMeasure_6916b7a32d066acd0db47429794f6459(int p0, int p1) {
        int heightInPixels;
        int i;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            AdSize adSize = null;
            try {
                adSize = getAdSize();
            } catch (NullPointerException e) {
                zzane.zzb("Unable to retrieve ad size.", e);
            }
            if (adSize != null) {
                Context context = getContext();
                int widthInPixels = adSize.getWidthInPixels(context);
                heightInPixels = adSize.getHeightInPixels(context);
                i = widthInPixels;
            } else {
                heightInPixels = 0;
                i = 0;
            }
        } else {
            measureChild(childAt, p0, p1);
            int measuredWidth = childAt.getMeasuredWidth();
            heightInPixels = childAt.getMeasuredHeight();
            i = measuredWidth;
        }
        setMeasuredDimension(View.resolveSize(Math.max(i, getSuggestedMinimumWidth()), p0), View.resolveSize(Math.max(heightInPixels, getSuggestedMinimumHeight()), p1));
    }

    public void safedk_BaseAdView_pause_7a5952881bd073829b5220a15150c447() {
        this.zzut.pause();
    }

    public void safedk_BaseAdView_resume_cbfc2b1224fcdd046fd325ea64c873ca() {
        this.zzut.resume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void safedk_BaseAdView_setAdListener_ab3a038f420ada7c79bf5f3c11c61a13(AdListener adListener) {
        this.zzut.setAdListener(adListener);
        if (adListener == 0) {
            this.zzut.zza((zzjd) null);
            this.zzut.setAppEventListener(null);
            return;
        }
        if (adListener instanceof zzjd) {
            this.zzut.zza((zzjd) adListener);
        }
        if (adListener instanceof AppEventListener) {
            this.zzut.setAppEventListener((AppEventListener) adListener);
        }
    }

    public void safedk_BaseAdView_setAdSize_6521a32bec04b0f78a85074d4b8f5086(AdSize p0) {
        this.zzut.setAdSizes(p0);
    }

    public void safedk_BaseAdView_setAdUnitId_675dfa98f0ef41af42993584baf543a5(String p0) {
        this.zzut.setAdUnitId(p0);
    }

    public void setAdListener(AdListener adListener) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
            safedk_BaseAdView_setAdListener_ab3a038f420ada7c79bf5f3c11c61a13(adListener);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        }
    }

    public void setAdSize(AdSize adSize) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
            safedk_BaseAdView_setAdSize_6521a32bec04b0f78a85074d4b8f5086(adSize);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        }
    }

    public void setAdUnitId(String str) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/BaseAdView;->setAdUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/BaseAdView;->setAdUnitId(Ljava/lang/String;)V");
            safedk_BaseAdView_setAdUnitId_675dfa98f0ef41af42993584baf543a5(str);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/BaseAdView;->setAdUnitId(Ljava/lang/String;)V");
        }
    }
}
