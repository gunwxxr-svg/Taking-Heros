package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.Model.CBError;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes2.dex */
public class ChartboostNonRewardedAdapter extends FullpageAdapter<GridParams> {
    private static final String TAG = Logger.createTag(ChartboostNonRewardedAdapter.class);
    private final ChartboostCall chartboostCall;
    private final ChartboostDelegate chartboostListener;
    private final ChartboostManager chartboostManager;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.outfit7.ads.adapters.ChartboostNonRewardedAdapter$1] */
    public static AnonymousClass1 safedk_ChartboostNonRewardedAdapter$1_init_ade3aaffe539bfea7538258cefb01bee(ChartboostNonRewardedAdapter p0) {
        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/outfit7/ads/adapters/ChartboostNonRewardedAdapter$1;-><init>(Lcom/outfit7/ads/adapters/ChartboostNonRewardedAdapter;)V");
        if (!DexBridge.isSDKEnabled(b.a)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.a, "Lcom/outfit7/ads/adapters/ChartboostNonRewardedAdapter$1;-><init>(Lcom/outfit7/ads/adapters/ChartboostNonRewardedAdapter;)V");
        ?? r2 = new ChartboostDelegate() { // from class: com.outfit7.ads.adapters.ChartboostNonRewardedAdapter.1
            public static CBError.CBImpressionError safedk_getSField_CBError$CBImpressionError_NO_AD_FOUND_594aa5b1502336a9cda48893c4d4c9e0() {
                com.safedk.android.utils.Logger.d("Chartboost|SafeDK: SField> Lcom/chartboost/sdk/Model/CBError$CBImpressionError;->NO_AD_FOUND:Lcom/chartboost/sdk/Model/CBError$CBImpressionError;");
                if (!DexBridge.isSDKEnabled(b.a)) {
                    return (CBError.CBImpressionError) DexBridge.generateEmptyObject("Lcom/chartboost/sdk/Model/CBError$CBImpressionError;");
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/Model/CBError$CBImpressionError;->NO_AD_FOUND:Lcom/chartboost/sdk/Model/CBError$CBImpressionError;");
                CBError.CBImpressionError cBImpressionError = CBError.CBImpressionError.NO_AD_FOUND;
                startTimeStats2.stopMeasure("Lcom/chartboost/sdk/Model/CBError$CBImpressionError;->NO_AD_FOUND:Lcom/chartboost/sdk/Model/CBError$CBImpressionError;");
                return cBImpressionError;
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didClickInterstitial(String location) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "didClickInterstitial()");
                ChartboostNonRewardedAdapter.this.onAdClicked();
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public boolean shouldRequestInterstitial(String s) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "shouldRequestInterstitial()");
                return true;
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public boolean shouldDisplayInterstitial(String s) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "shouldDisplayInterstitial()");
                return true;
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didDisplayInterstitial(String location) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "didDisplayInterstitial()");
                ChartboostNonRewardedAdapter.this.onAdShowSuccess();
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didDismissInterstitial(String s) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "didDismissInterstitial()");
                ChartboostNonRewardedAdapter.this.onAdClosed(false);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCloseInterstitial(String s) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "didCloseInterstitial()");
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didFailToLoadInterstitial(String s, CBError.CBImpressionError error) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "didFailToLoadInterstitial()");
                ChartboostNonRewardedAdapter.this.onAdLoadFailed(error == safedk_getSField_CBError$CBImpressionError_NO_AD_FOUND_594aa5b1502336a9cda48893c4d4c9e0() ? O7LoadStatus.NO_FILL : O7LoadStatus.OTHER);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCacheInterstitial(String s) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "didCacheInterstitial()");
                ChartboostNonRewardedAdapter.this.onAdLoadSuccess();
            }

            @Override // com.chartboost.sdk.ChartboostDelegate
            public boolean shouldRequestMoreApps(String location) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "shouldRequestMoreApps()");
                return false;
            }

            @Override // com.chartboost.sdk.ChartboostDelegate
            public boolean shouldDisplayMoreApps(String location) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "shouldDisplayMoreApps()");
                return false;
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didFailToRecordClick(String paramString, CBError.CBClickError paramCBClickError) {
                Logger.debug(ChartboostNonRewardedAdapter.TAG, "didFailToRecordClick()");
            }
        };
        startTimeStats.stopMeasure("Lcom/outfit7/ads/adapters/ChartboostNonRewardedAdapter$1;-><init>(Lcom/outfit7/ads/adapters/ChartboostNonRewardedAdapter;)V");
        return r2;
    }

    public static void safedk_Chartboost_cacheInterstitial_c52de0984bb7a14b74f40d8486ef1a02(String p0) {
        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->cacheInterstitial(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->cacheInterstitial(Ljava/lang/String;)V");
            Chartboost.cacheInterstitial(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->cacheInterstitial(Ljava/lang/String;)V");
        }
    }

    public static boolean safedk_Chartboost_hasInterstitial_cbaf5dd300166a19b7b869a5dce4c285(String p0) {
        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->hasInterstitial(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->hasInterstitial(Ljava/lang/String;)Z");
        boolean zHasInterstitial = Chartboost.hasInterstitial(p0);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->hasInterstitial(Ljava/lang/String;)Z");
        return zHasInterstitial;
    }

    public static void safedk_Chartboost_onStart_f1274b3f8a0c83d4687a3a6ff6870613(Activity p0) {
        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->onStart(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->onStart(Landroid/app/Activity;)V");
            Chartboost.onStart(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->onStart(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_Chartboost_showInterstitial_a137ec2a0be5ead17dea9f3d317ba1a3(String p0) {
        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->showInterstitial(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->showInterstitial(Ljava/lang/String;)V");
            Chartboost.showInterstitial(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->showInterstitial(Ljava/lang/String;)V");
        }
    }

    public ChartboostNonRewardedAdapter(Context context, String gridName, O7AdType adType, ChartboostCall chartboostCall) {
        super(context, gridName, adType);
        this.chartboostListener = safedk_ChartboostNonRewardedAdapter$1_init_ade3aaffe539bfea7538258cefb01bee(this);
        this.chartboostCall = chartboostCall;
        this.chartboostManager = ChartboostManager.getInstance();
        this.chartboostManager.setNonRewardedListener(this.chartboostListener, this.chartboostCall);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        Logger.debug(TAG, "fetch()");
        this.chartboostManager.init(activity, isTestMode(), ((GridParams) getGridParams()).appId, ((GridParams) getGridParams()).appSignature);
        safedk_Chartboost_onStart_f1274b3f8a0c83d4687a3a6ff6870613(activity);
        safedk_Chartboost_cacheInterstitial_c52de0984bb7a14b74f40d8486ef1a02(this.chartboostCall.getCbLocation());
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        Logger.debug(TAG, "show()");
        if (safedk_Chartboost_hasInterstitial_cbaf5dd300166a19b7b869a5dce4c285(this.chartboostCall.getCbLocation())) {
            safedk_Chartboost_showInterstitial_a137ec2a0be5ead17dea9f3d317ba1a3(this.chartboostCall.getCbLocation());
        } else {
            super.onAdShowFail();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).appSignature;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String appId;
        public String appSignature;

        public GridParams() {
        }

        public GridParams(String appId, String appSignature) {
            this.appId = appId;
            this.appSignature = appSignature;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "appId=" + this.appId + ", appSignature=" + this.appSignature;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }
}
