package com.outfit7.talkingtom.food;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;

/* JADX INFO: loaded from: classes2.dex */
public class FoodPackReward {
    private final String bonusId;
    private final FoodPack foodPack;
    private final PurchaseStateChangeData purchaseData;
    private final String receiptData;

    public FoodPackReward(FoodPack foodPack, String receiptData, PurchaseStateChangeData purchaseData) {
        this(foodPack, receiptData, purchaseData, null);
    }

    public FoodPackReward(FoodPack foodPack, String receiptData, PurchaseStateChangeData purchaseData, String bonusId) {
        Preconditions.checkNotNull(foodPack, "foodPack must not be null");
        this.foodPack = foodPack;
        this.receiptData = receiptData;
        this.purchaseData = purchaseData;
        this.bonusId = bonusId;
    }

    public FoodPack getFoodPack() {
        return this.foodPack;
    }

    public String getReceiptData() {
        return this.receiptData;
    }

    public PurchaseStateChangeData getPurchaseData() {
        return this.purchaseData;
    }

    public String getBonusId() {
        return this.bonusId;
    }

    public String toString() {
        return "FoodPackReward [foodPack=" + this.foodPack + ", receiptData=" + this.receiptData + ", purchaseData=" + this.purchaseData + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
