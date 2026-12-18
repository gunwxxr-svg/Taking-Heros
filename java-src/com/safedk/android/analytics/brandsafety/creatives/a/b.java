package com.safedk.android.analytics.brandsafety.creatives.a;

import android.util.Pair;
import com.safedk.android.SafeDK;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.safedk.android.analytics.brandsafety.creatives.a {
    private static final String b = "ChartboostDiscovery";
    private static final String c = "status";
    private static final String d = "ad_id";
    private static final String e = "link";
    private static final String f = "creative";
    private static final String g = "creative_id";
    private static final String h = "webview";
    private static final String i = "elements";
    private static final String j = "param";
    private static final String k = "{% video_link %}";
    private static final String l = "type";
    private static final String m = "videos";
    private static final String n = "value";
    private static final String o = "assets";
    private static final String p = "video-landscape";
    private static final String q = "url";
    private static final String r = "id";
    private static final String s = "video";
    private static final String t = "name";
    private static final String u = "sdk_version";
    private static final int v = 200;
    private static final int w = 404;
    private static final String x = "X-Chartboost-Client";
    Pattern a = Pattern.compile("([\\d|\\.]*)$");
    private static final Pattern y = Pattern.compile("\"name\":\"sdk_version\",\"type\":\"param\",\"value\":\"([\\w|\\.]*)\"");
    private static List<String> z = Arrays.asList("https://live.chartboost.com/webview/v2/interstitial/get", "https://live.chartboost.com/webview/v2/reward/get", "https://live.chartboost.com/webview/v2/inplay/get", "https://live.chartboost.com/interstitial/get", "https://live.chartboost.com/reward/get", "https://live.chartboost.com/inplay/get");
    private static List<String> A = Arrays.asList("https://live.chartboost.com/interstitial/show", "https://live.chartboost.com/reward/show", "https://live.chartboost.com/inplay/show");

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a(String str) {
        return z.contains(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean b(String str) {
        return A.contains(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean c(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public List<com.safedk.android.analytics.brandsafety.creatives.b.c> a(String str, String str2, Map<String, List<String>> map) throws JSONException {
        String string;
        String str3;
        JSONException e2;
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str2);
            int i2 = jSONObject.getInt("status");
            Logger.d(b, "status = " + i2);
            if (i2 == 200) {
                String string2 = jSONObject.getString("link");
                String string3 = jSONObject.getString(d);
                try {
                    string = new JSONObject(jSONObject.getString(f)).getString(g);
                } catch (JSONException e3) {
                    Logger.e(b, e3.getMessage());
                    string = null;
                }
                String string4 = null;
                try {
                    if (jSONObject.has("webview")) {
                        String string5 = null;
                        JSONArray jSONArray = new JSONArray(new JSONObject(jSONObject.getString("webview")).getString(i));
                        int i3 = 0;
                        while (true) {
                            try {
                                String str4 = string5;
                                if (i3 >= jSONArray.length()) {
                                    break;
                                }
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                                if (jSONObject2.has(j) && jSONObject2.getString(j).equals(k)) {
                                    string4 = jSONObject2.getString("value");
                                    break;
                                }
                                string5 = jSONObject2.get("type").equals(m) ? jSONObject2.getString("value") : str4;
                                str3 = string4 == null ? string5 : string4;
                                try {
                                    if (jSONObject2.has("name") && jSONObject2.get("name").equals("sdk_version")) {
                                        String str5 = (String) jSONObject2.get("value");
                                        String strC = SafeDK.getInstance().c(com.safedk.android.utils.b.a);
                                        if (strC == null || !strC.equals(str5)) {
                                            Logger.d(b, "chartboost sdk version changed (maybe was null before): " + str5);
                                            SafeDK.getInstance().b(com.safedk.android.utils.b.a, strC);
                                        }
                                    }
                                    i3++;
                                    string4 = str3;
                                } catch (JSONException e4) {
                                    e2 = e4;
                                }
                                Logger.e(b, e2.getMessage());
                                string4 = str3;
                            } catch (JSONException e5) {
                                str3 = string4;
                                e2 = e5;
                            }
                        }
                    } else if (jSONObject.has(m) && string != null) {
                        JSONArray jSONArray2 = new JSONArray(jSONObject.getString(m));
                        for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
                            JSONObject jSONObject3 = jSONArray2.getJSONObject(i4);
                            if (jSONObject3.getString("id").startsWith(string)) {
                                string4 = jSONObject3.getString("video");
                                break;
                            }
                        }
                    } else if (jSONObject.has(o)) {
                        JSONObject jSONObject4 = jSONObject.getJSONObject(o);
                        if (jSONObject4.has(p)) {
                            string4 = jSONObject4.getJSONObject(p).getString("url");
                        }
                    }
                } catch (JSONException e6) {
                    str3 = null;
                    e2 = e6;
                }
                Logger.d(b, "link = " + string2);
                Logger.d(b, "ad_id = " + string3);
                Logger.d(b, "creative_id = " + string);
                Logger.d(b, "video_url = " + string4);
                arrayList.add(new com.safedk.android.analytics.brandsafety.creatives.b.b(string3, string, string2, string4));
                return arrayList;
            }
            if (i2 == w) {
                return Arrays.asList(com.safedk.android.analytics.brandsafety.creatives.b.c.a("0"));
            }
            return null;
        } catch (JSONException e7) {
            com.safedk.android.analytics.a.d.b().a(e7, str2, com.safedk.android.utils.b.a, str, map);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a() {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, List<String>> a(Set<String> set) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, String> a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            new HashMap();
            String string = jSONObject.getString(d);
            if (string != null) {
                return new Pair<>(string, null);
            }
        } catch (JSONException e2) {
            Logger.e(b, e2.getMessage());
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public int d(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
