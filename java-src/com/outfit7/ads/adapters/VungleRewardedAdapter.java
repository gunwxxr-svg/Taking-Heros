package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;
import com.vungle.warren.AdConfig;
import com.vungle.warren.LoadAdCallback;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes3.dex */
public class VungleRewardedAdapter extends FullpageAdapter<GridParams> {
    private static final String TAG = Logger.createTag(VungleRewardedAdapter.class);
    private boolean initialized;
    private LoadAdCallback loadAdCallback;
    private PlayAdCallback playAdCallback;

    public static boolean safedk_Vungle_canPlayAd_5890fb27647c88872c66d04d69892170(String p0) {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->canPlayAd(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(b.b)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Vungle;->canPlayAd(Ljava/lang/String;)Z");
        boolean zCanPlayAd = Vungle.canPlayAd(p0);
        startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->canPlayAd(Ljava/lang/String;)Z");
        return zCanPlayAd;
    }

    public static void safedk_Vungle_loadAd_14e8cab66546e9cf1aac55e1f8e7107f(String p0, LoadAdCallback p1) {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->loadAd(Ljava/lang/String;Lcom/vungle/warren/LoadAdCallback;)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Vungle;->loadAd(Ljava/lang/String;Lcom/vungle/warren/LoadAdCallback;)V");
            Vungle.loadAd(p0, p1);
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->loadAd(Ljava/lang/String;Lcom/vungle/warren/LoadAdCallback;)V");
        }
    }

    public static void safedk_Vungle_playAd_a326d25cd0b68520257f52996033ae17(String p0, AdConfig p1, PlayAdCallback p2) {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->playAd(Ljava/lang/String;Lcom/vungle/warren/AdConfig;Lcom/vungle/warren/PlayAdCallback;)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Vungle;->playAd(Ljava/lang/String;Lcom/vungle/warren/AdConfig;Lcom/vungle/warren/PlayAdCallback;)V");
            Vungle.playAd(p0, p1, p2);
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->playAd(Ljava/lang/String;Lcom/vungle/warren/AdConfig;Lcom/vungle/warren/PlayAdCallback;)V");
        }
    }

    public VungleRewardedAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
        this.initialized = false;
        this.loadAdCallback = new LoadAdCallback() { // from class: com.outfit7.ads.adapters.VungleRewardedAdapter.1
            @Override // com.vungle.warren.LoadAdCallback
            public void onAdLoad(String s) {
                Logger.debug(VungleRewardedAdapter.TAG, "[REWARDED] onAdLoad()");
                VungleRewardedAdapter.this.onAdLoadSuccess();
            }

            @Override // com.vungle.warren.LoadAdCallback
            public void onError(String s, Throwable throwable) {
                String errorMessage = "[REWARDED] onAdLoadError()";
                if (VungleManager.getInstance().isThrowableMessage(throwable)) {
                    errorMessage = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + throwable.getMessage();
                }
                Logger.debug(errorMessage);
                VungleRewardedAdapter.this.onAdLoadFailed(O7LoadStatus.NO_FILL);
            }
        };
        this.playAdCallback = new PlayAdCallback() { // from class: com.outfit7.ads.adapters.VungleRewardedAdapter.2
            @Override // com.vungle.warren.PlayAdCallback
            public void onAdStart(String placementReferenceId) {
                Logger.debug(VungleRewardedAdapter.TAG, "[INTERSTITIAL] onAdStart(), wasSuccesfulShow");
                VungleRewardedAdapter.this.onAdShowSuccess();
            }

            @Override // com.vungle.warren.PlayAdCallback
            public void onAdEnd(String placementReferenceId, boolean completed, boolean isCTAClicked) {
                Logger.debug(VungleRewardedAdapter.TAG, "[REWARDED] onAdEnd(), wasSuccessfulView = %s", (Object) Boolean.valueOf(completed));
                VungleRewardedAdapter.this.onAdClosed(completed);
            }

            @Override // com.vungle.warren.PlayAdCallback
            public void onError(String placementReferenceId, Throwable throwable) {
                String reason;
                if (VungleManager.getInstance().isThrowableMessage(throwable)) {
                    reason = throwable.getMessage();
                } else {
                    reason = "no-reason";
                }
                Logger.debug(VungleRewardedAdapter.TAG, "[REWARDED] onError(), reason = %s", (Object) reason);
                VungleRewardedAdapter.this.onAdShowFail();
            }
        };
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        if (!this.initialized) {
            VungleManager.getInstance().init(activity, getAppId(), getPlacementId());
            this.initialized = true;
        }
        VungleManager.getInstance().setGDPR(this);
        String placementId = getPlacementId();
        safedk_Vungle_loadAd_14e8cab66546e9cf1aac55e1f8e7107f(placementId, this.loadAdCallback);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        Logger.debug(TAG, "[%s]show()", (Object) getAdType());
        if (safedk_Vungle_canPlayAd_5890fb27647c88872c66d04d69892170(getPlacementId())) {
            safedk_Vungle_playAd_a326d25cd0b68520257f52996033ae17(getPlacementId(), null, this.playAdCallback);
        } else {
            super.onAdShowFail();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return isTestMode() ? "REWARDE35675" : ((GridParams) getGridParams()).placement;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getAppId() {
        return isTestMode() ? "com.outfit7.testapp" : ((GridParams) getGridParams()).appId;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String appId;
        public String placement;

        public GridParams() {
        }

        public GridParams(String appId, String placement) {
            this.appId = appId;
            this.placement = placement;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "placement=" + this.placement + ", appId=" + this.appId;
        }
    }
}
