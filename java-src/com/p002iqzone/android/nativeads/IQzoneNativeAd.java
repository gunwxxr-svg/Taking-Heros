package com.p002iqzone.android.nativeads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.applovin.nativeAds.AppLovinNativeAd;
import com.appnext.appnextsdk.API.AppnextAPI;
import com.appnext.appnextsdk.API.AppnextAd;
import com.inmobi.ads.InMobiNative;
import com.p002iqzone.android.AdEventsListener;
import com.p002iqzone.android.context.module.admob.AdMobRefreshedBannerAd;
import com.p002iqzone.android.context.module.applovin.AppLovinRefreshedNativeAd;
import com.p002iqzone.android.context.module.avocarrot.AvoCarrotRefreshedAd;
import com.p002iqzone.android.context.module.avocarrot.NativeLoadedAd;
import com.p002iqzone.android.context.module.inmobi.InMobiRefreshedNativeAd;
import com.p002iqzone.p003postitial.AdEngine;
import com.p002iqzone.p003postitial.loader.LoadedAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import com.safedk.android.utils.b;
import iqzone.ab;
import iqzone.al;
import iqzone.ap;
import iqzone.au;
import iqzone.az;
import iqzone.bf;
import iqzone.bh;
import iqzone.bk;
import iqzone.bo;
import iqzone.bt;
import iqzone.ce;
import iqzone.cm;
import iqzone.cu;
import iqzone.de;
import iqzone.dl;
import iqzone.dq;
import iqzone.er;
import iqzone.gz;
import iqzone.ha;
import iqzone.iw;
import iqzone.jb;
import iqzone.lc;
import iqzone.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes4.dex */
public class IQzoneNativeAd {
    private static final Logger a = null;
    private final String b;
    private final al c;
    private final er d;
    private final Context e;
    private final BaseIQZoneNativeViewBinder f;
    private final lc g;
    private final AdEventsListener h;
    private Activity i;
    private boolean j;
    private ArrayList<Runnable> k;
    private boolean l;
    private boolean m;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/nativeads/IQzoneNativeAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/nativeads/IQzoneNativeAd;-><clinit>()V");
            safedk_IQzoneNativeAd_clinit_2329c083a5bd78925dbd6ae9e73205db();
            startTimeStats.stopMeasure("Lcom/iqzone/android/nativeads/IQzoneNativeAd;-><clinit>()V");
        }
    }

    public static String safedk_AppLovinNativeAd_getCaptionText_45348a1c7b474421f83d393b24e92013(AppLovinNativeAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getCaptionText()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getCaptionText()Ljava/lang/String;");
        String captionText = p0.getCaptionText();
        startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getCaptionText()Ljava/lang/String;");
        return captionText;
    }

    public static String safedk_AppLovinNativeAd_getClickUrl_1229f47d6c2688960a82c1d51db501b1(AppLovinNativeAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getClickUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getClickUrl()Ljava/lang/String;");
        String clickUrl = p0.getClickUrl();
        startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getClickUrl()Ljava/lang/String;");
        return clickUrl;
    }

    public static String safedk_AppLovinNativeAd_getCtaText_4913bf5d2ae241f48c273a5c38f69aa9(AppLovinNativeAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getCtaText()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getCtaText()Ljava/lang/String;");
        String ctaText = p0.getCtaText();
        startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getCtaText()Ljava/lang/String;");
        return ctaText;
    }

    public static String safedk_AppLovinNativeAd_getDescriptionText_1dd322cb9e3dc10644c53c8de6a99a49(AppLovinNativeAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getDescriptionText()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getDescriptionText()Ljava/lang/String;");
        String descriptionText = p0.getDescriptionText();
        startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getDescriptionText()Ljava/lang/String;");
        return descriptionText;
    }

    public static String safedk_AppLovinNativeAd_getIconUrl_9db1049295c4411f40ca479d72081c17(AppLovinNativeAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getIconUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getIconUrl()Ljava/lang/String;");
        String iconUrl = p0.getIconUrl();
        startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getIconUrl()Ljava/lang/String;");
        return iconUrl;
    }

    public static String safedk_AppLovinNativeAd_getImageUrl_26496b5166c0d478d178316abd74265f(AppLovinNativeAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getImageUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getImageUrl()Ljava/lang/String;");
        String imageUrl = p0.getImageUrl();
        startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getImageUrl()Ljava/lang/String;");
        return imageUrl;
    }

    public static String safedk_AppLovinNativeAd_getTitle_fa6ab5b9b891a1050e6ec393661d01cd(AppLovinNativeAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getTitle()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getTitle()Ljava/lang/String;");
        String title = p0.getTitle();
        startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getTitle()Ljava/lang/String;");
        return title;
    }

    public static String safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(AppLovinNativeAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getVideoUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getVideoUrl()Ljava/lang/String;");
        String videoUrl = p0.getVideoUrl();
        startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getVideoUrl()Ljava/lang/String;");
        return videoUrl;
    }

    public static String safedk_AppLovinNativeAd_getZoneId_70a7d3272412f0f36eab79a9a134edb0(AppLovinNativeAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getZoneId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getZoneId()Ljava/lang/String;");
        String zoneId = p0.getZoneId();
        startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getZoneId()Ljava/lang/String;");
        return zoneId;
    }

    public static String safedk_AppnextAd_getAdDescription_af42d5cef6db34c4f8083f5152ec906f(AppnextAd p0) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAd;->getAdDescription()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAd;->getAdDescription()Ljava/lang/String;");
        String adDescription = p0.getAdDescription();
        startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAd;->getAdDescription()Ljava/lang/String;");
        return adDescription;
    }

    public static String safedk_AppnextAd_getAdTitle_d58d668c3ff851b196c793c18ee8847b(AppnextAd p0) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAd;->getAdTitle()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAd;->getAdTitle()Ljava/lang/String;");
        String adTitle = p0.getAdTitle();
        startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAd;->getAdTitle()Ljava/lang/String;");
        return adTitle;
    }

    public static String safedk_AppnextAd_getImageURL_aa08576b0465970ce7634505422b7475(AppnextAd p0) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAd;->getImageURL()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAd;->getImageURL()Ljava/lang/String;");
        String imageURL = p0.getImageURL();
        startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAd;->getImageURL()Ljava/lang/String;");
        return imageURL;
    }

    public static String safedk_InMobiNative_getAdCtaText_bda675f748bafd521f2cfdd1ffc39e5b(InMobiNative p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getAdCtaText()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiNative;->getAdCtaText()Ljava/lang/String;");
        String adCtaText = p0.getAdCtaText();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdCtaText()Ljava/lang/String;");
        return adCtaText;
    }

    public static String safedk_InMobiNative_getAdDescription_f6b2714604584c49e3375e674392c2d9(InMobiNative p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getAdDescription()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiNative;->getAdDescription()Ljava/lang/String;");
        String adDescription = p0.getAdDescription();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdDescription()Ljava/lang/String;");
        return adDescription;
    }

    public static String safedk_InMobiNative_getAdIconUrl_b93d8cdd741e5183f0053b131ed94ce5(InMobiNative p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getAdIconUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiNative;->getAdIconUrl()Ljava/lang/String;");
        String adIconUrl = p0.getAdIconUrl();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdIconUrl()Ljava/lang/String;");
        return adIconUrl;
    }

    public static String safedk_InMobiNative_getAdLandingPageUrl_b538491f8613f70ef03909a495abb88a(InMobiNative p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getAdLandingPageUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiNative;->getAdLandingPageUrl()Ljava/lang/String;");
        String adLandingPageUrl = p0.getAdLandingPageUrl();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdLandingPageUrl()Ljava/lang/String;");
        return adLandingPageUrl;
    }

    public static String safedk_InMobiNative_getAdTitle_04bcbc51859b16f9058248073c65a471(InMobiNative p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getAdTitle()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiNative;->getAdTitle()Ljava/lang/String;");
        String adTitle = p0.getAdTitle();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdTitle()Ljava/lang/String;");
        return adTitle;
    }

    static void safedk_IQzoneNativeAd_clinit_2329c083a5bd78925dbd6ae9e73205db() {
        a = LoggerFactory.getLogger(IQzoneNativeAd.class);
    }

    public IQzoneNativeAd(Activity activity, String placementID, AdEventsListener loadedListener, HashMap<String, String> userData, BaseIQZoneNativeViewBinder binder) {
        this(activity, placementID, loadedListener, userData, binder, new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public IQzoneNativeAd(Activity activity, String placementID, AdEventsListener loadedListenerIn, HashMap<String, String> userData, BaseIQZoneNativeViewBinder binder, Runnable clicked) {
        AdEventsListener loadedListener = new a(loadedListenerIn);
        this.h = loadedListener;
        this.f = binder;
        this.c = new al(activity.getApplicationContext(), new lc(Executors.newFixedThreadPool(10)), binder);
        this.e = activity.getApplicationContext();
        this.b = placementID;
        iqzone.a.a();
        this.d = new er(this.c, this.e, placementID, new r(loadedListener), userData, binder, clicked);
        onAttached(activity);
        this.g = new lc(Executors.newFixedThreadPool(10));
    }

    public IQzoneNativeAd(Context activity, String placementID, AdEventsListener loadedListenerIn, HashMap<String, String> userData, IQzoneNativeViewBinder binder, Runnable clicked, boolean notUsed) {
        AdEventsListener loadedListener = new a(loadedListenerIn);
        this.h = loadedListener;
        this.f = binder;
        this.c = new al(activity.getApplicationContext(), new lc(Executors.newFixedThreadPool(10)));
        this.e = activity.getApplicationContext();
        this.b = placementID;
        iqzone.a.a();
        this.d = new er(this.c, this.e, placementID, new r(loadedListener), userData, binder, clicked);
        this.g = new lc(Executors.newFixedThreadPool(10));
    }

    public void loadAd() {
        if (!this.m) {
            this.l = false;
            this.m = true;
            this.d.a(false);
            AdEngine.getInstance(this.c).loadAd(this.d);
        }
    }

    public void loadVerifiedPreloadedAd() {
        if (!this.m) {
            this.l = true;
            this.m = true;
            this.d.a(true);
            AdEngine.getInstance(this.c).loadAd(this.d);
        }
    }

    private NativeAdAssets a() {
        if (this.d.e() != null) {
            iw loaded = this.d.e().b();
            if (loaded instanceof LoadedAd) {
                LoadedAd loadedAd = (LoadedAd) loaded;
                final ab refreshableAd = loadedAd.getRefreshedAd();
                if (refreshableAd instanceof AvoCarrotRefreshedAd) {
                    final NativeLoadedAd ad = ((AvoCarrotRefreshedAd) refreshableAd).getSession().getLoadedAd();
                    return new NativeAdAssets(ad.getNativeAssets().getTitle(), ad.getNativeAssets().getText(), ad.getNativeAssets().getClickUrl().getDestinationUrl(), ad.getNativeAssets().getCallToAction(), ad.getNativeAssets().getIcon().getUrl(), ad.getNativeAssets().getImage().getUrl(), null, "", new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.6
                        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                            if (p1 == null) {
                                return;
                            }
                            BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                            IQzoneCameraBridge.activityStartActivity(p0, p1);
                        }

                        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                        }

                        public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            String url = ad.getNativeAssets().getClickUrl().getDestinationUrl();
                            Intent i = new Intent("android.intent.action.VIEW");
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(i, 268435456);
                            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse(url));
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(IQzoneNativeAd.this.e, i);
                        }
                    }, new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.7
                        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                            if (p1 == null) {
                                return;
                            }
                            BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                            IQzoneCameraBridge.activityStartActivity(p0, p1);
                        }

                        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                        }

                        public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Intent i = new Intent("android.intent.action.VIEW");
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(i, 268435456);
                            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse("https://docs.avocarrot.com/help/legal-and-privacy"));
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(IQzoneNativeAd.this.e, i);
                        }
                    }, false);
                }
                if (refreshableAd instanceof InMobiRefreshedNativeAd) {
                    final InMobiNative ad2 = ((InMobiRefreshedNativeAd) refreshableAd).getInMobiNative();
                    return new NativeAdAssets(safedk_InMobiNative_getAdTitle_04bcbc51859b16f9058248073c65a471(ad2), safedk_InMobiNative_getAdDescription_f6b2714604584c49e3375e674392c2d9(ad2), safedk_InMobiNative_getAdLandingPageUrl_b538491f8613f70ef03909a495abb88a(ad2), safedk_InMobiNative_getAdCtaText_bda675f748bafd521f2cfdd1ffc39e5b(ad2), safedk_InMobiNative_getAdIconUrl_b93d8cdd741e5183f0053b131ed94ce5(ad2), safedk_InMobiNative_getAdIconUrl_b93d8cdd741e5183f0053b131ed94ce5(ad2), null, "", new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.8
                        public static void safedk_InMobiNative_reportAdClickAndOpenLandingPage_7f9500b8dcbb0ac80c8450e02ee5492b(InMobiNative p0) {
                            com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->reportAdClickAndOpenLandingPage()V");
                            if (DexBridge.isSDKEnabled(b.l)) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiNative;->reportAdClickAndOpenLandingPage()V");
                                p0.reportAdClickAndOpenLandingPage();
                                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->reportAdClickAndOpenLandingPage()V");
                            }
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            safedk_InMobiNative_reportAdClickAndOpenLandingPage_7f9500b8dcbb0ac80c8450e02ee5492b(ad2);
                        }
                    }, new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.9
                        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                            if (p1 == null) {
                                return;
                            }
                            BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                            IQzoneCameraBridge.activityStartActivity(p0, p1);
                        }

                        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                        }

                        public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Intent i = new Intent("android.intent.action.VIEW");
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(i, 268435456);
                            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse("https://www.inmobi.com/privacy-policy/"));
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(IQzoneNativeAd.this.e, i);
                        }
                    }, false);
                }
                if (refreshableAd instanceof AppLovinRefreshedNativeAd) {
                    final AppLovinNativeAd ad3 = ((AppLovinRefreshedNativeAd) refreshableAd).getAppLovinNative();
                    String imageURL = safedk_AppLovinNativeAd_getImageUrl_26496b5166c0d478d178316abd74265f(ad3);
                    a.debug("AppLovin imageURL = " + imageURL);
                    a.debug("AppLovin getIconUrl = " + safedk_AppLovinNativeAd_getIconUrl_9db1049295c4411f40ca479d72081c17(ad3));
                    a.debug("AppLovin getVideoUrl = " + safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(ad3));
                    a.debug("AppLovin getCtaText = " + safedk_AppLovinNativeAd_getCtaText_4913bf5d2ae241f48c273a5c38f69aa9(ad3));
                    a.debug("AppLovin getDescriptionText = " + safedk_AppLovinNativeAd_getDescriptionText_1dd322cb9e3dc10644c53c8de6a99a49(ad3));
                    a.debug("AppLovin getTitle = " + safedk_AppLovinNativeAd_getTitle_fa6ab5b9b891a1050e6ec393661d01cd(ad3));
                    a.debug("AppLovin getZoneId = " + safedk_AppLovinNativeAd_getZoneId_70a7d3272412f0f36eab79a9a134edb0(ad3));
                    a.debug("AppLovin getCaptionText = " + safedk_AppLovinNativeAd_getCaptionText_45348a1c7b474421f83d393b24e92013(ad3));
                    NativeAdAssets nativeAdAssets = new NativeAdAssets(safedk_AppLovinNativeAd_getTitle_fa6ab5b9b891a1050e6ec393661d01cd(ad3), safedk_AppLovinNativeAd_getDescriptionText_1dd322cb9e3dc10644c53c8de6a99a49(ad3), safedk_AppLovinNativeAd_getClickUrl_1229f47d6c2688960a82c1d51db501b1(ad3), safedk_AppLovinNativeAd_getCtaText_4913bf5d2ae241f48c273a5c38f69aa9(ad3), safedk_AppLovinNativeAd_getIconUrl_9db1049295c4411f40ca479d72081c17(ad3), imageURL, null, "", new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.10
                        public static void safedk_AppLovinNativeAd_launchClickTarget_91a50c2d14c955bf10b7af04a27017f8(AppLovinNativeAd p0, Context p1) {
                            com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->launchClickTarget(Landroid/content/Context;)V");
                            if (DexBridge.isSDKEnabled(b.g)) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->launchClickTarget(Landroid/content/Context;)V");
                                p0.launchClickTarget(p1);
                                startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->launchClickTarget(Landroid/content/Context;)V");
                            }
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            safedk_AppLovinNativeAd_launchClickTarget_91a50c2d14c955bf10b7af04a27017f8(ad3, IQzoneNativeAd.this.e);
                        }
                    }, new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.11
                        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                            if (p1 == null) {
                                return;
                            }
                            BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                            IQzoneCameraBridge.activityStartActivity(p0, p1);
                        }

                        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                        }

                        public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Intent i = new Intent("android.intent.action.VIEW");
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(i, 268435456);
                            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse("https://www.applovin.com/privacy"));
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(IQzoneNativeAd.this.e, i);
                        }
                    }, (safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(ad3) == null || safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(ad3).isEmpty()) ? false : true);
                    a(new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.12
                        public static void safedk_AppLovinNativeAd_trackImpression_f34702de50757ffdbf01278b0a7120b2(AppLovinNativeAd p0) {
                            com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->trackImpression()V");
                            if (DexBridge.isSDKEnabled(b.g)) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure(b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->trackImpression()V");
                                p0.trackImpression();
                                startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->trackImpression()V");
                            }
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            safedk_AppLovinNativeAd_trackImpression_f34702de50757ffdbf01278b0a7120b2(ad3);
                        }
                    });
                    return nativeAdAssets;
                }
                if (refreshableAd instanceof bh) {
                    final bh refreshedAd = (bh) refreshableAd;
                    AppnextAd ad4 = refreshedAd.b().c();
                    return new NativeAdAssets(safedk_AppnextAd_getAdTitle_d58d668c3ff851b196c793c18ee8847b(ad4), safedk_AppnextAd_getAdDescription_af42d5cef6db34c4f8083f5152ec906f(ad4), "", "Follow Link", safedk_AppnextAd_getImageURL_aa08576b0465970ce7634505422b7475(ad4), safedk_AppnextAd_getImageURL_aa08576b0465970ce7634505422b7475(ad4), null, "", new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.13
                        public static void safedk_AppnextAPI_adClicked_ced8a1ae9e4e29ed5e5d762149bed64b(AppnextAPI p0, AppnextAd p1) {
                            com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;->adClicked(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                            if (DexBridge.isSDKEnabled("com.appnext")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;->adClicked(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                                p0.adClicked(p1);
                                startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;->adClicked(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                            }
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            safedk_AppnextAPI_adClicked_ced8a1ae9e4e29ed5e5d762149bed64b(refreshedAd.b().d(), refreshedAd.b().c());
                        }
                    }, new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.2
                        public static void safedk_AppnextAPI_privacyClicked_9012f4e0881bb10ef21ce6f041220e30(AppnextAPI p0, AppnextAd p1) {
                            com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;->privacyClicked(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                            if (DexBridge.isSDKEnabled("com.appnext")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;->privacyClicked(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                                p0.privacyClicked(p1);
                                startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;->privacyClicked(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                            }
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            safedk_AppnextAPI_privacyClicked_9012f4e0881bb10ef21ce6f041220e30(refreshedAd.b().d(), refreshedAd.b().c());
                        }
                    }, refreshedAd.a());
                }
                String nativeTitle = refreshableAd.getPropertyStates().a("NATIVE_TITLE_PROPERTY");
                String nativeText = refreshableAd.getPropertyStates().a("NATIVE_TEXT_PROPERTY");
                final String nativeCallToAction = refreshableAd.getPropertyStates().a("NATIVE_CALL_TO_ACTION_PROPERTY");
                String nativeCallToActionText = refreshableAd.getPropertyStates().a("NATIVE_CALL_TO_ACTION_TEXT_PROPERTY");
                String nativeIcon = refreshableAd.getPropertyStates().a("NATIVE_ICON_PROPERTY");
                String mainImageURL = refreshableAd.getPropertyStates().a("MAIN_IMAGE_PROPERTY");
                String nativePrivacyIcon = refreshableAd.getPropertyStates().a("NATIVE_PRIVACY_ICON_PROPERTY");
                final String nativePrivacyClickAction = refreshableAd.getPropertyStates().a("NATIVE_PRIVACY_ACTION_PROPERTY");
                NativeAdAssets nativeAdAssets2 = new NativeAdAssets(nativeTitle == null ? "nativeTitle" : nativeTitle, nativeText == null ? "nativeText" : nativeText, nativeCallToAction == null ? "http://www.google.com" : nativeCallToAction, nativeCallToActionText == null ? "Follow Link" : nativeCallToActionText, nativeIcon, mainImageURL == null ? "" : mainImageURL, nativePrivacyIcon, nativePrivacyClickAction == null ? "http://www.google.com" : nativePrivacyClickAction, new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.3
                    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                        if (p1 == null) {
                            return;
                        }
                        BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                        IQzoneCameraBridge.activityStartActivity(p0, p1);
                    }

                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                    }

                    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String url = nativeCallToAction == null ? "http://www.google.com" : nativeCallToAction;
                        Intent i = new Intent("android.intent.action.VIEW");
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(i, 268435456);
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse(url));
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(IQzoneNativeAd.this.e, i);
                        gz trackUrls = new gz(refreshableAd.getPropertyStates().a());
                        ha.a(new dq(IQzoneNativeAd.this.e), trackUrls.b());
                    }
                }, new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.4
                    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                        if (p1 == null) {
                            return;
                        }
                        BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                        IQzoneCameraBridge.activityStartActivity(p0, p1);
                    }

                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                    }

                    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String url = nativePrivacyClickAction == null ? "http://www.google.com" : nativePrivacyClickAction;
                        Intent i = new Intent("android.intent.action.VIEW");
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(i, 268435456);
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse(url));
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(IQzoneNativeAd.this.e, i);
                    }
                }, false);
                a(new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!"true".equalsIgnoreCase(refreshableAd.getPropertyStates().a("IMPRESSIONS_ON_LOAD"))) {
                            gz trackUrls = new gz(refreshableAd.getPropertyStates().a());
                            ha.a(new dq(IQzoneNativeAd.this.e), trackUrls.a());
                        }
                    }
                });
                return nativeAdAssets2;
            }
        }
        return null;
    }

    private void a(Runnable runnable) {
        if (this.k == null) {
            this.k = new ArrayList<>();
        }
        this.k.add(runnable);
    }

    public void fireImpressions() {
        if (this.k != null) {
            for (Runnable r : this.k) {
                r.run();
            }
        }
    }

    public boolean isAdLoaded() {
        return AdEngine.getInstance(this.c).isAdLoaded(this.d);
    }

    public AdViewHolder getAdView() {
        LoadedAd loaded;
        jb loader = this.d.a;
        if (loader != null && loader.b() != null && (loader.b() instanceof LoadedAd)) {
            loaded = (LoadedAd) loader.b();
        } else {
            loaded = null;
        }
        return new AdViewHolder(this.d.i(), a(), loaded);
    }

    public static AvoCarrotRefreshedAd isAvoCarrot(AdViewHolder adviewHolder) {
        LoadedAd loaded = adviewHolder.getLoadedAd();
        ab refreshed = loaded.getRefreshedAd();
        if (refreshed instanceof AvoCarrotRefreshedAd) {
            return (AvoCarrotRefreshedAd) refreshed;
        }
        return null;
    }

    public static InMobiRefreshedNativeAd isInMobiNative(AdViewHolder adviewHolder) {
        LoadedAd loaded = adviewHolder.getLoadedAd();
        ab refreshed = loaded.getRefreshedAd();
        if (refreshed instanceof InMobiRefreshedNativeAd) {
            return (InMobiRefreshedNativeAd) refreshed;
        }
        return null;
    }

    public static AdMobRefreshedBannerAd isAdMob(AdViewHolder adviewHolder) {
        LoadedAd loaded = adviewHolder.getLoadedAd();
        ab refreshed = loaded.getRefreshedAd();
        if (refreshed instanceof AdMobRefreshedBannerAd) {
            return (AdMobRefreshedBannerAd) refreshed;
        }
        return null;
    }

    public static AppLovinRefreshedNativeAd isAppLovin(AdViewHolder adviewHolder) {
        LoadedAd loaded = adviewHolder.getLoadedAd();
        ab refreshed = loaded.getRefreshedAd();
        if (refreshed instanceof AppLovinRefreshedNativeAd) {
            return (AppLovinRefreshedNativeAd) refreshed;
        }
        return null;
    }

    public void renderAd() {
        iqzone.a.a();
        if (isAdLoaded()) {
            this.j = true;
            AdEngine.getInstance(new al(this.e, this.g)).presentIfLoaded(this.d);
        }
    }

    public void renderVerifiedPreloadedAd(BaseIQZoneNativeViewBinder binder) {
        iqzone.a.a();
        if (isAdLoaded()) {
            this.j = true;
            this.d.a(binder);
            AdEngine.getInstance(new al(this.e, this.g)).presentIfLoaded(this.d);
        }
    }

    public static void attach(Activity activity) {
        if (activity != null) {
            a.debug("attaching");
            try {
                dl.a(activity);
            } catch (Throwable th) {
                a.error("ERROR");
            }
            try {
                ap.a(activity);
            } catch (Throwable th2) {
                a.error("ERROR");
            }
            try {
                bt.a(activity);
            } catch (Throwable th3) {
                a.error("ERROR");
            }
            try {
                cm.a(activity);
            } catch (Throwable th4) {
                a.error("ERROR");
            }
            try {
                au.a(activity);
            } catch (Throwable th5) {
                a.error("ERROR");
            }
            try {
                bo.a(activity);
            } catch (Throwable th6) {
                a.error("ERROR");
            }
            try {
                de.a(activity);
            } catch (Throwable th7) {
                a.error("ERROR");
            }
            try {
                cu.a(activity);
            } catch (Throwable th8) {
                a.error("ERROR");
            }
            try {
                bf.a(activity);
            } catch (Throwable th9) {
                a.error("ERROR");
            }
            try {
                bk.a(activity);
            } catch (Throwable th10) {
                a.error("ERROR");
            }
            try {
                az.a(activity);
            } catch (Throwable th11) {
                a.error("ERROR");
            }
            try {
                ce.a(activity);
            } catch (Throwable th12) {
                a.error("ERROR");
            }
        }
    }

    public void onAttached(Activity activity) {
        if (activity != null) {
            a.debug("attaching");
            try {
                dl.a(activity);
            } catch (Throwable th) {
                a.error("ERROR");
            }
            try {
                ap.a(activity);
            } catch (Throwable th2) {
                a.error("ERROR");
            }
            try {
                bt.a(activity);
            } catch (Throwable th3) {
                a.error("ERROR");
            }
            try {
                cm.a(activity);
            } catch (Throwable th4) {
                a.error("ERROR");
            }
            try {
                au.a(activity);
            } catch (Throwable th5) {
                a.error("ERROR");
            }
            try {
                bo.a(activity);
            } catch (Throwable th6) {
                a.error("ERROR");
            }
            try {
                de.a(activity);
            } catch (Throwable th7) {
                a.error("ERROR");
            }
            try {
                cu.a(activity);
            } catch (Throwable th8) {
                a.error("ERROR");
            }
            try {
                bf.a(activity);
            } catch (Throwable th9) {
                a.error("ERROR");
            }
            try {
                bk.a(activity);
            } catch (Throwable th10) {
                a.error("ERROR");
            }
            try {
                az.a(activity);
            } catch (Throwable th11) {
                a.error("ERROR");
            }
            try {
                ce.a(activity);
            } catch (Throwable th12) {
                a.error("ERROR");
            }
            this.i = activity;
        }
    }

    public static void detach() {
        a.debug("onDetached");
        try {
            dl.a(null);
        } catch (Throwable th) {
            a.error("ERROR");
        }
        try {
            ap.a(null);
        } catch (Throwable th2) {
            a.error("ERROR");
        }
        try {
            bt.a(null);
        } catch (Throwable th3) {
            a.error("ERROR");
        }
        try {
            cm.a(null);
        } catch (Throwable th4) {
            a.error("ERROR");
        }
        try {
            au.a(null);
        } catch (Throwable th5) {
            a.error("ERROR");
        }
        try {
            bo.a(null);
        } catch (Throwable th6) {
            a.error("ERROR");
        }
        try {
            de.a(null);
        } catch (Throwable th7) {
            a.error("ERROR");
        }
        try {
            cu.a(null);
        } catch (Throwable th8) {
            a.error("ERROR");
        }
        try {
            bf.a(null);
        } catch (Throwable th9) {
            a.error("ERROR");
        }
        try {
            bk.a(null);
        } catch (Throwable th10) {
            a.error("ERROR");
        }
        try {
            az.a(null);
        } catch (Throwable th11) {
            a.error("ERROR");
        }
        try {
            ce.a(null);
        } catch (Throwable th12) {
            a.error("ERROR");
        }
    }

    public void onDetached() {
        a.debug("onDetached");
        if (!this.j) {
            try {
                dl.a(null);
            } catch (Throwable th) {
                a.error("ERROR");
            }
        }
        try {
            ap.a(null);
        } catch (Throwable th2) {
            a.error("ERROR");
        }
        try {
            bt.a(null);
        } catch (Throwable th3) {
            a.error("ERROR");
        }
        try {
            cm.a(null);
        } catch (Throwable th4) {
            a.error("ERROR");
        }
        try {
            cm.a(null);
        } catch (Throwable th5) {
            a.error("ERROR");
        }
        try {
            au.a(null);
        } catch (Throwable th6) {
            a.error("ERROR");
        }
        try {
            bo.a(null);
        } catch (Throwable th7) {
            a.error("ERROR");
        }
        try {
            de.a(null);
        } catch (Throwable th8) {
            a.error("ERROR");
        }
        try {
            cu.a(null);
        } catch (Throwable th9) {
            a.error("ERROR");
        }
        try {
            bf.a(null);
        } catch (Throwable th10) {
            a.error("ERROR");
        }
        try {
            bk.a(null);
        } catch (Throwable th11) {
            a.error("ERROR");
        }
        try {
            az.a(null);
        } catch (Throwable th12) {
            a.error("ERROR");
        }
        try {
            ce.a(null);
        } catch (Throwable th13) {
            a.error("ERROR");
        }
        this.i = null;
        cancel();
    }

    public void cancel() {
        if (!this.j) {
            try {
                if (this.d != null) {
                    AdEngine.getInstance(this.c).cancel(this.d);
                }
            } catch (Throwable th) {
                a.error("ERROR");
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class a implements AdEventsListener {
        private final AdEventsListener b;
        private final Executor c = Executors.newSingleThreadExecutor();

        public a(AdEventsListener internal) {
            this.b = internal;
        }

        @Override // com.p002iqzone.android.AdEventsListener
        public void adLoaded() {
            if (IQzoneNativeAd.this.l) {
                IQzoneThreadBridge.executorExecute(this.c, new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IQzoneNativeAd.this.d.h();
                        IQzoneNativeAd.this.c.a().a(new Runnable() { // from class: com.iqzone.android.nativeads.IQzoneNativeAd.a.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.b.adLoaded();
                            }
                        });
                    }
                });
            } else {
                this.b.adLoaded();
            }
        }

        @Override // com.p002iqzone.android.AdEventsListener
        public void adImpression() {
            this.b.adImpression();
        }

        @Override // com.p002iqzone.android.AdEventsListener
        public void adFailedToLoad() {
            this.b.adFailedToLoad();
        }

        @Override // com.p002iqzone.android.AdEventsListener
        public void videoStarted() {
            this.b.videoStarted();
        }

        @Override // com.p002iqzone.android.AdEventsListener
        public void videoCompleted(boolean skipped) {
            this.b.videoCompleted(skipped);
        }

        @Override // com.p002iqzone.android.AdEventsListener
        public void adDismissed() {
            this.b.adDismissed();
        }
    }
}
