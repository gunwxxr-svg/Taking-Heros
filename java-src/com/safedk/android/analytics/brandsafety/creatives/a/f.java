package com.safedk.android.analytics.brandsafety.creatives.a;

import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.analytics.brandsafety.creatives.b.h;
import com.safedk.android.analytics.brandsafety.i;
import com.safedk.android.utils.Logger;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f implements com.safedk.android.analytics.brandsafety.creatives.a {
    private static final String A = "admob-video";
    private static final String B = "vast";
    private static final String C = "MRAID";
    private static final String D = "markup";
    private static final String E = "complete";
    private static final Pattern F = Pattern.compile("destination_url:[\\s]*'([\\s\\S]*?)'");
    private static final Pattern G = Pattern.compile("creative_id':[\\s]*'([\\s\\S]*?)'");
    private static final Pattern H = Pattern.compile("video_id':[\\s]*'([\\s\\S]*?)'");
    private static final Pattern I = Pattern.compile("'(https:\\/\\/play.google.com\\/store\\/[\\s\\S]*?)'");
    private static final Pattern J = Pattern.compile("<a.*?id=\"liftoff-link\".*a>");
    private static final Pattern K = Pattern.compile(c.a);
    private static ConcurrentHashMap<String, a> L = new ConcurrentHashMap<>();
    private static final List<String> M = new ArrayList();
    private static final Set<String> N = new HashSet();
    private static final String a = "UnityAdsDiscovery";
    private static final String b = "media";
    private static final String c = "content";
    private static final String d = "adType";
    private static final String e = "appStoreId";
    private static final String f = "clickUrl";
    private static final String g = "contentType";
    private static final String h = "trackingUrls";
    private static final String i = "tracking";
    private static final String j = "start";
    private static final String k = "show";
    private static final String l = "creativeId";
    private static final String m = "portraitCreativeId";
    private static final String n = "trailerDownloadable";
    private static final String o = "trailerPortraitDownloadable";
    private static final String p = "trailerStreaming";
    private static final String q = "trailerPortraitStreaming";
    private static final String r = "mraidUrl";
    private static final String s = "auctionId";
    private static final String t = "msg";
    private static final String u = "type";
    private static final String v = "playable_start";
    private static final String w = "{\"type\":";
    private static final String x = "events.playable.json";
    private static final String y = "campaign";
    private static final String z = "programmatic/mraid";

    private static class a {
        public String a;
        public String b;
        public String c;

        a(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a(String str) {
        if (str.contains("unityads.unity3d.com/v4") || str.contains("unityads.unity3d.com/v5")) {
            return true;
        }
        return L.containsKey(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean b(String str) {
        return str.contains("kafka.unityads.unity3d.com");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean c(String str) {
        return M.remove(g(str));
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0414  */
    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public List<com.safedk.android.analytics.brandsafety.creatives.b.c> a(String str, String str2, Map<String, List<String>> map) {
        String string;
        JSONObject jSONObject;
        try {
            ArrayList arrayList = new ArrayList();
            a aVarRemove = L.remove(str);
            if (aVarRemove != null) {
                Logger.d(a, "generateInfo  found playable ad html, url= " + str);
                String strA = a(I, str2);
                Logger.d(a, "generateInfo  found playable ad html, clickUrl= " + strA);
                if (strA != null) {
                    Logger.d(a, "ad= " + aVarRemove.a + " creativeId = " + aVarRemove.c + " clickURL = " + strA + " playableUrl = " + str);
                    arrayList.add(new h(aVarRemove.a, aVarRemove.c, strA, null, aVarRemove.b, str, null));
                }
            } else {
                JSONObject jSONObject2 = new JSONObject(str2);
                JSONObject jSONObject3 = jSONObject2.getJSONObject(b);
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(itKeys.next());
                    String strOptString = jSONObject4.optString("adType");
                    String string2 = jSONObject4.getString(g);
                    String string3 = jSONObject4.getString("content");
                    if (string2.endsWith("campaign")) {
                        JSONObject jSONObject5 = new JSONObject(string3);
                        String strOptString2 = jSONObject5.optString(e);
                        if (!TextUtils.isEmpty(strOptString2)) {
                            string = i.d(strOptString2);
                        } else {
                            string = jSONObject5.getString("clickUrl");
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject(h);
                        if (jSONObjectOptJSONObject == null) {
                            JSONObject jSONObject6 = jSONObject2.getJSONObject(i);
                            Iterator<String> itKeys2 = jSONObject6.keys();
                            if (itKeys2.hasNext()) {
                                jSONObject = jSONObject6.getJSONObject(itKeys2.next());
                            } else {
                                jSONObject = jSONObjectOptJSONObject;
                            }
                        } else {
                            jSONObject = jSONObjectOptJSONObject;
                        }
                        String string4 = jSONObject5.getString("creativeId");
                        String strOptString3 = jSONObject5.optString(r, null);
                        if (strOptString3 != null) {
                            String string5 = jSONObject2.getString(s);
                            Logger.d(a, "will follow url " + strOptString3);
                            a aVar = new a(string5, strOptString, string4);
                            L.put(strOptString3, aVar);
                            Logger.d(a, "ad= " + aVar.a + " creativeId = " + aVar.c + " playableUrl = " + strOptString3 + "clickUrl= " + string);
                            arrayList.add(new h(aVar.a, aVar.c, string, null, aVar.b, strOptString3, string2));
                        } else {
                            String strA2 = a(jSONObject, k);
                            String strA3 = strA2 == null ? a(jSONObject, "start") : strA2;
                            String strOptString4 = jSONObject5.optString(q, null);
                            if (strOptString4 == null) {
                                strOptString4 = jSONObject5.optString(o, null);
                            }
                            String strOptString5 = jSONObject5.optString(p, null);
                            if (strOptString5 == null) {
                                strOptString5 = jSONObject5.optString(n, null);
                            }
                            if (strOptString5 == null) {
                                strOptString5 = strOptString4;
                            }
                            String str3 = strOptString4 == null ? strOptString5 : strOptString4;
                            String strA4 = a(strA3, true);
                            Logger.d(a, "ad= " + strA4 + " creativeId = " + string4 + " clickURL = " + string + " videoUrl = " + strOptString5);
                            arrayList.add(new h(strA4, string4, string, strOptString5, strOptString, null, string2));
                            String strOptString6 = jSONObject5.optString(m, null);
                            if (strOptString6 != null) {
                                string4 = strOptString6;
                            }
                            String strA5 = a(strA3, false);
                            Logger.d(a, "ad= " + strA5 + " creativeId = " + string4 + " clickURL = " + string + " videoUrl = " + str3);
                            arrayList.add(new h(strA5, string4, string, str3, strOptString, null, string2));
                            N.add(strA3);
                        }
                    } else if (string2.endsWith(A)) {
                        String strA6 = a(F, string3);
                        String strA7 = a(G, string3);
                        String str4 = String.format(Locale.ENGLISH, "https://www.youtube.com/watch?v=%s", a(H, string3));
                        String strA8 = a(jSONObject4.getJSONObject(h), k);
                        Logger.d(a, "admob ad= " + strA8 + " creativeId = " + strA7 + " clickURL = " + strA6 + " videoUrl = " + str4);
                        arrayList.add(new h(strA8, strA7, strA6, str4, strOptString, null, string2));
                    } else if (string2.endsWith("vast")) {
                        String string6 = jSONObject4.getString("creativeId");
                        String strA9 = a(jSONObject4, "start");
                        String strDecode = URLDecoder.decode(string3, "UTF-8");
                        Logger.d(a, " vast xml : " + strDecode);
                        for (com.safedk.android.analytics.brandsafety.creatives.b.a aVar2 : com.safedk.android.analytics.brandsafety.creatives.b.a(strDecode)) {
                            Logger.d(a, "vast ad= " + strA9 + " creativeId = " + string6 + " clickURL = " + aVar2.a() + " videoUrl = " + aVar2.b());
                            arrayList.add(new h(strA9, string6, aVar2.a(), aVar2.b(), strOptString, null, string2));
                        }
                    } else if (string2.endsWith(z)) {
                        String strE = e(URLDecoder.decode(new JSONObject(string3).getString("markup"), "UTF-8"));
                        String strA10 = a(jSONObject4.getJSONObject(h), "complete");
                        Logger.d(a, "mraid ad= " + strA10 + " clickURL = " + strE);
                        arrayList.add(new h(strA10, null, strE, null, C, null, string2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            com.safedk.android.analytics.a.d.b().a(th, str2, "com.unity3d.ads", str, map);
            return null;
        }
    }

    private String e(String str) {
        Matcher matcher = J.matcher(str);
        if (matcher.find()) {
            return f(matcher.group(0));
        }
        return null;
    }

    private String f(String str) {
        String strA = a(K, str);
        Logger.d(a, "found click url: " + strA);
        return strA;
    }

    String a(JSONObject jSONObject, String str) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        if (0 >= jSONArray.length()) {
            return null;
        }
        String strG = g(jSONArray.getString(0));
        Logger.d(a, "will follow url " + strG);
        M.add(strG);
        return strG;
    }

    private static String a(Pattern pattern, String str) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find() || matcher.groupCount() <= 0) {
            return null;
        }
        return matcher.group(1);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, String> a(String str, String str2) {
        String strA;
        if (str.contains(x)) {
            int iIndexOf = str.indexOf(w);
            if (iIndexOf != -1) {
                try {
                    JSONObject jSONObject = new JSONObject(str.substring(iIndexOf)).getJSONObject("msg");
                    if (v.equalsIgnoreCase(jSONObject.getString("type"))) {
                        String string = jSONObject.getString(s);
                        Logger.d(a, "getAdIdFromStream found playable id" + string);
                        if (string != null) {
                            return new Pair<>(string, null);
                        }
                    }
                } catch (Throwable th) {
                    Logger.e(a, th.getMessage());
                }
            }
            return null;
        }
        String strG = g(str);
        if (N.remove(strG)) {
            strA = a(strG, InterstitialFinder.ScreenShotOrientation.LANDSCAPE.equals(InterstitialFinder.h()));
        } else {
            strA = strG;
        }
        if (strA != null) {
            return new Pair<>(strA, null);
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public int d(String str) {
        return 0;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, List<String>> a(Set<String> set) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a() {
        return false;
    }

    private String a(String str, boolean z2) {
        return str + (z2 ? "_0" : "_1");
    }

    private String g(String str) {
        int iIndexOf;
        int iLastIndexOf;
        int iIndexOf2 = str.indexOf(63);
        if (iIndexOf2 > 0 && (iLastIndexOf = str.lastIndexOf(47, iIndexOf2)) > 0) {
            StringBuffer stringBuffer = new StringBuffer(str);
            stringBuffer.delete(iLastIndexOf + 1, iIndexOf2);
            str = stringBuffer.toString();
        }
        int iIndexOf3 = str.indexOf("eventType=");
        if (iIndexOf3 > 0 && (iIndexOf = str.indexOf(Constants.RequestParameters.AMPERSAND, iIndexOf3)) > 0) {
            StringBuffer stringBuffer2 = new StringBuffer(str);
            stringBuffer2.delete(iIndexOf3, iIndexOf + 1);
            return stringBuffer2.toString();
        }
        return str;
    }
}
