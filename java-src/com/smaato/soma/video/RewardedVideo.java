package com.smaato.soma.video;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class RewardedVideo extends Video {
    private boolean companionAdAvailable;
    private boolean mediaPlayerVisibile;

    @Override // com.smaato.soma.video.Video
    @Deprecated
    public void setVideoSkipInterval(int videoSkipInterval) {
    }

    @Deprecated
    public boolean isMediaPlayerVisibile() {
        return this.mediaPlayerVisibile;
    }

    @Deprecated
    public void setMediaPlayerVisibile(boolean mediaPlayerVisibile) {
        this.mediaPlayerVisibile = mediaPlayerVisibile;
    }

    @Deprecated
    public boolean isCompanionAdAvailable() {
        return this.companionAdAvailable;
    }

    @Deprecated
    public void setCompanionAdAvailable(boolean companionAdAvailable) {
        this.companionAdAvailable = companionAdAvailable;
    }

    public RewardedVideo(Context context) {
        super(context, true);
        this.companionAdAvailable = false;
        this.mediaPlayerVisibile = true;
    }

    @Override // com.smaato.soma.video.Video
    @Deprecated
    public void setAutoCloseDuration(int seconds) {
        super.setAutoCloseDuration(seconds);
    }

    public void setRewardedVideoListener(RewardedVideoListener rewardedVideoListener) {
        super.setVastAdListener(rewardedVideoListener);
    }
}
