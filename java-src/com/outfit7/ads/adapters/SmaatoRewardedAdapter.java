package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.AdSettings;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.video.RewardedVideo;
import com.smaato.soma.video.RewardedVideoListener;

/* JADX INFO: loaded from: classes2.dex */
public class SmaatoRewardedAdapter extends FullpageAdapter<GridParams> implements RewardedVideoListener {
    private static final String TAG = Logger.createTag(SmaatoRewardedAdapter.class);
    private boolean gotReward;
    private RewardedVideo mRewardedVideo;

    public static void safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(AdSettings p0, long p1) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
            p0.setAdspaceId(p1);
            startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
        }
    }

    public static void safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(AdSettings p0, long p1) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
            p0.setPublisherId(p1);
            startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
        }
    }

    public static void safedk_RewardedVideo_asyncLoadNewBanner_cadbaf063740dc9ad94fa0a9799da95e(RewardedVideo p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->asyncLoadNewBanner()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->asyncLoadNewBanner()V");
            p0.asyncLoadNewBanner();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->asyncLoadNewBanner()V");
        }
    }

    public static AdSettings safedk_RewardedVideo_getAdSettings_081dcb19cb80ed0edcc4c7c046d2735d(RewardedVideo p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        AdSettings adSettings = p0.getAdSettings();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->getAdSettings()Lcom/smaato/soma/AdSettings;");
        return adSettings;
    }

    public static UserSettings safedk_RewardedVideo_getUserSettings_073f713c6ddff81c4864b52f3ed268b0(RewardedVideo p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
        UserSettings userSettings = p0.getUserSettings();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
        return userSettings;
    }

    public static RewardedVideo safedk_RewardedVideo_init_984dda0309e85d1ec01832a87380e71a(Context p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;-><init>(Landroid/content/Context;)V");
        RewardedVideo rewardedVideo = new RewardedVideo(p0);
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;-><init>(Landroid/content/Context;)V");
        return rewardedVideo;
    }

    public static void safedk_RewardedVideo_setRewardedVideoListener_e5336a774243abaae621cc473aef7cc0(RewardedVideo p0, RewardedVideoListener p1) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
            p0.setRewardedVideoListener(p1);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
        }
    }

    public static void safedk_RewardedVideo_show_2f91d6711a7609c6bd826ea870b3f523(RewardedVideo p0) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideo;->show()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideo;->show()V");
            p0.show();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideo;->show()V");
        }
    }

    public SmaatoRewardedAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
        this.mRewardedVideo = safedk_RewardedVideo_init_984dda0309e85d1ec01832a87380e71a(activity);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        Logger.debug(TAG, "fetch()");
        safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(safedk_RewardedVideo_getAdSettings_081dcb19cb80ed0edcc4c7c046d2735d(this.mRewardedVideo), getPublisherId(isTestMode()).intValue());
        safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(safedk_RewardedVideo_getAdSettings_081dcb19cb80ed0edcc4c7c046d2735d(this.mRewardedVideo), getAdspaceId(isTestMode()).intValue());
        safedk_RewardedVideo_setRewardedVideoListener_e5336a774243abaae621cc473aef7cc0(this.mRewardedVideo, this);
        SmaatoManager.setIBA(this, safedk_RewardedVideo_getUserSettings_073f713c6ddff81c4864b52f3ed268b0(this.mRewardedVideo));
        safedk_RewardedVideo_asyncLoadNewBanner_cadbaf063740dc9ad94fa0a9799da95e(this.mRewardedVideo);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        Logger.debug(TAG, "show()");
        this.gotReward = false;
        safedk_RewardedVideo_show_2f91d6711a7609c6bd826ea870b3f523(this.mRewardedVideo);
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onRewardedVideoStarted() {
        Logger.debug(TAG, "onRewardedVideoStarted()");
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onFirstQuartileCompleted() {
        Logger.debug(TAG, "onFirstQuartileCompleted()");
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onSecondQuartileCompleted() {
        Logger.debug(TAG, "onSecondQuartileCompleted()");
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onThirdQuartileCompleted() {
        Logger.debug(TAG, "onThirdQuartileCompleted()");
    }

    @Override // com.smaato.soma.video.RewardedVideoListener
    public void onRewardedVideoCompleted() {
        Logger.debug(TAG, "onRewardedVideoCompleted()");
        this.gotReward = true;
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onReadyToShow() {
        Logger.debug(TAG, "onReadyToShow()");
        super.onAdLoadSuccess();
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onWillShow() {
        Logger.debug(TAG, "onWillShow()");
        super.onAdShowSuccess();
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onWillOpenLandingPage() {
        Logger.debug(TAG, "onWillOpenLandingPage()");
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onWillClose() {
        Logger.debug(TAG, "onWillClose()");
        if (this.gotReward) {
            this.gotReward = false;
            super.onAdClosed(true);
        } else {
            super.onAdClosed(false);
        }
    }

    @Override // com.smaato.soma.interstitial.InterstitialAdListener
    public void onFailedToLoadAd() {
        Logger.debug(TAG, "onFailedToLoadAd()");
        super.onAdLoadFailed(O7LoadStatus.NO_FILL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Integer getPublisherId(boolean isTestMode) {
        if (isTestMode) {
            return 0;
        }
        return ((GridParams) getGridParams()).publisherId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Integer getAdspaceId(boolean isTestMode) {
        if (isTestMode) {
            return 3090;
        }
        return ((GridParams) getGridParams()).placement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return Integer.toString(((GridParams) getGridParams()).placement.intValue());
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public Integer placement;
        public Integer publisherId;

        public GridParams() {
        }

        public GridParams(Integer publisherId, Integer placement) {
            this.placement = placement;
            this.publisherId = publisherId;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "placement=" + this.placement + ", publisherId=" + this.publisherId;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }
}
