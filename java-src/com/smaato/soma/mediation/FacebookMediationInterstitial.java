package com.smaato.soma.mediation;

import android.content.Context;
import com.facebook.FacebookSdk;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FacebookMediationInterstitial extends MediationEventInterstitial {
    private static String TAG;
    InterstitialAdListener interstitialAdListener = new InterstitialAdListener() { // from class: com.smaato.soma.mediation.FacebookMediationInterstitial.1
        public static AdError safedk_getSField_AdError_NO_FILL_7a1d844cb246829c83bf23d2ca84f635() {
            Logger.d("FacebookAudienceNetwork|SafeDK: SField> Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
            AdError adError = AdError.NO_FILL;
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
            return adError;
        }

        @Override // com.facebook.ads.AdListener
        public void onAdLoaded(Ad ad) {
            try {
                FacebookMediationInterstitial.this.cancelTimeout();
                Debugger.showLog(new LogMessage(FacebookMediationInterstitial.TAG, "Facebook interstitial ad loaded successfully.", 1, DebugCategory.DEBUG));
                if (FacebookMediationInterstitial.this.mMediationEventInterstitialListener != null) {
                    FacebookMediationInterstitial.this.mMediationEventInterstitialListener.onInterstitialLoaded();
                }
            } catch (Exception e) {
                FacebookMediationInterstitial.this.notifyMediationException();
            } catch (NoClassDefFoundError e2) {
                FacebookMediationInterstitial.this.notifyMediationConfigIssues();
            }
        }

        @Override // com.facebook.ads.AdListener
        public void onError(Ad ad, AdError error) {
            Debugger.showLog(new LogMessage(FacebookMediationInterstitial.TAG, "Facebook interstitial ad failed to load.", 1, DebugCategory.DEBUG));
            if (error == safedk_getSField_AdError_NO_FILL_7a1d844cb246829c83bf23d2ca84f635()) {
                FacebookMediationInterstitial.this.mMediationEventInterstitialListener.onInterstitialFailed(ErrorCode.NETWORK_NO_FILL);
            } else {
                FacebookMediationInterstitial.this.mMediationEventInterstitialListener.onInterstitialFailed(ErrorCode.UNSPECIFIED);
            }
        }

        @Override // com.facebook.ads.InterstitialAdListener
        public void onInterstitialDisplayed(Ad ad) {
            Debugger.showLog(new LogMessage(FacebookMediationInterstitial.TAG, "Showing Facebook interstitial ad.", 1, DebugCategory.DEBUG));
            FacebookMediationInterstitial.this.mMediationEventInterstitialListener.onInterstitialShown();
        }

        @Override // com.facebook.ads.AdListener
        public void onAdClicked(Ad ad) {
            Debugger.showLog(new LogMessage(FacebookMediationInterstitial.TAG, "Facebook interstitial ad clicked.", 1, DebugCategory.DEBUG));
            FacebookMediationInterstitial.this.mMediationEventInterstitialListener.onInterstitialClicked();
        }

        @Override // com.facebook.ads.AdListener
        public void onLoggingImpression(Ad ad) {
        }

        @Override // com.facebook.ads.InterstitialAdListener
        public void onInterstitialDismissed(Ad ad) {
            Debugger.showLog(new LogMessage(FacebookMediationInterstitial.TAG, "Facebook interstitial ad dismissed", 1, DebugCategory.DEBUG));
            FacebookMediationInterstitial.this.mMediationEventInterstitialListener.onInterstitialDismissed();
        }
    };
    private InterstitialAd mFacebookInterstitial;
    private MediationEventInterstitial.MediationEventInterstitialListener mMediationEventInterstitialListener;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/mediation/FacebookMediationInterstitial;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/mediation/FacebookMediationInterstitial;-><clinit>()V");
            safedk_FacebookMediationInterstitial_clinit_e27225383d2736444700c65d5ff7c590();
            startTimeStats.stopMeasure("Lcom/smaato/soma/mediation/FacebookMediationInterstitial;-><clinit>()V");
        }
    }

    public static void safedk_InterstitialAd_destroy_181050a3c4a1c285b104d4919c82d8f7(InterstitialAd p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->destroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->destroy()V");
            p0.destroy();
            startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->destroy()V");
        }
    }

    public static boolean safedk_InterstitialAd_isAdLoaded_24ef202ba0967b679eb4eeb3895f7aa2(InterstitialAd p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->isAdLoaded()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->isAdLoaded()Z");
        boolean zIsAdLoaded = p0.isAdLoaded();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->isAdLoaded()Z");
        return zIsAdLoaded;
    }

    public static void safedk_InterstitialAd_loadAd_c6002c9752e133b6ce17d34a6299c022(InterstitialAd p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->loadAd()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->loadAd()V");
            p0.loadAd();
            startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->loadAd()V");
        }
    }

    public static void safedk_InterstitialAd_setAdListener_de5f02abf666c49413c5151de6d24bf3(InterstitialAd p0, InterstitialAdListener p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->setAdListener(Lcom/facebook/ads/InterstitialAdListener;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->setAdListener(Lcom/facebook/ads/InterstitialAdListener;)V");
            p0.setAdListener(p1);
            startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->setAdListener(Lcom/facebook/ads/InterstitialAdListener;)V");
        }
    }

    public static boolean safedk_InterstitialAd_show_4a689bad40955c1fec355a0c2497bab0(InterstitialAd p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/InterstitialAd;->show()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InterstitialAd;->show()Z");
        boolean zShow = p0.show();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAd;->show()Z");
        return zShow;
    }

    static void safedk_FacebookMediationInterstitial_clinit_e27225383d2736444700c65d5ff7c590() {
        TAG = "FacebookMediationInterstitial";
    }

    @Override // com.smaato.soma.mediation.MediationEventInterstitial
    public void loadMediationInterstitial(Context context, MediationEventInterstitial.MediationEventInterstitialListener mediationEventInterstitialListener, Map<String, String> localExtras, MediationNetworkInfo mediationNetworkInfo) {
        this.mMediationEventInterstitialListener = mediationEventInterstitialListener;
        if (!mediationInputsAreValid(mediationNetworkInfo)) {
            this.mMediationEventInterstitialListener.onInterstitialFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
            return;
        }
        if (mediationNetworkInfo.getAppid() != null && !FacebookSdk.isInitialized()) {
            FacebookSdk.setApplicationId(mediationNetworkInfo.getAppid());
        }
        this.mFacebookInterstitial = MediationFactory.getInstance().createFacebookInterstitial(context, mediationNetworkInfo.getAdunitid());
        safedk_InterstitialAd_setAdListener_de5f02abf666c49413c5151de6d24bf3(this.mFacebookInterstitial, this.interstitialAdListener);
        safedk_InterstitialAd_loadAd_c6002c9752e133b6ce17d34a6299c022(this.mFacebookInterstitial);
    }

    @Override // com.smaato.soma.mediation.MediationEventInterstitial
    public void showInterstitial() {
        if (this.mFacebookInterstitial != null && safedk_InterstitialAd_isAdLoaded_24ef202ba0967b679eb4eeb3895f7aa2(this.mFacebookInterstitial)) {
            safedk_InterstitialAd_show_4a689bad40955c1fec355a0c2497bab0(this.mFacebookInterstitial);
        } else {
            Debugger.showLog(new LogMessage(TAG, "Tried to show a Facebook interstitial ad before it finished loading. Please try again.", 1, DebugCategory.DEBUG));
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventInterstitial
    public void onInvalidate() {
        try {
            if (this.mFacebookInterstitial != null) {
                safedk_InterstitialAd_setAdListener_de5f02abf666c49413c5151de6d24bf3(this.mFacebookInterstitial, null);
                safedk_InterstitialAd_destroy_181050a3c4a1c285b104d4919c82d8f7(this.mFacebookInterstitial);
                this.mFacebookInterstitial = null;
            }
        } catch (Exception e) {
            notifyMediationException();
        } catch (NoClassDefFoundError e2) {
            notifyMediationConfigIssues();
        }
    }

    @Deprecated
    InterstitialAd getInterstitialAd() {
        return this.mFacebookInterstitial;
    }

    private boolean mediationInputsAreValid(MediationNetworkInfo mediationNetworkInfo) {
        if (mediationNetworkInfo == null) {
            return false;
        }
        try {
            return (mediationNetworkInfo.getAdunitid() == null || mediationNetworkInfo.getAdunitid().isEmpty()) ? false : true;
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationConfigIssues() {
        Debugger.showLog(new LogMessage(TAG, "NoClassDefFoundError happened with Google Mediation. Check configurations for " + TAG, 1, DebugCategory.ERROR));
        this.mMediationEventInterstitialListener.onInterstitialFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        onInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationException() {
        Debugger.showLog(new LogMessage(TAG, "Exception happened with Mediation inputs. Check in " + TAG, 1, DebugCategory.ERROR));
        this.mMediationEventInterstitialListener.onInterstitialFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
        onInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTimeout() {
        Debugger.showLog(new LogMessage(TAG, " cancelTimeout called in" + TAG, 1, DebugCategory.DEBUG));
    }
}
