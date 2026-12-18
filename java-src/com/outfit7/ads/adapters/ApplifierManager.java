package com.outfit7.ads.adapters;

import android.app.Activity;
import com.outfit7.ads.interfaces.Adapter;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.ad.AdParams;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.UnityAds;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class ApplifierManager {
    private static final ApplifierManager INSTANCE = new ApplifierManager();
    private static final String TAG = Logger.createTag(ApplifierManager.class);
    private static IUnityAdsListener interstitialListener = new IUnityAdsListener() { // from class: com.outfit7.ads.adapters.ApplifierManager.2
        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsReady(String s) {
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsStart(String s) {
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsFinish(String s, UnityAds.FinishState finishState) {
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsError(UnityAds.UnityAdsError unityAdsError, String s) {
        }
    };
    private static IUnityAdsListener clipListener = new IUnityAdsListener() { // from class: com.outfit7.ads.adapters.ApplifierManager.3
        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsReady(String s) {
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsStart(String s) {
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsFinish(String s, UnityAds.FinishState finishState) {
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsError(UnityAds.UnityAdsError unityAdsError, String s) {
        }
    };
    private final Map<String, String> mNonRewardedPlacementsMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    private final Map<String, String> mRewardedPlacementsMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    private final IUnityAdsListener applifierListener = new IUnityAdsListener() { // from class: com.outfit7.ads.adapters.ApplifierManager.1
        public static void safedk_IUnityAdsListener_onUnityAdsFinish_60a69dbf37bf099ea429c646560a28da(IUnityAdsListener p0, String p1, UnityAds.FinishState p2) {
            com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsFinish(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$FinishState;)V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsFinish(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$FinishState;)V");
                p0.onUnityAdsFinish(p1, p2);
                startTimeStats.stopMeasure("Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsFinish(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$FinishState;)V");
            }
        }

        public static void safedk_IUnityAdsListener_onUnityAdsReady_1c6f6a659bb7d0e085a6dad33a552c17(IUnityAdsListener p0, String p1) {
            com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsReady(Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsReady(Ljava/lang/String;)V");
                p0.onUnityAdsReady(p1);
                startTimeStats.stopMeasure("Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsReady(Ljava/lang/String;)V");
            }
        }

        public static void safedk_IUnityAdsListener_onUnityAdsStart_1b1af874c0ae3de541b982753ab0f2a9(IUnityAdsListener p0, String p1) {
            com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsStart(Ljava/lang/String;)V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsStart(Ljava/lang/String;)V");
                p0.onUnityAdsStart(p1);
                startTimeStats.stopMeasure("Lcom/unity3d/ads/IUnityAdsListener;->onUnityAdsStart(Ljava/lang/String;)V");
            }
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsReady(String placementId) {
            if (isRewardedVideo(placementId)) {
                safedk_IUnityAdsListener_onUnityAdsReady_1c6f6a659bb7d0e085a6dad33a552c17(ApplifierManager.clipListener, placementId);
            } else {
                safedk_IUnityAdsListener_onUnityAdsReady_1c6f6a659bb7d0e085a6dad33a552c17(ApplifierManager.interstitialListener, placementId);
            }
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsStart(String placementId) {
            if (isRewardedVideo(placementId)) {
                safedk_IUnityAdsListener_onUnityAdsStart_1b1af874c0ae3de541b982753ab0f2a9(ApplifierManager.clipListener, placementId);
            } else {
                safedk_IUnityAdsListener_onUnityAdsStart_1b1af874c0ae3de541b982753ab0f2a9(ApplifierManager.interstitialListener, placementId);
            }
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsFinish(String placementId, UnityAds.FinishState result) {
            if (isRewardedVideo(placementId)) {
                safedk_IUnityAdsListener_onUnityAdsFinish_60a69dbf37bf099ea429c646560a28da(ApplifierManager.clipListener, placementId, result);
            } else {
                safedk_IUnityAdsListener_onUnityAdsFinish_60a69dbf37bf099ea429c646560a28da(ApplifierManager.interstitialListener, placementId, result);
            }
        }

        @Override // com.unity3d.ads.IUnityAdsListener
        public void onUnityAdsError(UnityAds.UnityAdsError error, String message) {
            Logger.error(ApplifierManager.TAG, "Error: %s msg: %s", error, message);
        }

        public boolean isRewardedVideo(String placementId) {
            boolean isRewardedVideo = ApplifierManager.this.mRewardedPlacementsMap.containsValue(placementId);
            return isRewardedVideo;
        }
    };

    public static void safedk_UnityAds_initialize_3cc31545bd7ba20d3055741946c108e1(Activity p0, String p1, IUnityAdsListener p2, boolean p3) {
        com.safedk.android.utils.Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->initialize(Landroid/app/Activity;Ljava/lang/String;Lcom/unity3d/ads/IUnityAdsListener;Z)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->initialize(Landroid/app/Activity;Ljava/lang/String;Lcom/unity3d/ads/IUnityAdsListener;Z)V");
            UnityAds.initialize(p0, p1, p2, p3);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->initialize(Landroid/app/Activity;Ljava/lang/String;Lcom/unity3d/ads/IUnityAdsListener;Z)V");
        }
    }

    static synchronized ApplifierManager getInstance() {
        return INSTANCE;
    }

    private ApplifierManager() {
        this.mNonRewardedPlacementsMap.put("applifier", AdParams.Applifier.interstitialZoneId);
        this.mNonRewardedPlacementsMap.put("applifier-2nd", "defaultVideoAndPictureZone2nd");
        this.mNonRewardedPlacementsMap.put("applifier-3rd", "defaultVideoAndPictureZone3rd");
        this.mRewardedPlacementsMap.put("ApplifierClips", AdParams.Applifier.rewardedVideoZoneId);
        this.mRewardedPlacementsMap.put("ApplifierClips-2nd", "rewardedVideoZone2nd");
        this.mRewardedPlacementsMap.put("ApplifierClips-3rd", "rewardedVideoZone3rd");
    }

    void init(Adapter adapter, String appId, Activity activity) {
        safedk_UnityAds_initialize_3cc31545bd7ba20d3055741946c108e1(activity, appId, this.applifierListener, adapter.isTestMode());
    }

    synchronized void setNonRewardedListener(IUnityAdsListener interstitialListener2) {
        interstitialListener = interstitialListener2;
    }

    synchronized void setRewardedListener(IUnityAdsListener clipListener2) {
        clipListener = clipListener2;
    }

    String getRewardedPlacement(Adapter adapter) {
        return this.mRewardedPlacementsMap.get(adapter.getName());
    }

    String getNonRewardedPlacement(Adapter adapter) {
        return this.mNonRewardedPlacementsMap.get(adapter.getName());
    }
}
