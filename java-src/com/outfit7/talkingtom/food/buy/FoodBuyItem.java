package com.outfit7.talkingtom.food.buy;

import android.net.Uri;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.talkingtom.food.FoodPack;

/* JADX INFO: loaded from: classes.dex */
public class FoodBuyItem {
    private final Integer amount;
    private final String amountText;
    private final Uri clickUrl;
    private final FoodPack pack;
    private final String payload;
    private final String price;

    public FoodBuyItem(String price, Integer amount, FoodPack pack, String amountText) {
        this(price, amount, pack, null, amountText);
    }

    public FoodBuyItem(String price, Integer amount, FoodPack pack, Uri clickUrl, String amountText) {
        this(price, amount, pack, clickUrl, null, amountText);
    }

    public FoodBuyItem(String price, Integer amount, FoodPack pack, Uri clickUrl, String payload, String amountText) {
        this.price = price;
        this.amount = amount;
        this.pack = pack;
        this.clickUrl = clickUrl;
        this.payload = payload;
        this.amountText = amountText;
    }

    public String getPrice() {
        return this.price;
    }

    public Integer getAmount() {
        return this.amount;
    }

    public FoodPack getPack() {
        return this.pack;
    }

    public Uri getClickUrl() {
        return this.clickUrl;
    }

    public String getPayload() {
        return this.payload;
    }

    public String getAmountText() {
        return this.amountText;
    }

    public String toString() {
        return "FoodBuyItem [price=" + this.price + ", amount=" + this.amount + ", pack=" + this.pack + ", clickUrl=" + this.clickUrl + ", payload=" + this.payload + ", amountText=" + this.amountText + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
