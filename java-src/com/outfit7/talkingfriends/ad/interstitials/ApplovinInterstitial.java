package com.outfit7.talkingfriends.ad.interstitials;

import android.content.Context;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ApplovinManager;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes3.dex */
public class ApplovinInterstitial extends BaseInterstitial.BaseAd<GridParams> implements AppLovinAdDisplayListener, AppLovinAdLoadListener, AppLovinAdClickListener {
    private static final String TAG = Logger.createTag(ApplovinInterstitial.class, "ApplovinInterstitial");
    private final BaseAdManager.AdManagerCallback mAdManagerCallback;
    private AppLovinAd mAppLovinAd;
    private final Interstitial mInterstitial;
    private final boolean mIs13plus;

    public static void safedk_AppLovinAdService_loadNextAd_42306d578739d1ce4ed83b34d61d4578(AppLovinAdService p0, AppLovinAdSize p1, AppLovinAdLoadListener p2) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdService;->loadNextAd(Lcom/applovin/sdk/AppLovinAdSize;Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
        if (DexBridge.isSDKEnabled(b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.g, "Lcom/applovin/sdk/AppLovinAdService;->loadNextAd(Lcom/applovin/sdk/AppLovinAdSize;Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
            p0.loadNextAd(p1, p2);
            startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdService;->loadNextAd(Lcom/applovin/sdk/AppLovinAdSize;Lcom/applovin/sdk/AppLovinAdLoadListener;)V");
        }
    }

    public static boolean safedk_AppLovinAd_isVideoAd_a4db052c83ac0e5682cf94dd99e47523(AppLovinAd p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAd;->isVideoAd()Z");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/sdk/AppLovinAd;->isVideoAd()Z");
        boolean zIsVideoAd = p0.isVideoAd();
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAd;->isVideoAd()Z");
        return zIsVideoAd;
    }

    public static void safedk_AppLovinInterstitialAdDialog_setAdClickListener_45ef7dd7a6eb1f2bccd025ec99c20001(AppLovinInterstitialAdDialog p0, AppLovinAdClickListener p1) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
        if (DexBridge.isSDKEnabled(b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.g, "Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
            p0.setAdClickListener(p1);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
        }
    }

    public static void safedk_AppLovinInterstitialAdDialog_setAdDisplayListener_ea88c87ae09c158b16de9ce72af1beeb(AppLovinInterstitialAdDialog p0, AppLovinAdDisplayListener p1) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
        if (DexBridge.isSDKEnabled(b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.g, "Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
            p0.setAdDisplayListener(p1);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
        }
    }

    public static void safedk_AppLovinInterstitialAdDialog_showAndRender_379c8d5dd548fa443d8c41eb60aea2d8(AppLovinInterstitialAdDialog p0, AppLovinAd p1) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAdDialog;->showAndRender(Lcom/applovin/sdk/AppLovinAd;)V");
        if (DexBridge.isSDKEnabled(b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.g, "Lcom/applovin/adview/AppLovinInterstitialAdDialog;->showAndRender(Lcom/applovin/sdk/AppLovinAd;)V");
            p0.showAndRender(p1);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAdDialog;->showAndRender(Lcom/applovin/sdk/AppLovinAd;)V");
        }
    }

    public static AppLovinInterstitialAdDialog safedk_AppLovinInterstitialAd_create_f316b0d7b7af3069385c3345e23f4735(AppLovinSdk p0, Context p1) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/adview/AppLovinInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogCreate = AppLovinInterstitialAd.create(p0, p1);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAd;->create(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/adview/AppLovinInterstitialAdDialog;");
        return appLovinInterstitialAdDialogCreate;
    }

    public static AppLovinAdService safedk_AppLovinSdk_getAdService_ec04d08cac0e921f3d2f88ce28dff34e(AppLovinSdk p0) {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinSdk;->getAdService()Lcom/applovin/sdk/AppLovinAdService;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/sdk/AppLovinSdk;->getAdService()Lcom/applovin/sdk/AppLovinAdService;");
        AppLovinAdService adService = p0.getAdService();
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdk;->getAdService()Lcom/applovin/sdk/AppLovinAdService;");
        return adService;
    }

    public static AppLovinAdSize safedk_getSField_AppLovinAdSize_INTERSTITIAL_f658c7cd5580cc22324cf7123de24668() {
        com.safedk.android.utils.Logger.d("AppLovin|SafeDK: SField> Lcom/applovin/sdk/AppLovinAdSize;->INTERSTITIAL:Lcom/applovin/sdk/AppLovinAdSize;");
        if (!DexBridge.isSDKEnabled(b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/sdk/AppLovinAdSize;->INTERSTITIAL:Lcom/applovin/sdk/AppLovinAdSize;");
        AppLovinAdSize appLovinAdSize = AppLovinAdSize.INTERSTITIAL;
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;->INTERSTITIAL:Lcom/applovin/sdk/AppLovinAdSize;");
        return appLovinAdSize;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplovinInterstitial(Interstitial interstitial, boolean is13Plus) {
        super();
        interstitial.getClass();
        this.mInterstitial = interstitial;
        this.mIs13plus = is13Plus;
        this.mAdManagerCallback = this.mInterstitial.getAdManagerCallback();
        if (is13Plus) {
            this.mAdManagerCallback.getAdManager();
            if (!AdManager.canUseOver13AdPositions()) {
                Logger.warning(TAG, "Age gate not passed. Disabling interstitial: %s", (Object) TAG);
                disable();
            }
        }
    }

    private String getId() {
        if (this.mIs13plus) {
            if (getGridParams().sdkKey == null) {
                return AdParams.Applovin.sdkKey13Plus;
            }
            String sdkKey = getGridParams().sdkKey;
            return sdkKey;
        }
        if (getGridParams().sdkKey == null) {
            return AdParams.Applovin.sdkKey;
        }
        String sdkKey2 = getGridParams().sdkKey;
        return sdkKey2;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public BaseInterstitial.Ads newInstance() {
        return new ApplovinInterstitial(this.mInterstitial, this.mIs13plus).copyGridParams(this);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void init() {
        super.init();
        String id = getId();
        if (id == null) {
            throw new MissingAdProviderIdException(this);
        }
        ApplovinManager.getInstance(this.mAdManagerCallback, id);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void fetchAd() {
        Logger.debug(TAG, "fetchAd");
        AppLovinSdk sdk = ApplovinManager.getInstance(this.mAdManagerCallback, getId());
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "AppLovin SDK hash: %s", (Object) Integer.valueOf(sdk.hashCode()));
        }
        AppLovinAdService adService = safedk_AppLovinSdk_getAdService_ec04d08cac0e921f3d2f88ce28dff34e(sdk);
        safedk_AppLovinAdService_loadNextAd_42306d578739d1ce4ed83b34d61d4578(adService, safedk_getSField_AppLovinAdSize_INTERSTITIAL_f658c7cd5580cc22324cf7123de24668(), this);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean showAd() {
        Logger.debug(TAG, "showAd");
        synchronized (this) {
            if (this.mAppLovinAd == null) {
                Logger.error(TAG, "showAd: mAppLovinAd object is null. Meaning we do not have an ad");
                return false;
            }
            if (!this.wasAdLoaded) {
                Logger.error(TAG, "showAd: wasAdLoaded variable is false");
                return false;
            }
            AppLovinInterstitialAdDialog adDialog = safedk_AppLovinInterstitialAd_create_f316b0d7b7af3069385c3345e23f4735(ApplovinManager.getInstance(this.mAdManagerCallback, getId()), this.mAdManagerCallback.getActivity());
            safedk_AppLovinInterstitialAdDialog_setAdDisplayListener_ea88c87ae09c158b16de9ce72af1beeb(adDialog, this);
            safedk_AppLovinInterstitialAdDialog_setAdClickListener_45ef7dd7a6eb1f2bccd025ec99c20001(adDialog, this);
            int i = this.adShown;
            this.adShown = i + 1;
            if (i > 0) {
                Logger.error(TAG, "showAd: adShown variable is bigger than 0. Value: %s", (Object) Integer.valueOf(this.adShown - 1));
                return false;
            }
            if (!safedk_AppLovinAd_isVideoAd_a4db052c83ac0e5682cf94dd99e47523(this.mAppLovinAd)) {
                Logger.warning(TAG, "showAd: Applovin creative is not a video and and thus will not be shown in activity");
            }
            getAdManager().checkIfInterstitialWillBeShown(getName());
            safedk_AppLovinInterstitialAdDialog_showAndRender_379c8d5dd548fa443d8c41eb60aea2d8(adDialog, this.mAppLovinAd);
            return true;
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean haveAd() {
        Logger.debug(TAG, "haveAd");
        if (this.adShown > 0) {
            return false;
        }
        return this.wasAdLoaded;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public String getName() {
        return super.getName() + (this.mIs13plus ? "-13plus" : "");
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(AppLovinAd appLovinAd) {
        Logger.debug(TAG, "adDisplayed");
        synchronized (this) {
            this.mAppLovinAd = null;
        }
        BaseAdManager.AdManagerCallback main = this.mAdManagerCallback;
        main.incMenuDisabled();
        main.softPause();
        BaseAdManager.AdManagerCallback adManagerCallback = this.mAdManagerCallback;
        Object[] objArr = new Object[2];
        objArr[0] = "adProvider";
        objArr[1] = AppLovinSdk.URI_SCHEME + (this.mIs13plus ? "-13plus" : "");
        adManagerCallback.logEvent("FullPageAdShown", objArr);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd appLovinAd) {
        Logger.debug(TAG, "adHidden");
        synchronized (this) {
            this.mAppLovinAd = null;
        }
        BaseAdManager.AdManagerCallback main = this.mAdManagerCallback;
        main.decMenuDisabled();
        main.softResume();
        logClosedEvent();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        Logger.debug(TAG, "adReceived");
        synchronized (this) {
            this.mAppLovinAd = appLovinAd;
        }
        adLoaded();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int reason) {
        Logger.debug(TAG, "failedToReceiveAd");
        synchronized (this) {
            this.mAppLovinAd = null;
        }
        if (reason == 204) {
            adFailed(1);
        } else if (reason == -102) {
            adFailed(2);
        } else {
            adFailed(3);
        }
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd appLovinAd) {
        Logger.debug(TAG, "adClicked");
        logClickedEvent();
    }

    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String sdkKey;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "sdkKey=" + this.sdkKey;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    public GridParams newGridParams() {
        return new GridParams();
    }
}
