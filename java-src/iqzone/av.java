package iqzone;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.support.v4.app.ActivityCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.MediaView;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.NativeAdView;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.ads.formats.NativeAppInstallAdView;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.ads.formats.NativeContentAdView;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.p002iqzone.android.context.module.admob.AdMobRefreshedBannerAd;
import com.p002iqzone.android_lib.R;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.tonyodev.fetch.FetchService;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdMobRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class av implements aa {
    public static Set<WeakReference<ay>> a;
    private static final Logger b = null;
    private static Activity c;
    private static boolean j;
    private static final Object k = null;
    private final Context d;
    private final fj e;
    private final x f;
    private final NativeAppInstallAdView g;
    private final NativeContentAdView h;
    private boolean i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/av;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/av;-><clinit>()V");
            safedk_av_clinit_1b2215fbe19c849fc8c8fd5b93462c8a();
            startTimeStats.stopMeasure("Liqzone/av;-><clinit>()V");
        }
    }

    public static AdLoader safedk_AdLoader$Builder_build_a56ca4549f38d47222ddecc197f5a873(AdLoader.Builder p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->build()Lcom/google/android/gms/ads/AdLoader;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->build()Lcom/google/android/gms/ads/AdLoader;");
        AdLoader adLoaderBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->build()Lcom/google/android/gms/ads/AdLoader;");
        return adLoaderBuild;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_forAppInstallAd_73ab15f37e06ab8639e0bf3363616c4b(AdLoader.Builder p0, NativeAppInstallAd.OnAppInstallAdLoadedListener p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->forAppInstallAd(Lcom/google/android/gms/ads/formats/NativeAppInstallAd$OnAppInstallAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->forAppInstallAd(Lcom/google/android/gms/ads/formats/NativeAppInstallAd$OnAppInstallAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        AdLoader.Builder builderForAppInstallAd = p0.forAppInstallAd(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->forAppInstallAd(Lcom/google/android/gms/ads/formats/NativeAppInstallAd$OnAppInstallAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        return builderForAppInstallAd;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_forContentAd_f2eedc0d24372021becb84326cbcf1eb(AdLoader.Builder p0, NativeContentAd.OnContentAdLoadedListener p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->forContentAd(Lcom/google/android/gms/ads/formats/NativeContentAd$OnContentAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->forContentAd(Lcom/google/android/gms/ads/formats/NativeContentAd$OnContentAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        AdLoader.Builder builderForContentAd = p0.forContentAd(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->forContentAd(Lcom/google/android/gms/ads/formats/NativeContentAd$OnContentAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        return builderForContentAd;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_init_68b7e82c988d49bb0c595f7f527b88e3(Context p0, String p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        AdLoader.Builder builder = new AdLoader.Builder(p0, p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        return builder;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_withAdListener_40bff3c695115622e72e8bde9b39b20c(AdLoader.Builder p0, AdListener p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->withAdListener(Lcom/google/android/gms/ads/AdListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->withAdListener(Lcom/google/android/gms/ads/AdListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        AdLoader.Builder builderWithAdListener = p0.withAdListener(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->withAdListener(Lcom/google/android/gms/ads/AdListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        return builderWithAdListener;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_withNativeAdOptions_998e89978f9674b6f56b3198cfbc4d35(AdLoader.Builder p0, NativeAdOptions p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->withNativeAdOptions(Lcom/google/android/gms/ads/formats/NativeAdOptions;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->withNativeAdOptions(Lcom/google/android/gms/ads/formats/NativeAdOptions;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        AdLoader.Builder builderWithNativeAdOptions = p0.withNativeAdOptions(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->withNativeAdOptions(Lcom/google/android/gms/ads/formats/NativeAdOptions;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        return builderWithNativeAdOptions;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_addTestDevice_7d9116070cf0a27b9193644be11fba16(AdRequest.Builder p0, String p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->addTestDevice(Ljava/lang/String;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->addTestDevice(Ljava/lang/String;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder builderAddTestDevice = p0.addTestDevice(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->addTestDevice(Ljava/lang/String;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return builderAddTestDevice;
    }

    public static AdRequest safedk_AdRequest$Builder_build_11fc242c8d745965dc8e562c52f60c87(AdRequest.Builder p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;");
        AdRequest adRequestBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;");
        return adRequestBuild;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_init_39e01fc996dff7690b1f72596c583184() {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V");
        AdRequest.Builder builder = new AdRequest.Builder();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V");
        return builder;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_setBirthday_5ce39a7c60d3fb320f8ab5d3ae5be4d3(AdRequest.Builder p0, Date p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->setBirthday(Ljava/util/Date;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->setBirthday(Ljava/util/Date;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder birthday = p0.setBirthday(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->setBirthday(Ljava/util/Date;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return birthday;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_setGender_36e178a9df6377bae05df7cd7707c17f(AdRequest.Builder p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->setGender(I)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->setGender(I)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder gender = p0.setGender(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->setGender(I)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return gender;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_setIsDesignedForFamilies_a47968ec783de672869dfddde70bf241(AdRequest.Builder p0, boolean p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->setIsDesignedForFamilies(Z)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->setIsDesignedForFamilies(Z)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder isDesignedForFamilies = p0.setIsDesignedForFamilies(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->setIsDesignedForFamilies(Z)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return isDesignedForFamilies;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_setLocation_f942caad7dcc5b0361e6d4983fd35f82(AdRequest.Builder p0, Location p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->setLocation(Landroid/location/Location;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->setLocation(Landroid/location/Location;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder location = p0.setLocation(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->setLocation(Landroid/location/Location;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return location;
    }

    public static AdSize safedk_AdSize_init_70cd6e79887e7406671921a0d1403d42(int p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdSize;-><init>(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdSize;-><init>(II)V");
        AdSize adSize = new AdSize(p0, p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdSize;-><init>(II)V");
        return adSize;
    }

    public static void safedk_AdView_setAdListener_a438c40ab60420c2b347b47adf8edb3c(AdView p0, AdListener p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
            p0.setAdListener(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
        }
    }

    public static void safedk_AdView_setAdSize_ac6b2c34801dc4f4b0a202ee50cdf98c(AdView p0, AdSize p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
            p0.setAdSize(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
        }
    }

    public static void safedk_AdView_setAdUnitId_2726da161410df04918f7897ba47dfb9(AdView p0, String p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->setAdUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdView;->setAdUnitId(Ljava/lang/String;)V");
            p0.setAdUnitId(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdUnitId(Ljava/lang/String;)V");
        }
    }

    public static void safedk_MediaView_setVisibility_5333ce4abea85516ecddc7bceabc810b(MediaView p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/MediaView;->setVisibility(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/MediaView;->setVisibility(I)V");
            p0.setVisibility(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/MediaView;->setVisibility(I)V");
        }
    }

    public static Drawable safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(NativeAd.Image p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (Drawable) DexBridge.generateEmptyObject("Landroid/graphics/drawable/Drawable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
        Drawable drawable = p0.getDrawable();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
        return drawable;
    }

    public static NativeAdOptions safedk_NativeAdOptions$Builder_build_999346b5dbd403a335f3d122becdd644(NativeAdOptions.Builder p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->build()Lcom/google/android/gms/ads/formats/NativeAdOptions;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->build()Lcom/google/android/gms/ads/formats/NativeAdOptions;");
        NativeAdOptions nativeAdOptionsBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->build()Lcom/google/android/gms/ads/formats/NativeAdOptions;");
        return nativeAdOptionsBuild;
    }

    public static NativeAdOptions.Builder safedk_NativeAdOptions$Builder_init_60b5fba86b24ea157a289c3af8480828() {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;-><init>()V");
        NativeAdOptions.Builder builder = new NativeAdOptions.Builder();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;-><init>()V");
        return builder;
    }

    public static NativeAdOptions.Builder safedk_NativeAdOptions$Builder_setImageOrientation_1edcea8996d042b5d34dcd23cd699836(NativeAdOptions.Builder p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->setImageOrientation(I)Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->setImageOrientation(I)Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;");
        NativeAdOptions.Builder imageOrientation = p0.setImageOrientation(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->setImageOrientation(I)Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;");
        return imageOrientation;
    }

    public static View safedk_NativeAppInstallAdView_findViewById_92fabfd003401d31a79ae26050277240(NativeAppInstallAdView p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->findViewById(I)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->findViewById(I)Landroid/view/View;");
        View viewFindViewById = p0.findViewById(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->findViewById(I)Landroid/view/View;");
        return viewFindViewById;
    }

    public static View safedk_NativeAppInstallAdView_findViewById_e05d5cb53125c3d1afe172bc9ffdcd95(NativeAppInstallAdView p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->findViewById(I)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new MediaView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->findViewById(I)Landroid/view/View;");
        View viewFindViewById = p0.findViewById(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->findViewById(I)Landroid/view/View;");
        return viewFindViewById;
    }

    public static View safedk_NativeAppInstallAdView_findViewById_fb799cb26c69f31ef24b4a4256df0cef(NativeAppInstallAdView p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->findViewById(I)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->findViewById(I)Landroid/view/View;");
        View viewFindViewById = p0.findViewById(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->findViewById(I)Landroid/view/View;");
        return viewFindViewById;
    }

    public static View safedk_NativeAppInstallAdView_getBodyView_0da5e36300857ef77a55fa5e0f9a2593(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getBodyView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getBodyView()Landroid/view/View;");
        View bodyView = p0.getBodyView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getBodyView()Landroid/view/View;");
        return bodyView;
    }

    public static View safedk_NativeAppInstallAdView_getCallToActionView_1f3b73601d8a44160c9746a1422851f4(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getCallToActionView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new Button(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getCallToActionView()Landroid/view/View;");
        View callToActionView = p0.getCallToActionView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getCallToActionView()Landroid/view/View;");
        return callToActionView;
    }

    public static View safedk_NativeAppInstallAdView_getHeadlineView_648fe286eeaa58166661c53002c4974f(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getHeadlineView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getHeadlineView()Landroid/view/View;");
        View headlineView = p0.getHeadlineView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getHeadlineView()Landroid/view/View;");
        return headlineView;
    }

    public static View safedk_NativeAppInstallAdView_getIconView_5972b774256e8a62fe6a43b6c876059b(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getIconView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getIconView()Landroid/view/View;");
        View iconView = p0.getIconView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getIconView()Landroid/view/View;");
        return iconView;
    }

    public static View safedk_NativeAppInstallAdView_getPriceView_2769749db7755a0159d5a18822b9263c(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        View priceView = p0.getPriceView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        return priceView;
    }

    public static View safedk_NativeAppInstallAdView_getPriceView_9244024beb81cf5c9ead21047f12cdfa(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        View priceView = p0.getPriceView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getPriceView()Landroid/view/View;");
        return priceView;
    }

    public static View safedk_NativeAppInstallAdView_getStarRatingView_7264022f7aab63b201d29cc165b478ef(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new RatingBar(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        View starRatingView = p0.getStarRatingView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        return starRatingView;
    }

    public static View safedk_NativeAppInstallAdView_getStarRatingView_ee43c0f128c836653818d066a1a356d6(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        View starRatingView = p0.getStarRatingView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStarRatingView()Landroid/view/View;");
        return starRatingView;
    }

    public static View safedk_NativeAppInstallAdView_getStoreView_67842f9006a8036f6e09d441eb695245(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        View storeView = p0.getStoreView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        return storeView;
    }

    public static View safedk_NativeAppInstallAdView_getStoreView_f3d9c6db07a9155cb5632f706c7d7060(NativeAppInstallAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        View storeView = p0.getStoreView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->getStoreView()Landroid/view/View;");
        return storeView;
    }

    public static void safedk_NativeAppInstallAdView_setBodyView_4168cf68c9d1a63456d348ba6615963e(NativeAppInstallAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setBodyView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setBodyView(Landroid/view/View;)V");
            p0.setBodyView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setBodyView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeAppInstallAdView_setCallToActionView_39c1080506ab8f1cea1666549343e4de(NativeAppInstallAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setCallToActionView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setCallToActionView(Landroid/view/View;)V");
            p0.setCallToActionView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setCallToActionView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeAppInstallAdView_setHeadlineView_d420da5635663e4dfe8e19d9901fb0b2(NativeAppInstallAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setHeadlineView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setHeadlineView(Landroid/view/View;)V");
            p0.setHeadlineView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setHeadlineView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeAppInstallAdView_setIconView_2574daba02005356bfd790206332cb47(NativeAppInstallAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setIconView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setIconView(Landroid/view/View;)V");
            p0.setIconView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setIconView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeAppInstallAdView_setImageView_38d3be6b6ec6aef2ce757059afd46eaf(NativeAppInstallAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setImageView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setImageView(Landroid/view/View;)V");
            p0.setImageView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setImageView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeAppInstallAdView_setMediaView_1694b0f942d345041e7ebe0bf2aced5d(NativeAppInstallAdView p0, MediaView p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
            p0.setMediaView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setMediaView(Lcom/google/android/gms/ads/formats/MediaView;)V");
        }
    }

    public static void safedk_NativeAppInstallAdView_setNativeAd_96f6b17a32cac12742525d23698911d5(NativeAppInstallAdView p0, NativeAd p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
            p0.setNativeAd(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        }
    }

    public static void safedk_NativeAppInstallAdView_setPriceView_b6d6e662a4f4f1f952219ce36caf42d3(NativeAppInstallAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setPriceView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setPriceView(Landroid/view/View;)V");
            p0.setPriceView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setPriceView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeAppInstallAdView_setStarRatingView_680d9bd36cebf99c42d65f0dd8723e8a(NativeAppInstallAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStarRatingView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStarRatingView(Landroid/view/View;)V");
            p0.setStarRatingView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStarRatingView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeAppInstallAdView_setStoreView_9f169962e8e42aa71f85ce4bf5261707(NativeAppInstallAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStoreView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStoreView(Landroid/view/View;)V");
            p0.setStoreView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setStoreView(Landroid/view/View;)V");
        }
    }

    public static CharSequence safedk_NativeAppInstallAd_getBody_bf973e8adfd6619c2d3c8cfec32c4cd9(NativeAppInstallAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getBody()Ljava/lang/CharSequence;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getBody()Ljava/lang/CharSequence;");
        CharSequence body = p0.getBody();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getBody()Ljava/lang/CharSequence;");
        return body;
    }

    public static CharSequence safedk_NativeAppInstallAd_getCallToAction_8c0d6cbf95aeb07cc9f7a908e44bf523(NativeAppInstallAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getCallToAction()Ljava/lang/CharSequence;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getCallToAction()Ljava/lang/CharSequence;");
        CharSequence callToAction = p0.getCallToAction();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getCallToAction()Ljava/lang/CharSequence;");
        return callToAction;
    }

    public static CharSequence safedk_NativeAppInstallAd_getHeadline_eea8cb2b672a919f91a180265deab401(NativeAppInstallAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getHeadline()Ljava/lang/CharSequence;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getHeadline()Ljava/lang/CharSequence;");
        CharSequence headline = p0.getHeadline();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getHeadline()Ljava/lang/CharSequence;");
        return headline;
    }

    public static NativeAd.Image safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(NativeAppInstallAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getIcon()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getIcon()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
        NativeAd.Image icon = p0.getIcon();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getIcon()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
        return icon;
    }

    public static List safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(NativeAppInstallAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getImages()Ljava/util/List;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getImages()Ljava/util/List;");
        List<NativeAd.Image> images = p0.getImages();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getImages()Ljava/util/List;");
        return images;
    }

    public static CharSequence safedk_NativeAppInstallAd_getPrice_4b16ca34ccb3b2aaab9ebf32c3f664e8(NativeAppInstallAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getPrice()Ljava/lang/CharSequence;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getPrice()Ljava/lang/CharSequence;");
        CharSequence price = p0.getPrice();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getPrice()Ljava/lang/CharSequence;");
        return price;
    }

    public static Double safedk_NativeAppInstallAd_getStarRating_e944ceabe03d4bf8c0319604e8b22b59(NativeAppInstallAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStarRating()Ljava/lang/Double;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (Double) DexBridge.generateEmptyObject("Ljava/lang/Double;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStarRating()Ljava/lang/Double;");
        Double starRating = p0.getStarRating();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStarRating()Ljava/lang/Double;");
        return starRating;
    }

    public static CharSequence safedk_NativeAppInstallAd_getStore_ff6a2f742b0ef8b2a5329a52933ab99f(NativeAppInstallAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStore()Ljava/lang/CharSequence;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStore()Ljava/lang/CharSequence;");
        CharSequence store = p0.getStore();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStore()Ljava/lang/CharSequence;");
        return store;
    }

    public static VideoController safedk_NativeAppInstallAd_getVideoController_df3de96df955b13cc626706cd9a684c5(NativeAppInstallAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        VideoController videoController = p0.getVideoController();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
        return videoController;
    }

    public static View safedk_NativeContentAdView_findViewById_e67c60c76161c01c34c6f8f29b7b4784(NativeContentAdView p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->findViewById(I)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->findViewById(I)Landroid/view/View;");
        View viewFindViewById = p0.findViewById(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->findViewById(I)Landroid/view/View;");
        return viewFindViewById;
    }

    public static View safedk_NativeContentAdView_getAdvertiserView_d483ab958c6c59f1a253d6f2b8a49085(NativeContentAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getAdvertiserView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getAdvertiserView()Landroid/view/View;");
        View advertiserView = p0.getAdvertiserView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getAdvertiserView()Landroid/view/View;");
        return advertiserView;
    }

    public static View safedk_NativeContentAdView_getBodyView_67ba1b486ae1b57d6bee2ea749aed4c8(NativeContentAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getBodyView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getBodyView()Landroid/view/View;");
        View bodyView = p0.getBodyView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getBodyView()Landroid/view/View;");
        return bodyView;
    }

    public static View safedk_NativeContentAdView_getCallToActionView_0134ecd9171124030019f2f2516d6c7e(NativeContentAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getCallToActionView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getCallToActionView()Landroid/view/View;");
        View callToActionView = p0.getCallToActionView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getCallToActionView()Landroid/view/View;");
        return callToActionView;
    }

    public static View safedk_NativeContentAdView_getHeadlineView_89a6a6f685e05083454f15d0539be830(NativeContentAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getHeadlineView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getHeadlineView()Landroid/view/View;");
        View headlineView = p0.getHeadlineView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getHeadlineView()Landroid/view/View;");
        return headlineView;
    }

    public static View safedk_NativeContentAdView_getImageView_ae244ce799607183e2203d6ecda5277d(NativeContentAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getImageView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getImageView()Landroid/view/View;");
        View imageView = p0.getImageView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getImageView()Landroid/view/View;");
        return imageView;
    }

    public static View safedk_NativeContentAdView_getLogoView_b70a1f4eef5d87a8627d4604d3ed060e(NativeContentAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        View logoView = p0.getLogoView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        return logoView;
    }

    public static View safedk_NativeContentAdView_getLogoView_c6585ebcd5587b1fb5658331f5742132(NativeContentAdView p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        View logoView = p0.getLogoView();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->getLogoView()Landroid/view/View;");
        return logoView;
    }

    public static void safedk_NativeContentAdView_setAdvertiserView_99749ede76a08cebf5ccfbba81ffc06a(NativeContentAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setAdvertiserView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setAdvertiserView(Landroid/view/View;)V");
            p0.setAdvertiserView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setAdvertiserView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeContentAdView_setBodyView_022e9c5a07606546c6b3ea1e2ad6fa59(NativeContentAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setBodyView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setBodyView(Landroid/view/View;)V");
            p0.setBodyView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setBodyView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeContentAdView_setCallToActionView_b9e6a64b2be0dbc48590722aa7687b6e(NativeContentAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setCallToActionView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setCallToActionView(Landroid/view/View;)V");
            p0.setCallToActionView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setCallToActionView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeContentAdView_setHeadlineView_06a4b1291a133a6333db9f0f99514209(NativeContentAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setHeadlineView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setHeadlineView(Landroid/view/View;)V");
            p0.setHeadlineView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setHeadlineView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeContentAdView_setImageView_6644ed905c92fdc7ad0d40583c638314(NativeContentAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setImageView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setImageView(Landroid/view/View;)V");
            p0.setImageView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setImageView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeContentAdView_setLogoView_d8d75b4de51bc50eb2c3b052eea96630(NativeContentAdView p0, View p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setLogoView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setLogoView(Landroid/view/View;)V");
            p0.setLogoView(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setLogoView(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeContentAdView_setNativeAd_3b0e43348350de6d275cb6e08d4d9762(NativeContentAdView p0, NativeAd p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
            p0.setNativeAd(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        }
    }

    public static CharSequence safedk_NativeContentAd_getAdvertiser_8e7200ab24345d08d3760cd38f0677a9(NativeContentAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getAdvertiser()Ljava/lang/CharSequence;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getAdvertiser()Ljava/lang/CharSequence;");
        CharSequence advertiser = p0.getAdvertiser();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getAdvertiser()Ljava/lang/CharSequence;");
        return advertiser;
    }

    public static CharSequence safedk_NativeContentAd_getBody_fe2f25fc58881d4c140aa930a160a25b(NativeContentAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getBody()Ljava/lang/CharSequence;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getBody()Ljava/lang/CharSequence;");
        CharSequence body = p0.getBody();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getBody()Ljava/lang/CharSequence;");
        return body;
    }

    public static CharSequence safedk_NativeContentAd_getCallToAction_aa6a219958ec726bcb295c920c9c8142(NativeContentAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getCallToAction()Ljava/lang/CharSequence;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getCallToAction()Ljava/lang/CharSequence;");
        CharSequence callToAction = p0.getCallToAction();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getCallToAction()Ljava/lang/CharSequence;");
        return callToAction;
    }

    public static CharSequence safedk_NativeContentAd_getHeadline_863c6824f021501e4763ba2a49df8dd7(NativeContentAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getHeadline()Ljava/lang/CharSequence;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getHeadline()Ljava/lang/CharSequence;");
        CharSequence headline = p0.getHeadline();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getHeadline()Ljava/lang/CharSequence;");
        return headline;
    }

    public static List safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(NativeContentAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getImages()Ljava/util/List;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getImages()Ljava/util/List;");
        List<NativeAd.Image> images = p0.getImages();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getImages()Ljava/util/List;");
        return images;
    }

    public static NativeAd.Image safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(NativeContentAd p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getLogo()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getLogo()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
        NativeAd.Image logo = p0.getLogo();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getLogo()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
        return logo;
    }

    public static float safedk_VideoController_getAspectRatio_62ea28e70ecef19763daebad884dd714(VideoController p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/VideoController;->getAspectRatio()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/VideoController;->getAspectRatio()F");
        float aspectRatio = p0.getAspectRatio();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/VideoController;->getAspectRatio()F");
        return aspectRatio;
    }

    public static boolean safedk_VideoController_hasVideoContent_1ef6251a0f144c65c65d52cb0c8bf07f(VideoController p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/VideoController;->hasVideoContent()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/VideoController;->hasVideoContent()Z");
        boolean zHasVideoContent = p0.hasVideoContent();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/VideoController;->hasVideoContent()Z");
        return zHasVideoContent;
    }

    public static void safedk_VideoController_setVideoLifecycleCallbacks_d85abe3a37b71aee144dc124935cf61f(VideoController p0, VideoController.VideoLifecycleCallbacks p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/VideoController;->setVideoLifecycleCallbacks(Lcom/google/android/gms/ads/VideoController$VideoLifecycleCallbacks;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/VideoController;->setVideoLifecycleCallbacks(Lcom/google/android/gms/ads/VideoController$VideoLifecycleCallbacks;)V");
            p0.setVideoLifecycleCallbacks(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/VideoController;->setVideoLifecycleCallbacks(Lcom/google/android/gms/ads/VideoController$VideoLifecycleCallbacks;)V");
        }
    }

    public static AdSize safedk_getSField_AdSize_BANNER_fe70baacd7a9866a3214e552896b407e() {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: SField> Lcom/google/android/gms/ads/AdSize;->BANNER:Lcom/google/android/gms/ads/AdSize;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdSize;->BANNER:Lcom/google/android/gms/ads/AdSize;");
        AdSize adSize = AdSize.BANNER;
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdSize;->BANNER:Lcom/google/android/gms/ads/AdSize;");
        return adSize;
    }

    public static AdSize safedk_getSField_AdSize_MEDIUM_RECTANGLE_0eb1d1f22b0ab2e7085eefa97ee186ff() {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: SField> Lcom/google/android/gms/ads/AdSize;->MEDIUM_RECTANGLE:Lcom/google/android/gms/ads/AdSize;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdSize;->MEDIUM_RECTANGLE:Lcom/google/android/gms/ads/AdSize;");
        AdSize adSize = AdSize.MEDIUM_RECTANGLE;
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdSize;->MEDIUM_RECTANGLE:Lcom/google/android/gms/ads/AdSize;");
        return adSize;
    }

    static void safedk_av_clinit_1b2215fbe19c849fc8c8fd5b93462c8a() {
        b = LoggerFactory.getLogger(av.class);
        a = new HashSet();
        k = new Object();
    }

    public av(Context context, fj iQzoneContext, x controlObject) {
        this.f = controlObject;
        this.d = context;
        this.e = iQzoneContext;
        this.g = (NativeAppInstallAdView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.ad_app_install, (ViewGroup) null);
        this.h = (NativeContentAdView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.ad_content, (ViewGroup) null);
    }

    public static synchronized void a(Activity activity) {
        synchronized (k) {
            try {
                c = activity;
                synchronized (a) {
                    Set<WeakReference<ay>> toRemove = new HashSet<>();
                    for (WeakReference<ay> weakSession : a) {
                        ay sessionizer = weakSession.get();
                        if (sessionizer == null) {
                            toRemove.add(weakSession);
                        } else if (activity != null && sessionizer != null) {
                            sessionizer.b(activity);
                        } else {
                            b.debug("YuMe activity null");
                            if (sessionizer != null) {
                                sessionizer.e();
                            }
                        }
                    }
                    a.removeAll(toRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Map<String, String> b(String magicString) {
        b.info("parsing params " + magicString);
        Map<String, String> returnVals = new HashMap<>();
        String[] split = magicString.split(";");
        for (String splitItem : split) {
            if (splitItem.contains(Constants.RequestParameters.EQUAL)) {
                String[] splitAgain = splitItem.split(Constants.RequestParameters.EQUAL);
                String key = splitAgain[0];
                String value = splitAgain[1];
                returnVals.put(key, value);
                b.debug("key = " + key);
                b.debug("value = " + value);
            }
        }
        return returnVals;
    }

    @Override // iqzone.aa
    public ad a(v adSpec, Map<String, String> systemParams) {
        long timeout;
        boolean ignoreLayout;
        int adWidth;
        int adHeight;
        try {
            fq terminationType = this.f.a().b();
            Map<String, String> parsedParams = b(terminationType.e());
            String APP_ID = parsedParams.get("ADMOB_APP_ID");
            if (!j) {
                j = true;
            }
            this.i = parsedParams.get("TEST_MODE") != null && parsedParams.get("TEST_MODE").equalsIgnoreCase("true");
            String skipLess = parsedParams.get("SKIP_VERSIONS_LESS_THAN");
            if (skipLess == null) {
                skipLess = "15";
            }
            boolean bannerMode = false;
            String bannerModeString = parsedParams.get("BANNER_MODE");
            if (bannerModeString != null) {
                bannerMode = Boolean.parseBoolean(bannerModeString);
            }
            boolean nativeMode = false;
            String nativeModeString = parsedParams.get("NATIVE_MODE");
            if (nativeModeString != null) {
                nativeMode = Boolean.parseBoolean(nativeModeString);
            }
            if (Build.VERSION.SDK_INT < Integer.parseInt(skipLess)) {
                return new ac() { // from class: iqzone.av.1
                };
            }
            if (APP_ID == null) {
                b.debug("no APP_ID " + APP_ID);
                return new ac() { // from class: iqzone.av.12
                };
            }
            switch (AnonymousClass14.a[adSpec.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    if (nativeMode) {
                        String width = parsedParams.get("AD_WIDTH");
                        String height = parsedParams.get("AD_HEIGHT");
                        String ignoreLayoutParam = parsedParams.get("IGNORE_LAYOUT");
                        if (ignoreLayoutParam == null) {
                            ignoreLayout = Boolean.parseBoolean(ignoreLayoutParam);
                        } else {
                            ignoreLayout = false;
                        }
                        if (width == null) {
                            adWidth = FetchService.ACTION_LOGGING;
                        } else {
                            adWidth = Integer.parseInt(width);
                        }
                        if (height == null) {
                            adHeight = 480;
                        } else {
                            adHeight = Integer.parseInt(height);
                        }
                        return a(parsedParams, safedk_AdSize_init_70cd6e79887e7406671921a0d1403d42(adWidth, adHeight), ignoreLayout);
                    }
                    if (bannerMode) {
                        return a(parsedParams, safedk_AdSize_init_70cd6e79887e7406671921a0d1403d42(FetchService.ACTION_LOGGING, 480), APP_ID);
                    }
                    final ay sessionizer = new ay(this.d, APP_ID, this.i, parsedParams);
                    synchronized (a) {
                        a.add(new WeakReference<>(sessionizer));
                        break;
                    }
                    sessionizer.d();
                    sessionizer.b();
                    if (c != null) {
                        sessionizer.b(c);
                    }
                    nf watch = new nf();
                    watch.a();
                    do {
                        if (sessionizer != null) {
                            if (sessionizer.a()) {
                                return new ac() { // from class: iqzone.av.15
                                };
                            }
                            if (sessionizer.f()) {
                                FrameLayout frameLayout = new FrameLayout(this.d);
                                kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.av.16
                                    @Override // iqzone.kw
                                    public Void a(fi adLaunchType) {
                                        av.b.debug("starting " + adLaunchType);
                                        return null;
                                    }
                                };
                                return new aw(System.currentTimeMillis(), onStart, new ai(this.e, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.av.17
                                    @Override // iqzone.go
                                    public void a() {
                                    }

                                    @Override // iqzone.go
                                    public void b() {
                                    }
                                }, new kw<Void, Activity>() { // from class: iqzone.av.18
                                    @Override // iqzone.kw
                                    public Void a(Activity activity) {
                                        if (sessionizer != null && sessionizer.f()) {
                                            sessionizer.a(activity);
                                            return null;
                                        }
                                        return null;
                                    }
                                }, sessionizer);
                            }
                        }
                        try {
                            Thread.sleep(100L);
                            if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
                                timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
                            } else {
                                timeout = 3500;
                            }
                        } catch (InterruptedException e) {
                            return new ac() { // from class: iqzone.av.19
                            };
                        }
                    } while (watch.c() <= timeout);
                    return new ac() { // from class: iqzone.av.20
                    };
                case 4:
                    return a(parsedParams, safedk_getSField_AdSize_BANNER_fe70baacd7a9866a3214e552896b407e(), APP_ID);
                case 5:
                    return a(parsedParams, safedk_getSField_AdSize_MEDIUM_RECTANGLE_0eb1d1f22b0ab2e7085eefa97ee186ff(), APP_ID);
                default:
                    return new ac() { // from class: iqzone.av.21
                    };
            }
        } catch (Throwable t) {
            b.error("failed to load admob ad " + t.getLocalizedMessage());
            b.error("ERROR: " + t.getMessage(), t);
        }
    }

    /* JADX INFO: renamed from: iqzone.av$14, reason: invalid class name */
    /* JADX INFO: compiled from: AdMobRefreshable.java */
    static /* synthetic */ class AnonymousClass14 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/av$14;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/av$14;-><clinit>()V");
                safedk_av$14_clinit_e6df798ad9a0bb1b0ce795c23d68fd50();
                startTimeStats.stopMeasure("Liqzone/av$14;-><clinit>()V");
            }
        }

        static void safedk_av$14_clinit_e6df798ad9a0bb1b0ce795c23d68fd50() {
            a = new int[v.values().length];
            try {
                a[v.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[v.s.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[v.g.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[v.f.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[v.c.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NativeAppInstallAd nativeAppInstallAd, NativeAppInstallAdView adView) {
        VideoController vc = safedk_NativeAppInstallAd_getVideoController_df3de96df955b13cc626706cd9a684c5(nativeAppInstallAd);
        safedk_VideoController_setVideoLifecycleCallbacks_d85abe3a37b71aee144dc124935cf61f(vc, new VideoController.VideoLifecycleCallbacks() { // from class: iqzone.av.2
            public static void safedk_VideoController$VideoLifecycleCallbacks_onVideoEnd_1aea25611fe9b6915d79e1e388d6cb13(VideoController.VideoLifecycleCallbacks p0) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/VideoController$VideoLifecycleCallbacks;->onVideoEnd()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/VideoController$VideoLifecycleCallbacks;->onVideoEnd()V");
                    super.onVideoEnd();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/VideoController$VideoLifecycleCallbacks;->onVideoEnd()V");
                }
            }

            @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
            public void onVideoEnd() {
                av.b.debug("Video status: Video playback has ended.");
                safedk_VideoController$VideoLifecycleCallbacks_onVideoEnd_1aea25611fe9b6915d79e1e388d6cb13(this);
            }
        });
        safedk_NativeAppInstallAdView_setHeadlineView_d420da5635663e4dfe8e19d9901fb0b2(adView, safedk_NativeAppInstallAdView_findViewById_92fabfd003401d31a79ae26050277240(adView, R.id.appinstall_headline));
        safedk_NativeAppInstallAdView_setBodyView_4168cf68c9d1a63456d348ba6615963e(adView, safedk_NativeAppInstallAdView_findViewById_92fabfd003401d31a79ae26050277240(adView, R.id.appinstall_body));
        safedk_NativeAppInstallAdView_setCallToActionView_39c1080506ab8f1cea1666549343e4de(adView, safedk_NativeAppInstallAdView_findViewById_92fabfd003401d31a79ae26050277240(adView, R.id.appinstall_call_to_action));
        safedk_NativeAppInstallAdView_setIconView_2574daba02005356bfd790206332cb47(adView, safedk_NativeAppInstallAdView_findViewById_92fabfd003401d31a79ae26050277240(adView, R.id.appinstall_app_icon));
        safedk_NativeAppInstallAdView_setPriceView_b6d6e662a4f4f1f952219ce36caf42d3(adView, safedk_NativeAppInstallAdView_findViewById_92fabfd003401d31a79ae26050277240(adView, R.id.appinstall_price));
        safedk_NativeAppInstallAdView_setStarRatingView_680d9bd36cebf99c42d65f0dd8723e8a(adView, safedk_NativeAppInstallAdView_findViewById_92fabfd003401d31a79ae26050277240(adView, R.id.appinstall_stars));
        safedk_NativeAppInstallAdView_setStoreView_9f169962e8e42aa71f85ce4bf5261707(adView, safedk_NativeAppInstallAdView_findViewById_92fabfd003401d31a79ae26050277240(adView, R.id.appinstall_store));
        ((TextView) safedk_NativeAppInstallAdView_getHeadlineView_648fe286eeaa58166661c53002c4974f(adView)).setText(safedk_NativeAppInstallAd_getHeadline_eea8cb2b672a919f91a180265deab401(nativeAppInstallAd));
        ((TextView) safedk_NativeAppInstallAdView_getBodyView_0da5e36300857ef77a55fa5e0f9a2593(adView)).setText(safedk_NativeAppInstallAd_getBody_bf973e8adfd6619c2d3c8cfec32c4cd9(nativeAppInstallAd));
        ((Button) safedk_NativeAppInstallAdView_getCallToActionView_1f3b73601d8a44160c9746a1422851f4(adView)).setText(safedk_NativeAppInstallAd_getCallToAction_8c0d6cbf95aeb07cc9f7a908e44bf523(nativeAppInstallAd));
        ((ImageView) safedk_NativeAppInstallAdView_getIconView_5972b774256e8a62fe6a43b6c876059b(adView)).setImageDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd)));
        MediaView mediaView = (MediaView) safedk_NativeAppInstallAdView_findViewById_e05d5cb53125c3d1afe172bc9ffdcd95(adView, R.id.appinstall_media);
        ImageView mainImageView = (ImageView) safedk_NativeAppInstallAdView_findViewById_fb799cb26c69f31ef24b4a4256df0cef(adView, R.id.appinstall_image);
        if (safedk_VideoController_hasVideoContent_1ef6251a0f144c65c65d52cb0c8bf07f(vc)) {
            safedk_NativeAppInstallAdView_setMediaView_1694b0f942d345041e7ebe0bf2aced5d(adView, mediaView);
            mainImageView.setVisibility(8);
            AudioManager mgr = (AudioManager) this.d.getSystemService("audio");
            mgr.setStreamVolume(3, 0, 0);
            b.debug("Video status: Ad contains a %.2f:1 video asset.", Float.valueOf(safedk_VideoController_getAspectRatio_62ea28e70ecef19763daebad884dd714(vc)));
        } else {
            safedk_NativeAppInstallAdView_setImageView_38d3be6b6ec6aef2ce757059afd46eaf(adView, mainImageView);
            safedk_MediaView_setVisibility_5333ce4abea85516ecddc7bceabc810b(mediaView, 8);
            List<NativeAd.Image> images = safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd);
            mainImageView.setImageDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(images.get(0)));
            b.debug("Video status: Ad does not contain a video asset.");
        }
        if (safedk_NativeAppInstallAd_getPrice_4b16ca34ccb3b2aaab9ebf32c3f664e8(nativeAppInstallAd) == null) {
            safedk_NativeAppInstallAdView_getPriceView_2769749db7755a0159d5a18822b9263c(adView).setVisibility(4);
        } else {
            safedk_NativeAppInstallAdView_getPriceView_2769749db7755a0159d5a18822b9263c(adView).setVisibility(0);
            ((TextView) safedk_NativeAppInstallAdView_getPriceView_9244024beb81cf5c9ead21047f12cdfa(adView)).setText(safedk_NativeAppInstallAd_getPrice_4b16ca34ccb3b2aaab9ebf32c3f664e8(nativeAppInstallAd));
        }
        if (safedk_NativeAppInstallAd_getStore_ff6a2f742b0ef8b2a5329a52933ab99f(nativeAppInstallAd) == null) {
            safedk_NativeAppInstallAdView_getStoreView_f3d9c6db07a9155cb5632f706c7d7060(adView).setVisibility(4);
        } else {
            safedk_NativeAppInstallAdView_getStoreView_f3d9c6db07a9155cb5632f706c7d7060(adView).setVisibility(0);
            ((TextView) safedk_NativeAppInstallAdView_getStoreView_67842f9006a8036f6e09d441eb695245(adView)).setText(safedk_NativeAppInstallAd_getStore_ff6a2f742b0ef8b2a5329a52933ab99f(nativeAppInstallAd));
        }
        if (safedk_NativeAppInstallAd_getStarRating_e944ceabe03d4bf8c0319604e8b22b59(nativeAppInstallAd) == null) {
            safedk_NativeAppInstallAdView_getStarRatingView_ee43c0f128c836653818d066a1a356d6(adView).setVisibility(4);
        } else {
            ((RatingBar) safedk_NativeAppInstallAdView_getStarRatingView_7264022f7aab63b201d29cc165b478ef(adView)).setRating(safedk_NativeAppInstallAd_getStarRating_e944ceabe03d4bf8c0319604e8b22b59(nativeAppInstallAd).floatValue());
            safedk_NativeAppInstallAdView_getStarRatingView_ee43c0f128c836653818d066a1a356d6(adView).setVisibility(0);
        }
        safedk_NativeAppInstallAdView_setNativeAd_96f6b17a32cac12742525d23698911d5(adView, nativeAppInstallAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NativeContentAd nativeContentAd, NativeContentAdView adView) {
        safedk_NativeContentAdView_setHeadlineView_06a4b1291a133a6333db9f0f99514209(adView, safedk_NativeContentAdView_findViewById_e67c60c76161c01c34c6f8f29b7b4784(adView, R.id.contentad_headline));
        safedk_NativeContentAdView_setImageView_6644ed905c92fdc7ad0d40583c638314(adView, safedk_NativeContentAdView_findViewById_e67c60c76161c01c34c6f8f29b7b4784(adView, R.id.contentad_image));
        safedk_NativeContentAdView_setBodyView_022e9c5a07606546c6b3ea1e2ad6fa59(adView, safedk_NativeContentAdView_findViewById_e67c60c76161c01c34c6f8f29b7b4784(adView, R.id.contentad_body));
        safedk_NativeContentAdView_setCallToActionView_b9e6a64b2be0dbc48590722aa7687b6e(adView, safedk_NativeContentAdView_findViewById_e67c60c76161c01c34c6f8f29b7b4784(adView, R.id.contentad_call_to_action));
        safedk_NativeContentAdView_setLogoView_d8d75b4de51bc50eb2c3b052eea96630(adView, safedk_NativeContentAdView_findViewById_e67c60c76161c01c34c6f8f29b7b4784(adView, R.id.contentad_logo));
        safedk_NativeContentAdView_setAdvertiserView_99749ede76a08cebf5ccfbba81ffc06a(adView, safedk_NativeContentAdView_findViewById_e67c60c76161c01c34c6f8f29b7b4784(adView, R.id.contentad_advertiser));
        ((TextView) safedk_NativeContentAdView_getHeadlineView_89a6a6f685e05083454f15d0539be830(adView)).setText(safedk_NativeContentAd_getHeadline_863c6824f021501e4763ba2a49df8dd7(nativeContentAd));
        ((TextView) safedk_NativeContentAdView_getBodyView_67ba1b486ae1b57d6bee2ea749aed4c8(adView)).setText(safedk_NativeContentAd_getBody_fe2f25fc58881d4c140aa930a160a25b(nativeContentAd));
        ((TextView) safedk_NativeContentAdView_getCallToActionView_0134ecd9171124030019f2f2516d6c7e(adView)).setText(safedk_NativeContentAd_getCallToAction_aa6a219958ec726bcb295c920c9c8142(nativeContentAd));
        ((TextView) safedk_NativeContentAdView_getAdvertiserView_d483ab958c6c59f1a253d6f2b8a49085(adView)).setText(safedk_NativeContentAd_getAdvertiser_8e7200ab24345d08d3760cd38f0677a9(nativeContentAd));
        List<NativeAd.Image> images = safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd);
        if (images.size() > 0) {
            ((ImageView) safedk_NativeContentAdView_getImageView_ae244ce799607183e2203d6ecda5277d(adView)).setImageDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(images.get(0)));
        }
        NativeAd.Image logoImage = safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd);
        if (logoImage == null) {
            safedk_NativeContentAdView_getLogoView_c6585ebcd5587b1fb5658331f5742132(adView).setVisibility(4);
        } else {
            ((ImageView) safedk_NativeContentAdView_getLogoView_b70a1f4eef5d87a8627d4604d3ed060e(adView)).setImageDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(logoImage));
            safedk_NativeContentAdView_getLogoView_c6585ebcd5587b1fb5658331f5742132(adView).setVisibility(0);
        }
        safedk_NativeContentAdView_setNativeAd_3b0e43348350de6d275cb6e08d4d9762(adView, nativeContentAd);
    }

    private ad a(Map<String, String> parsedParams, AdSize adSize, boolean ignoreLayout) {
        long timeout;
        boolean interrupt;
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.av.3
            @Override // iqzone.mw, iqzone.my
            public synchronized void a(ad refreshedAd) {
                try {
                    super.a(refreshedAd);
                    notifyAll();
                } catch (Throwable th) {
                    notifyAll();
                    throw th;
                }
            }
        };
        String appID = parsedParams.get("ADMOB_APP_ID");
        mw<ao> adLoadingProvider = new mw<>();
        mw<Boolean> interrupted = new mw<>();
        interrupted.a(false);
        final AdLoader adLoader = safedk_AdLoader$Builder_build_a56ca4549f38d47222ddecc197f5a873(safedk_AdLoader$Builder_withNativeAdOptions_998e89978f9674b6f56b3198cfbc4d35(safedk_AdLoader$Builder_withAdListener_40bff3c695115622e72e8bde9b39b20c(safedk_AdLoader$Builder_forContentAd_f2eedc0d24372021becb84326cbcf1eb(safedk_AdLoader$Builder_forAppInstallAd_73ab15f37e06ab8639e0bf3363616c4b(safedk_AdLoader$Builder_init_68b7e82c988d49bb0c595f7f527b88e3(this.d, appID), new AnonymousClass6(parsedParams, pushProvider, ignoreLayout)), new AnonymousClass5(ignoreLayout, parsedParams, pushProvider)), new AdListener() { // from class: iqzone.av.4
            @Override // com.google.android.gms.ads.AdListener
            public void onAdFailedToLoad(int errorCode) {
                av.b.debug("native ad failed to load " + errorCode);
                pushProvider.a(new ac() { // from class: iqzone.av.4.1
                });
            }
        }), safedk_NativeAdOptions$Builder_build_999346b5dbd403a335f3d122becdd644(safedk_NativeAdOptions$Builder_setImageOrientation_1edcea8996d042b5d34dcd23cd699836(safedk_NativeAdOptions$Builder_init_60b5fba86b24ea157a289c3af8480828(), 1))));
        AdRequest.Builder builder = safedk_AdRequest$Builder_init_39e01fc996dff7690b1f72596c583184();
        c(builder, parsedParams);
        b(builder, parsedParams);
        a(builder, parsedParams);
        a(this.d, builder, parsedParams);
        if (this.i) {
            String android_id = Settings.Secure.getString(this.d.getContentResolver(), "android_id");
            String deviceId = a(android_id).toUpperCase();
            safedk_AdRequest$Builder_addTestDevice_7d9116070cf0a27b9193644be11fba16(builder, deviceId);
        }
        final AdRequest adRequest = safedk_AdRequest$Builder_build_11fc242c8d745965dc8e562c52f60c87(builder);
        new af(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.av.7
            public static void safedk_AdLoader_loadAd_d5ccba8eaba3d800de1a7ef6bda9f5ce(AdLoader p0, AdRequest p1) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdLoader;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
                    p0.loadAd(p1);
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                safedk_AdLoader_loadAd_d5ccba8eaba3d800de1a7ef6bda9f5ce(adLoader, adRequest);
            }
        });
        if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
            timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
        } else {
            timeout = 3500;
        }
        nf timeoutWatch = new nf();
        timeoutWatch.a();
        synchronized (pushProvider) {
            do {
                if (pushProvider.b() == null) {
                    interrupt = false;
                    try {
                        pushProvider.wait(20L);
                    } catch (InterruptedException e) {
                        interrupt = true;
                    }
                    if (timeout < timeoutWatch.c()) {
                        b.info("TIMEOUT EXPIRED");
                        interrupt = true;
                    }
                } else {
                    ad loadedAd = pushProvider.b();
                    b.debug("returning ad unit " + loadedAd);
                    return pushProvider.b();
                }
            } while (!interrupt);
            interrupted.a(true);
            ao adLoading = adLoadingProvider.b();
            if (adLoading != null) {
                adLoading.a();
            }
            b.error("Interrupted during refresh");
            return new ac() { // from class: iqzone.av.8
            };
        }
    }

    /* JADX INFO: renamed from: iqzone.av$6, reason: invalid class name */
    /* JADX INFO: compiled from: AdMobRefreshable.java */
    /* JADX INFO: loaded from: classes.dex */
    class AnonymousClass6 implements NativeAppInstallAd.OnAppInstallAdLoadedListener {
        NativeAdView a;
        NativeAppInstallAd b;
        final /* synthetic */ Map c;
        final /* synthetic */ mw d;
        final /* synthetic */ boolean e;

        public static void safedk_NativeAppInstallAd_destroy_10fb53ed61f9a02a48f54200bb70156b(NativeAppInstallAd p0) {
            com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->destroy()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->destroy()V");
                p0.destroy();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->destroy()V");
            }
        }

        public static VideoController safedk_NativeAppInstallAd_getVideoController_df3de96df955b13cc626706cd9a684c5(NativeAppInstallAd p0) {
            com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
            VideoController videoController = p0.getVideoController();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getVideoController()Lcom/google/android/gms/ads/VideoController;");
            return videoController;
        }

        public static boolean safedk_VideoController_hasVideoContent_1ef6251a0f144c65c65d52cb0c8bf07f(VideoController p0) {
            com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/VideoController;->hasVideoContent()Z");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/VideoController;->hasVideoContent()Z");
            boolean zHasVideoContent = p0.hasVideoContent();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/VideoController;->hasVideoContent()Z");
            return zHasVideoContent;
        }

        AnonymousClass6(Map map, mw mwVar, boolean z) {
            this.c = map;
            this.d = mwVar;
            this.e = z;
        }

        @Override // com.google.android.gms.ads.formats.NativeAppInstallAd.OnAppInstallAdLoadedListener
        public void onAppInstallAdLoaded(final NativeAppInstallAd ad) {
            this.b = ad;
            if ("true".equalsIgnoreCase((String) this.c.get("SKIP_VIDEO")) && safedk_VideoController_hasVideoContent_1ef6251a0f144c65c65d52cb0c8bf07f(safedk_NativeAppInstallAd_getVideoController_df3de96df955b13cc626706cd9a684c5(ad))) {
                safedk_NativeAppInstallAd_destroy_10fb53ed61f9a02a48f54200bb70156b(ad);
                this.d.a(new ac() { // from class: iqzone.av.6.1
                });
                return;
            }
            final RelativeLayout parent = new RelativeLayout(av.this.d);
            parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.av.6.2
                @Override // iqzone.kw
                public Void a(fi value) {
                    if (!AnonymousClass6.this.e) {
                        new af(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.av.6.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass6.this.a = av.this.g;
                                av.this.a(ad, av.this.g);
                                RelativeLayout relativeLayout = parent;
                                NativeAdView nativeAdView = AnonymousClass6.this.a;
                                if (nativeAdView != null) {
                                    relativeLayout.addView(nativeAdView);
                                }
                            }
                        });
                        return null;
                    }
                    return null;
                }
            };
            long loadedTime = System.currentTimeMillis();
            AdMobRefreshedBannerAd loadedRefreshableAd = new AdMobRefreshedBannerAd(loadedTime, onStart, new ai(av.this.e, parent), this.c, new go() { // from class: iqzone.av.6.3
                @Override // iqzone.go
                public void a() {
                }

                @Override // iqzone.go
                public void b() {
                    av.this.e.a().a(new Runnable() { // from class: iqzone.av.6.3.1
                        public static void safedk_MediaView_destroyDrawingCache_e5b49b145081a43ee1cae1be8adcb467(MediaView p0) {
                            com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/MediaView;->destroyDrawingCache()V");
                            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/MediaView;->destroyDrawingCache()V");
                                p0.destroyDrawingCache();
                                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/MediaView;->destroyDrawingCache()V");
                            }
                        }

                        public static View safedk_NativeAdView_findViewById_cf6998febd1f7e24e1ebc99177a67d53(NativeAdView p0, int p1) {
                            com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAdView;->findViewById(I)Landroid/view/View;");
                            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                                return new MediaView(SafeDK.getInstance().getApplicationContext());
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAdView;->findViewById(I)Landroid/view/View;");
                            View viewFindViewById = p0.findViewById(p1);
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdView;->findViewById(I)Landroid/view/View;");
                            return viewFindViewById;
                        }

                        public static void safedk_NativeAppInstallAd_destroy_10fb53ed61f9a02a48f54200bb70156b(NativeAppInstallAd p0) {
                            com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->destroy()V");
                            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->destroy()V");
                                p0.destroy();
                                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->destroy()V");
                            }
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            MediaView media;
                            parent.removeAllViews();
                            if (AnonymousClass6.this.a != null && (media = (MediaView) safedk_NativeAdView_findViewById_cf6998febd1f7e24e1ebc99177a67d53(AnonymousClass6.this.a, R.id.appinstall_media)) != null) {
                                safedk_MediaView_destroyDrawingCache_e5b49b145081a43ee1cae1be8adcb467(media);
                            }
                            if (AnonymousClass6.this.b != null) {
                                safedk_NativeAppInstallAd_destroy_10fb53ed61f9a02a48f54200bb70156b(AnonymousClass6.this.b);
                            }
                        }
                    });
                }
            }, ad);
            this.d.a(loadedRefreshableAd);
        }
    }

    /* JADX INFO: renamed from: iqzone.av$5, reason: invalid class name */
    /* JADX INFO: compiled from: AdMobRefreshable.java */
    /* JADX INFO: loaded from: classes.dex */
    class AnonymousClass5 implements NativeContentAd.OnContentAdLoadedListener {
        NativeContentAd a;
        NativeContentAdView b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Map d;
        final /* synthetic */ mw e;

        AnonymousClass5(boolean z, Map map, mw mwVar) {
            this.c = z;
            this.d = map;
            this.e = mwVar;
        }

        @Override // com.google.android.gms.ads.formats.NativeContentAd.OnContentAdLoadedListener
        public void onContentAdLoaded(final NativeContentAd ad) {
            this.a = ad;
            av.b.debug("Content ad received");
            final RelativeLayout parent = new RelativeLayout(av.this.d);
            parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.av.5.1
                @Override // iqzone.kw
                public Void a(fi value) {
                    av.b.debug("native onStart");
                    if (!AnonymousClass5.this.c) {
                        new af(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.av.5.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass5.this.b = av.this.h;
                                av.this.a(ad, AnonymousClass5.this.b);
                                RelativeLayout relativeLayout = parent;
                                NativeContentAdView nativeContentAdView = AnonymousClass5.this.b;
                                if (nativeContentAdView != null) {
                                    relativeLayout.addView(nativeContentAdView);
                                }
                            }
                        });
                        return null;
                    }
                    return null;
                }
            };
            long loadedTime = System.currentTimeMillis();
            AdMobRefreshedBannerAd loadedRefreshableAd = new AdMobRefreshedBannerAd(loadedTime, onStart, new ai(av.this.e, parent), this.d, new go() { // from class: iqzone.av.5.2
                @Override // iqzone.go
                public void a() {
                }

                @Override // iqzone.go
                public void b() {
                    av.this.e.a().a(new Runnable() { // from class: iqzone.av.5.2.1
                        public static void safedk_NativeContentAdView_destroyDrawingCache_526b3d33a31e2d58c1e52e2a00256c47(NativeContentAdView p0) {
                            com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->destroyDrawingCache()V");
                            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->destroyDrawingCache()V");
                                p0.destroyDrawingCache();
                                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->destroyDrawingCache()V");
                            }
                        }

                        public static void safedk_NativeContentAd_destroy_7dccadf54230496d383b58f2b8553e8b(NativeContentAd p0) {
                            com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->destroy()V");
                            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->destroy()V");
                                p0.destroy();
                                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->destroy()V");
                            }
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            parent.removeAllViews();
                            if (AnonymousClass5.this.b != null) {
                                safedk_NativeContentAdView_destroyDrawingCache_526b3d33a31e2d58c1e52e2a00256c47(AnonymousClass5.this.b);
                            }
                            if (AnonymousClass5.this.a != null) {
                                safedk_NativeContentAd_destroy_7dccadf54230496d383b58f2b8553e8b(AnonymousClass5.this.a);
                            }
                        }
                    });
                }
            }, ad);
            this.e.a(loadedRefreshableAd);
        }
    }

    private ad a(final Map<String, String> parsedParams, AdSize adSize, String APP_ID) {
        long timeout;
        boolean interrupt;
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.av.9
            @Override // iqzone.mw, iqzone.my
            public synchronized void a(ad refreshedAd) {
                try {
                    super.a(refreshedAd);
                    notifyAll();
                } catch (Throwable th) {
                    notifyAll();
                    throw th;
                }
            }
        };
        mw<ao> adLoadingProvider = new mw<>();
        mw<Boolean> interrupted = new mw<>();
        interrupted.a(false);
        final AdView adView = new AdView(this.d);
        safedk_AdView_setAdListener_a438c40ab60420c2b347b47adf8edb3c(adView, new AdListener() { // from class: iqzone.av.10
            public static void safedk_AdListener_onAdClosed_f199b595dc8074e75a5ef389549db80b(AdListener p0) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdClosed()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdClosed()V");
                    super.onAdClosed();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdClosed()V");
                }
            }

            public static void safedk_AdListener_onAdFailedToLoad_222c11ec449d3adcac882848f6693773(AdListener p0, int p1) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdFailedToLoad(I)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdFailedToLoad(I)V");
                    super.onAdFailedToLoad(p1);
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdFailedToLoad(I)V");
                }
            }

            public static void safedk_AdListener_onAdLeftApplication_89f07012f0899106576bfaf795953345(AdListener p0) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdLeftApplication()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdLeftApplication()V");
                    super.onAdLeftApplication();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdLeftApplication()V");
                }
            }

            public static void safedk_AdListener_onAdLoaded_a6d84ae72fb8d7650b7108fd02c78fd1(AdListener p0) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdLoaded()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdLoaded()V");
                    super.onAdLoaded();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdLoaded()V");
                }
            }

            public static void safedk_AdListener_onAdOpened_844e8acbbb157d8f02b1e8f4ce11ddd0(AdListener p0) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdOpened()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdListener;->onAdOpened()V");
                    super.onAdOpened();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdOpened()V");
                }
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdClosed() {
                safedk_AdListener_onAdClosed_f199b595dc8074e75a5ef389549db80b(this);
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdFailedToLoad(int i) {
                safedk_AdListener_onAdFailedToLoad_222c11ec449d3adcac882848f6693773(this, i);
                av.b.debug("banner to load " + i);
                pushProvider.a(new ac() { // from class: iqzone.av.10.1
                });
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdLeftApplication() {
                safedk_AdListener_onAdLeftApplication_89f07012f0899106576bfaf795953345(this);
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdOpened() {
                safedk_AdListener_onAdOpened_844e8acbbb157d8f02b1e8f4ce11ddd0(this);
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdLoaded() {
                safedk_AdListener_onAdLoaded_a6d84ae72fb8d7650b7108fd02c78fd1(this);
                kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.av.10.2
                    @Override // iqzone.kw
                    public Void a(fi value) {
                        av.b.debug("onStart");
                        return null;
                    }
                };
                long loadedTime = System.currentTimeMillis();
                AdMobRefreshedBannerAd loadedRefreshableAd = new AdMobRefreshedBannerAd(loadedTime, onStart, new ai(av.this.e, adView), parsedParams, new go() { // from class: iqzone.av.10.3
                    public static void safedk_AdView_destroy_65f9b60d0300d516a211b73f981ce123(AdView p0) {
                        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->destroy()V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdView;->destroy()V");
                            p0.destroy();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->destroy()V");
                        }
                    }

                    @Override // iqzone.go
                    public void a() {
                    }

                    @Override // iqzone.go
                    public void b() {
                        safedk_AdView_destroy_65f9b60d0300d516a211b73f981ce123(adView);
                    }
                }, null);
                pushProvider.a(loadedRefreshableAd);
            }
        });
        AdRequest.Builder builder = safedk_AdRequest$Builder_init_39e01fc996dff7690b1f72596c583184();
        c(builder, parsedParams);
        b(builder, parsedParams);
        a(builder, parsedParams);
        a(this.d, builder, parsedParams);
        if (this.i) {
            String android_id = Settings.Secure.getString(this.d.getContentResolver(), "android_id");
            String deviceId = a(android_id).toUpperCase();
            safedk_AdRequest$Builder_addTestDevice_7d9116070cf0a27b9193644be11fba16(builder, deviceId);
        }
        final AdRequest adRequest = safedk_AdRequest$Builder_build_11fc242c8d745965dc8e562c52f60c87(builder);
        safedk_AdView_setAdUnitId_2726da161410df04918f7897ba47dfb9(adView, APP_ID);
        safedk_AdView_setAdSize_ac6b2c34801dc4f4b0a202ee50cdf98c(adView, adSize);
        new af(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.av.11
            public static void safedk_AdView_loadAd_24836f84fae859f78c9e17d8327adfbe(AdView p0, AdRequest p1) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/AdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
                    p0.loadAd(p1);
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                safedk_AdView_loadAd_24836f84fae859f78c9e17d8327adfbe(adView, adRequest);
            }
        });
        if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
            timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
        } else {
            timeout = 3500;
        }
        nf timeoutWatch = new nf();
        timeoutWatch.a();
        synchronized (pushProvider) {
            do {
                if (pushProvider.b() == null) {
                    interrupt = false;
                    try {
                        pushProvider.wait(20L);
                    } catch (InterruptedException e) {
                        interrupt = true;
                    }
                    if (timeout < timeoutWatch.c()) {
                        b.info("TIMEOUT EXPIRED");
                        interrupt = true;
                    }
                } else {
                    ad loadedAd = pushProvider.b();
                    b.debug("returning ad unit " + loadedAd);
                    return pushProvider.b();
                }
            } while (!interrupt);
            interrupted.a(true);
            ao adLoading = adLoadingProvider.b();
            if (adLoading != null) {
                adLoading.a();
            }
            b.error("Interrupted during refresh");
            return new ac() { // from class: iqzone.av.13
            };
        }
    }

    static void a(Context context, AdRequest.Builder builder, Map<String, String> parsedParams) {
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService(com.my.target.i.LOCATION);
            if (ActivityCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && ActivityCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                Location lastKnownLocation = locationManager.getLastKnownLocation("gps");
                safedk_AdRequest$Builder_setLocation_f942caad7dcc5b0361e6d4983fd35f82(builder, lastKnownLocation);
            }
        } catch (Throwable t) {
            b.error("ERROR from getLocation(): ", t);
        }
    }

    static void a(AdRequest.Builder builder, Map<String, String> parsedParams) {
        safedk_AdRequest$Builder_setIsDesignedForFamilies_a47968ec783de672869dfddde70bf241(builder, parsedParams.containsKey("USER_DATA_FOR_FAMILIES") ? Boolean.parseBoolean(parsedParams.get("USER_DATA_FOR_FAMILIES")) : false);
    }

    static void b(AdRequest.Builder builder, Map<String, String> parsedParams) {
        if (parsedParams.containsKey("USER_DATA_GENDER")) {
            if (parsedParams.get("USER_DATA_GENDER").equalsIgnoreCase("m")) {
                safedk_AdRequest$Builder_setGender_36e178a9df6377bae05df7cd7707c17f(builder, 1);
            } else if (parsedParams.get("USER_DATA_GENDER").equalsIgnoreCase("f")) {
                safedk_AdRequest$Builder_setGender_36e178a9df6377bae05df7cd7707c17f(builder, 2);
            }
        }
    }

    public static final String a(String s) {
        try {
            MessageDigest digest = MessageDigest.getInstance(CommonMD5.TAG);
            digest.update(s.getBytes());
            byte[] messageDigest = digest.digest();
            StringBuffer hexString = new StringBuffer();
            for (byte b2 : messageDigest) {
                String h = Integer.toHexString(b2 & 255);
                while (h.length() < 2) {
                    h = "0" + h;
                }
                hexString.append(h);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            return "";
        }
    }

    public static void c(AdRequest.Builder builder, Map<String, String> parsedParams) {
        if (parsedParams.containsKey("USER_DATA_BIRTH_DATE")) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/M/yyyy");
            try {
                Date birthDate = sdf.parse(parsedParams.get("USER_DATA_BIRTH_DATE"));
                safedk_AdRequest$Builder_setBirthday_5ce39a7c60d3fb320f8ab5d3ae5be4d3(builder, birthDate);
                return;
            } catch (ParseException e) {
                b.error("ERROR", (Throwable) e);
                return;
            }
        }
        if (parsedParams.containsKey("USER_DATA_AGE")) {
            try {
                int age = Integer.parseInt(parsedParams.get("USER_DATA_AGE"));
                Calendar cal = Calendar.getInstance();
                cal.set(1, cal.get(1) - age);
                Date birthDate2 = cal.getTime();
                safedk_AdRequest$Builder_setBirthday_5ce39a7c60d3fb320f8ab5d3ae5be4d3(builder, birthDate2);
            } catch (Throwable t) {
                b.error("ERROR", t);
            }
        }
    }
}
