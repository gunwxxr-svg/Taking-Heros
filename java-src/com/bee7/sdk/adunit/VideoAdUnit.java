package com.bee7.sdk.adunit;

import android.content.Context;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.Reward;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class VideoAdUnit implements NonObfuscatable {
    public static final String TEST_VIDEO_AD_ID = "VIDEO_AD_TEST";
    public static final String VIDEO_AD_ID = "VIDEO_AD";
    public static final String VIDEO_AD_ID_PREMIUM = "VIDEO_AD_PREMIUM";
    private static Map<String, VideoAdUnitCallbacks> adUnitCallbacksMap;
    private static VideoAdUnitCallbacks callbacks;
    private static Object callbacksLock;

    /* JADX INFO: loaded from: classes3.dex */
    public interface VideoAdUnitCallbacks extends NonObfuscatable {
        void issueReward(String str, int i);

        void loadFailed(String str);

        void loadSucceeded(String str);

        void unitClosed(String str);
    }

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/VideoAdUnit;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/adunit/VideoAdUnit;-><clinit>()V");
            safedk_VideoAdUnit_clinit_704aceab2ff23b9e08ef6412e4311b80();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/VideoAdUnit;-><clinit>()V");
        }
    }

    static void safedk_VideoAdUnit_clinit_704aceab2ff23b9e08ef6412e4311b80() {
        callbacksLock = new Object();
    }

    public static synchronized void init(Context context, String apiKey) {
        AdUnitManager.getInstance().init(context, apiKey);
    }

    public static synchronized void loadUnit(final String adUnitId) {
        com.bee7.sdk.common.util.Logger.debug("TAG", "loadUnit {0}", adUnitId);
        AdUnitManager.getInstance().setAdUnitCallbacks(adUnitId, new AdUnitManager.AdUnitCallbacks() { // from class: com.bee7.sdk.adunit.VideoAdUnit.1
            @Override // com.bee7.sdk.adunit.AdUnitManager.AdUnitCallbacks
            public void adLoaded(String unitId) {
                synchronized (VideoAdUnit.callbacksLock) {
                    if (VideoAdUnit.adUnitCallbacksMap == null || !VideoAdUnit.adUnitCallbacksMap.containsKey(adUnitId)) {
                        if (VideoAdUnit.callbacks != null) {
                            VideoAdUnit.callbacks.loadSucceeded(unitId);
                        }
                    } else {
                        VideoAdUnitCallbacks loadedCallback = (VideoAdUnitCallbacks) VideoAdUnit.adUnitCallbacksMap.get(adUnitId);
                        if (loadedCallback != null) {
                            loadedCallback.loadSucceeded(unitId);
                        }
                    }
                }
            }

            @Override // com.bee7.sdk.adunit.AdUnitManager.AdUnitCallbacks
            public void adLoadFailed(String unitId) {
                synchronized (VideoAdUnit.callbacksLock) {
                    if (VideoAdUnit.adUnitCallbacksMap == null || !VideoAdUnit.adUnitCallbacksMap.containsKey(adUnitId)) {
                        if (VideoAdUnit.callbacks != null) {
                            VideoAdUnit.callbacks.loadFailed(unitId);
                        }
                    } else {
                        VideoAdUnitCallbacks failedCallback = (VideoAdUnitCallbacks) VideoAdUnit.adUnitCallbacksMap.get(adUnitId);
                        if (failedCallback != null) {
                            failedCallback.loadFailed(unitId);
                        }
                    }
                }
            }

            @Override // com.bee7.sdk.adunit.AdUnitManager.AdUnitCallbacks
            public void adRewarded(String unitId, Reward reward) {
                synchronized (VideoAdUnit.callbacksLock) {
                    if (VideoAdUnit.adUnitCallbacksMap == null || !VideoAdUnit.adUnitCallbacksMap.containsKey(adUnitId)) {
                        if (VideoAdUnit.callbacks != null) {
                            VideoAdUnit.callbacks.issueReward(unitId, reward != null ? reward.getVirtualCurrencyAmount() : 0);
                        }
                    } else {
                        VideoAdUnitCallbacks issueCallback = (VideoAdUnitCallbacks) VideoAdUnit.adUnitCallbacksMap.get(adUnitId);
                        if (issueCallback != null) {
                            issueCallback.issueReward(unitId, reward != null ? reward.getVirtualCurrencyAmount() : 0);
                        }
                    }
                }
            }

            @Override // com.bee7.sdk.adunit.AdUnitManager.AdUnitCallbacks
            public void adUnitClosed(String unitId) {
                synchronized (VideoAdUnit.callbacksLock) {
                    if (VideoAdUnit.adUnitCallbacksMap == null || !VideoAdUnit.adUnitCallbacksMap.containsKey(adUnitId)) {
                        if (VideoAdUnit.callbacks != null) {
                            VideoAdUnit.callbacks.unitClosed(unitId);
                        }
                    } else {
                        VideoAdUnitCallbacks closedCallback = (VideoAdUnitCallbacks) VideoAdUnit.adUnitCallbacksMap.get(adUnitId);
                        if (closedCallback != null) {
                            closedCallback.unitClosed(unitId);
                        }
                    }
                }
            }
        });
        AdUnitManager.getInstance().loadUnit(adUnitId);
    }

    public static synchronized boolean showUnit(String adUnitId) {
        return AdUnitManager.getInstance().showUnit(adUnitId);
    }

    @Deprecated
    public static synchronized void setVideoAdUnitCallbacks(VideoAdUnitCallbacks callbacks2) {
        callbacks = callbacks2;
    }

    public static synchronized void setVideoAdUnitCallbacks(String adUnitId, VideoAdUnitCallbacks callbacks2) {
        synchronized (callbacksLock) {
            if (adUnitCallbacksMap == null) {
                adUnitCallbacksMap = new HashMap(2);
            }
            adUnitCallbacksMap.put(adUnitId, callbacks2);
        }
    }
}
