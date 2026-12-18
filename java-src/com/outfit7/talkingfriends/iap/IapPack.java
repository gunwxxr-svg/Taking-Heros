package com.outfit7.talkingfriends.iap;

import com.ironsource.sdk.constants.Constants;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class IapPack {
    private String clickUrl;
    private String id;
    private Map<String, IapPackItem> itemMap;
    private String payload;
    private String price;

    public IapPack() {
    }

    public IapPack(String id, Map<String, IapPackItem> itemMap, String price, String clickUrl, String payload) {
        this.id = id;
        this.itemMap = itemMap;
        this.price = price;
        this.clickUrl = clickUrl;
        this.payload = payload;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Map<String, IapPackItem> getItemMap() {
        return this.itemMap;
    }

    public void setItemMap(Map<String, IapPackItem> items) {
        this.itemMap = items;
    }

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getClickUrl() {
        return this.clickUrl;
    }

    public void setClickUrl(String clickUrl) {
        this.clickUrl = clickUrl;
    }

    public String getPayload() {
        return this.payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public String toString() {
        return "IapPack [id=" + this.id + ", itemMap=" + this.itemMap + ", price=" + this.price + ", clickUrl=" + this.clickUrl + ", payload=" + this.payload + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
