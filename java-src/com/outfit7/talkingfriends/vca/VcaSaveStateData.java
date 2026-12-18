package com.outfit7.talkingfriends.vca;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.repackaged.com.google.gson.annotations.SerializedName;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class VcaSaveStateData implements NonObfuscatable {

    @SerializedName(BigQueryCommonEventParams.EventId.AddOns)
    private final Collection<String> addOns;
    private final Collection<String> receipts;

    @SerializedName("tlogs")
    private final Collection<VcaTransaction> transactions;

    /* JADX INFO: loaded from: classes4.dex */
    public enum SaveMode {
        UPDATE,
        ADJUSTED
    }

    public VcaSaveStateData(Collection<String> addOns, Collection<String> receipts, Collection<VcaTransaction> transactions) {
        this.addOns = addOns;
        this.receipts = receipts;
        this.transactions = transactions;
    }

    public Collection<String> getAddOns() {
        return this.addOns;
    }

    public Collection<String> getReceipts() {
        return this.receipts;
    }

    public Collection<VcaTransaction> getTransactions() {
        return this.transactions;
    }

    public String toString() {
        return "VcaSaveStateData [addOns=" + this.addOns + ", receipts=" + this.receipts + ", transactions=" + this.transactions + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
