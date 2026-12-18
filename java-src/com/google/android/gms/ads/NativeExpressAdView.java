package com.google.android.gms.ads;

import android.content.Context;
import android.support.annotation.RequiresPermission;
import android.util.AttributeSet;
import com.google.android.gms.internal.ads.zzadh;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes.dex */
@zzadh
public final class NativeExpressAdView extends BaseAdView {
    /* JADX WARN: Illegal instructions before constructor call */
    public NativeExpressAdView(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeExpressAdView(Context context, AttributeSet attributeSet) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeExpressAdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeExpressAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3, 1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3, 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeExpressAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2, 1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2, 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeExpressAdView(Context p1, StartTimeStats p2) {
        super(p1, 1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/NativeExpressAdView;-><init>(Landroid/content/Context;)V")) {
            super(p1, 1);
        }
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void destroy() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->destroy()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->destroy()V");
        safedk_NativeExpressAdView_destroy_50b16cbc99749609044976e7847245cd();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->destroy()V");
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ AdListener getAdListener() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.getAdListener();
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        AdListener adListenerSafedk_NativeExpressAdView_getAdListener_bc1f6f3b8e75ecfdd378ff48607bceac = safedk_NativeExpressAdView_getAdListener_bc1f6f3b8e75ecfdd378ff48607bceac();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        return adListenerSafedk_NativeExpressAdView_getAdListener_bc1f6f3b8e75ecfdd378ff48607bceac;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ AdSize getAdSize() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.getAdSize();
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        AdSize adSizeSafedk_NativeExpressAdView_getAdSize_a300253da30362e0520146a03b7b7c40 = safedk_NativeExpressAdView_getAdSize_a300253da30362e0520146a03b7b7c40();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        return adSizeSafedk_NativeExpressAdView_getAdSize_a300253da30362e0520146a03b7b7c40;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ String getAdUnitId() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.getAdUnitId();
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->getAdUnitId()Ljava/lang/String;");
        String strSafedk_NativeExpressAdView_getAdUnitId_dccf8d565af64aa354cc2d06d751c6d2 = safedk_NativeExpressAdView_getAdUnitId_dccf8d565af64aa354cc2d06d751c6d2();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->getAdUnitId()Ljava/lang/String;");
        return strSafedk_NativeExpressAdView_getAdUnitId_dccf8d565af64aa354cc2d06d751c6d2;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ String getMediationAdapterClassName() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->getMediationAdapterClassName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.getMediationAdapterClassName();
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->getMediationAdapterClassName()Ljava/lang/String;");
        String strSafedk_NativeExpressAdView_getMediationAdapterClassName_a8457dc59a56d043831e6b0d49f28e55 = safedk_NativeExpressAdView_getMediationAdapterClassName_a8457dc59a56d043831e6b0d49f28e55();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->getMediationAdapterClassName()Ljava/lang/String;");
        return strSafedk_NativeExpressAdView_getMediationAdapterClassName_a8457dc59a56d043831e6b0d49f28e55;
    }

    public final VideoController getVideoController() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        VideoController videoControllerSafedk_NativeExpressAdView_getVideoController_3752ae7f73ebcf7619e744a709bdb581 = safedk_NativeExpressAdView_getVideoController_3752ae7f73ebcf7619e744a709bdb581();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        return videoControllerSafedk_NativeExpressAdView_getVideoController_3752ae7f73ebcf7619e744a709bdb581;
    }

    public final VideoOptions getVideoOptions() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->getVideoOptions()Lcom/google/android/gms/ads/VideoOptions;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->getVideoOptions()Lcom/google/android/gms/ads/VideoOptions;");
        VideoOptions videoOptionsSafedk_NativeExpressAdView_getVideoOptions_e70ce3d148e51bafd1225e6b1d80fbcb = safedk_NativeExpressAdView_getVideoOptions_e70ce3d148e51bafd1225e6b1d80fbcb();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->getVideoOptions()Lcom/google/android/gms/ads/VideoOptions;");
        return videoOptionsSafedk_NativeExpressAdView_getVideoOptions_e70ce3d148e51bafd1225e6b1d80fbcb;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ boolean isLoading() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->isLoading()Z");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.isLoading();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->isLoading()Z");
        boolean zSafedk_NativeExpressAdView_isLoading_b23157b4f61e2f4b3610717544ce0685 = safedk_NativeExpressAdView_isLoading_b23157b4f61e2f4b3610717544ce0685();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->isLoading()Z");
        return zSafedk_NativeExpressAdView_isLoading_b23157b4f61e2f4b3610717544ce0685;
    }

    @Override // com.google.android.gms.ads.BaseAdView
    @RequiresPermission("android.permission.INTERNET")
    public final /* bridge */ /* synthetic */ void loadAd(AdRequest adRequest) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.loadAd(adRequest);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
        safedk_NativeExpressAdView_loadAd_1411262bf825f4ccef788d9afcce6bac(adRequest);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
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
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->pause()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.pause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->pause()V");
        safedk_NativeExpressAdView_pause_ec0c9535e8ba377bfb1aaeb38cb29148();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->pause()V");
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void resume() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->resume()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.resume();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->resume()V");
        safedk_NativeExpressAdView_resume_90c4d80648b42e488b2a0bb4929ebfa2();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->resume()V");
    }

    public void safedk_NativeExpressAdView_destroy_50b16cbc99749609044976e7847245cd() {
        super.destroy();
    }

    public AdListener safedk_NativeExpressAdView_getAdListener_bc1f6f3b8e75ecfdd378ff48607bceac() {
        return super.getAdListener();
    }

    public AdSize safedk_NativeExpressAdView_getAdSize_a300253da30362e0520146a03b7b7c40() {
        return super.getAdSize();
    }

    public String safedk_NativeExpressAdView_getAdUnitId_dccf8d565af64aa354cc2d06d751c6d2() {
        return super.getAdUnitId();
    }

    public String safedk_NativeExpressAdView_getMediationAdapterClassName_a8457dc59a56d043831e6b0d49f28e55() {
        return super.getMediationAdapterClassName();
    }

    public VideoController safedk_NativeExpressAdView_getVideoController_3752ae7f73ebcf7619e744a709bdb581() {
        return this.zzut.getVideoController();
    }

    public VideoOptions safedk_NativeExpressAdView_getVideoOptions_e70ce3d148e51bafd1225e6b1d80fbcb() {
        return this.zzut.getVideoOptions();
    }

    public boolean safedk_NativeExpressAdView_isLoading_b23157b4f61e2f4b3610717544ce0685() {
        return super.isLoading();
    }

    @RequiresPermission("android.permission.INTERNET")
    public void safedk_NativeExpressAdView_loadAd_1411262bf825f4ccef788d9afcce6bac(AdRequest p0) {
        super.loadAd(p0);
    }

    public void safedk_NativeExpressAdView_pause_ec0c9535e8ba377bfb1aaeb38cb29148() {
        super.pause();
    }

    public void safedk_NativeExpressAdView_resume_90c4d80648b42e488b2a0bb4929ebfa2() {
        super.resume();
    }

    public void safedk_NativeExpressAdView_setAdListener_898a042ebc78fb4e12716bcd5708b3b3(AdListener p0) {
        super.setAdListener(p0);
    }

    public void safedk_NativeExpressAdView_setAdSize_96ac1fcd919e671088a51c9387c6b393(AdSize p0) {
        super.setAdSize(p0);
    }

    public void safedk_NativeExpressAdView_setAdUnitId_1a4046870c43a7c56ba98e37cb427c68(String p0) {
        super.setAdUnitId(p0);
    }

    public void safedk_NativeExpressAdView_setVideoOptions_1f95bd5c001f2c5b8a223b4bd453e4c4(VideoOptions p0) {
        this.zzut.setVideoOptions(p0);
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void setAdListener(AdListener adListener) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.setAdListener(adListener);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        safedk_NativeExpressAdView_setAdListener_898a042ebc78fb4e12716bcd5708b3b3(adListener);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void setAdSize(AdSize adSize) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.setAdSize(adSize);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        safedk_NativeExpressAdView_setAdSize_96ac1fcd919e671088a51c9387c6b393(adSize);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
    }

    @Override // com.google.android.gms.ads.BaseAdView
    public final /* bridge */ /* synthetic */ void setAdUnitId(String str) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->setAdUnitId(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.setAdUnitId(str);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->setAdUnitId(Ljava/lang/String;)V");
        safedk_NativeExpressAdView_setAdUnitId_1a4046870c43a7c56ba98e37cb427c68(str);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->setAdUnitId(Ljava/lang/String;)V");
    }

    public final void setVideoOptions(VideoOptions videoOptions) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/NativeExpressAdView;->setVideoOptions(Lcom/google/android/gms/ads/VideoOptions;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/NativeExpressAdView;->setVideoOptions(Lcom/google/android/gms/ads/VideoOptions;)V");
            safedk_NativeExpressAdView_setVideoOptions_1f95bd5c001f2c5b8a223b4bd453e4c4(videoOptions);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/NativeExpressAdView;->setVideoOptions(Lcom/google/android/gms/ads/VideoOptions;)V");
        }
    }
}
