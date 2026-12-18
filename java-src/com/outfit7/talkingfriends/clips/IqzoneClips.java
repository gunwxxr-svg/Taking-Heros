package com.outfit7.talkingfriends.clips;

import android.app.Activity;
import android.content.Context;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.p002iqzone.android.AdEventsListener;
import com.p002iqzone.android.IQzoneInterstitialAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public class IqzoneClips extends ClipProvider<GridParams> implements AdEventsListener {
    private static final String TAG = Logger.createTag(IqzoneClips.class);
    private boolean loading;
    private IQzoneInterstitialAdManager mRewardedVideoAd;
    private int nSetup;
    private String placementId;
    private Lock lock = new ReentrantLock();
    private Condition cond = this.lock.newCondition();

    public static void safedk_IQzoneInterstitialAdManager_onAttached_a8b6e41a6fd2014d6c6bf483c007512a(IQzoneInterstitialAdManager p0, Activity p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
            p0.onAttached(p1);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_IQzoneInterstitialAdManager_onDetached_6213161f2262f7e98b60a312180fd65a(IQzoneInterstitialAdManager p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->onDetached()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->onDetached()V");
            p0.onDetached();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->onDetached()V");
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getProviderID() {
        return "IqzoneClips";
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getIAPUID() {
        return getProviderID();
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getO7CallProviderID() {
        return "iqzone-clips";
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public synchronized boolean showClip() {
        boolean z = false;
        synchronized (this) {
            if (this.hasClip) {
                this.hasClip = false;
                this.lock.lock();
                try {
                    getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.IqzoneClips.1
                        public static void safedk_IQzoneInterstitialAdManager_showInterstitial_8340fd4eae2e66385e06f6138c9c984f(IQzoneInterstitialAdManager p0) {
                            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->showInterstitial()V");
                            if (DexBridge.isSDKEnabled("com.IQzone")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->showInterstitial()V");
                                p0.showInterstitial();
                                startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->showInterstitial()V");
                            }
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            IqzoneClips.this.getAdManager().checkIfInterstitialWillBeShown(IqzoneClips.this.getProviderID());
                            safedk_IQzoneInterstitialAdManager_showInterstitial_8340fd4eae2e66385e06f6138c9c984f(IqzoneClips.this.mRewardedVideoAd);
                            IqzoneClips.this.lock.lock();
                            try {
                                IqzoneClips.this.cond.signal();
                            } finally {
                                IqzoneClips.this.lock.unlock();
                            }
                        }
                    });
                    this.cond.await();
                } catch (InterruptedException e) {
                } finally {
                    this.lock.unlock();
                }
                z = true;
            }
        }
        return z;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void setup() {
        this.placementId = getGridParams().placement;
        if (this.placementId == null) {
            throw new MissingAdProviderIdException(this);
        }
        if (isInTestMode()) {
            this.placementId = AdParams.IQzone.testRewardedVideoID;
        }
        int i = this.nSetup;
        this.nSetup = i + 1;
        if (i <= 0) {
            super.setup();
            getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.IqzoneClips.2
                public static IQzoneInterstitialAdManager safedk_IQzoneInterstitialAdManager_init_058ff77b42e2bfeae5b43aa6b9a5f837(Context p0, String p1, AdEventsListener p2) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;)V");
                    if (!DexBridge.isSDKEnabled("com.IQzone")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;)V");
                    IQzoneInterstitialAdManager iQzoneInterstitialAdManager = new IQzoneInterstitialAdManager(p0, p1, p2);
                    startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;)V");
                    return iQzoneInterstitialAdManager;
                }

                public static void safedk_IQzoneInterstitialAdManager_onAttached_a8b6e41a6fd2014d6c6bf483c007512a(IQzoneInterstitialAdManager p0, Activity p1) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
                    if (DexBridge.isSDKEnabled("com.IQzone")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
                        p0.onAttached(p1);
                        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    IqzoneClips.this.mRewardedVideoAd = safedk_IQzoneInterstitialAdManager_init_058ff77b42e2bfeae5b43aa6b9a5f837(IqzoneClips.this.getActivity(), IqzoneClips.this.placementId, IqzoneClips.this);
                    safedk_IQzoneInterstitialAdManager_onAttached_a8b6e41a6fd2014d6c6bf483c007512a(IqzoneClips.this.mRewardedVideoAd, IqzoneClips.this.getActivity());
                }
            });
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void onResume() {
        if (this.mRewardedVideoAd != null) {
            safedk_IQzoneInterstitialAdManager_onAttached_a8b6e41a6fd2014d6c6bf483c007512a(this.mRewardedVideoAd, getActivity());
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void onPause() {
        if (this.mRewardedVideoAd != null) {
            safedk_IQzoneInterstitialAdManager_onDetached_6213161f2262f7e98b60a312180fd65a(this.mRewardedVideoAd);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean loadClip() {
        boolean z;
        Lock lock = null;
        if (this.hasClip) {
            return true;
        }
        Logger.debug(TAG, "loadClip");
        this.lock.lock();
        try {
            if (this.loading) {
                Logger.debug(TAG, "loadClip: Still loading %s , returning", (Object) getProviderID());
                this.lock.unlock();
                z = false;
            } else {
                this.loading = true;
                getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.IqzoneClips.3
                    public static void safedk_IQzoneInterstitialAdManager_loadInterstitial_ab7db4ea867fb0538a6d8318bad57bd8(IQzoneInterstitialAdManager p0) {
                        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->loadInterstitial()V");
                        if (DexBridge.isSDKEnabled("com.IQzone")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->loadInterstitial()V");
                            p0.loadInterstitial();
                            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->loadInterstitial()V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        safedk_IQzoneInterstitialAdManager_loadInterstitial_ab7db4ea867fb0538a6d8318bad57bd8(IqzoneClips.this.mRewardedVideoAd);
                    }
                });
                if (!this.cond.await(this.timeout, TimeUnit.MILLISECONDS)) {
                    this.lock.unlock();
                    return lock;
                }
                z = this.hasClip;
                lock = this.lock;
                lock.unlock();
            }
            return z;
        } catch (InterruptedException e) {
            this.lock.unlock();
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    protected int getPoints() {
        return 0;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    protected boolean spendPoints(Activity main, int points) {
        return true;
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adLoaded() {
        Logger.debug(TAG, "adLoaded()");
        this.lock.lock();
        try {
            this.loading = false;
            this.hasClip = true;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adImpression() {
        Logger.debug(TAG, "adImpression()");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adFailedToLoad() {
        Logger.debug(TAG, "onFailedToLoad()");
        this.lock.lock();
        try {
            this.loading = false;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoStarted() {
        Logger.debug(TAG, "videoStarted()");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoCompleted(boolean skipped) {
        boolean reward = !skipped;
        Logger.debug(TAG, "videoCompleted, reward: %s", (Object) Boolean.valueOf(reward));
        videoCompleted(reward ? getAmount() : 0, false);
        preloadVideo();
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adDismissed() {
        Logger.debug(TAG, "adDismissed");
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement = AdParams.IQzone.rewardedVideoID;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public GridParams newGridParams() {
        return new GridParams();
    }
}
