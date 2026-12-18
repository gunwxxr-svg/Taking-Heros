package com.outfit7.ads.selectors;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.widget.Toast;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.AgeGateInfo;
import com.outfit7.ads.utils.BannerRequestingABTest;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WaterfallAdSelector<T extends BaseConfig> implements AdSelectorCallback, AdSelector<T> {
    private static final String TAG = Logger.createTag(WaterfallAdSelector.class);
    private int interruptedProviderListIndex;
    private boolean isSelectorForceStopped;
    private final O7AdType mAdType;
    private AgeGateInfo mAgeGateInfo;
    private final Context mContext;
    private boolean mCycleBanners;
    private BaseEventHandler mEventHandler;
    private boolean mIsDebugMode;
    private boolean mIsLoaded;
    private Toast mToast;
    private final Handler mUiHandler;
    private final Lock mLock = new ReentrantLock();
    private final Condition mCond = this.mLock.newCondition();
    private BannerRequestingABTest bannerRequestingAbTest = BannerRequestingABTest.GROUP_A;
    private List<BaseAdapter> mPreviouslyLoadedAdapterList = new ArrayList();

    protected abstract long getTimeout(T t);

    public WaterfallAdSelector(O7AdType adType, Handler uiHandler, Context context, AgeGateInfo ageGateInfo, BaseEventHandler eventHandler) {
        this.mUiHandler = uiHandler;
        this.mAdType = adType;
        this.mContext = context.getApplicationContext();
        this.mAgeGateInfo = ageGateInfo;
        this.mEventHandler = eventHandler;
    }

    @Override // com.outfit7.ads.selectors.AdSelector
    public AgeGateInfo getAgeGateInfo() {
        return this.mAgeGateInfo;
    }

    @Override // com.outfit7.ads.selectors.AdSelector
    @Nullable
    public BaseAdapter selectAd(Activity activity, T config, List<BaseAdapter> gridAndRegisteredProviders) {
        this.isSelectorForceStopped = false;
        if (!Util.isOnline(activity.getApplicationContext())) {
            Logger.debug(TAG, "We are offline. Doing nothing...");
            return null;
        }
        this.mEventHandler.onWaterfallStarted();
        BaseAdapter adProvider = fetchAd(activity, config, gridAndRegisteredProviders);
        if (adProvider == null) {
            this.mPreviouslyLoadedAdapterList.clear();
            return adProvider;
        }
        this.mPreviouslyLoadedAdapterList.add(adProvider);
        return adProvider;
    }

    private boolean isAdSelectionForceStopped(int index) {
        if (!this.isSelectorForceStopped) {
            return false;
        }
        switch (this.bannerRequestingAbTest) {
            case GROUP_B:
                Logger.debug(TAG, "AdSelector is stopped by force, stopping provider selection. Will begin from index = %s [GroupB]", (Object) Integer.valueOf(index));
                this.interruptedProviderListIndex = index;
                return true;
            case GROUP_C:
                Logger.debug(TAG, "AdSelector is stopped by force, stopping provider selection. Will begin from start [GroupC]");
                this.interruptedProviderListIndex = 0;
                return true;
            default:
                Logger.debug(TAG, "AdSelector is stopped by force, but we continue fetching [GroupA]");
                return false;
        }
    }

    @Nullable
    private BaseAdapter fetchAd(final Activity activity, T config, List<BaseAdapter> gridAndRegisteredProviders) {
        BaseAdapter adProvider;
        AdapterSkipReason adapterSkipReason;
        BaseAdapter adProvider2 = null;
        this.mLock.lock();
        int index = 0;
        try {
            if (this.interruptedProviderListIndex > 0) {
                index = this.interruptedProviderListIndex;
                Logger.debug(TAG, "Waterfall selection was interrupted, continuing with index %s", (Object) Integer.valueOf(this.interruptedProviderListIndex));
                this.interruptedProviderListIndex = 0;
            }
            while (index < gridAndRegisteredProviders.size()) {
                final BaseAdapter adapter = gridAndRegisteredProviders.get(index);
                if (isAdSelectionForceStopped(index)) {
                    this.mLock.unlock();
                    return null;
                }
                if (this.mCycleBanners && this.mPreviouslyLoadedAdapterList.contains(adapter)) {
                    adapter.skipFetch(AdapterSkipReason.DEBUG_FAIL);
                } else if (!getAgeGateInfo().isProviderAgeGatePassed(adapter.getAdProviderAgeLimit())) {
                    adapter.skipFetch(AdapterSkipReason.PROVIDER_AGE_GATE_FAIL);
                } else if (!adapter.isIBAMode() || (adapterSkipReason = getAgeGateInfo().canTrackAndShowAgeGatePassedAds(adapter.getNetworkName().toString())) == AdapterSkipReason.PASSED) {
                    if (adapter.isForceIBAFilters()) {
                        AdapterSkipReason adapterSkipReason2 = getAgeGateInfo().canTrackAndShowAgeGatePassedAds(adapter.getNetworkName().toString());
                        adapter.setIBAFiltersPassed(adapterSkipReason2 == AdapterSkipReason.PASSED);
                        Logger.debug(TAG, "adapter.isForceIBAFilters() passed = %s", (Object) Boolean.valueOf(adapterSkipReason2 == AdapterSkipReason.PASSED));
                    }
                    String debugMsg = adapter.getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.mAdType + " trying to load";
                    showToast(debugMsg);
                    Logger.debug(TAG, debugMsg);
                    adapter.resetOperationCount();
                    getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.selectors.WaterfallAdSelector.1
                        @Override // java.lang.Runnable
                        public void run() {
                            adapter.fetch(activity, WaterfallAdSelector.this);
                        }
                    });
                    if (!this.mCond.await(getTimeout(config), TimeUnit.SECONDS)) {
                        String debugMsg2 = adapter.getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.mAdType + " timed out after " + getTimeout(config) + "s.";
                        showToast(debugMsg2);
                        Logger.debug(TAG, debugMsg2);
                        adapter.timeout();
                    } else {
                        if (this.mIsLoaded) {
                            adProvider2 = adapter;
                            String debugMsg3 = adapter.getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.mAdType + " loaded";
                            showToast(debugMsg3);
                            Logger.debug(TAG, debugMsg3);
                            break;
                        }
                        String debugMsg4 = adapter.getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.mAdType + " failed to load";
                        showToast(debugMsg4);
                        Logger.debug(TAG, debugMsg4);
                    }
                } else {
                    String debugMsg5 = adapter.getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.mAdType + " is a 13plus ad and we are not allowed to fetch it";
                    Logger.debug(TAG, debugMsg5);
                    showToast(debugMsg5);
                    adapter.skipFetch(adapterSkipReason);
                }
                index++;
            }
            this.mLock.unlock();
            adProvider = adProvider2;
        } catch (InterruptedException e) {
            this.mLock.unlock();
            adProvider = adProvider2;
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
        if (adProvider == null && gridAndRegisteredProviders.size() != 0) {
            Logger.debug(TAG, "All " + this.mAdType + " ad providers in waterfall returned no fill. " + gridAndRegisteredProviders);
        } else if (gridAndRegisteredProviders.size() == 0) {
            String debugMsg6 = "For " + this.mAdType + ", there are no providers registered";
            Logger.warning(TAG, debugMsg6);
            showToast(debugMsg6);
        }
        return adProvider;
    }

    @Override // com.outfit7.ads.selectors.AdSelectorCallback
    public void adLoadSuccess(String adapterName) {
        this.mLock.lock();
        try {
            this.mIsLoaded = true;
            this.mCond.signal();
        } finally {
            this.mLock.unlock();
        }
    }

    @Override // com.outfit7.ads.selectors.AdSelectorCallback
    public void adLoadFailed(String adapterName) {
        this.mLock.lock();
        try {
            this.mIsLoaded = false;
            this.mCond.signal();
        } finally {
            this.mLock.unlock();
        }
    }

    public Handler getUiHandler() {
        return this.mUiHandler;
    }

    public void setCycleBanners(boolean cycleBanners) {
        this.mCycleBanners = cycleBanners;
    }

    @Override // com.outfit7.ads.selectors.AdSelector
    public void setDebugMode(boolean isDebugMode) {
        this.mIsDebugMode = isDebugMode;
    }

    private void showToast(final String msg) {
        getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.selectors.WaterfallAdSelector.2
            @Override // java.lang.Runnable
            public void run() {
                if (WaterfallAdSelector.this.mIsDebugMode) {
                    if (WaterfallAdSelector.this.mToast == null) {
                        WaterfallAdSelector.this.mToast = Toast.makeText(WaterfallAdSelector.this.mContext, "", 0);
                        int verticalPosition = 0;
                        switch (AnonymousClass3.$SwitchMap$com$outfit7$ads$interfaces$O7AdType[WaterfallAdSelector.this.mAdType.ordinal()]) {
                            case 1:
                                verticalPosition = 17;
                                break;
                            case 2:
                                verticalPosition = 80;
                                break;
                            case 3:
                                verticalPosition = 48;
                                break;
                        }
                        WaterfallAdSelector.this.mToast.setGravity(verticalPosition | 17, 0, 0);
                    }
                    WaterfallAdSelector.this.mToast.setText(msg);
                    WaterfallAdSelector.this.mToast.show();
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.outfit7.ads.selectors.WaterfallAdSelector$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$outfit7$ads$interfaces$O7AdType = new int[O7AdType.values().length];

        static {
            try {
                $SwitchMap$com$outfit7$ads$interfaces$O7AdType[O7AdType.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$outfit7$ads$interfaces$O7AdType[O7AdType.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$outfit7$ads$interfaces$O7AdType[O7AdType.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $SwitchMap$com$outfit7$ads$utils$BannerRequestingABTest = new int[BannerRequestingABTest.values().length];
            try {
                $SwitchMap$com$outfit7$ads$utils$BannerRequestingABTest[BannerRequestingABTest.GROUP_B.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$outfit7$ads$utils$BannerRequestingABTest[BannerRequestingABTest.GROUP_C.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$outfit7$ads$utils$BannerRequestingABTest[BannerRequestingABTest.GROUP_A.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    @Override // com.outfit7.ads.selectors.AdSelector
    public void forceStopSelector() {
        Logger.debug(TAG, "forceStopSelector");
        this.isSelectorForceStopped = true;
    }

    @Override // com.outfit7.ads.selectors.AdSelector
    public void setTestGroup(BannerRequestingABTest bannerRequestingAbTest) {
        if (bannerRequestingAbTest != this.bannerRequestingAbTest) {
            Logger.debug(TAG, "Changing banner rolling ABTest(bRWR) = %s [%s]", bannerRequestingAbTest, bannerRequestingAbTest.name());
            this.bannerRequestingAbTest = bannerRequestingAbTest;
        }
    }
}
