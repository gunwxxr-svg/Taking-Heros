package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.utility.Utils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class WebTrafficObject {
    private static final String FIELD_COMPLETION_URL = "completion_url";
    private static final String FIELD_MAXIMUM_VISIT_TIME_IN_SECONDS = "maximum_page_load_wait_time_in_seconds";
    private static final String FIELD_MINIMUM_VISIT_TIME_IN_SECONDS = "minimum_visit_time_in_seconds";
    private static final String FIELD_REWARD_TOKEN = "reward_token";
    private static final String FIELD_TOKEN = "token";
    private static final String FIELD_URLS = "urls";
    private static final String FIELD_VIEWING_ID = "viewing_id";
    public final String completionUrl;
    public final int maximumPageLoadWaitTimeInSeconds;
    public final int minimumVisitTimeInSeconds;
    public final String rewardToken;
    public final String token;
    public final List<WebTrafficURL> urls;
    public final String viewingId;

    public static WebTrafficObject fromJson(String jsonString) throws JSONException {
        if (jsonString == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(jsonString);
        String strOptString = Utils.optString(jSONObject, FIELD_COMPLETION_URL);
        String strOptString2 = Utils.optString(jSONObject, "viewing_id");
        int iOptInt = jSONObject.optInt(FIELD_MINIMUM_VISIT_TIME_IN_SECONDS);
        int iOptInt2 = jSONObject.optInt(FIELD_MAXIMUM_VISIT_TIME_IN_SECONDS);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(WebTrafficURL.fromJson(jSONArrayOptJSONArray.getString(i)));
            }
        }
        return new WebTrafficObject(strOptString, strOptString2, iOptInt, iOptInt2, arrayList, Utils.optString(jSONObject, "reward_token"), Utils.optString(jSONObject, "token"));
    }

    public WebTrafficObject(String completionUrl, String viewingId, int minimumVisitTimeInSeconds, int maximumPageLoadWaitTimeInSeconds, List<WebTrafficURL> urls, String rewardToken, String token) {
        this.completionUrl = completionUrl;
        this.viewingId = viewingId;
        this.minimumVisitTimeInSeconds = minimumVisitTimeInSeconds;
        this.maximumPageLoadWaitTimeInSeconds = maximumPageLoadWaitTimeInSeconds;
        this.urls = urls;
        this.rewardToken = rewardToken;
        this.token = token;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class WebTrafficURL {
        public final List<String> onPageLoadJS;
        public final String url;

        public static WebTrafficURL fromJson(String jsonString) throws JSONException {
            if (jsonString == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(jsonString);
            String strOptString = Utils.optString(jSONObject, "url");
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("on_page_load_js");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i));
                }
            }
            return new WebTrafficURL(strOptString, arrayList);
        }

        public WebTrafficURL(String url, List<String> onPageLoad) {
            this.url = url;
            this.onPageLoadJS = onPageLoad;
        }
    }
}
