package com.safedk.android.analytics.brandsafety.creatives.a;

import android.text.TextUtils;
import android.util.Pair;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.safedk.android.analytics.brandsafety.creatives.a {
    private static final String A = "video_url";
    private static final String B = "payload=";
    private static final String C = "UTF-8";
    private static final String D = "tokens";
    private static final String E = "events";
    private static final String F = "type";
    private static final String G = "impression";
    private static final String H = "token_id";
    private static final String I = "text";
    private static final String J = "title";
    private static final String K = "subtitle";
    private static final String L = "body";
    private static final String M = "carousel";
    public static final String a = "href=\"([^\"]+)\"";
    public static final Pattern b = Pattern.compile("bodyRow[^>]+>([^<]+)<\\/div>");
    public static final Pattern c = Pattern.compile("<div[^>]*class=\\\"+(title|contextSentence|body|description|socialContext)+\\\".*?>(.*?)<\\/div");
    private static final String d = "FacebookAudienceNetworkDiscovery";
    private static final String e = "code";
    private static final String f = "placements";
    private static final String g = "definition";
    private static final String h = "placement_id";
    private static final String i = "type";
    private static final String j = "interstitial";
    private static final String k = "rewarded_video";
    private static final String l = "banner";
    private static final String m = "ads";
    private static final String n = "data";
    private static final String o = "ct";
    private static final String p = "cta";
    private static final String q = "url";
    private static final String r = "fbad_command";
    private static final String s = "markup";
    private static final String t = "end_card_markup";
    private static final String u = "fbad://open_link";
    private static final String v = "link=";
    private static final String w = "fbad://store";
    private static final String x = "store_url=([^&$]+)[&$]";
    private static final String y = "video";
    private static final String z = "videoURL";
    private HashMap<String, Set<String>> N = new HashMap<>();

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a(String str) {
        return str.startsWith("https://graph.facebook.com/network_ads_common");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean b(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean c(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public List<com.safedk.android.analytics.brandsafety.creatives.b.c> a(String str, String str2, Map<String, List<String>> map) throws JSONException {
        BrandSafetyUtils.AdType adType;
        int i2;
        String string;
        String strOptString;
        String strOptString2;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int i3 = jSONObject.getInt(e);
            Logger.d(d, "code = " + i3);
            if (i3 == 1001) {
                Logger.d(d, "No Fill");
                return Arrays.asList(com.safedk.android.analytics.brandsafety.creatives.b.c.a("0"));
            }
            JSONArray jSONArray = jSONObject.getJSONArray(f);
            int length = jSONArray.length();
            for (int i4 = 0; i4 < length; i4++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                JSONObject jSONObject3 = jSONObject2.getJSONObject(g);
                String string2 = jSONObject3.getString(h);
                switch (jSONObject3.getString("type")) {
                    case "interstitial":
                    case "rewarded_video":
                        adType = BrandSafetyUtils.AdType.INTERSTITIAL;
                        break;
                    case "banner":
                        adType = BrandSafetyUtils.AdType.BANNER;
                        break;
                    default:
                        continue;
                        break;
                }
                JSONArray jSONArray2 = jSONObject2.getJSONArray("ads");
                int length2 = jSONArray2.length();
                int i5 = 0;
                while (true) {
                    int i6 = i5;
                    if (i6 < length2) {
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i6).getJSONObject("data");
                        String str3 = "unknown";
                        String string3 = jSONObject4.getString(o);
                        String strF = null;
                        int iHashCode = 0;
                        if (jSONObject4.has(p)) {
                            try {
                                i2 = 0;
                                string = jSONObject4.getJSONObject(p).getString("url");
                            } catch (JSONException e2) {
                                Logger.e(d, e2.getMessage());
                                i2 = 0;
                                string = null;
                            }
                        } else if (jSONObject4.has(r)) {
                            try {
                                i2 = 0;
                                string = jSONObject4.getString(r);
                            } catch (JSONException e3) {
                                Logger.e(d, e3.getMessage());
                                i2 = 0;
                                string = null;
                            }
                        } else if (jSONObject4.has("markup")) {
                            try {
                                String string4 = jSONObject4.getString("markup");
                                iHashCode = string4.hashCode();
                                strF = f(string4);
                                str3 = "markup";
                                i2 = iHashCode;
                                string = strF;
                            } catch (JSONException e4) {
                                Logger.e(d, e4.getMessage());
                                i2 = iHashCode;
                                string = strF;
                            }
                        } else if (!jSONObject4.has("end_card_markup")) {
                            i2 = 0;
                            string = null;
                        } else {
                            try {
                                String string5 = jSONObject4.getString("end_card_markup");
                                iHashCode = string5.hashCode();
                                strF = f(string5);
                                str3 = "end_card_markup";
                                i2 = iHashCode;
                                string = strF;
                            } catch (JSONException e5) {
                                Logger.e(d, e5.getMessage());
                                i2 = iHashCode;
                                string = strF;
                            }
                        }
                        HashSet<String> hashSet = new HashSet<>();
                        String strOptString3 = jSONObject4.optString("markup");
                        if (!TextUtils.isEmpty(strOptString3)) {
                            a(hashSet, strOptString3, b);
                            a(hashSet, strOptString3, c);
                        }
                        if (jSONObject4.has("text")) {
                            strOptString = jSONObject4.getJSONObject("text").optString("title");
                            strOptString2 = jSONObject4.getJSONObject("text").optString(K);
                        } else {
                            strOptString = jSONObject4.optString("title");
                            strOptString2 = jSONObject4.optString(K);
                            String strOptString4 = jSONObject4.optString("body");
                            if (!TextUtils.isEmpty(strOptString4)) {
                                hashSet.add(strOptString4);
                            }
                        }
                        if (!TextUtils.isEmpty(strOptString)) {
                            str3 = "template";
                            hashSet.add(strOptString);
                        }
                        if (!TextUtils.isEmpty(strOptString2)) {
                            hashSet.add(strOptString2);
                        }
                        if (0 != 0) {
                            hashSet.add(null);
                        }
                        if (hashSet.size() > 0) {
                            this.N.put(string3, hashSet);
                        }
                        if (string != null) {
                            string = g(e(string));
                        }
                        String string6 = null;
                        if (jSONObject4.has("video")) {
                            try {
                                string6 = jSONObject4.getJSONObject("video").getString("videoURL");
                            } catch (JSONException e6) {
                                Logger.e(d, e6.getMessage());
                            }
                        } else if (jSONObject4.has("video_url")) {
                            try {
                                string6 = jSONObject4.getString("video_url");
                            } catch (JSONException e7) {
                                Logger.e(d, e7.getMessage());
                            }
                        }
                        if (jSONObject4.has(M)) {
                            str3 = com.safedk.android.analytics.brandsafety.creatives.b.d.t;
                        }
                        Logger.d(d, "ct = " + string3);
                        Logger.d(d, "clickUrl = " + string);
                        Logger.d(d, "videoUrl = " + string6);
                        Iterator<String> it = hashSet.iterator();
                        while (it.hasNext()) {
                            Logger.d(d, "ad text = " + it.next());
                        }
                        com.safedk.android.analytics.brandsafety.creatives.b.d dVar = new com.safedk.android.analytics.brandsafety.creatives.b.d(adType, string3, string, string6, string2, str3);
                        dVar.a(i2);
                        dVar.a(new ArrayList(hashSet));
                        arrayList.add(dVar);
                        i5 = i6 + 1;
                    }
                }
            }
            return arrayList;
        } catch (JSONException e8) {
            com.safedk.android.analytics.a.d.b().a(e8, str2, "com.facebook.ads", str, map);
        }
    }

    private void a(HashSet<String> hashSet, String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        int iGroupCount = matcher.groupCount();
        while (matcher.find()) {
            String strGroup = matcher.group(iGroupCount);
            if (strGroup != null) {
                hashSet.add(strGroup);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, String> a(String str, String str2) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, List<String>> a(Set<String> set) {
        int i2;
        Pair<String, List<String>> pair;
        Pair<String, List<String>> pair2 = null;
        try {
            Logger.d(d, "checking ad" + set);
            int i3 = 0;
            for (String str : this.N.keySet()) {
                Set<String> set2 = this.N.get(str);
                Logger.d(d, set2.toString());
                int i4 = 0;
                for (String str2 : set2) {
                    if (set.contains(str2)) {
                        Logger.d(d, "ad contains " + str2);
                        i4++;
                    }
                }
                Logger.d(d, "score " + i4 + "maxScore " + i3);
                if (i4 > i3) {
                    Pair<String, List<String>> pair3 = new Pair<>(str, new ArrayList(set2));
                    i2 = i4;
                    pair = pair3;
                } else {
                    i2 = i3;
                    pair = pair2;
                }
                i3 = i2;
                pair2 = pair;
            }
            if (pair2 != null) {
                this.N.remove(pair2.first);
            }
        } catch (Throwable th) {
        }
        return pair2;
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
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004d -> B:18:0x0019). Please report as a decompilation issue!!! */
    private String e(String str) {
        String strGroup;
        try {
            URI uri = new URI(str);
            if (str.startsWith(u)) {
                strGroup = uri.getQuery().replace(v, "");
            } else if (str.contains(w)) {
                Matcher matcher = Pattern.compile(x).matcher(uri.getQuery());
                while (matcher.find()) {
                    if (matcher.groupCount() > 0) {
                        strGroup = matcher.group(1);
                    }
                }
                strGroup = null;
            } else {
                strGroup = null;
            }
        } catch (URISyntaxException e2) {
            Logger.d(d, e2.getMessage());
        }
        return strGroup;
    }

    private String f(String str) {
        Matcher matcher = Pattern.compile(a).matcher(str);
        while (matcher.find()) {
            if (matcher.groupCount() > 0) {
                String strGroup = matcher.group(1);
                if (strGroup.startsWith(u) || strGroup.startsWith(w)) {
                    return strGroup;
                }
            }
        }
        return null;
    }

    private String g(String str) {
        int iIndexOf = str.indexOf("&data=");
        if (iIndexOf != -1 || (iIndexOf = str.indexOf("&amp;data=")) != -1) {
            StringBuffer stringBuffer = new StringBuffer(str);
            int iIndexOf2 = str.indexOf(38, iIndexOf + 1);
            if (iIndexOf2 == -1) {
                iIndexOf2 = stringBuffer.length();
            }
            stringBuffer.delete(iIndexOf, iIndexOf2);
            return stringBuffer.toString();
        }
        return str;
    }
}
