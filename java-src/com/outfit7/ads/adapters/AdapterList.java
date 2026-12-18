package com.outfit7.ads.adapters;

import android.content.Context;
import android.os.Handler;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.integralads.avid.library.inmobi.BuildConfig;
import com.my.target.aa;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.soomla.traceback.integrations.vungle.h;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class AdapterList {
    public static Set<BaseAdapter> getAdapters(Context context) {
        Set<BaseAdapter> registeredProviders = new HashSet<>();
        registerAdmobAdapters(context, registeredProviders);
        registerAdxAdapters(context, registeredProviders);
        registerInmobiAdapters(context, registeredProviders);
        registerFacebookAdapters(context, registeredProviders);
        registerVungleAdapters(context, registeredProviders);
        registerSupersonicAdapters(context, registeredProviders);
        registerSmaatoAdapters(context, registeredProviders);
        registerMopubAdapters(context, registeredProviders);
        registerApplovinAdapters(context, registeredProviders);
        registerApplifierAdapters(context, registeredProviders);
        registerIqzoneAdapters(context, registeredProviders);
        registerChartboostAdapters(context, registeredProviders);
        registerMobvistaAdapters(context, registeredProviders);
        registerSuperawesomeAdapters(context, registeredProviders);
        registerO7Adapters(context, registeredProviders);
        registerMytargetAdapters(context, registeredProviders);
        registerCrosspromoAdapters(context, registeredProviders);
        return registeredProviders;
    }

    private static void registerO7Adapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new O7OfflineBannerAdapter(context, BaseAdManager.AD_PROVIDER_O7OFFLINE, O7AdType.BANNER).setFingerPrint(5));
        registeredProviders.add(new NoBannerBannerAdapter(context, BaseAdManager.AD_PROVIDER_NO_BANNER, O7AdType.BANNER));
        registeredProviders.add(new NoRewardedAdapter(context, "NoClips", O7AdType.REWARDED));
    }

    private static void registerMobvistaAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new MobvistaNativeBannerAdapter(context, "mobvista", O7AdType.BANNER).setFingerPrint(65));
        registeredProviders.add(new MobvistaInterstitialAdapter(context, "mobvista", O7AdType.INTERSTITIAL));
        registeredProviders.add(new MobvistaNonRewardedAdapter(context, "mobvista-video", O7AdType.INTERSTITIAL));
        registeredProviders.add(new MobvistaRewardedAdapter(context, "mobvistaclips", O7AdType.REWARDED));
    }

    private static void registerChartboostAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new ChartboostNonRewardedAdapter(context, "chartboost", O7AdType.INTERSTITIAL, ChartboostCall.FIRST_CALL));
        registeredProviders.add(new ChartboostNonRewardedAdapter(context, "chartboost-2nd", O7AdType.INTERSTITIAL, ChartboostCall.SECOND_CALL));
        registeredProviders.add(new ChartboostRewardedAdapter(context, "ChartboostClips", O7AdType.REWARDED, ChartboostCall.FIRST_CALL));
        registeredProviders.add(new ChartboostRewardedAdapter(context, "ChartboostClips-2nd", O7AdType.REWARDED, ChartboostCall.SECOND_CALL));
    }

    private static void registerIqzoneAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new IQZoneBannerAdapter(context, BaseAdManager.AD_PROVIDER_IQZONE, O7AdType.BANNER).setFingerPrint(31));
        registeredProviders.add(new IQZoneBannerAdapter(context, "iqzone-2nd", O7AdType.BANNER).setFingerPrint(32));
        registeredProviders.add(new IQZoneNonRewardedAdapter(context, BaseAdManager.AD_PROVIDER_IQZONE, O7AdType.INTERSTITIAL));
        registeredProviders.add(new IQZoneNonRewardedAdapter(context, "iqzone-2nd", O7AdType.INTERSTITIAL));
        registeredProviders.add(new IQZoneRewardedAdapter(context, "IqzoneClips", O7AdType.REWARDED));
        registeredProviders.add(new IQZoneRewardedAdapter(context, "IqzoneClips-2nd", O7AdType.REWARDED));
        registeredProviders.add(new IQZoneNativeAdapter(context, BaseAdManager.AD_PROVIDER_IQZONE, O7AdType.NATIVE_AD));
    }

    private static void registerApplifierAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new ApplifierNonRewardedAdapter(context, "applifier", O7AdType.INTERSTITIAL));
        registeredProviders.add(new ApplifierNonRewardedAdapter(context, "applifier-2nd", O7AdType.INTERSTITIAL));
        registeredProviders.add(new ApplifierNonRewardedAdapter(context, "applifier-3rd", O7AdType.INTERSTITIAL));
        registeredProviders.add(new ApplifierRewardedAdapter(context, "ApplifierClips", O7AdType.REWARDED));
        registeredProviders.add(new ApplifierRewardedAdapter(context, "ApplifierClips-2nd", O7AdType.REWARDED));
        registeredProviders.add(new ApplifierRewardedAdapter(context, "ApplifierClips-3rd", O7AdType.REWARDED));
    }

    private static void registerApplovinAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new ApplovinBannerAdapter(context, AppLovinSdk.URI_SCHEME, O7AdType.BANNER).setFingerPrint(73));
        registeredProviders.add(new ApplovinBannerAdapter(context, "applovin-2nd", O7AdType.BANNER).setFingerPrint(74));
        registeredProviders.add(new ApplovinBannerAdapter(context, "applovin-13plus", O7AdType.BANNER).setFingerPrint(75).enableIBAMode(AdNetworkName.APPLOVIN));
        registeredProviders.add(new ApplovinNonRewardedAdapter(context, AppLovinSdk.URI_SCHEME, O7AdType.INTERSTITIAL));
        registeredProviders.add(new ApplovinNonRewardedAdapter(context, "applovin-2nd", O7AdType.INTERSTITIAL));
        registeredProviders.add(new ApplovinNonRewardedAdapter(context, "applovin-13plus", O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.APPLOVIN));
        registeredProviders.add(new ApplovinRewardedAdapter(context, "ApplovinClips", O7AdType.REWARDED));
        registeredProviders.add(new ApplovinRewardedAdapter(context, "ApplovinClips-2nd", O7AdType.REWARDED));
        registeredProviders.add(new ApplovinRewardedAdapter(context, "ApplovinClips-13plus", O7AdType.REWARDED).enableIBAMode(AdNetworkName.APPLOVIN));
    }

    private static void registerMopubAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new MoPubNonRewardedAdapter(context, "mopub", O7AdType.INTERSTITIAL));
        registeredProviders.add(new MoPubNonRewardedAdapter(context, "mopub-first", O7AdType.INTERSTITIAL));
        registeredProviders.add(new MoPubNonRewardedAdapter(context, "mopub-video", O7AdType.INTERSTITIAL));
        registeredProviders.add(new MoPubNonRewardedAdapter(context, BaseAdManager.AD_PROVIDER_MOPUB_TWITTER, O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.MOPUB));
        registeredProviders.add(new MoPubNonRewardedAdapter(context, "mopub-twitter-video", O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.MOPUB));
        registeredProviders.add(new MoPubRewardedAdapter(context, "MopubClips", O7AdType.REWARDED));
        registeredProviders.add(new MoPubRewardedAdapter(context, "MopubClips-13plus", O7AdType.REWARDED).enableIBAMode(AdNetworkName.MOPUB));
        registeredProviders.add(new MoPubRewardedAdapter(context, "MopubClips-first", O7AdType.REWARDED));
        registeredProviders.add(new MoPubBannerAdapter(context, "mopub", O7AdType.BANNER).setFingerPrint(9));
        registeredProviders.add(new MoPubBannerAdapter(context, BaseAdManager.AD_PROVIDER_MOPUB_TWITTER, O7AdType.BANNER).setFingerPrint(29).enableIBAMode(AdNetworkName.MOPUB));
        registeredProviders.add(new MoPubBannerAdapter(context, "mopub-first", O7AdType.BANNER).enableMopubFirstMode().setFingerPrint(62));
    }

    private static void registerSmaatoAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new SmaatoNonRewardedAdapter(context, BaseAdManager.AD_PROVIDER_SMAATO, O7AdType.INTERSTITIAL));
        registeredProviders.add(new SmaatoNonRewardedAdapter(context, BaseAdManager.AD_PROVIDER_SMAATO_2ND, O7AdType.INTERSTITIAL));
        registeredProviders.add(new SmaatoNonRewardedAdapter(context, BaseAdManager.AD_PROVIDER_SMAATO_13PLUS, O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.SMAATO));
        registeredProviders.add(new SmaatoRewardedAdapter(context, "SmaatoClips", O7AdType.REWARDED));
        registeredProviders.add(new SmaatoRewardedAdapter(context, "SmaatoClips-2nd", O7AdType.REWARDED));
        registeredProviders.add(new SmaatoRewardedAdapter(context, "SmaatoClips-13plus", O7AdType.REWARDED).enableIBAMode(AdNetworkName.SMAATO));
        registeredProviders.add(new SmaatoBannerAdapter(context, BaseAdManager.AD_PROVIDER_SMAATO, O7AdType.BANNER).setFingerPrint(52));
        registeredProviders.add(new SmaatoBannerAdapter(context, BaseAdManager.AD_PROVIDER_SMAATO_2ND, O7AdType.BANNER).setFingerPrint(60));
        registeredProviders.add(new SmaatoBannerAdapter(context, BaseAdManager.AD_PROVIDER_SMAATO_13PLUS, O7AdType.BANNER).setFingerPrint(61).enableIBAMode(AdNetworkName.SMAATO));
    }

    private static void registerFacebookAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new FacebookBannerAdapter(context, "facebook", O7AdType.BANNER).setFingerPrint(12).enableIBAMode(AdNetworkName.FACEBOOK));
        registeredProviders.add(new FacebookBannerAdapter(context, "facebook-2nd", O7AdType.BANNER).setFingerPrint(71).enableIBAMode(AdNetworkName.FACEBOOK));
        registeredProviders.add(new FacebookNonRewardedAdapter(context, "facebook", O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.FACEBOOK));
        registeredProviders.add(new FacebookNonRewardedAdapter(context, "facebook-2nd", O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.FACEBOOK));
        registeredProviders.add(new FacebookRewardedAdapter(context, "FacebookClips", O7AdType.REWARDED).enableIBAMode(AdNetworkName.FACEBOOK));
        registeredProviders.add(new FacebookRewardedAdapter(context, "FacebookClips-2nd", O7AdType.REWARDED).enableIBAMode(AdNetworkName.FACEBOOK));
        registeredProviders.add(new FacebookNativeAdapter(context, "facebook", O7AdType.NATIVE_AD).enableIBAMode(AdNetworkName.FACEBOOK));
        registeredProviders.add(new FacebookNativeAdapter(context, "facebook-2nd", O7AdType.NATIVE_AD).enableIBAMode(AdNetworkName.FACEBOOK));
    }

    private static void registerInmobiAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new InMobiBannerAdapter(context, BaseAdManager.AD_PROVIDER_INMOBI, O7AdType.BANNER).setFingerPrint(2));
        registeredProviders.add(new InMobiBannerAdapter(context, BaseAdManager.AD_PROVIDER_INMOBI_13PLUS, O7AdType.BANNER).setFingerPrint(35).enableIBAMode(AdNetworkName.INMOBI));
        registeredProviders.add(new InMobiNonRewardedAdapter(context, BuildConfig.SDK_NAME, O7AdType.INTERSTITIAL));
        registeredProviders.add(new InMobiNonRewardedAdapter(context, "inmobi-13plus", O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.INMOBI));
        registeredProviders.add(new InMobiRewardedAdapter(context, "InmobiClips", O7AdType.REWARDED));
        registeredProviders.add(new InMobiRewardedAdapter(context, "InmobiClips-2nd", O7AdType.REWARDED));
        registeredProviders.add(new InMobiRewardedAdapter(context, "InmobiClips-13plus", O7AdType.REWARDED).enableIBAMode(AdNetworkName.INMOBI));
    }

    private static void registerAdmobAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new AdmobBannerAdapter(context, BaseAdManager.AD_PROVIDER_ADMOB, O7AdType.BANNER).setFingerPrint(1).setNetworkName(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobBannerAdapter(context, "admob-13plus", O7AdType.BANNER).setFingerPrint(69).enableIBAMode(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobBannerAdapter(context, "admob-2nd", O7AdType.BANNER).setFingerPrint(70).setNetworkName(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobNonRewardedAdapter(context, AppLovinMediationProvider.ADMOB, O7AdType.INTERSTITIAL).setNetworkName(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobNonRewardedAdapter(context, "admob-13plus", O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobNonRewardedAdapter(context, "admob-2nd", O7AdType.INTERSTITIAL).setNetworkName(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobRewardedAdapter(context, "AdMobClips", O7AdType.REWARDED).setNetworkName(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobRewardedAdapter(context, "AdMobClips-2nd", O7AdType.REWARDED).setNetworkName(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobRewardedAdapter(context, "AdMobClips-13plus", O7AdType.REWARDED).enableIBAMode(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobNativeAdapter(context, AppLovinMediationProvider.ADMOB, O7AdType.NATIVE_AD).setNetworkName(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobNativeAdapter(context, "admob-2nd", O7AdType.NATIVE_AD).setNetworkName(AdNetworkName.ADMOB));
        registeredProviders.add(new AdmobNativeAdapter(context, "admob-13plus", O7AdType.NATIVE_AD).enableIBAMode(AdNetworkName.ADMOB));
    }

    private static void registerAdxAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new AdxBannerAdapter(context, BaseAdManager.AD_PROVIDER_ADX, O7AdType.BANNER).setFingerPrint(13).setNetworkName(AdNetworkName.ADX));
        registeredProviders.add(new AdxBannerAdapter(context, BaseAdManager.AD_PROVIDER_ADX_2ND, O7AdType.BANNER).setFingerPrint(36).setNetworkName(AdNetworkName.ADX));
        registeredProviders.add(new AdxBannerAdapter(context, BaseAdManager.AD_PROVIDER_ADX_13PLUS, O7AdType.BANNER).setFingerPrint(44).enableIBAMode(AdNetworkName.ADX));
        registeredProviders.add(new AdxNonRewardedAdapter(context, BaseAdManager.AD_PROVIDER_ADX, O7AdType.INTERSTITIAL).setNetworkName(AdNetworkName.ADX));
        registeredProviders.add(new AdxNonRewardedAdapter(context, BaseAdManager.AD_PROVIDER_ADX_2ND, O7AdType.INTERSTITIAL).setNetworkName(AdNetworkName.ADX));
        registeredProviders.add(new AdxNonRewardedAdapter(context, BaseAdManager.AD_PROVIDER_ADX_13PLUS, O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.ADX));
    }

    private static void registerVungleAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new VungleNonRewardedAdapter(context, h.INTEGRATION_NAME, O7AdType.INTERSTITIAL));
        registeredProviders.add(new VungleNonRewardedAdapter(context, "vungle-2nd", O7AdType.INTERSTITIAL));
        registeredProviders.add(new VungleRewardedAdapter(context, "VungleClips", O7AdType.REWARDED));
        registeredProviders.add(new VungleRewardedAdapter(context, "VungleClips-2nd", O7AdType.REWARDED));
    }

    private static void registerSupersonicAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new SupersonicNonRewardedAdapter(context, "supersonic", O7AdType.INTERSTITIAL));
        registeredProviders.add(new SupersonicNonRewardedAdapter(context, "supersonic-2nd", O7AdType.INTERSTITIAL));
        registeredProviders.add(new SupersonicRewardedAdapter(context, "SupersonicClips", O7AdType.REWARDED));
        registeredProviders.add(new SupersonicRewardedAdapter(context, "SupersonicClips-2nd", O7AdType.REWARDED));
    }

    private static void registerSuperawesomeAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new SuperawesomeBannerAdapter(context, "superawesome", O7AdType.BANNER).setFingerPrint(76));
        registeredProviders.add(new SuperawesomeNonRewardedAdapter(context, "superawesome", O7AdType.INTERSTITIAL));
        registeredProviders.add(new SuperawesomeRewardedAdapter(context, "SuperawesomeClips", O7AdType.REWARDED));
    }

    private static void registerMytargetAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new MytargetBannerAdapter(context, aa.i.bm, O7AdType.BANNER).setFingerPrint(78));
        registeredProviders.add(new MytargetBannerAdapter(context, "mytarget-13plus", O7AdType.BANNER).setFingerPrint(80).enableIBAMode(AdNetworkName.MYTARGET));
        registeredProviders.add(new MytargetNonRewardedAdapter(context, aa.i.bm, O7AdType.INTERSTITIAL));
        registeredProviders.add(new MytargetNonRewardedAdapter(context, "mytarget-13plus", O7AdType.INTERSTITIAL).enableIBAMode(AdNetworkName.MYTARGET));
        registeredProviders.add(new MytargetRewardedAdapter(context, "mytargetclips", O7AdType.REWARDED));
        registeredProviders.add(new MytargetRewardedAdapter(context, "mytargetclips-13plus", O7AdType.REWARDED).enableIBAMode(AdNetworkName.MYTARGET));
        registeredProviders.add(new MytargetNativeAdapter(context, aa.i.bm, O7AdType.NATIVE_AD));
        registeredProviders.add(new MytargetNativeAdapter(context, "mytarget-13plus", O7AdType.NATIVE_AD).enableIBAMode(AdNetworkName.MYTARGET));
    }

    private static void registerCrosspromoAdapters(Context context, Set<BaseAdapter> registeredProviders) {
        registeredProviders.add(new CrosspromoNonRewardedAdapter(context, "o7promo", O7AdType.INTERSTITIAL));
    }

    public static BaseAdapter createS2SAdapter(Context context, Handler uiHandler, BaseConfig managerConfig, DeviceSizeProvider deviceSizeProvider, String gridName, String s2sTemplateName, O7AdType adType) {
        if (gridName == null || s2sTemplateName == null) {
            return null;
        }
        if (adType == O7AdType.BANNER) {
            BaseAdapter adapter = new S2SBannerAdapter(context, gridName, adType, uiHandler, s2sTemplateName, managerConfig, deviceSizeProvider);
            return adapter;
        }
        BaseAdapter adapter2 = new S2SFullpageAdapter(context, gridName, adType, uiHandler, s2sTemplateName, managerConfig, deviceSizeProvider);
        return adapter2;
    }
}
