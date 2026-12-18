package com.outfit7.talkingfriends.vca;

import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.repackaged.com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class VcaTransaction implements NonObfuscatable {
    public static final String TYPE_CLIMBER_GOT_GOLD_COINS = "climberGotCoins";
    public static final String TYPE_LOCKED_ADDON_AT_FULL_PRICE = "addon-lf";
    public static final String TYPE_LOCKED_ADDON_AT_RECYCLED_PRICE = "addon-l";
    public static final String TYPE_PURCHASE_ADDON_AT_FULL_PRICE = "addon-p";
    public static final String TYPE_PURCHASE_ADDON_WITH_DISCOUNT = "addon-d";
    public static final String TYPE_PURCHASE_GOLD_COINS = "gc";
    public static final String TYPE_RECYCLE_ADDON_AT_FULL_PRICE = "addon-rf";
    public static final String TYPE_RECYCLE_ADDON_AT_RECYCLED_PRICE = "addon-r";
    public static final String TYPE_TAPTAP_GOT_GOLD_COINS = "taptapGotCoins";
    private Integer balance;
    private transient Long id;
    private int price;

    @SerializedName(CampaignEx.JSON_KEY_ST_TS)
    private long timestamp;
    private String type;

    @SerializedName("id")
    private String vcaId;

    public VcaTransaction() {
    }

    public VcaTransaction(String vcaId, String type, int price, Integer balance) {
        this(null, vcaId, type, price, balance, System.currentTimeMillis());
    }

    public VcaTransaction(Long id, String vcaId, String type, int price, Integer balance, long timestamp) {
        this.id = id;
        this.vcaId = vcaId;
        this.type = type;
        this.price = price;
        this.balance = balance;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVcaId() {
        return this.vcaId;
    }

    public void setVcaId(String vcaId) {
        this.vcaId = vcaId;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getBalance() {
        return this.balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    public String toString() {
        return "VcaTransaction [vcaId=" + this.vcaId + ", type=" + this.type + ", price=" + this.price + ", balance=" + this.balance + ", timestamp=" + this.timestamp + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
