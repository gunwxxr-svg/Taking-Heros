package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.NonNull;
import com.my.target.ads.InterstitialAd;
import com.my.target.v;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes3.dex */
public class MytargetRewardedAdapter extends FullpageAdapter<GridParams> {
    private static final String TAG = Logger.createTag(MytargetRewardedAdapter.class);
    private static final int TEST_PLACEMENT_STATIC = 6896;
    private static final int TEST_PLACEMENT_VIDEO = 10138;
    private InterstitialAd.InterstitialAdListener listener;
    private InterstitialAd rewardedAd;

    public static InterstitialAd safedk_InterstitialAd_init_de913fb8d47132da3f804d9346b720ed(int p0, Context p1) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/ads/InterstitialAd;-><init>(ILandroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/InterstitialAd;-><init>(ILandroid/content/Context;)V");
        InterstitialAd interstitialAd = new InterstitialAd(p0, p1);
        startTimeStats.stopMeasure("Lcom/my/target/ads/InterstitialAd;-><init>(ILandroid/content/Context;)V");
        return interstitialAd;
    }

    public static void safedk_InterstitialAd_load_81c143146b36418d2bdb0255d918e26f(InterstitialAd p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/ads/InterstitialAd;->load()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/InterstitialAd;->load()V");
            p0.load();
            startTimeStats.stopMeasure("Lcom/my/target/ads/InterstitialAd;->load()V");
        }
    }

    public static void safedk_InterstitialAd_setListener_763a6679d150d55a3a563e436cb81e2a(InterstitialAd p0, InterstitialAd.InterstitialAdListener p1) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/ads/InterstitialAd;->setListener(Lcom/my/target/ads/InterstitialAd$InterstitialAdListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/InterstitialAd;->setListener(Lcom/my/target/ads/InterstitialAd$InterstitialAdListener;)V");
            p0.setListener(p1);
            startTimeStats.stopMeasure("Lcom/my/target/ads/InterstitialAd;->setListener(Lcom/my/target/ads/InterstitialAd$InterstitialAdListener;)V");
        }
    }

    public static void safedk_InterstitialAd_show_dcf116f1a11e6605bd997ce716094041(InterstitialAd p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/ads/InterstitialAd;->show()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/InterstitialAd;->show()V");
            p0.show();
            startTimeStats.stopMeasure("Lcom/my/target/ads/InterstitialAd;->show()V");
        }
    }

    public MytargetRewardedAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
        this.listener = new InterstitialAd.InterstitialAdListener() { // from class: com.outfit7.ads.adapters.MytargetRewardedAdapter.1
            @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
            public void onLoad(@NonNull InterstitialAd interstitialAd) {
                Logger.debug(MytargetRewardedAdapter.TAG, "onLoad");
                MytargetRewardedAdapter.this.onAdLoadSuccess();
            }

            @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
            public void onNoAd(@NonNull String s, @NonNull InterstitialAd interstitialAd) {
                Logger.debug(MytargetRewardedAdapter.TAG, v.aK);
                MytargetRewardedAdapter.this.onAdLoadFailed(O7LoadStatus.OTHER);
            }

            @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
            public void onClick(@NonNull InterstitialAd interstitialAd) {
                Logger.debug(MytargetRewardedAdapter.TAG, "onClick");
                MytargetRewardedAdapter.this.onAdClicked();
            }

            @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
            public void onDismiss(@NonNull InterstitialAd interstitialAd) {
                Logger.debug(MytargetRewardedAdapter.TAG, "onDismiss");
                MytargetRewardedAdapter.this.onAdClosed(false);
            }

            @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
            public void onVideoCompleted(@NonNull InterstitialAd interstitialAd) {
                Logger.debug(MytargetRewardedAdapter.TAG, "onVideoCompleted");
                MytargetRewardedAdapter.this.onAdClosed(true);
            }

            @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
            public void onDisplay(@NonNull InterstitialAd interstitialAd) {
                Logger.debug(MytargetRewardedAdapter.TAG, "onDisplay");
                MytargetRewardedAdapter.this.onAdShowSuccess();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        MytargetManager.updateGDPR(this);
        this.rewardedAd = safedk_InterstitialAd_init_de913fb8d47132da3f804d9346b720ed(isTestMode() ? TEST_PLACEMENT_VIDEO : ((GridParams) getGridParams()).appid, activity);
        safedk_InterstitialAd_setListener_763a6679d150d55a3a563e436cb81e2a(this.rewardedAd, this.listener);
        safedk_InterstitialAd_load_81c143146b36418d2bdb0255d918e26f(this.rewardedAd);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        if (this.rewardedAd != null) {
            safedk_InterstitialAd_show_dcf116f1a11e6605bd997ce716094041(this.rewardedAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).appid + "";
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public int appid;

        public GridParams() {
            this.appid = 0;
        }

        public GridParams(int appid) {
            this.appid = 0;
            this.appid = appid;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "appid=" + this.appid;
        }
    }
}
