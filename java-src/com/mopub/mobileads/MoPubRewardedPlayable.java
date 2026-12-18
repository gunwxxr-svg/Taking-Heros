package com.mopub.mobileads;

import android.app.Activity;
import android.support.annotation.NonNull;
import com.mopub.common.MoPubReward;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.mraid.RewardedMraidInterstitial;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MoPubRewardedPlayable extends MoPubRewardedAd {

    @NonNull
    private static final String MOPUB_REWARDED_PLAYABLE_ID = "mopub_rewarded_playable_id";

    @NonNull
    private RewardedMraidInterstitial mRewardedMraidInterstitial = new RewardedMraidInterstitial();

    @Override // com.mopub.mobileads.MoPubRewardedAd, com.mopub.mobileads.CustomEventRewardedAd
    protected void loadWithSdkInitialized(@NonNull Activity activity, @NonNull Map<String, Object> localExtras, @NonNull Map<String, String> serverExtras) throws Exception {
        super.loadWithSdkInitialized(activity, localExtras, serverExtras);
        this.mRewardedMraidInterstitial.loadInterstitial(activity, new MoPubRewardedPlayableListener(), localExtras, serverExtras);
    }

    @Override // com.mopub.mobileads.CustomEventRewardedAd
    @NonNull
    protected String getAdNetworkId() {
        return MOPUB_REWARDED_PLAYABLE_ID;
    }

    @Override // com.mopub.mobileads.MoPubRewardedAd, com.mopub.mobileads.CustomEventRewardedAd
    protected void onInvalidate() {
        this.mRewardedMraidInterstitial.onInvalidate();
        super.onInvalidate();
    }

    @Override // com.mopub.mobileads.CustomEventRewardedAd
    protected void show() {
        if (isReady()) {
            MoPubLog.d("Showing MoPub rewarded playable.");
            this.mRewardedMraidInterstitial.showInterstitial();
        } else {
            MoPubLog.d("MoPub rewarded playable not loaded. Unable to show playable.");
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class MoPubRewardedPlayableListener extends MoPubRewardedAd.MoPubRewardedAdListener implements RewardedMraidInterstitial.RewardedMraidInterstitialListener {
        public MoPubRewardedPlayableListener() {
            super(MoPubRewardedPlayable.class);
        }

        @Override // com.mopub.mraid.RewardedMraidInterstitial.RewardedMraidInterstitialListener
        public void onMraidComplete() {
            if (MoPubRewardedPlayable.this.getRewardedAdCurrencyName() == null) {
                MoPubLog.d("No rewarded video was loaded, so no reward is possible");
            } else {
                MoPubRewardedVideoManager.onRewardedVideoCompleted(this.mCustomEventClass, MoPubRewardedPlayable.this.getAdNetworkId(), MoPubReward.success(MoPubRewardedPlayable.this.getRewardedAdCurrencyName(), MoPubRewardedPlayable.this.getRewardedAdCurrencyAmount()));
            }
        }
    }

    @VisibleForTesting
    @Deprecated
    void setRewardedMraidInterstitial(@NonNull RewardedMraidInterstitial rewardedMraidInterstitial) {
        this.mRewardedMraidInterstitial = rewardedMraidInterstitial;
    }
}
