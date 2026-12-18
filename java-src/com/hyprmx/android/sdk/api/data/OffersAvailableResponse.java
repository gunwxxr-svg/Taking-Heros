package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.ApiHelperImpl;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXProperties;
import com.hyprmx.android.sdk.utility.Utils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class OffersAvailableResponse {
    private static final String FIELD_ERROR_REPORTING_ENDPOINT = "error_reporting_endpoint";
    private static final String FIELD_ERROR_SEVERITY_LEVEL = "error_severity_level";
    private static final String FIELD_INVENTORY_CACHE_TIMEOUT = "inventory_cache_timeout_in_seconds";
    private static final String FIELD_OFFERS_AVAILABLE = "offers_available";
    private static final String FIELD_OFFERS_TO_PRELOAD = "offers_to_preload";
    private static final String FIELD_REQUIRED_INFORMATION = "required_information";
    private static final String FIELD_TRACKING_URL = "tracking_url";
    private static final String FIELD_UI_COMPONENTS = "ui_components";
    public final String errorReportingEndpoint;
    public final int errorSeverityLevel;
    public final boolean hasLoadingScreen;
    public final boolean hasRequiredInformation;
    public final int inventoryCacheTimeoutInSecs;
    public final List<Offer> offers;
    public final List<OfferToPreload> offersToPreload;
    public final List<Requirement> requiredInformation;
    public String trackingUrl;
    public final UiComponents uiComponents;

    public static OffersAvailableResponse fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FIELD_OFFERS_AVAILABLE);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(Offer.fromJson(jSONArrayOptJSONArray.get(i).toString()));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(FIELD_REQUIRED_INFORMATION);
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                arrayList2.add(Requirement.fromJson(jSONArrayOptJSONArray2.get(i2).toString()));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(FIELD_OFFERS_TO_PRELOAD);
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                arrayList3.add(OfferToPreload.fromJson(jSONArrayOptJSONArray3.get(i3).toString()));
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(FIELD_UI_COMPONENTS);
        UiComponents uiComponentsFromJson = null;
        if (jSONObjectOptJSONObject != null) {
            uiComponentsFromJson = UiComponents.fromJson(jSONObjectOptJSONObject.toString());
        }
        return new OffersAvailableResponse(arrayList, arrayList2, arrayList3, uiComponentsFromJson, jSONObject.optInt(FIELD_INVENTORY_CACHE_TIMEOUT, 600), jSONObject.optInt(FIELD_ERROR_SEVERITY_LEVEL), Utils.getValidatedUrlString(jSONObject, FIELD_ERROR_REPORTING_ENDPOINT, HyprMXProperties.getBaseUrl() + ApiHelperImpl.CLIENT_ERROR_CAPTURE_SERVER_PATH, DependencyHolder.getInstance().getApiHelper()), Utils.getValidatedUrlString(jSONObject, FIELD_TRACKING_URL, HyprMXProperties.getBaseUrl() + ApiHelperImpl.TRACKINGS, DependencyHolder.getInstance().getApiHelper()));
    }

    public OffersAvailableResponse(List<Offer> offers, List<Requirement> requiredInformation, List<OfferToPreload> offersToPreload, UiComponents uiComponents, int inventoryCacheTimeoutInSecs, int errorSeverityLevel, String errorReportingEndpoint) {
        this.offers = offers;
        this.requiredInformation = requiredInformation;
        this.offersToPreload = offersToPreload;
        this.uiComponents = uiComponents;
        this.inventoryCacheTimeoutInSecs = inventoryCacheTimeoutInSecs;
        this.errorSeverityLevel = errorSeverityLevel;
        this.errorReportingEndpoint = errorReportingEndpoint;
        this.hasRequiredInformation = requiredInformation != null && requiredInformation.size() > 0;
        this.hasLoadingScreen = (uiComponents == null || uiComponents.webLoadingScreen == null) ? false : true;
    }

    public OffersAvailableResponse(List<Offer> offers, List<Requirement> requiredInformation, List<OfferToPreload> offersToPreload, UiComponents uiComponents, int inventoryCacheTimeoutInSecs, int errorSeverityLevel, String errorReportingEndpoint, String trackingUrl) {
        this(offers, requiredInformation, offersToPreload, uiComponents, inventoryCacheTimeoutInSecs, errorSeverityLevel, errorReportingEndpoint);
        this.trackingUrl = trackingUrl;
    }

    public OffersAvailableResponse() {
        this(null, null, null, null, 0, 0, null, null);
    }

    public final void logRequiredInformation() {
        if (this.requiredInformation == null) {
            HyprMXLog.v("No requiredInformation");
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.requiredInformation.size()) {
                Requirement requirement = this.requiredInformation.get(i2);
                HyprMXLog.v("Requires " + requirement.name + " : " + requirement.type);
                i = i2 + 1;
            } else {
                return;
            }
        }
    }

    public final Offer getOffer() {
        if (this.offers == null || this.offers.size() <= 0) {
            return null;
        }
        return this.offers.get(0);
    }

    @Deprecated
    public static JSONObject toJson(OffersAvailableResponse offersAvailableResponse) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(Offer.toJson(offersAvailableResponse.getOffer()));
        jSONObject.put(FIELD_OFFERS_AVAILABLE, jSONArray);
        jSONObject.put(FIELD_REQUIRED_INFORMATION, offersAvailableResponse.requiredInformation);
        jSONObject.put(FIELD_OFFERS_TO_PRELOAD, offersAvailableResponse.offersToPreload);
        jSONObject.put(FIELD_UI_COMPONENTS, offersAvailableResponse.uiComponents);
        jSONObject.put(FIELD_INVENTORY_CACHE_TIMEOUT, offersAvailableResponse.inventoryCacheTimeoutInSecs);
        jSONObject.put(FIELD_ERROR_SEVERITY_LEVEL, offersAvailableResponse.errorSeverityLevel);
        jSONObject.put(FIELD_ERROR_REPORTING_ENDPOINT, offersAvailableResponse.errorReportingEndpoint);
        jSONObject.put(FIELD_TRACKING_URL, offersAvailableResponse.trackingUrl);
        return jSONObject;
    }
}
