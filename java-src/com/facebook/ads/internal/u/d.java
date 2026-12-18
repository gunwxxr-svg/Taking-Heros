package com.facebook.ads.internal.u;

import android.text.TextUtils;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static d a;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/u/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/u/d;-><clinit>()V");
            safedk_d_clinit_5ccb838e52d8e99c196bd605fc7611fb();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/u/d;-><clinit>()V");
        }
    }

    public static synchronized d a() {
        return a;
    }

    private f a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONArray("placements").getJSONObject(0);
        com.facebook.ads.internal.m.c cVar = new com.facebook.ads.internal.m.c(com.facebook.ads.internal.m.d.a(jSONObject2.getJSONObject("definition")), jSONObject2.optString("feature_config"), jSONObject2.optString("ad_reporting_config"));
        if (jSONObject2.has(CampaignUnit.JSON_KEY_ADS)) {
            JSONArray jSONArray = jSONObject2.getJSONArray(CampaignUnit.JSON_KEY_ADS);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                cVar.a(new com.facebook.ads.internal.m.a(jSONObject3.optString("adapter"), jSONObject3.optString("data_model_type"), jSONObject3.optJSONObject("data"), jSONObject3.optJSONArray("trackers")));
            }
        }
        return new f(cVar, jSONObject.optString("server_request_id"), jSONObject.optString("server_response"), jSONObject.optString("an_validation_uuid"));
    }

    private g b(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONArray("placements").getJSONObject(0);
            return new g(jSONObject.optString("message", ""), jSONObject.optInt("code", 0), new com.facebook.ads.internal.m.c(com.facebook.ads.internal.m.d.a(jSONObject2.getJSONObject("definition")), jSONObject2.optString("feature_config"), jSONObject2.optString("ad_reporting_config")));
        } catch (JSONException e) {
            return c(jSONObject);
        }
    }

    private g c(JSONObject jSONObject) {
        return new g(jSONObject.optString("message", ""), jSONObject.optInt("code", 0), null);
    }

    static void safedk_d_clinit_5ccb838e52d8e99c196bd605fc7611fb() {
        a = new d();
    }

    public e a(String str) {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            switch (jSONObject.optString("type")) {
                case "ads":
                    return a(jSONObject);
                case "error":
                    return b(jSONObject);
                default:
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        return c(jSONObjectOptJSONObject);
                    }
                    break;
            }
        }
        return new e(e.a.a);
    }
}
