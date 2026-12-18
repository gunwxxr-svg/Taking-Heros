package com.outfit7.talkingtom.food;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.util.NonObfuscatable;

/* JADX INFO: loaded from: classes.dex */
public class FoodState implements NonObfuscatable {
    private int number;
    private boolean pushRewarded;

    public FoodState() {
    }

    public FoodState(FoodState state) {
        this(state.getNumber(), state.isPushRewarded());
    }

    public FoodState(int balance, boolean pushRewarded) {
        this.number = balance;
        this.pushRewarded = pushRewarded;
    }

    void changeNumber(int amount) {
        this.number += amount;
    }

    public int getNumber() {
        return this.number;
    }

    public boolean isPushRewarded() {
        return this.pushRewarded;
    }

    void setPushRewarded(boolean pushRewarded) {
        this.pushRewarded = pushRewarded;
    }

    public String toString() {
        return "FoodState [number=" + this.number + ", pushRewarded=" + this.pushRewarded + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
