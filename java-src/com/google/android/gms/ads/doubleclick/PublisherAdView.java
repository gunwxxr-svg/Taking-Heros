package com.google.android.gms.ads.doubleclick;

import android.content.Context;
import android.support.annotation.RequiresPermission;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.Correlator;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzks;
import com.google.android.gms.internal.ads.zzly;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes3.dex */
public final class PublisherAdView extends ViewGroup {
    private final zzly zzut;

    /* JADX WARN: Illegal instructions before constructor call */
    public PublisherAdView(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PublisherAdView(Context context, AttributeSet attributeSet) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PublisherAdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PublisherAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            this.zzut = new zzly(this, p2, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PublisherAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.zzut = new zzly(this, p2, true);
        Preconditions.checkNotNull(p1, "Context cannot be null");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PublisherAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/doubleclick/PublisherAdView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.zzut = new zzly(this);
        }
    }

    public final void destroy() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->destroy()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->destroy()V");
            safedk_PublisherAdView_destroy_c7fceb538f6cde980c62ba002f535b4c();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->destroy()V");
        }
    }

    public final AdListener getAdListener() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        AdListener adListenerSafedk_PublisherAdView_getAdListener_ff457337b97ab5cc96812ec678f33bb4 = safedk_PublisherAdView_getAdListener_ff457337b97ab5cc96812ec678f33bb4();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        return adListenerSafedk_PublisherAdView_getAdListener_ff457337b97ab5cc96812ec678f33bb4;
    }

    public final AdSize getAdSize() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        AdSize adSizeSafedk_PublisherAdView_getAdSize_3aceb2ed00b9050bee0adfd977c71df8 = safedk_PublisherAdView_getAdSize_3aceb2ed00b9050bee0adfd977c71df8();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        return adSizeSafedk_PublisherAdView_getAdSize_3aceb2ed00b9050bee0adfd977c71df8;
    }

    public final AdSize[] getAdSizes() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdSizes()[Lcom/google/android/gms/ads/AdSize;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (AdSize[]) DexBridge.generateEmptyObject("[Lcom/google/android/gms/ads/AdSize;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdSizes()[Lcom/google/android/gms/ads/AdSize;");
        AdSize[] adSizeArrSafedk_PublisherAdView_getAdSizes_eba71eaa7a6a6a476615534cc7a77a28 = safedk_PublisherAdView_getAdSizes_eba71eaa7a6a6a476615534cc7a77a28();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdSizes()[Lcom/google/android/gms/ads/AdSize;");
        return adSizeArrSafedk_PublisherAdView_getAdSizes_eba71eaa7a6a6a476615534cc7a77a28;
    }

    public final String getAdUnitId() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdUnitId()Ljava/lang/String;");
        String strSafedk_PublisherAdView_getAdUnitId_c33bb66d4b4efdddbba060b4f262d9e3 = safedk_PublisherAdView_getAdUnitId_c33bb66d4b4efdddbba060b4f262d9e3();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAdUnitId()Ljava/lang/String;");
        return strSafedk_PublisherAdView_getAdUnitId_c33bb66d4b4efdddbba060b4f262d9e3;
    }

    public final AppEventListener getAppEventListener() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAppEventListener()Lcom/google/android/gms/ads/doubleclick/AppEventListener;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAppEventListener()Lcom/google/android/gms/ads/doubleclick/AppEventListener;");
        AppEventListener appEventListenerSafedk_PublisherAdView_getAppEventListener_621246077e642ce95779e3beed5c798a = safedk_PublisherAdView_getAppEventListener_621246077e642ce95779e3beed5c798a();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getAppEventListener()Lcom/google/android/gms/ads/doubleclick/AppEventListener;");
        return appEventListenerSafedk_PublisherAdView_getAppEventListener_621246077e642ce95779e3beed5c798a;
    }

    public final String getMediationAdapterClassName() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getMediationAdapterClassName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getMediationAdapterClassName()Ljava/lang/String;");
        String strSafedk_PublisherAdView_getMediationAdapterClassName_9039c3312f89e2db49f6f10710f5a56e = safedk_PublisherAdView_getMediationAdapterClassName_9039c3312f89e2db49f6f10710f5a56e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getMediationAdapterClassName()Ljava/lang/String;");
        return strSafedk_PublisherAdView_getMediationAdapterClassName_9039c3312f89e2db49f6f10710f5a56e;
    }

    public final OnCustomRenderedAdLoadedListener getOnCustomRenderedAdLoadedListener() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getOnCustomRenderedAdLoadedListener()Lcom/google/android/gms/ads/doubleclick/OnCustomRenderedAdLoadedListener;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getOnCustomRenderedAdLoadedListener()Lcom/google/android/gms/ads/doubleclick/OnCustomRenderedAdLoadedListener;");
        OnCustomRenderedAdLoadedListener onCustomRenderedAdLoadedListenerSafedk_PublisherAdView_getOnCustomRenderedAdLoadedListener_254b4bdf1788efc64a91c8ce5f1f0d28 = safedk_PublisherAdView_getOnCustomRenderedAdLoadedListener_254b4bdf1788efc64a91c8ce5f1f0d28();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getOnCustomRenderedAdLoadedListener()Lcom/google/android/gms/ads/doubleclick/OnCustomRenderedAdLoadedListener;");
        return onCustomRenderedAdLoadedListenerSafedk_PublisherAdView_getOnCustomRenderedAdLoadedListener_254b4bdf1788efc64a91c8ce5f1f0d28;
    }

    public final VideoController getVideoController() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        VideoController videoControllerSafedk_PublisherAdView_getVideoController_dcb23881c8d859d6ea03e9d8f165db23 = safedk_PublisherAdView_getVideoController_dcb23881c8d859d6ea03e9d8f165db23();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        return videoControllerSafedk_PublisherAdView_getVideoController_dcb23881c8d859d6ea03e9d8f165db23;
    }

    public final VideoOptions getVideoOptions() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getVideoOptions()Lcom/google/android/gms/ads/VideoOptions;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getVideoOptions()Lcom/google/android/gms/ads/VideoOptions;");
        VideoOptions videoOptionsSafedk_PublisherAdView_getVideoOptions_6fefb9c84fcf48ed912f875d0de732d9 = safedk_PublisherAdView_getVideoOptions_6fefb9c84fcf48ed912f875d0de732d9();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->getVideoOptions()Lcom/google/android/gms/ads/VideoOptions;");
        return videoOptionsSafedk_PublisherAdView_getVideoOptions_6fefb9c84fcf48ed912f875d0de732d9;
    }

    public final boolean isLoading() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->isLoading()Z");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->isLoading()Z");
        boolean zSafedk_PublisherAdView_isLoading_7499da73b3fe87c5fbecdd9cd16533df = safedk_PublisherAdView_isLoading_7499da73b3fe87c5fbecdd9cd16533df();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->isLoading()Z");
        return zSafedk_PublisherAdView_isLoading_7499da73b3fe87c5fbecdd9cd16533df;
    }

    @RequiresPermission("android.permission.INTERNET")
    public final void loadAd(PublisherAdRequest publisherAdRequest) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->loadAd(Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->loadAd(Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest;)V");
            safedk_PublisherAdView_loadAd_8ae97b5234e4be7cc3e4672158ea0817(publisherAdRequest);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->loadAd(Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->onLayout(ZIIII)V");
            safedk_PublisherAdView_onLayout_5f5c6a64561636f3160c542e24771d47(z, i, i2, i3, i4);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->onMeasure(II)V");
            safedk_PublisherAdView_onMeasure_2ce8dc80c0b1f5cfac871ac684b59011(i, i2);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->onMeasure(II)V");
        }
    }

    public final void pause() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->pause()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->pause()V");
            safedk_PublisherAdView_pause_2a424455d6c7a21a4ded6b53d84028d4();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->pause()V");
        }
    }

    public final void recordManualImpression() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->recordManualImpression()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->recordManualImpression()V");
            safedk_PublisherAdView_recordManualImpression_d640149af4c2c8fd8404c9a330bb923c();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->recordManualImpression()V");
        }
    }

    public final void resume() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->resume()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->resume()V");
            safedk_PublisherAdView_resume_d1f420a6069c92b9893670e45750a53a();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->resume()V");
        }
    }

    public void safedk_PublisherAdView_destroy_c7fceb538f6cde980c62ba002f535b4c() {
        this.zzut.destroy();
    }

    public AdListener safedk_PublisherAdView_getAdListener_ff457337b97ab5cc96812ec678f33bb4() {
        return this.zzut.getAdListener();
    }

    public AdSize safedk_PublisherAdView_getAdSize_3aceb2ed00b9050bee0adfd977c71df8() {
        return this.zzut.getAdSize();
    }

    public AdSize[] safedk_PublisherAdView_getAdSizes_eba71eaa7a6a6a476615534cc7a77a28() {
        return this.zzut.getAdSizes();
    }

    public String safedk_PublisherAdView_getAdUnitId_c33bb66d4b4efdddbba060b4f262d9e3() {
        return this.zzut.getAdUnitId();
    }

    public AppEventListener safedk_PublisherAdView_getAppEventListener_621246077e642ce95779e3beed5c798a() {
        return this.zzut.getAppEventListener();
    }

    public String safedk_PublisherAdView_getMediationAdapterClassName_9039c3312f89e2db49f6f10710f5a56e() {
        return this.zzut.getMediationAdapterClassName();
    }

    public OnCustomRenderedAdLoadedListener safedk_PublisherAdView_getOnCustomRenderedAdLoadedListener_254b4bdf1788efc64a91c8ce5f1f0d28() {
        return this.zzut.getOnCustomRenderedAdLoadedListener();
    }

    public VideoController safedk_PublisherAdView_getVideoController_dcb23881c8d859d6ea03e9d8f165db23() {
        return this.zzut.getVideoController();
    }

    public VideoOptions safedk_PublisherAdView_getVideoOptions_6fefb9c84fcf48ed912f875d0de732d9() {
        return this.zzut.getVideoOptions();
    }

    public boolean safedk_PublisherAdView_isLoading_7499da73b3fe87c5fbecdd9cd16533df() {
        return this.zzut.isLoading();
    }

    @RequiresPermission("android.permission.INTERNET")
    public void safedk_PublisherAdView_loadAd_8ae97b5234e4be7cc3e4672158ea0817(PublisherAdRequest p0) {
        this.zzut.zza(p0.zzay());
    }

    protected void safedk_PublisherAdView_onLayout_5f5c6a64561636f3160c542e24771d47(boolean p0, int p1, int p2, int p3, int p4) {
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

    protected void safedk_PublisherAdView_onMeasure_2ce8dc80c0b1f5cfac871ac684b59011(int p0, int p1) {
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

    public void safedk_PublisherAdView_pause_2a424455d6c7a21a4ded6b53d84028d4() {
        this.zzut.pause();
    }

    public void safedk_PublisherAdView_recordManualImpression_d640149af4c2c8fd8404c9a330bb923c() {
        this.zzut.recordManualImpression();
    }

    public void safedk_PublisherAdView_resume_d1f420a6069c92b9893670e45750a53a() {
        this.zzut.resume();
    }

    public void safedk_PublisherAdView_setAdListener_f8e58c81d4a96bc0769ba9dfcd32b1f0(AdListener p0) {
        this.zzut.setAdListener(p0);
    }

    public void safedk_PublisherAdView_setAdSizes_bb96f6e644a572a1802dd439367dc660(AdSize[] p0) {
        if (p0 == null || p0.length <= 0) {
            throw new IllegalArgumentException("The supported ad sizes must contain at least one valid ad size.");
        }
        this.zzut.zza(p0);
    }

    public void safedk_PublisherAdView_setAdUnitId_79ebdd08a1288d3563bfe7ebbdc5e247(String p0) {
        this.zzut.setAdUnitId(p0);
    }

    public void safedk_PublisherAdView_setAppEventListener_af52a53ab66334e2df45fe34eb89d0b7(AppEventListener p0) {
        this.zzut.setAppEventListener(p0);
    }

    public void safedk_PublisherAdView_setCorrelator_5a80945737df9e68434c1ec7d2a3d394(Correlator p0) {
        this.zzut.setCorrelator(p0);
    }

    public void safedk_PublisherAdView_setManualImpressionsEnabled_c9d58bec20e5b260acd52183013c42ea(boolean p0) {
        this.zzut.setManualImpressionsEnabled(p0);
    }

    public void safedk_PublisherAdView_setOnCustomRenderedAdLoadedListener_b7641730d205e925b783460b8f922587(OnCustomRenderedAdLoadedListener p0) {
        this.zzut.setOnCustomRenderedAdLoadedListener(p0);
    }

    public void safedk_PublisherAdView_setVideoOptions_89d32f613314ba156d99436486035dd1(VideoOptions p0) {
        this.zzut.setVideoOptions(p0);
    }

    public boolean safedk_PublisherAdView_zza_45badf8f2e73ed81d89992ebd9e370d9(zzks p0) {
        return this.zzut.zza(p0);
    }

    public final void setAdListener(AdListener adListener) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
            safedk_PublisherAdView_setAdListener_f8e58c81d4a96bc0769ba9dfcd32b1f0(adListener);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        }
    }

    public final void setAdSizes(AdSize... adSizeArr) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdSizes([Lcom/google/android/gms/ads/AdSize;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdSizes([Lcom/google/android/gms/ads/AdSize;)V");
            safedk_PublisherAdView_setAdSizes_bb96f6e644a572a1802dd439367dc660(adSizeArr);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdSizes([Lcom/google/android/gms/ads/AdSize;)V");
        }
    }

    public final void setAdUnitId(String str) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdUnitId(Ljava/lang/String;)V");
            safedk_PublisherAdView_setAdUnitId_79ebdd08a1288d3563bfe7ebbdc5e247(str);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAdUnitId(Ljava/lang/String;)V");
        }
    }

    public final void setAppEventListener(AppEventListener appEventListener) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAppEventListener(Lcom/google/android/gms/ads/doubleclick/AppEventListener;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAppEventListener(Lcom/google/android/gms/ads/doubleclick/AppEventListener;)V");
            safedk_PublisherAdView_setAppEventListener_af52a53ab66334e2df45fe34eb89d0b7(appEventListener);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setAppEventListener(Lcom/google/android/gms/ads/doubleclick/AppEventListener;)V");
        }
    }

    public final void setCorrelator(Correlator correlator) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setCorrelator(Lcom/google/android/gms/ads/Correlator;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setCorrelator(Lcom/google/android/gms/ads/Correlator;)V");
            safedk_PublisherAdView_setCorrelator_5a80945737df9e68434c1ec7d2a3d394(correlator);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setCorrelator(Lcom/google/android/gms/ads/Correlator;)V");
        }
    }

    public final void setManualImpressionsEnabled(boolean z) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setManualImpressionsEnabled(Z)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setManualImpressionsEnabled(Z)V");
            safedk_PublisherAdView_setManualImpressionsEnabled_c9d58bec20e5b260acd52183013c42ea(z);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setManualImpressionsEnabled(Z)V");
        }
    }

    public final void setOnCustomRenderedAdLoadedListener(OnCustomRenderedAdLoadedListener onCustomRenderedAdLoadedListener) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setOnCustomRenderedAdLoadedListener(Lcom/google/android/gms/ads/doubleclick/OnCustomRenderedAdLoadedListener;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setOnCustomRenderedAdLoadedListener(Lcom/google/android/gms/ads/doubleclick/OnCustomRenderedAdLoadedListener;)V");
            safedk_PublisherAdView_setOnCustomRenderedAdLoadedListener_b7641730d205e925b783460b8f922587(onCustomRenderedAdLoadedListener);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setOnCustomRenderedAdLoadedListener(Lcom/google/android/gms/ads/doubleclick/OnCustomRenderedAdLoadedListener;)V");
        }
    }

    public final void setVideoOptions(VideoOptions videoOptions) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setVideoOptions(Lcom/google/android/gms/ads/VideoOptions;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setVideoOptions(Lcom/google/android/gms/ads/VideoOptions;)V");
            safedk_PublisherAdView_setVideoOptions_89d32f613314ba156d99436486035dd1(videoOptions);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->setVideoOptions(Lcom/google/android/gms/ads/VideoOptions;)V");
        }
    }

    public final boolean zza(zzks zzksVar) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->zza(Lcom/google/android/gms/internal/ads/zzks;)Z");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->zza(Lcom/google/android/gms/internal/ads/zzks;)Z");
        boolean zSafedk_PublisherAdView_zza_45badf8f2e73ed81d89992ebd9e370d9 = safedk_PublisherAdView_zza_45badf8f2e73ed81d89992ebd9e370d9(zzksVar);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdView;->zza(Lcom/google/android/gms/internal/ads/zzks;)Z");
        return zSafedk_PublisherAdView_zza_45badf8f2e73ed81d89992ebd9e370d9;
    }
}
