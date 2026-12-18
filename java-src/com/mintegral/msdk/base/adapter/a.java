package com.mintegral.msdk.base.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.doubleclick.PublisherAdRequest;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.ads.formats.NativeAppInstallAdView;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.ads.formats.NativeContentAdView;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.common.e.d;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.out.Adapter;
import com.mintegral.msdk.out.AdapterListener;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.Frame;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AdmobAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Adapter {
    public static final String a = null;
    public List<CampaignEx> b;
    private d c;
    private AdapterListener d;
    private Context e;
    private String f;
    private String g;
    private AdLoader.Builder h;
    private AdLoader i;
    private CampaignEx j;
    private int k;
    private long l;
    private boolean m = false;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/adapter/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/adapter/a;-><clinit>()V");
            safedk_a_clinit_d41c48b357b9e1097884b1c257c820a0();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/adapter/a;-><clinit>()V");
        }
    }

    public static AdLoader safedk_AdLoader$Builder_build_a56ca4549f38d47222ddecc197f5a873(AdLoader.Builder p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->build()Lcom/google/android/gms/ads/AdLoader;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->build()Lcom/google/android/gms/ads/AdLoader;");
        AdLoader adLoaderBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->build()Lcom/google/android/gms/ads/AdLoader;");
        return adLoaderBuild;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_forAppInstallAd_73ab15f37e06ab8639e0bf3363616c4b(AdLoader.Builder p0, NativeAppInstallAd.OnAppInstallAdLoadedListener p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->forAppInstallAd(Lcom/google/android/gms/ads/formats/NativeAppInstallAd$OnAppInstallAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->forAppInstallAd(Lcom/google/android/gms/ads/formats/NativeAppInstallAd$OnAppInstallAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        AdLoader.Builder builderForAppInstallAd = p0.forAppInstallAd(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->forAppInstallAd(Lcom/google/android/gms/ads/formats/NativeAppInstallAd$OnAppInstallAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        return builderForAppInstallAd;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_forContentAd_f2eedc0d24372021becb84326cbcf1eb(AdLoader.Builder p0, NativeContentAd.OnContentAdLoadedListener p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->forContentAd(Lcom/google/android/gms/ads/formats/NativeContentAd$OnContentAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->forContentAd(Lcom/google/android/gms/ads/formats/NativeContentAd$OnContentAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        AdLoader.Builder builderForContentAd = p0.forContentAd(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->forContentAd(Lcom/google/android/gms/ads/formats/NativeContentAd$OnContentAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        return builderForContentAd;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_init_68b7e82c988d49bb0c595f7f527b88e3(Context p0, String p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        AdLoader.Builder builder = new AdLoader.Builder(p0, p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        return builder;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_withAdListener_40bff3c695115622e72e8bde9b39b20c(AdLoader.Builder p0, AdListener p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->withAdListener(Lcom/google/android/gms/ads/AdListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->withAdListener(Lcom/google/android/gms/ads/AdListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        AdLoader.Builder builderWithAdListener = p0.withAdListener(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->withAdListener(Lcom/google/android/gms/ads/AdListener;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        return builderWithAdListener;
    }

    public static AdLoader.Builder safedk_AdLoader$Builder_withNativeAdOptions_998e89978f9674b6f56b3198cfbc4d35(AdLoader.Builder p0, NativeAdOptions p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader$Builder;->withNativeAdOptions(Lcom/google/android/gms/ads/formats/NativeAdOptions;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdLoader$Builder;->withNativeAdOptions(Lcom/google/android/gms/ads/formats/NativeAdOptions;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        AdLoader.Builder builderWithNativeAdOptions = p0.withNativeAdOptions(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader$Builder;->withNativeAdOptions(Lcom/google/android/gms/ads/formats/NativeAdOptions;)Lcom/google/android/gms/ads/AdLoader$Builder;");
        return builderWithNativeAdOptions;
    }

    public static void safedk_AdLoader_loadAd_bdfe265ef6e39dfac3d855294798710b(AdLoader p0, PublisherAdRequest p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdLoader;->loadAd(Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdLoader;->loadAd(Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest;)V");
            p0.loadAd(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdLoader;->loadAd(Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest;)V");
        }
    }

    public static NativeAdOptions safedk_NativeAdOptions$Builder_build_999346b5dbd403a335f3d122becdd644(NativeAdOptions.Builder p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->build()Lcom/google/android/gms/ads/formats/NativeAdOptions;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->build()Lcom/google/android/gms/ads/formats/NativeAdOptions;");
        NativeAdOptions nativeAdOptionsBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->build()Lcom/google/android/gms/ads/formats/NativeAdOptions;");
        return nativeAdOptionsBuild;
    }

    public static NativeAdOptions.Builder safedk_NativeAdOptions$Builder_init_60b5fba86b24ea157a289c3af8480828() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;-><init>()V");
        NativeAdOptions.Builder builder = new NativeAdOptions.Builder();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;-><init>()V");
        return builder;
    }

    public static NativeAdOptions.Builder safedk_NativeAdOptions$Builder_setReturnUrlsForImageAssets_9e43712874d18f9e1de82e1e1959ae8a(NativeAdOptions.Builder p0, boolean p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->setReturnUrlsForImageAssets(Z)Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->setReturnUrlsForImageAssets(Z)Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;");
        NativeAdOptions.Builder returnUrlsForImageAssets = p0.setReturnUrlsForImageAssets(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;->setReturnUrlsForImageAssets(Z)Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;");
        return returnUrlsForImageAssets;
    }

    public static void safedk_NativeAppInstallAdView_setNativeAd_96f6b17a32cac12742525d23698911d5(NativeAppInstallAdView p0, NativeAd p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
            p0.setNativeAd(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        }
    }

    public static void safedk_NativeContentAdView_setNativeAd_3b0e43348350de6d275cb6e08d4d9762(NativeContentAdView p0, NativeAd p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
            p0.setNativeAd(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAdView;->setNativeAd(Lcom/google/android/gms/ads/formats/NativeAd;)V");
        }
    }

    public static PublisherAdRequest safedk_PublisherAdRequest$Builder_build_dd38c653ecbb1f4e8e39d0ba6f208710(PublisherAdRequest.Builder p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->build()Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->build()Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest;");
        PublisherAdRequest publisherAdRequestBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->build()Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest;");
        return publisherAdRequestBuild;
    }

    public static PublisherAdRequest.Builder safedk_PublisherAdRequest$Builder_init_e5ff924299cfb160b8bf1e9e8aa3fe05() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;-><init>()V");
        PublisherAdRequest.Builder builder = new PublisherAdRequest.Builder();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;-><init>()V");
        return builder;
    }

    static void safedk_a_clinit_d41c48b357b9e1097884b1c257c820a0() {
        a = a.class.getSimpleName();
    }

    public final void a(d dVar) {
        this.c = dVar;
    }

    @Override // com.mintegral.msdk.out.Adapter
    public boolean init(Object... objArr) {
        try {
            if (c()) {
                try {
                    this.e = (Context) objArr[0];
                    this.f = (String) objArr[1];
                    this.g = (String) objArr[2];
                    this.m = ((Boolean) objArr[3]).booleanValue();
                    return !TextUtils.isEmpty(this.f);
                } catch (Exception e) {
                    return false;
                }
            }
            h.b(a, "Try to load ad from \"google play service\" but google play service not found.");
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.mintegral.msdk.out.Adapter
    public void registerView(Campaign campaign, View view, List<View> list) {
        registerView(campaign, view);
    }

    @Override // com.mintegral.msdk.out.Adapter
    public void registerView(Campaign campaign, View view) {
        try {
            Class.forName("com.google.android.gms.ads.AdLoader");
            Class.forName("com.google.android.gms.ads.formats.NativeCustomTemplateAd");
            CampaignEx campaignEx = (CampaignEx) campaign;
            if ("admob_type".equals(campaignEx.getSubType())) {
                if (campaignEx.getNativead() instanceof NativeAppInstallAd) {
                    NativeAppInstallAd nativeAppInstallAd = (NativeAppInstallAd) campaignEx.getNativead();
                    if (view instanceof NativeAppInstallAdView) {
                        safedk_NativeAppInstallAdView_setNativeAd_96f6b17a32cac12742525d23698911d5((NativeAppInstallAdView) view, nativeAppInstallAd);
                        return;
                    }
                    return;
                }
                return;
            }
            if (MIntegralConstans.ADMOB_AD_TYPE_CONTENT.equals(campaignEx.getSubType()) && (campaignEx.getNativead() instanceof NativeContentAd)) {
                NativeContentAd nativeContentAd = (NativeContentAd) campaignEx.getNativead();
                if (view instanceof NativeContentAdView) {
                    safedk_NativeContentAdView_setNativeAd_3b0e43348350de6d275cb6e08d4d9762((NativeContentAdView) view, nativeContentAd);
                }
            }
        } catch (ClassNotFoundException e) {
            if (this.d != null) {
                this.d.onError("ClassNotFound:com.google.android.gms.ads.*, is google play service added to your project?");
            }
        }
    }

    private static boolean c() {
        try {
            Class.forName("com.google.android.gms.ads.AdLoader");
            Class.forName("com.google.android.gms.ads.formats.NativeCustomTemplateAd");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public final AdapterListener a() {
        return this.d;
    }

    public final void b() {
        this.d = null;
    }

    @Override // com.mintegral.msdk.out.Adapter
    public void unregisterView(Campaign campaign, View view) {
    }

    @Override // com.mintegral.msdk.out.Adapter
    public void unregisterView(Campaign campaign, View view, List<View> list) {
    }

    @Override // com.mintegral.msdk.out.Adapter
    public boolean loadAd(AdapterListener adapterListener) {
        this.d = adapterListener;
        try {
            try {
                Class.forName("com.google.android.gms.ads.AdLoader");
                Class.forName("com.google.android.gms.ads.formats.NativeCustomTemplateAd");
                this.h = safedk_AdLoader$Builder_init_68b7e82c988d49bb0c595f7f527b88e3(this.e, this.f);
                if (TextUtils.isEmpty(this.g)) {
                    this.g = "both";
                }
                if (this.c != null) {
                    this.l = System.currentTimeMillis();
                    this.c.a(6);
                }
                if ("both".equals(this.g)) {
                    safedk_AdLoader$Builder_forAppInstallAd_73ab15f37e06ab8639e0bf3363616c4b(this.h, new NativeAppInstallAd.OnAppInstallAdLoadedListener() { // from class: com.mintegral.msdk.base.adapter.a.1
                        public static Drawable safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(NativeAd.Image p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Drawable) DexBridge.generateEmptyObject("Landroid/graphics/drawable/Drawable;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            Drawable drawable = p0.getDrawable();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            return drawable;
                        }

                        public static Uri safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(NativeAd.Image p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            Uri uri = p0.getUri();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            return uri;
                        }

                        public static CharSequence safedk_NativeAppInstallAd_getBody_bf973e8adfd6619c2d3c8cfec32c4cd9(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getBody()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getBody()Ljava/lang/CharSequence;");
                            CharSequence body = p0.getBody();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getBody()Ljava/lang/CharSequence;");
                            return body;
                        }

                        public static CharSequence safedk_NativeAppInstallAd_getCallToAction_8c0d6cbf95aeb07cc9f7a908e44bf523(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getCallToAction()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getCallToAction()Ljava/lang/CharSequence;");
                            CharSequence callToAction = p0.getCallToAction();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getCallToAction()Ljava/lang/CharSequence;");
                            return callToAction;
                        }

                        public static CharSequence safedk_NativeAppInstallAd_getHeadline_eea8cb2b672a919f91a180265deab401(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getHeadline()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getHeadline()Ljava/lang/CharSequence;");
                            CharSequence headline = p0.getHeadline();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getHeadline()Ljava/lang/CharSequence;");
                            return headline;
                        }

                        public static NativeAd.Image safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getIcon()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return null;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getIcon()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            NativeAd.Image icon = p0.getIcon();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getIcon()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            return icon;
                        }

                        public static List safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getImages()Ljava/util/List;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getImages()Ljava/util/List;");
                            List<NativeAd.Image> images = p0.getImages();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getImages()Ljava/util/List;");
                            return images;
                        }

                        public static Double safedk_NativeAppInstallAd_getStarRating_e944ceabe03d4bf8c0319604e8b22b59(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStarRating()Ljava/lang/Double;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Double) DexBridge.generateEmptyObject("Ljava/lang/Double;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStarRating()Ljava/lang/Double;");
                            Double starRating = p0.getStarRating();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStarRating()Ljava/lang/Double;");
                            return starRating;
                        }

                        @Override // com.google.android.gms.ads.formats.NativeAppInstallAd.OnAppInstallAdLoadedListener
                        public final void onAppInstallAdLoaded(NativeAppInstallAd nativeAppInstallAd) {
                            if (nativeAppInstallAd != null || a.this.a() == null) {
                                if (a.this.c != null) {
                                    a.this.c.a(new StringBuilder().append(System.currentTimeMillis() - a.this.l).toString());
                                    a.this.c.b(1);
                                    a.this.c.a();
                                }
                                ArrayList arrayList = new ArrayList();
                                a.this.b = new ArrayList();
                                a.this.j = new CampaignEx();
                                a.this.j.setImageUrl((safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd) == null || safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).size() == 0 || safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0) == null) ? null : safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587((NativeAd.Image) safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0)).toString());
                                a.this.j.setAdCall(safedk_NativeAppInstallAd_getCallToAction_8c0d6cbf95aeb07cc9f7a908e44bf523(nativeAppInstallAd) == null ? null : safedk_NativeAppInstallAd_getCallToAction_8c0d6cbf95aeb07cc9f7a908e44bf523(nativeAppInstallAd).toString());
                                a.this.j.setIconUrl((safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd) == null || safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd)) == null) ? null : safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd)).toString());
                                if (safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd) != null && safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd)) != null) {
                                    a.this.j.setIconDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd)));
                                }
                                if (safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd) != null && safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).size() > 0 && safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0) != null && safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593((NativeAd.Image) safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0)) != null) {
                                    a.this.j.setBigDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593((NativeAd.Image) safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0)));
                                }
                                a.this.j.setAppName(safedk_NativeAppInstallAd_getHeadline_eea8cb2b672a919f91a180265deab401(nativeAppInstallAd) == null ? null : safedk_NativeAppInstallAd_getHeadline_eea8cb2b672a919f91a180265deab401(nativeAppInstallAd).toString());
                                a.this.j.setAppDesc(safedk_NativeAppInstallAd_getBody_bf973e8adfd6619c2d3c8cfec32c4cd9(nativeAppInstallAd) != null ? safedk_NativeAppInstallAd_getBody_bf973e8adfd6619c2d3c8cfec32c4cd9(nativeAppInstallAd).toString() : null);
                                a.this.j.setType(6);
                                a.this.j.setNativead(nativeAppInstallAd);
                                a.this.j.setRating(safedk_NativeAppInstallAd_getStarRating_e944ceabe03d4bf8c0319604e8b22b59(nativeAppInstallAd).doubleValue());
                                a.this.j.setTemplate(2);
                                a.this.b.add(a.this.j);
                                a.this.j.setSubType("admob_type");
                                arrayList.add(a.this.j);
                                if (a.this.a() != null && a.this.k == 0) {
                                    a.this.a().onAdLoaded(arrayList);
                                    return;
                                }
                                if (a.this.a() != null && a.this.k == 1) {
                                    Frame frame = new Frame();
                                    frame.setCampaigns(a.this.b);
                                    frame.setTemplate(2);
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(frame);
                                    a.this.a().onFrameAdLoaded(arrayList2);
                                    return;
                                }
                                return;
                            }
                            a.this.a().onError("admob data error.");
                        }
                    });
                    safedk_AdLoader$Builder_forContentAd_f2eedc0d24372021becb84326cbcf1eb(this.h, new NativeContentAd.OnContentAdLoadedListener() { // from class: com.mintegral.msdk.base.adapter.a.2
                        public static Drawable safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(NativeAd.Image p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Drawable) DexBridge.generateEmptyObject("Landroid/graphics/drawable/Drawable;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            Drawable drawable = p0.getDrawable();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            return drawable;
                        }

                        public static Uri safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(NativeAd.Image p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            Uri uri = p0.getUri();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            return uri;
                        }

                        public static CharSequence safedk_NativeContentAd_getBody_fe2f25fc58881d4c140aa930a160a25b(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getBody()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getBody()Ljava/lang/CharSequence;");
                            CharSequence body = p0.getBody();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getBody()Ljava/lang/CharSequence;");
                            return body;
                        }

                        public static CharSequence safedk_NativeContentAd_getCallToAction_aa6a219958ec726bcb295c920c9c8142(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getCallToAction()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getCallToAction()Ljava/lang/CharSequence;");
                            CharSequence callToAction = p0.getCallToAction();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getCallToAction()Ljava/lang/CharSequence;");
                            return callToAction;
                        }

                        public static CharSequence safedk_NativeContentAd_getHeadline_863c6824f021501e4763ba2a49df8dd7(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getHeadline()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getHeadline()Ljava/lang/CharSequence;");
                            CharSequence headline = p0.getHeadline();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getHeadline()Ljava/lang/CharSequence;");
                            return headline;
                        }

                        public static List safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getImages()Ljava/util/List;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getImages()Ljava/util/List;");
                            List<NativeAd.Image> images = p0.getImages();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getImages()Ljava/util/List;");
                            return images;
                        }

                        public static NativeAd.Image safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getLogo()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return null;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getLogo()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            NativeAd.Image logo = p0.getLogo();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getLogo()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            return logo;
                        }

                        @Override // com.google.android.gms.ads.formats.NativeContentAd.OnContentAdLoadedListener
                        public final void onContentAdLoaded(NativeContentAd nativeContentAd) {
                            if (nativeContentAd != null || a.this.a() == null) {
                                if (a.this.c != null) {
                                    a.this.c.a(new StringBuilder().append(System.currentTimeMillis() - a.this.l).toString());
                                    a.this.c.b(1);
                                    a.this.c.a();
                                }
                                ArrayList arrayList = new ArrayList();
                                a.this.b = new ArrayList();
                                a.this.j = new CampaignEx();
                                try {
                                    a.this.j.setAdCall(safedk_NativeContentAd_getCallToAction_aa6a219958ec726bcb295c920c9c8142(nativeContentAd) == null ? null : safedk_NativeContentAd_getCallToAction_aa6a219958ec726bcb295c920c9c8142(nativeContentAd).toString());
                                    a.this.j.setIconUrl((safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd) == null || safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd)) == null) ? null : safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd)).toString());
                                    a.this.j.setAppName(safedk_NativeContentAd_getHeadline_863c6824f021501e4763ba2a49df8dd7(nativeContentAd) == null ? null : safedk_NativeContentAd_getHeadline_863c6824f021501e4763ba2a49df8dd7(nativeContentAd).toString());
                                    a.this.j.setAppDesc(safedk_NativeContentAd_getBody_fe2f25fc58881d4c140aa930a160a25b(nativeContentAd) == null ? null : safedk_NativeContentAd_getBody_fe2f25fc58881d4c140aa930a160a25b(nativeContentAd).toString());
                                    a.this.j.setImageUrl((safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd) == null || safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).size() == 0 || safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0) == null || safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587((NativeAd.Image) safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0)) == null) ? null : safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587((NativeAd.Image) safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0)).toString());
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                if (safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd) != null && safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd)) != null) {
                                    a.this.j.setIconDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd)));
                                }
                                if (safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd) != null && safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).size() > 0 && safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593((NativeAd.Image) safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0)) != null) {
                                    a.this.j.setBigDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593((NativeAd.Image) safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0)));
                                }
                                a.this.j.setType(6);
                                a.this.j.setTemplate(2);
                                a.this.j.setNativead(nativeContentAd);
                                a.this.b.add(a.this.j);
                                a.this.j.setSubType(MIntegralConstans.ADMOB_AD_TYPE_CONTENT);
                                arrayList.add(a.this.j);
                                if (a.this.a() != null && a.this.k == 0) {
                                    a.this.a().onAdLoaded(arrayList);
                                    return;
                                }
                                if (a.this.a() != null && a.this.k == 1) {
                                    Frame frame = new Frame();
                                    frame.setCampaigns(a.this.b);
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(frame);
                                    a.this.a().onFrameAdLoaded(arrayList2);
                                    return;
                                }
                                return;
                            }
                            a.this.a().onError("admob data error.");
                        }
                    });
                } else if ("admob_type".equals(this.g)) {
                    safedk_AdLoader$Builder_forAppInstallAd_73ab15f37e06ab8639e0bf3363616c4b(this.h, new NativeAppInstallAd.OnAppInstallAdLoadedListener() { // from class: com.mintegral.msdk.base.adapter.a.3
                        public static Drawable safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(NativeAd.Image p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Drawable) DexBridge.generateEmptyObject("Landroid/graphics/drawable/Drawable;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            Drawable drawable = p0.getDrawable();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            return drawable;
                        }

                        public static Uri safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(NativeAd.Image p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            Uri uri = p0.getUri();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            return uri;
                        }

                        public static CharSequence safedk_NativeAppInstallAd_getBody_bf973e8adfd6619c2d3c8cfec32c4cd9(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getBody()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getBody()Ljava/lang/CharSequence;");
                            CharSequence body = p0.getBody();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getBody()Ljava/lang/CharSequence;");
                            return body;
                        }

                        public static CharSequence safedk_NativeAppInstallAd_getCallToAction_8c0d6cbf95aeb07cc9f7a908e44bf523(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getCallToAction()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getCallToAction()Ljava/lang/CharSequence;");
                            CharSequence callToAction = p0.getCallToAction();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getCallToAction()Ljava/lang/CharSequence;");
                            return callToAction;
                        }

                        public static CharSequence safedk_NativeAppInstallAd_getHeadline_eea8cb2b672a919f91a180265deab401(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getHeadline()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getHeadline()Ljava/lang/CharSequence;");
                            CharSequence headline = p0.getHeadline();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getHeadline()Ljava/lang/CharSequence;");
                            return headline;
                        }

                        public static NativeAd.Image safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getIcon()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return null;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getIcon()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            NativeAd.Image icon = p0.getIcon();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getIcon()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            return icon;
                        }

                        public static List safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getImages()Ljava/util/List;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getImages()Ljava/util/List;");
                            List<NativeAd.Image> images = p0.getImages();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getImages()Ljava/util/List;");
                            return images;
                        }

                        public static Double safedk_NativeAppInstallAd_getStarRating_e944ceabe03d4bf8c0319604e8b22b59(NativeAppInstallAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStarRating()Ljava/lang/Double;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Double) DexBridge.generateEmptyObject("Ljava/lang/Double;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStarRating()Ljava/lang/Double;");
                            Double starRating = p0.getStarRating();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAppInstallAd;->getStarRating()Ljava/lang/Double;");
                            return starRating;
                        }

                        @Override // com.google.android.gms.ads.formats.NativeAppInstallAd.OnAppInstallAdLoadedListener
                        public final void onAppInstallAdLoaded(NativeAppInstallAd nativeAppInstallAd) {
                            if (nativeAppInstallAd != null || a.this.a() == null) {
                                if (a.this.c != null) {
                                    a.this.c.a(new StringBuilder().append(System.currentTimeMillis() - a.this.l).toString());
                                    a.this.c.b(1);
                                    a.this.c.a();
                                }
                                ArrayList arrayList = new ArrayList();
                                a.this.b = new ArrayList();
                                a.this.j = new CampaignEx();
                                a.this.j.setImageUrl((safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd) == null || safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).size() == 0 || safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0) == null || safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587((NativeAd.Image) safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0)) == null) ? null : safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587((NativeAd.Image) safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0)).toString());
                                a.this.j.setAdCall(safedk_NativeAppInstallAd_getCallToAction_8c0d6cbf95aeb07cc9f7a908e44bf523(nativeAppInstallAd) == null ? null : safedk_NativeAppInstallAd_getCallToAction_8c0d6cbf95aeb07cc9f7a908e44bf523(nativeAppInstallAd).toString());
                                a.this.j.setIconUrl((safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd) == null || safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd)) == null) ? null : safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd)).toString());
                                a.this.j.setAppName(safedk_NativeAppInstallAd_getHeadline_eea8cb2b672a919f91a180265deab401(nativeAppInstallAd) == null ? null : safedk_NativeAppInstallAd_getHeadline_eea8cb2b672a919f91a180265deab401(nativeAppInstallAd).toString());
                                a.this.j.setAppDesc(safedk_NativeAppInstallAd_getBody_bf973e8adfd6619c2d3c8cfec32c4cd9(nativeAppInstallAd) != null ? safedk_NativeAppInstallAd_getBody_bf973e8adfd6619c2d3c8cfec32c4cd9(nativeAppInstallAd).toString() : null);
                                if (safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd) != null && safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd)) != null) {
                                    a.this.j.setIconDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(safedk_NativeAppInstallAd_getIcon_7ab694a9b9a83f788bb688f0063ecd3d(nativeAppInstallAd)));
                                }
                                if (safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd) != null && safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).size() > 0 && safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0) != null && safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593((NativeAd.Image) safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0)) != null) {
                                    a.this.j.setBigDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593((NativeAd.Image) safedk_NativeAppInstallAd_getImages_45f05923604b4ba1f28df442821d0bd4(nativeAppInstallAd).get(0)));
                                }
                                a.this.j.setRating(safedk_NativeAppInstallAd_getStarRating_e944ceabe03d4bf8c0319604e8b22b59(nativeAppInstallAd).doubleValue());
                                a.this.j.setType(6);
                                a.this.j.setNativead(nativeAppInstallAd);
                                a.this.j.setRating(safedk_NativeAppInstallAd_getStarRating_e944ceabe03d4bf8c0319604e8b22b59(nativeAppInstallAd).doubleValue());
                                a.this.j.setTemplate(2);
                                a.this.b.add(a.this.j);
                                a.this.j.setSubType("admob_type");
                                arrayList.add(a.this.j);
                                if (a.this.a() != null && a.this.k == 0) {
                                    a.this.a().onAdLoaded(arrayList);
                                    return;
                                }
                                if (a.this.a() != null && a.this.k == 1) {
                                    Frame frame = new Frame();
                                    frame.setCampaigns(a.this.b);
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(frame);
                                    a.this.a().onFrameAdLoaded(arrayList2);
                                    return;
                                }
                                return;
                            }
                            a.this.a().onError("admob data error.");
                        }
                    });
                } else if (MIntegralConstans.ADMOB_AD_TYPE_CONTENT.equals(this.g)) {
                    safedk_AdLoader$Builder_forContentAd_f2eedc0d24372021becb84326cbcf1eb(this.h, new NativeContentAd.OnContentAdLoadedListener() { // from class: com.mintegral.msdk.base.adapter.a.4
                        public static Drawable safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(NativeAd.Image p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Drawable) DexBridge.generateEmptyObject("Landroid/graphics/drawable/Drawable;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            Drawable drawable = p0.getDrawable();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;");
                            return drawable;
                        }

                        public static Uri safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(NativeAd.Image p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            Uri uri = p0.getUri();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAd$Image;->getUri()Landroid/net/Uri;");
                            return uri;
                        }

                        public static CharSequence safedk_NativeContentAd_getBody_fe2f25fc58881d4c140aa930a160a25b(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getBody()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getBody()Ljava/lang/CharSequence;");
                            CharSequence body = p0.getBody();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getBody()Ljava/lang/CharSequence;");
                            return body;
                        }

                        public static CharSequence safedk_NativeContentAd_getCallToAction_aa6a219958ec726bcb295c920c9c8142(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getCallToAction()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getCallToAction()Ljava/lang/CharSequence;");
                            CharSequence callToAction = p0.getCallToAction();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getCallToAction()Ljava/lang/CharSequence;");
                            return callToAction;
                        }

                        public static CharSequence safedk_NativeContentAd_getHeadline_863c6824f021501e4763ba2a49df8dd7(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getHeadline()Ljava/lang/CharSequence;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (CharSequence) DexBridge.generateEmptyObject("Ljava/lang/CharSequence;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getHeadline()Ljava/lang/CharSequence;");
                            CharSequence headline = p0.getHeadline();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getHeadline()Ljava/lang/CharSequence;");
                            return headline;
                        }

                        public static List safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getImages()Ljava/util/List;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getImages()Ljava/util/List;");
                            List<NativeAd.Image> images = p0.getImages();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getImages()Ljava/util/List;");
                            return images;
                        }

                        public static NativeAd.Image safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(NativeContentAd p0) {
                            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/formats/NativeContentAd;->getLogo()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            if (!DexBridge.isSDKEnabled(b.j)) {
                                return null;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeContentAd;->getLogo()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            NativeAd.Image logo = p0.getLogo();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeContentAd;->getLogo()Lcom/google/android/gms/ads/formats/NativeAd$Image;");
                            return logo;
                        }

                        @Override // com.google.android.gms.ads.formats.NativeContentAd.OnContentAdLoadedListener
                        public final void onContentAdLoaded(NativeContentAd nativeContentAd) {
                            if (nativeContentAd != null || a.this.a() == null) {
                                if (a.this.c != null) {
                                    a.this.c.a(new StringBuilder().append(System.currentTimeMillis() - a.this.l).toString());
                                    a.this.c.b(1);
                                    a.this.c.a();
                                }
                                ArrayList arrayList = new ArrayList();
                                a.this.b = new ArrayList();
                                a.this.j = new CampaignEx();
                                a.this.j.setImageUrl((safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd) == null || safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).size() == 0 || safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0) != null || safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587((NativeAd.Image) safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0)) == null) ? null : safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587((NativeAd.Image) safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0)).toString());
                                a.this.j.setAdCall(safedk_NativeContentAd_getCallToAction_aa6a219958ec726bcb295c920c9c8142(nativeContentAd) == null ? null : safedk_NativeContentAd_getCallToAction_aa6a219958ec726bcb295c920c9c8142(nativeContentAd).toString());
                                a.this.j.setIconUrl((safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd) == null || safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd)) == null) ? null : safedk_NativeAd$Image_getUri_8c21cae0d20089593c76708d3d849587(safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd)).toString());
                                a.this.j.setAppName(safedk_NativeContentAd_getHeadline_863c6824f021501e4763ba2a49df8dd7(nativeContentAd) == null ? null : safedk_NativeContentAd_getHeadline_863c6824f021501e4763ba2a49df8dd7(nativeContentAd).toString());
                                a.this.j.setAppDesc(safedk_NativeContentAd_getBody_fe2f25fc58881d4c140aa930a160a25b(nativeContentAd) != null ? safedk_NativeContentAd_getBody_fe2f25fc58881d4c140aa930a160a25b(nativeContentAd).toString() : null);
                                a.this.j.setType(6);
                                a.this.j.setNativead(nativeContentAd);
                                a.this.j.setRating(0.0d);
                                if (safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd) != null && safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd)) != null) {
                                    a.this.j.setIconDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593(safedk_NativeContentAd_getLogo_c36a380341519bc6f2c107bed04f08d0(nativeContentAd)));
                                }
                                if (safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd) != null && safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).size() > 0 && safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0) != null && safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593((NativeAd.Image) safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0)) != null) {
                                    a.this.j.setBigDrawable(safedk_NativeAd$Image_getDrawable_1733a282ab426b56b8656ef69b7e8593((NativeAd.Image) safedk_NativeContentAd_getImages_fce205bc59e7a98aabca508816dc62c5(nativeContentAd).get(0)));
                                }
                                a.this.j.setTemplate(2);
                                a.this.j.setSubType(MIntegralConstans.ADMOB_AD_TYPE_CONTENT);
                                arrayList.add(a.this.j);
                                if (a.this.a() != null && a.this.k == 0) {
                                    a.this.a().onAdLoaded(arrayList);
                                    return;
                                }
                                if (a.this.a() != null && a.this.k == 1) {
                                    Frame frame = new Frame();
                                    frame.setCampaigns(a.this.b);
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(frame);
                                    a.this.a().onFrameAdLoaded(arrayList2);
                                    return;
                                }
                                return;
                            }
                            a.this.a().onError("admob data error.");
                        }
                    });
                }
                safedk_AdLoader$Builder_withAdListener_40bff3c695115622e72e8bde9b39b20c(this.h, new AdListener() { // from class: com.mintegral.msdk.base.adapter.a.5
                    public static void safedk_AdListener_onAdFailedToLoad_222c11ec449d3adcac882848f6693773(AdListener p0, int p1) {
                        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdFailedToLoad(I)V");
                        if (DexBridge.isSDKEnabled(b.j)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdListener;->onAdFailedToLoad(I)V");
                            super.onAdFailedToLoad(p1);
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdFailedToLoad(I)V");
                        }
                    }

                    public static void safedk_AdListener_onAdOpened_844e8acbbb157d8f02b1e8f4ce11ddd0(AdListener p0) {
                        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdListener;->onAdOpened()V");
                        if (DexBridge.isSDKEnabled(b.j)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdListener;->onAdOpened()V");
                            super.onAdOpened();
                            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdListener;->onAdOpened()V");
                        }
                    }

                    @Override // com.google.android.gms.ads.AdListener
                    public final void onAdFailedToLoad(int i) {
                        safedk_AdListener_onAdFailedToLoad_222c11ec449d3adcac882848f6693773(this, i);
                        if (a.this.a() != null) {
                            a.this.a().onError("admob load error " + i);
                        }
                    }

                    @Override // com.google.android.gms.ads.AdListener
                    public final void onAdOpened() {
                        safedk_AdListener_onAdOpened_844e8acbbb157d8f02b1e8f4ce11ddd0(this);
                        if (a.this.a() != null) {
                            a.this.a().onAdClicked(a.this.j);
                        }
                    }
                });
                safedk_AdLoader$Builder_withNativeAdOptions_998e89978f9674b6f56b3198cfbc4d35(this.h, safedk_NativeAdOptions$Builder_build_999346b5dbd403a335f3d122becdd644(safedk_NativeAdOptions$Builder_setReturnUrlsForImageAssets_9e43712874d18f9e1de82e1e1959ae8a(safedk_NativeAdOptions$Builder_init_60b5fba86b24ea157a289c3af8480828(), this.m)));
                this.i = safedk_AdLoader$Builder_build_a56ca4549f38d47222ddecc197f5a873(this.h);
                safedk_AdLoader_loadAd_bdfe265ef6e39dfac3d855294798710b(this.i, safedk_PublisherAdRequest$Builder_build_dd38c653ecbb1f4e8e39d0ba6f208710(safedk_PublisherAdRequest$Builder_init_e5ff924299cfb160b8bf1e9e8aa3fe05()));
            } catch (ClassNotFoundException e) {
                if (this.d != null) {
                    this.d.onError("ClassNotFound:com.google.android.gms.ads.*, is google play service added to your project?");
                }
                return false;
            }
        } catch (Exception e2) {
            h.c(a, e2.getMessage());
            if (this.d != null) {
                this.d.onError("admob crash nothing reason");
            }
        }
        return true;
    }
}
