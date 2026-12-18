package com.outfit7.talkingfriends.tests;

import android.content.SharedPreferences;
import com.outfit7.ads.utils.preferences.AdsPreferenceUtil;
import com.outfit7.talkingfriends.ad.AdManager;

/* JADX INFO: loaded from: classes3.dex */
public class AutomaticTesting {
    private static final String default_value = "Grid defined";

    public static String getSelectedBannerProvider() {
        SharedPreferences settings = AdManager.getAdManagerCallback().getPreferences();
        String selectedProvider = settings.getString(AdsPreferenceUtil.KEY_BANNER_PREFERENCES, "Grid defined");
        return selectedProvider;
    }

    public String getSelectedInterstitialProvider() {
        SharedPreferences settings = AdManager.getAdManagerCallback().getPreferences();
        String selectedProvider = settings.getString(AdsPreferenceUtil.KEY_INTERSTITIAL_PREFERENCES, "Grid defined");
        return selectedProvider;
    }

    public String getSelectedClipProvider() {
        SharedPreferences settings = AdManager.getAdManagerCallback().getPreferences();
        String selectedProvider = settings.getString(AdsPreferenceUtil.KEY_REWARDED_PREFERENCES, "Grid defined");
        return selectedProvider;
    }

    public static void setSelectedBannerProvider(String provider) {
        AdManager.getAdManagerCallback().getPreferences().edit().putString(AdsPreferenceUtil.KEY_BANNER_PREFERENCES, provider).apply();
    }

    public static void setSelectedInterstitialProvider(String provider) {
        AdManager.getAdManagerCallback().getPreferences().edit().putString(AdsPreferenceUtil.KEY_INTERSTITIAL_PREFERENCES, provider).apply();
    }

    public static void setSelectedClipProvider(String provider) {
        AdManager.getAdManagerCallback().getPreferences().edit().putString(AdsPreferenceUtil.KEY_REWARDED_PREFERENCES, provider).apply();
    }

    public static void resetSelectedBannerProvider() {
        AdManager.getAdManagerCallback().getPreferences().edit().putString(AdsPreferenceUtil.KEY_BANNER_PREFERENCES, "Grid defined").apply();
    }

    public static void resetSelectedInterstitialProvider() {
        AdManager.getAdManagerCallback().getPreferences().edit().putString(AdsPreferenceUtil.KEY_INTERSTITIAL_PREFERENCES, "Grid defined").apply();
    }

    public static void resetSelectedClipProvider() {
        AdManager.getAdManagerCallback().getPreferences().edit().putString(AdsPreferenceUtil.KEY_REWARDED_PREFERENCES, "Grid defined").apply();
    }
}
