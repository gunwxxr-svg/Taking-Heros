package com.outfit7.talkingfriends.ad.interstitials;

import android.content.Context;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.AgeGenderCheckHelper;
import com.outfit7.talkingfriends.SmaatoManager;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.AdSettings;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.interstitial.InterstitialAdListener;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public class SmaatoInterstitial extends BaseInterstitial.BaseAd<GridParams> implements BaseInterstitial.Ads, InterstitialAdListener {
    private static final String TAG = Logger.createTag(SmaatoInterstitial.class, "SmaatoInterstitial");
    private boolean isReady;
    private Interstitial mInterstitial;
    private final SmaatoManager mManager;
    private final SmaatoType mType;
    private com.smaato.soma.interstitial.Interstitial smaatoInterstitial;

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

    public static void safedk_Interstitial_asyncLoadNewBanner_0b92ff1055151b8d6e8254f9547a2953(com.smaato.soma.interstitial.Interstitial p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->asyncLoadNewBanner()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->asyncLoadNewBanner()V");
            p0.asyncLoadNewBanner();
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->asyncLoadNewBanner()V");
        }
    }

    public static AdSettings safedk_Interstitial_getAdSettings_1216f56e54171f6794a40659c3920586(com.smaato.soma.interstitial.Interstitial p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        AdSettings adSettings = p0.getAdSettings();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        return adSettings;
    }

    public static UserSettings safedk_Interstitial_getUserSettings_747a35fe4a383bf3edaaf7adabeea339(com.smaato.soma.interstitial.Interstitial p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
        UserSettings userSettings = p0.getUserSettings();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
        return userSettings;
    }

    public static com.smaato.soma.interstitial.Interstitial safedk_Interstitial_init_ef701268ab5286510f9db309ab2a1176(Context p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;-><init>(Landroid/content/Context;)V");
        com.smaato.soma.interstitial.Interstitial interstitial = new com.smaato.soma.interstitial.Interstitial(p0);
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;-><init>(Landroid/content/Context;)V");
        return interstitial;
    }

    public static boolean safedk_Interstitial_isInterstitialReady_74cd0c40c89a47d40299d2d091420519(com.smaato.soma.interstitial.Interstitial p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->isInterstitialReady()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->isInterstitialReady()Z");
        boolean zIsInterstitialReady = p0.isInterstitialReady();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->isInterstitialReady()Z");
        return zIsInterstitialReady;
    }

    public static void safedk_Interstitial_setInterstitialAdListener_dd8d0c572b601081ac3904045bd6d681(com.smaato.soma.interstitial.Interstitial p0, InterstitialAdListener p1) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->setInterstitialAdListener(Lcom/smaato/soma/interstitial/InterstitialAdListener;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->setInterstitialAdListener(Lcom/smaato/soma/interstitial/InterstitialAdListener;)V");
            p0.setInterstitialAdListener(p1);
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->setInterstitialAdListener(Lcom/smaato/soma/interstitial/InterstitialAdListener;)V");
        }
    }

    public static void safedk_Interstitial_show_7e4cfd654fc9292be32615dbf4f6cb07(com.smaato.soma.interstitial.Interstitial p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/interstitial/Interstitial;->show()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;->show()V");
            p0.show();
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;->show()V");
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

    public static UserSettings.Gender safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75() {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        UserSettings.Gender gender = UserSettings.Gender.FEMALE;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        return gender;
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

    /* JADX INFO: loaded from: classes3.dex */
    private enum SmaatoType {
        UNDER_13("SmaatoInterstitial", AdParams.Smaato.publisherID, AdParams.Smaato.interstitialAdspaceID),
        OVER_13("SmaatoInterstitial-13plus", AdParams.Smaato.publisherID, AdParams.Smaato.interstitialAdspaceID13plus, true),
        SMAATO_2ND("SmaatoInterstitial-2nd", AdParams.Smaato.publisherID, AdParams.Smaato.interstitialAdspaceID_2nd);

        private final Integer adspaceID;
        private final boolean is13plus;
        private final String providerId;
        private final Integer publisherID;

        SmaatoType(String providerId, Integer publisherId, Integer adspaceID) {
            this(providerId, publisherId, adspaceID, false);
        }

        SmaatoType(String providerId, Integer publisherId, Integer adspaceID, boolean is13plus) {
            this.providerId = providerId;
            this.publisherID = publisherId;
            this.adspaceID = adspaceID;
            this.is13plus = is13plus;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmaatoInterstitial(Interstitial interstitial, SmaatoManager type) {
        super();
        interstitial.getClass();
        this.mManager = type;
        this.mInterstitial = interstitial;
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
                throw new IllegalStateException("SmaatoInterstitial type not provided!");
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void init() {
        super.init();
        Integer publisherId = getPublisherId(false);
        Logger.debug(TAG, "Init(): publisherId %s , %s", publisherId, getProviderID());
        if (publisherId == null) {
            throw new MissingAdProviderIdException("setup: missing publisherId for: " + getProviderID());
        }
        Integer adspaceId = getAdspaceId(false);
        Logger.debug(TAG, "Init(): adspaceId %s", (Object) adspaceId);
        if (adspaceId != null) {
            if (this.mType.is13plus) {
                this.mInterstitial.getAdManagerCallback().getAdManager();
                if (!AdManager.canUseOver13AdPositions()) {
                    throw new AgeGateNotPassedException(this);
                }
                return;
            }
            return;
        }
        throw new MissingAdProviderIdException("setup: missing adspaceId for: " + getProviderID());
    }

    public String getProviderID() {
        return this.mType.providerId;
    }

    private Integer getPublisherId(boolean isTestMode) {
        if (isTestMode) {
            return AdParams.Smaato.test_publisherID;
        }
        return getGridParams().publisherId == null ? this.mType.publisherID : getGridParams().publisherId;
    }

    private Integer getAdspaceId(boolean isTestMode) {
        if (isTestMode) {
            return AdParams.Smaato.test_adspaceID;
        }
        return getGridParams().placement == null ? this.mType.adspaceID : getGridParams().placement;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void fetchAd() {
        int yob;
        Logger.debug(TAG, "fetchAd()");
        this.smaatoInterstitial = safedk_Interstitial_init_ef701268ab5286510f9db309ab2a1176(getActivity());
        safedk_Interstitial_setInterstitialAdListener_dd8d0c572b601081ac3904045bd6d681(this.smaatoInterstitial, this);
        safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(safedk_Interstitial_getAdSettings_1216f56e54171f6794a40659c3920586(this.smaatoInterstitial), getAdspaceId(isInTestMode()).intValue());
        safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(safedk_Interstitial_getAdSettings_1216f56e54171f6794a40659c3920586(this.smaatoInterstitial), getPublisherId(isInTestMode()).intValue());
        safedk_UserSettings_setCOPPA_00548d2b940911901e77363a9aa92f69(safedk_Interstitial_getUserSettings_747a35fe4a383bf3edaaf7adabeea339(this.smaatoInterstitial), !this.mType.is13plus);
        boolean canPassAge = false;
        boolean canPassGender = false;
        if (this.mType.is13plus) {
            this.mInterstitial.getAdManagerCallback().getAdManager();
            if (AdManager.canUseOver13AdPositions()) {
                canPassAge = AgeGenderCheckHelper.canPassAge(AdManager.getAdManagerCallback().getActivity());
                canPassGender = AgeGenderCheckHelper.canPassGender(AdManager.getAdManagerCallback().getActivity());
            }
        }
        if (canPassAge && (yob = getAdManager().getAgeGateYearOfBirth()) > 0) {
            int age = Calendar.getInstance().get(1) - yob;
            safedk_UserSettings_setAge_75d45959d4c45f29af66473295fbeb44(safedk_Interstitial_getUserSettings_747a35fe4a383bf3edaaf7adabeea339(this.smaatoInterstitial), age);
        }
        if (canPassGender) {
            getAdManager();
            int i_gender = AdManager.getAgeGateUserGender(getAdManager().getActivity());
            if (i_gender == 1) {
                safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(safedk_Interstitial_getUserSettings_747a35fe4a383bf3edaaf7adabeea339(this.smaatoInterstitial), safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482());
            }
            if (i_gender == 2) {
                safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(safedk_Interstitial_getUserSettings_747a35fe4a383bf3edaaf7adabeea339(this.smaatoInterstitial), safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75());
            }
        }
        safedk_Interstitial_asyncLoadNewBanner_0b92ff1055151b8d6e8254f9547a2953(this.smaatoInterstitial);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean showAd() {
        Logger.debug(TAG, "showAd()");
        if (!safedk_Interstitial_isInterstitialReady_74cd0c40c89a47d40299d2d091420519(this.smaatoInterstitial)) {
            return false;
        }
        getAdManager().checkIfInterstitialWillBeShown(getName());
        safedk_Interstitial_show_7e4cfd654fc9292be32615dbf4f6cb07(this.smaatoInterstitial);
        return true;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public BaseInterstitial.Ads newInstance() {
        Logger.debug(TAG, "newInstance()");
        return new SmaatoInterstitial(this.mInterstitial, this.mManager).copyGridParams(this);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean haveAd() {
        Logger.debug(TAG, "haveAd()");
        return this.mInterstitial != null && this.isReady && safedk_Interstitial_isInterstitialReady_74cd0c40c89a47d40299d2d091420519(this.smaatoInterstitial);
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onReadyToShow() {
        Logger.debug(TAG, "onReadyToShow()");
        this.isReady = true;
        adLoaded();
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
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onFailedToLoadAd() {
        Logger.debug(TAG, "onFailedToLoadAd()");
        this.isReady = false;
        adFailed(1);
    }

    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public Integer placement;
        public Integer publisherId;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "publisherId=" + this.publisherId + ", placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    public GridParams newGridParams() {
        return new GridParams();
    }
}
