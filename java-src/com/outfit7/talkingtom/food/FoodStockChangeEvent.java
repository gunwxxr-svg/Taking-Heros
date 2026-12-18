package com.outfit7.talkingtom.food;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class FoodStockChangeEvent {
    private final int number;
    private final int oldNumber;

    public FoodStockChangeEvent(int number, int oldNumber) {
        this.number = number;
        this.oldNumber = oldNumber;
    }

    public int getNumber() {
        return this.number;
    }

    public int getOldNumber() {
        return this.oldNumber;
    }

    public String toString() {
        return "FoodStockChangeEvent [number=" + this.number + ", oldNumber=" + this.oldNumber + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
