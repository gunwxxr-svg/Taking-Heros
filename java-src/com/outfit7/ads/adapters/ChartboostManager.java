package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import com.outfit7.ads.interfaces.Adapter;
import com.outfit7.ads.utils.AgeGateInfo;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ChartboostManager {
    private final ChartboostDelegate chartboostListener = safedk_ChartboostManager$1_init_30fc99593045b85ef85c6e498549578b(this);
    private static final ChartboostManager INSTANCE = new ChartboostManager();
    private static boolean initialized = false;
    private static Map<ChartboostCall, ChartboostDelegate> adapterInterstitialCallbacks = new EnumMap(ChartboostCall.class);
    private static Map<ChartboostCall, ChartboostDelegate> adapterRewardedCallbacks = new EnumMap(ChartboostCall.class);

    /* JADX WARN: Type inference failed for: r2v1, types: [com.outfit7.ads.adapters.ChartboostManager$1] */
    public static AnonymousClass1 safedk_ChartboostManager$1_init_30fc99593045b85ef85c6e498549578b(ChartboostManager p0) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/outfit7/ads/adapters/ChartboostManager$1;-><init>(Lcom/outfit7/ads/adapters/ChartboostManager;)V");
        if (!DexBridge.isSDKEnabled(b.a)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.a, "Lcom/outfit7/ads/adapters/ChartboostManager$1;-><init>(Lcom/outfit7/ads/adapters/ChartboostManager;)V");
        ?? r2 = new ChartboostDelegate() { // from class: com.outfit7.ads.adapters.ChartboostManager.1
            public static void safedk_ChartboostDelegate_didCacheInterstitial_9a46f4be5f7be767b1a14fe0060a12b9(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didCacheInterstitial(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didCacheInterstitial(Ljava/lang/String;)V");
                    p1.didCacheInterstitial(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didCacheInterstitial(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didCacheRewardedVideo_fed762d5c1552d8d5938e0ee76a48246(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didCacheRewardedVideo(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didCacheRewardedVideo(Ljava/lang/String;)V");
                    p1.didCacheRewardedVideo(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didCacheRewardedVideo(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didClickInterstitial_e98fbb3d7dfa4ce6c2f9c2c1f9ff99c6(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didClickInterstitial(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didClickInterstitial(Ljava/lang/String;)V");
                    p1.didClickInterstitial(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didClickInterstitial(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didClickRewardedVideo_3b6f78ab989ce9438bbc56c4fdb6dc51(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didClickRewardedVideo(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didClickRewardedVideo(Ljava/lang/String;)V");
                    p1.didClickRewardedVideo(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didClickRewardedVideo(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didCloseInterstitial_1ca96cceb4e8799f5a411a4987ca9f0e(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didCloseInterstitial(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didCloseInterstitial(Ljava/lang/String;)V");
                    p1.didCloseInterstitial(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didCloseInterstitial(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didCloseRewardedVideo_084158b9cda3abe69947f5815ecb74d9(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didCloseRewardedVideo(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didCloseRewardedVideo(Ljava/lang/String;)V");
                    p1.didCloseRewardedVideo(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didCloseRewardedVideo(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didCompleteRewardedVideo_149d1c72ef044bf4571693e1e7c01e5c(ChartboostDelegate p1, String p2, int p3) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didCompleteRewardedVideo(Ljava/lang/String;I)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didCompleteRewardedVideo(Ljava/lang/String;I)V");
                    p1.didCompleteRewardedVideo(p2, p3);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didCompleteRewardedVideo(Ljava/lang/String;I)V");
                }
            }

            public static void safedk_ChartboostDelegate_didDismissInterstitial_10b28546080da9e1c8cb2722a1c8d980(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didDismissInterstitial(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didDismissInterstitial(Ljava/lang/String;)V");
                    p1.didDismissInterstitial(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didDismissInterstitial(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didDismissRewardedVideo_910db354670f45784322b767ad0aa969(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didDismissRewardedVideo(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didDismissRewardedVideo(Ljava/lang/String;)V");
                    p1.didDismissRewardedVideo(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didDismissRewardedVideo(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didDisplayInterstitial_3099b699367aec163fcea3746a295181(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didDisplayInterstitial(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didDisplayInterstitial(Ljava/lang/String;)V");
                    p1.didDisplayInterstitial(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didDisplayInterstitial(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didDisplayRewardedVideo_1715bde685bbf93bcb06f6f74567204b(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didDisplayRewardedVideo(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didDisplayRewardedVideo(Ljava/lang/String;)V");
                    p1.didDisplayRewardedVideo(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didDisplayRewardedVideo(Ljava/lang/String;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didFailToLoadInterstitial_2d5925e53c507380a7b0c8a39c6e4371(ChartboostDelegate p1, String p2, CBError.CBImpressionError p3) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didFailToLoadInterstitial(Ljava/lang/String;Lcom/chartboost/sdk/Model/CBError$CBImpressionError;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didFailToLoadInterstitial(Ljava/lang/String;Lcom/chartboost/sdk/Model/CBError$CBImpressionError;)V");
                    p1.didFailToLoadInterstitial(p2, p3);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didFailToLoadInterstitial(Ljava/lang/String;Lcom/chartboost/sdk/Model/CBError$CBImpressionError;)V");
                }
            }

            public static void safedk_ChartboostDelegate_didFailToLoadRewardedVideo_0aeff6a3ba6a2c825b585e111a9f450c(ChartboostDelegate p1, String p2, CBError.CBImpressionError p3) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->didFailToLoadRewardedVideo(Ljava/lang/String;Lcom/chartboost/sdk/Model/CBError$CBImpressionError;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->didFailToLoadRewardedVideo(Ljava/lang/String;Lcom/chartboost/sdk/Model/CBError$CBImpressionError;)V");
                    p1.didFailToLoadRewardedVideo(p2, p3);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->didFailToLoadRewardedVideo(Ljava/lang/String;Lcom/chartboost/sdk/Model/CBError$CBImpressionError;)V");
                }
            }

            public static boolean safedk_ChartboostDelegate_shouldDisplayInterstitial_003d36305dc2e1de5d615ac05c6daa38(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->shouldDisplayInterstitial(Ljava/lang/String;)Z");
                if (!DexBridge.isSDKEnabled(b.a)) {
                    return false;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->shouldDisplayInterstitial(Ljava/lang/String;)Z");
                boolean zShouldDisplayInterstitial = p1.shouldDisplayInterstitial(p2);
                startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->shouldDisplayInterstitial(Ljava/lang/String;)Z");
                return zShouldDisplayInterstitial;
            }

            public static boolean safedk_ChartboostDelegate_shouldDisplayMoreApps_14078774491b55478c1b4c625418c23a(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->shouldDisplayMoreApps(Ljava/lang/String;)Z");
                if (!DexBridge.isSDKEnabled(b.a)) {
                    return false;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->shouldDisplayMoreApps(Ljava/lang/String;)Z");
                boolean zShouldDisplayMoreApps = p1.shouldDisplayMoreApps(p2);
                startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->shouldDisplayMoreApps(Ljava/lang/String;)Z");
                return zShouldDisplayMoreApps;
            }

            public static boolean safedk_ChartboostDelegate_shouldDisplayRewardedVideo_6c7cbdb4b59daefb62e4c25951736a2f(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->shouldDisplayRewardedVideo(Ljava/lang/String;)Z");
                if (!DexBridge.isSDKEnabled(b.a)) {
                    return false;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->shouldDisplayRewardedVideo(Ljava/lang/String;)Z");
                boolean zShouldDisplayRewardedVideo = p1.shouldDisplayRewardedVideo(p2);
                startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->shouldDisplayRewardedVideo(Ljava/lang/String;)Z");
                return zShouldDisplayRewardedVideo;
            }

            public static boolean safedk_ChartboostDelegate_shouldRequestInterstitial_cf388f5b089ed2c76e7ef2243cb155ae(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->shouldRequestInterstitial(Ljava/lang/String;)Z");
                if (!DexBridge.isSDKEnabled(b.a)) {
                    return false;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->shouldRequestInterstitial(Ljava/lang/String;)Z");
                boolean zShouldRequestInterstitial = p1.shouldRequestInterstitial(p2);
                startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->shouldRequestInterstitial(Ljava/lang/String;)Z");
                return zShouldRequestInterstitial;
            }

            public static boolean safedk_ChartboostDelegate_shouldRequestMoreApps_5b054503a41fb98e5fafe8fe112ee568(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->shouldRequestMoreApps(Ljava/lang/String;)Z");
                if (!DexBridge.isSDKEnabled(b.a)) {
                    return false;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->shouldRequestMoreApps(Ljava/lang/String;)Z");
                boolean zShouldRequestMoreApps = p1.shouldRequestMoreApps(p2);
                startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->shouldRequestMoreApps(Ljava/lang/String;)Z");
                return zShouldRequestMoreApps;
            }

            public static void safedk_ChartboostDelegate_willDisplayVideo_74bcea2223358a478fd2ab027d873b4c(ChartboostDelegate p1, String p2) {
                Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/ChartboostDelegate;->willDisplayVideo(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(b.a)) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/ChartboostDelegate;->willDisplayVideo(Ljava/lang/String;)V");
                    p1.willDisplayVideo(p2);
                    startTimeStats2.stopMeasure("Lcom/chartboost/sdk/ChartboostDelegate;->willDisplayVideo(Ljava/lang/String;)V");
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didClickInterstitial(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didClickInterstitial_e98fbb3d7dfa4ce6c2f9c2c1f9ff99c6((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didClickInterstitial_e98fbb3d7dfa4ce6c2f9c2c1f9ff99c6((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public boolean shouldRequestInterstitial(String location) {
                return ChartboostCall.SECOND_CALL.getCbLocation().equals(location) ? safedk_ChartboostDelegate_shouldRequestInterstitial_cf388f5b089ed2c76e7ef2243cb155ae((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location) : safedk_ChartboostDelegate_shouldRequestInterstitial_cf388f5b089ed2c76e7ef2243cb155ae((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public boolean shouldDisplayInterstitial(String location) {
                return ChartboostCall.SECOND_CALL.getCbLocation().equals(location) ? safedk_ChartboostDelegate_shouldDisplayInterstitial_003d36305dc2e1de5d615ac05c6daa38((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location) : safedk_ChartboostDelegate_shouldDisplayInterstitial_003d36305dc2e1de5d615ac05c6daa38((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didDisplayInterstitial(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didDisplayInterstitial_3099b699367aec163fcea3746a295181((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didDisplayInterstitial_3099b699367aec163fcea3746a295181((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didDismissInterstitial(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didDismissInterstitial_10b28546080da9e1c8cb2722a1c8d980((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didDismissInterstitial_10b28546080da9e1c8cb2722a1c8d980((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCloseInterstitial(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didCloseInterstitial_1ca96cceb4e8799f5a411a4987ca9f0e((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didCloseInterstitial_1ca96cceb4e8799f5a411a4987ca9f0e((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didFailToLoadInterstitial(String location, CBError.CBImpressionError error) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didFailToLoadInterstitial_2d5925e53c507380a7b0c8a39c6e4371((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location, error);
                } else {
                    safedk_ChartboostDelegate_didFailToLoadInterstitial_2d5925e53c507380a7b0c8a39c6e4371((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location, error);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCacheInterstitial(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didCacheInterstitial_9a46f4be5f7be767b1a14fe0060a12b9((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didCacheInterstitial_9a46f4be5f7be767b1a14fe0060a12b9((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate
            public boolean shouldRequestMoreApps(String location) {
                return ChartboostCall.SECOND_CALL.getCbLocation().equals(location) ? safedk_ChartboostDelegate_shouldRequestMoreApps_5b054503a41fb98e5fafe8fe112ee568((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location) : safedk_ChartboostDelegate_shouldRequestMoreApps_5b054503a41fb98e5fafe8fe112ee568((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate
            public boolean shouldDisplayMoreApps(String location) {
                return ChartboostCall.SECOND_CALL.getCbLocation().equals(location) ? safedk_ChartboostDelegate_shouldDisplayMoreApps_14078774491b55478c1b4c625418c23a((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.SECOND_CALL), location) : safedk_ChartboostDelegate_shouldDisplayMoreApps_14078774491b55478c1b4c625418c23a((ChartboostDelegate) ChartboostManager.adapterInterstitialCallbacks.get(ChartboostCall.FIRST_CALL), location);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didFailToRecordClick(String paramString, CBError.CBClickError paramCBClickError) {
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public boolean shouldDisplayRewardedVideo(String location) {
                return ChartboostCall.SECOND_CALL.getCbLocation().equals(location) ? safedk_ChartboostDelegate_shouldDisplayRewardedVideo_6c7cbdb4b59daefb62e4c25951736a2f((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.SECOND_CALL), location) : safedk_ChartboostDelegate_shouldDisplayRewardedVideo_6c7cbdb4b59daefb62e4c25951736a2f((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.FIRST_CALL), location);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCacheRewardedVideo(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didCacheRewardedVideo_fed762d5c1552d8d5938e0ee76a48246((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didCacheRewardedVideo_fed762d5c1552d8d5938e0ee76a48246((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didFailToLoadRewardedVideo(String location, CBError.CBImpressionError error) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didFailToLoadRewardedVideo_0aeff6a3ba6a2c825b585e111a9f450c((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.SECOND_CALL), location, error);
                } else {
                    safedk_ChartboostDelegate_didFailToLoadRewardedVideo_0aeff6a3ba6a2c825b585e111a9f450c((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.FIRST_CALL), location, error);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didDismissRewardedVideo(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didDismissRewardedVideo_910db354670f45784322b767ad0aa969((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didDismissRewardedVideo_910db354670f45784322b767ad0aa969((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCloseRewardedVideo(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didCloseRewardedVideo_084158b9cda3abe69947f5815ecb74d9((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didCloseRewardedVideo_084158b9cda3abe69947f5815ecb74d9((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didClickRewardedVideo(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didClickRewardedVideo_3b6f78ab989ce9438bbc56c4fdb6dc51((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didClickRewardedVideo_3b6f78ab989ce9438bbc56c4fdb6dc51((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCompleteRewardedVideo(String location, int reward) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didCompleteRewardedVideo_149d1c72ef044bf4571693e1e7c01e5c((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.SECOND_CALL), location, reward);
                } else {
                    safedk_ChartboostDelegate_didCompleteRewardedVideo_149d1c72ef044bf4571693e1e7c01e5c((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.FIRST_CALL), location, reward);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didDisplayRewardedVideo(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_didDisplayRewardedVideo_1715bde685bbf93bcb06f6f74567204b((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_didDisplayRewardedVideo_1715bde685bbf93bcb06f6f74567204b((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void willDisplayVideo(String location) {
                if (ChartboostCall.SECOND_CALL.getCbLocation().equals(location)) {
                    safedk_ChartboostDelegate_willDisplayVideo_74bcea2223358a478fd2ab027d873b4c((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.SECOND_CALL), location);
                } else {
                    safedk_ChartboostDelegate_willDisplayVideo_74bcea2223358a478fd2ab027d873b4c((ChartboostDelegate) ChartboostManager.adapterRewardedCallbacks.get(ChartboostCall.FIRST_CALL), location);
                }
            }
        };
        startTimeStats.stopMeasure("Lcom/outfit7/ads/adapters/ChartboostManager$1;-><init>(Lcom/outfit7/ads/adapters/ChartboostManager;)V");
        return r2;
    }

    public static void safedk_Chartboost_onCreate_f13e9567818acd60006306e338e4f155(Activity p0) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->onCreate(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->onCreate(Landroid/app/Activity;)V");
            Chartboost.onCreate(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->onCreate(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_Chartboost_setDelegate_2bbbb78cd95d64ec8528b6a6b846c127(ChartboostDelegate p0) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->setDelegate(Lcom/chartboost/sdk/ChartboostDelegate;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->setDelegate(Lcom/chartboost/sdk/ChartboostDelegate;)V");
            Chartboost.setDelegate(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->setDelegate(Lcom/chartboost/sdk/ChartboostDelegate;)V");
        }
    }

    public static void safedk_Chartboost_setLoggingLevel_116677e0fd254cfc5f22e425aa0b1e10(CBLogging.Level p0) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->setLoggingLevel(Lcom/chartboost/sdk/Libraries/CBLogging$Level;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->setLoggingLevel(Lcom/chartboost/sdk/Libraries/CBLogging$Level;)V");
            Chartboost.setLoggingLevel(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->setLoggingLevel(Lcom/chartboost/sdk/Libraries/CBLogging$Level;)V");
        }
    }

    public static void safedk_Chartboost_setPIDataUseConsent_bee45936aabe48758bd2d5a2948fc0de(Context p0, Chartboost.CBPIDataUseConsent p1) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->setPIDataUseConsent(Landroid/content/Context;Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->setPIDataUseConsent(Landroid/content/Context;Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;)V");
            Chartboost.setPIDataUseConsent(p0, p1);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->setPIDataUseConsent(Landroid/content/Context;Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;)V");
        }
    }

    public static void safedk_Chartboost_setShouldHideSystemUI_4731952ca35f809721c01a6c362fb8b1(Boolean p0) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->setShouldHideSystemUI(Ljava/lang/Boolean;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->setShouldHideSystemUI(Ljava/lang/Boolean;)V");
            Chartboost.setShouldHideSystemUI(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->setShouldHideSystemUI(Ljava/lang/Boolean;)V");
        }
    }

    public static void safedk_Chartboost_startWithAppId_12fd46b10883ae4402234479fa984409(Activity p0, String p1, String p2) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->startWithAppId(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->startWithAppId(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V");
            Chartboost.startWithAppId(p0, p1, p2);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->startWithAppId(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public static CBLogging.Level safedk_getSField_CBLogging$Level_ALL_8d171d8e2ee1dad9151b91c1089e135b() {
        Logger.d("Chartboost|SafeDK: SField> Lcom/chartboost/sdk/Libraries/CBLogging$Level;->ALL:Lcom/chartboost/sdk/Libraries/CBLogging$Level;");
        if (!DexBridge.isSDKEnabled(b.a)) {
            return (CBLogging.Level) DexBridge.generateEmptyObject("Lcom/chartboost/sdk/Libraries/CBLogging$Level;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Libraries/CBLogging$Level;->ALL:Lcom/chartboost/sdk/Libraries/CBLogging$Level;");
        CBLogging.Level level = CBLogging.Level.ALL;
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/Libraries/CBLogging$Level;->ALL:Lcom/chartboost/sdk/Libraries/CBLogging$Level;");
        return level;
    }

    public static CBLogging.Level safedk_getSField_CBLogging$Level_INTEGRATION_7ab38f949d67ea245c25c8b240d90ea1() {
        Logger.d("Chartboost|SafeDK: SField> Lcom/chartboost/sdk/Libraries/CBLogging$Level;->INTEGRATION:Lcom/chartboost/sdk/Libraries/CBLogging$Level;");
        if (!DexBridge.isSDKEnabled(b.a)) {
            return (CBLogging.Level) DexBridge.generateEmptyObject("Lcom/chartboost/sdk/Libraries/CBLogging$Level;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Libraries/CBLogging$Level;->INTEGRATION:Lcom/chartboost/sdk/Libraries/CBLogging$Level;");
        CBLogging.Level level = CBLogging.Level.INTEGRATION;
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/Libraries/CBLogging$Level;->INTEGRATION:Lcom/chartboost/sdk/Libraries/CBLogging$Level;");
        return level;
    }

    public static Chartboost.CBPIDataUseConsent safedk_getSField_Chartboost$CBPIDataUseConsent_NO_BEHAVIORAL_93e666238e4474c92b5706d61eebe596() {
        Logger.d("Chartboost|SafeDK: SField> Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;->NO_BEHAVIORAL:Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;");
        if (!DexBridge.isSDKEnabled(b.a)) {
            return (Chartboost.CBPIDataUseConsent) DexBridge.generateEmptyObject("Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;->NO_BEHAVIORAL:Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;");
        Chartboost.CBPIDataUseConsent cBPIDataUseConsent = Chartboost.CBPIDataUseConsent.NO_BEHAVIORAL;
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;->NO_BEHAVIORAL:Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;");
        return cBPIDataUseConsent;
    }

    private ChartboostManager() {
    }

    static synchronized ChartboostManager getInstance() {
        return INSTANCE;
    }

    public synchronized void init(Activity activity, boolean isTestMode, String appId, String appSignature) {
        if (!initialized) {
            Util.ensureUiThread();
            safedk_Chartboost_setPIDataUseConsent_bee45936aabe48758bd2d5a2948fc0de(activity, safedk_getSField_Chartboost$CBPIDataUseConsent_NO_BEHAVIORAL_93e666238e4474c92b5706d61eebe596());
            safedk_Chartboost_startWithAppId_12fd46b10883ae4402234479fa984409(activity, appId, appSignature);
            safedk_Chartboost_setLoggingLevel_116677e0fd254cfc5f22e425aa0b1e10(isTestMode ? safedk_getSField_CBLogging$Level_ALL_8d171d8e2ee1dad9151b91c1089e135b() : safedk_getSField_CBLogging$Level_INTEGRATION_7ab38f949d67ea245c25c8b240d90ea1());
            safedk_Chartboost_setShouldHideSystemUI_4731952ca35f809721c01a6c362fb8b1(true);
            safedk_Chartboost_setDelegate_2bbbb78cd95d64ec8528b6a6b846c127(this.chartboostListener);
            safedk_Chartboost_onCreate_f13e9567818acd60006306e338e4f155(activity);
            initialized = true;
        }
    }

    public synchronized boolean hasConsent(Adapter adapter) {
        boolean zHaveConsentForProvider;
        if (adapter.isIBAMode()) {
            AgeGateInfo ageGate = adapter.getAgeGateInfo();
            boolean isGDPRCountry = ageGate.isGdprCountry();
            if (isGDPRCountry) {
                zHaveConsentForProvider = ageGate.haveConsentForProvider(adapter.getNetworkName().toString());
            } else {
                zHaveConsentForProvider = false;
            }
        } else {
            zHaveConsentForProvider = true;
        }
        return zHaveConsentForProvider;
    }

    public synchronized void setNonRewardedListener(ChartboostDelegate interstitialListener, ChartboostCall chartboostCall) {
        if (adapterInterstitialCallbacks.get(chartboostCall) == null) {
            adapterInterstitialCallbacks.put(chartboostCall, interstitialListener);
        }
    }

    public synchronized void setRewardedListener(ChartboostDelegate rewardedListener, ChartboostCall chartboostCall) {
        if (adapterRewardedCallbacks.get(chartboostCall) == null) {
            adapterRewardedCallbacks.put(chartboostCall, rewardedListener);
        }
    }
}
