package com.outfit7.talkingfriends.clips;

import android.app.Activity;
import android.location.Location;
import com.mopub.common.MediationSettings;
import com.mopub.common.MoPub;
import com.mopub.common.MoPubReward;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubRewardedVideoListener;
import com.mopub.mobileads.MoPubRewardedVideoManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.MoPubAdProvider;
import com.outfit7.talkingfriends.ad.MopubManager;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class MopubClips extends ClipProvider<GridParams> {
    private static final String TAG = Logger.createTag(MopubClips.class);
    private static Listener listener;
    private boolean loading;
    private int mRewardAmount;
    private final MopubManager mType;
    private int nSetup;
    private String placementId;
    private Lock lock = new ReentrantLock();
    private Condition cond = this.lock.newCondition();

    public static boolean safedk_MoPubReward_isSuccessful_d76bfaebedc48b07e9a5e386df12e396(MoPubReward p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPubReward;->isSuccessful()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPubReward;->isSuccessful()Z");
        boolean zIsSuccessful = p0.isSuccessful();
        startTimeStats.stopMeasure("Lcom/mopub/common/MoPubReward;->isSuccessful()Z");
        return zIsSuccessful;
    }

    public static void safedk_MoPub_initializeRewardedVideo_e37fcd876ddb84a493f1bf344b180224(Activity p0, MediationSettings[] p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->initializeRewardedVideo(Landroid/app/Activity;[Lcom/mopub/common/MediationSettings;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->initializeRewardedVideo(Landroid/app/Activity;[Lcom/mopub/common/MediationSettings;)V");
            MoPub.initializeRewardedVideo(p0, p1);
            startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->initializeRewardedVideo(Landroid/app/Activity;[Lcom/mopub/common/MediationSettings;)V");
        }
    }

    public static void safedk_MoPub_setRewardedVideoListener_6902540f770bcc99c01175051cd4dafb(Object p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->setRewardedVideoListener(Ljava/lang/Object;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->setRewardedVideoListener(Ljava/lang/Object;)V");
            MoPub.setRewardedVideoListener(p0);
            startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->setRewardedVideoListener(Ljava/lang/Object;)V");
        }
    }

    public MopubClips(MopubManager mopubType) {
        this.mType = mopubType;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getProviderID() {
        switch (this.mType) {
            case MOPUB:
                return "MopubClips";
            case MOPUB_13PLUS:
                return "MopubClips-13plus";
            case MOPUB_FIRST:
                return "MopubClips-first";
            default:
                throw new IllegalStateException("MopubClips type not provided!");
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getIAPUID() {
        return getProviderID();
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getO7CallProviderID() {
        switch (this.mType) {
            case MOPUB:
                return "mopub-clips";
            case MOPUB_13PLUS:
                return "mopub-clips-13plus";
            case MOPUB_FIRST:
                return "mopub-clips-first";
            default:
                throw new IllegalStateException("MopubClips type not provided!");
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public synchronized boolean showClip() {
        boolean z = false;
        synchronized (this) {
            if (this.hasClip) {
                this.hasClip = false;
                if (canUse(this.mType == MopubManager.MOPUB_13PLUS)) {
                    final C1C c = new C1C();
                    this.lock.lock();
                    try {
                        try {
                            getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.MopubClips.1
                                public static boolean safedk_MoPub_hasRewardedVideo_c4b345101ae32397ba5c7e68df827cc3(String p0) {
                                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->hasRewardedVideo(Ljava/lang/String;)Z");
                                    if (!DexBridge.isSDKEnabled("com.mopub")) {
                                        return false;
                                    }
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->hasRewardedVideo(Ljava/lang/String;)Z");
                                    boolean zHasRewardedVideo = MoPub.hasRewardedVideo(p0);
                                    startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->hasRewardedVideo(Ljava/lang/String;)Z");
                                    return zHasRewardedVideo;
                                }

                                public static void safedk_MoPub_showRewardedVideo_9e9c432522726ba144d51a85e0796a3e(String p0) {
                                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->showRewardedVideo(Ljava/lang/String;)V");
                                    if (DexBridge.isSDKEnabled("com.mopub")) {
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->showRewardedVideo(Ljava/lang/String;)V");
                                        MoPub.showRewardedVideo(p0);
                                        startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->showRewardedVideo(Ljava/lang/String;)V");
                                    }
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    C1C c1c = c;
                                    boolean zSafedk_MoPub_hasRewardedVideo_c4b345101ae32397ba5c7e68df827cc3 = safedk_MoPub_hasRewardedVideo_c4b345101ae32397ba5c7e68df827cc3(MopubClips.this.placementId);
                                    c1c.shown = zSafedk_MoPub_hasRewardedVideo_c4b345101ae32397ba5c7e68df827cc3;
                                    if (zSafedk_MoPub_hasRewardedVideo_c4b345101ae32397ba5c7e68df827cc3) {
                                        MopubClips.this.getAdManager().checkIfInterstitialWillBeShown(MopubClips.this.getProviderID());
                                        safedk_MoPub_showRewardedVideo_9e9c432522726ba144d51a85e0796a3e(MopubClips.this.placementId);
                                    }
                                    MopubClips.this.lock.lock();
                                    try {
                                        MopubClips.this.cond.signal();
                                    } finally {
                                        MopubClips.this.lock.unlock();
                                    }
                                }
                            });
                            this.cond.await();
                            this.lock.unlock();
                        } catch (Throwable th) {
                            this.lock.unlock();
                            throw th;
                        }
                    } catch (InterruptedException e) {
                        this.lock.unlock();
                    }
                    z = c.shown;
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.clips.MopubClips$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class C1C {
        boolean shown;

        C1C() {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class Listener implements MoPubRewardedVideoListener {
        private Map<String, Set<MopubClips>> callbacks;

        private Listener() {
            this.callbacks = new HashMap();
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoLoadSuccess(String adUnitId) {
            Logger.debug(MopubClips.TAG, "onRewardedVideoLoadSuccess = %s", (Object) adUnitId);
            if (this.callbacks.containsKey(adUnitId)) {
                for (MopubClips clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoLoadSuccess(adUnitId);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoLoadFailure(String adUnitId, MoPubErrorCode errorCode) {
            Logger.debug(MopubClips.TAG, "onRewardedVideoLoadFailure = %s", (Object) adUnitId);
            if (this.callbacks.containsKey(adUnitId)) {
                for (MopubClips clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoLoadFailure(adUnitId, errorCode);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoStarted(String adUnitId) {
            Logger.debug(MopubClips.TAG, "onRewardedVideoStarted = %s", (Object) adUnitId);
            if (this.callbacks.containsKey(adUnitId)) {
                for (MopubClips clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoStarted(adUnitId);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoPlaybackError(String adUnitId, MoPubErrorCode errorCode) {
            Logger.debug(MopubClips.TAG, "onRewardedVideoPlaybackError = %s", (Object) adUnitId);
            if (this.callbacks.containsKey(adUnitId)) {
                for (MopubClips clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoPlaybackError(adUnitId, errorCode);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoClicked(String adUnitId) {
            Logger.debug(MopubClips.TAG, "onRewardedVideoClicked = %s", (Object) adUnitId);
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoClosed(String adUnitId) {
            Logger.debug(MopubClips.TAG, "onRewardedVideoClosed = %s", (Object) adUnitId);
            if (this.callbacks.containsKey(adUnitId)) {
                for (MopubClips clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoClosed(adUnitId);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoCompleted(Set adUnitIds, MoPubReward reward) {
            Logger.debug(MopubClips.TAG, "onRewardedVideoCompleted = %s", (Object) adUnitIds);
            Iterator it = adUnitIds.iterator();
            while (it.hasNext()) {
                String adUnitId = (String) it.next();
                if (this.callbacks.containsKey(adUnitId)) {
                    for (MopubClips clip : this.callbacks.get(adUnitId)) {
                        clip.onRewardedVideoCompleted(adUnitId, reward);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void registerCallback(String id, MopubClips clip) {
            Set<MopubClips> clips = this.callbacks.get(id);
            if (clips == null) {
                clips = new HashSet<>();
                this.callbacks.put(id, clips);
            }
            clips.add(clip);
            Logger.debug(MopubClips.TAG, "callbacks = %s", (Object) this.callbacks);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void staticSetup(Activity main, MopubClips clip, String id) {
        if (listener == null) {
            listener = new Listener();
            safedk_MoPub_initializeRewardedVideo_e37fcd876ddb84a493f1bf344b180224(main, new MediationSettings[0]);
            safedk_MoPub_setRewardedVideoListener_6902540f770bcc99c01175051cd4dafb(listener);
        }
        listener.registerCallback(id, clip);
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void setup() {
        if (this.mType == MopubManager.MOPUB_13PLUS) {
            this.placementId = getGridParams().placement == null ? AdParams.MoPub.twitterRewardedVideoUnitID : getGridParams().placement;
        } else if (this.mType == MopubManager.MOPUB_FIRST) {
            this.placementId = getGridParams().placement == null ? AdParams.MoPub.firstRewardedVideoUnitID : getGridParams().placement;
        } else {
            this.placementId = getGridParams().placement == null ? AdParams.MoPub.rewardedVideoID : getGridParams().placement;
        }
        if (this.placementId == null) {
            throw new MissingAdProviderIdException(this);
        }
        if (isInTestMode()) {
            this.placementId = AdParams.MoPub.testRewardedVideoID;
        }
        if (this.mType == MopubManager.MOPUB_13PLUS && !canUseOver13AdPositions()) {
            Logger.error(TAG, "setup: cannot use over 13 ad positions: %s", (Object) getProviderID());
            throw new AgeGateNotPassedException(this);
        }
        int i = this.nSetup;
        this.nSetup = i + 1;
        if (i <= 0) {
            super.setup();
            Logger.debug(TAG, "setup() mopub version: %s", (Object) "4.15.0");
            getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.MopubClips.2
                @Override // java.lang.Runnable
                public void run() {
                    Activity main = AdManager.getAdManagerCallback().getActivity();
                    MopubClips.staticSetup(main, MopubClips.this, MopubClips.this.placementId);
                }
            });
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void onResume() {
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void onPause() {
    }

    private String getKeywords() {
        return MoPubAdProvider.stringifyKeywordParams(MoPubAdProvider.getKeywordParams(this.mType == MopubManager.MOPUB_13PLUS));
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean loadClip() {
        boolean z = false;
        if (!canUse(this.mType == MopubManager.MOPUB_13PLUS)) {
            return false;
        }
        if (this.hasClip) {
            return true;
        }
        Logger.debug(TAG, "loadClip");
        this.lock.lock();
        try {
            if (this.loading) {
                Logger.debug(TAG, "loadClip: Still loading MopubClips , returning");
            } else {
                this.loading = true;
                final String mopubKwd = getKeywords();
                getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.MopubClips.3
                    public static MoPubRewardedVideoManager.RequestParameters safedk_MoPubRewardedVideoManager$RequestParameters_init_bee626522a2c233da2c01219c4acd9e2(String p0, Location p1) {
                        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;-><init>(Ljava/lang/String;Landroid/location/Location;)V");
                        if (!DexBridge.isSDKEnabled("com.mopub")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;-><init>(Ljava/lang/String;Landroid/location/Location;)V");
                        MoPubRewardedVideoManager.RequestParameters requestParameters = new MoPubRewardedVideoManager.RequestParameters(p0, p1);
                        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;-><init>(Ljava/lang/String;Landroid/location/Location;)V");
                        return requestParameters;
                    }

                    public static void safedk_MoPub_loadRewardedVideo_90d42e51065a775d3074b659d6324291(String p0, Object p1, MediationSettings[] p2) {
                        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->loadRewardedVideo(Ljava/lang/String;Ljava/lang/Object;[Lcom/mopub/common/MediationSettings;)V");
                        if (DexBridge.isSDKEnabled("com.mopub")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->loadRewardedVideo(Ljava/lang/String;Ljava/lang/Object;[Lcom/mopub/common/MediationSettings;)V");
                            MoPub.loadRewardedVideo(p0, p1, p2);
                            startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->loadRewardedVideo(Ljava/lang/String;Ljava/lang/Object;[Lcom/mopub/common/MediationSettings;)V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        safedk_MoPub_loadRewardedVideo_90d42e51065a775d3074b659d6324291(MopubClips.this.placementId, safedk_MoPubRewardedVideoManager$RequestParameters_init_bee626522a2c233da2c01219c4acd9e2(mopubKwd, null), new MediationSettings[0]);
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
    protected int getPoints() {
        return 0;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    protected boolean spendPoints(Activity main, int points) {
        return true;
    }

    public void onRewardedVideoLoadSuccess(String adUnitId) {
        Logger.debug(TAG, "onRewardedVideoLoadSuccess() adUnityId: %s", (Object) adUnitId);
        this.lock.lock();
        try {
            this.loading = false;
            this.hasClip = true;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    public void onRewardedVideoLoadFailure(String adUnitId, MoPubErrorCode errorCode) {
        Logger.debug(TAG, "onRewardedVideoLoadFailure() error: %s", (Object) errorCode);
        this.lock.lock();
        try {
            this.loading = false;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    public void onRewardedVideoStarted(String adUnitId) {
        Logger.debug(TAG, "onRewardedVideoStarted() adUnityId: %s", (Object) adUnitId);
    }

    public void onRewardedVideoPlaybackError(String adUnitId, MoPubErrorCode errorCode) {
        Logger.error(TAG, "onRewardedVideoPlaybackError() error: %s", (Object) errorCode);
    }

    public void onRewardedVideoClosed(String adUnitId) {
        Logger.debug(TAG, "onRewardedVideoClosed() adUnitId: %s", (Object) adUnitId);
        videoCompleted(this.mRewardAmount, false);
        this.mRewardAmount = 0;
        preloadVideo();
    }

    public void onRewardedVideoCompleted(String adUnitId, MoPubReward reward) {
        Logger.debug(TAG, "onRewardedVideoCompleted() isReward: %s", (Object) Boolean.valueOf(safedk_MoPubReward_isSuccessful_d76bfaebedc48b07e9a5e386df12e396(reward)));
        if (safedk_MoPubReward_isSuccessful_d76bfaebedc48b07e9a5e386df12e396(reward)) {
            this.mRewardAmount = getAmount();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement;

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
