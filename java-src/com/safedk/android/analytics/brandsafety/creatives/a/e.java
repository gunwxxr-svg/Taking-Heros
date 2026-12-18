package com.safedk.android.analytics.brandsafety.creatives.a;

import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.sdk.constants.Constants;
import com.my.target.bj;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e implements com.safedk.android.analytics.brandsafety.creatives.a {
    private static final String B = "request_id";
    private static final String E = "rev";
    private static final String F = "revenue";
    private static final String G = "dspName";
    private static final String H = "networkType";
    private static final String I = "adDomain";
    private static final String J = "bidderId";
    private static final String K = "bidderName";
    private static final String L = "amznp:([^&,$]*)";
    private static final String M = "a9Identifier";
    private static final String N = "clk";
    private static final String O = "iconimage";
    private static final String P = "ad-responses";
    private static final String Q = "content";
    private static final String R = "metadata";
    private static final String S = "\"https?://mpx\\.mopub\\.com/imp([^\"].+)\";";
    private static final String a = "MoPubDiscovery";
    private static final int b = 20;
    private static final String c = "x-adtype";
    private static final String d = "x-orientation";
    private static final String e = "x-width";
    private static final String f = "x-dspcreativeid";
    private static final String g = "x-dspname";
    private static final String h = "x-imptracker";
    private static final String i = "imptrackers";
    private static final String j = "x-before-load-url";
    private static final String k = "x-adgroupid";
    private static final String l = "x-custom-event-class-name";
    private static final String m = "x-nativeparams";
    private static final String n = "x-request-id";
    private static final String o = "x-networktype";
    private static final String p = "ad_domain";
    private static final String q = "bidder_id";
    private static final String r = "bidder_name";
    private static final String s = "interstitial";
    private static final String t = "banner";
    private static final String u = "json";
    private static final String v = "admob_native";
    private static final String w = "req";
    private static final String x = "cid";
    private static final String y = "cppck";
    private static final String z = "attempt";
    private static final List<String> A = new ArrayList();
    private static final String C = "<div id=\"my-div\">.*<a href=\"([^\"]+)\"";
    private static final Pattern D = Pattern.compile(C);

    public interface c {
        Object a(String str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a(String str) {
        return str.startsWith("http://ads.mopub.com/m/ad") || str.startsWith("https://ads.mopub.com/m/ad");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean b(String str) {
        return str.startsWith("https://ads.mopub.com/m/attempt");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean c(String str) {
        if (!A.contains(str)) {
            return str.startsWith("https://mpx.mopub.com/imp?");
        }
        A.remove(str);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.safedk.android.analytics.a.d] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public List<com.safedk.android.analytics.brandsafety.creatives.b.c> a(String str, String str2, Map<String, List<String>> map) {
        ?? r3;
        ?? r4;
        List<com.safedk.android.analytics.brandsafety.creatives.b.c> arrayList;
        Throwable th;
        ?? r1;
        try {
            b bVar = new b(map);
            String str3 = (String) bVar.a(c);
            ArrayList arrayList2 = new ArrayList();
            if (str3 == null) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    boolean zHas = jSONObject.has(P);
                    if (zHas) {
                        Logger.d(a, "MoPub 5.3 or higher detected");
                        JSONArray jSONArray = jSONObject.getJSONArray(P);
                        String string = jSONObject.getString(n);
                        int i2 = 0;
                        r4 = str2;
                        while (i2 < jSONArray.length()) {
                            try {
                                try {
                                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i2);
                                    a aVar = new a(jSONObject2.getJSONObject("metadata"));
                                    String str4 = (String) aVar.a(c);
                                    String string2 = jSONObject2.getString("content");
                                    try {
                                        com.safedk.android.analytics.brandsafety.creatives.b.c cVarA = a(string, str4, string2, aVar);
                                        if (cVarA != null) {
                                            arrayList2.add(cVarA);
                                        }
                                        r1 = string2;
                                    } catch (Throwable th2) {
                                        r1 = string2;
                                        th = th2;
                                        try {
                                            Logger.e(a, th.getMessage());
                                        } catch (Throwable th3) {
                                            r4 = r1;
                                            th = th3;
                                            try {
                                                Logger.e(a, th.getMessage(), th);
                                            } catch (Throwable th4) {
                                                th = th4;
                                                r3 = r4;
                                                com.safedk.android.analytics.a.d.b().a(th, r3, "com.mopub", str, map);
                                            }
                                            return null;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    r1 = r4;
                                }
                                i2++;
                                r4 = r1;
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        }
                        if (arrayList2.size() == 0) {
                            Logger.d(a, "Received no fill for request id " + string);
                            arrayList = Arrays.asList(com.safedk.android.analytics.brandsafety.creatives.b.f.a(string));
                            r4 = r4;
                        } else {
                            BrandSafetyUtils.AdType adTypeF = ((com.safedk.android.analytics.brandsafety.creatives.b.c) arrayList2.get(0)).f();
                            arrayList = new ArrayList<>();
                            arrayList.add(new com.safedk.android.analytics.brandsafety.creatives.b.g(adTypeF, string, arrayList2));
                            r4 = r4;
                        }
                    } else {
                        Logger.d(a, "Unknown ad fetch -- aborting");
                        arrayList = null;
                        r4 = zHas;
                    }
                    return arrayList;
                } catch (Throwable th7) {
                    th = th7;
                    r4 = str2;
                }
            } else {
                Logger.d(a, "MoPub < 5.3 detected");
                com.safedk.android.analytics.brandsafety.creatives.b.c cVarA2 = a(null, str3, str2, bVar);
                if (cVarA2 != null) {
                    arrayList2.add(cVarA2);
                }
                return arrayList2;
            }
        } catch (Throwable th8) {
            th = th8;
            r3 = str2;
        }
        com.safedk.android.analytics.a.d.b().a(th, r3, "com.mopub", str, map);
        return null;
    }

    public static String b(String str, String str2) {
        return str + str2;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, String> a(String str, String str2) {
        if (str2.contains("/attempt")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString(w);
                String str3 = jSONObject.getString(x) + jSONObject.getString(y);
                Logger.d(a, "attempt for request id " + string + " with tag: " + str3);
                return new Pair<>(string, str3);
            } catch (JSONException e2) {
                Logger.e(a, "error reading /attempt request: " + e2.getMessage());
                return null;
            }
        }
        String strC = c(w, str);
        String strC2 = TextUtils.isEmpty(strC) ? c(B, str) : strC;
        if (strC2 != null) {
            return new Pair<>(strC2, null);
        }
        Logger.d(a, "null with value " + str);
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

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, List<String>> a(Set<String> set) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0224 A[EDGE_INSN: B:81:0x0224->B:30:0x010e BREAK  A[LOOP:0: B:55:0x01b5->B:61:0x01cb]] */
    private com.safedk.android.analytics.brandsafety.creatives.b.c a(String str, String str2, String str3, c cVar) {
        BrandSafetyUtils.AdType adType;
        String strGroup;
        String str4;
        String str5 = (String) cVar.a(d);
        Object objA = cVar.a(e);
        String str6 = (String) cVar.a(l);
        String str7 = (String) cVar.a(m);
        if ("interstitial".equals(str2) || str5 != null) {
            adType = BrandSafetyUtils.AdType.INTERSTITIAL;
        } else if ((!"banner".equals(str2) && objA == null) || str3.length() <= 20 || str6 != null || str7 != null) {
            adType = null;
        } else {
            adType = BrandSafetyUtils.AdType.BANNER;
        }
        if (adType != null) {
            String str8 = (String) cVar.a(h);
            String str9 = (String) cVar.a(j);
            String str10 = (String) cVar.a(f);
            String str11 = (String) cVar.a(k);
            JSONArray jSONArray = (JSONArray) cVar.a(i);
            String str12 = (String) cVar.a(g);
            String str13 = (String) cVar.a(o);
            String strC = str == null ? c(w, str8) : str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(G, str12);
                jSONObject.put(H, str13);
            } catch (JSONException e2) {
            }
            try {
                if (!TextUtils.isEmpty(str8)) {
                    String strC2 = c(E, str8);
                    if (!TextUtils.isEmpty(strC2)) {
                        jSONObject.put(F, strC2);
                    }
                }
            } catch (Throwable th) {
            }
            String str14 = null;
            try {
                if (TextUtils.isEmpty(str9)) {
                    str4 = null;
                } else {
                    str4 = c(x, str9) + c(y, str9);
                }
                str14 = str4;
            } catch (Throwable th2) {
            }
            try {
                if (str3.contains("mpx")) {
                    Logger.d(a, "mpx found in body");
                    Matcher matcher = Pattern.compile(S).matcher(str3);
                    if (!matcher.find() || matcher.groupCount() <= 0) {
                        strGroup = null;
                        break;
                    }
                    strGroup = matcher.group(1);
                } else {
                    if (jSONArray == null) {
                        strGroup = null;
                        break;
                    }
                    Logger.d(a, "looking in trackers");
                    int i2 = 0;
                    while (true) {
                        int i3 = i2;
                        if (i3 >= jSONArray.length()) {
                            strGroup = null;
                            break;
                        }
                        strGroup = (String) jSONArray.get(i3);
                        if (strGroup != null && strGroup.startsWith("https://mpx.mopub.com/imp")) {
                            break;
                        }
                        i2 = i3 + 1;
                    }
                }
                if (strGroup != null) {
                    Logger.d(a, "url = " + strGroup);
                    jSONObject.put(I, c(p, strGroup));
                    jSONObject.put(J, c(q, strGroup));
                    jSONObject.put(K, c(r, strGroup));
                    Logger.d(a, "added properties");
                }
            } catch (Throwable th3) {
                Logger.e(a, th3.getMessage());
            }
            String strB = null;
            String strA = null;
            if (str3.contains(bj.fD)) {
                List<com.safedk.android.analytics.brandsafety.creatives.b.a> listA = com.safedk.android.analytics.brandsafety.creatives.b.a(str3);
                if (listA != null && listA.size() > 0) {
                    com.safedk.android.analytics.brandsafety.creatives.b.a aVar = listA.get(0);
                    strB = aVar.b();
                    strA = aVar.a();
                }
            } else if (str3.contains("<video ")) {
                try {
                    Matcher matcher2 = Pattern.compile("<video[\\s\\S]*?<\\/video>").matcher(str3);
                    if (matcher2.find()) {
                        String[] strArrSplit = matcher2.group(0).split("src=\"*?\"");
                        if (strArrSplit.length > 1) {
                            strB = strArrSplit[1].split("\"")[0];
                        }
                    }
                } catch (Exception e3) {
                }
            }
            if (adType == BrandSafetyUtils.AdType.INTERSTITIAL && str8 != null) {
                A.add(str8);
            }
            int iHashCode = str3.hashCode();
            com.safedk.android.analytics.brandsafety.creatives.b.f fVar = new com.safedk.android.analytics.brandsafety.creatives.b.f(adType, strC, strA, strB, str10, str11, str14, jSONObject);
            fVar.a(iHashCode);
            return fVar;
        }
        return null;
    }

    private String c(String str, String str2) {
        String[] strArrSplit = str2.split("[?&]");
        String str3 = str + Constants.RequestParameters.EQUAL;
        for (String str4 : strArrSplit) {
            if (str4.startsWith(str3)) {
                return str4.replace(str3, "");
            }
        }
        return null;
    }

    public class b implements c {
        Map<String, List<String>> a;

        public b(Map<String, List<String>> map) {
            this.a = map;
        }

        @Override // com.safedk.android.analytics.brandsafety.creatives.a.e.c
        public Object a(String str) {
            if (!this.a.containsKey(str)) {
                return null;
            }
            List<String> list = this.a.get(str);
            if (list == null || list.size() != 1) {
                return null;
            }
            return list.get(0);
        }
    }

    public class a implements c {
        JSONObject a;

        public a(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // com.safedk.android.analytics.brandsafety.creatives.a.e.c
        public Object a(String str) {
            try {
                if (this.a.has(str)) {
                    return this.a.get(str);
                }
                return null;
            } catch (JSONException e) {
                Logger.d(e.a, "exception with key: " + str, e);
                return null;
            }
        }
    }
}
