package com.outfit7.ads.managers;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Handler;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.outfit7.ads.O7Ads;
import com.outfit7.ads.adapters.AdOpenCloseCallback;
import com.outfit7.ads.adapters.FullpageAdapter;
import com.outfit7.ads.configuration.InterstitialConfig;
import com.outfit7.ads.interfaces.O7AdInfo;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7AdapterInfo;
import com.outfit7.ads.models.InterstitialTransition;
import com.outfit7.ads.utils.HandlerFactory;
import com.outfit7.funnetworks.util.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class InterstitialFetchManager implements AdOpenCloseCallback {
    private static final String TAG = Logger.createTag(InterstitialFetchManager.class);
    private Activity mActivity;
    private InterstitialConfig mConfig;
    private int mInterstitialInitialSilenceSessions;
    private int mInterstitialInitialSilenceTime;
    private long mInterstitialLastShownTime;
    private String[] mInterstitialPreloadTimeouts;
    private int mInterstitialShownCount;
    private String[] mInterstitialTimeouts;
    private volatile boolean mIsAdRollerRunning;
    private boolean mIsInitialized;
    private int mSessionCount;
    private boolean mStopFetching;
    private long sessionTimeStart = 0;
    private long sessionTimeSinceInstall = 0;
    private long lastUpdateTime = 0;
    private boolean mGotConfigurations = false;
    private boolean mStartFetchingAfterInit = false;
    private boolean mFetchingInvoked = false;
    private boolean isCurrentlyPaused = false;
    private boolean mNeedsReinit = false;
    private List<InterstitialTransition> mTransitions = new ArrayList();
    private final Lock mLock = new ReentrantLock();
    private final Condition mSleepUntilNextIterationCondition = this.mLock.newCondition();
    private Handler mFetchingHandler = HandlerFactory.createHandler(getClass());

    InterstitialFetchManager(InterstitialConfig config, Activity activity) {
        this.mConfig = config;
        this.mActivity = activity;
    }

    public void initialize(InterstitialConfig config) {
        if (this.mIsInitialized && this.mNeedsReinit) {
            this.mConfig = config;
            if (this.mConfig != null && this.mConfig.ad != null && this.mConfig.ad.aC != null && this.mConfig.ad.aC.transitions != null && this.mConfig.ad.aC.interstitialPreloadTimeouts != null && this.mConfig.ad.aC.interstitialTimeouts != null && this.mConfig.ad.aC.interstitialPreloadTimeouts.length > 0 && this.mConfig.ad.aC.interstitialTimeouts.length > 0) {
                this.mInterstitialInitialSilenceTime = this.mConfig.ad.aC.interstitialInitialSilenceTime;
                this.mInterstitialInitialSilenceSessions = this.mConfig.ad.aC.interstitialInitialSilenceSessions;
                this.mTransitions.clear();
                for (InterstitialConfig.ISTs o : this.mConfig.ad.aC.transitions) {
                    InterstitialTransition it = new InterstitialTransition();
                    it.setTransitionFrom(o.from);
                    it.setTransitionTo(o.to);
                    this.mTransitions.add(it);
                }
                this.mInterstitialPreloadTimeouts = this.mConfig.ad.aC.interstitialPreloadTimeouts;
                this.mInterstitialTimeouts = this.mConfig.ad.aC.interstitialTimeouts;
                this.mGotConfigurations = true;
                Logger.debug(TAG, "Interstitial manager re-init: refreshed settings from GRID.");
                if (this.mStartFetchingAfterInit) {
                    Logger.debug(TAG, "Interstitial manager starting immediately.");
                    startFetchingInterstitials(0L);
                }
                this.mNeedsReinit = false;
                return;
            }
            Logger.error(TAG, "Configurations were incomplete (re-init). Will not fetch interstitials! Please use manual mode instead (O7Ads namespace - fetch & show)");
            this.mNeedsReinit = true;
            return;
        }
        initialize();
    }

    public void initialize() {
        if (!this.mIsInitialized) {
            this.mIsInitialized = true;
            readSessionTimeSinceInstall(this.mActivity);
            SharedPreferences prefs = this.mActivity.getSharedPreferences("prefs", 0);
            int sessionCountSetting = prefs.getInt("m_session_count", 0);
            this.mSessionCount = sessionCountSetting;
            prefs.edit().putInt("m_session_count", sessionCountSetting + 1).apply();
            Logger.debug(TAG, "InterstitialManager initialize() - mSessionCount=" + this.mSessionCount + " sessionTimeSinceInstall=" + this.sessionTimeSinceInstall + "s");
            if (this.mConfig != null && this.mConfig.ad != null && this.mConfig.ad.aC != null && this.mConfig.ad.aC.transitions != null && this.mConfig.ad.aC.interstitialPreloadTimeouts != null && this.mConfig.ad.aC.interstitialTimeouts != null && this.mConfig.ad.aC.interstitialPreloadTimeouts.length > 0 && this.mConfig.ad.aC.interstitialTimeouts.length > 0) {
                this.mInterstitialInitialSilenceTime = this.mConfig.ad.aC.interstitialInitialSilenceTime;
                this.mInterstitialInitialSilenceSessions = this.mConfig.ad.aC.interstitialInitialSilenceSessions;
                for (InterstitialConfig.ISTs o : this.mConfig.ad.aC.transitions) {
                    InterstitialTransition it = new InterstitialTransition();
                    it.setTransitionFrom(o.from);
                    it.setTransitionTo(o.to);
                    this.mTransitions.add(it);
                }
                this.mInterstitialPreloadTimeouts = this.mConfig.ad.aC.interstitialPreloadTimeouts;
                this.mInterstitialTimeouts = this.mConfig.ad.aC.interstitialTimeouts;
                if (this.mInterstitialLastShownTime == 0) {
                    this.mInterstitialLastShownTime = System.currentTimeMillis();
                }
                this.mGotConfigurations = true;
                Logger.debug(TAG, "Interstitial manager is now configured and ready.");
                this.mNeedsReinit = false;
                if (this.mStartFetchingAfterInit) {
                    Logger.debug(TAG, "Interstitial manager starting immediately.");
                    startFetchingInterstitials(0L);
                    return;
                }
                return;
            }
            Logger.error(TAG, "Configurations were incomplete. Will not fetch interstitials! Please use manual mode instead (O7Ads namespace - fetch & show)");
            this.mNeedsReinit = true;
        }
    }

    public boolean showInterstitial(String transitionFrom, String transitionTo) {
        if (!this.mGotConfigurations) {
            Logger.debug(TAG, "Configurations were incomplete. Will not fetch interstitials! Please use manual mode instead (O7Ads namespace - fetch & show)");
            return false;
        }
        if (!haveInterstitial()) {
            if (this.mIsAdRollerRunning) {
                int iPreloadTimeout = getTimeToWaitBeforePreloadingNext();
                int secondsPassed = (int) ((System.currentTimeMillis() - this.mInterstitialLastShownTime) / 1000);
                int secondsToPreload = iPreloadTimeout - secondsPassed;
                if (secondsToPreload < 0) {
                    secondsToPreload = 0;
                }
                if (!initialSilenceOrSessionsReached()) {
                    Logger.debug(TAG, "Interstitial initial silence time not reached! Will not show anything.");
                    return false;
                }
                Logger.debug(TAG, "Interstitial will preload after " + secondsToPreload + " seconds, not doing anything now.");
                return false;
            }
            Logger.debug(TAG, "No interstitial is currently available - not showing anything. Will retry fetching and will show on the next attempt.");
            startFetchingInterstitials(0L);
            return false;
        }
        boolean isAllowedTransition = false;
        for (InterstitialTransition transition : this.mTransitions) {
            if (transition.transitionEqualsTo(transitionFrom, transitionTo)) {
                isAllowedTransition = true;
                break;
            }
            Logger.debug(TAG, "Transition not allowed!");
        }
        if (isAllowedTransition && enoughTimeSinceLastInterstitialPassedToShow()) {
            this.mInterstitialShownCount++;
            this.mInterstitialLastShownTime = System.currentTimeMillis();
            O7Ads.getInterstitials().show(this.mActivity);
            startFetchingInterstitials(500L);
        } else {
            Logger.debug(TAG, "Interstitial not allowed on this transition or not enough time passed!");
        }
        return true;
    }

    public void startFetchingInterstitials() {
        if (!this.mFetchingInvoked) {
            this.mFetchingInvoked = true;
            if (this.mIsInitialized) {
                Logger.debug(TAG, "Interstitial manager starting immediately.");
                startFetchingInterstitials(0L);
            } else {
                this.mStartFetchingAfterInit = true;
                Logger.debug(TAG, "Interstitial manager not initialised yet, will start fetching after it initialises.");
            }
        }
    }

    public void stopFetchingInterstitials() {
        if (this.mIsAdRollerRunning) {
            Logger.debug(TAG, "Interstitial fetcher stopping ");
        } else {
            Logger.debug(TAG, "Interstitial fetcher was not started. Doing nothing");
        }
        this.mStopFetching = true;
    }

    private void startFetchingInterstitials(long delayMs) {
        this.mStopFetching = false;
        this.mFetchingHandler.postDelayed(new Runnable() { // from class: com.outfit7.ads.managers.InterstitialFetchManager.1
            @Override // java.lang.Runnable
            public void run() {
                InterstitialFetchManager.this.mIsAdRollerRunning = true;
                Logger.debug(InterstitialFetchManager.TAG, "Fetching interstitial started.");
                int rollerIteration = 0;
                while (!InterstitialFetchManager.this.mStopFetching) {
                    boolean interstitialLoaded = InterstitialFetchManager.this.haveInterstitial();
                    if (interstitialLoaded) {
                        Logger.debug(InterstitialFetchManager.TAG, "Got an interstitial!");
                        InterstitialFetchManager.this.stopFetchingInterstitials();
                    }
                    if (!interstitialLoaded && InterstitialFetchManager.this.initialSilenceOrSessionsReached() && InterstitialFetchManager.this.enoughTimeSinceLastInterstitialPassedToPreload()) {
                        Logger.debug(InterstitialFetchManager.TAG, "Roller Fetching interstitial now. Iteration: " + rollerIteration);
                        O7Ads.getInterstitials().fetch(InterstitialFetchManager.this.mActivity);
                    }
                    if (!InterstitialFetchManager.this.initialSilenceOrSessionsReached()) {
                        Logger.debug(InterstitialFetchManager.TAG, "Initial silence not yet reached. Iteration: " + rollerIteration);
                    }
                    rollerIteration++;
                    InterstitialFetchManager.this.mLock.lock();
                    try {
                        try {
                            if (InterstitialFetchManager.this.mStopFetching) {
                                Logger.debug(InterstitialFetchManager.TAG, "Interstitial fetcher stopped");
                            }
                            InterstitialFetchManager.this.mSleepUntilNextIterationCondition.await(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
                            InterstitialFetchManager.this.mLock.unlock();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                            InterstitialFetchManager.this.mLock.unlock();
                        }
                    } catch (Throwable th) {
                        InterstitialFetchManager.this.mLock.unlock();
                        throw th;
                    }
                }
                InterstitialFetchManager.this.mIsAdRollerRunning = false;
            }
        }, delayMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean initialSilenceOrSessionsReached() {
        long time_since_install = this.sessionTimeSinceInstall + ((long) ((int) ((System.currentTimeMillis() - this.lastUpdateTime) / 1000)));
        boolean initialSilenceTimeoutReached = time_since_install > ((long) this.mInterstitialInitialSilenceTime);
        boolean initialSessionCountTimeoutReached = this.mSessionCount >= this.mInterstitialInitialSilenceSessions;
        return initialSessionCountTimeoutReached || initialSilenceTimeoutReached;
    }

    private boolean enoughTimeSinceLastInterstitialPassedToShow() {
        String showTimeout;
        if (this.mInterstitialTimeouts.length - 1 >= this.mInterstitialShownCount) {
            showTimeout = this.mInterstitialTimeouts[this.mInterstitialShownCount];
        } else {
            showTimeout = this.mInterstitialTimeouts[this.mInterstitialTimeouts.length - 1];
        }
        if (showTimeout == null) {
            Logger.debug(TAG, "No show timeout for interstitial with index " + this.mInterstitialShownCount + " was found.");
            return false;
        }
        int iShowTimeout = Integer.parseInt(showTimeout);
        int secondsPassed = (int) ((System.currentTimeMillis() - this.mInterstitialLastShownTime) / 1000);
        if (secondsPassed > iShowTimeout) {
            Logger.debug(TAG, "Enough time has passed since last interstitial show, can show a new one.");
            return true;
        }
        Logger.debug(TAG, "Not enough time has passed, wait for " + (iShowTimeout - secondsPassed) + " more seconds before showing interstitial.");
        return false;
    }

    private int getTimeToWaitBeforePreloadingNext() {
        String preloadTimeout;
        if (this.mInterstitialPreloadTimeouts.length - 1 >= this.mInterstitialShownCount) {
            preloadTimeout = this.mInterstitialPreloadTimeouts[this.mInterstitialShownCount];
        } else {
            preloadTimeout = this.mInterstitialPreloadTimeouts[this.mInterstitialPreloadTimeouts.length - 1];
        }
        if (preloadTimeout == null) {
            Logger.debug(TAG, "No preload timeout for interstitial with index " + this.mInterstitialShownCount + " was found.");
            return -1;
        }
        return Integer.parseInt(preloadTimeout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean enoughTimeSinceLastInterstitialPassedToPreload() {
        if (this.isCurrentlyPaused) {
            Logger.debug(TAG, "App is currently in paused state, will skip this iteration and not fetch.");
            return false;
        }
        int iPreloadTimeout = getTimeToWaitBeforePreloadingNext();
        if (iPreloadTimeout == -1) {
            Logger.debug(TAG, "iPreloadTimeout == -1");
            return false;
        }
        int secondsPassed = (int) ((System.currentTimeMillis() - this.mInterstitialLastShownTime) / 1000);
        if (secondsPassed > iPreloadTimeout) {
            Logger.debug(TAG, "Enough time has passed since last interstitial show. Allowing to preload a new one.");
            return true;
        }
        Logger.debug(TAG, "Not enough time passed to preload interstitial.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean haveInterstitial() {
        return O7Ads.getInterstitials().isLoaded();
    }

    private void readSessionTimeSinceInstall(Activity activity) {
        SharedPreferences prefs = activity.getSharedPreferences("prefs", 0);
        this.sessionTimeSinceInstall = prefs.getLong("m_session_time_since_install", 0L);
    }

    private void writeSessionTimeSinceInstall(Activity activity) {
        SharedPreferences prefs = activity.getSharedPreferences("prefs", 0);
        prefs.edit().putLong("m_session_time_since_install", this.sessionTimeSinceInstall).apply();
    }

    public void onResume(Activity activity) {
        this.mActivity = activity;
        this.sessionTimeStart = System.currentTimeMillis();
        this.lastUpdateTime = this.sessionTimeStart;
        this.isCurrentlyPaused = false;
    }

    public void onPause(Activity activity) {
        this.sessionTimeSinceInstall += (System.currentTimeMillis() - this.sessionTimeStart) / 1000;
        writeSessionTimeSinceInstall(activity);
        this.isCurrentlyPaused = true;
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdShown(O7AdapterInfo adapter) {
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdShownFail(O7AdType adType) {
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdClosed(O7AdapterInfo adapter, boolean isReward) {
        if ((adapter instanceof FullpageAdapter) && ((FullpageAdapter) adapter).getAdType() == O7AdType.INTERSTITIAL) {
            Logger.debug(TAG, "Interstitial has been closed, resetting 'interstitial last shown time' timer.");
            this.mInterstitialLastShownTime = System.currentTimeMillis();
        }
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdClicked(O7AdapterInfo adapter) {
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void softPause(O7AdInfo o7AdInfo) {
        this.isCurrentlyPaused = true;
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void softResume(O7AdInfo o7AdInfo) {
        this.isCurrentlyPaused = false;
    }
}
