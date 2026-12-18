package com.outfit7.talkingtom.food;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;

/* JADX INFO: loaded from: classes4.dex */
public class FoodPackSeizure {
    private final FoodPack foodPack;
    private final PurchaseStateChangeData purchaseData;
    private final String receiptData;

    public FoodPackSeizure(FoodPack foodPack, String receiptData, PurchaseStateChangeData purchaseData) {
        Preconditions.checkNotNull(foodPack, "foodPack must not be null");
        this.foodPack = foodPack;
        this.receiptData = receiptData;
        this.purchaseData = purchaseData;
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

    public String toString() {
        return "FoodPackSeizure [foodPack=" + this.foodPack + ", receiptData=" + this.receiptData + ", purchaseData=" + this.purchaseData + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
