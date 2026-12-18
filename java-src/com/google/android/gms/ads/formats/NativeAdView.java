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

/* JADX INFO: loaded from: classes2.dex */
public class NativeAdView extends FrameLayout {
    private final FrameLayout zzvh;
    private final zzqa zzvi;

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdView(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdView(Context context, AttributeSet attributeSet) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public NativeAdView(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdView(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.zzvh = zzb(p1);
        this.zzvi = zzbf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.zzvh = zzb(p1);
        this.zzvi = zzbf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.zzvh = zzb(p1);
        this.zzvi = zzbf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeAdView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.zzvh = zzb(p1);
        this.zzvi = zzbf();
    }

    private FrameLayout safedk_NativeAdView_zzb_40e76e64d3fdaf2d91b80281e5c7f234(Context p0) {
        FrameLayout frameLayout = new FrameLayout(p0);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        if (frameLayout != null) {
            addView(frameLayout);
        }
        return frameLayout;
    }

    private zzqa safedk_NativeAdView_zzbf_7e9cd85c26ba9cb94b92a4068d9541d4() {
        Preconditions.checkNotNull(this.zzvh, "createDelegate must be called after mOverlayFrame has been created");
        if (isInEditMode()) {
            return null;
        }
        return zzkb.zzig().zza(this.zzvh.getContext(), this, this.zzvh);
    }

    private final FrameLayout zzb(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->zzb(Landroid/content/Context;)Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->zzb(Landroid/content/Context;)Landroid/widget/FrameLayout;");
        FrameLayout frameLayoutSafedk_NativeAdView_zzb_40e76e64d3fdaf2d91b80281e5c7f234 = safedk_NativeAdView_zzb_40e76e64d3fdaf2d91b80281e5c7f234(context);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->zzb(Landroid/content/Context;)Landroid/widget/FrameLayout;");
        return frameLayoutSafedk_NativeAdView_zzb_40e76e64d3fdaf2d91b80281e5c7f234;
    }

    private final zzqa zzbf() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->zzbf()Lcom/google/android/gms/internal/ads/zzqa;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->zzbf()Lcom/google/android/gms/internal/ads/zzqa;");
        zzqa zzqaVarSafedk_NativeAdView_zzbf_7e9cd85c26ba9cb94b92a4068d9541d4 = safedk_NativeAdView_zzbf_7e9cd85c26ba9cb94b92a4068d9541d4();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->zzbf()Lcom/google/android/gms/internal/ads/zzqa;");
        return zzqaVarSafedk_NativeAdView_zzbf_7e9cd85c26ba9cb94b92a4068d9541d4;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.addView(view, i, layoutParams);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
        safedk_NativeAdView_addView_f8f03111e64dbd0535f9034e9786cc00(view, i, layoutParams);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->bringChildToFront(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.bringChildToFront(view);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->bringChildToFront(Landroid/view/View;)V");
        safedk_NativeAdView_bringChildToFront_f137158c2e17e8c89e918c37aa07d1e6(view);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->bringChildToFront(Landroid/view/View;)V");
    }

    public void destroy() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->destroy()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->destroy()V");
            safedk_NativeAdView_destroy_907d3f2d91e864a09cafa9de3a3e2fb4();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->destroy()V");
        }
    }

    public AdChoicesView getAdChoicesView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->getAdChoicesView()Lcom/google/android/gms/ads/formats/AdChoicesView;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (AdChoicesView) DexBridge.generateEmptyObject("Lcom/google/android/gms/ads/formats/AdChoicesView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->getAdChoicesView()Lcom/google/android/gms/ads/formats/AdChoicesView;");
        AdChoicesView adChoicesViewSafedk_NativeAdView_getAdChoicesView_e5ce60388970029942e0c9d5e71c39c5 = safedk_NativeAdView_getAdChoicesView_e5ce60388970029942e0c9d5e71c39c5();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->getAdChoicesView()Lcom/google/android/gms/ads/formats/AdChoicesView;");
        return adChoicesViewSafedk_NativeAdView_getAdChoicesView_e5ce60388970029942e0c9d5e71c39c5;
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
    public void onVisibilityChanged(View view, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.onVisibilityChanged(view, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_NativeAdView_onVisibilityChanged_5b061fd15be18e2ab0138f3cf5c558ec(view, i);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->removeAllViews()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.removeAllViews();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->removeAllViews()V");
        safedk_NativeAdView_removeAllViews_91600fae77e907a68d0005c88c8fa637();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->removeAllViews()V");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->removeView(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.removeView(view);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->removeView(Landroid/view/View;)V");
        safedk_NativeAdView_removeView_778d4b9654727d16567ba1ab944c1b70(view);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->removeView(Landroid/view/View;)V");
    }

    public void safedk_NativeAdView_addView_f8f03111e64dbd0535f9034e9786cc00(View p0, int p1, ViewGroup.LayoutParams p2) {
        if (p0 != null) {
            super.addView(p0, p1, p2);
        }
        super.bringChildToFront(this.zzvh);
    }

    public void safedk_NativeAdView_bringChildToFront_f137158c2e17e8c89e918c37aa07d1e6(View p0) {
        super.bringChildToFront(p0);
        if (this.zzvh != p0) {
            super.bringChildToFront(this.zzvh);
        }
    }

    public void safedk_NativeAdView_destroy_907d3f2d91e864a09cafa9de3a3e2fb4() {
        try {
            this.zzvi.destroy();
        } catch (RemoteException e) {
            zzane.zzb("Unable to destroy native ad view", e);
        }
    }

    public AdChoicesView safedk_NativeAdView_getAdChoicesView_e5ce60388970029942e0c9d5e71c39c5() {
        View viewZzp = zzp(NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW);
        if (viewZzp instanceof AdChoicesView) {
            return (AdChoicesView) viewZzp;
        }
        return null;
    }

    public void safedk_NativeAdView_onVisibilityChanged_5b061fd15be18e2ab0138f3cf5c558ec(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        if (this.zzvi != null) {
            try {
                this.zzvi.zzb(ObjectWrapper.wrap(p0), p1);
            } catch (RemoteException e) {
                zzane.zzb("Unable to call onVisibilityChanged on delegate", e);
            }
        }
    }

    public void safedk_NativeAdView_removeAllViews_91600fae77e907a68d0005c88c8fa637() {
        super.removeAllViews();
        FrameLayout frameLayout = this.zzvh;
        if (frameLayout != null) {
            super.addView(frameLayout);
        }
    }

    public void safedk_NativeAdView_removeView_778d4b9654727d16567ba1ab944c1b70(View p0) {
        if (this.zzvh == p0) {
            return;
        }
        super.removeView(p0);
    }

    public void safedk_NativeAdView_setAdChoicesView_bda477c19b326fe8da1baec64c54f677(AdChoicesView p0) {
        zza(NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW, p0);
    }

    public void safedk_NativeAdView_setNativeAd_ab54cc6da12cb5eed62d7957634c261a(NativeAd p0) {
        try {
            this.zzvi.zza((IObjectWrapper) p0.zzbe());
        } catch (RemoteException e) {
            zzane.zzb("Unable to call setNativeAd on delegate", e);
        }
    }

    protected void safedk_NativeAdView_zza_5c46a2a1ba2d3a0098ff96c4b95f7b41(String p0, View p1) {
        try {
            this.zzvi.zzb(p0, ObjectWrapper.wrap(p1));
        } catch (RemoteException e) {
            zzane.zzb("Unable to call setAssetView on delegate", e);
        }
    }

    protected View safedk_NativeAdView_zzp_2672a06ce1bb795fe9e2880e6bdb9a26(String p0) {
        try {
            IObjectWrapper iObjectWrapperZzak = this.zzvi.zzak(p0);
            if (iObjectWrapperZzak != null) {
                return (View) ObjectWrapper.unwrap(iObjectWrapperZzak);
            }
        } catch (RemoteException e) {
            zzane.zzb("Unable to call getAssetView on delegate", e);
        }
        return null;
    }

    public void setAdChoicesView(AdChoicesView adChoicesView) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->setAdChoicesView(Lcom/google/android/gms/ads/formats/AdChoicesView;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->setAdChoicesView(Lcom/google/android/gms/ads/formats/AdChoicesView;)V");
            safedk_NativeAdView_setAdChoicesView_bda477c19b326fe8da1baec64c54f677(adChoicesView);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->setAdChoicesView(Lcom/google/android/gms/ads/formats/AdChoicesView;)V");
        }
    }

    public void setNativeAd(NativeAd nativeAd) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
            safedk_NativeAdView_setNativeAd_ab54cc6da12cb5eed62d7957634c261a(nativeAd);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        }
    }

    protected final void zza(String str, View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->zza(Ljava/lang/String;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->zza(Ljava/lang/String;Landroid/view/View;)V");
            safedk_NativeAdView_zza_5c46a2a1ba2d3a0098ff96c4b95f7b41(str, view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->zza(Ljava/lang/String;Landroid/view/View;)V");
        }
    }

    protected final View zzp(String str) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdView;->zzp(Ljava/lang/String;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->zzp(Ljava/lang/String;)Landroid/view/View;");
        View viewSafedk_NativeAdView_zzp_2672a06ce1bb795fe9e2880e6bdb9a26 = safedk_NativeAdView_zzp_2672a06ce1bb795fe9e2880e6bdb9a26(str);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->zzp(Ljava/lang/String;)Landroid/view/View;");
        return viewSafedk_NativeAdView_zzp_2672a06ce1bb795fe9e2880e6bdb9a26;
    }
}
