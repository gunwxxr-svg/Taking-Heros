package com.outfit7.talkingfriends.ad.interstitials;

import android.app.Activity;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ApplifierManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: loaded from: classes4.dex */
public class ApplifierInterstitials extends BaseInterstitial.BaseAd<GridParams> implements IUnityAdsListener {
    private static final String PLACEMENT_ID = "defaultVideoAndPictureZone";
    private static final String TAG = Logger.createTag(ApplifierInterstitials.class, "ApplifierInterstitial");
    private Interstitial mInterstitial;

    public static UnityAds.PlacementState safedk_UnityAds_getPlacementState_869e1770d58ad6015661012b679716e5(String p0) {
        com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->getPlacementState(Ljava/lang/String;)Lcom/unity3d/ads/UnityAds$PlacementState;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (UnityAds.PlacementState) DexBridge.generateEmptyObject("Lcom/unity3d/ads/UnityAds$PlacementState;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->getPlacementState(Ljava/lang/String;)Lcom/unity3d/ads/UnityAds$PlacementState;");
        UnityAds.PlacementState placementState = UnityAds.getPlacementState(p0);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->getPlacementState(Ljava/lang/String;)Lcom/unity3d/ads/UnityAds$PlacementState;");
        return placementState;
    }

    public static boolean safedk_UnityAds_isReady_8956e29ab222ee6ce4f3a613e6fd38b0(String p0) {
        com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->isReady(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->isReady(Ljava/lang/String;)Z");
        boolean zIsReady = UnityAds.isReady(p0);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->isReady(Ljava/lang/String;)Z");
        return zIsReady;
    }

    public static void safedk_UnityAds_show_13f5edb28dab3ca6b5773f1c52dbc9c4(Activity p0, String p1) {
        com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->show(Landroid/app/Activity;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->show(Landroid/app/Activity;Ljava/lang/String;)V");
            UnityAds.show(p0, p1);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->show(Landroid/app/Activity;Ljava/lang/String;)V");
        }
    }

    public static UnityAds.PlacementState safedk_getSField_UnityAds$PlacementState_DISABLED_2e8b5cee3b6fe47c847911c240b113f3() {
        com.safedk.android.utils.Logger.d("UnityAds|SafeDK: SField> Lcom/unity3d/ads/UnityAds$PlacementState;->DISABLED:Lcom/unity3d/ads/UnityAds$PlacementState;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (UnityAds.PlacementState) DexBridge.generateEmptyObject("Lcom/unity3d/ads/UnityAds$PlacementState;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$PlacementState;->DISABLED:Lcom/unity3d/ads/UnityAds$PlacementState;");
        UnityAds.PlacementState placementState = UnityAds.PlacementState.DISABLED;
        startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$PlacementState;->DISABLED:Lcom/unity3d/ads/UnityAds$PlacementState;");
        return placementState;
    }

    public static UnityAds.PlacementState safedk_getSField_UnityAds$PlacementState_NO_FILL_524d844797879778f6cde447b53b14b8() {
        com.safedk.android.utils.Logger.d("UnityAds|SafeDK: SField> Lcom/unity3d/ads/UnityAds$PlacementState;->NO_FILL:Lcom/unity3d/ads/UnityAds$PlacementState;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (UnityAds.PlacementState) DexBridge.generateEmptyObject("Lcom/unity3d/ads/UnityAds$PlacementState;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$PlacementState;->NO_FILL:Lcom/unity3d/ads/UnityAds$PlacementState;");
        UnityAds.PlacementState placementState = UnityAds.PlacementState.NO_FILL;
        startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$PlacementState;->NO_FILL:Lcom/unity3d/ads/UnityAds$PlacementState;");
        return placementState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplifierInterstitials(Interstitial interstitial) {
        super();
        interstitial.getClass();
        this.mInterstitial = interstitial;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public synchronized void init() {
        super.init();
        Logger.debug(TAG, "init()");
        ApplifierManager.setInterstitialListener(this);
        String id = getGridParams().appId;
        if (id == null) {
            throw new MissingAdProviderIdException(this);
        }
        ApplifierManager.init(this.mInterstitial.getAdManagerCallback(), getGridParams().appId);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public BaseInterstitial.Ads newInstance() {
        return new ApplifierInterstitials(this.mInterstitial).copyGridParams(this);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.outfit7.talkingfriends.ad.interstitials.ApplifierInterstitials$1] */
    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public synchronized void fetchAd() {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "fetchAd() placement status: %s", (Object) safedk_UnityAds_getPlacementState_869e1770d58ad6015661012b679716e5("defaultVideoAndPictureZone"));
        }
        ApplifierManager.setInterstitialListener(this);
        if (safedk_getSField_UnityAds$PlacementState_NO_FILL_524d844797879778f6cde447b53b14b8() == safedk_UnityAds_getPlacementState_869e1770d58ad6015661012b679716e5("defaultVideoAndPictureZone")) {
            adFailed(1);
        } else if (safedk_getSField_UnityAds$PlacementState_DISABLED_2e8b5cee3b6fe47c847911c240b113f3() == safedk_UnityAds_getPlacementState_869e1770d58ad6015661012b679716e5("defaultVideoAndPictureZone")) {
            adFailed(3);
        } else {
            new Thread(TAG + "Thread") { // from class: com.outfit7.talkingfriends.ad.interstitials.ApplifierInterstitials.1
                public static boolean safedk_UnityAds_isReady_8956e29ab222ee6ce4f3a613e6fd38b0(String p0) {
                    com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->isReady(Ljava/lang/String;)Z");
                    if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->isReady(Ljava/lang/String;)Z");
                    boolean zIsReady = UnityAds.isReady(p0);
                    startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->isReady(Ljava/lang/String;)Z");
                    return zIsReady;
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    long applifierTimeoutMillis = ApplifierInterstitials.this.getTimeout() - 1000;
                    long startTime = System.currentTimeMillis();
                    if (Logger.isDebugEnabled()) {
                        Logger.debug(ApplifierInterstitials.TAG, "checking in loop if Applifier is ready for %s seconds. <<<", (Object) Long.valueOf(applifierTimeoutMillis / 1000));
                    }
                    while (!safedk_UnityAds_isReady_8956e29ab222ee6ce4f3a613e6fd38b0("defaultVideoAndPictureZone") && startTime + applifierTimeoutMillis > System.currentTimeMillis()) {
                        try {
                            Thread.sleep(500L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    if (Logger.isDebugEnabled()) {
                        Logger.debug(ApplifierInterstitials.TAG, "checking in loop if Applifier is ready for %s seconds. >>>", (Object) Long.valueOf(applifierTimeoutMillis / 1000));
                    }
                    if (safedk_UnityAds_isReady_8956e29ab222ee6ce4f3a613e6fd38b0("defaultVideoAndPictureZone")) {
                        ApplifierInterstitials.this.adLoaded();
                    } else {
                        ApplifierInterstitials.this.adFailed(1);
                    }
                }
            }.start();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean showAd() {
        Logger.debug(TAG, "showAd");
        if (!this.wasAdLoaded) {
            Logger.debug(TAG, "%s showAd() adWasNotLoaded. Returning", (Object) TAG);
            return false;
        }
        if (!safedk_UnityAds_isReady_8956e29ab222ee6ce4f3a613e6fd38b0("defaultVideoAndPictureZone")) {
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
        safedk_UnityAds_show_13f5edb28dab3ca6b5773f1c52dbc9c4(getActivity(), "defaultVideoAndPictureZone");
        this.mInterstitial.getAdManagerCallback().logEvent("FullPageAdShown", "adProvider", "applifier");
        return true;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean haveAd() {
        if (this.adShown > 0) {
            return false;
        }
        return this.wasAdLoaded;
    }

    @Override // com.unity3d.ads.IUnityAdsListener
    public void onUnityAdsReady(String placementId) {
        Logger.debug(TAG, "onUnityAdsReady");
    }

    @Override // com.unity3d.ads.IUnityAdsListener
    public void onUnityAdsStart(String placementId) {
        Logger.debug(TAG, "onUnityAdsStart");
    }

    @Override // com.unity3d.ads.IUnityAdsListener
    public void onUnityAdsFinish(String placementId, UnityAds.FinishState result) {
        Logger.debug(TAG, "onUnityAdsFinish: %s", (Object) result);
        logClosedEvent();
    }

    @Override // com.unity3d.ads.IUnityAdsListener
    public void onUnityAdsError(UnityAds.UnityAdsError error, String message) {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String appId = AdParams.Applifier.appID;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "appId=" + this.appId;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    public GridParams newGridParams() {
        return new GridParams();
    }
}
