package iqzone;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.applovin.nativeAds.AppLovinNativeAd;
import com.appnext.appnextsdk.API.AppnextAPI;
import com.appnext.appnextsdk.API.AppnextAd;
import com.inmobi.ads.InMobiNative;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.mopub.nativeads.NativeAd;
import com.p002iqzone.android.AdEventsListener;
import com.p002iqzone.android.context.module.admob.AdMobRefreshedBannerAd;
import com.p002iqzone.android.context.module.applovin.AppLovinRefreshedNativeAd;
import com.p002iqzone.android.context.module.avocarrot.AvoCarrotRefreshedAd;
import com.p002iqzone.android.context.module.avocarrot.NativeLoadedAd;
import com.p002iqzone.android.context.module.inmobi.InMobiRefreshedNativeAd;
import com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinder;
import com.p002iqzone.android.nativeads.IQzoneNativeViewBinder;
import com.p002iqzone.android.nativeads.InflatedIQZoneNativeViewBinder;
import com.p002iqzone.android.nativeads.NativeAdAssets;
import com.p002iqzone.android_lib.R;
import com.p002iqzone.p003postitial.loader.LoadedAd;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: NativePresentationSpace.java */
/* JADX INFO: loaded from: classes3.dex */
public class er implements hl {
    private static final Logger c = null;
    public jb a;
    private final String d;
    private final Context e;
    private final AdEventsListener f;
    private final al g;
    private final Map<String, String> h;
    private BaseIQZoneNativeViewBinder i;
    private final Runnable j;
    private View k;
    private ab l;
    private boolean n;
    private boolean o;
    private boolean m = false;
    final a b = new a();
    private eq.a p = new eq.a() { // from class: iqzone.er.1
        @Override // iqzone.eq.a
        public void a() {
        }

        @Override // iqzone.eq.a
        public void b() {
            if (er.this.f != null && er.this.n) {
                er.this.f.adFailedToLoad();
            }
        }
    };

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/er;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/er;-><clinit>()V");
            safedk_er_clinit_39220c71fbab3d83b78bd2bbeae51324();
            startTimeStats.stopMeasure("Liqzone/er;-><clinit>()V");
        }
    }

    public static String safedk_AppnextAd_getVideoUrl30Sec_c830c4bde7701fe0bb0489ef0b4f6aeb(AppnextAd p0) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrl30Sec()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrl30Sec()Ljava/lang/String;");
        String videoUrl30Sec = p0.getVideoUrl30Sec();
        startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrl30Sec()Ljava/lang/String;");
        return videoUrl30Sec;
    }

    public static String safedk_AppnextAd_getVideoUrlHigh30Sec_7c73f5695543faf843792ea51436831b(AppnextAd p0) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrlHigh30Sec()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrlHigh30Sec()Ljava/lang/String;");
        String videoUrlHigh30Sec = p0.getVideoUrlHigh30Sec();
        startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrlHigh30Sec()Ljava/lang/String;");
        return videoUrlHigh30Sec;
    }

    public static String safedk_AppnextAd_getVideoUrlHigh_3ae39002d4b8f6e53d6c93d3a36bac08(AppnextAd p0) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrlHigh()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrlHigh()Ljava/lang/String;");
        String videoUrlHigh = p0.getVideoUrlHigh();
        startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrlHigh()Ljava/lang/String;");
        return videoUrlHigh;
    }

    public static String safedk_AppnextAd_getVideoUrl_423cc0aa4f490b542aa24a06a6ed5552(AppnextAd p0) {
        com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrl()Ljava/lang/String;");
        String videoUrl = p0.getVideoUrl();
        startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAd;->getVideoUrl()Ljava/lang/String;");
        return videoUrl;
    }

    static void safedk_er_clinit_39220c71fbab3d83b78bd2bbeae51324() {
        c = LoggerFactory.getLogger(er.class);
    }

    public er(al iQzoneAndroidContext, Context context, String placementID, AdEventsListener loadedListener, Map<String, String> userData, BaseIQZoneNativeViewBinder binder, Runnable onClick) {
        this.j = onClick;
        this.h = userData;
        this.d = placementID;
        this.g = iQzoneAndroidContext;
        this.e = context;
        this.f = loadedListener;
        this.i = binder;
        if (binder != null) {
            if (binder instanceof InflatedIQZoneNativeViewBinder) {
                InflatedIQZoneNativeViewBinder binderInflated = (InflatedIQZoneNativeViewBinder) binder;
                this.k = binderInflated.getLayout();
            } else {
                IQzoneNativeViewBinder binderLayout = (IQzoneNativeViewBinder) binder;
                this.k = LayoutInflater.from(context).inflate(binderLayout.layoutId.intValue(), (ViewGroup) null);
            }
        }
    }

    @Override // iqzone.hl
    public void a(final LoadedAd loadedAd) {
        this.b.b();
        try {
            c.debug("presenting1 " + loadedAd);
            c.debug("presenting " + loadedAd);
            final ab refreshableAd = loadedAd.getRefreshedAd();
            this.m = true;
            refreshableAd.getPropertyStates().a(new z() { // from class: iqzone.er.2
                @Override // iqzone.z
                public void a(String property, String newState, String oldState) {
                    er.c.debug("updated property " + property + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + newState);
                    try {
                        if ("ON_DISMISSED".equals(property) && "true".equals(newState)) {
                            er.c.debug("ON_DISMISSED event ");
                            er.this.g.a().a(new Runnable() { // from class: iqzone.er.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    er.this.f.adDismissed();
                                }
                            });
                        } else if ("VIDEO_STARTED".equals(property) && "true".equals(newState)) {
                            er.this.g.a().a(new Runnable() { // from class: iqzone.er.2.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    er.this.f.videoStarted();
                                }
                            });
                        } else if ("VIDEO_DONE".equals(property) && "true".equals(newState)) {
                            er.this.g.a().a(new Runnable() { // from class: iqzone.er.2.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    er.this.f.videoCompleted(false);
                                }
                            });
                        } else if ("VIDEO_SKIPPED".equals(property) && "true".equals(newState)) {
                            er.this.g.a().a(new Runnable() { // from class: iqzone.er.2.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    er.this.f.videoCompleted(true);
                                }
                            });
                        } else if ("DISABLE_BACK".equals(property)) {
                            if ("true".equals(newState)) {
                                er.this.m = false;
                            } else {
                                er.this.m = true;
                            }
                        }
                    } catch (Throwable t) {
                        er.c.error(HttpFunctions.ERROR_PREFIX, t);
                    }
                }
            });
            refreshableAd.getLoadedParams().a().a(d());
            final View adView = (View) refreshableAd.adView().b();
            final boolean verifiedPreloadedFinal = this.n;
            final boolean preloadingFinal = this.o;
            this.g.a().a(new Runnable() { // from class: iqzone.er.3
                public static String safedk_AppLovinNativeAd_getCaptionText_45348a1c7b474421f83d393b24e92013(AppLovinNativeAd p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getCaptionText()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getCaptionText()Ljava/lang/String;");
                    String captionText = p0.getCaptionText();
                    startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getCaptionText()Ljava/lang/String;");
                    return captionText;
                }

                public static String safedk_AppLovinNativeAd_getClickUrl_1229f47d6c2688960a82c1d51db501b1(AppLovinNativeAd p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getClickUrl()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getClickUrl()Ljava/lang/String;");
                    String clickUrl = p0.getClickUrl();
                    startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getClickUrl()Ljava/lang/String;");
                    return clickUrl;
                }

                public static String safedk_AppLovinNativeAd_getCtaText_4913bf5d2ae241f48c273a5c38f69aa9(AppLovinNativeAd p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getCtaText()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getCtaText()Ljava/lang/String;");
                    String ctaText = p0.getCtaText();
                    startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getCtaText()Ljava/lang/String;");
                    return ctaText;
                }

                public static String safedk_AppLovinNativeAd_getDescriptionText_1dd322cb9e3dc10644c53c8de6a99a49(AppLovinNativeAd p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getDescriptionText()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getDescriptionText()Ljava/lang/String;");
                    String descriptionText = p0.getDescriptionText();
                    startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getDescriptionText()Ljava/lang/String;");
                    return descriptionText;
                }

                public static String safedk_AppLovinNativeAd_getIconUrl_9db1049295c4411f40ca479d72081c17(AppLovinNativeAd p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getIconUrl()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getIconUrl()Ljava/lang/String;");
                    String iconUrl = p0.getIconUrl();
                    startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getIconUrl()Ljava/lang/String;");
                    return iconUrl;
                }

                public static String safedk_AppLovinNativeAd_getImageUrl_26496b5166c0d478d178316abd74265f(AppLovinNativeAd p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getImageUrl()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getImageUrl()Ljava/lang/String;");
                    String imageUrl = p0.getImageUrl();
                    startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getImageUrl()Ljava/lang/String;");
                    return imageUrl;
                }

                public static String safedk_AppLovinNativeAd_getTitle_fa6ab5b9b891a1050e6ec393661d01cd(AppLovinNativeAd p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getTitle()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getTitle()Ljava/lang/String;");
                    String title = p0.getTitle();
                    startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getTitle()Ljava/lang/String;");
                    return title;
                }

                public static String safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(AppLovinNativeAd p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getVideoUrl()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getVideoUrl()Ljava/lang/String;");
                    String videoUrl = p0.getVideoUrl();
                    startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->getVideoUrl()Ljava/lang/String;");
                    return videoUrl;
                }

                public static String safedk_AppLovinNativeAd_getZoneId_70a7d3272412f0f36eab79a9a134edb0(AppLovinNativeAd p0) {
                    com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->getZoneId()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->getZoneId()Ljava/lang/String;");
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

                public static String safedk_AppnextAd_getImageURLWide_4e3760e42651ff8b040a23e744307585(AppnextAd p0) {
                    com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAd;->getImageURLWide()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled("com.appnext")) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAd;->getImageURLWide()Ljava/lang/String;");
                    String imageURLWide = p0.getImageURLWide();
                    startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAd;->getImageURLWide()Ljava/lang/String;");
                    return imageURLWide;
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
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;->getAdCtaText()Ljava/lang/String;");
                    String adCtaText = p0.getAdCtaText();
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdCtaText()Ljava/lang/String;");
                    return adCtaText;
                }

                public static String safedk_InMobiNative_getAdDescription_f6b2714604584c49e3375e674392c2d9(InMobiNative p0) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getAdDescription()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;->getAdDescription()Ljava/lang/String;");
                    String adDescription = p0.getAdDescription();
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdDescription()Ljava/lang/String;");
                    return adDescription;
                }

                public static String safedk_InMobiNative_getAdIconUrl_b93d8cdd741e5183f0053b131ed94ce5(InMobiNative p0) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getAdIconUrl()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;->getAdIconUrl()Ljava/lang/String;");
                    String adIconUrl = p0.getAdIconUrl();
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdIconUrl()Ljava/lang/String;");
                    return adIconUrl;
                }

                public static String safedk_InMobiNative_getAdLandingPageUrl_b538491f8613f70ef03909a495abb88a(InMobiNative p0) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getAdLandingPageUrl()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;->getAdLandingPageUrl()Ljava/lang/String;");
                    String adLandingPageUrl = p0.getAdLandingPageUrl();
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdLandingPageUrl()Ljava/lang/String;");
                    return adLandingPageUrl;
                }

                public static String safedk_InMobiNative_getAdTitle_04bcbc51859b16f9058248073c65a471(InMobiNative p0) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getAdTitle()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;->getAdTitle()Ljava/lang/String;");
                    String adTitle = p0.getAdTitle();
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getAdTitle()Ljava/lang/String;");
                    return adTitle;
                }

                public static View safedk_InMobiNative_getPrimaryViewOfWidth_41479f4c4f0418c30bb83107b80f0eea(InMobiNative p0, Context p1, View p2, ViewGroup p3, int p4) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->getPrimaryViewOfWidth(Landroid/content/Context;Landroid/view/View;Landroid/view/ViewGroup;I)Landroid/view/View;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        return new View(SafeDK.getInstance().getApplicationContext());
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;->getPrimaryViewOfWidth(Landroid/content/Context;Landroid/view/View;Landroid/view/ViewGroup;I)Landroid/view/View;");
                    View primaryViewOfWidth = p0.getPrimaryViewOfWidth(p1, p2, p3, p4);
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->getPrimaryViewOfWidth(Landroid/content/Context;Landroid/view/View;Landroid/view/ViewGroup;I)Landroid/view/View;");
                    return primaryViewOfWidth;
                }

                public static View safedk_NativeAd_createAdView_de8f7ec3786929564607b430d96793d2(NativeAd p0, Context p1, ViewGroup p2) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/NativeAd;->createAdView(Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;");
                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                        return new View(SafeDK.getInstance().getApplicationContext());
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeAd;->createAdView(Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;");
                    View viewCreateAdView = p0.createAdView(p1, p2);
                    startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeAd;->createAdView(Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;");
                    return viewCreateAdView;
                }

                public static RelativeLayout safedk_NativeAd_getMainLayout_258d62b683a41fa9b1c795cb7b72dcd9(com.smaato.soma.nativead.NativeAd p0) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->getMainLayout()Landroid/widget/RelativeLayout;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->getMainLayout()Landroid/widget/RelativeLayout;");
                    RelativeLayout mainLayout = p0.getMainLayout();
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->getMainLayout()Landroid/widget/RelativeLayout;");
                    return mainLayout;
                }

                public static void safedk_NativeAd_registerViewForInteraction_79436a0dfa6d8bf7490d0dcda70edbd5(com.smaato.soma.nativead.NativeAd p0, View p1) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->registerViewForInteraction(Landroid/view/View;)V");
                    if (DexBridge.isSDKEnabled("com.smaato")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->registerViewForInteraction(Landroid/view/View;)V");
                        p0.registerViewForInteraction(p1);
                        startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->registerViewForInteraction(Landroid/view/View;)V");
                    }
                }

                public static void safedk_NativeAd_renderAdView_f70df25ddcef82f656196d3bf60638dc(NativeAd p0, View p1) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/NativeAd;->renderAdView(Landroid/view/View;)V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeAd;->renderAdView(Landroid/view/View;)V");
                        p0.renderAdView(p1);
                        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeAd;->renderAdView(Landroid/view/View;)V");
                    }
                }

                public static com.smaato.soma.nativead.NativeAd safedk_NativeAd_setClickToActionButton_435ceae26bc84c36262152c71c52adfa(com.smaato.soma.nativead.NativeAd p0, Button p1) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->setClickToActionButton(Landroid/widget/Button;)Lcom/smaato/soma/nativead/NativeAd;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->setClickToActionButton(Landroid/widget/Button;)Lcom/smaato/soma/nativead/NativeAd;");
                    com.smaato.soma.nativead.NativeAd clickToActionButton = p0.setClickToActionButton(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->setClickToActionButton(Landroid/widget/Button;)Lcom/smaato/soma/nativead/NativeAd;");
                    return clickToActionButton;
                }

                public static com.smaato.soma.nativead.NativeAd safedk_NativeAd_setIconImageView_328dea203d3afefca48ebe8f73865b3c(com.smaato.soma.nativead.NativeAd p0, ImageView p1) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->setIconImageView(Landroid/widget/ImageView;)Lcom/smaato/soma/nativead/NativeAd;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->setIconImageView(Landroid/widget/ImageView;)Lcom/smaato/soma/nativead/NativeAd;");
                    com.smaato.soma.nativead.NativeAd iconImageView = p0.setIconImageView(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->setIconImageView(Landroid/widget/ImageView;)Lcom/smaato/soma/nativead/NativeAd;");
                    return iconImageView;
                }

                public static com.smaato.soma.nativead.NativeAd safedk_NativeAd_setMainLayout_89bf64830b5f64f1f4a6522b511b09cd(com.smaato.soma.nativead.NativeAd p0, RelativeLayout p1) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->setMainLayout(Landroid/widget/RelativeLayout;)Lcom/smaato/soma/nativead/NativeAd;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->setMainLayout(Landroid/widget/RelativeLayout;)Lcom/smaato/soma/nativead/NativeAd;");
                    com.smaato.soma.nativead.NativeAd mainLayout = p0.setMainLayout(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->setMainLayout(Landroid/widget/RelativeLayout;)Lcom/smaato/soma/nativead/NativeAd;");
                    return mainLayout;
                }

                public static void safedk_NativeAd_setMoPubNativeEventListener_e9da4a27b4f13f5e22e9829e0edcc226(NativeAd p0, NativeAd.MoPubNativeEventListener p1) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/NativeAd;->setMoPubNativeEventListener(Lcom/mopub/nativeads/NativeAd$MoPubNativeEventListener;)V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeAd;->setMoPubNativeEventListener(Lcom/mopub/nativeads/NativeAd$MoPubNativeEventListener;)V");
                        p0.setMoPubNativeEventListener(p1);
                        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeAd;->setMoPubNativeEventListener(Lcom/mopub/nativeads/NativeAd$MoPubNativeEventListener;)V");
                    }
                }

                public static com.smaato.soma.nativead.NativeAd safedk_NativeAd_setTextView_f48240e21880cb4d81d2b3d300cd8299(com.smaato.soma.nativead.NativeAd p0, TextView p1) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->setTextView(Landroid/widget/TextView;)Lcom/smaato/soma/nativead/NativeAd;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->setTextView(Landroid/widget/TextView;)Lcom/smaato/soma/nativead/NativeAd;");
                    com.smaato.soma.nativead.NativeAd textView = p0.setTextView(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->setTextView(Landroid/widget/TextView;)Lcom/smaato/soma/nativead/NativeAd;");
                    return textView;
                }

                public static com.smaato.soma.nativead.NativeAd safedk_NativeAd_setTitleView_d561b32e52fe8f969e5e4c4b09517b44(com.smaato.soma.nativead.NativeAd p0, TextView p1) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->setTitleView(Landroid/widget/TextView;)Lcom/smaato/soma/nativead/NativeAd;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->setTitleView(Landroid/widget/TextView;)Lcom/smaato/soma/nativead/NativeAd;");
                    com.smaato.soma.nativead.NativeAd titleView = p0.setTitleView(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->setTitleView(Landroid/widget/TextView;)Lcom/smaato/soma/nativead/NativeAd;");
                    return titleView;
                }

                @Override // java.lang.Runnable
                public void run() {
                    String imageURL;
                    er.c.debug("doing posted " + adView + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + verifiedPreloadedFinal + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + preloadingFinal);
                    try {
                        new ViewGroup.LayoutParams(-1, -1);
                        if (refreshableAd instanceof AvoCarrotRefreshedAd) {
                            final NativeLoadedAd ad = ((AvoCarrotRefreshedAd) refreshableAd).getSession().getLoadedAd();
                            if (!verifiedPreloadedFinal || preloadingFinal) {
                                eq.a(er.this.e, (List<String>) Arrays.asList(ad.getNativeAssets().getIcon().getUrl(), ad.getNativeAssets().getImage().getUrl()), er.this.p);
                            }
                            if (!preloadingFinal) {
                                ImageView mainView = new ImageView(er.this.e);
                                eq.a(mainView, ad.getNativeAssets().getImage().getUrl(), er.this.p);
                                ViewGroup.LayoutParams mainParams = new ViewGroup.LayoutParams(-1, -2);
                                mainView.setLayoutParams(mainParams);
                                mainView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                                final NativeAdAssets assets = new NativeAdAssets(ad.getNativeAssets().getTitle(), ad.getNativeAssets().getText(), ad.getNativeAssets().getClickUrl().getDestinationUrl(), ad.getNativeAssets().getCallToAction(), ad.getNativeAssets().getIcon().getUrl(), ad.getNativeAssets().getImage().getUrl(), null, "", new Runnable() { // from class: iqzone.er.3.1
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
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(er.this.e, i);
                                        if (er.this.j != null) {
                                            er.this.j.run();
                                        }
                                    }
                                }, new Runnable() { // from class: iqzone.er.3.12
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
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(er.this.e, i);
                                    }
                                }, false);
                                if (er.this.i == null) {
                                    er.this.k = mainView;
                                } else {
                                    ep.a(er.this.e, mainView, er.this.i, assets, new Runnable() { // from class: iqzone.er.3.23
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            assets.getPrivacyRunnable().run();
                                        }
                                    }, er.this.k);
                                }
                                ad.getNativeAssetsAd().registerViewsForClick(Arrays.asList(mainView, er.this.k, er.this.k.findViewById(er.this.i.callToActionId.intValue())));
                                ad.getNativeAssetsAd().registerViewForImpression(er.this.k);
                                er.this.k.setOnClickListener(new View.OnClickListener() { // from class: iqzone.er.3.29
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View v) {
                                        er.c.debug("ad clicked");
                                        assets.getClickRunnable().run();
                                    }
                                });
                            }
                        } else if (refreshableAd instanceof InMobiRefreshedNativeAd) {
                            final InMobiNative ad2 = ((InMobiRefreshedNativeAd) refreshableAd).getInMobiNative();
                            if (!verifiedPreloadedFinal || preloadingFinal) {
                                eq.a(er.this.e, (List<String>) Arrays.asList(safedk_InMobiNative_getAdIconUrl_b93d8cdd741e5183f0053b131ed94ce5(ad2), safedk_InMobiNative_getAdIconUrl_b93d8cdd741e5183f0053b131ed94ce5(ad2)), er.this.p);
                            }
                            if (!preloadingFinal) {
                                RelativeLayout mainView2 = new RelativeLayout(er.this.e);
                                ViewGroup.LayoutParams mainParams2 = new ViewGroup.LayoutParams(-1, -2);
                                mainView2.setLayoutParams(mainParams2);
                                final NativeAdAssets assets2 = new NativeAdAssets(safedk_InMobiNative_getAdTitle_04bcbc51859b16f9058248073c65a471(ad2), safedk_InMobiNative_getAdDescription_f6b2714604584c49e3375e674392c2d9(ad2), safedk_InMobiNative_getAdLandingPageUrl_b538491f8613f70ef03909a495abb88a(ad2), safedk_InMobiNative_getAdCtaText_bda675f748bafd521f2cfdd1ffc39e5b(ad2), safedk_InMobiNative_getAdIconUrl_b93d8cdd741e5183f0053b131ed94ce5(ad2), safedk_InMobiNative_getAdIconUrl_b93d8cdd741e5183f0053b131ed94ce5(ad2), null, "", new Runnable() { // from class: iqzone.er.3.30
                                    public static void safedk_InMobiNative_reportAdClickAndOpenLandingPage_7f9500b8dcbb0ac80c8450e02ee5492b(InMobiNative p0) {
                                        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->reportAdClickAndOpenLandingPage()V");
                                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;->reportAdClickAndOpenLandingPage()V");
                                            p0.reportAdClickAndOpenLandingPage();
                                            startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->reportAdClickAndOpenLandingPage()V");
                                        }
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        safedk_InMobiNative_reportAdClickAndOpenLandingPage_7f9500b8dcbb0ac80c8450e02ee5492b(ad2);
                                        if (er.this.j != null) {
                                            er.this.j.run();
                                        }
                                    }
                                }, new Runnable() { // from class: iqzone.er.3.31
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
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(er.this.e, i);
                                    }
                                }, false);
                                if (er.this.i == null) {
                                    View mainAdView = safedk_InMobiNative_getPrimaryViewOfWidth_41479f4c4f0418c30bb83107b80f0eea(ad2, er.this.e, null, mainView2, mainView2.getWidth());
                                    ViewGroup.LayoutParams mainViewParams = new ViewGroup.LayoutParams(-1, -2);
                                    mainAdView.setLayoutParams(mainViewParams);
                                    if (mainAdView != null) {
                                        mainView2.addView(mainAdView, mainViewParams);
                                    }
                                    er.this.k = mainView2;
                                } else {
                                    ep.a(er.this.e, mainView2, er.this.i, assets2, new Runnable() { // from class: iqzone.er.3.32
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            assets2.getPrivacyRunnable().run();
                                        }
                                    }, er.this.k);
                                    View mainAdView2 = safedk_InMobiNative_getPrimaryViewOfWidth_41479f4c4f0418c30bb83107b80f0eea(ad2, er.this.e, null, mainView2, mainView2.getWidth());
                                    ViewGroup.LayoutParams mainViewParams2 = new ViewGroup.LayoutParams(-1, -2);
                                    mainAdView2.setLayoutParams(mainViewParams2);
                                    if (mainAdView2 != null) {
                                        mainView2.addView(mainAdView2, mainViewParams2);
                                    }
                                }
                                er.this.k.setOnClickListener(new View.OnClickListener() { // from class: iqzone.er.3.33
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View v) {
                                        er.c.debug("ad clicked");
                                        assets2.getClickRunnable().run();
                                    }
                                });
                            }
                        } else if (refreshableAd instanceof AppLovinRefreshedNativeAd) {
                            final AppLovinNativeAd ad3 = ((AppLovinRefreshedNativeAd) refreshableAd).getAppLovinNative();
                            String imageURL2 = safedk_AppLovinNativeAd_getImageUrl_26496b5166c0d478d178316abd74265f(ad3);
                            er.c.debug("AppLovin imageURL = " + imageURL2);
                            er.c.debug("AppLovin getIconUrl = " + safedk_AppLovinNativeAd_getIconUrl_9db1049295c4411f40ca479d72081c17(ad3));
                            er.c.debug("AppLovin getVideoUrl = " + safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(ad3));
                            er.c.debug("AppLovin getCtaText = " + safedk_AppLovinNativeAd_getCtaText_4913bf5d2ae241f48c273a5c38f69aa9(ad3));
                            er.c.debug("AppLovin getDescriptionText = " + safedk_AppLovinNativeAd_getDescriptionText_1dd322cb9e3dc10644c53c8de6a99a49(ad3));
                            er.c.debug("AppLovin getTitle = " + safedk_AppLovinNativeAd_getTitle_fa6ab5b9b891a1050e6ec393661d01cd(ad3));
                            er.c.debug("AppLovin getZoneId = " + safedk_AppLovinNativeAd_getZoneId_70a7d3272412f0f36eab79a9a134edb0(ad3));
                            er.c.debug("AppLovin getCaptionText = " + safedk_AppLovinNativeAd_getCaptionText_45348a1c7b474421f83d393b24e92013(ad3));
                            if (safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(ad3) != null && !safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(ad3).isEmpty()) {
                                if (!verifiedPreloadedFinal || preloadingFinal) {
                                    eq.a(er.this.e, (List<String>) Arrays.asList(safedk_AppLovinNativeAd_getIconUrl_9db1049295c4411f40ca479d72081c17(ad3), imageURL2), er.this.p);
                                }
                                if (!preloadingFinal) {
                                    VideoView mainView3 = new VideoView(er.this.e);
                                    mainView3.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                                    mainView3.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: iqzone.er.3.34
                                        public static void safedk_AppLovinNativeAd_trackImpression_f34702de50757ffdbf01278b0a7120b2(AppLovinNativeAd p0) {
                                            com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->trackImpression()V");
                                            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->trackImpression()V");
                                                p0.trackImpression();
                                                startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->trackImpression()V");
                                            }
                                        }

                                        @Override // android.media.MediaPlayer.OnPreparedListener
                                        public void onPrepared(MediaPlayer mp) {
                                            if (mp != null) {
                                                mp.start();
                                                safedk_AppLovinNativeAd_trackImpression_f34702de50757ffdbf01278b0a7120b2(ad3);
                                            }
                                        }
                                    });
                                    mainView3.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: iqzone.er.3.2
                                        @Override // android.media.MediaPlayer.OnCompletionListener
                                        public void onCompletion(MediaPlayer mp) {
                                        }
                                    });
                                    mainView3.setVideoURI(Uri.parse(safedk_AppLovinNativeAd_getVideoUrl_b745a039e3ddb9cd33697e53b7fb1dfc(ad3)));
                                    ViewGroup.LayoutParams mainParams3 = new ViewGroup.LayoutParams(-1, -2);
                                    mainView3.setLayoutParams(mainParams3);
                                    final NativeAdAssets assets3 = new NativeAdAssets(safedk_AppLovinNativeAd_getTitle_fa6ab5b9b891a1050e6ec393661d01cd(ad3), safedk_AppLovinNativeAd_getDescriptionText_1dd322cb9e3dc10644c53c8de6a99a49(ad3), "", er.this.e.getString(R.string.iqzone_native_default_cta_text), safedk_AppLovinNativeAd_getIconUrl_9db1049295c4411f40ca479d72081c17(ad3), imageURL2, null, "", new Runnable() { // from class: iqzone.er.3.3
                                        public static void safedk_AppLovinNativeAd_launchClickTarget_91a50c2d14c955bf10b7af04a27017f8(AppLovinNativeAd p0, Context p1) {
                                            com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->launchClickTarget(Landroid/content/Context;)V");
                                            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->launchClickTarget(Landroid/content/Context;)V");
                                                p0.launchClickTarget(p1);
                                                startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->launchClickTarget(Landroid/content/Context;)V");
                                            }
                                        }

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            safedk_AppLovinNativeAd_launchClickTarget_91a50c2d14c955bf10b7af04a27017f8(ad3, er.this.e);
                                            if (er.this.j != null) {
                                                er.this.j.run();
                                            }
                                        }
                                    }, new Runnable() { // from class: iqzone.er.3.4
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
                                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(er.this.e, i);
                                        }
                                    }, true);
                                    if (er.this.i == null) {
                                        er.this.k = mainView3;
                                    } else {
                                        ep.a(er.this.e, mainView3, er.this.i, assets3, assets3.getPrivacyRunnable(), er.this.k);
                                    }
                                    er.this.k.setOnClickListener(new View.OnClickListener() { // from class: iqzone.er.3.5
                                        @Override // android.view.View.OnClickListener
                                        public void onClick(View v) {
                                            er.c.debug("ad clicked");
                                            assets3.getClickRunnable().run();
                                        }
                                    });
                                }
                            } else {
                                if (!verifiedPreloadedFinal || preloadingFinal) {
                                    eq.a(er.this.e, (List<String>) Arrays.asList(safedk_AppLovinNativeAd_getIconUrl_9db1049295c4411f40ca479d72081c17(ad3), safedk_AppLovinNativeAd_getImageUrl_26496b5166c0d478d178316abd74265f(ad3)), er.this.p);
                                }
                                if (!preloadingFinal) {
                                    ImageView mainView4 = new ImageView(er.this.e);
                                    ViewGroup.LayoutParams mainParams4 = new ViewGroup.LayoutParams(-1, -2);
                                    mainView4.setLayoutParams(mainParams4);
                                    eq.a(mainView4, safedk_AppLovinNativeAd_getImageUrl_26496b5166c0d478d178316abd74265f(ad3), er.this.p);
                                    final NativeAdAssets assets4 = new NativeAdAssets(safedk_AppLovinNativeAd_getTitle_fa6ab5b9b891a1050e6ec393661d01cd(ad3), safedk_AppLovinNativeAd_getDescriptionText_1dd322cb9e3dc10644c53c8de6a99a49(ad3), safedk_AppLovinNativeAd_getClickUrl_1229f47d6c2688960a82c1d51db501b1(ad3), safedk_AppLovinNativeAd_getCtaText_4913bf5d2ae241f48c273a5c38f69aa9(ad3), safedk_AppLovinNativeAd_getIconUrl_9db1049295c4411f40ca479d72081c17(ad3), imageURL2, null, "", new Runnable() { // from class: iqzone.er.3.6
                                        public static void safedk_AppLovinNativeAd_launchClickTarget_91a50c2d14c955bf10b7af04a27017f8(AppLovinNativeAd p0, Context p1) {
                                            com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/nativeAds/AppLovinNativeAd;->launchClickTarget(Landroid/content/Context;)V");
                                            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/nativeAds/AppLovinNativeAd;->launchClickTarget(Landroid/content/Context;)V");
                                                p0.launchClickTarget(p1);
                                                startTimeStats.stopMeasure("Lcom/applovin/nativeAds/AppLovinNativeAd;->launchClickTarget(Landroid/content/Context;)V");
                                            }
                                        }

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            safedk_AppLovinNativeAd_launchClickTarget_91a50c2d14c955bf10b7af04a27017f8(ad3, er.this.e);
                                            if (er.this.j != null) {
                                                er.this.j.run();
                                            }
                                        }
                                    }, new Runnable() { // from class: iqzone.er.3.7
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
                                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(er.this.e, i);
                                        }
                                    }, false);
                                    if (er.this.i == null) {
                                        er.this.k = mainView4;
                                    } else {
                                        ep.a(er.this.e, mainView4, er.this.i, assets4, new Runnable() { // from class: iqzone.er.3.8
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                assets4.getPrivacyRunnable().run();
                                            }
                                        }, er.this.k);
                                    }
                                    er.this.k.setOnClickListener(new View.OnClickListener() { // from class: iqzone.er.3.9
                                        @Override // android.view.View.OnClickListener
                                        public void onClick(View v) {
                                            er.c.debug("ad clicked");
                                            assets4.getClickRunnable().run();
                                        }
                                    });
                                }
                            }
                        } else if (refreshableAd instanceof ci) {
                            er.c.debug("MOPUB NATIVE ");
                            NativeAd ad4 = ((ci) refreshableAd).a();
                            if (!preloadingFinal) {
                                safedk_NativeAd_setMoPubNativeEventListener_e9da4a27b4f13f5e22e9829e0edcc226(ad4, new NativeAd.MoPubNativeEventListener() { // from class: iqzone.er.3.10
                                    @Override // com.mopub.nativeads.NativeAd.MoPubNativeEventListener
                                    public void onImpression(View view) {
                                    }

                                    @Override // com.mopub.nativeads.NativeAd.MoPubNativeEventListener
                                    public void onClick(View view) {
                                    }
                                });
                                er.this.k = safedk_NativeAd_createAdView_de8f7ec3786929564607b430d96793d2(ad4, er.this.e, null);
                                safedk_NativeAd_renderAdView_f70df25ddcef82f656196d3bf60638dc(ad4, er.this.k);
                            }
                        } else if (refreshableAd instanceof AdMobRefreshedBannerAd) {
                            er.this.k = new RelativeLayout(er.this.e);
                        } else if (refreshableAd instanceof cq) {
                            com.smaato.soma.nativead.NativeAd ad5 = ((cq) refreshableAd).a();
                            if (!preloadingFinal) {
                                final NativeAdAssets assets5 = new NativeAdAssets("title", "description", "landingPageURL", "Click Me", "icon url", "ad click url", null, "", new Runnable() { // from class: iqzone.er.3.11
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (er.this.j != null) {
                                            er.this.j.run();
                                        }
                                    }
                                }, new Runnable() { // from class: iqzone.er.3.13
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
                                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse("https://www.smaato.com/privacy/"));
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(er.this.e, i);
                                    }
                                }, false);
                                ImageView mainView5 = new ImageView(er.this.e);
                                ViewGroup.LayoutParams mainParams5 = new ViewGroup.LayoutParams(-1, -2);
                                mainView5.setLayoutParams(mainParams5);
                                if (er.this.i == null) {
                                    er.this.k = mainView5;
                                } else {
                                    ep nativeVideoView = new ep();
                                    nativeVideoView.a = er.this.k;
                                    RelativeLayout mainLayout = safedk_NativeAd_getMainLayout_258d62b683a41fa9b1c795cb7b72dcd9(ad5);
                                    safedk_NativeAd_registerViewForInteraction_79436a0dfa6d8bf7490d0dcda70edbd5(ad5, mainView5);
                                    nativeVideoView.c = (TextView) er.this.k.findViewById(er.this.i.titleId.intValue());
                                    nativeVideoView.d = (TextView) er.this.k.findViewById(er.this.i.textId.intValue());
                                    nativeVideoView.f = (TextView) er.this.k.findViewById(er.this.i.callToActionId.intValue());
                                    nativeVideoView.b = (ViewGroup) er.this.k.findViewById(er.this.i.mainImageId.intValue());
                                    if (nativeVideoView.b instanceof RelativeLayout) {
                                        safedk_NativeAd_setMainLayout_89bf64830b5f64f1f4a6522b511b09cd(ad5, (RelativeLayout) nativeVideoView.b);
                                    } else {
                                        ViewGroup viewGroup = nativeVideoView.b;
                                        if (mainLayout != null) {
                                            viewGroup.addView(mainLayout);
                                        }
                                    }
                                    nativeVideoView.e = (ImageView) er.this.k.findViewById(er.this.i.iconImageId.intValue());
                                    nativeVideoView.g = (ImageView) er.this.k.findViewById(er.this.i.privacyInformationIconImageId.intValue());
                                    safedk_NativeAd_setTitleView_d561b32e52fe8f969e5e4c4b09517b44(ad5, nativeVideoView.a());
                                    ViewGroup ctaParent = (ViewGroup) nativeVideoView.c().getParent();
                                    ctaParent.removeView(nativeVideoView.c());
                                    Button ctaButton = new Button(er.this.e);
                                    ViewGroup.LayoutParams layoutParams = nativeVideoView.c().getLayoutParams();
                                    if (ctaButton != null) {
                                        ctaParent.addView(ctaButton, layoutParams);
                                    }
                                    safedk_NativeAd_setClickToActionButton_435ceae26bc84c36262152c71c52adfa(ad5, ctaButton);
                                    safedk_NativeAd_setIconImageView_328dea203d3afefca48ebe8f73865b3c(ad5, nativeVideoView.e());
                                    safedk_NativeAd_setTextView_f48240e21880cb4d81d2b3d300cd8299(ad5, nativeVideoView.b());
                                    if (er.this.k instanceof RelativeLayout) {
                                        safedk_NativeAd_setMainLayout_89bf64830b5f64f1f4a6522b511b09cd(ad5, (RelativeLayout) er.this.k);
                                    }
                                }
                                er.this.k.setOnClickListener(new View.OnClickListener() { // from class: iqzone.er.3.14
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View v) {
                                        er.c.debug("ad clicked");
                                        assets5.getClickRunnable().run();
                                    }
                                });
                            }
                        } else if (refreshableAd instanceof bh) {
                            er.c.debug("APP NEXT NATIVE ");
                            final bh refreshedAd = (bh) refreshableAd;
                            AppnextAd ad6 = refreshedAd.b().c();
                            final AppnextAd appnextAd = refreshedAd.b().c();
                            if (refreshedAd.c()) {
                                imageURL = safedk_AppnextAd_getImageURLWide_4e3760e42651ff8b040a23e744307585(ad6);
                            } else {
                                imageURL = safedk_AppnextAd_getImageURL_aa08576b0465970ce7634505422b7475(ad6);
                            }
                            if (!refreshedAd.a()) {
                                if (!verifiedPreloadedFinal || preloadingFinal) {
                                    if (refreshedAd.c()) {
                                        eq.a(er.this.e, (List<String>) Arrays.asList(safedk_AppnextAd_getImageURLWide_4e3760e42651ff8b040a23e744307585(ad6), safedk_AppnextAd_getImageURL_aa08576b0465970ce7634505422b7475(ad6)), er.this.p);
                                    } else {
                                        eq.a(er.this.e, (List<String>) Arrays.asList(safedk_AppnextAd_getImageURL_aa08576b0465970ce7634505422b7475(ad6)), er.this.p);
                                    }
                                }
                                if (!preloadingFinal) {
                                    er.c.debug("APP NEXT NATIVE not preloading ");
                                    ImageView mainView6 = new ImageView(er.this.e);
                                    ViewGroup.LayoutParams mainParams6 = new ViewGroup.LayoutParams(-1, -2);
                                    mainView6.setLayoutParams(mainParams6);
                                    mainView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                                    if (refreshedAd.c()) {
                                        eq.a(mainView6, safedk_AppnextAd_getImageURLWide_4e3760e42651ff8b040a23e744307585(ad6), er.this.p);
                                    } else {
                                        eq.a(mainView6, safedk_AppnextAd_getImageURL_aa08576b0465970ce7634505422b7475(ad6), er.this.p);
                                    }
                                    final NativeAdAssets assets6 = new NativeAdAssets(safedk_AppnextAd_getAdTitle_d58d668c3ff851b196c793c18ee8847b(ad6), safedk_AppnextAd_getAdDescription_af42d5cef6db34c4f8083f5152ec906f(ad6), "", er.this.e.getString(R.string.iqzone_native_default_cta_text), safedk_AppnextAd_getImageURL_aa08576b0465970ce7634505422b7475(ad6), imageURL, null, "", new Runnable() { // from class: iqzone.er.3.15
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
                                            if (er.this.j != null) {
                                                er.this.j.run();
                                            }
                                        }
                                    }, new Runnable() { // from class: iqzone.er.3.16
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
                                    }, false);
                                    if (er.this.i == null) {
                                        er.this.k = mainView6;
                                    } else {
                                        ep.a(er.this.e, mainView6, er.this.i, assets6, new Runnable() { // from class: iqzone.er.3.17
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                assets6.getPrivacyRunnable().run();
                                            }
                                        }, er.this.k);
                                    }
                                    er.this.k.setOnClickListener(new View.OnClickListener() { // from class: iqzone.er.3.18
                                        @Override // android.view.View.OnClickListener
                                        public void onClick(View v) {
                                            er.c.debug("ad clicked");
                                            assets6.getClickRunnable().run();
                                        }
                                    });
                                }
                            } else {
                                if (!verifiedPreloadedFinal || !preloadingFinal) {
                                }
                                if (!preloadingFinal) {
                                    VideoView mainView7 = new VideoView(er.this.e);
                                    mainView7.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                                    mainView7.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: iqzone.er.3.19
                                        public static void safedk_AppnextAPI_videoStarted_623825c5e057fba224b11972e62ddc73(AppnextAPI p0, AppnextAd p1) {
                                            com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;->videoStarted(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                                            if (DexBridge.isSDKEnabled("com.appnext")) {
                                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                                startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;->videoStarted(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                                                p0.videoStarted(p1);
                                                startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;->videoStarted(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                                            }
                                        }

                                        @Override // android.media.MediaPlayer.OnPreparedListener
                                        public void onPrepared(MediaPlayer mp) {
                                            if (mp != null) {
                                                mp.start();
                                                safedk_AppnextAPI_videoStarted_623825c5e057fba224b11972e62ddc73(refreshedAd.b().d(), appnextAd);
                                            }
                                        }
                                    });
                                    mainView7.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: iqzone.er.3.20
                                        public static void safedk_AppnextAPI_videoEnded_dd3dfe59ec80b402026515f898dcf65b(AppnextAPI p0, AppnextAd p1) {
                                            com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;->videoEnded(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                                            if (DexBridge.isSDKEnabled("com.appnext")) {
                                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                                startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;->videoEnded(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                                                p0.videoEnded(p1);
                                                startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;->videoEnded(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                                            }
                                        }

                                        @Override // android.media.MediaPlayer.OnCompletionListener
                                        public void onCompletion(MediaPlayer mp) {
                                            safedk_AppnextAPI_videoEnded_dd3dfe59ec80b402026515f898dcf65b(refreshedAd.b().d(), appnextAd);
                                        }
                                    });
                                    mainView7.setVideoURI(Uri.parse(er.this.a(appnextAd)));
                                    ViewGroup.LayoutParams mainParams7 = new ViewGroup.LayoutParams(-1, -2);
                                    mainView7.setLayoutParams(mainParams7);
                                    final NativeAdAssets assets7 = new NativeAdAssets(safedk_AppnextAd_getAdTitle_d58d668c3ff851b196c793c18ee8847b(ad6), safedk_AppnextAd_getAdDescription_af42d5cef6db34c4f8083f5152ec906f(ad6), "", er.this.e.getString(R.string.iqzone_native_default_cta_text), safedk_AppnextAd_getImageURL_aa08576b0465970ce7634505422b7475(ad6), imageURL, null, "", new Runnable() { // from class: iqzone.er.3.21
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
                                            if (er.this.j != null) {
                                                er.this.j.run();
                                            }
                                        }
                                    }, new Runnable() { // from class: iqzone.er.3.22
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
                                    }, true);
                                    if (er.this.i == null) {
                                        er.this.k = mainView7;
                                    } else {
                                        ep.a(er.this.e, mainView7, er.this.i, assets7, assets7.getPrivacyRunnable(), er.this.k);
                                    }
                                    er.this.k.setOnClickListener(new View.OnClickListener() { // from class: iqzone.er.3.24
                                        @Override // android.view.View.OnClickListener
                                        public void onClick(View v) {
                                            er.c.debug("ad clicked");
                                            assets7.getClickRunnable().run();
                                        }
                                    });
                                }
                            }
                        } else {
                            String nativeTitle = refreshableAd.getPropertyStates().a("NATIVE_TITLE_PROPERTY");
                            String nativeText = refreshableAd.getPropertyStates().a("NATIVE_TEXT_PROPERTY");
                            final String nativeCallToAction = refreshableAd.getPropertyStates().a("NATIVE_CALL_TO_ACTION_PROPERTY");
                            String nativeCallToActionText = refreshableAd.getPropertyStates().a("NATIVE_CALL_TO_ACTION_TEXT_PROPERTY");
                            String nativeIcon = refreshableAd.getPropertyStates().a("NATIVE_ICON_PROPERTY");
                            String mainImageURL = refreshableAd.getPropertyStates().a("MAIN_IMAGE_PROPERTY");
                            String nativePrivacyIcon = refreshableAd.getPropertyStates().a("NATIVE_PRIVACY_ICON_PROPERTY");
                            final String nativePrivacyClickAction = refreshableAd.getPropertyStates().a("NATIVE_PRIVACY_ACTION_PROPERTY");
                            if (!verifiedPreloadedFinal || preloadingFinal) {
                                eq.a(er.this.e, (List<String>) Arrays.asList(nativeIcon, mainImageURL), er.this.p);
                            }
                            if (!preloadingFinal) {
                                final NativeAdAssets assets8 = new NativeAdAssets(nativeTitle == null ? "nativeTitle" : nativeTitle, nativeText == null ? "nativeText" : nativeText, nativeCallToAction == null ? "http://www.google.com" : nativeCallToAction, nativeCallToActionText == null ? er.this.e.getString(R.string.iqzone_native_default_cta_text) : nativeCallToActionText, nativeIcon, mainImageURL == null ? "" : mainImageURL, nativePrivacyIcon, nativePrivacyClickAction == null ? "http://www.google.com" : nativePrivacyClickAction, new Runnable() { // from class: iqzone.er.3.25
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
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(er.this.e, i);
                                        gz trackUrls = new gz(refreshableAd.getPropertyStates().a());
                                        ha.a(new dq(er.this.e), trackUrls.b());
                                        if (er.this.j != null) {
                                            er.this.j.run();
                                        }
                                    }
                                }, new Runnable() { // from class: iqzone.er.3.26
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
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(er.this.e, i);
                                    }
                                }, false);
                                if (er.this.i == null) {
                                    er.this.k = adView;
                                } else {
                                    ep.a(er.this.e, adView, er.this.i, assets8, assets8.getPrivacyRunnable(), er.this.k);
                                }
                                er.this.k.setOnClickListener(new View.OnClickListener() { // from class: iqzone.er.3.27
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View v) {
                                        assets8.getClickRunnable().run();
                                    }
                                });
                            }
                        }
                        er.c.debug("ad instance " + refreshableAd);
                        er.this.l = refreshableAd;
                        if (!preloadingFinal && !"true".equalsIgnoreCase(refreshableAd.getPropertyStates().a("IMPRESSIONS_ON_LOAD"))) {
                            gz trackUrls = new gz(refreshableAd.getPropertyStates().a());
                            ha.a(new dq(er.this.e), trackUrls.b());
                        }
                    } catch (Throwable t) {
                        er.c.error("ERROR: " + t.getMessage(), t);
                    }
                    if (!preloadingFinal) {
                        er.c.debug("present ad " + er.this.l);
                        loadedAd.getRefreshedAd().getLoadedParams().a().b(er.this.d());
                        er.this.g.a().a(new Runnable() { // from class: iqzone.er.3.28
                            @Override // java.lang.Runnable
                            public void run() {
                                if (er.this.f != null) {
                                    er.this.f.adImpression();
                                }
                            }
                        });
                    }
                }
            });
        } catch (Throwable t) {
            c.error("ERROR: " + t.getMessage(), t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(AppnextAd ad) {
        if (!safedk_AppnextAd_getVideoUrl_423cc0aa4f490b542aa24a06a6ed5552(ad).equals("")) {
            return safedk_AppnextAd_getVideoUrl_423cc0aa4f490b542aa24a06a6ed5552(ad);
        }
        if (!safedk_AppnextAd_getVideoUrl30Sec_c830c4bde7701fe0bb0489ef0b4f6aeb(ad).equals("")) {
            return safedk_AppnextAd_getVideoUrl30Sec_c830c4bde7701fe0bb0489ef0b4f6aeb(ad);
        }
        if (!safedk_AppnextAd_getVideoUrlHigh_3ae39002d4b8f6e53d6c93d3a36bac08(ad).equals("")) {
            return safedk_AppnextAd_getVideoUrlHigh_3ae39002d4b8f6e53d6c93d3a36bac08(ad);
        }
        return safedk_AppnextAd_getVideoUrlHigh30Sec_7c73f5695543faf843792ea51436831b(ad);
    }

    @Override // iqzone.hl
    public void a() {
        this.g.a().a(new Runnable() { // from class: iqzone.er.4
            @Override // java.lang.Runnable
            public void run() {
                if (er.this.f != null) {
                    er.this.f.adLoaded();
                }
            }
        });
    }

    @Override // iqzone.hl
    public String b() {
        return "";
    }

    @Override // iqzone.hl
    public String c() {
        return this.d;
    }

    @Override // iqzone.hl
    public fi d() {
        return fi.c;
    }

    @Override // iqzone.hl
    public void a(iw adLoad) {
        c.debug("ad was skipped");
        this.g.a().a(new Runnable() { // from class: iqzone.er.5
            @Override // java.lang.Runnable
            public void run() {
                if (er.this.f != null) {
                    er.this.f.adFailedToLoad();
                }
            }
        });
    }

    @Override // iqzone.hl
    public void a(jb loadAndCacheAdLoader) {
        this.a = loadAndCacheAdLoader;
    }

    @Override // iqzone.hl
    public jb e() {
        return this.a;
    }

    @Override // iqzone.hl
    public void f() {
        c.debug("coulnd't load ad");
        this.g.a().a(new Runnable() { // from class: iqzone.er.6
            @Override // java.lang.Runnable
            public void run() {
                if (er.this.f != null) {
                    er.this.f.adFailedToLoad();
                }
            }
        });
    }

    @Override // iqzone.hl
    public Map<String, String> g() {
        return this.h == null ? new HashMap() : new HashMap(this.h);
    }

    public void a(boolean verifiedPreloaded) {
        this.n = verifiedPreloaded;
    }

    public void h() {
        iw loadedAd = e().b();
        if (loadedAd instanceof LoadedAd) {
            LoadedAd loadedLoadedAd = (LoadedAd) loadedAd;
            this.o = true;
            a(loadedLoadedAd);
            this.o = false;
        }
    }

    public View i() {
        return this.k;
    }

    public void a(BaseIQZoneNativeViewBinder binder) {
        this.i = binder;
        if (binder != null) {
            if (binder instanceof InflatedIQZoneNativeViewBinder) {
                InflatedIQZoneNativeViewBinder binderInflated = (InflatedIQZoneNativeViewBinder) binder;
                this.k = binderInflated.getLayout();
            } else {
                IQzoneNativeViewBinder binderLayout = (IQzoneNativeViewBinder) binder;
                this.k = LayoutInflater.from(this.e).inflate(binderLayout.layoutId.intValue(), (ViewGroup) null);
            }
        }
    }
}
