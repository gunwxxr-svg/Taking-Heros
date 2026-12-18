package com.safedk.android.analytics.brandsafety.creatives.a;

import android.text.TextUtils;
import android.util.Pair;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.brandsafety.creatives.b.i;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g implements com.safedk.android.analytics.brandsafety.creatives.a {
    private static final String a = "VungleDiscovery";
    private static final String b = "id";
    private static final String c = "campaign";
    private static final String d = "callToActionDest";
    private static final String e = "url";
    private static final String f = "tpat";
    private static final String g = "play_percentage";
    private static final String h = "checkpoint";
    private static final String i = "checkpoint.0";
    private static final String j = "checkpoint.25";
    private static final String k = "urls";
    private static final String l = "templateSettings";
    private static final String m = "cacheable_replacements";
    private static final String n = "MAIN_VIDEO";
    private static final List<String> o = new ArrayList();

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a(String str) {
        return str.contains("api.vungle.com/api/v4/requestAd") || str.contains("api.vungle.com/api/v5/ads");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean b(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean c(String str) {
        if (!o.contains(str)) {
            return false;
        }
        o.remove(str);
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public List<com.safedk.android.analytics.brandsafety.creatives.b.c> a(String str, String str2, Map<String, List<String>> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            ArrayList arrayList = new ArrayList();
            if (jSONObject.has("id")) {
                arrayList.add(a(jSONObject));
            } else if (jSONObject.has(CampaignUnit.JSON_KEY_ADS)) {
                JSONArray jSONArray = jSONObject.getJSONArray(CampaignUnit.JSON_KEY_ADS);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(a(jSONArray.getJSONObject(i2).getJSONObject("ad_markup")));
                }
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
            return null;
        } catch (JSONException e2) {
            com.safedk.android.analytics.a.d.b().a(e2, str2, com.safedk.android.utils.b.b, str, map);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, String> a(String str, String str2) {
        String strReplace;
        for (String str3 : str.split("[?&]")) {
            if (str3.startsWith("event_id=") && (strReplace = str3.replace("event_id=", "")) != null) {
                return new Pair<>(strReplace, null);
            }
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, List<String>> a(Set<String> set) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public int d(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a() {
        return false;
    }

    private com.safedk.android.analytics.brandsafety.creatives.b.c a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Logger.d(a, "getCreativeInfoFromJsonObject " + jSONObject);
        String string = jSONObject.getString("id");
        String string2 = jSONObject.getString(d);
        String str = jSONObject.getString("campaign").split("\\|")[1];
        String string3 = jSONObject.getString("url");
        if (TextUtils.isEmpty(string3) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(l)) != null) {
            string3 = jSONObjectOptJSONObject.getJSONObject(m).getJSONObject(n).getString("url");
        }
        JSONObject jSONObject2 = new JSONObject(jSONObject.getString(f));
        if (jSONObject2.has("play_percentage")) {
            JSONArray jSONArray = new JSONArray(jSONObject2.getString("play_percentage"));
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                if (jSONObject3.getDouble(h) < 0.5d) {
                    JSONArray jSONArray2 = new JSONArray(jSONObject3.getString("urls"));
                    if (jSONArray2.length() > 0) {
                        Logger.d(a, "will follow " + jSONArray2.getString(0));
                        o.add(jSONArray2.getString(0));
                    }
                }
            }
        } else {
            a(jSONObject2, i);
            a(jSONObject2, j);
        }
        Logger.d(a, "id = " + string);
        Logger.d(a, "callToActDest = " + string2);
        Logger.d(a, "creativeId = " + str);
        Logger.d(a, "videoUrl = " + string3);
        return new i(string, str, string2, string3);
    }

    private void a(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject.has(str)) {
            String string = null;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                string = jSONObject.getString(str);
            } else if (jSONArrayOptJSONArray.length() > 0) {
                string = jSONArrayOptJSONArray.getString(0);
            }
            if (!TextUtils.isEmpty(string)) {
                Logger.d(a, "will follow " + string);
                o.add(string);
            }
        }
    }
}
