package com.outfit7.talkingtom.food.db;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.repackaged.com.google.gson.annotations.SerializedName;
import com.outfit7.talkingfriends.vca.VcaTransaction;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class FoodSendData implements NonObfuscatable {
    private final Collection<String> receipts;

    @SerializedName("tlogs")
    private final Collection<VcaTransaction> transactions;

    public FoodSendData(Collection<String> receipts, Collection<VcaTransaction> transactions) {
        this.receipts = receipts;
        this.transactions = transactions;
    }

    public Collection<String> getReceipts() {
        return this.receipts;
    }

    public Collection<VcaTransaction> getTransactions() {
        return this.transactions;
    }

    public String toString() {
        return "FoodSendData [receipts=" + this.receipts + ", transactions=" + this.transactions + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
