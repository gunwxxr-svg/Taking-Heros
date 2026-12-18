package com.outfit7.ads.managers;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.configuration.InterstitialConfig;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class NonRewardedAdManager extends FullpageAdManager<InterstitialConfig> {
    public NonRewardedAdManager(Activity activity, ConfigurationParser configurationParser, AdSelector adSelector, AdProvidersRegistry adProviderList, Handler uiHandler, Handler mHandler, DeviceSizeProvider deviceSizeProvider, BaseEventHandler eventHandler, AdSummaryEventHandler adSummaryEventHandler) {
        super(activity, configurationParser, adSelector, adProviderList, uiHandler, mHandler, O7AdType.INTERSTITIAL, deviceSizeProvider, eventHandler, adSummaryEventHandler);
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public Class<InterstitialConfig> getManagerConfigClass() {
        return InterstitialConfig.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.managers.CommonAdManager
    public List<String> getGridProviderList() {
        return ((InterstitialConfig) getManagerConfig()).fullPageAdProviders;
    }

    @Override // com.outfit7.ads.interfaces.O7NativeAd
    public boolean showNativeAd(Activity activity, Map<String, View> adViews, Map<String, Object> params) {
        return false;
    }

    @Override // com.outfit7.ads.interfaces.O7NativeAd
    public void closeNativeAd() {
    }
}
