package com.google.android.gms.ads.search;

import android.content.Context;
import android.support.annotation.RequiresPermission;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzly;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes.dex */
@zzadh
public final class SearchAdView extends ViewGroup {
    private final zzly zzut;

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchAdView(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchAdView(Context context, AttributeSet attributeSet) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchAdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SearchAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            this.zzut = new zzly(this, p2, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SearchAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            this.zzut = new zzly(this, p2, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SearchAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/search/SearchAdView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.zzut = new zzly(this);
        }
    }

    public final void destroy() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->destroy()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->destroy()V");
            safedk_SearchAdView_destroy_27fb9179aa41f2dec923ea2d9c28f63b();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->destroy()V");
        }
    }

    public final AdListener getAdListener() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        AdListener adListenerSafedk_SearchAdView_getAdListener_f46d8ed98cf0cf2eb1ea93e54da24450 = safedk_SearchAdView_getAdListener_f46d8ed98cf0cf2eb1ea93e54da24450();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->getAdListener()Lcom/google/android/gms/ads/AdListener;");
        return adListenerSafedk_SearchAdView_getAdListener_f46d8ed98cf0cf2eb1ea93e54da24450;
    }

    public final AdSize getAdSize() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        AdSize adSizeSafedk_SearchAdView_getAdSize_131c2e25596da542646164d90265c535 = safedk_SearchAdView_getAdSize_131c2e25596da542646164d90265c535();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->getAdSize()Lcom/google/android/gms/ads/AdSize;");
        return adSizeSafedk_SearchAdView_getAdSize_131c2e25596da542646164d90265c535;
    }

    public final String getAdUnitId() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->getAdUnitId()Ljava/lang/String;");
        String strSafedk_SearchAdView_getAdUnitId_1f13d79dda0f1692997766ce161bb154 = safedk_SearchAdView_getAdUnitId_1f13d79dda0f1692997766ce161bb154();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->getAdUnitId()Ljava/lang/String;");
        return strSafedk_SearchAdView_getAdUnitId_1f13d79dda0f1692997766ce161bb154;
    }

    @RequiresPermission("android.permission.INTERNET")
    public final void loadAd(DynamicHeightSearchAdRequest dynamicHeightSearchAdRequest) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->loadAd(Lcom/google/android/gms/ads/search/DynamicHeightSearchAdRequest;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->loadAd(Lcom/google/android/gms/ads/search/DynamicHeightSearchAdRequest;)V");
            safedk_SearchAdView_loadAd_f47471749dabd258b111479aabfadae3(dynamicHeightSearchAdRequest);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->loadAd(Lcom/google/android/gms/ads/search/DynamicHeightSearchAdRequest;)V");
        }
    }

    @RequiresPermission("android.permission.INTERNET")
    public final void loadAd(SearchAdRequest searchAdRequest) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->loadAd(Lcom/google/android/gms/ads/search/SearchAdRequest;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->loadAd(Lcom/google/android/gms/ads/search/SearchAdRequest;)V");
            safedk_SearchAdView_loadAd_3f90ed713f95bda0f9f8e2b18b714d64(searchAdRequest);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->loadAd(Lcom/google/android/gms/ads/search/SearchAdRequest;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->onLayout(ZIIII)V");
            safedk_SearchAdView_onLayout_4e682afef11dc8496a9bb595dd93fce1(z, i, i2, i3, i4);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->onMeasure(II)V");
            safedk_SearchAdView_onMeasure_1d29bd4970c94a20594e11a2c065f618(i, i2);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->onMeasure(II)V");
        }
    }

    public final void pause() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->pause()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->pause()V");
            safedk_SearchAdView_pause_fbd727aacaa9ade45a530c46e5a73257();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->pause()V");
        }
    }

    public final void resume() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->resume()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->resume()V");
            safedk_SearchAdView_resume_923dd2001e2dafba20d184135c89f304();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->resume()V");
        }
    }

    public void safedk_SearchAdView_destroy_27fb9179aa41f2dec923ea2d9c28f63b() {
        this.zzut.destroy();
    }

    public AdListener safedk_SearchAdView_getAdListener_f46d8ed98cf0cf2eb1ea93e54da24450() {
        return this.zzut.getAdListener();
    }

    public AdSize safedk_SearchAdView_getAdSize_131c2e25596da542646164d90265c535() {
        return this.zzut.getAdSize();
    }

    public String safedk_SearchAdView_getAdUnitId_1f13d79dda0f1692997766ce161bb154() {
        return this.zzut.getAdUnitId();
    }

    @RequiresPermission("android.permission.INTERNET")
    public void safedk_SearchAdView_loadAd_3f90ed713f95bda0f9f8e2b18b714d64(SearchAdRequest p0) {
        this.zzut.zza(p0.zzay());
    }

    @RequiresPermission("android.permission.INTERNET")
    public void safedk_SearchAdView_loadAd_f47471749dabd258b111479aabfadae3(DynamicHeightSearchAdRequest p0) {
        if (!AdSize.SEARCH.equals(getAdSize())) {
            throw new IllegalStateException("You must use AdSize.SEARCH for a DynamicHeightSearchAdRequest");
        }
        this.zzut.zza(p0.zzay());
    }

    protected void safedk_SearchAdView_onLayout_4e682afef11dc8496a9bb595dd93fce1(boolean p0, int p1, int p2, int p3, int p4) {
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

    protected void safedk_SearchAdView_onMeasure_1d29bd4970c94a20594e11a2c065f618(int p0, int p1) {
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

    public void safedk_SearchAdView_pause_fbd727aacaa9ade45a530c46e5a73257() {
        this.zzut.pause();
    }

    public void safedk_SearchAdView_resume_923dd2001e2dafba20d184135c89f304() {
        this.zzut.resume();
    }

    public void safedk_SearchAdView_setAdListener_d9be1f557b0306624b2df5fd9b4cb07a(AdListener p0) {
        this.zzut.setAdListener(p0);
    }

    public void safedk_SearchAdView_setAdSize_be743dd44e637389df93890d05e1409b(AdSize p0) {
        this.zzut.setAdSizes(p0);
    }

    public void safedk_SearchAdView_setAdUnitId_51c6866bb0d83e18068ea40019467ec0(String p0) {
        this.zzut.setAdUnitId(p0);
    }

    public final void setAdListener(AdListener adListener) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
            safedk_SearchAdView_setAdListener_d9be1f557b0306624b2df5fd9b4cb07a(adListener);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        }
    }

    public final void setAdSize(AdSize adSize) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
            safedk_SearchAdView_setAdSize_be743dd44e637389df93890d05e1409b(adSize);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        }
    }

    public final void setAdUnitId(String str) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/search/SearchAdView;->setAdUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/search/SearchAdView;->setAdUnitId(Ljava/lang/String;)V");
            safedk_SearchAdView_setAdUnitId_51c6866bb0d83e18068ea40019467ec0(str);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/search/SearchAdView;->setAdUnitId(Ljava/lang/String;)V");
        }
    }
}
