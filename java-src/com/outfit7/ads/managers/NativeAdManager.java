package com.outfit7.ads.managers;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import com.outfit7.ads.adapters.NativeAdapter;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.configuration.NativeAdsConfig;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdInfo;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class NativeAdManager extends CommonFullpageAdManager<NativeAdsConfig> {
    public NativeAdManager(Activity activity, ConfigurationParser configurationParser, AdSelector adSelector, AdProvidersRegistry adProvidersRegistry, Handler uiHandler, Handler handler, DeviceSizeProvider deviceSizeProvider, BaseEventHandler eventHandler, AdSummaryEventHandler adSummaryEventHandler) {
        super(activity, configurationParser, adSelector, adProvidersRegistry, uiHandler, handler, O7AdType.NATIVE_AD, deviceSizeProvider, eventHandler, adSummaryEventHandler);
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public Class<NativeAdsConfig> getManagerConfigClass() {
        return NativeAdsConfig.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.managers.CommonAdManager
    public List<String> getGridProviderList() {
        return ((NativeAdsConfig) getManagerConfig()).gameWallNativeAdProviderList;
    }

    @Override // com.outfit7.ads.interfaces.O7NativeAd
    public boolean showNativeAd(Activity activity, Map<String, View> adViews, Map<String, Object> params) {
        if (isLoaded()) {
            boolean adShowed = ((NativeAdapter) this.mAdapter).showNativeAd(activity, adViews, this);
            return adShowed;
        }
        onAdShownFail(getAdType());
        if (this.mIsLoading || !isLoaded()) {
            return false;
        }
        resetAdapter();
        return false;
    }

    @Override // com.outfit7.ads.interfaces.O7NativeAd
    public void closeNativeAd() {
        if (isLoaded()) {
            ((NativeAdapter) this.mAdapter).closeNativeAd();
        }
        if (!this.mIsLoading && isLoaded()) {
            resetAdapter();
        }
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void softPause(O7AdInfo o7AdInfo) {
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void softResume(O7AdInfo o7AdInfo) {
    }
}
