package com.safedk.android.analytics.brandsafety.creatives.a;

import android.text.TextUtils;
import android.util.Pair;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.safedk.android.analytics.brandsafety.creatives.a {
    private static final String b = "ad_size";
    private static final String c = "BANNER";
    private static final String d = "MREC";
    private static final String e = "INTER";
    private static final String f = "REGULAR";
    private static final String g = "clcodes";
    private static final String h = "html";
    private static final String i = "status";
    private static final String j = "ads";
    private static final String k = "click_url";
    private static final String l = "video";
    private static final String m = "ad_id";
    private static final String n = "clcode";
    private static final int o = 200;
    private static String a = "AppLovinDiscovery";
    private static final List<String> p = Arrays.asList("https://a.applovin.com/3.0/ad", "http://a.applovin.com/2.0/ad", "https://a.applovin.com/2.0/ad", "http://a.applovin.com/nad");
    private static String q = "applovin.com/imp";
    private static final Pattern r = Pattern.compile(c.a);
    private static final Pattern s = Pattern.compile("clickUrl: '([^']+)'");
    private static final Pattern t = Pattern.compile("<a.*?id=\"liftoff-link\".*a>");
    private static final Pattern u = Pattern.compile("dest_app_id\":([0-9]+)");

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a(String str) {
        Iterator<String> it = p.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean b(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean c(String str) {
        return str.contains(q);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public List<com.safedk.android.analytics.brandsafety.creatives.b.c> a(String str, String str2, Map<String, List<String>> map) {
        BrandSafetyUtils.AdType adType;
        String strG;
        String strOptString;
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONArray jSONArray = jSONObject.getJSONArray("ads");
            if (jSONArray == null || jSONArray.length() == 0) {
                return Arrays.asList(com.safedk.android.analytics.brandsafety.creatives.b.c.a("0"));
            }
            if (jSONObject.getInt("status") == 200) {
                String strOptString2 = jSONObject.optString(n);
                if (TextUtils.isEmpty(strOptString2)) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(g);
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        return null;
                    }
                    strOptString2 = jSONArrayOptJSONArray.getString(0);
                }
                String string = jSONObject.getString(b);
                if (string.equals(c)) {
                    adType = BrandSafetyUtils.AdType.BANNER;
                } else if (string.equals(d)) {
                    adType = BrandSafetyUtils.AdType.MEDIUMRECTANGLE;
                } else {
                    adType = (string.equals(e) || string.equals(f)) ? BrandSafetyUtils.AdType.INTERSTITIAL : null;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(0);
                String strOptString3 = jSONObject2.optString("html");
                String strA = a(u, strOptString3);
                if (adType.equals(BrandSafetyUtils.AdType.INTERSTITIAL)) {
                    strG = jSONObject2.optString("click_url", null);
                    if (strG == null && !TextUtils.isEmpty(strOptString3) && (strG = f(strOptString3)) == null) {
                        strG = a(s, strOptString3);
                    }
                    strOptString = jSONObject2.optString("video", null);
                } else {
                    strG = g(strOptString3);
                    if (strG == null) {
                        strG = f(strOptString3);
                        strOptString = null;
                    } else {
                        strOptString = null;
                    }
                }
                String strOptString4 = jSONObject2.optString(m);
                Logger.d(a, "ad_id = " + strOptString2);
                Logger.d(a, "creative_id = " + strOptString4);
                Logger.d(a, "video_url = " + strOptString);
                Logger.d(a, "click_url = " + strG);
                com.safedk.android.analytics.brandsafety.creatives.b.a aVar = new com.safedk.android.analytics.brandsafety.creatives.b.a(adType, strOptString2, strOptString4, strG, strOptString, strA);
                if (e(strOptString3)) {
                    aVar.a(strOptString2.hashCode());
                }
                Logger.d(a, String.format("Added creative info. ad type: %s, creative id: %s, ad id: %s, video url: %s, click url: %s, hashcode: %s", adType, strOptString4, strOptString2, strOptString, strG, Integer.valueOf(aVar.k())));
                return Arrays.asList(aVar);
            }
            return null;
        } catch (Throwable th) {
            com.safedk.android.analytics.a.d.b().a(th, str2, com.safedk.android.utils.b.g, str, map);
        }
    }

    private boolean e(String str) {
        return !TextUtils.isEmpty(str);
    }

    private String f(String str) {
        String strA = a(r, str);
        Logger.d(a, "found click url: " + strA);
        return strA;
    }

    private String a(Pattern pattern, String str) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find() || matcher.groupCount() <= 0) {
            return null;
        }
        return matcher.group(1);
    }

    private String g(String str) {
        Matcher matcher = t.matcher(str);
        if (matcher.find()) {
            return f(matcher.group(0));
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, String> a(String str, String str2) {
        String str3;
        try {
            String[] strArrSplit = str2.split("clcode=");
            if (strArrSplit.length > 0) {
                String[] strArrSplit2 = strArrSplit[1].split("\\&");
                if (strArrSplit2.length > 0) {
                    str3 = strArrSplit2[0];
                }
                return new Pair<>(str3, null);
            }
            Logger.d(a, "cant split string by clcode. string: " + str2);
        } catch (Exception e2) {
            Logger.e(a, "cant extract ad id from: " + str2);
        }
        str3 = null;
        return new Pair<>(str3, null);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public Pair<String, List<String>> a(Set<String> set) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public int d(String str) {
        Logger.d(a, "getHashCodeFromWebViewHtml");
        String str2 = (String) a(str, str).first;
        if (str2 == null) {
            return 0;
        }
        Logger.d(a, String.format("ad id %s, hashcode: %s, from webview html: %s, ", str2, Integer.valueOf(str2.hashCode()), str));
        return str2.hashCode();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.a
    public boolean a() {
        return false;
    }
}
