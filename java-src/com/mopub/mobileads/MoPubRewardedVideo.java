package com.mopub.mobileads;

import android.app.Activity;
import android.support.annotation.NonNull;
import com.mopub.common.MoPubReward;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MoPubRewardedVideo extends MoPubRewardedAd {

    @NonNull
    private static final String MOPUB_REWARDED_VIDEO_ID = "mopub_rewarded_video_id";

    @NonNull
    private RewardedVastVideoInterstitial mRewardedVastVideoInterstitial = new RewardedVastVideoInterstitial();

    @Override // com.mopub.mobileads.CustomEventRewardedAd
    @NonNull
    protected String getAdNetworkId() {
        return MOPUB_REWARDED_VIDEO_ID;
    }

    @Override // com.mopub.mobileads.MoPubRewardedAd, com.mopub.mobileads.CustomEventRewardedAd
    protected void onInvalidate() {
        this.mRewardedVastVideoInterstitial.onInvalidate();
        super.onInvalidate();
    }

    @Override // com.mopub.mobileads.MoPubRewardedAd, com.mopub.mobileads.CustomEventRewardedAd
    protected void loadWithSdkInitialized(@NonNull Activity activity, @NonNull Map<String, Object> localExtras, @NonNull Map<String, String> serverExtras) throws Exception {
        super.loadWithSdkInitialized(activity, localExtras, serverExtras);
        this.mRewardedVastVideoInterstitial.loadInterstitial(activity, new MoPubRewardedVideoListener(), localExtras, serverExtras);
    }

    @Override // com.mopub.mobileads.CustomEventRewardedAd
    protected void show() {
        if (isReady()) {
            MoPubLog.d("Showing MoPub rewarded video.");
            this.mRewardedVastVideoInterstitial.showInterstitial();
        } else {
            MoPubLog.d("Unable to show MoPub rewarded video");
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class MoPubRewardedVideoListener extends MoPubRewardedAd.MoPubRewardedAdListener implements RewardedVastVideoInterstitial.RewardedVideoInterstitialListener {
        public MoPubRewardedVideoListener() {
            super(MoPubRewardedVideo.class);
        }

        @Override // com.mopub.mobileads.RewardedVastVideoInterstitial.RewardedVideoInterstitialListener
        public void onVideoComplete() {
            if (MoPubRewardedVideo.this.getRewardedAdCurrencyName() == null) {
                MoPubLog.d("No rewarded video was loaded, so no reward is possible");
            } else {
                MoPubRewardedVideoManager.onRewardedVideoCompleted(this.mCustomEventClass, MoPubRewardedVideo.this.getAdNetworkId(), MoPubReward.success(MoPubRewardedVideo.this.getRewardedAdCurrencyName(), MoPubRewardedVideo.this.getRewardedAdCurrencyAmount()));
            }
        }
    }

    @VisibleForTesting
    @Deprecated
    void setRewardedVastVideoInterstitial(@NonNull RewardedVastVideoInterstitial rewardedVastVideoInterstitial) {
        this.mRewardedVastVideoInterstitial = rewardedVastVideoInterstitial;
    }
}
