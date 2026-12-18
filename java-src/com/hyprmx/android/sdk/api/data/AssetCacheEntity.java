package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.utility.Utils;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AssetCacheEntity {
    private static final String FIELD_ASSET_CACHING_FAILURES = "AssetCachingFailures";
    private static final String FIELD_ASSET_URL = "Asset_URL";
    private static final String FIELD_CACHE_COMPLETE = "CacheComplete";
    private static final String FIELD_LAST_CACHE_DATE = "LastCacheDate";
    private static final String FIELD_LENGTH = "Length";
    private static final String FIELD_PRELOADED_OFFERS = "PreloadedOffers";
    public String assetUrl;
    public String lastCacheDate;
    public long length;
    public int assetCachingFailures = 0;
    public boolean cacheComplete = false;
    public HashSet<String> offersToPreloadIdSet = new HashSet<>(3);

    public static AssetCacheEntity fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        AssetCacheEntity assetCacheEntity = new AssetCacheEntity();
        assetCacheEntity.length = jSONObject.optLong(FIELD_LENGTH);
        assetCacheEntity.assetCachingFailures = jSONObject.optInt(FIELD_ASSET_CACHING_FAILURES);
        assetCacheEntity.lastCacheDate = Utils.optString(jSONObject, FIELD_LAST_CACHE_DATE);
        assetCacheEntity.cacheComplete = jSONObject.optBoolean(FIELD_CACHE_COMPLETE);
        assetCacheEntity.assetUrl = Utils.optString(jSONObject, FIELD_ASSET_URL);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FIELD_PRELOADED_OFFERS);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                assetCacheEntity.offersToPreloadIdSet.add(jSONArrayOptJSONArray.getString(i));
            }
        }
        return assetCacheEntity;
    }

    public static JSONObject toJson(AssetCacheEntity asset) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(FIELD_LENGTH, asset.length);
        jSONObject.put(FIELD_ASSET_CACHING_FAILURES, asset.assetCachingFailures);
        jSONObject.put(FIELD_LAST_CACHE_DATE, asset.lastCacheDate);
        jSONObject.put(FIELD_CACHE_COMPLETE, asset.cacheComplete);
        jSONObject.put(FIELD_ASSET_URL, asset.assetUrl);
        jSONObject.put(FIELD_PRELOADED_OFFERS, JSONObject.wrap(asset.offersToPreloadIdSet));
        return jSONObject;
    }
}
