package com.outfit7.talkingfriends.ad.interstitials;

import android.app.Activity;
import android.content.Context;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.FBAdProvider;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes.dex */
public class FacebookInterstitial extends BaseInterstitial.BaseAd<GridParams> implements BaseInterstitial.Ads, InterstitialAdListener {
    private static final String TAG = Logger.createTag(FacebookInterstitial.class, "FacebookInterstitial");
    private InterstitialAd interstitial;
    private Interstitial mInterstitial;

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

    public static void safedk_InterstitialAd_destroy_181050a3c4a1c285b104d4919c82d8f7(InterstitialAd p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->destroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->destroy()V");
            p0.destroy();
            startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->destroy()V");
        }
    }

    public static boolean safedk_InterstitialAd_isAdLoaded_24ef202ba0967b679eb4eeb3895f7aa2(InterstitialAd p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->isAdLoaded()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->isAdLoaded()Z");
        boolean zIsAdLoaded = p0.isAdLoaded();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->isAdLoaded()Z");
        return zIsAdLoaded;
    }

    public static boolean safedk_InterstitialAd_show_4a689bad40955c1fec355a0c2497bab0(InterstitialAd p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->show()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->show()Z");
        boolean zShow = p0.show();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->show()Z");
        return zShow;
    }

    public static AdError safedk_getSField_AdError_NO_FILL_7a1d844cb246829c83bf23d2ca84f635() {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: SField> Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
        AdError adError = AdError.NO_FILL;
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
        return adError;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public BaseInterstitial.Ads newInstance() {
        return new FacebookInterstitial(this.mInterstitial).copyGridParams(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacebookInterstitial(Interstitial interstitial) {
        super();
        interstitial.getClass();
        this.mInterstitial = interstitial;
        this.mInterstitial.adManagerCallback.getAdManager();
        int ageGateState = AdManager.getAgeGateState();
        if (ageGateState == 2) {
            disable();
            return;
        }
        if (this.mInterstitial.adManagerCallback.getAdManager().isAgeGateOptIn() && ageGateState != 1) {
            disable();
            return;
        }
        this.mInterstitial.adManagerCallback.getAdManager();
        if (AdManager.isAdTrackingDisabled()) {
            disable();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void init() {
        super.init();
        if (getId() == null) {
            throw new MissingAdProviderIdException(this);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void fetchAd() {
        new Thread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.interstitials.FacebookInterstitial.1
            @Override // java.lang.Runnable
            public void run() {
                FacebookInterstitial.this.mInterstitial.adManagerCallback.getAdManager();
                final O7AdInfo o7AdInfo = AdManager.getAdInfo(FacebookInterstitial.this.mInterstitial.adManagerCallback.getActivity());
                FacebookInterstitial.this.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.interstitials.FacebookInterstitial.1.1
                    public static void safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(String p0) {
                        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
                        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
                            AdSettings.addTestDevice(p0);
                            startTimeStats.stopMeasure("Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
                        }
                    }

                    public static InterstitialAd safedk_InterstitialAd_init_c72411aa7f59fb05d5e02dfcd0632838(Context p0, String p1) {
                        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
                        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
                        InterstitialAd interstitialAd = new InterstitialAd(p0, p1);
                        startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
                        return interstitialAd;
                    }

                    public static void safedk_InterstitialAd_loadAd_c6002c9752e133b6ce17d34a6299c022(InterstitialAd p0) {
                        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->loadAd()V");
                        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->loadAd()V");
                            p0.loadAd();
                            startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->loadAd()V");
                        }
                    }

                    public static void safedk_InterstitialAd_setAdListener_de5f02abf666c49413c5151de6d24bf3(InterstitialAd p0, InterstitialAdListener p1) {
                        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->setAdListener(Lcom/facebook/ads/InterstitialAdListener;)V");
                        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->setAdListener(Lcom/facebook/ads/InterstitialAdListener;)V");
                            p0.setAdListener(p1);
                            startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->setAdListener(Lcom/facebook/ads/InterstitialAdListener;)V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String id;
                        FacebookInterstitial.this.mInterstitial.adManagerCallback.getAdManager();
                        if (AdManager.isAdTrackingDisabled() || o7AdInfo.isLAT) {
                            Logger.debug(FacebookInterstitial.TAG, "can't use FB");
                            FacebookInterstitial.this.adFailed(3);
                            return;
                        }
                        Activity main = FacebookInterstitial.this.mInterstitial.adManagerCallback.getActivity();
                        if (FacebookInterstitial.this.mInterstitial.adManagerCallback.getAdManager().runAdsInTestMode() && (id = FBAdProvider.getTestID(main)) != null) {
                            safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(id);
                        }
                        FacebookInterstitial.this.interstitial = safedk_InterstitialAd_init_c72411aa7f59fb05d5e02dfcd0632838(main, FacebookInterstitial.this.getId());
                        safedk_InterstitialAd_setAdListener_de5f02abf666c49413c5151de6d24bf3(FacebookInterstitial.this.interstitial, FacebookInterstitial.this);
                        safedk_InterstitialAd_loadAd_c6002c9752e133b6ce17d34a6299c022(FacebookInterstitial.this.interstitial);
                    }
                });
            }
        }).start();
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean showAd() {
        Logger.debug(TAG, "showAd()");
        if (!this.wasAdLoaded) {
            Logger.debug(TAG, "%s showAd() adWasNotLoaded. Returning", (Object) TAG);
            return false;
        }
        if (!safedk_InterstitialAd_isAdLoaded_24ef202ba0967b679eb4eeb3895f7aa2(this.interstitial)) {
            Logger.error(TAG, "showAd: %s SDK says we have no ad to show", (Object) TAG);
            return false;
        }
        int i = this.adShown;
        this.adShown = i + 1;
        if (i > 0) {
            Logger.debug(TAG, "%s showAd() adShown count is bigger than 0 returning: %s", TAG, Integer.valueOf(this.adShown - 1));
            return false;
        }
        getAdManager().checkIfInterstitialWillBeShown(getName());
        safedk_InterstitialAd_show_4a689bad40955c1fec355a0c2497bab0(this.interstitial);
        this.mInterstitial.adManagerCallback.logEvent("FullPageAdShown", "adProvider", "facebook");
        return true;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean haveAd() {
        if (this.adShown > 0) {
            return false;
        }
        return this.wasAdLoaded;
    }

    @Override // com.facebook.ads.AdListener
    public void onError(Ad ad, AdError error) {
        Logger.debug(TAG, "onError = %s", (Object) safedk_AdError_getErrorMessage_6460d6ca22316b5c88800abfef55cfb6(error));
        adFailed(error == safedk_getSField_AdError_NO_FILL_7a1d844cb246829c83bf23d2ca84f635() ? 1 : 3);
    }

    @Override // com.facebook.ads.AdListener
    public void onAdLoaded(Ad ad) {
        Logger.debug(TAG, "onAdLoaded");
        adLoaded();
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public void onInterstitialDisplayed(Ad ad) {
        Logger.debug(TAG, "onInterstitialDisplayed");
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public void onInterstitialDismissed(Ad ad) {
        Logger.debug(TAG, "onInterstitialDismissed");
        safedk_InterstitialAd_destroy_181050a3c4a1c285b104d4919c82d8f7(this.interstitial);
        logClosedEvent();
    }

    @Override // com.facebook.ads.AdListener
    public void onAdClicked(Ad ad) {
        Logger.debug(TAG, "onAdClicked");
        logClickedEvent();
    }

    @Override // com.facebook.ads.AdListener
    public void onLoggingImpression(Ad ad) {
        Logger.debug(TAG, "onLoggingImpression");
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void invalidate() {
        this.mInterstitial.resetShownFlag();
    }

    public String getId() {
        return getGridParams().placement;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement = AdParams.FBAds.interstitialID;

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
