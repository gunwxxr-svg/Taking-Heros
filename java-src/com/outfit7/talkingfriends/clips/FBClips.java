package com.outfit7.talkingfriends.clips;

import android.app.Activity;
import android.content.Context;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.FBAdProvider;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public class FBClips extends ClipProvider<GridParams> {
    private static final String TAG = Logger.createTag(FBClips.class, "FBClips");
    private long nSetup;
    private String placementId;
    private RewardedVideoAd rewardedVideoAd;
    private int session;
    private final AtomicBoolean mIsRewardIssued = new AtomicBoolean(false);
    private Lock lock = new ReentrantLock();
    private Condition cond = this.lock.newCondition();

    public static boolean safedk_RewardedVideoAd_isAdLoaded_b2987b23889fb4ca88c1daa80ce25f26(RewardedVideoAd p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/RewardedVideoAd;->isAdLoaded()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/RewardedVideoAd;->isAdLoaded()Z");
        boolean zIsAdLoaded = p0.isAdLoaded();
        startTimeStats.stopMeasure("Lcom/facebook/ads/RewardedVideoAd;->isAdLoaded()Z");
        return zIsAdLoaded;
    }

    static /* synthetic */ int access$504(FBClips x0) {
        int i = x0.session + 1;
        x0.session = i;
        return i;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getProviderID() {
        return "FacebookClips";
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getIAPUID() {
        return getProviderID();
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getO7CallProviderID() {
        return "facebook-clips";
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean haveClip() {
        return clipAvailable();
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.clips.FBClips$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class C1C {
        boolean shown;

        C1C() {
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean showClip() {
        final C1C c = new C1C();
        this.lock.lock();
        try {
            getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.FBClips.1
                public static boolean safedk_RewardedVideoAd_show_26b729c743f0b0831ef505e837e3e266(RewardedVideoAd p0) {
                    com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/RewardedVideoAd;->show()Z");
                    if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/RewardedVideoAd;->show()Z");
                    boolean zShow = p0.show();
                    startTimeStats.stopMeasure("Lcom/facebook/ads/RewardedVideoAd;->show()Z");
                    return zShow;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C1C c1c = c;
                    boolean zClipAvailable = FBClips.this.clipAvailable();
                    c1c.shown = zClipAvailable;
                    if (zClipAvailable) {
                        FBClips.this.getAdManager().checkIfInterstitialWillBeShown(FBClips.this.getProviderID());
                        safedk_RewardedVideoAd_show_26b729c743f0b0831ef505e837e3e266(FBClips.this.rewardedVideoAd);
                    }
                    FBClips.this.lock.lock();
                    try {
                        FBClips.this.cond.signal();
                    } finally {
                        FBClips.this.lock.unlock();
                    }
                }
            });
            this.cond.await();
        } catch (InterruptedException e) {
        } finally {
            this.lock.unlock();
        }
        return c.shown;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void setup() {
        long j = this.nSetup;
        this.nSetup = 1 + j;
        if (j <= 0) {
            super.setup();
            this.placementId = getGridParams().placement;
            if (this.placementId == null) {
                throw new MissingAdProviderIdException(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean clipAvailable() {
        return this.rewardedVideoAd != null && safedk_RewardedVideoAd_isAdLoaded_b2987b23889fb4ca88c1daa80ce25f26(this.rewardedVideoAd);
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean loadClip() {
        boolean zClipAvailable = false;
        Logger.debug(TAG, "loadClip");
        final Activity main = AdManager.getAdManagerCallback().getActivity();
        final AdManager adManager = AdManager.getAdManagerCallback().getAdManager();
        O7AdInfo o7AdInfo = AdManager.getAdInfo(main);
        if (AdManager.isAdTrackingDisabled() || o7AdInfo.isLAT) {
            Logger.debug(TAG, "can't use FB");
        } else {
            this.lock.lock();
            try {
                main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.FBClips.2
                    public static void safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(String p0) {
                        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
                        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
                            AdSettings.addTestDevice(p0);
                            startTimeStats.stopMeasure("Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
                        }
                    }

                    public static RewardedVideoAd safedk_RewardedVideoAd_init_53e12441167636cac4218a4a1d48f59d(Context p0, String p1) {
                        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/RewardedVideoAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
                        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/RewardedVideoAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
                        RewardedVideoAd rewardedVideoAd = new RewardedVideoAd(p0, p1);
                        startTimeStats.stopMeasure("Lcom/facebook/ads/RewardedVideoAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
                        return rewardedVideoAd;
                    }

                    public static void safedk_RewardedVideoAd_loadAd_c09360c78bc7fe03d066426818cb3aad(RewardedVideoAd p0) {
                        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/RewardedVideoAd;->loadAd()V");
                        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/RewardedVideoAd;->loadAd()V");
                            p0.loadAd();
                            startTimeStats.stopMeasure("Lcom/facebook/ads/RewardedVideoAd;->loadAd()V");
                        }
                    }

                    public static void safedk_RewardedVideoAd_setAdListener_267253a4e536252dc7df7b6fed2d6088(RewardedVideoAd p0, RewardedVideoAdListener p1) {
                        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/RewardedVideoAd;->setAdListener(Lcom/facebook/ads/RewardedVideoAdListener;)V");
                        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/RewardedVideoAd;->setAdListener(Lcom/facebook/ads/RewardedVideoAdListener;)V");
                            p0.setAdListener(p1);
                            startTimeStats.stopMeasure("Lcom/facebook/ads/RewardedVideoAd;->setAdListener(Lcom/facebook/ads/RewardedVideoAdListener;)V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String id;
                        if (FBClips.this.clipAvailable()) {
                            FBClips.this.lock.lock();
                            try {
                                FBClips.this.cond.signal();
                                return;
                            } finally {
                                FBClips.this.lock.unlock();
                            }
                        }
                        if (adManager.runAdsInTestMode() && (id = FBAdProvider.getTestID(main)) != null) {
                            safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(id);
                        }
                        synchronized (FBClips.this) {
                            FBClips.this.rewardedVideoAd = safedk_RewardedVideoAd_init_53e12441167636cac4218a4a1d48f59d(main, FBClips.this.placementId);
                        }
                        safedk_RewardedVideoAd_setAdListener_267253a4e536252dc7df7b6fed2d6088(FBClips.this.rewardedVideoAd, FBClips.this.new Listener(FBClips.access$504(FBClips.this)));
                        safedk_RewardedVideoAd_loadAd_c09360c78bc7fe03d066426818cb3aad(FBClips.this.rewardedVideoAd);
                    }
                });
                if (this.cond.await(this.timeout, TimeUnit.MILLISECONDS)) {
                    zClipAvailable = clipAvailable();
                }
            } catch (InterruptedException e) {
            } finally {
                this.lock.unlock();
            }
        }
        return zClipAvailable;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    protected int getPoints() {
        return 0;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    protected boolean spendPoints(Activity main, int points) {
        return true;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class Listener implements RewardedVideoAdListener {
        int session;

        public static int safedk_AdError_getErrorCode_281957447cf64b35cfec71cfa8a44346(AdError p0) {
            com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdError;->getErrorCode()I");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdError;->getErrorCode()I");
            int errorCode = p0.getErrorCode();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdError;->getErrorCode()I");
            return errorCode;
        }

        public static String safedk_AdError_getErrorMessage_6460d6ca22316b5c88800abfef55cfb6(AdError p0) {
            com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdError;->getErrorMessage()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdError;->getErrorMessage()Ljava/lang/String;");
            String errorMessage = p0.getErrorMessage();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdError;->getErrorMessage()Ljava/lang/String;");
            return errorMessage;
        }

        Listener(int session) {
            this.session = session;
        }

        @Override // com.facebook.ads.AdListener
        public void onError(Ad ad, AdError error) {
            Logger.debug(FBClips.TAG, "onError = %s : %s", safedk_AdError_getErrorMessage_6460d6ca22316b5c88800abfef55cfb6(error), Integer.valueOf(safedk_AdError_getErrorCode_281957447cf64b35cfec71cfa8a44346(error)));
            if (this.session != FBClips.this.session) {
                Logger.warning(FBClips.TAG, "onError(): listener sessions differ, returning");
                return;
            }
            FBClips.this.lock.lock();
            try {
                FBClips.this.cond.signal();
            } finally {
                FBClips.this.lock.unlock();
            }
        }

        @Override // com.facebook.ads.AdListener
        public void onAdLoaded(Ad ad) {
            Logger.debug(FBClips.TAG, "onAdLoaded");
            if (this.session != FBClips.this.session) {
                Logger.warning(FBClips.TAG, "onAdLoaded(): listener sessions differ, returning");
                return;
            }
            FBClips.this.lock.lock();
            try {
                FBClips.this.cond.signal();
            } finally {
                FBClips.this.lock.unlock();
            }
        }

        @Override // com.facebook.ads.AdListener
        public void onAdClicked(Ad ad) {
            Logger.debug(FBClips.TAG, "onAdClicked");
        }

        @Override // com.facebook.ads.RewardedVideoAdListener, com.facebook.ads.AdListener
        public void onLoggingImpression(Ad ad) {
            Logger.debug(FBClips.TAG, "onLoggingImpression");
        }

        @Override // com.facebook.ads.RewardedVideoAdListener
        public void onRewardedVideoCompleted() {
            Logger.debug(FBClips.TAG, "onRewardedVideoCompleted");
            FBClips.this.mIsRewardIssued.set(true);
            FBClips.this.videoCompleted();
        }

        @Override // com.facebook.ads.RewardedVideoAdListener
        public void onRewardedVideoClosed() {
            Logger.debug(FBClips.TAG, "onRewardedVideoClosed");
            if (FBClips.this.mIsRewardIssued.getAndSet(false)) {
                Logger.debug(FBClips.TAG, "reward was already issued, doing nothing");
            } else {
                Logger.debug(FBClips.TAG, "reward will not be issued, informing Unity that the ad has closed");
                FBClips.this.videoCompleted(0);
            }
            FBClips.this.preloadVideo();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement = AdParams.FBAds.rewardedVideoID;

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
