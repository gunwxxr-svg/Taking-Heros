package com.outfit7.ads.adrollers;

import android.app.Activity;
import android.os.Handler;
import android.support.annotation.Nullable;
import com.outfit7.ads.adapters.BannerAdapter;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.configuration.BannerConfig;
import com.outfit7.ads.managers.BannerAdManager;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.selectors.AdSelectorCallback;
import com.outfit7.ads.utils.BannerRequestingABTest;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class BannerAdRoller {
    private static final long MAX_WAIT_TIME_FOR_NEXT_BANNER_FETCH_MIN = 5;
    private static final long NO_WORKING_AD_PROVIDER_REFRESH_INTERVAL_MILLIS = 5000;
    private static final String TAG = Logger.createTag(BannerAdRoller.class);
    private final BannerAdManager mAdManager;
    private final AdSelector mAdSelector;
    private BannerAdapter mAdapter;
    private BannerConfig mConfig;
    private Handler mHandler;
    private volatile boolean mIsAdRollerRunning;
    private long mLastProviderFetchTimeMillis;
    private volatile boolean mStopAdRoller;
    private final Handler mUiHandler;
    private BannerAdapter previousAdapter;
    private Timer timer;
    private boolean mIsRollerFirstStart = true;
    private boolean mIsFirstRun = true;
    private final Lock mLock = new ReentrantLock();
    private final Condition mRefreshBannerCondition = this.mLock.newCondition();
    private final Condition mSleepUntilNextWaterfallCycleCondition = this.mLock.newCondition();

    public BannerAdRoller(Handler handler, Handler uiHandler, BannerAdManager adManager, BannerConfig config, AdSelector adSelector) {
        this.mHandler = handler;
        this.mUiHandler = uiHandler;
        this.mAdManager = adManager;
        this.mConfig = config;
        this.mAdSelector = adSelector;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initTimer(final BannerAdapter adapter) {
        if (this.timer != null) {
            this.timer.cancel();
        }
        this.timer = new Timer("timer");
        TimerTask repeatedTask = new TimerTask() { // from class: com.outfit7.ads.adrollers.BannerAdRoller.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                adapter.getShownTime();
                if (BannerAdRoller.this.isBannerShownEnoughTime(adapter)) {
                    BannerAdRoller.this.timer.cancel();
                    BannerAdRoller.this.mLock.lock();
                    try {
                        BannerAdRoller.this.mRefreshBannerCondition.signal();
                    } finally {
                        BannerAdRoller.this.mLock.unlock();
                    }
                }
            }
        };
        this.timer.schedule(repeatedTask, 0L, 1000L);
    }

    public void setConfig(BannerConfig config) {
        this.mConfig = config;
    }

    @Nullable
    public BaseAdapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public BannerAdapter getPreviousAdapter() {
        return this.previousAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPreviousAdapter(BannerAdapter bannerAdapter) {
        this.previousAdapter = bannerAdapter;
    }

    public void start(final Activity activity) {
        this.mStopAdRoller = false;
        this.mHandler.post(new Runnable() { // from class: com.outfit7.ads.adrollers.BannerAdRoller.2
            @Override // java.lang.Runnable
            public void run() {
                int adRefreshIntervalMillis;
                BannerAdapter adapter;
                if (!BannerAdRoller.this.mStopAdRoller) {
                    BannerAdRoller.this.mIsAdRollerRunning = true;
                    Logger.debug(BannerAdRoller.TAG, "AdRoller starting ");
                    int rollerIteration = 0;
                    while (!BannerAdRoller.this.mStopAdRoller) {
                        int rollerIteration2 = rollerIteration + 1;
                        Logger.debug(BannerAdRoller.TAG, "AdRoller iteration: %s", (Object) Integer.valueOf(rollerIteration));
                        if (BannerAdRoller.this.mIsFirstRun) {
                            BannerAdRoller.this.showOfflineBanner(activity);
                        }
                        boolean newBannerFetched = false;
                        if (BannerAdRoller.this.mAdapter == null || BannerAdRoller.this.isBannerShownEnoughTime(BannerAdRoller.this.mAdapter)) {
                            if (BannerAdRoller.this.mAdapter != null) {
                                Logger.debug(BannerAdRoller.TAG, "Using overdue banner from previous session but fetching new one");
                                BannerAdRoller.this.setPreviousAdapter(BannerAdRoller.this.mAdapter);
                                BannerAdRoller.this.notifyBannerIsFetched(BannerAdRoller.this.mAdapter, activity, true, false);
                            }
                            BannerAdRoller.this.mAdapter = null;
                            adRefreshIntervalMillis = BannerAdRoller.this.getAdRefreshIntervalMillis();
                            adapter = (BannerAdapter) BannerAdRoller.this.mAdSelector.selectAd(activity, BannerAdRoller.this.mConfig, BannerAdRoller.this.mAdManager.getGridAndRegisteredProviders());
                            BannerAdRoller.this.mLastProviderFetchTimeMillis = System.currentTimeMillis();
                            newBannerFetched = true;
                        } else {
                            adapter = BannerAdRoller.this.mAdapter;
                            adRefreshIntervalMillis = (int) (((long) BannerAdRoller.this.getAdRefreshIntervalMillis()) - adapter.getShownTime());
                            Logger.debug(BannerAdRoller.TAG, "Not fetching new banner but reusing existing one, %s , as not enough time has passed. Will fetch new one in: %s ms", adapter.getName(), Integer.valueOf(adRefreshIntervalMillis));
                        }
                        if (BannerAdRoller.this.mStopAdRoller) {
                            if (adapter != null) {
                                Logger.debug(BannerAdRoller.TAG, "Banner was loaded but ad roller was stopped. So we save it for later use.");
                                BannerAdRoller.this.setPreviousAdapter(BannerAdRoller.this.mAdapter);
                                BannerAdRoller.this.mAdapter = adapter;
                                BannerAdRoller.this.mAdManager.clearBannerShownTimeStopwatch(false);
                            }
                        } else if (adapter == null) {
                            Logger.debug(BannerAdRoller.TAG, "Waterfall returned no fill");
                        } else {
                            BannerAdRoller.this.initTimer(adapter);
                            BannerAdRoller.this.setPreviousAdapter(BannerAdRoller.this.mAdapter);
                            BannerAdRoller.this.mAdapter = adapter;
                            BannerAdRoller.this.notifyBannerIsFetched(adapter, activity, false, newBannerFetched);
                            Logger.debug(BannerAdRoller.TAG, "Banner loaded. Sleeping for: %s, %s", Integer.valueOf(adRefreshIntervalMillis), adapter.getName());
                            BannerAdRoller.this.mLock.lock();
                            try {
                                try {
                                    BannerAdRoller.this.mRefreshBannerCondition.await(5L, TimeUnit.MINUTES);
                                    BannerAdRoller.this.mLock.unlock();
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                    BannerAdRoller.this.mLock.unlock();
                                }
                            } catch (Throwable th) {
                                BannerAdRoller.this.mLock.unlock();
                                throw th;
                            }
                        }
                        BannerAdRoller.this.mLock.lock();
                        try {
                            try {
                                if (BannerAdRoller.this.mStopAdRoller) {
                                    Logger.debug(BannerAdRoller.TAG, "AdRoller stopped");
                                } else if (adapter == null) {
                                    if (!BannerAdRoller.this.mIsFirstRun) {
                                        BannerAdRoller.this.showOfflineBanner(activity);
                                    }
                                    Logger.debug(BannerAdRoller.TAG, "Sleeping for %s ms, before restarting waterfall", (Object) 5000L);
                                    BannerAdRoller.this.mSleepUntilNextWaterfallCycleCondition.await(5000L, TimeUnit.MILLISECONDS);
                                }
                                BannerAdRoller.this.mLock.unlock();
                            } catch (InterruptedException e2) {
                                e2.printStackTrace();
                                BannerAdRoller.this.mLock.unlock();
                            }
                            BannerAdRoller.this.mIsFirstRun = false;
                            rollerIteration = rollerIteration2;
                        } catch (Throwable th2) {
                            BannerAdRoller.this.mLock.unlock();
                            throw th2;
                        }
                    }
                    BannerAdRoller.this.mIsAdRollerRunning = false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBannerIsFetched(final BannerAdapter adapter, final Activity activity, final boolean usingOverdueBannerDuringLoading, final boolean newBannerFetched) {
        this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adrollers.BannerAdRoller.3
            @Override // java.lang.Runnable
            public void run() {
                BannerAdRoller.this.mAdManager.onBannerLoaded(adapter, activity, usingOverdueBannerDuringLoading);
                if (newBannerFetched) {
                    BannerAdRoller.this.mAdManager.clearBannerShownTimeStopwatch(true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOfflineBanner(final Activity activity) {
        final BaseAdapter offlineBannerAdapter = this.mAdManager.getAdProvidersMap().get(BaseAdManager.AD_PROVIDER_O7OFFLINE);
        if (AdParams.O7Offline.bgndRes != null && offlineBannerAdapter != null) {
            offlineBannerAdapter.resetOperationCount();
            offlineBannerAdapter.setEventHandler(this.mAdManager.getEventHandler());
            offlineBannerAdapter.setAdProviderBEIdentifier("o7default");
            offlineBannerAdapter.setAdSummaryEventHandler(this.mAdManager.getAdSummaryEventHandler());
            Logger.debug(TAG, "Trying to show offline banner");
            this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adrollers.BannerAdRoller.4
                @Override // java.lang.Runnable
                public void run() {
                    if (offlineBannerAdapter != null) {
                        offlineBannerAdapter.fetch(activity, new AdSelectorCallback() { // from class: com.outfit7.ads.adrollers.BannerAdRoller.4.1
                            @Override // com.outfit7.ads.selectors.AdSelectorCallback
                            public void adLoadSuccess(String adapterName) {
                                Logger.debug(BannerAdRoller.TAG, "Offline banner fetched. Now showing it");
                                BannerAdRoller.this.setPreviousAdapter((BannerAdapter) offlineBannerAdapter);
                                BannerAdRoller.this.notifyBannerIsFetched((BannerAdapter) offlineBannerAdapter, activity, false, true);
                            }

                            @Override // com.outfit7.ads.selectors.AdSelectorCallback
                            public void adLoadFailed(String adapterName) {
                                Logger.debug(BannerAdRoller.TAG, "Offline banner fetch failed. Probably missing creative");
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAdRefreshIntervalMillis() {
        if (this.mAdManager.isDebugMode()) {
        }
        return this.mConfig.adRefreshInterval * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBannerShownEnoughTime(BannerAdapter adapter) {
        long shownTime = adapter.getShownTime();
        return shownTime >= ((long) getAdRefreshIntervalMillis());
    }

    public void stop() {
        if (this.mIsAdRollerRunning) {
            Logger.debug(TAG, "AdRoller stopping ");
        } else {
            Logger.debug(TAG, "AdRoller was not started. Doing nothing");
        }
        this.mStopAdRoller = true;
        this.mAdSelector.setTestGroup(BannerRequestingABTest.testGroupFromValue(this.mConfig.ext.gE.bannerRequestingWhileRunning));
        this.mAdSelector.forceStopSelector();
        this.mLock.lock();
        try {
            this.mRefreshBannerCondition.signal();
            this.mSleepUntilNextWaterfallCycleCondition.signal();
            this.mLock.unlock();
            BaseAdapter adapter = getAdapter();
            if (adapter != null) {
                adapter.hide();
            }
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public boolean isAdRollerStopped() {
        return this.mStopAdRoller;
    }
}
