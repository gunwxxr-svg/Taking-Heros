package com.outfit7.talkingfriends.vca;

import android.graphics.Bitmap;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class GoldCoinsOfferReward {
    private final int amount;
    private final Bitmap appIcon;
    private final String offerProviderId;
    private final boolean showRewardBubble;

    public GoldCoinsOfferReward(String offerProviderId, int amount) {
        this(offerProviderId, amount, (Bitmap) null);
    }

    public GoldCoinsOfferReward(String offerProviderId, int amount, Bitmap appIcon) {
        this(offerProviderId, amount, appIcon, true);
    }

    public GoldCoinsOfferReward(String offerProviderId, int amount, boolean showRewardBubble) {
        this(offerProviderId, amount, null, showRewardBubble);
    }

    public GoldCoinsOfferReward(String offerProviderId, int amount, Bitmap appIcon, boolean showRewardBubble) {
        this.offerProviderId = offerProviderId;
        this.amount = amount;
        this.appIcon = appIcon;
        this.showRewardBubble = showRewardBubble;
    }

    public String getOfferProviderId() {
        return this.offerProviderId;
    }

    public int getAmount() {
        return this.amount;
    }

    public String toString() {
        return "GoldCoinsOfferReward [offerProviderId=" + this.offerProviderId + ", amount=" + this.amount + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    public Bitmap getAppIcon() {
        return this.appIcon;
    }

    public boolean isShowRewardBubble() {
        return this.showRewardBubble;
    }
}
