package com.google.android.gms.ads;

import android.content.Context;
import android.support.annotation.RequiresPermission;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.Preconditions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes3.dex */
public final class AdView extends BaseAdView {
    /* JADX WARN: Illegal instructions before constructor call */
    public AdView(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdView(Context context, AttributeSet attributeSet) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3, 0);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2, 0);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdView(Context p1, StartTimeStats p2) {
        super(p1, 0);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1, 0);
            Preconditions.checkNotNull(p1, "Context cannot be null");
        }
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void destroy() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->destroy()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->destroy()V");
        safedk_AdView_destroy_65f9b60d0300d516a211b73f981ce123();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->destroy()V");
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ AdListener getAdListener() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.getAdListener();
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        AdListener adListenerSafedk_AdView_getAdListener_6454877f63bd48c17c9cb2b924030d02 = safedk_AdView_getAdListener_6454877f63bd48c17c9cb2b924030d02();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        return adListenerSafedk_AdView_getAdListener_6454877f63bd48c17c9cb2b924030d02;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ AdSize getAdSize() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.getAdSize();
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        AdSize adSizeSafedk_AdView_getAdSize_0891a3de19c00c7690e2619648a77f44 = safedk_AdView_getAdSize_0891a3de19c00c7690e2619648a77f44();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        return adSizeSafedk_AdView_getAdSize_0891a3de19c00c7690e2619648a77f44;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ String getAdUnitId() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.getAdUnitId();
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->getAdUnitId()Ljava/lang/String;");
        String strSafedk_AdView_getAdUnitId_e8a86a19419538a550074dd8b624cb94 = safedk_AdView_getAdUnitId_e8a86a19419538a550074dd8b624cb94();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->getAdUnitId()Ljava/lang/String;");
        return strSafedk_AdView_getAdUnitId_e8a86a19419538a550074dd8b624cb94;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ String getMediationAdapterClassName() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->getMediationAdapterClassName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.getMediationAdapterClassName();
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->getMediationAdapterClassName()Ljava/lang/String;");
        String strSafedk_AdView_getMediationAdapterClassName_90f5028b6bb5fa7c8e05b9685ca24390 = safedk_AdView_getMediationAdapterClassName_90f5028b6bb5fa7c8e05b9685ca24390();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->getMediationAdapterClassName()Ljava/lang/String;");
        return strSafedk_AdView_getMediationAdapterClassName_90f5028b6bb5fa7c8e05b9685ca24390;
    }

    public final VideoController getVideoController() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        VideoController videoControllerSafedk_AdView_getVideoController_afae2046e3e8c24c151da8c7ef5a5395 = safedk_AdView_getVideoController_afae2046e3e8c24c151da8c7ef5a5395();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        return videoControllerSafedk_AdView_getVideoController_afae2046e3e8c24c151da8c7ef5a5395;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ boolean isLoading() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->isLoading()Z");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.isLoading();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->isLoading()Z");
        boolean zSafedk_AdView_isLoading_3572532364c2d199be6086c53dda2b5a = safedk_AdView_isLoading_3572532364c2d199be6086c53dda2b5a();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->isLoading()Z");
        return zSafedk_AdView_isLoading_3572532364c2d199be6086c53dda2b5a;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    @RequiresPermission("android.permission.INTERNET")
    public final /* bridge */ /* synthetic */ void loadAd(AdRequest adRequest) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.loadAd(adRequest);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
        safedk_AdView_loadAd_24836f84fae859f78c9e17d8327adfbe(adRequest);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
    }

    @Override // com.google.android.gms.ads.BaseAdView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void pause() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->pause()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.pause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->pause()V");
        safedk_AdView_pause_840c815929f053eacd9a005cc721e63e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->pause()V");
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void resume() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->resume()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.resume();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->resume()V");
        safedk_AdView_resume_3236b835a698b01372d3df27c3fde3cf();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->resume()V");
    }

    public void safedk_AdView_destroy_65f9b60d0300d516a211b73f981ce123() {
        super.destroy();
    }

    public AdListener safedk_AdView_getAdListener_6454877f63bd48c17c9cb2b924030d02() {
        return super.getAdListener();
    }

    public AdSize safedk_AdView_getAdSize_0891a3de19c00c7690e2619648a77f44() {
        return super.getAdSize();
    }

    public String safedk_AdView_getAdUnitId_e8a86a19419538a550074dd8b624cb94() {
        return super.getAdUnitId();
    }

    public String safedk_AdView_getMediationAdapterClassName_90f5028b6bb5fa7c8e05b9685ca24390() {
        return super.getMediationAdapterClassName();
    }

    public VideoController safedk_AdView_getVideoController_afae2046e3e8c24c151da8c7ef5a5395() {
        if (this.zzut != null) {
            return this.zzut.getVideoController();
        }
        return null;
    }

    public boolean safedk_AdView_isLoading_3572532364c2d199be6086c53dda2b5a() {
        return super.isLoading();
    }

    @RequiresPermission("android.permission.INTERNET")
    public void safedk_AdView_loadAd_24836f84fae859f78c9e17d8327adfbe(AdRequest p0) {
        super.loadAd(p0);
    }

    public void safedk_AdView_pause_840c815929f053eacd9a005cc721e63e() {
        super.pause();
    }

    public void safedk_AdView_resume_3236b835a698b01372d3df27c3fde3cf() {
        super.resume();
    }

    public void safedk_AdView_setAdListener_a438c40ab60420c2b347b47adf8edb3c(AdListener p0) {
        super.setAdListener(p0);
    }

    public void safedk_AdView_setAdSize_ac6b2c34801dc4f4b0a202ee50cdf98c(AdSize p0) {
        super.setAdSize(p0);
    }

    public void safedk_AdView_setAdUnitId_2726da161410df04918f7897ba47dfb9(String p0) {
        super.setAdUnitId(p0);
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void setAdListener(AdListener adListener) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.setAdListener(adListener);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        safedk_AdView_setAdListener_a438c40ab60420c2b347b47adf8edb3c(adListener);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void setAdSize(AdSize adSize) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.setAdSize(adSize);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        safedk_AdView_setAdSize_ac6b2c34801dc4f4b0a202ee50cdf98c(adSize);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void setAdUnitId(String str) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/AdView;->setAdUnitId(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.setAdUnitId(str);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->setAdUnitId(Ljava/lang/String;)V");
        safedk_AdView_setAdUnitId_2726da161410df04918f7897ba47dfb9(str);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdUnitId(Ljava/lang/String;)V");
    }
}
