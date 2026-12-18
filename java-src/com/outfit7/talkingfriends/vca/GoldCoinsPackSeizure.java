package com.outfit7.talkingfriends.vca;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;

/* JADX INFO: loaded from: classes3.dex */
public class GoldCoinsPackSeizure {
    private final GoldCoinsPack goldCoinsPack;
    private final PurchaseStateChangeData purchaseData;
    private final String receiptData;

    public GoldCoinsPackSeizure(GoldCoinsPack goldCoinsPack, String receiptData, PurchaseStateChangeData purchaseData) {
        this.goldCoinsPack = goldCoinsPack;
        this.receiptData = receiptData;
        this.purchaseData = purchaseData;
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

    public String toString() {
        return "GoldCoinsPackSeizure [goldCoinsPack=" + this.goldCoinsPack + ", receiptData=" + this.receiptData + ", purchaseData=" + this.purchaseData + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
