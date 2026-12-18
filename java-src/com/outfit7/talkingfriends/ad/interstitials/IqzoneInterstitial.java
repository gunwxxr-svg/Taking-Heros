package com.outfit7.talkingfriends.ad.interstitials;

import android.app.Activity;
import android.content.Context;
import com.my.target.m;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.p002iqzone.android.AdEventsListener;
import com.p002iqzone.android.IQzoneInterstitialAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes2.dex */
public class IqzoneInterstitial extends BaseInterstitial.BaseAd<GridParams> implements AdEventsListener {
    private static final String TAG = Logger.createTag(IqzoneInterstitial.class, "IqzoneInterstitial");
    private static IQzoneInterstitialAdManager mIqzoneInterstitial;
    private static AdEventsListener mIqzoneListener;
    private final Interstitial mInterstitial;

    public static IQzoneInterstitialAdManager safedk_IQzoneInterstitialAdManager_init_058ff77b42e2bfeae5b43aa6b9a5f837(Context p0, String p1, AdEventsListener p2) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;)V");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;)V");
        IQzoneInterstitialAdManager iQzoneInterstitialAdManager = new IQzoneInterstitialAdManager(p0, p1, p2);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/iqzone/android/AdEventsListener;)V");
        return iQzoneInterstitialAdManager;
    }

    public static void safedk_IQzoneInterstitialAdManager_loadInterstitial_ab7db4ea867fb0538a6d8318bad57bd8(IQzoneInterstitialAdManager p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->loadInterstitial()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->loadInterstitial()V");
            p0.loadInterstitial();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->loadInterstitial()V");
        }
    }

    public static void safedk_IQzoneInterstitialAdManager_onAttached_a8b6e41a6fd2014d6c6bf483c007512a(IQzoneInterstitialAdManager p0, Activity p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
            p0.onAttached(p1);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->onAttached(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_IQzoneInterstitialAdManager_onDetached_6213161f2262f7e98b60a312180fd65a(IQzoneInterstitialAdManager p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->onDetached()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->onDetached()V");
            p0.onDetached();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->onDetached()V");
        }
    }

    public static void safedk_IQzoneInterstitialAdManager_showInterstitial_8340fd4eae2e66385e06f6138c9c984f(IQzoneInterstitialAdManager p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneInterstitialAdManager;->showInterstitial()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAdManager;->showInterstitial()V");
            p0.showInterstitial();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAdManager;->showInterstitial()V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IqzoneInterstitial(Interstitial interstitial) {
        super();
        interstitial.getClass();
        this.mInterstitial = interstitial;
        mIqzoneListener = this;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public synchronized void init() {
        if (getId(false) == null) {
            throw new MissingAdProviderIdException(this);
        }
        if (mIqzoneInterstitial == null) {
            super.init();
            Logger.debug(TAG, m.at);
            mIqzoneInterstitial = safedk_IQzoneInterstitialAdManager_init_058ff77b42e2bfeae5b43aa6b9a5f837(getActivity().getApplicationContext(), getId(this.mInterstitial.isTestMode()), new AdEventsListener() { // from class: com.outfit7.talkingfriends.ad.interstitials.IqzoneInterstitial.1
                public static void safedk_AdEventsListener_adDismissed_e0390de31ba2e671838f721e48dae3b6(AdEventsListener p0) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/AdEventsListener;->adDismissed()V");
                    if (DexBridge.isSDKEnabled("com.IQzone")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/AdEventsListener;->adDismissed()V");
                        p0.adDismissed();
                        startTimeStats.stopMeasure("Lcom/iqzone/android/AdEventsListener;->adDismissed()V");
                    }
                }

                public static void safedk_AdEventsListener_adFailedToLoad_966aa730631323d2981d5d5e10820258(AdEventsListener p0) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/AdEventsListener;->adFailedToLoad()V");
                    if (DexBridge.isSDKEnabled("com.IQzone")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/AdEventsListener;->adFailedToLoad()V");
                        p0.adFailedToLoad();
                        startTimeStats.stopMeasure("Lcom/iqzone/android/AdEventsListener;->adFailedToLoad()V");
                    }
                }

                public static void safedk_AdEventsListener_adImpression_e3e1b65fb3f9ff35bda26d47a70d02ed(AdEventsListener p0) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/AdEventsListener;->adImpression()V");
                    if (DexBridge.isSDKEnabled("com.IQzone")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/AdEventsListener;->adImpression()V");
                        p0.adImpression();
                        startTimeStats.stopMeasure("Lcom/iqzone/android/AdEventsListener;->adImpression()V");
                    }
                }

                public static void safedk_AdEventsListener_adLoaded_95273895ac896aa32c6cc51c3ea185f2(AdEventsListener p0) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/AdEventsListener;->adLoaded()V");
                    if (DexBridge.isSDKEnabled("com.IQzone")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/AdEventsListener;->adLoaded()V");
                        p0.adLoaded();
                        startTimeStats.stopMeasure("Lcom/iqzone/android/AdEventsListener;->adLoaded()V");
                    }
                }

                public static void safedk_AdEventsListener_videoCompleted_473ccc2bf6e04bd1c1434d11441b2a0a(AdEventsListener p0, boolean p1) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/AdEventsListener;->videoCompleted(Z)V");
                    if (DexBridge.isSDKEnabled("com.IQzone")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/AdEventsListener;->videoCompleted(Z)V");
                        p0.videoCompleted(p1);
                        startTimeStats.stopMeasure("Lcom/iqzone/android/AdEventsListener;->videoCompleted(Z)V");
                    }
                }

                public static void safedk_AdEventsListener_videoStarted_d029d5326604af59735e6a7fcaeba956(AdEventsListener p0) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/AdEventsListener;->videoStarted()V");
                    if (DexBridge.isSDKEnabled("com.IQzone")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/AdEventsListener;->videoStarted()V");
                        p0.videoStarted();
                        startTimeStats.stopMeasure("Lcom/iqzone/android/AdEventsListener;->videoStarted()V");
                    }
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void adLoaded() {
                    safedk_AdEventsListener_adLoaded_95273895ac896aa32c6cc51c3ea185f2(IqzoneInterstitial.mIqzoneListener);
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void adImpression() {
                    safedk_AdEventsListener_adImpression_e3e1b65fb3f9ff35bda26d47a70d02ed(IqzoneInterstitial.mIqzoneListener);
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void adFailedToLoad() {
                    safedk_AdEventsListener_adFailedToLoad_966aa730631323d2981d5d5e10820258(IqzoneInterstitial.mIqzoneListener);
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void videoStarted() {
                    safedk_AdEventsListener_videoStarted_d029d5326604af59735e6a7fcaeba956(IqzoneInterstitial.mIqzoneListener);
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void videoCompleted(boolean completed) {
                    safedk_AdEventsListener_videoCompleted_473ccc2bf6e04bd1c1434d11441b2a0a(IqzoneInterstitial.mIqzoneListener, completed);
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void adDismissed() {
                    safedk_AdEventsListener_adDismissed_e0390de31ba2e671838f721e48dae3b6(IqzoneInterstitial.mIqzoneListener);
                }
            });
            safedk_IQzoneInterstitialAdManager_onAttached_a8b6e41a6fd2014d6c6bf483c007512a(mIqzoneInterstitial, getActivity());
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void onResume() {
        Logger.debug(TAG, "onResume");
        super.onResume();
        if (mIqzoneInterstitial != null) {
            safedk_IQzoneInterstitialAdManager_onAttached_a8b6e41a6fd2014d6c6bf483c007512a(mIqzoneInterstitial, getActivity());
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void onPause() {
        Logger.debug(TAG, "onPause");
        super.onPause();
        if (mIqzoneInterstitial != null) {
            safedk_IQzoneInterstitialAdManager_onDetached_6213161f2262f7e98b60a312180fd65a(mIqzoneInterstitial);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void fetchAd() {
        Logger.debug(TAG, "fetchAd");
        safedk_IQzoneInterstitialAdManager_loadInterstitial_ab7db4ea867fb0538a6d8318bad57bd8(mIqzoneInterstitial);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean showAd() {
        Logger.debug(TAG, "showAd()");
        if (!this.mInterstitial.haveAd()) {
            Logger.error(TAG, "showAd: %s SDK says we have no ad to show", (Object) TAG);
            return false;
        }
        int i = this.adShown;
        this.adShown = i + 1;
        if (i > 0) {
            Logger.error(TAG, "showAd: adShown variable is bigger than 0, Returning false. ShowAd Value: %s", (Object) Integer.valueOf(this.adShown - 1));
            return false;
        }
        getAdManager().checkIfInterstitialWillBeShown(getName());
        safedk_IQzoneInterstitialAdManager_showInterstitial_8340fd4eae2e66385e06f6138c9c984f(mIqzoneInterstitial);
        this.mInterstitial.getAdManagerCallback().logEvent("FullPageAdShown", "adProvider", BaseAdManager.AD_PROVIDER_IQZONE);
        return true;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public BaseInterstitial.Ads newInstance() {
        return new IqzoneInterstitial(this.mInterstitial).copyGridParams(this);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean haveAd() {
        return this.wasAdLoaded;
    }

    private String getId(boolean isTestMode) {
        if (isTestMode) {
            String interstitialId = AdParams.IQzone.testInterstitialID;
            return interstitialId;
        }
        String interstitialId2 = getGridParams().placement;
        return interstitialId2;
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adImpression() {
        Logger.debug(TAG, "adImpression");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adFailedToLoad() {
        Logger.debug(TAG, "adFailedToLoad");
        adFailed(1);
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoStarted() {
        Logger.debug(TAG, "videoStarted");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoCompleted(boolean success) {
        Logger.debug(TAG, "videoCompleted() success: %s", (Object) Boolean.valueOf(success));
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    public void adLoaded() {
        Logger.debug(TAG, "adLoaded, ");
        super.adLoaded();
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adDismissed() {
        Logger.debug(TAG, "adDismissed");
        logClosedEvent();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement = AdParams.IQzone.interstitialID;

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
