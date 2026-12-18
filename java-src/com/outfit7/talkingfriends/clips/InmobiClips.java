package com.outfit7.talkingfriends.clips;

import android.app.Activity;
import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.InmobiManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class InmobiClips extends ClipProvider<GridParams> implements InMobiInterstitial.InterstitialAdListener2 {
    private static final String TAG = Logger.createTag(InmobiClips.class, "InmobiClips");
    private boolean loading;
    private int mRewardAmount;
    private InMobiInterstitial mRewardedVideoAd;
    private final InmobiType mType;
    private int nSetup;
    private Long placementId;
    private final Lock lock = new ReentrantLock();
    private final Condition cond = this.lock.newCondition();

    /* JADX INFO: loaded from: classes3.dex */
    private enum InmobiType {
        UNDER_13("InmobiClips", "inmobi-clips", false),
        OVER_13("InmobiClips-13plus", "inmobi-clips-13plus", true);

        private final boolean is13plus;
        private final String o7CallProviderId;
        private final String providerId;

        InmobiType(String providerId, String o7CallProviderId, boolean is13plus) {
            this.providerId = providerId;
            this.o7CallProviderId = o7CallProviderId;
            this.is13plus = is13plus;
        }
    }

    public InmobiClips(boolean is13plus) {
        this.mType = is13plus ? InmobiType.OVER_13 : InmobiType.UNDER_13;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getProviderID() {
        return this.mType.providerId;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getIAPUID() {
        return getProviderID();
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getO7CallProviderID() {
        return this.mType.o7CallProviderId;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void setup() {
        Logger.debug(TAG, "setup");
        if (this.mType.is13plus) {
            this.placementId = getGridParams().placement == null ? AdParams.InMobi.rewardedPlacement13Plus : getGridParams().placement;
        } else {
            this.placementId = getGridParams().placement == null ? AdParams.InMobi.rewardedPlacement : getGridParams().placement;
        }
        if (this.placementId != null) {
            if (this.mType.is13plus && !canUseOver13AdPositions()) {
                Logger.error(TAG, "setup: cannot use over 13 ad positions: %s", (Object) getProviderID());
                throw new AgeGateNotPassedException(this);
            }
            int i = this.nSetup;
            this.nSetup = i + 1;
            if (i <= 0) {
                super.setup();
                getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.InmobiClips.1
                    public static InMobiInterstitial safedk_InMobiInterstitial_init_14311c016a8eb9a3ba024cc00a9353b9(Context p0, long p1, InMobiInterstitial.InterstitialAdListener2 p2) {
                        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiInterstitial;-><init>(Landroid/content/Context;JLcom/inmobi/ads/InMobiInterstitial$InterstitialAdListener2;)V");
                        if (!DexBridge.isSDKEnabled(b.l)) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiInterstitial;-><init>(Landroid/content/Context;JLcom/inmobi/ads/InMobiInterstitial$InterstitialAdListener2;)V");
                        InMobiInterstitial inMobiInterstitial = new InMobiInterstitial(p0, p1, p2);
                        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;-><init>(Landroid/content/Context;JLcom/inmobi/ads/InMobiInterstitial$InterstitialAdListener2;)V");
                        return inMobiInterstitial;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        InmobiManager.initInMobi(InmobiClips.this.isInDebugMode(), InmobiClips.this.getActivity());
                        InmobiClips.this.mRewardedVideoAd = safedk_InMobiInterstitial_init_14311c016a8eb9a3ba024cc00a9353b9(InmobiClips.this.getActivity(), InmobiClips.this.placementId.longValue(), InmobiClips.this);
                    }
                });
                return;
            }
            return;
        }
        throw new MissingAdProviderIdException(this);
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean loadClip() {
        boolean z = false;
        if (!canUse(this.mType.is13plus)) {
            return false;
        }
        if (this.hasClip) {
            return true;
        }
        Logger.debug(TAG, "loadClip");
        InmobiManager.setInMobiAgeAndGenderMaybe(this.mType.is13plus, getAdManager());
        this.lock.lock();
        try {
            if (this.loading) {
                Logger.debug(TAG, "loadClip: Still loading %s, returning", (Object) getProviderID());
            } else {
                this.loading = true;
                getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.InmobiClips.2
                    public static void safedk_InMobiInterstitial_load_7c1b175f21fa335b4dad27117c64b769(InMobiInterstitial p0) {
                        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiInterstitial;->load()V");
                        if (DexBridge.isSDKEnabled(b.l)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiInterstitial;->load()V");
                            p0.load();
                            startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;->load()V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.debug(InmobiClips.TAG, "loadClip for real");
                        safedk_InMobiInterstitial_load_7c1b175f21fa335b4dad27117c64b769(InmobiClips.this.mRewardedVideoAd);
                    }
                });
                if (this.cond.await(this.timeout, TimeUnit.MILLISECONDS)) {
                    z = this.hasClip;
                }
            }
            return z;
        } catch (InterruptedException e) {
            return z;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public synchronized boolean showClip() {
        boolean z = false;
        synchronized (this) {
            Logger.debug(TAG, "showClip() haveClip: %s", (Object) Boolean.valueOf(this.hasClip));
            if (this.hasClip) {
                this.hasClip = false;
                if (canUse(this.mType.is13plus)) {
                    final C1C c = new C1C();
                    this.lock.lock();
                    try {
                        getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.InmobiClips.3
                            public static boolean safedk_InMobiInterstitial_isReady_811abd84966cb0a5b536bee8245099db(InMobiInterstitial p0) {
                                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiInterstitial;->isReady()Z");
                                if (!DexBridge.isSDKEnabled(b.l)) {
                                    return false;
                                }
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiInterstitial;->isReady()Z");
                                boolean zIsReady = p0.isReady();
                                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;->isReady()Z");
                                return zIsReady;
                            }

                            public static void safedk_InMobiInterstitial_show_b11792b513709c4b137a4ae44733c047(InMobiInterstitial p0) {
                                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiInterstitial;->show()V");
                                if (DexBridge.isSDKEnabled(b.l)) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiInterstitial;->show()V");
                                    p0.show();
                                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;->show()V");
                                }
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                C1C c1c = c;
                                boolean zSafedk_InMobiInterstitial_isReady_811abd84966cb0a5b536bee8245099db = safedk_InMobiInterstitial_isReady_811abd84966cb0a5b536bee8245099db(InmobiClips.this.mRewardedVideoAd);
                                c1c.shown = zSafedk_InMobiInterstitial_isReady_811abd84966cb0a5b536bee8245099db;
                                if (zSafedk_InMobiInterstitial_isReady_811abd84966cb0a5b536bee8245099db) {
                                    InmobiClips.this.getAdManager().checkIfInterstitialWillBeShown(InmobiClips.this.getProviderID());
                                    safedk_InMobiInterstitial_show_b11792b513709c4b137a4ae44733c047(InmobiClips.this.mRewardedVideoAd);
                                }
                                InmobiClips.this.lock.lock();
                                try {
                                    InmobiClips.this.cond.signal();
                                } finally {
                                    InmobiClips.this.lock.unlock();
                                }
                            }
                        });
                        this.cond.await();
                    } catch (InterruptedException e) {
                    } finally {
                        this.lock.unlock();
                    }
                    z = c.shown;
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.clips.InmobiClips$1C, reason: invalid class name */
    class C1C {
        boolean shown;

        C1C() {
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

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdReceived(InMobiInterstitial inMobiInterstitial) {
        Logger.debug(TAG, "onAdReceived");
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdLoadSucceeded(InMobiInterstitial inMobiInterstitial) {
        Logger.debug(TAG, "onAdLoadSucceeded");
        this.lock.lock();
        try {
            this.loading = false;
            this.hasClip = true;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdLoadFailed(InMobiInterstitial inMobiInterstitial, InMobiAdRequestStatus inMobiAdRequestStatus) {
        Logger.debug(TAG, "onAdLoadFailed");
        this.lock.lock();
        try {
            this.loading = false;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdRewardActionCompleted(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
        Logger.debug(TAG, "onAdRewardActionCompleted");
        this.mRewardAmount = getAmount();
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdDisplayFailed(InMobiInterstitial inMobiInterstitial) {
        Logger.debug(TAG, "onAdDisplayFailed");
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdWillDisplay(InMobiInterstitial inMobiInterstitial) {
        Logger.debug(TAG, "onAdWillDisplay");
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdDisplayed(InMobiInterstitial inMobiInterstitial) {
        Logger.debug(TAG, "onAdDisplayed");
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdInteraction(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
        Logger.debug(TAG, "onAdInteraction");
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdDismissed(InMobiInterstitial inMobiInterstitial) {
        Logger.debug(TAG, "onAdDismissed");
        super.videoCompleted(this.mRewardAmount, false);
        this.mRewardAmount = 0;
        preloadVideo();
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onUserLeftApplication(InMobiInterstitial inMobiInterstitial) {
        Logger.debug(TAG, "onUserLeftApplication");
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public Long placement;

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
