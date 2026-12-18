package com.outfit7.talkingfriends;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.FrameLayout;
import com.outfit7.ads.O7Ads;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.interfaces.O7AdCallbacks;
import com.outfit7.ads.interfaces.O7AdInfo;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7BannerAd;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.ads.interfaces.O7FullpageAd;
import com.outfit7.ads.interfaces.O7NativeAd;
import com.outfit7.ads.interfaces.O7SoftCallbacks;
import com.outfit7.ads.models.GridLegacyCheckPayload;
import com.outfit7.ads.utils.Util;
import com.outfit7.ads.utils.preferences.AdsPreferenceUtil;
import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.gui.view.recordermenu.OnBannerChangeListener;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class O7AdsManager implements O7AdCallbacks, O7SoftCallbacks, View.OnLayoutChangeListener {
    private static final int BANNER_CONTAINER_SIZE = 51;
    private static final String KEY_IS_LEGACY_ADS_FORCED = "isLegacyGrid";
    private O7BannerAd mBannerAds;
    private FrameLayout mBannerContainer;
    private int mDefaultClipPoints;
    private O7FullpageAd mInterstitialAds;
    private O7NativeAd mNativeAds;
    private O7FullpageAd mRewardedAds;
    private MainProxy main;
    private List<OnBannerChangeListener> onBannerChangeListeners;
    private static final String TAG = O7AdsManager.class.getSimpleName();
    private static final long APP_START_TIME = System.currentTimeMillis();
    public static boolean USE_O7_ADS_LIBRARY = true;

    public void onCreate(MainProxy main, O7EventLogger eventLogger) {
        this.main = main;
        boolean isLegacyAdProvidersGridForced = PreferenceManager.getDefaultSharedPreferences(main).getBoolean(KEY_IS_LEGACY_ADS_FORCED, false);
        USE_O7_ADS_LIBRARY = isLegacyAdProvidersGridForced ? false : true;
        Logger.debug(TAG, "Using new O7 Ads SDK Library: " + USE_O7_ADS_LIBRARY);
        this.onBannerChangeListeners = new LinkedList();
        registerAdProviders(main.getApplicationContext());
        O7Ads.init(main.getActivity(), eventLogger, null);
        O7Ads.getInterstitialFetchManager().startFetchingInterstitials();
        this.mInterstitialAds = O7Ads.getInterstitials();
        this.mRewardedAds = O7Ads.getRewardedVideos();
        this.mBannerAds = O7Ads.getBanners();
        this.mNativeAds = O7Ads.getNativeAds();
        this.mInterstitialAds.setCallback(this);
        this.mRewardedAds.setCallback(this);
        this.mBannerAds.setCallback(this);
        this.mNativeAds.setCallback(this);
        this.mInterstitialAds.setSoftCallback(this);
        this.mRewardedAds.setSoftCallback(this);
    }

    public void setAgeGateState(int ageGateState, int yearOfBirth) {
        O7Ads.setAgeGateState(AgeGateState.getAgeGateStateByValue(ageGateState), yearOfBirth);
    }

    public void setDefaultClipPoints(int value) {
        this.mDefaultClipPoints = value;
    }

    public void onPause(Activity activity) {
        O7Ads.onPause(activity);
    }

    public void onResume(Activity activity) {
        setDebugPreferences(activity.getApplicationContext());
        O7Ads.onResume(activity);
        boolean adTrackingDisabled = PreferenceManager.getDefaultSharedPreferences(activity).getBoolean(AdsPreferenceUtil.KEY_AD_TRACKING_DISABLED, false);
        O7Ads.setAdTrackingEnabledStatus(adTrackingDisabled ? false : true);
        if (USE_O7_ADS_LIBRARY && this.mRewardedAds != null) {
            fetchRewarded(activity);
        }
    }

    public void showBanners(Activity activity, FrameLayout container) {
        this.mBannerContainer = container;
        this.mBannerContainer.removeOnLayoutChangeListener(this);
        this.mBannerContainer.addOnLayoutChangeListener(this);
        this.mBannerAds.show(activity, container);
        notifyBannerChangeListeners();
    }

    public void hideBanners() {
        this.mBannerAds.hide();
        notifyBannerChangeListeners();
    }

    private void notifyBannerChangeListeners() {
        int bannerHeightInPx = getBannerHeightInPx(this.main);
        for (OnBannerChangeListener onBannerChangeListener : this.onBannerChangeListeners) {
            onBannerChangeListener.onBannerChange(bannerHeightInPx);
        }
    }

    public void disableBanners() {
        hideBanners();
        if (this.mBannerContainer != null) {
            this.mBannerContainer.setVisibility(8);
        }
    }

    public int getBannerHeightInPx(Context context) {
        if (this.mBannerContainer == null || this.mBannerContainer.getVisibility() == 8) {
            return 0;
        }
        int height = this.mBannerContainer.getHeight();
        if (height == 0) {
            return (int) (51.0f * context.getResources().getDisplayMetrics().density);
        }
        return height;
    }

    public void fetchNativeAd(Activity activity) {
        if (this.mNativeAds != null) {
            this.mNativeAds.fetch(activity);
        }
    }

    public boolean isNativeAdLoaded() {
        if (this.mNativeAds != null) {
            return this.mNativeAds.isLoaded();
        }
        return false;
    }

    public boolean showNativeAd(Activity activity, Map<String, View> adViews, Map<String, Object> params) {
        if (this.mNativeAds != null) {
            return this.mNativeAds.showNativeAd(activity, adViews, params);
        }
        return false;
    }

    public void closeNativeAd() {
        if (this.mNativeAds != null) {
            this.mNativeAds.closeNativeAd();
        }
    }

    public boolean showInterstitial(Activity activity) {
        boolean isLoaded = this.mInterstitialAds.isLoaded();
        if (isLoaded) {
            this.mInterstitialAds.show(activity);
        }
        return isLoaded;
    }

    public void fetchRewarded(Activity activity) {
        this.mRewardedAds.fetch(activity);
    }

    public boolean haveRewarded() {
        return this.mRewardedAds.isLoaded();
    }

    public void showRewarded(Activity activity) {
        this.mRewardedAds.show(activity);
    }

    private void registerAdProviders(Context context) {
        Set<BaseAdapter> adapterSet = O7Ads.getAdapters(context);
        O7Ads.registerProviders(adapterSet);
    }

    private void setDebugPreferences(Context context) {
        if (this.mRewardedAds != null && this.mInterstitialAds != null && this.mBannerAds != null) {
            String customAdName = AdsPreferenceUtil.readAdsWaterfallPreference(context, AdsPreferenceUtil.KEY_REWARDED_PREFERENCES);
            if (customAdName != null) {
                this.mRewardedAds.setManuallySelectedProviders(Arrays.asList(customAdName));
            } else {
                this.mRewardedAds.setManuallySelectedProviders(null);
            }
            String customAdName2 = AdsPreferenceUtil.readAdsWaterfallPreference(context, AdsPreferenceUtil.KEY_INTERSTITIAL_PREFERENCES);
            if (customAdName2 != null) {
                this.mInterstitialAds.setManuallySelectedProviders(Arrays.asList(customAdName2));
            } else {
                this.mInterstitialAds.setManuallySelectedProviders(null);
            }
            String customAdName3 = AdsPreferenceUtil.readAdsWaterfallPreference(context, AdsPreferenceUtil.KEY_BANNER_PREFERENCES);
            if (customAdName3 != null) {
                this.mBannerAds.setManuallySelectedProviders(Arrays.asList(customAdName3));
            } else {
                this.mBannerAds.setManuallySelectedProviders(null);
            }
            String customAdName4 = AdsPreferenceUtil.readAdsWaterfallPreference(context, AdsPreferenceUtil.KEY_NATIVE_ADS_PREFERENCES);
            if (customAdName4 != null) {
                this.mNativeAds.setManuallySelectedProviders(Arrays.asList(customAdName4));
            } else {
                this.mNativeAds.setManuallySelectedProviders(null);
            }
            O7Ads.setDebugMode(AdsPreferenceUtil.isAdsPreferenceChecked(context, "debugMode"));
            O7Ads.setTestMode(AdsPreferenceUtil.isAdsPreferenceChecked(context, AdsPreferenceUtil.KEY_TEST_PREFERENCES));
        }
    }

    @Override // com.outfit7.ads.interfaces.O7AdCallbacks
    public void onAdShowSuccess(O7AdInfo adInfo) {
        switch (adInfo.getAdType()) {
            case INTERSTITIAL:
                this.main.interstitialShown();
                break;
        }
    }

    @Override // com.outfit7.ads.interfaces.O7AdCallbacks
    public void onAdShowFail(O7AdType adType) {
    }

    @Override // com.outfit7.ads.interfaces.O7AdCallbacks
    public void onAdLoadSuccess(O7AdInfo adInfo) {
        switch (adInfo.getAdType()) {
            case REWARDED:
                this.main.clipLoaded(adInfo.getAdapter().getAdProviderBEIdentifier());
                break;
            case INTERSTITIAL:
                this.main.interstitialLoaded();
                break;
            case NATIVE_AD:
                this.main.nativeAdLoaded(adInfo.getAdapter().getName());
                break;
        }
    }

    @Override // com.outfit7.ads.interfaces.O7AdCallbacks
    public void onAdLoadFail(O7AdType adType) {
        switch (adType) {
            case NATIVE_AD:
                this.main.nativeAdLoadFail();
                break;
        }
    }

    @Override // com.outfit7.ads.interfaces.O7AdCallbacks
    public void onAdClosed(O7AdInfo adInfo, boolean isReward) {
        if (adInfo.getAdType() == O7AdType.REWARDED && isReward) {
            this.main.gotClipPoints(adInfo.getAdapter().getAdProviderBEIdentifier(), this.mDefaultClipPoints);
        } else if (adInfo.getAdType() == O7AdType.NATIVE_AD) {
            this.main.nativeAdClosed();
        }
    }

    @Override // com.outfit7.ads.interfaces.O7AdCallbacks
    public void onAdClicked(O7AdInfo adInfo) {
        if (adInfo.getAdapter().getName() == BaseAdManager.AD_PROVIDER_O7OFFLINE) {
            this.main.houseAdClicked();
        }
    }

    @Override // com.outfit7.ads.interfaces.O7SoftCallbacks
    public void softPause(O7AdInfo o7AdInfo) {
        this.main.softPause();
    }

    @Override // com.outfit7.ads.interfaces.O7SoftCallbacks
    public void softResume(O7AdInfo o7AdInfo) {
        this.main.softResume();
    }

    private boolean isLegacyAdProvidersGridForced(Context context) {
        try {
            GridLegacyCheckPayload payload = (GridLegacyCheckPayload) Util.usePeriodicAdsOverGridAds(context, GridLegacyCheckPayload.class);
            if (payload == null) {
                payload = (GridLegacyCheckPayload) com.outfit7.funnetworks.util.Util.JSONToObj(context, GridManager.FILE_JSON_RESPONSE, GridLegacyCheckPayload.class);
            } else {
                Logger.debug(TAG, "Periodic grid is newer than grid. Using its values");
            }
            if (payload != null) {
                return payload.ad.legacyAdProvidersGridForced;
            }
        } catch (IOException e) {
        }
        return false;
    }

    public void setIsLegacyAdsProviderForced() {
        SharedPreferences.Editor prefs = PreferenceManager.getDefaultSharedPreferences(this.main.getApplicationContext()).edit();
        boolean isLegacyAdProvidersGridForced = isLegacyAdProvidersGridForced(this.main);
        prefs.putBoolean(KEY_IS_LEGACY_ADS_FORCED, isLegacyAdProvidersGridForced).apply();
        Logger.debug(TAG, "Grid is Legacy ADS SDK AdProviders Grid Forced: " + isLegacyAdProvidersGridForced);
    }

    public void setupAdProviders(String adProviderPriority, boolean shouldReset) {
        O7Ads.setupAdProviders(adProviderPriority, shouldReset);
    }

    public void addOnBannerChangeListener(OnBannerChangeListener onBannerChangeListener) {
        this.onBannerChangeListeners.add(onBannerChangeListener);
    }

    public void removeOnBannerChangeListener(OnBannerChangeListener onBannerChangeListener) {
        this.onBannerChangeListeners.remove(onBannerChangeListener);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        notifyBannerChangeListeners();
    }

    private static class JSONResponse implements NonObfuscatable {
        public long adFullScreenTimespan = 300;
        public Ad ad = new Ad();

        public static class Ad implements NonObfuscatable {
            public long adDelayFirstInterstitialCallSec = 30;
        }

        private JSONResponse() {
        }
    }
}
