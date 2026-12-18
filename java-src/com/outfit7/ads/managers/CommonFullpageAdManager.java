package com.outfit7.ads.managers;

import android.app.Activity;
import android.os.Handler;
import com.outfit7.ads.adapters.AdOpenCloseCallback;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdInfo;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7AdapterInfo;
import com.outfit7.ads.interfaces.O7NativeAd;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CommonFullpageAdManager<T extends BaseConfig> extends CommonAdManager<T> implements O7NativeAd, AdOpenCloseCallback {
    private static final String TAG = Logger.createTag(CommonFullpageAdManager.class);
    volatile BaseAdapter mAdapter;
    boolean mIsLoading;

    public CommonFullpageAdManager(Activity activity, ConfigurationParser configurationParser, AdSelector adSelector, AdProvidersRegistry adProvidersRegistry, Handler uiHandler, Handler handler, O7AdType adType, DeviceSizeProvider deviceSizeProvider, BaseEventHandler eventHandler, AdSummaryEventHandler adSummaryEventHandler) {
        super(activity, configurationParser, adSelector, adProvidersRegistry, uiHandler, handler, adType, deviceSizeProvider, eventHandler, adSummaryEventHandler);
    }

    @Override // com.outfit7.ads.interfaces.O7NativeAd
    public void fetch(final Activity activity) {
        if (this.mIsLoading) {
            Logger.debug(TAG, "Already fetching...");
        } else {
            this.mIsLoading = true;
            getManagerHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.CommonFullpageAdManager.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    if (CommonFullpageAdManager.this.mAdapter == null) {
                        CommonFullpageAdManager.this.mAdapter = CommonFullpageAdManager.this.getAdSelector().selectAd(activity, CommonFullpageAdManager.this.getManagerConfig(), CommonFullpageAdManager.this.getGridAndRegisteredProviders());
                    }
                    CommonFullpageAdManager.this.getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.CommonFullpageAdManager.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (CommonFullpageAdManager.this.getCallback() != null) {
                                Logger.debug(CommonFullpageAdManager.TAG, "fetch() Notifying consumer that ad was loaded: %s", (Object) Boolean.valueOf(CommonFullpageAdManager.this.isLoaded()));
                                if (CommonFullpageAdManager.this.mAdapter == null) {
                                    CommonFullpageAdManager.this.getCallback().onAdLoadFail(CommonFullpageAdManager.this.getAdType());
                                } else {
                                    CommonFullpageAdManager.this.getCallback().onAdLoadSuccess(new O7AdInfo(CommonFullpageAdManager.this.getAdType(), CommonFullpageAdManager.this.mAdapter));
                                }
                            }
                        }
                    });
                    CommonFullpageAdManager.this.mIsLoading = false;
                }
            });
        }
    }

    @Override // com.outfit7.ads.interfaces.O7NativeAd
    public boolean isLoaded() {
        return this.mAdapter != null;
    }

    protected void resetAdapter() {
        getManagerHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.CommonFullpageAdManager.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(CommonFullpageAdManager.TAG, "resetAdapter() Resetting adapter");
                CommonFullpageAdManager.this.mAdapter = null;
            }
        });
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdShown(O7AdapterInfo adapter) {
        Logger.debug(TAG, "adapter: %s", (Object) adapter.getName());
        if (getCallback() != null) {
            getCallback().onAdShowSuccess(new O7AdInfo(getAdType(), adapter));
        }
        if (getInternalCallback() != null) {
            getInternalCallback().onAdShown(adapter);
        }
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdShownFail(O7AdType adType) {
        if (getCallback() != null) {
            getCallback().onAdShowFail(adType);
        }
        if (getInternalCallback() != null) {
            getInternalCallback().onAdShownFail(adType);
        }
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdClosed(O7AdapterInfo adapter, boolean isReward) {
        Logger.debug(TAG, "adapter: %s, isReward: %s", adapter.getName(), Boolean.valueOf(isReward));
        if (getCallback() != null) {
            getCallback().onAdClosed(new O7AdInfo(getAdType(), adapter), isReward);
        }
        if (getInternalCallback() != null) {
            getInternalCallback().onAdClosed(adapter, isReward);
        }
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdClicked(O7AdapterInfo adapter) {
        Logger.debug(TAG, "adapter: %s", (Object) adapter.getName());
        if (getCallback() != null) {
            getCallback().onAdClicked(new O7AdInfo(getAdType(), adapter));
        }
        if (getInternalCallback() != null) {
            getInternalCallback().onAdClicked(adapter);
        }
    }
}
