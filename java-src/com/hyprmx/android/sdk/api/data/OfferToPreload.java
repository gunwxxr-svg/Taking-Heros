package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.utility.Utils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class OfferToPreload {
    private static final String FIELD_DIRECTIVE = "directive";
    private static final String FIELD_ID = "id";
    private static final String FIELD_RELAY_VAST_TAG_FOR_CATALOG_FRAME = "relay_vast_tag_for_catalog_frame";
    private static final String FIELD_RELAY_VAST_TAG_FOR_OFFERS_AVAILABLE = "relay_vast_tag_for_offers_available";
    private static final String FIELD_REPORT_CACHED_ASSETS = "report_cached_assets";
    private static final String FIELD_VAST_TAG_URL = "vast_tag_url";
    public final String directive;
    public final String id;
    public boolean relayForCatalogFrame;
    public boolean relayForOffersAvailable;
    public final boolean reportCachedAssets;
    public final String vastTagUrl;

    public static OfferToPreload fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        return new OfferToPreload(Utils.optString(jSONObject, "id"), Utils.optString(jSONObject, FIELD_VAST_TAG_URL), Utils.optString(jSONObject, FIELD_DIRECTIVE), jSONObject.optBoolean("report_cached_assets"), jSONObject.optBoolean("relay_vast_tag_for_offers_available"), jSONObject.optBoolean("relay_vast_tag_for_catalog_frame"));
    }

    public OfferToPreload(String id, String tagUrl, String directive) {
        this(id, tagUrl, directive, false, false, false);
    }

    public OfferToPreload(String id, String vastTagUrl, String directive, boolean reportCachedAssets, boolean relayForOffersAvailable, boolean relayForCatalogFrame) {
        this.id = id;
        this.vastTagUrl = vastTagUrl;
        this.directive = directive;
        this.reportCachedAssets = reportCachedAssets;
        this.relayForOffersAvailable = relayForOffersAvailable;
        this.relayForCatalogFrame = relayForCatalogFrame;
    }
}
