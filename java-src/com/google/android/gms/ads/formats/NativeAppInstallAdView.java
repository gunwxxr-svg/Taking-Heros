package com.google.android.gms.ads.formats;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.gms.internal.ads.zzane;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes3.dex */
public final class NativeAppInstallAdView extends NativeAdView {
    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAppInstallAdView(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAppInstallAdView(Context context, AttributeSet attributeSet) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAppInstallAdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAppInstallAdView(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAppInstallAdView(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            super(p1, p2, p3, p4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAppInstallAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAppInstallAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAppInstallAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    public final View getBodyView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getBodyView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getBodyView()Landroid/view/View;");
        View viewSafedk_NativeAppInstallAdView_getBodyView_a9ca0c814e775414d822922ac5464067 = safedk_NativeAppInstallAdView_getBodyView_a9ca0c814e775414d822922ac5464067();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getBodyView()Landroid/view/View;");
        return viewSafedk_NativeAppInstallAdView_getBodyView_a9ca0c814e775414d822922ac5464067;
    }

    public final View getCallToActionView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getCallToActionView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getCallToActionView()Landroid/view/View;");
        View viewSafedk_NativeAppInstallAdView_getCallToActionView_32cf96a56db98ea8c9bcb20a7ec8ec86 = safedk_NativeAppInstallAdView_getCallToActionView_32cf96a56db98ea8c9bcb20a7ec8ec86();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getCallToActionView()Landroid/view/View;");
        return viewSafedk_NativeAppInstallAdView_getCallToActionView_32cf96a56db98ea8c9bcb20a7ec8ec86;
    }

    public final View getHeadlineView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getHeadlineView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getHeadlineView()Landroid/view/View;");
        View viewSafedk_NativeAppInstallAdView_getHeadlineView_726ccd8e134443233ded73bc45c0fde4 = safedk_NativeAppInstallAdView_getHeadlineView_726ccd8e134443233ded73bc45c0fde4();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getHeadlineView()Landroid/view/View;");
        return viewSafedk_NativeAppInstallAdView_getHeadlineView_726ccd8e134443233ded73bc45c0fde4;
    }

    public final View getIconView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getIconView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getIconView()Landroid/view/View;");
        View viewSafedk_NativeAppInstallAdView_getIconView_a4974fbf254ac6ca4e9936ad6757f876 = safedk_NativeAppInstallAdView_getIconView_a4974fbf254ac6ca4e9936ad6757f876();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getIconView()Landroid/view/View;");
        return viewSafedk_NativeAppInstallAdView_getIconView_a4974fbf254ac6ca4e9936ad6757f876;
    }

    public final View getImageView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getImageView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getImageView()Landroid/view/View;");
        View viewSafedk_NativeAppInstallAdView_getImageView_703372c3f5831fbb506052040e3b1848 = safedk_NativeAppInstallAdView_getImageView_703372c3f5831fbb506052040e3b1848();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getImageView()Landroid/view/View;");
        return viewSafedk_NativeAppInstallAdView_getImageView_703372c3f5831fbb506052040e3b1848;
    }

    public final MediaView getMediaView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (MediaView) DexBridge.generateEmptyObject("Lcom/google/android/gms/ads/formats/MediaView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        MediaView mediaViewSafedk_NativeAppInstallAdView_getMediaView_fa1616ba792ed12b8cd164227301c20e = safedk_NativeAppInstallAdView_getMediaView_fa1616ba792ed12b8cd164227301c20e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        return mediaViewSafedk_NativeAppInstallAdView_getMediaView_fa1616ba792ed12b8cd164227301c20e;
    }

    public final View getPriceView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        View viewSafedk_NativeAppInstallAdView_getPriceView_2769749db7755a0159d5a18822b9263c = safedk_NativeAppInstallAdView_getPriceView_2769749db7755a0159d5a18822b9263c();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        return viewSafedk_NativeAppInstallAdView_getPriceView_2769749db7755a0159d5a18822b9263c;
    }

    public final View getStarRatingView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        View viewSafedk_NativeAppInstallAdView_getStarRatingView_ee43c0f128c836653818d066a1a356d6 = safedk_NativeAppInstallAdView_getStarRatingView_ee43c0f128c836653818d066a1a356d6();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        return viewSafedk_NativeAppInstallAdView_getStarRatingView_ee43c0f128c836653818d066a1a356d6;
    }

    public final View getStoreView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        View viewSafedk_NativeAppInstallAdView_getStoreView_f3d9c6db07a9155cb5632f706c7d7060 = safedk_NativeAppInstallAdView_getStoreView_f3d9c6db07a9155cb5632f706c7d7060();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        return viewSafedk_NativeAppInstallAdView_getStoreView_f3d9c6db07a9155cb5632f706c7d7060;
    }

    @Override // com.google.android.gms.ads.formats.NativeAdView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public View safedk_NativeAppInstallAdView_getBodyView_a9ca0c814e775414d822922ac5464067() {
        return super.zzp(NativeAppInstallAd.ASSET_BODY);
    }

    public View safedk_NativeAppInstallAdView_getCallToActionView_32cf96a56db98ea8c9bcb20a7ec8ec86() {
        return super.zzp(NativeAppInstallAd.ASSET_CALL_TO_ACTION);
    }

    public View safedk_NativeAppInstallAdView_getHeadlineView_726ccd8e134443233ded73bc45c0fde4() {
        return super.zzp(NativeAppInstallAd.ASSET_HEADLINE);
    }

    public View safedk_NativeAppInstallAdView_getIconView_a4974fbf254ac6ca4e9936ad6757f876() {
        return super.zzp(NativeAppInstallAd.ASSET_ICON);
    }

    public View safedk_NativeAppInstallAdView_getImageView_703372c3f5831fbb506052040e3b1848() {
        return super.zzp(NativeAppInstallAd.ASSET_IMAGE);
    }

    public MediaView safedk_NativeAppInstallAdView_getMediaView_fa1616ba792ed12b8cd164227301c20e() {
        View viewZzp = super.zzp(NativeAppInstallAd.ASSET_MEDIA_VIDEO);
        if (viewZzp instanceof MediaView) {
            return (MediaView) viewZzp;
        }
        if (viewZzp != null) {
            zzane.zzck("View is not an instance of MediaView");
        }
        return null;
    }

    public View safedk_NativeAppInstallAdView_getPriceView_2769749db7755a0159d5a18822b9263c() {
        return super.zzp(NativeAppInstallAd.ASSET_PRICE);
    }

    public View safedk_NativeAppInstallAdView_getStarRatingView_ee43c0f128c836653818d066a1a356d6() {
        return super.zzp(NativeAppInstallAd.ASSET_STAR_RATING);
    }

    public View safedk_NativeAppInstallAdView_getStoreView_f3d9c6db07a9155cb5632f706c7d7060() {
        return super.zzp(NativeAppInstallAd.ASSET_STORE);
    }

    public void safedk_NativeAppInstallAdView_setBodyView_4168cf68c9d1a63456d348ba6615963e(View p0) {
        super.zza(NativeAppInstallAd.ASSET_BODY, p0);
    }

    public void safedk_NativeAppInstallAdView_setCallToActionView_39c1080506ab8f1cea1666549343e4de(View p0) {
        super.zza(NativeAppInstallAd.ASSET_CALL_TO_ACTION, p0);
    }

    public void safedk_NativeAppInstallAdView_setHeadlineView_d420da5635663e4dfe8e19d9901fb0b2(View p0) {
        super.zza(NativeAppInstallAd.ASSET_HEADLINE, p0);
    }

    public void safedk_NativeAppInstallAdView_setIconView_2574daba02005356bfd790206332cb47(View p0) {
        super.zza(NativeAppInstallAd.ASSET_ICON, p0);
    }

    public void safedk_NativeAppInstallAdView_setImageView_38d3be6b6ec6aef2ce757059afd46eaf(View p0) {
        super.zza(NativeAppInstallAd.ASSET_IMAGE, p0);
    }

    public void safedk_NativeAppInstallAdView_setMediaView_1694b0f942d345041e7ebe0bf2aced5d(MediaView p0) {
        super.zza(NativeAppInstallAd.ASSET_MEDIA_VIDEO, p0);
    }

    public void safedk_NativeAppInstallAdView_setPriceView_b6d6e662a4f4f1f952219ce36caf42d3(View p0) {
        super.zza(NativeAppInstallAd.ASSET_PRICE, p0);
    }

    public void safedk_NativeAppInstallAdView_setStarRatingView_680d9bd36cebf99c42d65f0dd8723e8a(View p0) {
        super.zza(NativeAppInstallAd.ASSET_STAR_RATING, p0);
    }

    public void safedk_NativeAppInstallAdView_setStoreView_9f169962e8e42aa71f85ce4bf5261707(View p0) {
        super.zza(NativeAppInstallAd.ASSET_STORE, p0);
    }

    public final void setBodyView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setBodyView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setBodyView(Landroid/view/View;)V");
            safedk_NativeAppInstallAdView_setBodyView_4168cf68c9d1a63456d348ba6615963e(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setBodyView(Landroid/view/View;)V");
        }
    }

    public final void setCallToActionView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setCallToActionView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setCallToActionView(Landroid/view/View;)V");
            safedk_NativeAppInstallAdView_setCallToActionView_39c1080506ab8f1cea1666549343e4de(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setCallToActionView(Landroid/view/View;)V");
        }
    }

    public final void setHeadlineView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setHeadlineView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setHeadlineView(Landroid/view/View;)V");
            safedk_NativeAppInstallAdView_setHeadlineView_d420da5635663e4dfe8e19d9901fb0b2(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setHeadlineView(Landroid/view/View;)V");
        }
    }

    public final void setIconView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setIconView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setIconView(Landroid/view/View;)V");
            safedk_NativeAppInstallAdView_setIconView_2574daba02005356bfd790206332cb47(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setIconView(Landroid/view/View;)V");
        }
    }

    public final void setImageView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setImageView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setImageView(Landroid/view/View;)V");
            safedk_NativeAppInstallAdView_setImageView_38d3be6b6ec6aef2ce757059afd46eaf(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setImageView(Landroid/view/View;)V");
        }
    }

    public final void setMediaView(MediaView mediaView) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
            safedk_NativeAppInstallAdView_setMediaView_1694b0f942d345041e7ebe0bf2aced5d(mediaView);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
        }
    }

    public final void setPriceView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setPriceView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setPriceView(Landroid/view/View;)V");
            safedk_NativeAppInstallAdView_setPriceView_b6d6e662a4f4f1f952219ce36caf42d3(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setPriceView(Landroid/view/View;)V");
        }
    }

    public final void setStarRatingView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStarRatingView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStarRatingView(Landroid/view/View;)V");
            safedk_NativeAppInstallAdView_setStarRatingView_680d9bd36cebf99c42d65f0dd8723e8a(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStarRatingView(Landroid/view/View;)V");
        }
    }

    public final void setStoreView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStoreView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStoreView(Landroid/view/View;)V");
            safedk_NativeAppInstallAdView_setStoreView_9f169962e8e42aa71f85ce4bf5261707(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStoreView(Landroid/view/View;)V");
        }
    }
}
