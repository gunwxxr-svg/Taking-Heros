package com.outfit7.talkingfriends.vca;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class VcaBalanceChangeEvent {
    private final int balance;
    private final int oldBalance;

    public VcaBalanceChangeEvent(int balance, int oldBalance) {
        this.balance = balance;
        this.oldBalance = oldBalance;
    }

    public int getBalance() {
        return this.balance;
    }

    public int getOldBalance() {
        return this.oldBalance;
    }

    public String toString() {
        return "VcaBalanceChangeEvent [balance=" + this.balance + ", oldBalance=" + this.oldBalance + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
