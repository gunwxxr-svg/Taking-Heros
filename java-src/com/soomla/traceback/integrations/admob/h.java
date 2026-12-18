package com.soomla.traceback.integrations.admob;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.formats.MediaView;
import com.google.android.gms.ads.formats.NativeAppInstallAdView;
import com.google.android.gms.ads.formats.NativeContentAdView;
import com.google.android.gms.ads.formats.UnifiedNativeAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.SafeRunnable;
import com.tonyodev.fetch.FetchService;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
final class h extends c {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1839;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static long f1840;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static char[] f1841;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f1842;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Set<Integer> f1843;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/h;-><clinit>()V");
            safedk_h_clinit_6b0fc6df580271d19dbe00a4dcdf0237();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/h;-><clinit>()V");
        }
    }

    public static View safedk_NativeAppInstallAdView_getBodyView_a9ca0c814e775414d822922ac5464067(NativeAppInstallAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getBodyView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getBodyView()Landroid/view/View;");
        View bodyView = p0.getBodyView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getBodyView()Landroid/view/View;");
        return bodyView;
    }

    public static View safedk_NativeAppInstallAdView_getCallToActionView_32cf96a56db98ea8c9bcb20a7ec8ec86(NativeAppInstallAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getCallToActionView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getCallToActionView()Landroid/view/View;");
        View callToActionView = p0.getCallToActionView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getCallToActionView()Landroid/view/View;");
        return callToActionView;
    }

    public static View safedk_NativeAppInstallAdView_getHeadlineView_726ccd8e134443233ded73bc45c0fde4(NativeAppInstallAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getHeadlineView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getHeadlineView()Landroid/view/View;");
        View headlineView = p0.getHeadlineView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getHeadlineView()Landroid/view/View;");
        return headlineView;
    }

    public static View safedk_NativeAppInstallAdView_getIconView_a4974fbf254ac6ca4e9936ad6757f876(NativeAppInstallAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getIconView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getIconView()Landroid/view/View;");
        View iconView = p0.getIconView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getIconView()Landroid/view/View;");
        return iconView;
    }

    public static View safedk_NativeAppInstallAdView_getImageView_703372c3f5831fbb506052040e3b1848(NativeAppInstallAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getImageView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getImageView()Landroid/view/View;");
        View imageView = p0.getImageView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getImageView()Landroid/view/View;");
        return imageView;
    }

    public static MediaView safedk_NativeAppInstallAdView_getMediaView_fa1616ba792ed12b8cd164227301c20e(NativeAppInstallAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (MediaView) DexBridge.generateEmptyObject("Lcom/google/android/gms/ads/formats/MediaView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        MediaView mediaView = p0.getMediaView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        return mediaView;
    }

    public static View safedk_NativeAppInstallAdView_getPriceView_2769749db7755a0159d5a18822b9263c(NativeAppInstallAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        View priceView = p0.getPriceView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        return priceView;
    }

    public static View safedk_NativeAppInstallAdView_getStarRatingView_ee43c0f128c836653818d066a1a356d6(NativeAppInstallAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        View starRatingView = p0.getStarRatingView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        return starRatingView;
    }

    public static View safedk_NativeAppInstallAdView_getStoreView_f3d9c6db07a9155cb5632f706c7d7060(NativeAppInstallAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        View storeView = p0.getStoreView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        return storeView;
    }

    public static View safedk_NativeContentAdView_getAdvertiserView_45976872b028c324e0f48271820ffb65(NativeContentAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getAdvertiserView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getAdvertiserView()Landroid/view/View;");
        View advertiserView = p0.getAdvertiserView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getAdvertiserView()Landroid/view/View;");
        return advertiserView;
    }

    public static View safedk_NativeContentAdView_getBodyView_aa7830772bc709f3e1fe46f0362d0e56(NativeContentAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getBodyView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getBodyView()Landroid/view/View;");
        View bodyView = p0.getBodyView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getBodyView()Landroid/view/View;");
        return bodyView;
    }

    public static View safedk_NativeContentAdView_getCallToActionView_132caed176fb01ff47512792f143406c(NativeContentAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getCallToActionView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getCallToActionView()Landroid/view/View;");
        View callToActionView = p0.getCallToActionView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getCallToActionView()Landroid/view/View;");
        return callToActionView;
    }

    public static View safedk_NativeContentAdView_getHeadlineView_2dfa4dde027b0b22409dc61b87983680(NativeContentAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getHeadlineView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getHeadlineView()Landroid/view/View;");
        View headlineView = p0.getHeadlineView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getHeadlineView()Landroid/view/View;");
        return headlineView;
    }

    public static View safedk_NativeContentAdView_getImageView_5153aeb43cb1db84d58742fe6ec58f31(NativeContentAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getImageView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getImageView()Landroid/view/View;");
        View imageView = p0.getImageView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getImageView()Landroid/view/View;");
        return imageView;
    }

    public static View safedk_NativeContentAdView_getLogoView_c6585ebcd5587b1fb5658331f5742132(NativeContentAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        View logoView = p0.getLogoView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        return logoView;
    }

    public static MediaView safedk_NativeContentAdView_getMediaView_2e08da3b5a8baf4eb384a6831b0ec080(NativeContentAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (MediaView) DexBridge.generateEmptyObject("Lcom/google/android/gms/ads/formats/MediaView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        MediaView mediaView = p0.getMediaView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        return mediaView;
    }

    public static View safedk_UnifiedNativeAdView_getAdvertiserView_f6d55a1de52ed766153322e585c2065b(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getAdvertiserView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getAdvertiserView()Landroid/view/View;");
        View advertiserView = p0.getAdvertiserView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getAdvertiserView()Landroid/view/View;");
        return advertiserView;
    }

    public static View safedk_UnifiedNativeAdView_getBodyView_94bf1335c56613edba84b58c7cdc026d(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getBodyView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getBodyView()Landroid/view/View;");
        View bodyView = p0.getBodyView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getBodyView()Landroid/view/View;");
        return bodyView;
    }

    public static View safedk_UnifiedNativeAdView_getCallToActionView_58b56c01307aaa7e2db1cf99c36db051(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getCallToActionView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getCallToActionView()Landroid/view/View;");
        View callToActionView = p0.getCallToActionView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getCallToActionView()Landroid/view/View;");
        return callToActionView;
    }

    public static View safedk_UnifiedNativeAdView_getHeadlineView_4f5d091817b564b90cc3bdbcd7b07863(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getHeadlineView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getHeadlineView()Landroid/view/View;");
        View headlineView = p0.getHeadlineView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getHeadlineView()Landroid/view/View;");
        return headlineView;
    }

    public static View safedk_UnifiedNativeAdView_getIconView_be8641ee87b89f30605c44967a79baf9(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getIconView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getIconView()Landroid/view/View;");
        View iconView = p0.getIconView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getIconView()Landroid/view/View;");
        return iconView;
    }

    public static View safedk_UnifiedNativeAdView_getImageView_01a5c2add7a5a6c4dcc4846be028b985(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getImageView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getImageView()Landroid/view/View;");
        View imageView = p0.getImageView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getImageView()Landroid/view/View;");
        return imageView;
    }

    public static MediaView safedk_UnifiedNativeAdView_getMediaView_e96e11fa3e42364821af0ac6d70192b1(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (MediaView) DexBridge.generateEmptyObject("Lcom/google/android/gms/ads/formats/MediaView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        MediaView mediaView = p0.getMediaView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getMediaView()Lcom/google/android/gms/ads/formats/MediaView;");
        return mediaView;
    }

    public static View safedk_UnifiedNativeAdView_getPriceView_30fc7d02072b4e8453eacd668bad67ab(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getPriceView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getPriceView()Landroid/view/View;");
        View priceView = p0.getPriceView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getPriceView()Landroid/view/View;");
        return priceView;
    }

    public static View safedk_UnifiedNativeAdView_getStarRatingView_c205a9b4e91403eb8b3b3c43cfe3cb12(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStarRatingView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStarRatingView()Landroid/view/View;");
        View starRatingView = p0.getStarRatingView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStarRatingView()Landroid/view/View;");
        return starRatingView;
    }

    public static View safedk_UnifiedNativeAdView_getStoreView_e4e2e12210cf4ddf734a68f15423c0ae(UnifiedNativeAdView p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStoreView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStoreView()Landroid/view/View;");
        View storeView = p0.getStoreView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/UnifiedNativeAdView;->getStoreView()Landroid/view/View;");
        return storeView;
    }

    static void safedk_h_clinit_6b0fc6df580271d19dbe00a4dcdf0237() {
        f1839 = 0;
        f1842 = 1;
        f1840 = 933157609653940943L;
        f1841 = new char[]{'A', 12971, 26067, 38914, 52062, 65093, 12475, 25565, 38417, 51505, 64627, 11940, 25040, 38133, 50995, 64079, 11411, 24538, 37610, 50460, 63580, 10891, 23939, 37111, 49947, 63043, 10599, 23481, 36552, 33985, 46635, 57683, 7298, 20446, 31429, 46139, 59229, 4753, 19889, 30963, 43556, 58704, 4213, 17331, 32463, 43027, 56154, 5738, 16798, 31939, 44565, 55614, 5244, 18310, 29379, 51846, 63596, 44820, 21189, 409, 13442, 64124, 43290, 23766, 1014, 14004, 58467, 43799, 24114, 3572, 12424, 58964, 38173, 22573, 4047, 12933, 57429, 38763, 23095, 2506, 15508, 58255, 37235, 17431, 3037, 16115, 60851, 7053, 'a', 12971, 26056, 38916, 52057, 65148, 12441, 25541, 38425, 51508, 64613, 11947, 25045, 38126, 50999, 50631, 63247, 41028, 23974, 3829, 15319, 62741, 42611, 21439, 3206, 14806, 60160, 42111, 20820, 26850, 23095, 3419, 61575, 41923, 38633, 22567, 2887, 65202, 41384, 51645, 64379, 44087, 20949, 642, 14211, 63844, 43548, 24519, 221, 13729, 59218, 43050, 23854, 3820, 13204, 58719, 38423, 'S', 12928, 26065, 38944, 52080, 65098, 12538, 25576, 38428, 51466, 64633, 11911, 25082, 38114, 50982, 64072, 11398, 24538, 37583, 50489, 63578, 10906, 23972, 37114, 49933, 63059, 10570, 23484, 36567, 49415, 62503, 10111, 22917, 36061, 30729, 19185, 7584, 57422, 45826, 34407, 18677, 7063, 61009, 45418, 33838, 22208, 6550, 60584, 48958, 33310, 21721, 10119, 60087, 48481, 32832, 21191, 9703, 59559, 47941, 36374, 20793, 9123, 63176, 56939, 60585, 48117, 'a', 12967, 26104, 38924, 52053, 't', 12989, 26111, 38926, 52055, 65122, 12468, 25550, 38439, 51506, 64612, 11913, 25031, 38108, 50995, 64079, 11412, 24544, 37615, 50494, 63576, 10898, 23973, 37111, 49947, 52803, 64643, 43991, 22062, 1399, 12404, 65179, 44522, 22572, 1806, 12889, 57515, 45031, 53576, 58240, 46287, 'u', 13053, 26049, 38923, 52053, 65125, 12475, 25541, 38439, 51506, 64612, 11913, 'E', 12989, 26092, 38914, 52046, 65067, 12477, 25548, 38412, 51507, 64639, 11915, 25043, 38051, 51003, 64076, 11392, 24479, 37611, 50469, 63576, 10889, 23979, 31780, 20174, 6582, 58471, 46907, 38852, 42300, 62061, 3971, 23759, 27050, 42812, 62541, 397, 24242, 27646, 47370, 63058, 802, 20640, 28100, 47898, 51230, 1401, 21177, 28639, 48393, 51746, 1911, 21639, 'S', 12939, 26069, 38989, 52042, 65134, 12456, 25562, 38417, 51496, 64632, 11973, 25042, 38122, 50999, 64077, 11412, 24479, 37600, 50482, 63576, 10971, 23980, 37110, 49949, 63065, 10594};
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1498(h hVar, View view) {
        int i = f1842 + 31;
        f1839 = i % 128;
        if (i % 2 != 0) {
        }
        JSONObject jSONObjectM1509 = hVar.m1509(view);
        int i2 = f1842 + 43;
        f1839 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return jSONObjectM1509;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1507(h hVar, int i) {
        int i2 = f1839 + 119;
        f1842 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        hVar.m1506(i);
        int i3 = f1839 + 13;
        f1842 = i3 % 128;
        switch (i3 % 2 == 0 ? '#' : ',') {
            case '#':
                int i4 = 69 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1508(h hVar, String str, JSONObject jSONObject, String str2, JSONObject jSONObject2, JSONObject jSONObject3) {
        int i = f1839 + 89;
        f1842 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                hVar.m1519(str, jSONObject, str2, jSONObject2, jSONObject3);
                int i2 = 77 / 0;
                break;
            default:
                hVar.m1519(str, jSONObject, str2, jSONObject2, jSONObject3);
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ String m1512(h hVar, Object obj) {
        String strM1517;
        int i = f1842 + 103;
        f1839 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                strM1517 = hVar.m1517(obj);
                break;
            default:
                strM1517 = hVar.m1517(obj);
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1839 + 59;
        f1842 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strM1517;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1518(h hVar, JSONObject jSONObject, JSONObject jSONObject2) {
        int i = f1842 + 91;
        f1839 = i % 128;
        if (i % 2 != 0) {
        }
        JSONObject jSONObjectM1500 = hVar.m1500(jSONObject, jSONObject2);
        int i2 = f1842 + 113;
        f1839 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return jSONObjectM1500;
        }
    }

    h(f fVar) {
        super(fVar);
        this.f1843 = new HashSet();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f1839 + 17;
        f1842 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupViewListeners(m1499(NativeAppInstallAdView.class.getName(), m1516(29, (char) 0, 0).intern()));
        getAgent().setupViewListeners(m1499(NativeContentAdView.class.getName(), m1516(26, (char) 33920, 29).intern()));
        switch (d.m1470(getAgent().isProde()).m1473() ? (char) 1 : (char) 0) {
            case 1:
                int i2 = f1842 + 89;
                f1839 = i2 % 128;
                switch (i2 % 2 != 0 ? '*' : (char) 2) {
                    case '*':
                        getAgent().setupViewListeners(m1499(UnifiedNativeAdView.class.getName(), m1516(63, (char) 51911, 122).intern()));
                        break;
                    default:
                        getAgent().setupViewListeners(m1499(UnifiedNativeAdView.class.getName(), m1516(32, (char) 51911, 55).intern()));
                        break;
                }
                break;
        }
        int i3 = f1839 + 125;
        f1842 = i3 % 128;
        if (i3 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1516(1, (char) 7095, 87).intern()).append(m1516(29, (char) 0, 0).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.admob.h.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                h.m1510(h.this, jSONObject, (NativeAppInstallAdView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1516(1, (char) 7095, 87).intern()).append(m1516(26, (char) 33920, 29).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.admob.h.9
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                h.m1510(h.this, jSONObject, (NativeContentAdView) getParam(0, objArr));
            }
        });
        if (d.m1470(getAgent().isProde()).m1473()) {
            registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1516(1, (char) 7095, 87).intern()).append(m1516(32, (char) 51911, 55).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.admob.h.6
                @Override // com.soomla.traceback.LocalEvent
                public final void onEvent(JSONObject jSONObject, Object... objArr) {
                    h.m1510(h.this, jSONObject, (UnifiedNativeAdView) getParam(0, objArr));
                }
            });
        }
        int i = f1839 + 9;
        f1842 = i % 128;
        if (i % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        getAgent().removeViewListeners(m1499(NativeAppInstallAdView.class.getName(), m1516(29, (char) 0, 0).intern()));
        getAgent().removeViewListeners(m1499(NativeContentAdView.class.getName(), m1516(26, (char) 33920, 29).intern()));
        switch (d.m1470(getAgent().isProde()).m1473() ? (char) 29 : ' ') {
            case 29:
                int i = f1839 + 7;
                f1842 = i % 128;
                if (i % 2 == 0) {
                }
                getAgent().removeViewListeners(m1499(UnifiedNativeAdView.class.getName(), m1516(32, (char) 51911, 55).intern()));
                break;
        }
        int i2 = f1842 + 7;
        f1839 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static JSONObject m1499(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1516(15, (char) 0, 88).intern(), str);
            jSONObject.put(m1516(14, (char) 50606, 103).intern(), str2);
            jSONObject.put(m1516(10, (char) 26763, 117).intern(), true);
            jSONObject.put(m1516(18, (char) 51675, 127).intern(), true);
            int i = f1842 + 95;
            f1839 = i % 128;
            if (i % 2 != 0) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1516(34, (char) 0, 145).intern(), new StringBuilder().append(m1516(29, (char) 30796, 179).intern()).append(e).append(m1516(3, (char) 56907, 208).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private synchronized boolean m1505(int i) {
        boolean zContains;
        int i2 = f1839 + 105;
        f1842 = i2 % 128;
        switch (i2 % 2 == 0 ? 'P' : 'X') {
            case 'X':
                zContains = this.f1843.contains(Integer.valueOf(i));
                break;
            default:
                zContains = this.f1843.contains(Integer.valueOf(i));
                int i3 = 54 / 0;
                break;
        }
        int i4 = f1839 + 7;
        f1842 = i4 % 128;
        if (i4 % 2 == 0) {
        }
        return zContains;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private synchronized void m1513(int i) {
        int i2 = f1842 + 87;
        f1839 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        this.f1843.add(Integer.valueOf(i));
        int i3 = f1842 + 79;
        f1839 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private synchronized void m1506(int i) {
        int i2 = f1842 + 49;
        f1839 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                this.f1843.remove(Integer.valueOf(i));
                Object obj = null;
                super.hashCode();
                break;
            default:
                this.f1843.remove(Integer.valueOf(i));
                break;
        }
        int i3 = f1842 + 7;
        f1839 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m1519(final String str, final JSONObject jSONObject, final String str2, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        final long jCurrentTimeInMilis = getAgent().currentTimeInMilis();
        postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.admob.h.11
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                JSONObject jSONObjectCopyJSONObject = h.this.getAgent().copyJSONObject(jSONObject);
                try {
                    jSONObjectCopyJSONObject.put(h.this.EVENT_KEY_TIMESTAMP, jCurrentTimeInMilis);
                } catch (JSONException e) {
                }
                h.m1515(h.this, jSONObjectCopyJSONObject, jSONObject2);
                JSONObject jSONObjectM1518 = h.m1518(h.this, jSONObject3, jSONObject2);
                if (jSONObjectM1518 != null) {
                    h.this.getAgent().copyJSONEntries(jSONObjectCopyJSONObject, jSONObjectM1518);
                }
                h.this.sendEvent(str, h.this.m1459(h.this.getAgent().copyJSONObject(jSONObjectCopyJSONObject), Advertising.AdType.NATIVE, str2, jSONObject3));
            }
        });
        int i = f1842 + 93;
        f1839 = i % 128;
        switch (i % 2 != 0 ? 'c' : '\t') {
            case '\t':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if ((r0 instanceof com.soomla.traceback.integrations.admob.h.a) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        r5.setOnClickListener(new com.soomla.traceback.integrations.admob.h.a(r4, r0, r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if ((r0 instanceof com.soomla.traceback.integrations.admob.h.a) != false) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m1501(android.view.View r5, com.soomla.traceback.CallbackSafeRunnable r6) {
        /*
            r4 = this;
            r3 = 0
            int r0 = com.soomla.traceback.integrations.admob.h.f1842
            int r0 = r0 + 49
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.h.f1839 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L6f
            r0 = 96
        Lf:
            switch(r0) {
                case 37: goto L3d;
                default: goto L12;
            }
        L12:
            int r0 = r3.length
            if (r5 == 0) goto L3f
        L15:
            int r0 = com.soomla.traceback.integrations.admob.h.f1842
            int r0 = r0 + 37
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.h.f1839 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L6d
            r0 = 1
        L22:
            switch(r0) {
                case 0: goto L50;
                default: goto L25;
            }
        L25:
            com.soomla.traceback.IAgent r0 = r4.getAgent()
            android.view.View$OnClickListener r0 = r0.getOnClickListener(r5)
            boolean r1 = r0 instanceof com.soomla.traceback.integrations.admob.h.a
            r2 = 4
            int r2 = r2 / 0
            if (r1 != 0) goto L5c
        L34:
            com.soomla.traceback.integrations.admob.h$a r1 = new com.soomla.traceback.integrations.admob.h$a
            r1.<init>(r0, r6)
            r5.setOnClickListener(r1)
        L3c:
            return
        L3d:
            if (r5 != 0) goto L15
        L3f:
            int r0 = com.soomla.traceback.integrations.admob.h.f1842
            int r0 = r0 + 51
            int r1 = r0 % 128
            com.soomla.traceback.integrations.admob.h.f1839 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L6b
        L4c:
            super.hashCode()
            goto L3c
        L50:
            com.soomla.traceback.IAgent r0 = r4.getAgent()
            android.view.View$OnClickListener r0 = r0.getOnClickListener(r5)
            boolean r1 = r0 instanceof com.soomla.traceback.integrations.admob.h.a
            if (r1 == 0) goto L34
        L5c:
            com.soomla.traceback.integrations.admob.h$a r1 = new com.soomla.traceback.integrations.admob.h$a
            com.soomla.traceback.integrations.admob.h$a r0 = (com.soomla.traceback.integrations.admob.h.a) r0
            android.view.View$OnClickListener r0 = com.soomla.traceback.integrations.admob.h.a.m1522(r0)
            r1.<init>(r0, r6)
            r5.setOnClickListener(r1)
            goto L3f
        L6b:
            goto L3c
        L6d:
            r0 = 0
            goto L22
        L6f:
            r0 = 37
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.admob.h.m1501(android.view.View, com.soomla.traceback.CallbackSafeRunnable):void");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0069  */
    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077 A[Catch: Exception -> 0x00c1, TRY_LEAVE, TryCatch #1 {Exception -> 0x00c1, blocks: (B:7:0x001a, B:11:0x0046, B:15:0x006a, B:18:0x0074, B:19:0x0077, B:22:0x0097), top: B:36:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:20:0x008d A[FALL_THROUGH, PHI: r0
      0x008d: PHI (r0v7 ??) = (r0v6 ??), (r0v9 ??), (r0v9 ??) binds: [B:27:0x00c2, B:18:0x0074, B:19:0x0077] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f5  */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v9, types: [org.json.JSONObject] */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject m1500(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        char c;
        JSONObject jSONObject6;
        int i;
        int i2 = f1839 + 13;
        f1842 = i2 % 128;
        ?? r0 = i2 % 2 == 0 ? 0 : 1;
        try {
            switch (r0) {
                case 1:
                    JSONObject jSONObject7 = m1460(jSONObject);
                    jSONObject3 = jSONObject2.getJSONObject(m1516(25, (char) 0, 216).intern()).getJSONArray(m1516(13, (char) 52768, 241).intern()).getJSONObject(0);
                    if (jSONObject7 == null) {
                        jSONObject5 = jSONObject7;
                        try {
                            jSONObject6 = new JSONObject();
                            jSONObject6.put(this.EVENT_KEY_DESTINATION_URL, jSONObject3.getString(m1516(3, (char) 53565, 254).intern()));
                            i = f1839 + 109;
                            f1842 = i % 128;
                            if (i % 2 == 0) {
                                jSONObject4 = jSONObject3;
                                r0 = jSONObject6;
                            } else {
                                jSONObject4 = jSONObject3;
                                r0 = jSONObject6;
                            }
                        } catch (Exception e) {
                            e = e;
                            r0 = jSONObject5;
                            getAgent().sendErrorForIntegration(m1516(34, (char) 0, 145).intern(), m1516(23, (char) 0, 269).intern(), m1516(5, (char) 31845, 292).intern(), e);
                        }
                    } else {
                        jSONObject4 = jSONObject3;
                        r0 = jSONObject7;
                    }
                    if (r0.has(this.EVENT_KEY_FINAL_URL)) {
                        c = 'P';
                    } else {
                        c = 'E';
                    }
                    switch (c) {
                        default:
                            r0.put(this.EVENT_KEY_FINAL_URL, jSONObject4.optString(m1516(12, (char) 0, 257).intern()));
                        case 'P':
                            return r0;
                    }
                    break;
                default:
                    JSONObject jSONObject8 = m1460(jSONObject);
                    jSONObject3 = jSONObject2.getJSONObject(m1516(103, (char) 0, 12895).intern()).getJSONArray(m1516(74, (char) 52768, 16328).intern()).getJSONObject(0);
                    if (jSONObject8 == null) {
                        jSONObject5 = jSONObject8;
                        jSONObject6 = new JSONObject();
                        jSONObject6.put(this.EVENT_KEY_DESTINATION_URL, jSONObject3.getString(m1516(3, (char) 53565, 254).intern()));
                        i = f1839 + 109;
                        f1842 = i % 128;
                        if (i % 2 == 0) {
                            jSONObject4 = jSONObject3;
                            r0 = jSONObject6;
                        } else {
                            jSONObject4 = jSONObject3;
                            r0 = jSONObject6;
                        }
                    } else {
                        jSONObject4 = jSONObject3;
                        r0 = jSONObject8;
                    }
                    if (r0.has(this.EVENT_KEY_FINAL_URL)) {
                        c = 'E';
                    } else {
                        c = 'P';
                    }
                    switch (c) {
                        default:
                            r0.put(this.EVENT_KEY_FINAL_URL, jSONObject4.optString(m1516(12, (char) 0, 257).intern()));
                        case 'P':
                            return r0;
                    }
                    break;
            }
        } catch (Exception e2) {
            e = e2;
        }
        return r0;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String m1517(Object obj) {
        Object[] objArr = null;
        ObjectField objectField = getAgent().getObjectField(obj, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.admob.h.15
            @Override // com.soomla.traceback.ObjectFieldChecker
            public final boolean check(ObjectField objectField2) {
                return objectField2.getField().getType().equals(String.class) && objectField2.getValue() != null && h.m1450((String) objectField2.getValue());
            }
        }, new FieldGetter() { // from class: com.soomla.traceback.integrations.admob.h.14
            @Override // com.soomla.traceback.FieldGetter
            public final Field[] get(Object obj2) {
                return h.this.getAgent().getFields(obj2, true);
            }
        }, m1449(), 8);
        switch (objectField != null ? (char) 0 : (char) 1) {
            case 1:
                return null;
            default:
                int i = f1842 + 89;
                f1839 = i % 128;
                if (i % 2 != 0) {
                }
                String str = (String) objectField.getValue();
                int i2 = f1842 + 43;
                f1839 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                    case 1:
                        return str;
                    default:
                        int length = objArr.length;
                        return str;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject m1509(View view) {
        ViewGroup viewGroup;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i = f1842 + 69;
        f1839 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                ViewGroup viewGroup2 = (ViewGroup) view;
                if (viewGroup2 == null) {
                    return null;
                }
                viewGroup = viewGroup2;
                break;
                break;
            default:
                ViewGroup viewGroup3 = (ViewGroup) view;
                super.hashCode();
                switch (viewGroup3 != null ? (char) 1 : (char) 0) {
                    case 1:
                        viewGroup = viewGroup3;
                        break;
                    default:
                        return null;
                }
                break;
        }
        if (viewGroup.getChildCount() <= 1) {
            return null;
        }
        ObjectField objectField = getAgent().getObjectField(viewGroup, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.admob.h.3

            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private static int f1869;

            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
            private static int f1870;

            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static char f1871;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/h$3;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/h$3;-><clinit>()V");
                    safedk_h$3_clinit_15839217e9642a131141430470b236f9();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/h$3;-><clinit>()V");
                }
            }

            static void safedk_h$3_clinit_15839217e9642a131141430470b236f9() {
                f1869 = 0;
                f1870 = 1;
                f1871 = (char) 40753;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x002a  */
            /* JADX WARN: Code duplicated, block: B:19:0x0045  */
            /* JADX WARN: Code duplicated, block: B:21:0x0067  */
            /* JADX WARN: Code duplicated, block: B:23:0x006c  */
            /* JADX WARN: Code duplicated, block: B:25:0x0078  */
            /* JADX WARN: Code duplicated, block: B:31:0x008b  */
            /* JADX WARN: Code duplicated, block: B:33:0x0090  */
            /* JADX WARN: Code duplicated, block: B:8:0x0024  */
            /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0079. Please report as an issue. */
            @Override // com.soomla.traceback.ObjectFieldChecker
            public final boolean check(ObjectField objectField2) {
                char c;
                char c2;
                int i2;
                int i3;
                int i4 = f1870 + 89;
                f1869 = i4 % 128;
                if (i4 % 2 == 0) {
                    switch (objectField2.getField().getType().equals(JSONObject.class) ? (char) 1 : (char) 0) {
                        case 1:
                            if (objectField2.getValue() != null) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            switch (c) {
                                case 0:
                                    if (TextUtils.isEmpty(((JSONObject) objectField2.getValue()).optString(m1521("\u0000\u0000\u0000\u0000", "\uddae㠳陶聭", (char) 28054, "牌絽\udf4d姶", 0).intern()))) {
                                        c2 = 27;
                                    } else {
                                        c2 = 23;
                                    }
                                    switch (c2) {
                                        case 27:
                                            break;
                                        default:
                                            i2 = f1870 + 47;
                                            f1869 = i2 % 128;
                                            switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                                            }
                                            i3 = f1870 + 91;
                                            f1869 = i3 % 128;
                                            if (i3 % 2 != 0) {
                                            }
                                            return true;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    boolean zEquals = objectField2.getField().getType().equals(JSONObject.class);
                    Object[] objArr3 = null;
                    int length = objArr3.length;
                    switch (zEquals ? (char) 0 : (char) 1) {
                        case 1:
                            break;
                        default:
                            if (objectField2.getValue() != null) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            switch (c) {
                                case 0:
                                    if (TextUtils.isEmpty(((JSONObject) objectField2.getValue()).optString(m1521("\u0000\u0000\u0000\u0000", "\uddae㠳陶聭", (char) 28054, "牌絽\udf4d姶", 0).intern()))) {
                                        c2 = 23;
                                    } else {
                                        c2 = 27;
                                    }
                                    switch (c2) {
                                        case 27:
                                            break;
                                        default:
                                            i2 = f1870 + 47;
                                            f1869 = i2 % 128;
                                            switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                                            }
                                            i3 = f1870 + 91;
                                            f1869 = i3 % 128;
                                            if (i3 % 2 != 0) {
                                            }
                                            return true;
                                    }
                                    break;
                            }
                            break;
                    }
                }
                return false;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:8:0x001f. Please report as an issue. */
            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private static String m1521(String str, String str2, char c, String str3, int i2) {
                char[] charArray;
                Object charArray2;
                Object charArray3;
                int i3 = f1869 + 95;
                f1870 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                if (str3 != null) {
                    charArray = str3.toCharArray();
                    int i4 = f1869 + 41;
                    f1870 = i4 % 128;
                    switch (i4 % 2 == 0 ? (char) 1 : (char) 0) {
                    }
                } else {
                    charArray = str3;
                }
                char[] cArr = charArray;
                switch (str2 != null ? (char) 1 : (char) 0) {
                    case 1:
                        charArray2 = str2.toCharArray();
                        break;
                    default:
                        charArray2 = str2;
                        break;
                }
                char[] cArr2 = (char[]) charArray2;
                switch (str != null ? (char) 0 : (char) 1) {
                    case 0:
                        int i5 = f1870 + 47;
                        f1869 = i5 % 128;
                        if (i5 % 2 != 0) {
                        }
                        charArray3 = str.toCharArray();
                        break;
                    default:
                        charArray3 = str;
                        break;
                }
                char[] cArr3 = (char[]) cArr2.clone();
                char[] cArr4 = (char[]) ((char[]) charArray3).clone();
                cArr3[0] = (char) (cArr3[0] ^ c);
                cArr4[2] = (char) (cArr4[2] + ((char) i2));
                int length = cArr.length;
                char[] cArr5 = new char[length];
                int i6 = 0;
                while (i6 < length) {
                    e.m1475(cArr3, cArr4, i6);
                    cArr5[i6] = (char) (((long) (cArr[i6] ^ cArr3[(i6 + 3) % 4])) ^ ((long) f1871));
                    i6++;
                    int i7 = f1869 + 123;
                    f1870 = i7 % 128;
                    switch (i7 % 2 == 0 ? (char) 1 : (char) 0) {
                    }
                }
                return new String(cArr5);
            }
        }, new FieldGetter() { // from class: com.soomla.traceback.integrations.admob.h.1
            @Override // com.soomla.traceback.FieldGetter
            public final Field[] get(Object obj) {
                return h.this.getAgent().getFields(obj, true);
            }
        }, m1449(), 6);
        switch (objectField != null ? '+' : 'H') {
            case '+':
                JSONObject jSONObject = (JSONObject) objectField.getValue();
                int i2 = f1842 + 1;
                f1839 = i2 % 128;
                if (i2 % 2 == 0) {
                    return jSONObject;
                }
                int length = objArr.length;
                return jSONObject;
            default:
                return null;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private CallbackSafeRunnable f1884;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private View.OnClickListener f1886;

        a(View.OnClickListener onClickListener, CallbackSafeRunnable callbackSafeRunnable) {
            this.f1886 = onClickListener;
            this.f1884 = callbackSafeRunnable;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            h.this.onCallbackReceived(this.f1884);
            if (this.f1886 != null) {
                this.f1886.onClick(view);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x010a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0110  */
    /* JADX WARN: Code duplicated, block: B:40:0x011c  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1510(h hVar, final JSONObject jSONObject, final View view) {
        int iHashCode;
        final JSONObject jSONObject2;
        final String str;
        JSONObject jSONObject3;
        String str2;
        ObjectField objectField;
        String str3;
        int i;
        int i2;
        char c;
        hVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.admob.h.8
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                try {
                    if (view instanceof NativeAppInstallAdView) {
                        h.m1502(h.this, (NativeAppInstallAdView) view, h.m1511(h.this, jSONObject, view));
                    } else if (view instanceof NativeContentAdView) {
                        h.m1503(h.this, (NativeContentAdView) view, h.m1511(h.this, jSONObject, view));
                    } else if (view instanceof UnifiedNativeAdView) {
                        h.m1504(h.this, (UnifiedNativeAdView) view, h.m1511(h.this, jSONObject, view));
                    }
                } catch (Throwable th) {
                }
            }
        });
        final JSONObject jSONObjectM1509 = hVar.m1509(view);
        switch (jSONObjectM1509 != null ? (char) 0 : (char) 1) {
            case 0:
                iHashCode = jSONObjectM1509.hashCode();
                break;
            default:
                iHashCode = 0;
                break;
        }
        switch (iHashCode != 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                if (hVar.m1505(iHashCode)) {
                    return;
                }
                break;
        }
        if (jSONObjectM1509 != null) {
            int i3 = f1842 + 65;
            f1839 = i3 % 128;
            if (i3 % 2 != 0) {
                hVar.m1513(iHashCode);
                String strM1517 = hVar.m1517(view);
                JSONObject jSONObject4 = hVar.m1458(view);
                int i4 = 10 / 0;
                if (((f) hVar.getConnector()).m1477() == null) {
                    jSONObject3 = jSONObject4;
                    str2 = strM1517;
                    f fVar = (f) hVar.getConnector();
                    objectField = hVar.getAgent().getObjectField(view, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.admob.h.2

                        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                        private static int f1862;

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static char[] f1863;

                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static int f1864;

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static boolean f1865;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static boolean f1866;

                        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                        private static int f1867;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/h$2;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/h$2;-><clinit>()V");
                                safedk_h$2_clinit_addf32f926f0d76b3afc0b868d0ffafa();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/h$2;-><clinit>()V");
                            }
                        }

                        static void safedk_h$2_clinit_addf32f926f0d76b3afc0b868d0ffafa() {
                            f1862 = 0;
                            f1867 = 1;
                            f1863 = new char[]{246, 251, 258, 194, 264, 249, 256};
                            f1866 = true;
                            f1865 = true;
                            f1864 = 149;
                        }

                        @Override // com.soomla.traceback.ObjectFieldChecker
                        public final boolean check(ObjectField objectField2) {
                            Object obj = null;
                            int i5 = f1867 + 25;
                            f1862 = i5 % 128;
                            if (i5 % 2 != 0) {
                                boolean zEquals = objectField2.getField().getType().equals(String.class);
                                super.hashCode();
                                switch (zEquals ? (char) 0 : (char) 1) {
                                    case 1:
                                        return false;
                                }
                            }
                            if (!objectField2.getField().getType().equals(String.class)) {
                                return false;
                            }
                            if (objectField2.getValue() == null) {
                                return false;
                            }
                            int i6 = f1862 + 15;
                            f1867 = i6 % 128;
                            if (i6 % 2 != 0) {
                                switch (((String) objectField2.getValue()).startsWith(m1520(127, null, null, "\u0084\u0087\u0086\u0085\u0084\u0081\u0083\u0082\u0081").intern()) ? (char) 1 : (char) 0) {
                                    case 0:
                                        return false;
                                }
                            }
                            if (!((String) objectField2.getValue()).startsWith(m1520(75, null, null, "\u0084\u0087\u0086\u0085\u0084\u0081\u0083\u0082\u0081").intern())) {
                                return false;
                            }
                            int i7 = f1862 + 51;
                            f1867 = i7 % 128;
                            if (i7 % 2 != 0) {
                                return true;
                            }
                            int i8 = 18 / 0;
                            return true;
                        }

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static String m1520(int i5, String str4, int[] iArr, String str5) throws UnsupportedEncodingException {
                            byte[] bytes;
                            char[] charArray;
                            int length;
                            char[] cArr;
                            int i6 = 1;
                            int i7 = 0;
                            switch (str5 != null ? '6' : '3') {
                                case '3':
                                    bytes = str5;
                                    break;
                                default:
                                    bytes = str5.getBytes("ISO-8859-1");
                                    break;
                            }
                            byte[] bArr = bytes;
                            if (str4 != null) {
                                int i8 = f1867 + 31;
                                f1862 = i8 % 128;
                                switch (i8 % 2 != 0 ? '%' : '^') {
                                    case '%':
                                        charArray = str4.toCharArray();
                                        Object obj = null;
                                        super.hashCode();
                                        break;
                                    default:
                                        charArray = str4.toCharArray();
                                        break;
                                }
                            } else {
                                charArray = str4;
                            }
                            char[] cArr2 = charArray;
                            char[] cArr3 = f1863;
                            int i9 = f1864;
                            switch (f1866 ? '?' : (char) 6) {
                                case 6:
                                    if (!f1865) {
                                        int length2 = iArr.length;
                                        char[] cArr4 = new char[length2];
                                        while (i7 < length2) {
                                            int i10 = f1867 + 35;
                                            f1862 = i10 % 128;
                                            if (i10 % 2 != 0) {
                                                cArr4[i7] = (char) (cArr3[iArr[(length2 % 0) - i7] >>> i5] >>> i9);
                                                i7 += 63;
                                            } else {
                                                cArr4[i7] = (char) (cArr3[iArr[(length2 - 1) - i7] - i5] - i9);
                                                i7++;
                                            }
                                        }
                                        return new String(cArr4);
                                    }
                                    int length3 = cArr2.length;
                                    char[] cArr5 = new char[length3];
                                    int i11 = 0;
                                    while (true) {
                                        switch (i11 < length3 ? (char) 0 : (char) 1) {
                                            case 1:
                                                return new String(cArr5);
                                            default:
                                                cArr5[i11] = (char) (cArr3[cArr2[(length3 - 1) - i11] - i5] - i9);
                                                i11++;
                                                break;
                                        }
                                    }
                                    break;
                                default:
                                    int i12 = f1867 + 7;
                                    f1862 = i12 % 128;
                                    if (i12 % 2 != 0) {
                                        int length4 = bArr.length;
                                        cArr = new char[length4];
                                        length = length4;
                                    } else {
                                        length = bArr.length;
                                        cArr = new char[length];
                                        i6 = 0;
                                    }
                                    while (i6 < length) {
                                        int i13 = f1867 + 27;
                                        f1862 = i13 % 128;
                                        if (i13 % 2 != 0) {
                                        }
                                        cArr[i6] = (char) (cArr3[bArr[(length - 1) - i6] + i5] - i9);
                                        i6++;
                                    }
                                    return new String(cArr);
                            }
                        }
                    }, new FieldGetter() { // from class: com.soomla.traceback.integrations.admob.h.4
                        @Override // com.soomla.traceback.FieldGetter
                        public final Field[] get(Object obj) {
                            return h.this.getAgent().getFields(obj, true);
                        }
                    }, m1449(), 5);
                    if (objectField != null) {
                        i2 = f1839 + 55;
                        f1842 = i2 % 128;
                        if (i2 % 2 == 0) {
                            c = 1;
                        } else {
                            c = 0;
                        }
                        switch (c) {
                            case 1:
                                str3 = (String) objectField.getValue();
                                Object obj = null;
                                super.hashCode();
                                break;
                            default:
                                str3 = (String) objectField.getValue();
                                break;
                        }
                    } else {
                        hVar.getAgent().sendErrorForIntegration(m1516(34, (char) 0, 145).intern(), m1516(25, (char) 38785, 297).intern(), m1516(5, (char) 31845, 292).intern(), new RuntimeException(m1516(27, (char) 0, FetchService.ACTION_UPDATE_REQUEST_URL).intern()));
                        str3 = null;
                    }
                    fVar.m1478(str3);
                    i = f1842 + 49;
                    f1839 = i % 128;
                    if (i % 2 != 0) {
                        jSONObject2 = jSONObject3;
                        str = str2;
                    } else {
                        jSONObject2 = jSONObject3;
                        str = str2;
                    }
                } else {
                    jSONObject2 = jSONObject4;
                    str = strM1517;
                }
            } else {
                hVar.m1513(iHashCode);
                String strM1518 = hVar.m1517(view);
                JSONObject jSONObject5 = hVar.m1458(view);
                if (((f) hVar.getConnector()).m1477() == null) {
                    jSONObject3 = jSONObject5;
                    str2 = strM1518;
                    f fVar2 = (f) hVar.getConnector();
                    objectField = hVar.getAgent().getObjectField(view, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.admob.h.2

                        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                        private static int f1862;

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static char[] f1863;

                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static int f1864;

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static boolean f1865;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static boolean f1866;

                        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                        private static int f1867;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/h$2;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/h$2;-><clinit>()V");
                                safedk_h$2_clinit_addf32f926f0d76b3afc0b868d0ffafa();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/h$2;-><clinit>()V");
                            }
                        }

                        static void safedk_h$2_clinit_addf32f926f0d76b3afc0b868d0ffafa() {
                            f1862 = 0;
                            f1867 = 1;
                            f1863 = new char[]{246, 251, 258, 194, 264, 249, 256};
                            f1866 = true;
                            f1865 = true;
                            f1864 = 149;
                        }

                        @Override // com.soomla.traceback.ObjectFieldChecker
                        public final boolean check(ObjectField objectField2) {
                            Object obj2 = null;
                            int i5 = f1867 + 25;
                            f1862 = i5 % 128;
                            if (i5 % 2 != 0) {
                                boolean zEquals = objectField2.getField().getType().equals(String.class);
                                super.hashCode();
                                switch (zEquals ? (char) 0 : (char) 1) {
                                    case 1:
                                        return false;
                                }
                            }
                            if (!objectField2.getField().getType().equals(String.class)) {
                                return false;
                            }
                            if (objectField2.getValue() == null) {
                                return false;
                            }
                            int i6 = f1862 + 15;
                            f1867 = i6 % 128;
                            if (i6 % 2 != 0) {
                                switch (((String) objectField2.getValue()).startsWith(m1520(127, null, null, "\u0084\u0087\u0086\u0085\u0084\u0081\u0083\u0082\u0081").intern()) ? (char) 1 : (char) 0) {
                                    case 0:
                                        return false;
                                }
                            }
                            if (!((String) objectField2.getValue()).startsWith(m1520(75, null, null, "\u0084\u0087\u0086\u0085\u0084\u0081\u0083\u0082\u0081").intern())) {
                                return false;
                            }
                            int i7 = f1862 + 51;
                            f1867 = i7 % 128;
                            if (i7 % 2 != 0) {
                                return true;
                            }
                            int i8 = 18 / 0;
                            return true;
                        }

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static String m1520(int i5, String str4, int[] iArr, String str5) throws UnsupportedEncodingException {
                            byte[] bytes;
                            char[] charArray;
                            int length;
                            char[] cArr;
                            int i6 = 1;
                            int i7 = 0;
                            switch (str5 != null ? '6' : '3') {
                                case '3':
                                    bytes = str5;
                                    break;
                                default:
                                    bytes = str5.getBytes("ISO-8859-1");
                                    break;
                            }
                            byte[] bArr = bytes;
                            if (str4 != null) {
                                int i8 = f1867 + 31;
                                f1862 = i8 % 128;
                                switch (i8 % 2 != 0 ? '%' : '^') {
                                    case '%':
                                        charArray = str4.toCharArray();
                                        Object obj2 = null;
                                        super.hashCode();
                                        break;
                                    default:
                                        charArray = str4.toCharArray();
                                        break;
                                }
                            } else {
                                charArray = str4;
                            }
                            char[] cArr2 = charArray;
                            char[] cArr3 = f1863;
                            int i9 = f1864;
                            switch (f1866 ? '?' : (char) 6) {
                                case 6:
                                    if (!f1865) {
                                        int length2 = iArr.length;
                                        char[] cArr4 = new char[length2];
                                        while (i7 < length2) {
                                            int i10 = f1867 + 35;
                                            f1862 = i10 % 128;
                                            if (i10 % 2 != 0) {
                                                cArr4[i7] = (char) (cArr3[iArr[(length2 % 0) - i7] >>> i5] >>> i9);
                                                i7 += 63;
                                            } else {
                                                cArr4[i7] = (char) (cArr3[iArr[(length2 - 1) - i7] - i5] - i9);
                                                i7++;
                                            }
                                        }
                                        return new String(cArr4);
                                    }
                                    int length3 = cArr2.length;
                                    char[] cArr5 = new char[length3];
                                    int i11 = 0;
                                    while (true) {
                                        switch (i11 < length3 ? (char) 0 : (char) 1) {
                                            case 1:
                                                return new String(cArr5);
                                            default:
                                                cArr5[i11] = (char) (cArr3[cArr2[(length3 - 1) - i11] - i5] - i9);
                                                i11++;
                                                break;
                                        }
                                    }
                                    break;
                                default:
                                    int i12 = f1867 + 7;
                                    f1862 = i12 % 128;
                                    if (i12 % 2 != 0) {
                                        int length4 = bArr.length;
                                        cArr = new char[length4];
                                        length = length4;
                                    } else {
                                        length = bArr.length;
                                        cArr = new char[length];
                                        i6 = 0;
                                    }
                                    while (i6 < length) {
                                        int i13 = f1867 + 27;
                                        f1862 = i13 % 128;
                                        if (i13 % 2 != 0) {
                                        }
                                        cArr[i6] = (char) (cArr3[bArr[(length - 1) - i6] + i5] - i9);
                                        i6++;
                                    }
                                    return new String(cArr);
                            }
                        }
                    }, new FieldGetter() { // from class: com.soomla.traceback.integrations.admob.h.4
                        @Override // com.soomla.traceback.FieldGetter
                        public final Field[] get(Object obj2) {
                            return h.this.getAgent().getFields(obj2, true);
                        }
                    }, m1449(), 5);
                    if (objectField != null) {
                        i2 = f1839 + 55;
                        f1842 = i2 % 128;
                        if (i2 % 2 == 0) {
                            c = 1;
                        } else {
                            c = 0;
                        }
                        switch (c) {
                            case 1:
                                str3 = (String) objectField.getValue();
                                Object obj2 = null;
                                super.hashCode();
                                break;
                            default:
                                str3 = (String) objectField.getValue();
                                break;
                        }
                    } else {
                        hVar.getAgent().sendErrorForIntegration(m1516(34, (char) 0, 145).intern(), m1516(25, (char) 38785, 297).intern(), m1516(5, (char) 31845, 292).intern(), new RuntimeException(m1516(27, (char) 0, FetchService.ACTION_UPDATE_REQUEST_URL).intern()));
                        str3 = null;
                    }
                    fVar2.m1478(str3);
                    i = f1842 + 49;
                    f1839 = i % 128;
                    if (i % 2 != 0) {
                        jSONObject2 = jSONObject3;
                        str = str2;
                    } else {
                        jSONObject2 = jSONObject3;
                        str = str2;
                    }
                } else {
                    jSONObject2 = jSONObject5;
                    str = strM1518;
                }
            }
            final int i5 = iHashCode;
            hVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.admob.h.10
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    if (!h.this.getAgent().isViewVisible(view)) {
                        h.this.getAgent().setupFrameListener(new FrameListener() { // from class: com.soomla.traceback.integrations.admob.h.10.3
                            @Override // com.soomla.traceback.FrameListener
                            public final void onFrameChanged() {
                                if (view.getParent() == null) {
                                    h.m1507(h.this, i5);
                                    h.this.getAgent().removeFrameListener(this);
                                } else if (h.this.getAgent().isViewVisible(view)) {
                                    h.m1514(h.this, jSONObject, str, jSONObjectM1509, jSONObject2);
                                    h.this.getAgent().removeFrameListener(this);
                                }
                            }
                        });
                    } else {
                        h.m1514(h.this, jSONObject, str, jSONObjectM1509, jSONObject2);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ CallbackSafeRunnable m1511(h hVar, final JSONObject jSONObject, final View view) {
        CallbackSafeRunnable callbackSafeRunnable = new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.admob.h.7

            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private WeakReference<View> f1877;

            {
                this.f1877 = new WeakReference<>(view);
            }

            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                View view2 = this.f1877.get();
                if (view2 != null) {
                    h.m1508(h.this, h.this.EVENT_AD_CLICKED, jSONObject, h.m1512(h.this, view2), h.m1498(h.this, view2), h.this.m1458(view2));
                }
            }
        };
        int i = f1842 + 49;
        f1839 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object obj = null;
                super.hashCode();
            case 0:
                return callbackSafeRunnable;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1502(h hVar, NativeAppInstallAdView nativeAppInstallAdView, CallbackSafeRunnable callbackSafeRunnable) {
        int i = f1842 + 123;
        f1839 = i % 128;
        if (i % 2 != 0) {
        }
        hVar.m1501(safedk_NativeAppInstallAdView_getCallToActionView_32cf96a56db98ea8c9bcb20a7ec8ec86(nativeAppInstallAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeAppInstallAdView_getBodyView_a9ca0c814e775414d822922ac5464067(nativeAppInstallAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeAppInstallAdView_getHeadlineView_726ccd8e134443233ded73bc45c0fde4(nativeAppInstallAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeAppInstallAdView_getIconView_a4974fbf254ac6ca4e9936ad6757f876(nativeAppInstallAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeAppInstallAdView_getImageView_703372c3f5831fbb506052040e3b1848(nativeAppInstallAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeAppInstallAdView_getMediaView_fa1616ba792ed12b8cd164227301c20e(nativeAppInstallAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeAppInstallAdView_getPriceView_2769749db7755a0159d5a18822b9263c(nativeAppInstallAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeAppInstallAdView_getStoreView_f3d9c6db07a9155cb5632f706c7d7060(nativeAppInstallAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeAppInstallAdView_getStarRatingView_ee43c0f128c836653818d066a1a356d6(nativeAppInstallAdView), callbackSafeRunnable);
        int i2 = f1842 + 123;
        f1839 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1503(h hVar, NativeContentAdView nativeContentAdView, CallbackSafeRunnable callbackSafeRunnable) {
        int i = f1839 + 103;
        f1842 = i % 128;
        if (i % 2 == 0) {
        }
        hVar.m1501(safedk_NativeContentAdView_getCallToActionView_132caed176fb01ff47512792f143406c(nativeContentAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeContentAdView_getBodyView_aa7830772bc709f3e1fe46f0362d0e56(nativeContentAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeContentAdView_getHeadlineView_2dfa4dde027b0b22409dc61b87983680(nativeContentAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeContentAdView_getLogoView_c6585ebcd5587b1fb5658331f5742132(nativeContentAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeContentAdView_getImageView_5153aeb43cb1db84d58742fe6ec58f31(nativeContentAdView), callbackSafeRunnable);
        hVar.m1501(safedk_NativeContentAdView_getAdvertiserView_45976872b028c324e0f48271820ffb65(nativeContentAdView), callbackSafeRunnable);
        try {
            hVar.m1501(safedk_NativeContentAdView_getMediaView_2e08da3b5a8baf4eb384a6831b0ec080(nativeContentAdView), callbackSafeRunnable);
            int i2 = f1842 + 17;
            f1839 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1504(h hVar, UnifiedNativeAdView unifiedNativeAdView, CallbackSafeRunnable callbackSafeRunnable) {
        int i = f1839 + 55;
        f1842 = i % 128;
        if (i % 2 == 0) {
        }
        hVar.m1501(safedk_UnifiedNativeAdView_getCallToActionView_58b56c01307aaa7e2db1cf99c36db051(unifiedNativeAdView), callbackSafeRunnable);
        hVar.m1501(safedk_UnifiedNativeAdView_getBodyView_94bf1335c56613edba84b58c7cdc026d(unifiedNativeAdView), callbackSafeRunnable);
        hVar.m1501(safedk_UnifiedNativeAdView_getHeadlineView_4f5d091817b564b90cc3bdbcd7b07863(unifiedNativeAdView), callbackSafeRunnable);
        hVar.m1501(safedk_UnifiedNativeAdView_getIconView_be8641ee87b89f30605c44967a79baf9(unifiedNativeAdView), callbackSafeRunnable);
        hVar.m1501(safedk_UnifiedNativeAdView_getImageView_01a5c2add7a5a6c4dcc4846be028b985(unifiedNativeAdView), callbackSafeRunnable);
        hVar.m1501(safedk_UnifiedNativeAdView_getMediaView_e96e11fa3e42364821af0ac6d70192b1(unifiedNativeAdView), callbackSafeRunnable);
        hVar.m1501(safedk_UnifiedNativeAdView_getPriceView_30fc7d02072b4e8453eacd668bad67ab(unifiedNativeAdView), callbackSafeRunnable);
        hVar.m1501(safedk_UnifiedNativeAdView_getStoreView_e4e2e12210cf4ddf734a68f15423c0ae(unifiedNativeAdView), callbackSafeRunnable);
        hVar.m1501(safedk_UnifiedNativeAdView_getStarRatingView_c205a9b4e91403eb8b3b3c43cfe3cb12(unifiedNativeAdView), callbackSafeRunnable);
        hVar.m1501(safedk_UnifiedNativeAdView_getAdvertiserView_f6d55a1de52ed766153322e585c2065b(unifiedNativeAdView), callbackSafeRunnable);
        int i2 = f1839 + 105;
        f1842 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1514(h hVar, JSONObject jSONObject, String str, JSONObject jSONObject2, JSONObject jSONObject3) {
        int i = f1839 + 63;
        f1842 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                hVar.m1519(hVar.EVENT_AD_DISPLAYED, jSONObject, str, jSONObject2, jSONObject3);
                Object obj = null;
                super.hashCode();
                break;
            default:
                hVar.m1519(hVar.EVENT_AD_DISPLAYED, jSONObject, str, jSONObject2, jSONObject3);
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1515(h hVar, JSONObject jSONObject, JSONObject jSONObject2) {
        int iHashCode = 0;
        int i = f1839 + 87;
        f1842 = i % 128;
        if (i % 2 == 0) {
        }
        switch (jSONObject2 != null ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                iHashCode = jSONObject2.hashCode();
                break;
        }
        try {
            switch (iHashCode != 0 ? 'Q' : (char) 30) {
                case 'Q':
                    int i2 = f1842 + 107;
                    f1839 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    jSONObject.put(hVar.EVENT_KEY_AD_HASH, Integer.toHexString(iHashCode));
                    break;
                default:
                    jSONObject.put(m1516(5, (char) 0, 211).intern(), false);
                    int i3 = f1839 + 25;
                    f1842 = i3 % 128;
                    switch (i3 % 2 == 0 ? '=' : 'D') {
                        case 'D':
                            break;
                        default:
                            int i4 = 85 / 0;
                            break;
                    }
                    break;
            }
        } catch (JSONException e) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1516(int i, char c, int i2) {
        char[] cArr;
        int i3 = f1842 + 73;
        f1839 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                cArr = new char[i];
                break;
            default:
                cArr = new char[i];
                break;
        }
        int i4 = 0;
        while (true) {
            switch (i4 < i ? (char) 0 : (char) 1) {
                case 0:
                    cArr[i4] = (char) ((((long) f1841[i2 + i4]) ^ (((long) i4) * f1840)) ^ ((long) c));
                    i4++;
                    break;
                default:
                    String str = new String(cArr);
                    int i5 = f1842 + 105;
                    f1839 = i5 % 128;
                    if (i5 % 2 != 0) {
                    }
                    return str;
            }
        }
    }
}
