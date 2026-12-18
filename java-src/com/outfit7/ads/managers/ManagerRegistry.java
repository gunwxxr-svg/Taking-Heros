package com.outfit7.ads.managers;

import android.app.Activity;
import android.os.Handler;
import com.outfit7.ads.adapters.SoomlaManager;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.BannerConfig;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.configuration.InterstitialConfig;
import com.outfit7.ads.events.BannerEventHandler;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.events.FloaterEventHandler;
import com.outfit7.ads.events.InlineBannerEventHandler;
import com.outfit7.ads.events.NativeEventHandler;
import com.outfit7.ads.events.NonRewardedEventHandler;
import com.outfit7.ads.events.RewardedEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.selectors.BannerWaterfallAdSelector;
import com.outfit7.ads.selectors.FloaterWaterfallAdSelector;
import com.outfit7.ads.selectors.InlineBannerWaterfallAdSelector;
import com.outfit7.ads.selectors.NativeAdWaterfallAdSelector;
import com.outfit7.ads.selectors.NonRewardedWaterfallAdSelector;
import com.outfit7.ads.selectors.RewardedWaterfallAdSelector;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.AgeGateInfo;
import com.outfit7.ads.utils.HandlerFactory;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ManagerRegistry implements GridManager.AdProvidersCallback {
    private static final String TAG = Logger.createTag(ManagerRegistry.class);
    private AgeGateInfo mAgeGateInfo;
    private InterstitialFetchManager mInterstitialFetchManager;
    private final Map<O7AdType, CommonAdManager> mManagerRegistry = new HashMap();

    public ManagerRegistry(Activity activity, ConfigurationParser configurationParser, AdProvidersRegistry adProvidersMap, DeviceSizeProvider deviceSizeProvider, O7EventLogger eventLogger, AgeGateInfo ageGateInfo, AdSummaryEventHandler adSummaryEventHandler) {
        Handler uiHandler = HandlerFactory.createUiHandler();
        this.mAgeGateInfo = ageGateInfo;
        this.mInterstitialFetchManager = new InterstitialFetchManager((InterstitialConfig) configurationParser.getConfig(InterstitialConfig.class), activity);
        BaseEventHandler nonRewardedEventHandler = new NonRewardedEventHandler(eventLogger);
        BaseEventHandler rewardedEventHandler = new RewardedEventHandler(eventLogger);
        BaseEventHandler bannerEventHandler = new BannerEventHandler(eventLogger);
        BaseEventHandler floaterEventHandler = new FloaterEventHandler(eventLogger);
        BaseEventHandler nativeEventHandler = new NativeEventHandler(eventLogger);
        BaseEventHandler inlineBannerEventHandler = new InlineBannerEventHandler(eventLogger);
        AdSelector rewardedAdSelector = new RewardedWaterfallAdSelector(uiHandler, activity, ageGateInfo, rewardedEventHandler);
        AdSelector nonRewardedAdSelector = new NonRewardedWaterfallAdSelector(uiHandler, activity, ageGateInfo, nonRewardedEventHandler);
        AdSelector bannerAdSelector = new BannerWaterfallAdSelector(uiHandler, activity, ageGateInfo, bannerEventHandler);
        AdSelector floaterAdSelector = new FloaterWaterfallAdSelector(uiHandler, activity, ageGateInfo, floaterEventHandler);
        AdSelector nativeAdSelector = new NativeAdWaterfallAdSelector(uiHandler, activity, ageGateInfo, nativeEventHandler);
        AdSelector inlineBannerAdSelector = new InlineBannerWaterfallAdSelector(uiHandler, activity, ageGateInfo, inlineBannerEventHandler);
        CommonAdManager nonRewardedAds = new NonRewardedAdManager(activity, configurationParser, nonRewardedAdSelector, adProvidersMap, uiHandler, HandlerFactory.createHandler(NonRewardedAdManager.class), deviceSizeProvider, nonRewardedEventHandler, adSummaryEventHandler);
        CommonAdManager rewardedAds = new RewardedAdManager(activity, configurationParser, rewardedAdSelector, adProvidersMap, uiHandler, HandlerFactory.createHandler(RewardedAdManager.class), deviceSizeProvider, rewardedEventHandler, adSummaryEventHandler);
        CommonAdManager bannerAds = new BannerAdManager(activity, configurationParser, bannerAdSelector, adProvidersMap, uiHandler, HandlerFactory.createHandler(BannerAdManager.class), deviceSizeProvider, bannerEventHandler, adSummaryEventHandler);
        CommonAdManager floaterAds = new FloaterAdManager(activity, configurationParser, floaterAdSelector, adProvidersMap, uiHandler, HandlerFactory.createHandler(FloaterAdManager.class), deviceSizeProvider, floaterEventHandler, adSummaryEventHandler);
        CommonAdManager nativeAds = new NativeAdManager(activity, configurationParser, nativeAdSelector, adProvidersMap, uiHandler, HandlerFactory.createHandler(NativeAdManager.class), deviceSizeProvider, nativeEventHandler, adSummaryEventHandler);
        CommonAdManager inlineBannerAds = new InlineBannerAdManager(activity, configurationParser, inlineBannerAdSelector, adProvidersMap, uiHandler, HandlerFactory.createHandler(InlineBannerAdManager.class), deviceSizeProvider, inlineBannerEventHandler, adSummaryEventHandler);
        this.mManagerRegistry.put(O7AdType.BANNER, bannerAds);
        this.mManagerRegistry.put(O7AdType.INTERSTITIAL, nonRewardedAds);
        this.mManagerRegistry.put(O7AdType.REWARDED, rewardedAds);
        this.mManagerRegistry.put(O7AdType.FLOATER, floaterAds);
        this.mManagerRegistry.put(O7AdType.NATIVE_AD, nativeAds);
        this.mManagerRegistry.put(O7AdType.GAME_AD_INLINE_BANNER, inlineBannerAds);
    }

    public void onResume(Activity activity) {
        for (CommonAdManager adManager : this.mManagerRegistry.values()) {
            adManager.onResume(activity);
        }
        if (this.mInterstitialFetchManager != null) {
            this.mInterstitialFetchManager.onResume(activity);
        }
    }

    public void onPause(Activity activity) {
        for (CommonAdManager adManager : this.mManagerRegistry.values()) {
            adManager.onPause(activity);
        }
        if (this.mInterstitialFetchManager != null) {
            this.mInterstitialFetchManager.onPause(activity);
        }
    }

    public void setDebugMode(boolean isDebugMode) {
        for (CommonAdManager adManager : this.mManagerRegistry.values()) {
            adManager.setDebugMode(isDebugMode);
        }
    }

    public void setTestMode(boolean isTestMode) {
        for (CommonAdManager adManager : this.mManagerRegistry.values()) {
            adManager.setTestMode(isTestMode);
        }
    }

    public AgeGateInfo getAgeGateInfo() {
        return this.mAgeGateInfo;
    }

    public CommonAdManager getAdManager(O7AdType type) {
        return this.mManagerRegistry.get(type);
    }

    @Override // com.outfit7.funnetworks.grid.GridManager.AdProvidersCallback
    public void setupAdProviders(String adProviderPriority, boolean shouldReset) {
        Logger.debug(TAG, "Grid called setupAdProviders() callback");
        for (CommonAdManager adManager : this.mManagerRegistry.values()) {
            if (adManager instanceof BannerAdManager) {
                SoomlaManager.initSoomlaIfSetInGrid(adManager.getActivity(), (BannerConfig) adManager.getManagerConfig());
            }
            adManager.setupAdProviders();
            if (adManager instanceof NonRewardedAdManager) {
                this.mInterstitialFetchManager.initialize((InterstitialConfig) adManager.getConfigurationParser().getConfig(InterstitialConfig.class));
                this.mManagerRegistry.get(O7AdType.INTERSTITIAL).setInternalCallback(this.mInterstitialFetchManager);
            }
        }
    }

    public InterstitialFetchManager getInterstitialFetchManager() {
        return this.mInterstitialFetchManager;
    }
}
