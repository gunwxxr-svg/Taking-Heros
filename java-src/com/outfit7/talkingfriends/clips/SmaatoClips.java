package com.outfit7.talkingfriends.clips;

import android.content.Context;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.AgeGenderCheckHelper;
import com.outfit7.talkingfriends.SmaatoManager;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.AdSettings;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.video.RewardedVideo;
import com.smaato.soma.video.RewardedVideoListener;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class SmaatoClips extends ClipProvider<GridParams> implements RewardedVideoListener {
    private static final String TAG = Logger.createTag(SmaatoClips.class);
    private boolean isReady;
    private boolean loading;
    private int mRewardAmount;
    private RewardedVideo mRewardedVideo;
    private final SmaatoType mType;
    private int nSetup;
    private boolean videoHasStarted;
    private final Lock lock = new ReentrantLock();
    private final Condition cond = this.lock.newCondition();
    boolean canPassAge = false;
    boolean canPassGender = false;

    /* JADX INFO: loaded from: classes2.dex */
    private enum SmaatoType {
        UNDER_13("SmaatoClips", "smaato-clips", AdParams.Smaato.publisherID, AdParams.Smaato.clipAdspaceID),
        OVER_13("SmaatoClips-13plus", "smaato-clips-13plus", AdParams.Smaato.publisherID, AdParams.Smaato.clipAdspaceID13plus),
        SMAATO_2ND("SmaatoClips-2nd", "smaato-clips-2nd", AdParams.Smaato.publisherID, AdParams.Smaato.clipAdspaceID_2nd);

        private final Integer adspaceID;
        private final String o7CallProviderId;
        private final String providerId;
        private final Integer publisherID;

        SmaatoType(String providerId, String o7CallProviderId, Integer publisherId, Integer adspaceID) {
            this.providerId = providerId;
            this.o7CallProviderId = o7CallProviderId;
            this.publisherID = publisherId;
            this.adspaceID = adspaceID;
        }
    }

    public SmaatoClips(SmaatoManager type) {
        switch (type) {
            case SMAATO:
                this.mType = SmaatoType.UNDER_13;
                return;
            case SMAATO_13PLUS:
                this.mType = SmaatoType.OVER_13;
                return;
            case SMAATO_2ND:
                this.mType = SmaatoType.SMAATO_2ND;
                return;
            default:
                throw new IllegalStateException("SmaatoClips type not provided!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer getPublisherId(boolean isTestMode) {
        if (isTestMode) {
            return AdParams.Smaato.test_clipPublisherID;
        }
        return getGridParams().publisherId == null ? this.mType.publisherID : getGridParams().publisherId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer getAdspaceId(boolean isTestMode) {
        if (isTestMode) {
            return AdParams.Smaato.test_clipAdspaceID;
        }
        return getGridParams().placement == null ? this.mType.adspaceID : getGridParams().placement;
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
    public void onResume() {
        if (this.videoHasStarted || this.mRewardAmount > 0) {
            super.videoCompleted(this.mRewardAmount, false);
            this.videoHasStarted = false;
            this.mRewardAmount = 0;
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void onPause() {
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void setup() {
        Logger.debug(TAG, "setup");
        if (getPublisherId(false) == null) {
            throw new MissingAdProviderIdException("Missing publisherId for " + getProviderID());
        }
        if (getAdspaceId(false) == null) {
            throw new MissingAdProviderIdException("Missing adspaceId for " + getProviderID());
        }
        if (this.mType == SmaatoType.OVER_13 && !canUseOver13AdPositions()) {
            throw new AgeGateNotPassedException(this);
        }
        if (this.mType == SmaatoType.OVER_13 && canUseOver13AdPositions()) {
            this.canPassAge = AgeGenderCheckHelper.canPassAge(AdManager.getAdManagerCallback().getActivity());
            this.canPassGender = AgeGenderCheckHelper.canPassGender(AdManager.getAdManagerCallback().getActivity());
        }
        int i = this.nSetup;
        this.nSetup = i + 1;
        if (i <= 0) {
            super.setup();
            this.mRewardAmount = 0;
            this.lock.lock();
            try {
                getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.SmaatoClips.1
                    public static void safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(AdSettings p0, long p1) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                        if (DexBridge.isSDKEnabled("com.smaato")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                            p0.setAdspaceId(p1);
                            startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                        }
                    }

                    public static void safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(AdSettings p0, long p1) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                        if (DexBridge.isSDKEnabled("com.smaato")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                            p0.setPublisherId(p1);
                            startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                        }
                    }

                    public static AdSettings safedk_RewardedVideo_getAdSettings_081dcb19cb80ed0edcc4c7c046d2735d(RewardedVideo p0) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                        if (!DexBridge.isSDKEnabled("com.smaato")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                        AdSettings adSettings = p0.getAdSettings();
                        startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                        return adSettings;
                    }

                    public static UserSettings safedk_RewardedVideo_getUserSettings_073f713c6ddff81c4864b52f3ed268b0(RewardedVideo p0) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
                        if (!DexBridge.isSDKEnabled("com.smaato")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
                        UserSettings userSettings = p0.getUserSettings();
                        startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
                        return userSettings;
                    }

                    public static RewardedVideo safedk_RewardedVideo_init_984dda0309e85d1ec01832a87380e71a(Context p0) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;-><init>(Landroid/content/Context;)V");
                        if (!DexBridge.isSDKEnabled("com.smaato")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;-><init>(Landroid/content/Context;)V");
                        RewardedVideo rewardedVideo = new RewardedVideo(p0);
                        startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;-><init>(Landroid/content/Context;)V");
                        return rewardedVideo;
                    }

                    public static void safedk_RewardedVideo_setAutoCloseDuration_e2bffe516bfcc4a98e7383aac1e4c6b8(RewardedVideo p0, int p1) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->setAutoCloseDuration(I)V");
                        if (DexBridge.isSDKEnabled("com.smaato")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->setAutoCloseDuration(I)V");
                            p0.setAutoCloseDuration(p1);
                            startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->setAutoCloseDuration(I)V");
                        }
                    }

                    public static void safedk_RewardedVideo_setRewardedVideoListener_e5336a774243abaae621cc473aef7cc0(RewardedVideo p0, RewardedVideoListener p1) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
                        if (DexBridge.isSDKEnabled("com.smaato")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
                            p0.setRewardedVideoListener(p1);
                            startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
                        }
                    }

                    public static void safedk_UserSettings_setAge_75d45959d4c45f29af66473295fbeb44(UserSettings p0, int p1) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;->setAge(I)V");
                        if (DexBridge.isSDKEnabled("com.smaato")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;->setAge(I)V");
                            p0.setAge(p1);
                            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;->setAge(I)V");
                        }
                    }

                    public static void safedk_UserSettings_setCOPPA_00548d2b940911901e77363a9aa92f69(UserSettings p0, boolean p1) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;->setCOPPA(Z)V");
                        if (DexBridge.isSDKEnabled("com.smaato")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;->setCOPPA(Z)V");
                            p0.setCOPPA(p1);
                            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;->setCOPPA(Z)V");
                        }
                    }

                    public static void safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(UserSettings p0, UserSettings.Gender p1) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
                        if (DexBridge.isSDKEnabled("com.smaato")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
                            p0.setUserGender(p1);
                            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
                        }
                    }

                    public static UserSettings.Gender safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482() {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                        if (!DexBridge.isSDKEnabled("com.smaato")) {
                            return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                        UserSettings.Gender gender = UserSettings.Gender.MALE;
                        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                        return gender;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        int yob;
                        SmaatoClips.this.mRewardedVideo = safedk_RewardedVideo_init_984dda0309e85d1ec01832a87380e71a(SmaatoClips.this.getActivity());
                        safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(safedk_RewardedVideo_getAdSettings_081dcb19cb80ed0edcc4c7c046d2735d(SmaatoClips.this.mRewardedVideo), SmaatoClips.this.getPublisherId(SmaatoClips.this.isInTestMode()).intValue());
                        safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(safedk_RewardedVideo_getAdSettings_081dcb19cb80ed0edcc4c7c046d2735d(SmaatoClips.this.mRewardedVideo), SmaatoClips.this.getAdspaceId(SmaatoClips.this.isInTestMode()).intValue());
                        safedk_RewardedVideo_setAutoCloseDuration_e2bffe516bfcc4a98e7383aac1e4c6b8(SmaatoClips.this.mRewardedVideo, 5);
                        safedk_RewardedVideo_setRewardedVideoListener_e5336a774243abaae621cc473aef7cc0(SmaatoClips.this.mRewardedVideo, SmaatoClips.this);
                        safedk_UserSettings_setCOPPA_00548d2b940911901e77363a9aa92f69(safedk_RewardedVideo_getUserSettings_073f713c6ddff81c4864b52f3ed268b0(SmaatoClips.this.mRewardedVideo), SmaatoClips.this.mType != SmaatoType.OVER_13);
                        if (SmaatoClips.this.canPassAge && (yob = SmaatoClips.this.getAdManager().getAgeGateYearOfBirth()) > 0) {
                            int age = Calendar.getInstance().get(1) - yob;
                            safedk_UserSettings_setAge_75d45959d4c45f29af66473295fbeb44(safedk_RewardedVideo_getUserSettings_073f713c6ddff81c4864b52f3ed268b0(SmaatoClips.this.mRewardedVideo), age);
                        }
                        if (SmaatoClips.this.canPassGender) {
                            SmaatoClips.this.getAdManager();
                            int i_gender = AdManager.getAgeGateUserGender(SmaatoClips.this.getAdManager().getActivity());
                            if (i_gender == 1) {
                                safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(safedk_RewardedVideo_getUserSettings_073f713c6ddff81c4864b52f3ed268b0(SmaatoClips.this.mRewardedVideo), safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482());
                            }
                            if (i_gender == 2) {
                                safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(safedk_RewardedVideo_getUserSettings_073f713c6ddff81c4864b52f3ed268b0(SmaatoClips.this.mRewardedVideo), safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482());
                            }
                        }
                        SmaatoClips.this.lock.lock();
                        try {
                            SmaatoClips.this.cond.signal();
                        } finally {
                            SmaatoClips.this.lock.unlock();
                        }
                    }
                });
                this.cond.wait();
            } catch (Exception e) {
            } finally {
                this.lock.unlock();
            }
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
                Logger.debug(TAG, "loadClip: Still loading SmaatoClips, returning");
                this.lock.unlock();
                z = false;
            } else {
                this.loading = true;
                getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.SmaatoClips.2
                    public static void safedk_RewardedVideo_asyncLoadNewBanner_cadbaf063740dc9ad94fa0a9799da95e(RewardedVideo p0) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->asyncLoadNewBanner()V");
                        if (DexBridge.isSDKEnabled("com.smaato")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->asyncLoadNewBanner()V");
                            p0.asyncLoadNewBanner();
                            startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->asyncLoadNewBanner()V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        safedk_RewardedVideo_asyncLoadNewBanner_cadbaf063740dc9ad94fa0a9799da95e(SmaatoClips.this.mRewardedVideo);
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
    public boolean showClip() {
        Logger.debug(TAG, "showClip() haveClip: %s", (Object) Boolean.valueOf(this.hasClip));
        if (!this.hasClip) {
            return false;
        }
        this.hasClip = false;
        this.lock.lock();
        try {
            getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.SmaatoClips.3
                public static void safedk_RewardedVideo_show_2f91d6711a7609c6bd826ea870b3f523(RewardedVideo p0) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->show()V");
                    if (DexBridge.isSDKEnabled("com.smaato")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->show()V");
                        p0.show();
                        startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->show()V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (SmaatoClips.this.isReady) {
                        SmaatoClips.this.getAdManager().checkIfInterstitialWillBeShown(SmaatoClips.this.getProviderID());
                        safedk_RewardedVideo_show_2f91d6711a7609c6bd826ea870b3f523(SmaatoClips.this.mRewardedVideo);
                    }
                    SmaatoClips.this.lock.lock();
                    try {
                        SmaatoClips.this.cond.signal();
                    } finally {
                        SmaatoClips.this.lock.unlock();
                    }
                }
            });
            this.cond.await();
        } catch (InterruptedException e) {
        } finally {
            this.lock.unlock();
        }
        return this.isReady;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public Integer placement;
        public Integer publisherId;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "publisherId=" + this.publisherId + ", placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public GridParams newGridParams() {
        return new GridParams();
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onRewardedVideoStarted() {
        Logger.debug(TAG, "onRewardedVideoStarted()");
        this.videoHasStarted = true;
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onFirstQuartileCompleted() {
        Logger.debug(TAG, "onFirstQuartileCompleted()");
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onSecondQuartileCompleted() {
        Logger.debug(TAG, "onSecondQuartileCompleted()");
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onThirdQuartileCompleted() {
        Logger.debug(TAG, "onThirdQuartileCompleted()");
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onRewardedVideoCompleted() {
        Logger.debug(TAG, "onRewardedVideoCompleted()");
        this.mRewardAmount = getAmount();
        this.videoHasStarted = false;
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onReadyToShow() {
        this.isReady = true;
        Logger.debug(TAG, "onReadyToShow()");
        this.lock.lock();
        try {
            this.loading = false;
            this.hasClip = true;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onWillShow() {
        Logger.debug(TAG, "onWillShow()");
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onWillOpenLandingPage() {
        Logger.debug(TAG, "onWillOpenLandingPage()");
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onWillClose() {
        Logger.debug(TAG, "onWillClose()");
        super.videoCompleted(this.mRewardAmount, false);
        this.mRewardAmount = 0;
        preloadVideo();
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onFailedToLoadAd() {
        Logger.debug(TAG, "onFailedToLoadAd()");
        this.isReady = false;
        this.lock.lock();
        try {
            this.loading = false;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }
}
