package com.outfit7.ads.managers;

import android.app.Activity;
import android.os.Handler;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.adapters.InlineBannerAdapter;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.configuration.InlineBannerConfig;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.events.InlineBannerEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7InlineBanner;
import com.outfit7.ads.nativeads.GameAdCallback;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.funnetworks.util.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class InlineBannerAdManager extends CommonAdManager<InlineBannerConfig> implements O7InlineBanner {
    public static final String TAG = Logger.createTag(InlineBannerAdManager.class);
    private Activity activity;
    private GameAdCallback callback;
    private InlineBannerEventHandler eventHandler;
    private InlineBannerAdapter mAdapter;

    public InlineBannerAdManager(Activity activity, ConfigurationParser configurationParser, AdSelector adSelector, AdProvidersRegistry adProvidersRegistry, Handler uiHandler, Handler handler, DeviceSizeProvider deviceSizeProvider, BaseEventHandler eventHandler, AdSummaryEventHandler adSummaryEventHandler) {
        super(activity, configurationParser, adSelector, adProvidersRegistry, uiHandler, handler, O7AdType.GAME_AD_INLINE_BANNER, deviceSizeProvider, eventHandler, adSummaryEventHandler);
        this.eventHandler = (InlineBannerEventHandler) eventHandler;
        this.activity = activity;
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public List<String> getGridProviderList() {
        return getManagerConfig().inlineBannerAdProviderList;
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public Class<InlineBannerConfig> getManagerConfigClass() {
        return InlineBannerConfig.class;
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    protected void setupProviders() {
        if (Logger.isDebugEnabled()) {
            Logger.verbose(TAG, "InlineBannerAdManager: setupProviders, List size: %s", (Object) Integer.valueOf(getGridAndRegisteredProviders().size()));
        }
        for (final BaseAdapter adapter : getGridAndRegisteredProviders()) {
            getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.InlineBannerAdManager.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!adapter.isSetupDone()) {
                        if (adapter instanceof InlineBannerAdapter) {
                            ((InlineBannerAdapter) adapter).setup(InlineBannerAdManager.this.getActivity(), InlineBannerAdManager.this.callback);
                            InlineBannerAdManager.this.mAdapter = (InlineBannerAdapter) adapter;
                            InlineBannerAdManager.this.mAdapter.setEventHandler(InlineBannerAdManager.this.eventHandler);
                            InlineBannerAdManager.this.mAdapter.setRetryTime(InlineBannerAdManager.this.getManagerConfig().ad.bannerLoadTimeSecond);
                            adapter.markSetupDone();
                            return;
                        }
                        Logger.warning(InlineBannerAdManager.TAG, "Registered some ad providers but no InlineBanner provider was registered");
                    }
                }
            });
        }
    }

    @Override // com.outfit7.ads.interfaces.O7InlineBanner
    public void setGameAdCallback(GameAdCallback callback) {
        this.callback = callback;
    }

    @Override // com.outfit7.ads.interfaces.O7InlineBanner
    public GameAdCallback getGameAdCallback() {
        return this.callback;
    }

    @Override // com.outfit7.ads.interfaces.O7InlineBanner
    public void inlineBannerShowFailed(String id, String reason) {
        if (this.mAdapter != null) {
            this.mAdapter.showFail(id, reason);
        }
    }

    @Override // com.outfit7.ads.interfaces.O7InlineBanner
    public void startFetchInlineBanner(String id) {
        if (this.mAdapter != null) {
            this.mAdapter.fetch(this.activity, id);
        }
    }

    @Override // com.outfit7.ads.interfaces.O7InlineBanner
    public void inlineBannerShow(String id) {
        if (this.mAdapter != null) {
            this.mAdapter.show(this.activity, id);
        }
    }

    @Override // com.outfit7.ads.interfaces.O7InlineBanner
    public void inlineBannerClicked(String id) {
        if (this.mAdapter != null) {
            this.mAdapter.click(this.activity, id);
        }
    }

    @Override // com.outfit7.ads.interfaces.O7InlineBanner
    public void inlineBannerClosed(String id) {
        if (this.mAdapter != null) {
            this.mAdapter.close(this.activity, id, false);
        }
    }

    @Override // com.outfit7.ads.interfaces.O7InlineBanner
    public void inlineBannerDisappeared(String id) {
        if (this.mAdapter != null) {
            this.mAdapter.disappear(this.activity, id);
        }
    }
}
