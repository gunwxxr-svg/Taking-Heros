package com.outfit7.ads.managers;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.widget.Toast;
import com.my.target.m;
import com.outfit7.ads.O7Ads;
import com.outfit7.ads.adapters.AdNetworkName;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.adapters.FloaterAdapter;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.configuration.FloaterConfig;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.interfaces.O7SoftCallbacks;
import com.outfit7.ads.premiums.FloaterEventsImpl;
import com.outfit7.ads.premiums.TransparentAdView;
import com.outfit7.ads.premiums.listeners.FloaterEvents;
import com.outfit7.ads.premiums.listeners.O7FloaterAd;
import com.outfit7.ads.premiums.listeners.O7FloaterCallback;
import com.outfit7.ads.premiums.listeners.TransparentAdViewListener;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.selectors.AdapterSkipReason;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.ad.AdInterfaces;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.premium.Premium;
import com.outfit7.talkingfriends.ad.premium.PremiumHiddenCallback;
import com.outfit7.talkingfriends.ad.premium.PremiumLoadFailedCallback;
import com.outfit7.talkingfriends.ad.premium.PremiumShownCallback;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class FloaterAdManager extends CommonAdManager<FloaterConfig> implements O7FloaterAd, TransparentAdViewListener, BaseAdManager.OnBackPressedListener {
    private static final String TAG = Logger.createTag(FloaterAdManager.class);
    private static SharedPreferences mAppSharedPreferences;
    private static PremiumHiddenCallback mPremiumHiddenCallback;
    private static PremiumLoadFailedCallback mPremiumLoadFailedCallback;
    private static PremiumShownCallback mPremiumShownCallback;
    private Condition adReceivedCond;
    private Lock adReceivedLock;
    private boolean appPaused;
    private WeakReference<Activity> mActivityWeakReference;
    private long mAdLoadStartedTime;
    private long mAdShownTime;
    private long mFirstRunTime;
    private FloaterAdapter mFloaterAdapter;
    private O7FloaterCallback mFloaterCallback;
    private boolean mFloaterClicked;
    private FloaterConfig mFloaterConfig;
    private FloaterEvents mFloaterEvents;
    private AdInterfaces.FloaterListener mFloaterListener;
    private boolean mFloaterLoaded;
    private long mLastAdDelivered;
    private long mLastAdReceived;
    private Premium.Listener mListener;
    private int mNumberOfRuns;
    private TransparentAdView mO7FloaterAdContainer;
    private O7SoftCallbacks mSoftCallbacks;
    private Toast toast;

    public static void safedk_TransparentAdView_clearRootListener_9af75d336eccacaaef2b6d6d4e89fc73(TransparentAdView p0, Activity p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->clearRootListener(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->clearRootListener(Landroid/app/Activity;)V");
            p0.clearRootListener(p1);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->clearRootListener(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_TransparentAdView_close_20849d862f79de91267c4588cf41a17e(TransparentAdView p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->close()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->close()V");
        }
    }

    public static Set safedk_TransparentAdView_getPositions_142cfa1f574319ac6868a9301e3d65a6(TransparentAdView p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->getPositions()Ljava/util/Set;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Set) DexBridge.generateEmptyObject("Ljava/util/Set;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->getPositions()Ljava/util/Set;");
        Set<String> positions = p0.getPositions();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->getPositions()Ljava/util/Set;");
        return positions;
    }

    public static boolean safedk_TransparentAdView_isActive_27d031e16ae094d741bf9ad36d727180(TransparentAdView p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->isActive()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->isActive()Z");
        boolean zIsActive = p0.isActive();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->isActive()Z");
        return zIsActive;
    }

    public static boolean safedk_TransparentAdView_isPositionInKeywords_992c78b5deef33aaeed3c1a32100076b(TransparentAdView p0, String p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->isPositionInKeywords(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->isPositionInKeywords(Ljava/lang/String;)Z");
        boolean zIsPositionInKeywords = p0.isPositionInKeywords(p1);
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->isPositionInKeywords(Ljava/lang/String;)Z");
        return zIsPositionInKeywords;
    }

    public static boolean safedk_TransparentAdView_isTransparent_6ad69d586a459089023d8109cace3a7f(TransparentAdView p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->isTransparent()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->isTransparent()Z");
        boolean zIsTransparent = p0.isTransparent();
        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->isTransparent()Z");
        return zIsTransparent;
    }

    public static void safedk_TransparentAdView_removeAd_00e9636327fe86eb9ef74494a674014b(TransparentAdView p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->removeAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->removeAd()V");
            p0.removeAd();
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->removeAd()V");
        }
    }

    public static void safedk_TransparentAdView_setRootListener_e88e6a8edcb34909d83110432a279348(TransparentAdView p0, Activity p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->setRootListener(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->setRootListener(Landroid/app/Activity;)V");
            p0.setRootListener(p1);
            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->setRootListener(Landroid/app/Activity;)V");
        }
    }

    static /* synthetic */ int access$204(FloaterAdManager x0) {
        int i = x0.mNumberOfRuns + 1;
        x0.mNumberOfRuns = i;
        return i;
    }

    public FloaterAdManager(Activity activity, ConfigurationParser configurationParser, AdSelector adSelector, AdProvidersRegistry adProvidersRegistry, Handler uiHandler, Handler mHandler, DeviceSizeProvider deviceSizeProvider, BaseEventHandler eventHandler, AdSummaryEventHandler adSummaryEventHandler) {
        super(activity, configurationParser, adSelector, adProvidersRegistry, uiHandler, mHandler, O7AdType.FLOATER, deviceSizeProvider, eventHandler, adSummaryEventHandler);
        this.adReceivedLock = new ReentrantLock();
        this.adReceivedCond = this.adReceivedLock.newCondition();
        init(activity);
        this.mActivityWeakReference = new WeakReference<>(activity);
        this.mFloaterEvents = new FloaterEventsImpl();
    }

    private void init(final Context context) {
        Logger.debug(TAG, m.at);
        getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.FloaterAdManager.1
            @Override // java.lang.Runnable
            public void run() {
                FloaterAdManager.this.mO7FloaterAdContainer = new TransparentAdView(context, FloaterAdManager.this);
            }
        });
        this.mFloaterConfig = getManagerConfig();
        this.mFirstRunTime = System.currentTimeMillis();
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void softPause() {
        if (!this.appPaused) {
            this.appPaused = true;
            Logger.debug(TAG, "softPause");
            if (this.mSoftCallbacks != null) {
                if (safedk_TransparentAdView_isTransparent_6ad69d586a459089023d8109cace3a7f(this.mO7FloaterAdContainer) || this.mFloaterListener == null) {
                    Logger.debug(TAG, "softPauseCalled");
                    this.mSoftCallbacks.softPause(null);
                } else {
                    this.mListener.adExpanded();
                }
                this.mFloaterCallback.setOnBackPressedListener(this);
                this.mFloaterCallback.addOnBackPressedListener(this);
            }
        }
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void softResume() {
        if (this.appPaused) {
            this.appPaused = false;
            Logger.debug(TAG, "softResume");
            this.mFloaterCallback.setOnBackPressedListener(new BaseAdManager.OnBackPressedListener() { // from class: com.outfit7.ads.managers.FloaterAdManager.2
                @Override // com.outfit7.talkingfriends.ad.AdInterfaces.OnBackPressedListener
                public boolean onBackPressed() {
                    return false;
                }
            });
            this.mFloaterCallback.removeOnBackPressedListener(this);
            if (this.mSoftCallbacks != null) {
                if (safedk_TransparentAdView_isTransparent_6ad69d586a459089023d8109cace3a7f(this.mO7FloaterAdContainer) || this.mListener == null) {
                    Logger.debug(TAG, "softResume called");
                    this.mSoftCallbacks.softResume(null);
                } else {
                    this.mListener.adContracted();
                }
            }
        }
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public void setupAdProviders() {
        getManagerHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.FloaterAdManager.3
            @Override // java.lang.Runnable
            public void run() {
                List<BaseAdapter> hardcodedProviderList = new ArrayList<>();
                FloaterAdapter mopubFloaterAdapter = new FloaterAdapter(FloaterAdManager.this.getActivity().getApplicationContext(), "mopub-floater-13plus", O7AdType.FLOATER);
                mopubFloaterAdapter.setGridIndex(1);
                mopubFloaterAdapter.setAdProviderBEIdentifier("mopub-floater-13plus");
                mopubFloaterAdapter.setUiHandler(FloaterAdManager.this.getUiHandler());
                mopubFloaterAdapter.setEventHandler(FloaterAdManager.this.getEventHandler());
                mopubFloaterAdapter.setAgeGateInfo(FloaterAdManager.this.getAdSelector().getAgeGateInfo());
                hardcodedProviderList.add(mopubFloaterAdapter);
                FloaterAdapter mopubFloaterAdapter2 = new FloaterAdapter(FloaterAdManager.this.getActivity().getApplicationContext(), "mopub-floater", O7AdType.FLOATER);
                mopubFloaterAdapter2.setGridIndex(2);
                mopubFloaterAdapter2.setAdProviderBEIdentifier("mopub-floater");
                mopubFloaterAdapter2.setUiHandler(FloaterAdManager.this.getUiHandler());
                mopubFloaterAdapter2.setEventHandler(FloaterAdManager.this.getEventHandler());
                mopubFloaterAdapter2.setAgeGateInfo(FloaterAdManager.this.getAdSelector().getAgeGateInfo());
                hardcodedProviderList.add(mopubFloaterAdapter2);
                FloaterAdManager.this.setGridAndRegisteredProviders(hardcodedProviderList);
                if (Logger.isDebugEnabled()) {
                    Logger.debug(FloaterAdManager.TAG, "FLOATER [setupAdProviders] Grid and registered providers intersected list for %s: %s", FloaterAdManager.this.getAdType(), Arrays.toString(FloaterAdManager.this.getGridAndRegisteredProviders().toArray()));
                }
                FloaterAdManager.this.setupProviders();
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public void loadAd(final Premium.AdLoadedListener adLoadedListener) {
        this.mNumberOfRuns = 0;
        getManagerHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.FloaterAdManager.4
            public static String safedk_TransparentAdView_getProviderKeywords_f4188f8857c52dca645eeb59982f9e61(TransparentAdView p0, boolean p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderKeywords(Z)Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderKeywords(Z)Ljava/lang/String;");
                String providerKeywords = p0.getProviderKeywords(p1);
                startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderKeywords(Z)Ljava/lang/String;");
                return providerKeywords;
            }

            public static String safedk_TransparentAdView_getProviderUnitID_a159d8d2a3e74df1c405511013703a51(TransparentAdView p0, boolean p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderUnitID(Z)Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.mopub")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderUnitID(Z)Ljava/lang/String;");
                String providerUnitID = p0.getProviderUnitID(p1);
                startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->getProviderUnitID(Z)Ljava/lang/String;");
                return providerUnitID;
            }

            public static void safedk_TransparentAdView_setAdUnitId_d6a53913b3db05bdb587c28e621352fe(TransparentAdView p0, String p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->setAdUnitId(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->setAdUnitId(Ljava/lang/String;)V");
                    p0.setAdUnitId(p1);
                    startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->setAdUnitId(Ljava/lang/String;)V");
                }
            }

            public static void safedk_TransparentAdView_setKeywords_8bd5d6f031fa49f64474b26677d2acba(TransparentAdView p0, String p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->setKeywords(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->setKeywords(Ljava/lang/String;)V");
                    p0.setKeywords(p1);
                    startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->setKeywords(Ljava/lang/String;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                List<BaseAdapter> adapterList;
                FloaterAdManager.access$204(FloaterAdManager.this);
                Logger.debug(FloaterAdManager.TAG, "loadAd mNumberOfRuns = %s", (Object) Integer.valueOf(FloaterAdManager.this.mNumberOfRuns));
                if (FloaterAdManager.this.mO7FloaterAdContainer != null && FloaterAdManager.this.areFloatersEnabled()) {
                    final boolean use13plus = FloaterAdManager.this.mNumberOfRuns == 1 && FloaterAdManager.this.getAdSelector().getAgeGateInfo().canTrackAndShowAgeGatePassedAds(AdNetworkName.MOPUB.toString()) == AdapterSkipReason.PASSED;
                    String unitId = safedk_TransparentAdView_getProviderUnitID_a159d8d2a3e74df1c405511013703a51(FloaterAdManager.this.mO7FloaterAdContainer, use13plus);
                    if (unitId == null || (adapterList = FloaterAdManager.this.getGridAndRegisteredProviders()) == null || adapterList.size() == 0) {
                        return;
                    }
                    FloaterAdManager.this.mFloaterAdapter = (FloaterAdapter) adapterList.get((O7Ads.isTestMode() || !use13plus) ? 1 : 0);
                    if (FloaterAdManager.this.mFloaterAdapter != null) {
                        FloaterAdManager.this.mAdLoadStartedTime = System.currentTimeMillis();
                        FloaterAdManager.this.mFloaterAdapter.setLoadStartedTime(FloaterAdManager.this.mAdLoadStartedTime);
                        Logger.debug(FloaterAdManager.TAG, "FloaterAdLoadStarted = %s", (Object) Long.valueOf(FloaterAdManager.this.mAdLoadStartedTime));
                        Logger.debug(FloaterAdManager.TAG, "use13plus = %s", (Object) Boolean.valueOf(use13plus));
                        Logger.debug(FloaterAdManager.TAG, "ad unit id = %s", (Object) unitId);
                        safedk_TransparentAdView_setAdUnitId_d6a53913b3db05bdb587c28e621352fe(FloaterAdManager.this.mO7FloaterAdContainer, unitId);
                        FloaterAdManager.this.adReceivedLock.lock();
                        try {
                            if (FloaterAdManager.this.mLastAdReceived > FloaterAdManager.this.mLastAdDelivered) {
                                Logger.debug(FloaterAdManager.TAG, "We have a cached floater ad. Not loading a new one");
                                if (adLoadedListener != null) {
                                    adLoadedListener.adLoaded();
                                }
                                return;
                            }
                            Activity activity = (Activity) FloaterAdManager.this.mActivityWeakReference.get();
                            if (activity == null) {
                                return;
                            }
                            if (FloaterAdManager.this.canLoadFloaterAds(this, activity.getApplicationContext())) {
                                safedk_TransparentAdView_setKeywords_8bd5d6f031fa49f64474b26677d2acba(FloaterAdManager.this.mO7FloaterAdContainer, safedk_TransparentAdView_getProviderKeywords_f4188f8857c52dca645eeb59982f9e61(FloaterAdManager.this.mO7FloaterAdContainer, use13plus));
                                FloaterAdManager.this.showMsg("Load floater started.");
                                FloaterAdManager.this.getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.FloaterAdManager.4.1
                                    public static boolean safedk_TransparentAdView_isActive_27d031e16ae094d741bf9ad36d727180(TransparentAdView p0) {
                                        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->isActive()Z");
                                        if (!DexBridge.isSDKEnabled("com.mopub")) {
                                            return false;
                                        }
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->isActive()Z");
                                        boolean zIsActive = p0.isActive();
                                        startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->isActive()Z");
                                        return zIsActive;
                                    }

                                    public static void safedk_TransparentAdView_loadAd_2bfd75d4625776d2c89c5c512c00a08b(TransparentAdView p0) {
                                        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->loadAd()V");
                                        if (DexBridge.isSDKEnabled("com.mopub")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->loadAd()V");
                                            p0.loadAd();
                                            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->loadAd()V");
                                        }
                                    }

                                    public static void safedk_TransparentAdView_mark13Plus_2d8c5e8850b7ba23d14547b480ab9e5b(TransparentAdView p0, boolean p1) {
                                        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->mark13Plus(Z)V");
                                        if (DexBridge.isSDKEnabled("com.mopub")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->mark13Plus(Z)V");
                                            p0.mark13Plus(p1);
                                            startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->mark13Plus(Z)V");
                                        }
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        FloaterAdManager.this.adReceivedLock.lock();
                                        try {
                                            if (safedk_TransparentAdView_isActive_27d031e16ae094d741bf9ad36d727180(FloaterAdManager.this.mO7FloaterAdContainer)) {
                                                Logger.debug(FloaterAdManager.TAG, "Showing an ad, won't load a new one");
                                                FloaterAdManager.this.adReceivedLock.lock();
                                                try {
                                                    FloaterAdManager.this.adReceivedCond.signal();
                                                    FloaterAdManager.this.adReceivedLock.unlock();
                                                    return;
                                                } finally {
                                                    FloaterAdManager.this.adReceivedLock.unlock();
                                                }
                                            }
                                            if (FloaterAdManager.this.mNumberOfRuns == 1) {
                                                FloaterAdManager.this.mFloaterEvents.logWaterfallStarted(FloaterAdManager.this.mFloaterAdapter, FloaterAdManager.this);
                                            }
                                            FloaterAdManager.this.mFloaterAdapter.markPositionInWaterfall(FloaterAdManager.this.mNumberOfRuns - 1);
                                            safedk_TransparentAdView_loadAd_2bfd75d4625776d2c89c5c512c00a08b(FloaterAdManager.this.mO7FloaterAdContainer);
                                            safedk_TransparentAdView_mark13Plus_2d8c5e8850b7ba23d14547b480ab9e5b(FloaterAdManager.this.mO7FloaterAdContainer, use13plus);
                                            FloaterAdManager.this.mFloaterEvents.logAdFetch(FloaterAdManager.this.mFloaterAdapter, FloaterAdManager.this);
                                            FloaterAdManager.this.adReceivedLock.unlock();
                                        } catch (Throwable th) {
                                            FloaterAdManager.this.adReceivedLock.unlock();
                                            throw th;
                                        }
                                    }
                                });
                                if (!FloaterAdManager.this.adReceivedCond.await(FloaterConfig.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                                    Logger.debug(FloaterAdManager.TAG, "Ad timeout");
                                    FloaterAdManager.this.mFloaterEvents.logAdLoadFailed(FloaterAdManager.this.mFloaterAdapter, FloaterAdManager.this, O7LoadStatus.TIMEOUT);
                                }
                                if (FloaterAdManager.this.mLastAdReceived > FloaterAdManager.this.mLastAdDelivered) {
                                    Logger.debug(FloaterAdManager.TAG, "Ad loaded");
                                    if (adLoadedListener != null) {
                                        adLoadedListener.adLoaded();
                                    }
                                } else if (use13plus) {
                                    Logger.debug(FloaterAdManager.TAG, "No 13+ ad, resubmitting");
                                    FloaterAdManager.this.getManagerHandler().post(this);
                                } else {
                                    Logger.debug(FloaterAdManager.TAG, "Ad load failed");
                                    FloaterAdManager.this.floaterLoadFailed();
                                }
                            }
                        } catch (InterruptedException e) {
                        } finally {
                            FloaterAdManager.this.adReceivedLock.unlock();
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canLoadFloaterAds(Runnable runnable, Context context) {
        if (!O7Ads.isDebugMode()) {
            if (!this.mFloaterCallback.ignoreInterstitialLoadInterval() && !this.mFloaterCallback.hasEnoughTimePassedToFetchInterstitial(context)) {
                Logger.debug(TAG, "Not loading an ad, hasEnoughTimePassedToFetchInterstitial() == false");
                return false;
            }
            if (!this.mFloaterCallback.canShowFloaters()) {
                Logger.debug(TAG, "Not loading an ad, canShowFloaters() == false");
                return false;
            }
            if (!this.mFloaterCallback.ignoreInterstitialLoadInterval() && this.mFloaterConfig.adRichMediaTimespan < 0) {
                Logger.debug(TAG, "Not loading an ad, adRichMediaTimespan < 0");
                return false;
            }
            long last = getLastAdShown(context);
            long now = System.currentTimeMillis();
            if (!this.mFloaterCallback.ignoreInterstitialLoadInterval() && now - last < this.mFloaterConfig.adRichMediaTimespan * 1000) {
                Logger.debug(TAG, "Not loading an ad, now - last < adRichMediaTimespan");
                return false;
            }
            if (GridManager.isDownloading()) {
                Logger.debug(TAG, "Downloading grid, will reschedule");
                this.mFirstRunTime = now;
            }
            if (now - this.mFirstRunTime < 30000) {
                long delay = (30000 - (now - this.mFirstRunTime)) + 1000;
                Logger.debug(TAG, "Rescheduling by %s millis", (Object) Long.valueOf(delay));
                this.mNumberOfRuns--;
                getManagerHandler().postDelayed(runnable, delay);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean areFloatersEnabled() {
        return !mAppSharedPreferences.getBoolean("disablePremium", false);
    }

    private boolean canShowFloaterAds(String position, Context context) {
        Logger.debug(TAG, "showAd");
        if (this.mLastAdReceived <= this.mLastAdDelivered) {
            Logger.debug(TAG, "No ad available");
            return false;
        }
        if (safedk_TransparentAdView_isActive_27d031e16ae094d741bf9ad36d727180(this.mO7FloaterAdContainer)) {
            Logger.debug(TAG, "Already showing an ad");
            return false;
        }
        if (!this.mFloaterCallback.canShowFloaters() && !O7Ads.isDebugMode()) {
            Logger.debug(TAG, "Won't show, blocked by app floater ad policy");
            return false;
        }
        if (!this.mFloaterCallback.ignoreInterstitialLoadInterval() && !this.mFloaterCallback.hasEnoughTimePassedToFetchInterstitial(context) && !O7Ads.isDebugMode()) {
            Logger.debug(TAG, "Won't show, blocked by app full page ad policy");
            return false;
        }
        if (!safedk_TransparentAdView_isPositionInKeywords_992c78b5deef33aaeed3c1a32100076b(this.mO7FloaterAdContainer, position)) {
            Logger.debug(TAG, "Won't show, keywords not contained");
            return false;
        }
        return true;
    }

    private void setLastAdShown(Activity activity) {
        SharedPreferences settings = activity.getSharedPreferences("prefs", 0);
        SharedPreferences.Editor editor = settings.edit();
        editor.putLong("Premium.lastAdShown", System.currentTimeMillis());
        editor.apply();
        this.mLastAdDelivered = this.mLastAdReceived;
    }

    public static long getLastAdShown(Context context) {
        SharedPreferences settings = context.getSharedPreferences("prefs", 0);
        return settings.getLong("Premium.lastAdShown", 0L);
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void onBannerLoaded() {
        if (!this.mFloaterLoaded) {
            this.mFloaterLoaded = true;
            this.mFloaterClicked = false;
            this.mFloaterEvents.logAdLoaded(this.mFloaterAdapter, this);
            Logger.debug(TAG, "Floater onBannerLoaded");
            showMsg("Load succeeded, positions = " + safedk_TransparentAdView_getPositions_142cfa1f574319ac6868a9301e3d65a6(this.mO7FloaterAdContainer));
            this.adReceivedLock.lock();
            try {
                this.mLastAdReceived = System.currentTimeMillis();
                this.adReceivedCond.signal();
            } finally {
                this.adReceivedLock.unlock();
            }
        }
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void onBannerFailed(O7LoadStatus status) {
        Logger.debug(TAG, "Floater onBannerFailed = %s", (Object) status);
        this.mFloaterEvents.logAdLoadFailed(this.mFloaterAdapter, this, status);
        showMsg("Load failed.");
        this.adReceivedLock.lock();
        try {
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void onBannerClicked() {
        if (!this.mFloaterClicked) {
            this.mFloaterClicked = true;
            Logger.debug(TAG, "Floater onBannerClicked");
            this.mFloaterEvents.logAdClicked(this.mFloaterAdapter, this);
        }
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void onBannerExpanded() {
        Logger.debug(TAG, "Floater onBannerExpanded");
        if (safedk_TransparentAdView_isTransparent_6ad69d586a459089023d8109cace3a7f(this.mO7FloaterAdContainer)) {
            softPause();
        }
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void onBannerCollapsed(Activity activity) {
        Logger.debug(TAG, "Floater onBannerCollapsed");
        safedk_TransparentAdView_removeAd_00e9636327fe86eb9ef74494a674014b(this.mO7FloaterAdContainer);
        safedk_TransparentAdView_clearRootListener_9af75d336eccacaaef2b6d6d4e89fc73(this.mO7FloaterAdContainer, activity);
    }

    private void logPotentialImpression(String position) {
        if (!"o7_ad_pos_idle_anims".equals(position)) {
            this.mFloaterEvents.logInContextAdRequest(this.mFloaterConfig.clientCountryCode, position, this);
        }
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void floaterAdHidden(boolean isTransparent) {
        if (isTransparent) {
            Logger.debug(TAG, "floaterHidden");
            this.mFloaterListener.floaterHidden();
        }
        notifyPremiumHidden();
        this.mFloaterEvents.logAdClosed(this.mFloaterAdapter, this, false);
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void floaterAdShown(String position, boolean isTransparent) {
        if (isTransparent) {
            Logger.debug(TAG, "floaterShown");
            this.mFloaterListener.floaterShown();
        }
        notifyPremiumShown(position);
        this.mFloaterEvents.logAdShown(this.mFloaterAdapter, this);
        this.mAdShownTime = System.currentTimeMillis();
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void floaterLoadFailed() {
        notifyPremiumLoadFailed();
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public void resetBannerLoadCheck() {
        this.mFloaterLoaded = false;
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public boolean showAd(String position) {
        return showAd(position, null);
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public boolean showAd(final String position, Premium.Listener listener) {
        Logger.debug(TAG, "showAd");
        Logger.debug(TAG, "position = %s", (Object) position);
        Activity activity = this.mActivityWeakReference.get();
        if (activity == null || !canShowFloaterAds(position, activity)) {
            this.mFloaterEvents.logAdShowFailed(this.mFloaterAdapter, this);
            return false;
        }
        this.mListener = listener;
        setLastAdShown(activity);
        safedk_TransparentAdView_setRootListener_e88e6a8edcb34909d83110432a279348(this.mO7FloaterAdContainer, activity);
        getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.FloaterAdManager.5
            public static void safedk_TransparentAdView_showAd_475c08ba7e618adcaf665082028ce96f(TransparentAdView p0, String p1) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->showAd(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->showAd(Ljava/lang/String;)V");
                    p0.showAd(p1);
                    startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->showAd(Ljava/lang/String;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (FloaterAdManager.this.mO7FloaterAdContainer == null) {
                    FloaterAdManager.this.mFloaterEvents.logAdShowFailed(FloaterAdManager.this.mFloaterAdapter, FloaterAdManager.this);
                } else {
                    safedk_TransparentAdView_showAd_475c08ba7e618adcaf665082028ce96f(FloaterAdManager.this.mO7FloaterAdContainer, position);
                }
            }
        });
        return true;
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public void hideAd(boolean force) {
        Logger.debug(TAG, "hideAd");
        getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.FloaterAdManager.6
            public static void safedk_TransparentAdView_hideAd_fb871ac9437054590f388fc571f69e31(TransparentAdView p0) {
                com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/outfit7/ads/premiums/TransparentAdView;->hideAd()V");
                if (DexBridge.isSDKEnabled("com.mopub")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mopub", "Lcom/outfit7/ads/premiums/TransparentAdView;->hideAd()V");
                    p0.hideAd();
                    startTimeStats.stopMeasure("Lcom/outfit7/ads/premiums/TransparentAdView;->hideAd()V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (FloaterAdManager.this.mO7FloaterAdContainer != null) {
                    safedk_TransparentAdView_hideAd_fb871ac9437054590f388fc571f69e31(FloaterAdManager.this.mO7FloaterAdContainer);
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public void setAdShownCallback(PremiumShownCallback premiumShownCallback) {
        mPremiumShownCallback = premiumShownCallback;
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public void setAdHiddenCallback(PremiumHiddenCallback premiumHiddenCallback) {
        mPremiumHiddenCallback = premiumHiddenCallback;
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public void setLoadFailedCallback(PremiumLoadFailedCallback premiumLoadFailedCallback) {
        mPremiumLoadFailedCallback = premiumLoadFailedCallback;
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public void setFloaterListener(AdInterfaces.FloaterListener mFloaterListener) {
        this.mFloaterListener = mFloaterListener;
    }

    public void notifyPremiumShown(String position) {
        if (mPremiumShownCallback != null) {
            Logger.debug(TAG, "notifyPremiumShown");
            mPremiumShownCallback.premiumAdShown(position);
        }
    }

    public void notifyPremiumHidden() {
        if (mPremiumHiddenCallback != null) {
            Logger.debug(TAG, "notifyPremiumHidden");
            mPremiumHiddenCallback.premiumAdHidden();
        }
    }

    public void notifyPremiumLoadFailed() {
        if (mPremiumLoadFailedCallback != null) {
            Logger.debug(TAG, "notifyPremiumLoadFailed");
            mPremiumLoadFailedCallback.premiumLoadFailed();
        }
    }

    public boolean hasAd(String position) {
        return (this.mFloaterCallback.canShowFloaters() || O7Ads.isDebugMode()) && positionInKeywords(position, safedk_TransparentAdView_getPositions_142cfa1f574319ac6868a9301e3d65a6(this.mO7FloaterAdContainer)) && this.mLastAdReceived > this.mLastAdDelivered;
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public void setAppSharedPreferences(SharedPreferences appSharedPreferences) {
        mAppSharedPreferences = appSharedPreferences;
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public boolean isFloater(Set<String> floaterPositions) {
        return this.mFloaterCallback.isFloater(floaterPositions);
    }

    @Override // com.outfit7.ads.premiums.listeners.TransparentAdViewListener
    public boolean positionInKeywords(String position, Set<String> positions) {
        return this.mFloaterCallback.positionInKeywords(position, positions);
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public void setFloaterCallback(O7FloaterCallback floaterCallback) {
        this.mFloaterCallback = floaterCallback;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.OnBackPressedListener
    public boolean onBackPressed() {
        safedk_TransparentAdView_close_20849d862f79de91267c4588cf41a17e(this.mO7FloaterAdContainer);
        return true;
    }

    @Override // com.outfit7.ads.premiums.listeners.O7FloaterAd
    public void setSoftCallback(O7SoftCallbacks callback) {
        this.mSoftCallbacks = callback;
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public Class<FloaterConfig> getManagerConfigClass() {
        return FloaterConfig.class;
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public List<String> getGridProviderList() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMsg(final String msg) {
        if (O7Ads.isDebugMode() && this.mActivityWeakReference.get() != null) {
            String str = "Floater: " + msg;
            getUiHandler().post(new Runnable() { // from class: com.outfit7.ads.managers.FloaterAdManager.7
                @Override // java.lang.Runnable
                public void run() {
                    if (FloaterAdManager.this.toast == null) {
                        FloaterAdManager.this.toast = Toast.makeText(((Activity) FloaterAdManager.this.mActivityWeakReference.get()).getApplicationContext(), "", 0);
                        FloaterAdManager.this.toast.setGravity(17, 0, 0);
                    }
                    FloaterAdManager.this.toast.setText(msg);
                    FloaterAdManager.this.toast.show();
                }
            });
        }
    }
}
