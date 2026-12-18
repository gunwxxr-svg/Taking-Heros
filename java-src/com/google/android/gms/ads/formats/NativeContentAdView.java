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

/* JADX INFO: loaded from: classes2.dex */
public final class NativeContentAdView extends NativeAdView {
    /* JADX WARN: Illegal instructions before constructor call */
    public NativeContentAdView(Context context) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeContentAdView(Context context, AttributeSet attributeSet) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeContentAdView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeContentAdView(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeContentAdView(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            super(p1, p2, p3, p4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeContentAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeContentAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeContentAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/formats/NativeContentAdView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    public final View getAdvertiserView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getAdvertiserView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getAdvertiserView()Landroid/view/View;");
        View viewSafedk_NativeContentAdView_getAdvertiserView_45976872b028c324e0f48271820ffb65 = safedk_NativeContentAdView_getAdvertiserView_45976872b028c324e0f48271820ffb65();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getAdvertiserView()Landroid/view/View;");
        return viewSafedk_NativeContentAdView_getAdvertiserView_45976872b028c324e0f48271820ffb65;
    }

    public final View getBodyView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getBodyView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getBodyView()Landroid/view/View;");
        View viewSafedk_NativeContentAdView_getBodyView_aa7830772bc709f3e1fe46f0362d0e56 = safedk_NativeContentAdView_getBodyView_aa7830772bc709f3e1fe46f0362d0e56();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getBodyView()Landroid/view/View;");
        return viewSafedk_NativeContentAdView_getBodyView_aa7830772bc709f3e1fe46f0362d0e56;
    }

    public final View getCallToActionView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getCallToActionView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getCallToActionView()Landroid/view/View;");
        View viewSafedk_NativeContentAdView_getCallToActionView_132caed176fb01ff47512792f143406c = safedk_NativeContentAdView_getCallToActionView_132caed176fb01ff47512792f143406c();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getCallToActionView()Landroid/view/View;");
        return viewSafedk_NativeContentAdView_getCallToActionView_132caed176fb01ff47512792f143406c;
    }

    public final View getHeadlineView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getHeadlineView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getHeadlineView()Landroid/view/View;");
        View viewSafedk_NativeContentAdView_getHeadlineView_2dfa4dde027b0b22409dc61b87983680 = safedk_NativeContentAdView_getHeadlineView_2dfa4dde027b0b22409dc61b87983680();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getHeadlineView()Landroid/view/View;");
        return viewSafedk_NativeContentAdView_getHeadlineView_2dfa4dde027b0b22409dc61b87983680;
    }

    public final View getImageView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getImageView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getImageView()Landroid/view/View;");
        View viewSafedk_NativeContentAdView_getImageView_5153aeb43cb1db84d58742fe6ec58f31 = safedk_NativeContentAdView_getImageView_5153aeb43cb1db84d58742fe6ec58f31();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getImageView()Landroid/view/View;");
        return viewSafedk_NativeContentAdView_getImageView_5153aeb43cb1db84d58742fe6ec58f31;
    }

    public final View getLogoView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        View viewSafedk_NativeContentAdView_getLogoView_c6585ebcd5587b1fb5658331f5742132 = safedk_NativeContentAdView_getLogoView_c6585ebcd5587b1fb5658331f5742132();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        return viewSafedk_NativeContentAdView_getLogoView_c6585ebcd5587b1fb5658331f5742132;
    }

    public final MediaView getMediaView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (MediaView) DexBridge.generateEmptyObject("Lcom/google/android/gms/ads/formats/MediaView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        MediaView mediaViewSafedk_NativeContentAdView_getMediaView_2e08da3b5a8baf4eb384a6831b0ec080 = safedk_NativeContentAdView_getMediaView_2e08da3b5a8baf4eb384a6831b0ec080();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        return mediaViewSafedk_NativeContentAdView_getMediaView_2e08da3b5a8baf4eb384a6831b0ec080;
    }

    @Override // com.google.android.gms.ads.formats.NativeAdView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public View safedk_NativeContentAdView_getAdvertiserView_45976872b028c324e0f48271820ffb65() {
        return super.zzp(NativeContentAd.ASSET_ADVERTISER);
    }

    public View safedk_NativeContentAdView_getBodyView_aa7830772bc709f3e1fe46f0362d0e56() {
        return super.zzp(NativeContentAd.ASSET_BODY);
    }

    public View safedk_NativeContentAdView_getCallToActionView_132caed176fb01ff47512792f143406c() {
        return super.zzp(NativeContentAd.ASSET_CALL_TO_ACTION);
    }

    public View safedk_NativeContentAdView_getHeadlineView_2dfa4dde027b0b22409dc61b87983680() {
        return super.zzp(NativeContentAd.ASSET_HEADLINE);
    }

    public View safedk_NativeContentAdView_getImageView_5153aeb43cb1db84d58742fe6ec58f31() {
        return super.zzp(NativeContentAd.ASSET_IMAGE);
    }

    public View safedk_NativeContentAdView_getLogoView_c6585ebcd5587b1fb5658331f5742132() {
        return super.zzp(NativeContentAd.ASSET_LOGO);
    }

    public MediaView safedk_NativeContentAdView_getMediaView_2e08da3b5a8baf4eb384a6831b0ec080() {
        View viewZzp = super.zzp(NativeContentAd.ASSET_MEDIA_VIDEO);
        if (viewZzp instanceof MediaView) {
            return (MediaView) viewZzp;
        }
        if (viewZzp != null) {
            zzane.zzck("View is not an instance of MediaView");
        }
        return null;
    }

    public void safedk_NativeContentAdView_setAdvertiserView_99749ede76a08cebf5ccfbba81ffc06a(View p0) {
        super.zza(NativeContentAd.ASSET_ADVERTISER, p0);
    }

    public void safedk_NativeContentAdView_setBodyView_022e9c5a07606546c6b3ea1e2ad6fa59(View p0) {
        super.zza(NativeContentAd.ASSET_BODY, p0);
    }

    public void safedk_NativeContentAdView_setCallToActionView_b9e6a64b2be0dbc48590722aa7687b6e(View p0) {
        super.zza(NativeContentAd.ASSET_CALL_TO_ACTION, p0);
    }

    public void safedk_NativeContentAdView_setHeadlineView_06a4b1291a133a6333db9f0f99514209(View p0) {
        super.zza(NativeContentAd.ASSET_HEADLINE, p0);
    }

    public void safedk_NativeContentAdView_setImageView_6644ed905c92fdc7ad0d40583c638314(View p0) {
        super.zza(NativeContentAd.ASSET_IMAGE, p0);
    }

    public void safedk_NativeContentAdView_setLogoView_d8d75b4de51bc50eb2c3b052eea96630(View p0) {
        super.zza(NativeContentAd.ASSET_LOGO, p0);
    }

    public void safedk_NativeContentAdView_setMediaView_f46a3bb998790118d6bf9532381b4422(MediaView p0) {
        super.zza(NativeContentAd.ASSET_MEDIA_VIDEO, p0);
    }

    public final void setAdvertiserView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setAdvertiserView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setAdvertiserView(Landroid/view/View;)V");
            safedk_NativeContentAdView_setAdvertiserView_99749ede76a08cebf5ccfbba81ffc06a(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setAdvertiserView(Landroid/view/View;)V");
        }
    }

    public final void setBodyView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setBodyView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setBodyView(Landroid/view/View;)V");
            safedk_NativeContentAdView_setBodyView_022e9c5a07606546c6b3ea1e2ad6fa59(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setBodyView(Landroid/view/View;)V");
        }
    }

    public final void setCallToActionView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setCallToActionView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setCallToActionView(Landroid/view/View;)V");
            safedk_NativeContentAdView_setCallToActionView_b9e6a64b2be0dbc48590722aa7687b6e(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setCallToActionView(Landroid/view/View;)V");
        }
    }

    public final void setHeadlineView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setHeadlineView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setHeadlineView(Landroid/view/View;)V");
            safedk_NativeContentAdView_setHeadlineView_06a4b1291a133a6333db9f0f99514209(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setHeadlineView(Landroid/view/View;)V");
        }
    }

    public final void setImageView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setImageView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setImageView(Landroid/view/View;)V");
            safedk_NativeContentAdView_setImageView_6644ed905c92fdc7ad0d40583c638314(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setImageView(Landroid/view/View;)V");
        }
    }

    public final void setLogoView(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setLogoView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setLogoView(Landroid/view/View;)V");
            safedk_NativeContentAdView_setLogoView_d8d75b4de51bc50eb2c3b052eea96630(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setLogoView(Landroid/view/View;)V");
        }
    }

    public final void setMediaView(MediaView mediaView) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
            safedk_NativeContentAdView_setMediaView_f46a3bb998790118d6bf9532381b4422(mediaView);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
        }
    }
}
