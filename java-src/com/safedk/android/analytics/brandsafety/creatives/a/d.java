package com.safedk.android.analytics.brandsafety.creatives.a;

import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.sdk.constants.Constants;
import com.my.target.bj;
import com.safedk.android.analytics.brandsafety.i;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.safedk.android.analytics.brandsafety.creatives.a {
    private static final String a = "IronSourceDiscovery";
    private static final String b = "crid";
    private static final String c = "type";
    private static final String d = "appData";
    private static final String e = "appId";
    private static final String f = "bid";
    private static final String g = "seatbid";
    private static final String h = "cid";
    private static final String i = "ext";
    private static final String j = "callbacks";
    private static final String k = "impressions";
    private static final String l = "vastImpression";
    private static final String m = "url";
    private static final String n = "clickTags";
    private static final String o = "clickURL";
    private static final String p = "videoData";
    private static final String q = "videoTime";
    private static final String r = "videoSource";
    private static final String s = "videoformat_mp4";
    private static final String t = "html";
    private static final String u = "vast";
    private static final String v = "layoutData";
    private static final String w = "deviceId";
    private static final List<String> x = Collections.synchronizedList(new ArrayList());
    private static ConcurrentHashMap<String, a> y = new ConcurrentHashMap<>();
    private static final Pattern z = Pattern.compile("src=Ö¿\\\"([^\\\"]+)\\\"");

    private static class a {
        String a;
        String b;
        String c;
        String d;
        String e;
        int f;

        a(String str, String str2, String str3, int i, String str4, String str5) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.f = i;
            this.d = str4;
            this.e = str5;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a(String str) {
        if (str.contains("gateway.supersonicads.com/gateway/sdk/request")) {
            return true;
        }
        return y.containsKey(e(str));
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean b(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean c(String str) {
        return x.remove(e(str));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0283  */
    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public List<com.safedk.android.analytics.brandsafety.creatives.b.c> a(String str, String str2, Map<String, List<String>> map) {
        String str3;
        try {
            ArrayList arrayList = new ArrayList();
            if (str2.startsWith("jQuery")) {
                Logger.d(a, "generateInfo parsing ironsource ads response, url:" + str);
                JSONArray jSONArray = new JSONObject(str2.substring(str2.indexOf(123), str2.length() - 1)).getJSONObject(g).getJSONArray(f);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    try {
                        String string = jSONObject.getString(h);
                        JSONObject jSONObject2 = jSONObject.getJSONObject(i);
                        String string2 = null;
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(v);
                        if (jSONObjectOptJSONObject != null) {
                            string2 = jSONObjectOptJSONObject.getString("html");
                        }
                        JSONObject jSONObject3 = jSONObject2.getJSONObject(p);
                        int i3 = jSONObject3.getInt(q);
                        JSONObject jSONObject4 = jSONObject3.getJSONObject(r);
                        String string3 = jSONObject2.getString("type");
                        String strOptString = jSONObject4.optString("vast");
                        if (TextUtils.isEmpty(strOptString)) {
                            String strA = a(jSONObject2.getJSONObject(j));
                            String strOptString2 = jSONObject4.optString(s);
                            if (strOptString2 != null) {
                                str3 = null;
                            } else {
                                String strOptString3 = jSONObject4.optString("html");
                                if (TextUtils.isEmpty(strOptString3)) {
                                    str3 = null;
                                } else {
                                    Logger.d(a, "htmlSource= " + strOptString3);
                                    Matcher matcher = z.matcher(strOptString3);
                                    if (!matcher.find() || matcher.groupCount() <= 0) {
                                        str3 = null;
                                    } else {
                                        Logger.d(a, "htmlSource= " + matcher.group(1));
                                        String strB = b(matcher.group(1), w);
                                        Logger.d(a, "playableUrl= " + strB);
                                        str3 = strB;
                                    }
                                }
                            }
                            String strB2 = b(jSONObject2);
                            Logger.d(a, "ad= " + strA + " creativeId = " + string + " clickURL = " + strB2 + " videoUrl = " + strOptString2 + " playableUrl= " + str3);
                            arrayList.add(new com.safedk.android.analytics.brandsafety.creatives.b.e(strA, string, strB2, strOptString2, string3, i3, str3, string2));
                        } else {
                            String strC = c(jSONObject2);
                            String strE = e(strOptString);
                            Logger.d(a, "follow VAST ad: " + strC + " creative: " + string + " Url: " + strE);
                            y.put(strE, new a(strC, string, string3, i3, null, string2));
                        }
                    } catch (JSONException e2) {
                        com.safedk.android.analytics.a.d.b().a(e2, str2, com.safedk.android.utils.b.e, str, map);
                    }
                }
            } else if (str2.contains(bj.fD)) {
                String strE2 = e(str);
                Logger.d(a, "generateInfo parsing VAST response, url:" + str);
                a aVar = y.get(strE2);
                if (aVar != null) {
                    List<com.safedk.android.analytics.brandsafety.creatives.b.a> listA = com.safedk.android.analytics.brandsafety.creatives.b.a(str2);
                    if (listA != null) {
                        for (com.safedk.android.analytics.brandsafety.creatives.b.a aVar2 : listA) {
                            arrayList.add(new com.safedk.android.analytics.brandsafety.creatives.b.e(aVar.a, aVar.b, aVar2.a(), aVar2.b(), aVar.c, aVar.f, aVar.d, aVar.e));
                        }
                    }
                } else {
                    Logger.w(a, "could not find Adinfo url: " + str);
                }
            }
            return arrayList;
        } catch (JSONException e3) {
            com.safedk.android.analytics.a.d.b().a(e3, str2, com.safedk.android.utils.b.e, str, map);
            return null;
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

    private String a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray(k);
        if (0 >= jSONArray.length()) {
            return null;
        }
        String strE = e(jSONArray.getJSONObject(0).getString("url"));
        Logger.d(a, "impressionUrl: " + strE);
        x.add(strE);
        return strE;
    }

    private String b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(d);
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("appId");
            if (!TextUtils.isEmpty(strOptString)) {
                return i.d(strOptString);
            }
        }
        return jSONObject.getJSONObject(n).getString(o);
    }

    private String c(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray(j);
        if (jSONArray.length() <= 0) {
            return null;
        }
        JSONArray jSONArray2 = jSONArray.getJSONObject(0).getJSONArray(l);
        if (jSONArray2.length() <= 0) {
            return null;
        }
        String strE = e(jSONArray2.getJSONObject(jSONArray2.length() - 1).getString("url"));
        Logger.d(a, "vast impressionUrl: " + strE);
        x.add(strE);
        return strE;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, String> a(String str, String str2) {
        return new Pair<>(e(str2), null);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public int d(String str) {
        return 0;
    }

    private String e(String str) {
        int iIndexOf = str.indexOf("?");
        return iIndexOf == -1 ? str : str.substring(0, iIndexOf);
    }

    private String b(String str, String str2) {
        int iIndexOf;
        if (!TextUtils.isEmpty(str2) && (iIndexOf = str.indexOf(str2 + '=')) >= 0) {
            StringBuffer stringBuffer = new StringBuffer(str);
            int iIndexOf2 = str.indexOf(Constants.RequestParameters.AMPERSAND, iIndexOf);
            if (iIndexOf2 == -1) {
                iIndexOf2 = str.length();
            }
            stringBuffer.delete(iIndexOf - 1, iIndexOf2);
            return stringBuffer.toString();
        }
        return str;
    }
}
