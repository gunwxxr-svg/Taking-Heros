package com.google.android.gms.ads.formats;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzqa;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
public final class UnifiedNativeAdView extends FrameLayout {
    private final FrameLayout zzvp;
    private final zzqa zzvq;

    /* JADX WARN: Illegal instructions before constructor call */
    public UnifiedNativeAdView(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnifiedNativeAdView(Context context, AttributeSet attributeSet) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnifiedNativeAdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public UnifiedNativeAdView(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnifiedNativeAdView(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.zzvp = zzb(p1);
        this.zzvq = zzbf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnifiedNativeAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.zzvp = zzb(p1);
        this.zzvq = zzbf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnifiedNativeAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.zzvp = zzb(p1);
        this.zzvq = zzbf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnifiedNativeAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.zzvp = zzb(p1);
        this.zzvq = zzbf();
    }

    private void safedk_UnifiedNativeAdView_zza_25238cc31f0d55e2ec694349cebe7316(String p0, View p1) {
        try {
            this.zzvq.zzb(p0, ObjectWrapper.wrap(p1));
        } catch (RemoteException e) {
            zzane.zzb("Unable to call setAssetView on delegate", e);
        }
    }

    private FrameLayout safedk_UnifiedNativeAdView_zzb_802ff2797bab6418e36a5765bebc378a(Context p0) {
        FrameLayout frameLayout = new FrameLayout(p0);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        if (frameLayout != null) {
            addView(frameLayout);
        }
        return frameLayout;
    }

    private zzqa safedk_UnifiedNativeAdView_zzbf_8e7baee7f696837806e20c016e7edb7c() {
        Preconditions.checkNotNull(this.zzvp, "createDelegate must be called after overlayFrame has been created");
        if (isInEditMode()) {
            return null;
        }
        return zzkb.zzig().zza(this.zzvp.getContext(), this, this.zzvp);
    }

    private View safedk_UnifiedNativeAdView_zzp_49cd3befb09244f71de522fccae8e23f(String p0) {
        try {
            IObjectWrapper iObjectWrapperZzak = this.zzvq.zzak(p0);
            if (iObjectWrapperZzak != null) {
                return (View) ObjectWrapper.unwrap(iObjectWrapperZzak);
            }
        } catch (RemoteException e) {
            zzane.zzb("Unable to call getAssetView on delegate", e);
        }
        return null;
    }

    private final void zza(String str, View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zza(Ljava/lang/String;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zza(Ljava/lang/String;Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_zza_25238cc31f0d55e2ec694349cebe7316(str, view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zza(Ljava/lang/String;Landroid/view/View;)V");
        }
    }

    private final FrameLayout zzb(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zzb(Landroid/content/Context;)Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zzb(Landroid/content/Context;)Landroid/widget/FrameLayout;");
        FrameLayout frameLayoutSafedk_UnifiedNativeAdView_zzb_802ff2797bab6418e36a5765bebc378a = safedk_UnifiedNativeAdView_zzb_802ff2797bab6418e36a5765bebc378a(context);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zzb(Landroid/content/Context;)Landroid/widget/FrameLayout;");
        return frameLayoutSafedk_UnifiedNativeAdView_zzb_802ff2797bab6418e36a5765bebc378a;
    }

    private final zzqa zzbf() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zzbf()Lcom/google/android/gms/internal/ads/zzqa;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zzbf()Lcom/google/android/gms/internal/ads/zzqa;");
        zzqa zzqaVarSafedk_UnifiedNativeAdView_zzbf_8e7baee7f696837806e20c016e7edb7c = safedk_UnifiedNativeAdView_zzbf_8e7baee7f696837806e20c016e7edb7c();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zzbf()Lcom/google/android/gms/internal/ads/zzqa;");
        return zzqaVarSafedk_UnifiedNativeAdView_zzbf_8e7baee7f696837806e20c016e7edb7c;
    }

    private final View zzp(String str) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zzp(Ljava/lang/String;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zzp(Ljava/lang/String;)Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_zzp_49cd3befb09244f71de522fccae8e23f = safedk_UnifiedNativeAdView_zzp_49cd3befb09244f71de522fccae8e23f(str);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->zzp(Ljava/lang/String;)Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_zzp_49cd3befb09244f71de522fccae8e23f;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.addView(view, i, layoutParams);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
        safedk_UnifiedNativeAdView_addView_37f0e1feeb1d7cb8090365519220df6d(view, i, layoutParams);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->bringChildToFront(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.bringChildToFront(view);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->bringChildToFront(Landroid/view/View;)V");
        safedk_UnifiedNativeAdView_bringChildToFront_47d701265cd0a650e309dd5022b4070d(view);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->bringChildToFront(Landroid/view/View;)V");
    }

    public final void destroy() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->destroy()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->destroy()V");
            safedk_UnifiedNativeAdView_destroy_d11cc4aea544250a112b519083977733();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->destroy()V");
        }
    }

    public final AdChoicesView getAdChoicesView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getAdChoicesView()Lcom/google/android/gms/ads/formats/AdChoicesView;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (AdChoicesView) DexBridge.generateEmptyObject("Lcom/google/android/gms/ads/formats/AdChoicesView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getAdChoicesView()Lcom/google/android/gms/ads/formats/AdChoicesView;");
        AdChoicesView adChoicesViewSafedk_UnifiedNativeAdView_getAdChoicesView_bcee566764acbd4e1d807fb12a444d52 = safedk_UnifiedNativeAdView_getAdChoicesView_bcee566764acbd4e1d807fb12a444d52();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getAdChoicesView()Lcom/google/android/gms/ads/formats/AdChoicesView;");
        return adChoicesViewSafedk_UnifiedNativeAdView_getAdChoicesView_bcee566764acbd4e1d807fb12a444d52;
    }

    public final View getAdvertiserView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getAdvertiserView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getAdvertiserView()Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_getAdvertiserView_f6d55a1de52ed766153322e585c2065b = safedk_UnifiedNativeAdView_getAdvertiserView_f6d55a1de52ed766153322e585c2065b();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getAdvertiserView()Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_getAdvertiserView_f6d55a1de52ed766153322e585c2065b;
    }

    public final View getBodyView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getBodyView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getBodyView()Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_getBodyView_94bf1335c56613edba84b58c7cdc026d = safedk_UnifiedNativeAdView_getBodyView_94bf1335c56613edba84b58c7cdc026d();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getBodyView()Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_getBodyView_94bf1335c56613edba84b58c7cdc026d;
    }

    public final View getCallToActionView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getCallToActionView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getCallToActionView()Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_getCallToActionView_58b56c01307aaa7e2db1cf99c36db051 = safedk_UnifiedNativeAdView_getCallToActionView_58b56c01307aaa7e2db1cf99c36db051();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getCallToActionView()Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_getCallToActionView_58b56c01307aaa7e2db1cf99c36db051;
    }

    public final View getHeadlineView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getHeadlineView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getHeadlineView()Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_getHeadlineView_4f5d091817b564b90cc3bdbcd7b07863 = safedk_UnifiedNativeAdView_getHeadlineView_4f5d091817b564b90cc3bdbcd7b07863();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getHeadlineView()Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_getHeadlineView_4f5d091817b564b90cc3bdbcd7b07863;
    }

    public final View getIconView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getIconView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getIconView()Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_getIconView_be8641ee87b89f30605c44967a79baf9 = safedk_UnifiedNativeAdView_getIconView_be8641ee87b89f30605c44967a79baf9();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getIconView()Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_getIconView_be8641ee87b89f30605c44967a79baf9;
    }

    public final View getImageView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getImageView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getImageView()Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_getImageView_01a5c2add7a5a6c4dcc4846be028b985 = safedk_UnifiedNativeAdView_getImageView_01a5c2add7a5a6c4dcc4846be028b985();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getImageView()Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_getImageView_01a5c2add7a5a6c4dcc4846be028b985;
    }

    public final MediaView getMediaView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (MediaView) DexBridge.generateEmptyObject("Lcom/google/android/gms/ads/formats/MediaView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        MediaView mediaViewSafedk_UnifiedNativeAdView_getMediaView_e96e11fa3e42364821af0ac6d70192b1 = safedk_UnifiedNativeAdView_getMediaView_e96e11fa3e42364821af0ac6d70192b1();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        return mediaViewSafedk_UnifiedNativeAdView_getMediaView_e96e11fa3e42364821af0ac6d70192b1;
    }

    public final View getPriceView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getPriceView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getPriceView()Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_getPriceView_30fc7d02072b4e8453eacd668bad67ab = safedk_UnifiedNativeAdView_getPriceView_30fc7d02072b4e8453eacd668bad67ab();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getPriceView()Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_getPriceView_30fc7d02072b4e8453eacd668bad67ab;
    }

    public final View getStarRatingView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStarRatingView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStarRatingView()Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_getStarRatingView_c205a9b4e91403eb8b3b3c43cfe3cb12 = safedk_UnifiedNativeAdView_getStarRatingView_c205a9b4e91403eb8b3b3c43cfe3cb12();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStarRatingView()Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_getStarRatingView_c205a9b4e91403eb8b3b3c43cfe3cb12;
    }

    public final View getStoreView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStoreView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStoreView()Landroid/view/View;");
        View viewSafedk_UnifiedNativeAdView_getStoreView_e4e2e12210cf4ddf734a68f15423c0ae = safedk_UnifiedNativeAdView_getStoreView_e4e2e12210cf4ddf734a68f15423c0ae();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStoreView()Landroid/view/View;");
        return viewSafedk_UnifiedNativeAdView_getStoreView_e4e2e12210cf4ddf734a68f15423c0ae;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.onVisibilityChanged(view, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_UnifiedNativeAdView_onVisibilityChanged_2b1a5b3c689573e42a1351c8d52a0869(view, i);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->removeAllViews()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.removeAllViews();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->removeAllViews()V");
        safedk_UnifiedNativeAdView_removeAllViews_c8d1f24ae69c6012570028c467371889();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->removeAllViews()V");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->removeView(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.removeView(view);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->removeView(Landroid/view/View;)V");
        safedk_UnifiedNativeAdView_removeView_491519c929f3d9fb20dbf3c276237064(view);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->removeView(Landroid/view/View;)V");
    }

    public void safedk_UnifiedNativeAdView_addView_37f0e1feeb1d7cb8090365519220df6d(View p0, int p1, ViewGroup.LayoutParams p2) {
        if (p0 != null) {
            super.addView(p0, p1, p2);
        }
        super.bringChildToFront(this.zzvp);
    }

    public void safedk_UnifiedNativeAdView_bringChildToFront_47d701265cd0a650e309dd5022b4070d(View p0) {
        super.bringChildToFront(p0);
        if (this.zzvp != p0) {
            super.bringChildToFront(this.zzvp);
        }
    }

    public void safedk_UnifiedNativeAdView_destroy_d11cc4aea544250a112b519083977733() {
        try {
            this.zzvq.destroy();
        } catch (RemoteException e) {
            zzane.zzb("Unable to destroy native ad view", e);
        }
    }

    public AdChoicesView safedk_UnifiedNativeAdView_getAdChoicesView_bcee566764acbd4e1d807fb12a444d52() {
        View viewZzp = zzp(UnifiedNativeAdAssetNames.ASSET_ADCHOICES_CONTAINER_VIEW);
        if (viewZzp instanceof AdChoicesView) {
            return (AdChoicesView) viewZzp;
        }
        return null;
    }

    public View safedk_UnifiedNativeAdView_getAdvertiserView_f6d55a1de52ed766153322e585c2065b() {
        return zzp(UnifiedNativeAdAssetNames.ASSET_ADVERTISER);
    }

    public View safedk_UnifiedNativeAdView_getBodyView_94bf1335c56613edba84b58c7cdc026d() {
        return zzp(UnifiedNativeAdAssetNames.ASSET_BODY);
    }

    public View safedk_UnifiedNativeAdView_getCallToActionView_58b56c01307aaa7e2db1cf99c36db051() {
        return zzp(UnifiedNativeAdAssetNames.ASSET_CALL_TO_ACTION);
    }

    public View safedk_UnifiedNativeAdView_getHeadlineView_4f5d091817b564b90cc3bdbcd7b07863() {
        return zzp(UnifiedNativeAdAssetNames.ASSET_HEADLINE);
    }

    public View safedk_UnifiedNativeAdView_getIconView_be8641ee87b89f30605c44967a79baf9() {
        return zzp(UnifiedNativeAdAssetNames.ASSET_ICON);
    }

    public View safedk_UnifiedNativeAdView_getImageView_01a5c2add7a5a6c4dcc4846be028b985() {
        return zzp(UnifiedNativeAdAssetNames.ASSET_IMAGE);
    }

    public MediaView safedk_UnifiedNativeAdView_getMediaView_e96e11fa3e42364821af0ac6d70192b1() {
        View viewZzp = zzp(UnifiedNativeAdAssetNames.ASSET_MEDIA_VIDEO);
        if (viewZzp instanceof MediaView) {
            return (MediaView) viewZzp;
        }
        if (viewZzp != null) {
            zzane.zzck("View is not an instance of MediaView");
        }
        return null;
    }

    public View safedk_UnifiedNativeAdView_getPriceView_30fc7d02072b4e8453eacd668bad67ab() {
        return zzp(UnifiedNativeAdAssetNames.ASSET_PRICE);
    }

    public View safedk_UnifiedNativeAdView_getStarRatingView_c205a9b4e91403eb8b3b3c43cfe3cb12() {
        return zzp(UnifiedNativeAdAssetNames.ASSET_STAR_RATING);
    }

    public View safedk_UnifiedNativeAdView_getStoreView_e4e2e12210cf4ddf734a68f15423c0ae() {
        return zzp(UnifiedNativeAdAssetNames.ASSET_STORE);
    }

    public void safedk_UnifiedNativeAdView_onVisibilityChanged_2b1a5b3c689573e42a1351c8d52a0869(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        if (this.zzvq != null) {
            try {
                this.zzvq.zzb(ObjectWrapper.wrap(p0), p1);
            } catch (RemoteException e) {
                zzane.zzb("Unable to call onVisibilityChanged on delegate", e);
            }
        }
    }

    public void safedk_UnifiedNativeAdView_removeAllViews_c8d1f24ae69c6012570028c467371889() {
        super.removeAllViews();
        FrameLayout frameLayout = this.zzvp;
        if (frameLayout != null) {
            super.addView(frameLayout);
        }
    }

    public void safedk_UnifiedNativeAdView_removeView_491519c929f3d9fb20dbf3c276237064(View p0) {
        if (this.zzvp == p0) {
            return;
        }
        super.removeView(p0);
    }

    public void safedk_UnifiedNativeAdView_setAdChoicesView_7854971b1a9447e27354155066a84d87(AdChoicesView p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_ADCHOICES_CONTAINER_VIEW, p0);
    }

    public void safedk_UnifiedNativeAdView_setAdvertiserView_ee0a912be883ef77b51b3ff7c1b8a21e(View p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_ADVERTISER, p0);
    }

    public void safedk_UnifiedNativeAdView_setBodyView_998a069530abb7b274609c633844c090(View p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_BODY, p0);
    }

    public void safedk_UnifiedNativeAdView_setCallToActionView_f0b9dfc509e1f913f16c61481594244b(View p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_CALL_TO_ACTION, p0);
    }

    public void safedk_UnifiedNativeAdView_setClickConfirmingView_e881771bc064205b3dac4072b132279d(View p0) {
        try {
            this.zzvq.zzc(ObjectWrapper.wrap(p0));
        } catch (RemoteException e) {
            zzane.zzb("Unable to call setClickConfirmingView on delegate", e);
        }
    }

    public void safedk_UnifiedNativeAdView_setHeadlineView_cd8fcb3bbd3c9bed70b872cbf461c78c(View p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_HEADLINE, p0);
    }

    public void safedk_UnifiedNativeAdView_setIconView_e3553f0344d166ef696c47a02858c0b8(View p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_ICON, p0);
    }

    public void safedk_UnifiedNativeAdView_setImageView_fa0c602010879c376ab88786bb119a7e(View p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_IMAGE, p0);
    }

    public void safedk_UnifiedNativeAdView_setMediaView_64f029bd8b21bd706f7e0f5b630a0ddd(MediaView p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_MEDIA_VIDEO, p0);
    }

    public void safedk_UnifiedNativeAdView_setNativeAd_a8c9ff35787406d2502f4a7941a0b820(UnifiedNativeAd p0) {
        try {
            this.zzvq.zza((IObjectWrapper) p0.zzbe());
        } catch (RemoteException e) {
            zzane.zzb("Unable to call setNativeAd on delegate", e);
        }
    }

    public void safedk_UnifiedNativeAdView_setPriceView_beddcf0a467b72c257e34b8597bea856(View p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_PRICE, p0);
    }

    public void safedk_UnifiedNativeAdView_setStarRatingView_6ca71f877bb917bebade31a71282c598(View p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_STAR_RATING, p0);
    }

    public void safedk_UnifiedNativeAdView_setStoreView_afe09645fcbe834f072965919e770c8a(View p0) {
        zza(UnifiedNativeAdAssetNames.ASSET_STORE, p0);
    }

    public final void setAdChoicesView(AdChoicesView adChoicesView) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setAdChoicesView(Lcom/google/android/gms/ads/formats/AdChoicesView;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setAdChoicesView(Lcom/google/android/gms/ads/formats/AdChoicesView;)V");
            safedk_UnifiedNativeAdView_setAdChoicesView_7854971b1a9447e27354155066a84d87(adChoicesView);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setAdChoicesView(Lcom/google/android/gms/ads/formats/AdChoicesView;)V");
        }
    }

    public final void setAdvertiserView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setAdvertiserView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setAdvertiserView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setAdvertiserView_ee0a912be883ef77b51b3ff7c1b8a21e(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setAdvertiserView(Landroid/view/View;)V");
        }
    }

    public final void setBodyView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setBodyView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setBodyView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setBodyView_998a069530abb7b274609c633844c090(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setBodyView(Landroid/view/View;)V");
        }
    }

    public final void setCallToActionView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setCallToActionView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setCallToActionView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setCallToActionView_f0b9dfc509e1f913f16c61481594244b(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setCallToActionView(Landroid/view/View;)V");
        }
    }

    public final void setClickConfirmingView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setClickConfirmingView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setClickConfirmingView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setClickConfirmingView_e881771bc064205b3dac4072b132279d(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setClickConfirmingView(Landroid/view/View;)V");
        }
    }

    public final void setHeadlineView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setHeadlineView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setHeadlineView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setHeadlineView_cd8fcb3bbd3c9bed70b872cbf461c78c(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setHeadlineView(Landroid/view/View;)V");
        }
    }

    public final void setIconView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setIconView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setIconView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setIconView_e3553f0344d166ef696c47a02858c0b8(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setIconView(Landroid/view/View;)V");
        }
    }

    public final void setImageView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setImageView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setImageView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setImageView_fa0c602010879c376ab88786bb119a7e(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setImageView(Landroid/view/View;)V");
        }
    }

    public final void setMediaView(MediaView mediaView) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
            safedk_UnifiedNativeAdView_setMediaView_64f029bd8b21bd706f7e0f5b630a0ddd(mediaView);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
        }
    }

    public final void setNativeAd(UnifiedNativeAd unifiedNativeAd) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/UnifiedNativeAd;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/UnifiedNativeAd;)V");
            safedk_UnifiedNativeAdView_setNativeAd_a8c9ff35787406d2502f4a7941a0b820(unifiedNativeAd);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/UnifiedNativeAd;)V");
        }
    }

    public final void setPriceView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setPriceView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setPriceView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setPriceView_beddcf0a467b72c257e34b8597bea856(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setPriceView(Landroid/view/View;)V");
        }
    }

    public final void setStarRatingView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setStarRatingView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setStarRatingView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setStarRatingView_6ca71f877bb917bebade31a71282c598(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setStarRatingView(Landroid/view/View;)V");
        }
    }

    public final void setStoreView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setStoreView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setStoreView(Landroid/view/View;)V");
            safedk_UnifiedNativeAdView_setStoreView_afe09645fcbe834f072965919e770c8a(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->setStoreView(Landroid/view/View;)V");
        }
    }
}
