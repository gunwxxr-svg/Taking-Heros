package com.outfit7.talkingtom.food;

import android.graphics.Bitmap;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class FoodOfferReward {
    private final int amount;
    private final Bitmap appIcon;
    private final String offerProviderId;
    private final boolean showBubble;

    public FoodOfferReward(String offerProviderId, int amount, boolean showBubble) {
        this(offerProviderId, amount, showBubble, null);
    }

    public FoodOfferReward(String offerProviderId, int amount, Bitmap appIcon) {
        this(offerProviderId, amount, false, appIcon);
    }

    public FoodOfferReward(String offerProviderId, int amount, boolean showBubble, Bitmap appIcon) {
        this.offerProviderId = offerProviderId;
        this.amount = amount;
        this.showBubble = showBubble;
        this.appIcon = appIcon;
    }

    public String getOfferProviderId() {
        return this.offerProviderId;
    }

    public int getAmount() {
        return this.amount;
    }

    public boolean isShowBubble() {
        return this.showBubble;
    }

    public Bitmap getAppIcon() {
        return this.appIcon;
    }

    public String toString() {
        return "FoodOfferReward [offerProviderId=" + this.offerProviderId + ", amount=" + this.amount + ", showBubble=" + this.showBubble + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
