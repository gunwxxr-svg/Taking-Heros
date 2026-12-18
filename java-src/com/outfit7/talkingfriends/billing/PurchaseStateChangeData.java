package com.outfit7.talkingfriends.billing;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class PurchaseStateChangeData {
    private String developerPayload;
    private String itemId;
    private boolean justRestore;
    private String orderId;
    private PurchaseManager.PurchaseState purchaseState;
    private long purchaseTime;
    private String purchaseToken;
    private int quantity;

    public PurchaseStateChangeData() {
    }

    public PurchaseStateChangeData(String orderId, PurchaseManager.PurchaseState purchaseState, String itemId, int quantity, long purchaseTime, String developerPayload, boolean justRestore) {
        this(orderId, purchaseState, itemId, quantity, purchaseTime, developerPayload, justRestore, null);
    }

    public PurchaseStateChangeData(String orderId, PurchaseManager.PurchaseState purchaseState, String itemId, int quantity, long purchaseTime, String developerPayload, boolean justRestore, String purchaseToken) {
        this(orderId, purchaseState, itemId, quantity, purchaseTime, developerPayload, justRestore, purchaseToken, Double.NaN, Double.NaN);
    }

    public PurchaseStateChangeData(String orderId, PurchaseManager.PurchaseState purchaseState, String itemId, int quantity, long purchaseTime, String developerPayload, boolean justRestore, String purchaseToken, double moneySpentInRequestedApp, double moneySpentInAllApps) {
        this.orderId = orderId;
        this.purchaseState = purchaseState;
        this.itemId = itemId;
        this.quantity = quantity;
        this.purchaseTime = purchaseTime;
        this.developerPayload = developerPayload;
        this.justRestore = justRestore;
        this.purchaseToken = purchaseToken;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public PurchaseManager.PurchaseState getPurchaseState() {
        return this.purchaseState;
    }

    public void setPurchaseState(PurchaseManager.PurchaseState purchaseState) {
        this.purchaseState = purchaseState;
    }

    public String getItemId() {
        return this.itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public long getPurchaseTime() {
        return this.purchaseTime;
    }

    public void setPurchaseTime(long purchaseTime) {
        this.purchaseTime = purchaseTime;
    }

    public String getDeveloperPayload() {
        return this.developerPayload;
    }

    public void setDeveloperPayload(String developerPayload) {
        this.developerPayload = developerPayload;
    }

    public boolean getJustRestore() {
        return this.justRestore;
    }

    public String getPurchaseToken() {
        return this.purchaseToken;
    }

    public String toString() {
        return "PurchaseStateChangeData [orderId=" + this.orderId + ", purchaseState=" + this.purchaseState + ", itemId=" + this.itemId + ", quantity=" + this.quantity + ", purchaseTime=" + this.purchaseTime + ", developerPayload=" + this.developerPayload + ", justRestore=" + this.justRestore + ", purchaseToken=" + this.purchaseToken + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
