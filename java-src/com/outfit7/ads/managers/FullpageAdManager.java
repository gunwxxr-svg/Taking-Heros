package com.outfit7.ads.managers;

import android.app.Activity;
import android.os.Handler;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdInfo;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7FullpageAd;
import com.outfit7.ads.interfaces.O7SoftCallbacks;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FullpageAdManager<T extends BaseConfig> extends CommonFullpageAdManager<T> implements O7FullpageAd {
    private static final String TAG = Logger.createTag(FullpageAdManager.class);
    private O7SoftCallbacks mSoftCallbacks;

    public FullpageAdManager(Activity activity, ConfigurationParser configurationParser, AdSelector adSelector, AdProvidersRegistry adProvidersRegistry, Handler uiHandler, Handler handler, O7AdType adType, DeviceSizeProvider deviceSizeProvider, BaseEventHandler eventHandler, AdSummaryEventHandler adSummaryEventHandler) {
        super(activity, configurationParser, adSelector, adProvidersRegistry, uiHandler, handler, adType, deviceSizeProvider, eventHandler, adSummaryEventHandler);
    }

    @Override // com.outfit7.ads.interfaces.O7FullpageAd
    public void setSoftCallback(O7SoftCallbacks callback) {
        this.mSoftCallbacks = callback;
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void softPause(O7AdInfo o7AdInfo) {
        if (this.mSoftCallbacks != null) {
            this.mSoftCallbacks.softPause(o7AdInfo);
        }
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void softResume(O7AdInfo o7AdInfo) {
        if (this.mSoftCallbacks != null) {
            this.mSoftCallbacks.softResume(o7AdInfo);
        }
    }

    @Override // com.outfit7.ads.interfaces.O7FullpageAd
    public void show(Activity activity) {
        Logger.debug(TAG, "isAdLoaded: %s", (Object) Boolean.valueOf(isLoaded()));
        if (isLoaded()) {
            this.mAdapter.show(activity, this);
        } else {
            onAdShownFail(getAdType());
        }
        if (!this.mIsLoading && isLoaded()) {
            resetAdapter();
        }
    }

    @Override // com.outfit7.ads.interfaces.O7FullpageAd
    public String getProviderBEIdentifier() {
        if (this.mAdapter != null) {
            return this.mAdapter.getAdProviderBEIdentifier();
        }
        return null;
    }
}
