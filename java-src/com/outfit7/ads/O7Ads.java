package com.outfit7.ads;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.Nullable;
import com.outfit7.ads.adapters.AdapterList;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7BannerAd;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.ads.interfaces.O7FullpageAd;
import com.outfit7.ads.interfaces.O7InlineBanner;
import com.outfit7.ads.interfaces.O7NativeAd;
import com.outfit7.ads.managers.InterstitialFetchManager;
import com.outfit7.ads.managers.ManagerRegistry;
import com.outfit7.ads.premiums.listeners.O7FloaterAd;
import com.outfit7.ads.summary.AdSummaryEventFileHandler;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.AgeGateInfo;
import com.outfit7.ads.utils.O7AdInfo;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.ads.utils.s2s.DeviceSizeProviderImpl;
import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.agegate.GenderGateState;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import java.util.Map;
import java.util.Set;
import junit.framework.Assert;

/* JADX INFO: loaded from: classes4.dex */
public class O7Ads {
    private static final String TAG = Logger.createTag(O7Ads.class);
    private static final AdProvidersRegistry mAdProvidersRegistry = new AdProvidersRegistry();
    private static final AdSummaryEventHandler mAdSummaryEventHandler = new AdSummaryEventFileHandler();
    private static boolean mIsDebugMode;
    private static boolean mIsInitialized;
    private static boolean mIsProvidersRegistered;
    private static boolean mIsTestMode;
    private static ManagerRegistry mManager;

    public static synchronized void registerProviders(Set<BaseAdapter> registerProviders) {
        if (mIsProvidersRegistered) {
            Logger.debug(TAG, "Ad providers are already registered. Ignoring this call...");
        } else {
            Assert.assertFalse("This method must be called before the call to 'init()'", mIsInitialized);
            for (BaseAdapter adapter : registerProviders) {
                Map<String, BaseAdapter> adProvidersMap = mAdProvidersRegistry.getAdProvidersMap(adapter.getAdType());
                adProvidersMap.put(adapter.getName(), adapter);
                Logger.debug(TAG, "Registering provider: %s", (Object) adapter);
            }
            mIsProvidersRegistered = true;
        }
    }

    public static O7AdInfo getO7AdInfo() {
        return mAdProvidersRegistry.getO7AdInfo();
    }

    public static void setAdTrackingEnabledStatus(boolean enableAdTracking) {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        mManager.getAgeGateInfo().setAdTrackingEnabledStatus(enableAdTracking);
    }

    public static boolean getAdTrackingEnabledStatus() {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        return mManager.getAgeGateInfo().getAdTrackingEnabledStatus();
    }

    public static void setAgeGateState(AgeGateState ageGateState, int yearOfBirth) {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        mManager.getAgeGateInfo().setAgeGateState(ageGateState, yearOfBirth);
    }

    public static void setAgeGateState(AgeGateState ageGateState, int yearOfBirth, int gender) {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        setAgeGateState(ageGateState, yearOfBirth);
        setAgeGateUserGender(gender);
    }

    public static void setAgeGateUserGender(int userGender) {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        mManager.getAgeGateInfo().setAgeGateUserGender(GenderGateState.getGenderGateStateByValue(userGender));
    }

    public static int getAgeGateUserGender() {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        return mManager.getAgeGateInfo().getAgeGateUserGender().getValue();
    }

    public static boolean isAgeGatePassed() {
        if (mManager != null) {
            return mManager.getAgeGateInfo().canPassAge();
        }
        Logger.error(TAG, "Must call O7Ads.init()", (Throwable) new Exception());
        return false;
    }

    public static synchronized void init(Activity activity, O7EventLogger eventLogger, @Nullable GridManager gridManager) {
        if (!mIsProvidersRegistered) {
            throw new IllegalStateException("Before calling this method, providers/adapters must be registered by calling 'registerProviders()' method");
        }
        if (!mIsInitialized) {
            mAdSummaryEventHandler.init(eventLogger.getBQTracker(), activity.getApplicationContext());
            AgeGateInfo ageGateInfo = new AgeGateInfo(mAdProvidersRegistry.getO7AdInfo(), activity.getApplicationContext());
            ConfigurationParser configurationParser = new ConfigurationParser(activity.getApplicationContext());
            DeviceSizeProvider deviceSizeProvider = new DeviceSizeProviderImpl(activity.getApplicationContext());
            mManager = new ManagerRegistry(activity, configurationParser, mAdProvidersRegistry, deviceSizeProvider, eventLogger, ageGateInfo, mAdSummaryEventHandler);
            if (gridManager != null) {
                gridManager.setAdProvidersCallback(mManager);
            }
            mIsInitialized = true;
        }
    }

    public static void onResume(Activity activity) {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        if (mManager != null) {
            mManager.onResume(activity);
        }
        mAdProvidersRegistry.onResume(activity);
    }

    public static void onPause(Activity activity) {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        if (mManager != null) {
            mManager.onPause(activity);
        }
        mAdProvidersRegistry.onPause(activity);
        mAdSummaryEventHandler.saveAdSummaryData();
    }

    public static O7BannerAd getBanners() {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        return (O7BannerAd) mManager.getAdManager(O7AdType.BANNER);
    }

    public static O7FullpageAd getInterstitials() {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        return (O7FullpageAd) mManager.getAdManager(O7AdType.INTERSTITIAL);
    }

    public static O7FullpageAd getRewardedVideos() {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        return (O7FullpageAd) mManager.getAdManager(O7AdType.REWARDED);
    }

    public static O7FloaterAd getFloaters() {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        return (O7FloaterAd) mManager.getAdManager(O7AdType.FLOATER);
    }

    public static O7NativeAd getNativeAds() {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        return (O7NativeAd) mManager.getAdManager(O7AdType.NATIVE_AD);
    }

    public static O7InlineBanner getInlineBanner() {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        return (O7InlineBanner) mManager.getAdManager(O7AdType.GAME_AD_INLINE_BANNER);
    }

    public static InterstitialFetchManager getInterstitialFetchManager() {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        return mManager.getInterstitialFetchManager();
    }

    public static void setDebugMode(boolean isDebugMode) {
        if (mManager != null) {
            mManager.setDebugMode(isDebugMode);
        }
        mIsDebugMode = isDebugMode;
    }

    public static boolean isDebugMode() {
        return mIsDebugMode;
    }

    public static void setTestMode(boolean isTestMode) {
        mIsTestMode = isTestMode;
        if (mManager != null) {
            mManager.setTestMode(isTestMode);
        }
    }

    public static boolean isTestMode() {
        return mIsTestMode;
    }

    public static void setupAdProviders(String adProviderPriority, boolean shouldReset) {
        Assert.assertNotNull("Must call O7Ads.init()", mManager);
        mManager.setupAdProviders(adProviderPriority, shouldReset);
    }

    public static Set<BaseAdapter> getAdapters(Context context) {
        return AdapterList.getAdapters(context);
    }
}
