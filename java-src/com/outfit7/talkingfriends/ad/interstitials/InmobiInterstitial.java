package com.outfit7.talkingfriends.ad.interstitials;

import android.app.Activity;
import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.integralads.avid.library.inmobi.BuildConfig;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.InmobiManager;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class InmobiInterstitial extends BaseInterstitial.BaseAd<GridParams> implements BaseInterstitial.Ads, InMobiInterstitial.InterstitialAdListener2 {
    private static final String TAG = Logger.createTag(InmobiInterstitial.class, "InMobiInterstitial");
    private InMobiInterstitial adView;
    private Condition cond;
    private Lock lock;
    private Interstitial mInterstitial;
    private final boolean mIs13plus;
    private final String mName;

    public static InMobiAdRequestStatus.StatusCode safedk_InMobiAdRequestStatus_getStatusCode_4627463983bd3fae5c58a1a8ebe6cda2(InMobiAdRequestStatus p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiAdRequestStatus;->getStatusCode()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (InMobiAdRequestStatus.StatusCode) DexBridge.generateEmptyObject("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus;->getStatusCode()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        InMobiAdRequestStatus.StatusCode statusCode = p0.getStatusCode();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus;->getStatusCode()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        return statusCode;
    }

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

    public static void safedk_InMobiInterstitial_load_7c1b175f21fa335b4dad27117c64b769(InMobiInterstitial p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiInterstitial;->load()V");
        if (DexBridge.isSDKEnabled(b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiInterstitial;->load()V");
            p0.load();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;->load()V");
        }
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

    public static InMobiAdRequestStatus.StatusCode safedk_getSField_InMobiAdRequestStatus$StatusCode_NO_FILL_2a7c8ba88e33557101cf534fafd9435f() {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: SField> Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;->NO_FILL:Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (InMobiAdRequestStatus.StatusCode) DexBridge.generateEmptyObject("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;->NO_FILL:Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        InMobiAdRequestStatus.StatusCode statusCode = InMobiAdRequestStatus.StatusCode.NO_FILL;
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;->NO_FILL:Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        return statusCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InmobiInterstitial(Interstitial interstitial, boolean is13plus) {
        super();
        interstitial.getClass();
        this.lock = new ReentrantLock();
        this.cond = this.lock.newCondition();
        this.mInterstitial = interstitial;
        this.mIs13plus = is13plus;
        this.mName = is13plus ? BaseAdManager.AD_PROVIDER_INMOBI_13PLUS : BaseAdManager.AD_PROVIDER_INMOBI;
        if (is13plus) {
            interstitial.getAdManagerCallback().getAdManager();
            if (!AdManager.canUseOver13AdPositions()) {
                Logger.debug(TAG, "Age gate not passed. Disabling interstitial: %s", (Object) this.mName);
                disable();
            }
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void init() {
        super.init();
        if (getID() == null) {
            throw new MissingAdProviderIdException(this);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public BaseInterstitial.Ads newInstance() {
        return new InmobiInterstitial(this.mInterstitial, this.mIs13plus).copyGridParams(this);
    }

    private synchronized void setup() {
        Activity main = this.mInterstitial.adManagerCallback.getActivity();
        InmobiManager.initInMobi(this.mInterstitial.adManagerCallback.isInDebugMode(), main);
        this.adView = safedk_InMobiInterstitial_init_14311c016a8eb9a3ba024cc00a9353b9(main, getID().longValue(), this);
    }

    private Long getID() {
        if (getGridParams().placement != null) {
            return getGridParams().placement;
        }
        return this.mIs13plus ? AdParams.InMobi.interstitialPlacement13Plus : AdParams.InMobi.interstitialPlacement;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void fetchAd() {
        setup();
        InmobiManager.setInMobiAgeAndGenderMaybe(this.mIs13plus, getAdManager());
        safedk_InMobiInterstitial_load_7c1b175f21fa335b4dad27117c64b769(this.adView);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean showAd() {
        Logger.debug(TAG, "showAd()");
        if (!this.wasAdLoaded) {
            Logger.debug(TAG, "%s showAd() adWasNotLoaded. Returning", (Object) TAG);
            return false;
        }
        if (!safedk_InMobiInterstitial_isReady_811abd84966cb0a5b536bee8245099db(this.adView)) {
            Logger.error(TAG, "showAd: %s SDK says we have no ad to show", (Object) TAG);
            return false;
        }
        int i = this.adShown;
        this.adShown = i + 1;
        if (i > 0) {
            Logger.debug(TAG, "%s showAd() adShown count is bigger than 0 returning: %s", TAG, Integer.valueOf(this.adShown - 1));
            return false;
        }
        Logger.debug(TAG, "InMobi ShowAd");
        this.mInterstitial.adManagerCallback.logEvent("FullPageAdShown", "adProvider", BuildConfig.SDK_NAME);
        getAdManager().checkIfInterstitialWillBeShown(getName());
        safedk_InMobiInterstitial_show_b11792b513709c4b137a4ae44733c047(this.adView);
        return true;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean haveAd() {
        return safedk_InMobiInterstitial_isReady_811abd84966cb0a5b536bee8245099db(this.adView) && this.adShown <= 0;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public String getName() {
        return this.mName;
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdLoadSucceeded(InMobiInterstitial ad) {
        Logger.debug(TAG, "onAdLoadSucceeded");
        adLoaded();
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdLoadFailed(InMobiInterstitial ad, InMobiAdRequestStatus requestStatus) {
        Logger.debug(TAG, "onAdLoadFailed, err = %s", (Object) safedk_InMobiAdRequestStatus_getStatusCode_4627463983bd3fae5c58a1a8ebe6cda2(requestStatus));
        adFailed(safedk_InMobiAdRequestStatus_getStatusCode_4627463983bd3fae5c58a1a8ebe6cda2(requestStatus) == safedk_getSField_InMobiAdRequestStatus$StatusCode_NO_FILL_2a7c8ba88e33557101cf534fafd9435f() ? 1 : 3);
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdReceived(InMobiInterstitial ad) {
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdDisplayed(InMobiInterstitial ad) {
        Logger.debug(TAG, "onAdDisplayed");
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdDismissed(InMobiInterstitial ad) {
        Logger.debug(TAG, "onAdDismissed");
        logClosedEvent();
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdInteraction(InMobiInterstitial ad, Map<Object, Object> params) {
        Logger.debug(TAG, "onAdInteraction");
        logClickedEvent();
    }

    @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
    public void onAdRewardActionCompleted(InMobiInterstitial ad, Map<Object, Object> rewards) {
        Logger.debug(TAG, "onAdRewardActionCompleted");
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
    public void onUserLeftApplication(InMobiInterstitial ad) {
        Logger.debug(TAG, "onUserLeftApplication");
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public Long placement;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    public GridParams newGridParams() {
        return new GridParams();
    }
}
