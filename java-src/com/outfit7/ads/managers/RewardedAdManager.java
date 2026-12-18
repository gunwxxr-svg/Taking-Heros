package com.outfit7.ads.managers;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.ClipConfig;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RewardedAdManager extends FullpageAdManager<ClipConfig> {
    public RewardedAdManager(Activity activity, ConfigurationParser configurationParser, AdSelector adSelector, AdProvidersRegistry adProvidersRegistry, Handler uiHandler, Handler handler, DeviceSizeProvider deviceSizeProvider, BaseEventHandler eventHandler, AdSummaryEventHandler adSummaryEventHandler) {
        super(activity, configurationParser, adSelector, adProvidersRegistry, uiHandler, handler, O7AdType.REWARDED, deviceSizeProvider, eventHandler, adSummaryEventHandler);
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public Class<ClipConfig> getManagerConfigClass() {
        return ClipConfig.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.managers.CommonAdManager
    public List<String> getGridProviderList() {
        return ((ClipConfig) getManagerConfig()).adRewardsProviders;
    }

    @Override // com.outfit7.ads.interfaces.O7NativeAd
    public boolean showNativeAd(Activity activity, Map<String, View> adViews, Map<String, Object> params) {
        return false;
    }

    @Override // com.outfit7.ads.interfaces.O7NativeAd
    public void closeNativeAd() {
    }
}
