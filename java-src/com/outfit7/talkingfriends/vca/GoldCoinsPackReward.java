package com.outfit7.talkingfriends.vca;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;

/* JADX INFO: loaded from: classes4.dex */
public class GoldCoinsPackReward {
    private final String bonusId;
    private final GoldCoinsPack goldCoinsPack;
    private final PurchaseStateChangeData purchaseData;
    private final String receiptData;

    public GoldCoinsPackReward(GoldCoinsPack goldCoinsPack, String receiptData, PurchaseStateChangeData purchaseData) {
        this(goldCoinsPack, receiptData, purchaseData, null);
    }

    public GoldCoinsPackReward(GoldCoinsPack goldCoinsPack, String receiptData, PurchaseStateChangeData purchaseData, String bonusId) {
        this.goldCoinsPack = goldCoinsPack;
        this.receiptData = receiptData;
        this.purchaseData = purchaseData;
        this.bonusId = bonusId;
    }

    public GoldCoinsPack getGoldCoinsPack() {
        return this.goldCoinsPack;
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
        return "GoldCoinsPackReward [goldCoinsPack=" + this.goldCoinsPack + ", receiptData=" + this.receiptData + ", purchaseData=" + this.purchaseData + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
