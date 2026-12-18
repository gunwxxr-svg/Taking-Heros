package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.utility.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Trampoline {
    private static final String FIELD_MAXIMUM_PAGE_LOAD_WAIT_TIME_IN_SECONDS = "maximum_page_load_wait_time_in_seconds";
    private static final String FIELD_MYCDN_RELPATH = "mycdn_relpath";
    private static final String FIELD_MYCDN_URL = "mycdn_url";
    private static final String FIELD_NONSSL_CDN_URL = "nonssl_cdn_url";
    private static final String FIELD_OFFER_SKIN_PATH = "offer_skin_path";
    private static final String FIELD_OFFER_TITLE = "offer_title";
    private static final String FIELD_PAGE_LOAD_JS = "page_load_js";
    private static final String FIELD_PLAYER_APPLICATION_ORIGIN = "player_application_origin";
    private static final String FIELD_PLAYER_NONSSL_URL = "player_nonssl_url";
    private static final String FIELD_PLAYER_SSL_URL = "player_ssl_url";
    private static final String FIELD_PROBABILITY_OF_DURATION_UPDATE = "probability_of_duration_update";
    private static final String FIELD_REWARD_ID = "reward_id";
    private static final String FIELD_REWARD_QUANTITY = "reward_quantity";
    private static final String FIELD_REWARD_TEXT = "reward_text";
    private static final String FIELD_REWARD_TIMESTAMP = "reward_timestamp";
    private static final String FIELD_REWARD_TOKEN = "reward_token";
    private static final String FIELD_TOKEN = "token";
    private static final String FIELD_TRACKING_IMPRESSION_HTML = "tracking_impression_html";
    private static final String FIELD_URLS = "urls";
    private static final String FIELD_VIEWING_ID = "viewing_id";
    private static final String FIELD_VISIT_LENGTH = "visit_length";
    public final int maxPageLoadTimeSec;
    public final String mycdnRelpath;
    public final String mycdnUrl;
    public final String nonsslCdnUrl;
    public final String offerSkinPath;
    public final String offerTitle;
    public final PageLoadJS pageLoadJS;
    public final String playerApplicationOrigin;
    public final String playerNonsslUrl;
    public final String playerSslUrl;
    public final float probabilityOfDurationUpdate;
    public final int rewardId;
    public final int rewardQuantity;
    public final String rewardText;
    public final String rewardTimestamp;
    public final String rewardToken;
    public final String token;
    public final String trackingImpressingHtml;
    public final List<String> urls;
    public final String viewingId;
    public final int visitLength;

    public static Trampoline fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        String strOptString = Utils.optString(jSONObject, FIELD_MYCDN_URL);
        String strOptString2 = Utils.optString(jSONObject, FIELD_NONSSL_CDN_URL);
        String strOptString3 = Utils.optString(jSONObject, FIELD_PLAYER_NONSSL_URL);
        String strOptString4 = Utils.optString(jSONObject, FIELD_PLAYER_SSL_URL);
        String strOptString5 = Utils.optString(jSONObject, FIELD_MYCDN_RELPATH);
        String strOptString6 = Utils.optString(jSONObject, FIELD_OFFER_SKIN_PATH);
        String strOptString7 = jSONObject.optString("viewing_id");
        String strOptString8 = Utils.optString(jSONObject, "token");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.getString(i));
            }
        }
        return new Trampoline(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, arrayList, PageLoadJS.fromJson(Utils.optString(jSONObject, FIELD_PAGE_LOAD_JS)), jSONObject.optInt(FIELD_VISIT_LENGTH), Utils.optString(jSONObject, FIELD_OFFER_TITLE), jSONObject.optInt(FIELD_MAXIMUM_PAGE_LOAD_WAIT_TIME_IN_SECONDS), jSONObject.optInt("reward_id"), jSONObject.optInt(FIELD_REWARD_QUANTITY), Utils.optString(jSONObject, FIELD_REWARD_TEXT), Utils.optString(jSONObject, FIELD_REWARD_TIMESTAMP), Utils.optString(jSONObject, "reward_token"), Utils.optString(jSONObject, FIELD_PLAYER_APPLICATION_ORIGIN), (float) jSONObject.optDouble(FIELD_PROBABILITY_OF_DURATION_UPDATE, -1.0d), Utils.optString(jSONObject, FIELD_TRACKING_IMPRESSION_HTML));
    }

    public Trampoline(String mycdnUrl, String nonsslCdnUrl, String playerNonsslUrl, String playerSslUrl, String mycdnRelpath, String offerSkinPath, String viewingId, String token, List<String> urls, PageLoadJS pageLoadJS, int visitLength, String offerTitle, int maxPageLoadTimeSec, int rewardId, int rewardQuantity, String rewardText, String rewardTimestamp, String rewardToken, String playerApplicationOrigin, float probabilityOfDurationUpdate, String trackingImpressingHtml) {
        this.mycdnUrl = mycdnUrl;
        this.nonsslCdnUrl = nonsslCdnUrl;
        this.playerNonsslUrl = playerNonsslUrl;
        this.playerSslUrl = playerSslUrl;
        this.mycdnRelpath = mycdnRelpath;
        this.offerSkinPath = offerSkinPath;
        this.viewingId = viewingId;
        this.token = token;
        this.urls = urls;
        this.pageLoadJS = pageLoadJS;
        this.visitLength = visitLength;
        this.offerTitle = offerTitle;
        this.maxPageLoadTimeSec = maxPageLoadTimeSec;
        this.rewardId = rewardId;
        this.rewardQuantity = rewardQuantity;
        this.rewardText = rewardText;
        this.rewardTimestamp = rewardTimestamp;
        this.rewardToken = rewardToken;
        this.playerApplicationOrigin = playerApplicationOrigin;
        this.probabilityOfDurationUpdate = probabilityOfDurationUpdate;
        this.trackingImpressingHtml = trackingImpressingHtml;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class PageLoadJS {
        private static final String FIELD_JS = "js";
        private static final String FIELD_MAP = "map";
        public final List<String> js;
        public final Map<Integer, Integer> map;

        public static PageLoadJS fromJson(String jsonString) throws JSONException {
            if (jsonString == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(jsonString);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FIELD_JS);
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i));
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(FIELD_MAP);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(Integer.valueOf(next), Integer.valueOf(jSONObjectOptJSONObject.getInt(next)));
            }
            return new PageLoadJS(arrayList, map);
        }

        public PageLoadJS(List<String> js, Map<Integer, Integer> map) {
            if (js == null) {
                this.js = new ArrayList();
            } else {
                this.js = js;
            }
            if (map == null) {
                this.map = new HashMap();
            } else {
                this.map = map;
            }
        }
    }
}
