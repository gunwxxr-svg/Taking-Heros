package com.outfit7.talkingfriends.ad;

import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.AgeGenderCheckHelper;
import com.outfit7.talkingfriends.SmaatoManager;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.AdDimension;
import com.smaato.soma.AdDownloaderInterface;
import com.smaato.soma.AdListenerInterface;
import com.smaato.soma.AdSettings;
import com.smaato.soma.BannerView;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.internal.requests.settings.UserSettings;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class SmaatoAdProvider extends AdProviderBase<GridParams> implements AdListenerInterface {
    private static final long LOAD_BANNER_MIN_TIME_MS = 10000;
    private static final String TAG = Logger.createTag(SmaatoAdProvider.class, "SmaatoAdProvider");
    private static final int mFingerprint = 52;
    private Condition adReceivedCond;
    private ReentrantLock adReceivedLock;
    private BannerView adView;
    boolean canPassAge;
    boolean canPassGender;
    private volatile long lastAdDelivered;
    private volatile long lastAdReceived;
    private long lastLoadBannerTm;
    private SmaatoType mType;

    public static void safedk_BannerView_asyncLoadNewBanner_d435af42de8bd695c6a18e95ac69b947(BannerView p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->asyncLoadNewBanner()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->asyncLoadNewBanner()V");
            p0.asyncLoadNewBanner();
            startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->asyncLoadNewBanner()V");
        }
    }

    public static ViewParent safedk_BannerView_getParent_1d428d7c7ce2dfb70d67153b650a4f72(BannerView p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->getParent()Landroid/view/ViewParent;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (ViewParent) DexBridge.generateEmptyObject("Landroid/view/ViewParent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->getParent()Landroid/view/ViewParent;");
        ViewParent parent = p0.getParent();
        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->getParent()Landroid/view/ViewParent;");
        return parent;
    }

    public static ErrorCode safedk_ReceivedBannerInterface_getErrorCode_6f4f7d4e499d63d2d223a7ceab9f6b32(ReceivedBannerInterface p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/ReceivedBannerInterface;->getErrorCode()Lcom/smaato/soma/ErrorCode;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (ErrorCode) DexBridge.generateEmptyObject("Lcom/smaato/soma/ErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ReceivedBannerInterface;->getErrorCode()Lcom/smaato/soma/ErrorCode;");
        ErrorCode errorCode = p0.getErrorCode();
        startTimeStats.stopMeasure("Lcom/smaato/soma/ReceivedBannerInterface;->getErrorCode()Lcom/smaato/soma/ErrorCode;");
        return errorCode;
    }

    public static ErrorCode safedk_getSField_ErrorCode_NO_ERROR_7dd96e909afee675fd099d24a68907f1() {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/ErrorCode;->NO_ERROR:Lcom/smaato/soma/ErrorCode;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (ErrorCode) DexBridge.generateEmptyObject("Lcom/smaato/soma/ErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ErrorCode;->NO_ERROR:Lcom/smaato/soma/ErrorCode;");
        ErrorCode errorCode = ErrorCode.NO_ERROR;
        startTimeStats.stopMeasure("Lcom/smaato/soma/ErrorCode;->NO_ERROR:Lcom/smaato/soma/ErrorCode;");
        return errorCode;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private enum SmaatoType {
        UNDER_13("SmaatoAdProvider", AdParams.Smaato.publisherID, AdParams.Smaato.bannerAdspaceID),
        OVER_13("SmaatoAdProvider-13plus", AdParams.Smaato.publisherID, AdParams.Smaato.bannerAdspaceID13plus),
        SMAATO_2ND("SmaatoAdProvider-2nd", AdParams.Smaato.publisherID, AdParams.Smaato.bannerAdspaceID_2nd);

        private final Integer adspaceID;
        private final String providerId;
        private final Integer publisherID;

        SmaatoType(String providerId, Integer publisherId, Integer adspaceID) {
            this.providerId = providerId;
            this.publisherID = publisherId;
            this.adspaceID = adspaceID;
        }
    }

    public SmaatoAdProvider(AdManager adManager, int width, SmaatoManager type) {
        super(adManager, width);
        this.canPassAge = false;
        this.canPassGender = false;
        switch (type) {
            case SMAATO:
                this.mType = SmaatoType.UNDER_13;
                break;
            case SMAATO_13PLUS:
                this.mType = SmaatoType.OVER_13;
                this.is13plus = true;
                break;
            case SMAATO_2ND:
                this.mType = SmaatoType.SMAATO_2ND;
                break;
            default:
                throw new IllegalStateException("SmaatoAdProvider type not provided!");
        }
        this.name = this.mType.providerId;
        this.adReceivedLock = new ReentrantLock();
        this.adReceivedCond = this.adReceivedLock.newCondition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer getPublisherId(boolean isTestMode) {
        if (isTestMode) {
            return AdParams.Smaato.test_publisherID;
        }
        Integer id = getGridParams().publisherId;
        if (id == null) {
            return this.mType.publisherID;
        }
        return id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer getAdspaceId(boolean isTestMode) {
        if (isTestMode) {
            return AdParams.Smaato.test_adspaceID;
        }
        Integer id = getGridParams().placement;
        if (id == null) {
            return this.mType.adspaceID;
        }
        return id;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void setup() {
        if (this.adView != null) {
            super.setup();
            return;
        }
        if (getPublisherId(false) == null) {
            throw new MissingAdProviderIdException(getName() + " publisherID is missing");
        }
        if (getAdspaceId(false) == null) {
            throw new MissingAdProviderIdException(getName() + " adspaceID is missing");
        }
        if (this.is13plus) {
            BaseAdManager baseAdManager = this.adManager;
            if (!BaseAdManager.canUseOver13AdPositions()) {
                Logger.error(TAG, "setup: cannot use over 13 ad positions");
                throw new AgeGateNotPassedException(this);
            }
        }
        if (this.mType == SmaatoType.OVER_13) {
            BaseAdManager baseAdManager2 = this.adManager;
            if (BaseAdManager.canUseOver13AdPositions()) {
                this.canPassAge = AgeGenderCheckHelper.canPassAge(AdManager.getAdManagerCallback().getActivity());
                this.canPassGender = AgeGenderCheckHelper.canPassGender(AdManager.getAdManagerCallback().getActivity());
            }
        }
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.SmaatoAdProvider.1
                public static void safedk_AdSettings_setAdDimension_a7f5aa9685f74e44d2987ffb09068ede(AdSettings p0, AdDimension p1) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setAdDimension(Lcom/smaato/soma/AdDimension;)V");
                    if (DexBridge.isSDKEnabled("com.smaato")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setAdDimension(Lcom/smaato/soma/AdDimension;)V");
                        p0.setAdDimension(p1);
                        startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setAdDimension(Lcom/smaato/soma/AdDimension;)V");
                    }
                }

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

                public static void safedk_BannerView_addAdListener_2945bb655504e13a33a1dc304c9a1e1a(BannerView p0, AdListenerInterface p1) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->addAdListener(Lcom/smaato/soma/AdListenerInterface;)V");
                    if (DexBridge.isSDKEnabled("com.smaato")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->addAdListener(Lcom/smaato/soma/AdListenerInterface;)V");
                        p0.addAdListener(p1);
                        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->addAdListener(Lcom/smaato/soma/AdListenerInterface;)V");
                    }
                }

                public static AdSettings safedk_BannerView_getAdSettings_75a99c23a1be35b1c502ba044527f219(BannerView p0) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                    AdSettings adSettings = p0.getAdSettings();
                    startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                    return adSettings;
                }

                public static UserSettings safedk_BannerView_getUserSettings_1fd56b2e0bf0deea636ec4eb5e286e06(BannerView p0) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
                    UserSettings userSettings = p0.getUserSettings();
                    startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
                    return userSettings;
                }

                public static void safedk_BannerView_setAutoReloadEnabled_57a9f8e3adc5e7f20516ff7f1dd99fa5(BannerView p0, boolean p1) {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->setAutoReloadEnabled(Z)V");
                    if (DexBridge.isSDKEnabled("com.smaato")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->setAutoReloadEnabled(Z)V");
                        p0.setAutoReloadEnabled(p1);
                        startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->setAutoReloadEnabled(Z)V");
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

                public static AdDimension safedk_getSField_AdDimension_DEFAULT_783c91884485abc182e1e366eee6f63e() {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/AdDimension;->DEFAULT:Lcom/smaato/soma/AdDimension;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return (AdDimension) DexBridge.generateEmptyObject("Lcom/smaato/soma/AdDimension;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdDimension;->DEFAULT:Lcom/smaato/soma/AdDimension;");
                    AdDimension adDimension = AdDimension.DEFAULT;
                    startTimeStats.stopMeasure("Lcom/smaato/soma/AdDimension;->DEFAULT:Lcom/smaato/soma/AdDimension;");
                    return adDimension;
                }

                public static AdDimension safedk_getSField_AdDimension_LEADERBOARD_b71ca02628b468a8efbc853a7cf89eae() {
                    com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/AdDimension;->LEADERBOARD:Lcom/smaato/soma/AdDimension;");
                    if (!DexBridge.isSDKEnabled("com.smaato")) {
                        return (AdDimension) DexBridge.generateEmptyObject("Lcom/smaato/soma/AdDimension;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdDimension;->LEADERBOARD:Lcom/smaato/soma/AdDimension;");
                    AdDimension adDimension = AdDimension.LEADERBOARD;
                    startTimeStats.stopMeasure("Lcom/smaato/soma/AdDimension;->LEADERBOARD:Lcom/smaato/soma/AdDimension;");
                    return adDimension;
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
                    SmaatoAdProvider.this.adView = new BannerView(SmaatoAdProvider.this.adManager.getActivity());
                    RelativeLayout topLevel = SmaatoAdProvider.this.createTopLevel(SmaatoAdProvider.this.adView);
                    BannerView bannerView = SmaatoAdProvider.this.adView;
                    if (bannerView != null) {
                        topLevel.addView(bannerView);
                    }
                    SmaatoAdProvider.this.setupLayout(topLevel);
                    safedk_BannerView_addAdListener_2945bb655504e13a33a1dc304c9a1e1a(SmaatoAdProvider.this.adView, SmaatoAdProvider.this);
                    safedk_AdSettings_setAdDimension_a7f5aa9685f74e44d2987ffb09068ede(safedk_BannerView_getAdSettings_75a99c23a1be35b1c502ba044527f219(SmaatoAdProvider.this.adView), SmaatoAdProvider.this.width == 728 ? safedk_getSField_AdDimension_LEADERBOARD_b71ca02628b468a8efbc853a7cf89eae() : safedk_getSField_AdDimension_DEFAULT_783c91884485abc182e1e366eee6f63e());
                    safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(safedk_BannerView_getAdSettings_75a99c23a1be35b1c502ba044527f219(SmaatoAdProvider.this.adView), SmaatoAdProvider.this.getPublisherId(SmaatoAdProvider.this.adManager.runAdsInTestMode()).intValue());
                    safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(safedk_BannerView_getAdSettings_75a99c23a1be35b1c502ba044527f219(SmaatoAdProvider.this.adView), SmaatoAdProvider.this.getAdspaceId(SmaatoAdProvider.this.adManager.runAdsInTestMode()).intValue());
                    safedk_BannerView_setAutoReloadEnabled_57a9f8e3adc5e7f20516ff7f1dd99fa5(SmaatoAdProvider.this.adView, false);
                    safedk_UserSettings_setCOPPA_00548d2b940911901e77363a9aa92f69(safedk_BannerView_getUserSettings_1fd56b2e0bf0deea636ec4eb5e286e06(SmaatoAdProvider.this.adView), !SmaatoAdProvider.this.is13plus);
                    if (SmaatoAdProvider.this.canPassAge && (yob = SmaatoAdProvider.this.adManager.getAgeGateYearOfBirth()) > 0) {
                        int age = Calendar.getInstance().get(1) - yob;
                        safedk_UserSettings_setAge_75d45959d4c45f29af66473295fbeb44(safedk_BannerView_getUserSettings_1fd56b2e0bf0deea636ec4eb5e286e06(SmaatoAdProvider.this.adView), age);
                    }
                    if (SmaatoAdProvider.this.canPassGender) {
                        BaseAdManager baseAdManager3 = SmaatoAdProvider.this.adManager;
                        int i_gender = BaseAdManager.getAgeGateUserGender(SmaatoAdProvider.this.adManager.getActivity());
                        if (i_gender == 1) {
                            safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(safedk_BannerView_getUserSettings_1fd56b2e0bf0deea636ec4eb5e286e06(SmaatoAdProvider.this.adView), safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482());
                        }
                        if (i_gender == 2) {
                            safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(safedk_BannerView_getUserSettings_1fd56b2e0bf0deea636ec4eb5e286e06(SmaatoAdProvider.this.adView), safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482());
                        }
                    }
                }
            });
            this.adReceivedCond.signal();
        } catch (Exception e) {
            Logger.error(TAG, "setup() error");
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.smaato.soma.AdListenerInterface
    public void onReceiveAd(AdDownloaderInterface adDownloaderInterface, ReceivedBannerInterface receivedBannerInterface) {
        if (safedk_ReceivedBannerInterface_getErrorCode_6f4f7d4e499d63d2d223a7ceab9f6b32(receivedBannerInterface) != safedk_getSField_ErrorCode_NO_ERROR_7dd96e909afee675fd099d24a68907f1()) {
            Logger.debug(TAG, "onReceiveAd() - error received: %s", (Object) safedk_ReceivedBannerInterface_getErrorCode_6f4f7d4e499d63d2d223a7ceab9f6b32(receivedBannerInterface));
            this.failReason = "fail-nofill";
        } else {
            this.lastAdReceived = System.currentTimeMillis();
        }
        this.adReceivedLock.lock();
        try {
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected View getAdView() {
        return (View) safedk_BannerView_getParent_1d428d7c7ce2dfb70d67153b650a4f72(this.adView);
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean requestFreshAd() {
        if (this.lastAdDelivered != this.lastAdReceived) {
            this.lastAdDelivered = this.lastAdReceived;
            return true;
        }
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.SmaatoAdProvider.2
                @Override // java.lang.Runnable
                public void run() {
                    SmaatoAdProvider.this.loadBanner();
                }
            });
            if (!this.adReceivedCond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                this.failReason = "fail-timeout";
            } else if (this.lastAdDelivered != this.lastAdReceived) {
                return requestFreshAd();
            }
        } catch (InterruptedException e) {
            Logger.error(TAG, "requestFreshAd", (Throwable) e);
        } finally {
            this.adReceivedLock.unlock();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadBanner() {
        long curTime = System.currentTimeMillis();
        safedk_BannerView_asyncLoadNewBanner_d435af42de8bd695c6a18e95ac69b947(this.adView);
        if (curTime > this.lastLoadBannerTm + 10000) {
            this.lastLoadBannerTm = curTime;
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public int getFingerPrint() {
        return 52;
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
    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    public GridParams newGridParams() {
        return new GridParams();
    }
}
