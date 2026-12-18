package com.bee7.gamewall;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.Reward;

/* JADX INFO: loaded from: classes2.dex */
public class BannerNotificationWithReward extends BannerNotification implements NonObfuscatable {
    private Bitmap appIcon;
    private String pendingId;
    private Drawable publisherIcon;
    private Reward reward;
    private String text;
    private Drawable vCIcon;

    public BannerNotificationWithReward(String text, Bitmap appIcon, Drawable vcIcon, Drawable publisherIcon, Reward reward) {
        super(BannerNotification.BannerNotificationType.REWARD);
        this.text = text;
        this.appIcon = appIcon;
        this.vCIcon = vcIcon;
        this.publisherIcon = publisherIcon;
        this.reward = reward;
        this.pendingId = "";
        if (reward != null) {
            this.pendingId = reward.getPending();
        }
    }

    public String getRewardText() {
        return this.text;
    }

    public Bitmap getAppIcon() {
        return this.appIcon;
    }

    public Drawable getPublisherIcon() {
        return this.publisherIcon;
    }

    public Drawable getVCIcon() {
        return this.vCIcon;
    }

    public boolean isVideoReward() {
        return this.reward != null && this.reward.isVideoReward();
    }

    public Reward getReward() {
        return this.reward;
    }

    public void setReward(Reward reward) {
        this.reward = reward;
    }

    public String getPendingId() {
        return this.pendingId;
    }
}
