package com.outfit7.talkingfriends.vca;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class VcaReceipt {
    private Long id;
    private String receiptData;

    public VcaReceipt() {
    }

    public VcaReceipt(String receiptData) {
        this(null, receiptData);
    }

    public VcaReceipt(Long id, String receiptData) {
        this.id = id;
        this.receiptData = receiptData;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReceiptData() {
        return this.receiptData;
    }

    public void setReceiptData(String receiptData) {
        this.receiptData = receiptData;
    }

    public String toString() {
        return "VcaReceipt [id=" + this.id + ", receiptData=" + this.receiptData + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
