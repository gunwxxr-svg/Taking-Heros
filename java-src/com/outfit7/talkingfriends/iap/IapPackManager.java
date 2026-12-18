package com.outfit7.talkingfriends.iap;

import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.talkingfriends.MainProxy;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class IapPackManager {
    private static final String TAG = IapPackManager.class.getName();
    private final MainProxy context;
    private Map<String, IapPack> iapPackMap;

    public IapPackManager(MainProxy context) {
        this.context = context;
        Preconditions.checkNotNull(context, "context must not be null");
    }

    public void setup() {
        try {
            this.iapPackMap = unmarshallIapPacks();
        } catch (Exception e) {
            Logger.error(TAG, "Cannot unmarshall IAP packs", (Throwable) e);
        }
    }

    private Map<String, IapPack> unmarshallIapPacks() throws Exception {
        String iapPacksJson = GridManager.getIapuPacks(this.context);
        if (iapPacksJson == null) {
            return null;
        }
        JSONArray iapPackArr = new JSONArray(iapPacksJson);
        Map<String, IapPack> iapPacks = new LinkedHashMap<>();
        for (int i = 0; i < iapPackArr.length(); i++) {
            try {
                JSONObject packObj = iapPackArr.getJSONObject(i);
                String id = packObj.getString("id");
                String price = packObj.optString("price", "0");
                if (packObj.has("priceUSD")) {
                    price = packObj.getString("priceUSD");
                }
                String clickUrl = packObj.optString(BrandSafetyEvent.e, null);
                String payload = packObj.optString("payload", null);
                JSONArray itemArr = RESTClient.JSONArrayOrJSONObjectToJSONArray(packObj, "items");
                Map<String, IapPackItem> items = new LinkedHashMap<>(itemArr.length());
                for (int j = 0; j < itemArr.length(); j++) {
                    try {
                        JSONObject itemObj = itemArr.getJSONObject(j);
                        String name = itemObj.getString("name");
                        int amount = itemObj.getInt("amount");
                        String amountText = null;
                        if (itemObj.has("amountText")) {
                            amountText = itemObj.getString("amountText");
                        }
                        IapPackItem item = new IapPackItem(name, amount, amountText);
                        items.put(name, item);
                    } catch (Exception e) {
                        Logger.error(TAG, "Cannot unmarshall IAP pack " + id + " item #" + i, (Throwable) e);
                    }
                }
                if (items.isEmpty()) {
                    Logger.warning(TAG, "IAP pack " + id + " has no items");
                } else {
                    IapPack iapPack = new IapPack(id, items, price, clickUrl, payload);
                    iapPacks.put(id, iapPack);
                }
            } catch (Exception e2) {
                Logger.error(TAG, "Cannot unmarshall IAP pack #" + i, (Throwable) e2);
            }
        }
        if (iapPacks.isEmpty()) {
            Logger.warning(TAG, "No valid IAP packs found");
            return null;
        }
        return iapPacks;
    }

    public String getPrice(String iapPackId) {
        Preconditions.checkState(isReady(), "Not ready");
        IapPack pack = this.iapPackMap.get(iapPackId);
        if (pack == null) {
            return null;
        }
        if (this.context.getPurchaseManager() != null && this.context.getPurchaseManager().getPrice(iapPackId) != null) {
            return this.context.getPurchaseManager().getPrice(iapPackId);
        }
        return pack.getPrice();
    }

    public String getClickUrl(String iapPackId) {
        Preconditions.checkState(isReady(), "Not ready");
        IapPack pack = this.iapPackMap.get(iapPackId);
        if (pack == null) {
            return null;
        }
        return pack.getClickUrl();
    }

    public String getPayload(String iapPackId) {
        Preconditions.checkState(isReady(), "Not ready");
        IapPack pack = this.iapPackMap.get(iapPackId);
        if (pack == null) {
            return null;
        }
        return pack.getPayload();
    }

    public Integer getAmount(String iapPackId, String itemId) {
        Preconditions.checkState(isReady(), "Not ready");
        IapPack pack = this.iapPackMap.get(iapPackId);
        if (pack == null) {
            return null;
        }
        return getAmount(pack, itemId);
    }

    public Integer getAmount(IapPack pack, String itemId) {
        Preconditions.checkState(isReady(), "Not ready");
        IapPackItem item = pack.getItemMap().get(itemId);
        if (item == null) {
            return null;
        }
        return Integer.valueOf(item.getAmount());
    }

    public String getAmountText(String iapPackId, String itemId) {
        Preconditions.checkState(isReady(), "Not ready");
        IapPack pack = this.iapPackMap.get(iapPackId);
        if (pack == null) {
            return null;
        }
        return getAmountText(pack, itemId);
    }

    public String getAmountText(IapPack pack, String itemId) {
        Preconditions.checkState(isReady(), "Not ready");
        IapPackItem item = pack.getItemMap().get(itemId);
        if (item == null) {
            return null;
        }
        return item.getAmountText();
    }

    public boolean isReady() {
        return this.iapPackMap != null;
    }

    public Map<String, IapPack> getIapPackMap() {
        if (this.iapPackMap == null) {
            return null;
        }
        return Collections.unmodifiableMap(this.iapPackMap);
    }
}
