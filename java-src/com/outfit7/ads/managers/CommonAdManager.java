package com.outfit7.ads.managers;

import android.app.Activity;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.outfit7.ads.adapters.AdNetworkName;
import com.outfit7.ads.adapters.AdOpenCloseCallback;
import com.outfit7.ads.adapters.AdapterList;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7Ad;
import com.outfit7.ads.interfaces.O7AdCallbacks;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.models.AdProviderGridDetails;
import com.outfit7.ads.models.AdProviderGridPayload;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.selectors.AdapterSkipReason;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.ads.utils.s2s.S2SDebugSettings;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CommonAdManager<T extends BaseConfig> implements O7Ad {
    private static final String TAG = Logger.createTag(CommonAdManager.class);
    private Activity mActivity;
    private final Map<String, BaseAdapter> mAdProvidersMap;
    private final AdSelector mAdSelector;
    private AdSummaryEventHandler mAdSummaryEventHandler;
    private final O7AdType mAdType;
    private O7AdCallbacks mCallback;
    private final ConfigurationParser mConfigurationParser;
    private DeviceSizeProvider mDeviceSizeProvider;
    private final BaseEventHandler mEventHandler;
    private final Handler mHandler;
    private AdOpenCloseCallback mInternalCallback;
    private boolean mIsDebugMode;
    private boolean mIsTestMode;
    private List<String> mManuallySelectedProviderList;
    private final Handler mUiHandler;
    private List<BaseAdapter> mGridAndRegisteredProviders = new LinkedList();
    private S2SDebugSettings mS2SDebugSettings = new S2SDebugSettings();

    public abstract List<String> getGridProviderList();

    public abstract Class<T> getManagerConfigClass();

    public CommonAdManager(Activity activity, ConfigurationParser configurationParser, AdSelector adSelector, AdProvidersRegistry adProvidersRegistry, Handler uiHandler, Handler handler, O7AdType adType, DeviceSizeProvider deviceSizeProvider, BaseEventHandler eventHandler, AdSummaryEventHandler adSummaryEventHandler) {
        this.mActivity = activity;
        this.mConfigurationParser = configurationParser;
        this.mAdSelector = adSelector;
        this.mAdProvidersMap = adProvidersRegistry.getAdProvidersMap(adType);
        this.mUiHandler = uiHandler;
        this.mAdType = adType;
        this.mEventHandler = eventHandler;
        this.mHandler = handler;
        this.mDeviceSizeProvider = deviceSizeProvider;
        this.mAdSummaryEventHandler = adSummaryEventHandler;
        FunNetworks.LIBRARY_VERSION = "12.11.17";
        FunNetworks.setBuild("free");
        FunNetworks.setVersion(Util.getVersionName(this.mActivity));
    }

    @Override // com.outfit7.ads.interfaces.O7Ad
    public synchronized void setManuallySelectedProviders(List<String> providerList) {
        try {
            if (providerList == null) {
                this.mManuallySelectedProviderList = null;
            } else {
                this.mManuallySelectedProviderList = new ArrayList();
                for (String providerName : providerList) {
                    if (!TextUtils.isEmpty(providerName)) {
                        this.mManuallySelectedProviderList.add(providerName);
                    }
                }
                if (Logger.isDebugEnabled()) {
                    Logger.debug(TAG, "Using manually selected providers. List: %s", (Object) Arrays.toString(this.mManuallySelectedProviderList.toArray()));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    synchronized List<String> getManuallySelectedProviderList() {
        return this.mManuallySelectedProviderList;
    }

    @Override // com.outfit7.ads.interfaces.O7Ad
    public void onResume(Activity activity) {
    }

    @Override // com.outfit7.ads.interfaces.O7Ad
    public void onPause(Activity activity) {
    }

    public boolean isDebugMode() {
        return this.mIsDebugMode;
    }

    protected void setDebugMode(boolean isDebugMode) {
        this.mIsDebugMode = isDebugMode;
        for (BaseAdapter adapter : this.mGridAndRegisteredProviders) {
            adapter.setDebugMode(isDebugMode);
        }
        this.mAdSelector.setDebugMode(isDebugMode);
    }

    protected void setTestMode(boolean isTestMode) {
        this.mIsTestMode = isTestMode;
        for (BaseAdapter adapter : this.mGridAndRegisteredProviders) {
            adapter.setTestMode(isTestMode);
        }
    }

    public void setupAdProviders() {
        getManagerHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.CommonAdManager.1
            @Override // java.lang.Runnable
            public void run() {
                List<String> gridProviderList;
                if (CommonAdManager.this.mManuallySelectedProviderList != null) {
                    gridProviderList = CommonAdManager.this.mManuallySelectedProviderList;
                } else {
                    gridProviderList = CommonAdManager.this.mS2SDebugSettings.shouldAddHardcodedS2SProviders(CommonAdManager.this.mActivity, CommonAdManager.this.mIsDebugMode) ? CommonAdManager.this.mS2SDebugSettings.addHardcodedS2SProvider(CommonAdManager.this.getGridProviderList(), CommonAdManager.this.mAdType) : CommonAdManager.this.getGridProviderList();
                }
                CommonAdManager.this.mGridAndRegisteredProviders = new ArrayList(CommonAdManager.this.intersectGridAndRegisteredProviders(gridProviderList).values());
                CommonAdManager.this.setTestMode(CommonAdManager.this.mIsTestMode);
                CommonAdManager.this.setDebugMode(CommonAdManager.this.mIsDebugMode);
                if (Logger.isDebugEnabled()) {
                    Logger.debug(CommonAdManager.TAG, "[setupAdProviders] Grid and registered providers intersected list for %s: %s", CommonAdManager.this.getAdType(), Arrays.toString(CommonAdManager.this.mGridAndRegisteredProviders.toArray()));
                }
                CommonAdManager.this.setupProviders();
            }
        });
    }

    public BaseEventHandler getEventHandler() {
        return this.mEventHandler;
    }

    public List<String> getPreferencesProviders() {
        List<String> gridProviders = getGridProviderList();
        if (this.mS2SDebugSettings.shouldAddHardcodedS2SProviders(this.mActivity, this.mIsDebugMode)) {
            gridProviders = this.mS2SDebugSettings.addHardcodedS2SProvider(gridProviders, this.mAdType);
        }
        return new ArrayList(intersectGridAndRegisteredProviders(gridProviders).keySet());
    }

    public Map<String, BaseAdapter> intersectGridAndRegisteredProviders(List<String> gridAdProviders) {
        Map<String, BaseAdapter> gridAndRegisteredProviders = new LinkedHashMap<>();
        for (int gridIndex = 0; gridIndex < gridAdProviders.size(); gridIndex++) {
            BaseAdapter adapter = processGridAdProvider(gridAdProviders.get(gridIndex), gridIndex);
            if (adapter != null) {
                gridAndRegisteredProviders.put(gridAdProviders.get(gridIndex), adapter);
            }
        }
        return gridAndRegisteredProviders;
    }

    private BaseAdapter processGridAdProvider(String gridAdProvider, int gridIndex) {
        BaseAdapter adapter;
        AdProviderGridPayload providerPayload = AdProviderGridPayload.getAdProviderGridPayload(gridAdProvider);
        if (providerPayload == null) {
            return null;
        }
        if (providerPayload.details.integrationType != AdProviderGridDetails.IntegrationType.s2s) {
            adapter = getAdProvidersMap().get(providerPayload.details.integrationData.sdkId);
            if (adapter == null) {
                Logger.warning(TAG, "BE sent an unknown %s provider: %s", getAdType(), providerPayload.details.integrationData.sdkId);
                return null;
            }
            adapter.setGridParams(providerPayload.placement);
        } else {
            String s2sProviderMapKeyName = providerPayload.providerBackendId + "<=>" + providerPayload.details.integrationData.templateName;
            adapter = getAdProvidersMap().get(s2sProviderMapKeyName);
            if (adapter == null) {
                adapter = AdapterList.createS2SAdapter(getActivity().getApplicationContext(), getUiHandler(), getManagerConfig(), this.mDeviceSizeProvider, providerPayload.providerBackendId, providerPayload.details.integrationData.templateName, getAdType());
                if (adapter == null) {
                    Logger.debug(TAG, "S2S providers aren't supported/used in this flavour");
                    return null;
                }
                adapter.setNetworkName(AdNetworkName.S2S);
                this.mAdProvidersMap.put(s2sProviderMapKeyName, adapter);
                Logger.debug(TAG, "S2S provider not in mAdProvidersMap, creating a new one");
            }
            if (adapter == null) {
                Logger.warning(TAG, "BE sent an unknown %s S2S provider %s", getAdType(), providerPayload.providerBackendId);
                return null;
            }
            adapter.setGridParams(providerPayload.providerPayloadJson);
        }
        adapter.setAdSummaryEventHandler(this.mAdSummaryEventHandler);
        adapter.setUiHandler(this.mUiHandler);
        adapter.setGridIndex(gridIndex);
        adapter.setEventHandler(getEventHandler());
        adapter.setAdProviderBEIdentifier(providerPayload.providerBackendId);
        if (providerPayload.adRequestTimeoutOverride != null) {
            adapter.setAdProviderAgeLimit(providerPayload.adRequestTimeoutOverride.adProviderAgeLimit);
        }
        if (providerPayload.adRequestTimeoutOverride != null) {
            adapter.setCoppaDynamic(providerPayload.adRequestTimeoutOverride.adCoppaDynamic);
        }
        if (TextUtils.isEmpty(adapter.getPlacementId())) {
            adapter.skipFetch(AdapterSkipReason.NO_PLACEMENT_FAIL);
        }
        if (!adapter.checkGridParams()) {
            Logger.error(TAG, "Adapter %s failed grid params check!", (Object) adapter.getName());
            return null;
        }
        adapter.setAgeGateInfo(getAdSelector().getAgeGateInfo());
        if (providerPayload.adRequestTimeoutOverride != null) {
            adapter.setTimeoutOverride(providerPayload.adRequestTimeoutOverride.adRequestTimeoutSeconds);
            return adapter;
        }
        return adapter;
    }

    public void setGridAndRegisteredProviders(List<BaseAdapter> mGridAndRegisteredProviders) {
        this.mGridAndRegisteredProviders = mGridAndRegisteredProviders;
    }

    protected void setupProviders() {
        for (final BaseAdapter adapter : this.mGridAndRegisteredProviders) {
            getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.CommonAdManager.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!adapter.isSetupDone()) {
                        adapter.setup(CommonAdManager.this.getActivity());
                        adapter.markSetupDone();
                    }
                }
            });
        }
    }

    public List<BaseAdapter> getGridAndRegisteredProviders() {
        return this.mGridAndRegisteredProviders;
    }

    protected ConfigurationParser getConfigurationParser() {
        return this.mConfigurationParser;
    }

    protected T getManagerConfig() {
        return (T) getConfigurationParser().getConfig(getManagerConfigClass());
    }

    @Override // com.outfit7.ads.interfaces.O7Ad
    public void setCallback(O7AdCallbacks callback) {
        this.mCallback = callback;
    }

    @Nullable
    public O7AdCallbacks getCallback() {
        return this.mCallback;
    }

    void setInternalCallback(AdOpenCloseCallback callback) {
        this.mInternalCallback = callback;
    }

    AdOpenCloseCallback getInternalCallback() {
        return this.mInternalCallback;
    }

    public Activity getActivity() {
        return this.mActivity;
    }

    Handler getManagerHandler() {
        return this.mHandler;
    }

    public Handler getUiHandler() {
        return this.mUiHandler;
    }

    AdSelector getAdSelector() {
        return this.mAdSelector;
    }

    public Map<String, BaseAdapter> getAdProvidersMap() {
        return this.mAdProvidersMap;
    }

    public O7AdType getAdType() {
        return this.mAdType;
    }

    public AdSummaryEventHandler getAdSummaryEventHandler() {
        return this.mAdSummaryEventHandler;
    }
}
