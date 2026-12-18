package com.smaato.soma.mediation;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.facebook.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.InterstitialAd;
import com.millennialmedia.InlineAd;
import com.millennialmedia.MMException;
import com.mopub.mobileads.MoPubInterstitial;
import com.mopub.mobileads.MoPubView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
public class MediationFactory {
    private static MediationFactory factory;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/mediation/MediationFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/mediation/MediationFactory;-><clinit>()V");
            safedk_MediationFactory_clinit_855685d710fd1b287976c92843ea2849();
            startTimeStats.stopMeasure("Lcom/smaato/soma/mediation/MediationFactory;-><clinit>()V");
        }
    }

    public static InterstitialAd safedk_InterstitialAd_init_c213c6339b6d72d17a7fc1da468ffd46(Context p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/InterstitialAd;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/InterstitialAd;-><init>(Landroid/content/Context;)V");
        InterstitialAd interstitialAd = new InterstitialAd(p0);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/InterstitialAd;-><init>(Landroid/content/Context;)V");
        return interstitialAd;
    }

    public static com.facebook.ads.InterstitialAd safedk_InterstitialAd_init_c72411aa7f59fb05d5e02dfcd0632838(Context p0, String p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(p0, p1);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        return interstitialAd;
    }

    public static MoPubInterstitial safedk_MoPubInterstitial_init_a7393241585667bb96ace3f6a2ae0e64(Activity p0, String p1) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubInterstitial;-><init>(Landroid/app/Activity;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubInterstitial;-><init>(Landroid/app/Activity;Ljava/lang/String;)V");
        MoPubInterstitial moPubInterstitial = new MoPubInterstitial(p0, p1);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubInterstitial;-><init>(Landroid/app/Activity;Ljava/lang/String;)V");
        return moPubInterstitial;
    }

    static void safedk_MediationFactory_clinit_855685d710fd1b287976c92843ea2849() {
        factory = null;
    }

    public static MediationFactory getInstance() {
        if (factory == null) {
            factory = new MediationFactory();
        }
        return factory;
    }

    public static void setInstance(MediationFactory f) {
        factory = f;
    }

    public MoPubInterstitial createMoPubInterstitial(Activity activity, String adunitid) {
        return safedk_MoPubInterstitial_init_a7393241585667bb96ace3f6a2ae0e64(activity, adunitid);
    }

    public MoPubView createMoPubBanner(Context context) {
        return new MoPubView(context);
    }

    public InterstitialAd createAdMobInterstitial(Context context) {
        return safedk_InterstitialAd_init_c213c6339b6d72d17a7fc1da468ffd46(context);
    }

    public AdView createAdMobBanner(Context context) {
        return new AdView(context);
    }

    public com.facebook.ads.InterstitialAd createFacebookInterstitial(Context context, String adunitid) {
        return safedk_InterstitialAd_init_c72411aa7f59fb05d5e02dfcd0632838(context, adunitid);
    }

    public com.facebook.ads.AdView createFacebookBanner(Context context, String adunitid, AdSize adSize) {
        return new com.facebook.ads.AdView(context, adunitid, adSize);
    }

    public InlineAd createMillennialBanner(String adunitid, ViewGroup container) throws MMException {
        return InlineAd.createInstance(adunitid, container);
    }

    public com.millennialmedia.InterstitialAd createMillennialInterstitial(String adunitid) throws MMException {
        return com.millennialmedia.InterstitialAd.createInstance(adunitid);
    }
}
