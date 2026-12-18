package com.outfit7.talkingfriends.iap;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class IapPackItem {
    private int amount;
    private String amountText;
    private String name;

    public IapPackItem() {
    }

    public IapPackItem(String name, int amount, String amountText) {
        this.name = name;
        this.amount = amount;
        this.amountText = amountText;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAmount() {
        return this.amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getAmountText() {
        return this.amountText;
    }

    public void setAmountText(String amountText) {
        this.amountText = amountText;
    }

    public String toString() {
        return "IapPackItem [name=" + this.name + ", amount=" + this.amount + ", amountText=" + this.amountText + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
