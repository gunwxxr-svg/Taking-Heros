package com.safedk.android.analytics.brandsafety;

import com.safedk.android.SafeDK;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j implements g {
    public static final int a = 2;
    private static final String b = "ImageUploadManager";
    private static final String c = "response";
    private static final String d = "action";
    private static final String e = "details";
    private static final String f = "type";
    private static final String g = "hash";
    private static final String h = "sdk";
    private static final String i = "keys";
    private static final String j = "access_key";
    private static final String k = "policy";
    private static final String l = "signature";
    private static final String m = "key_prefix";
    private static final String n = "upload";
    private static final String o = "discard";
    private static j p;
    private static final Object q = new Object();
    private int t;
    private d r = SafeDK.getInstance().o();
    private InterstitialFinder s = SafeDK.getInstance().p();
    private Map<BrandSafetyUtils.AdType, f> u = new HashMap();

    private j() {
        h.a(this);
        this.u.put(BrandSafetyUtils.AdType.INTERSTITIAL, this.s);
        this.u.put(BrandSafetyUtils.AdType.MEDIUMRECTANGLE, this.r);
        this.u.put(BrandSafetyUtils.AdType.BANNER, this.r);
        this.u.put(BrandSafetyUtils.AdType.NATIVE, this.r);
        this.t = SafeDK.getInstance().r();
        Logger.d(b, "Max images to upload = " + this.t);
    }

    public static synchronized j a() {
        if (p == null) {
            p = new j();
        }
        return p;
    }

    public synchronized JSONArray b() {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        if (this.s != null) {
            a(jSONArray, this.s.i(), BrandSafetyUtils.AdType.INTERSTITIAL);
        }
        if (this.r != null) {
            a(jSONArray, this.r.a(), BrandSafetyUtils.AdType.BANNER);
            a(jSONArray, this.r.b(), BrandSafetyUtils.AdType.MEDIUMRECTANGLE);
            a(jSONArray, this.r.c(), BrandSafetyUtils.AdType.NATIVE);
        }
        return jSONArray;
    }

    private void a(JSONArray jSONArray, Map<String, Set<String>> map, BrandSafetyUtils.AdType adType) {
        if (map != null) {
            try {
                if (map.size() > 0) {
                    for (String str : map.keySet()) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", adType);
                        String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(str);
                        if (sdkUUIDByPackage == null) {
                            jSONObject.put("sdk", str);
                        } else {
                            jSONObject.put("sdk", sdkUUIDByPackage);
                        }
                        jSONObject.put("hash", new JSONArray((Collection) map.get(str)));
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (JSONException e2) {
                Logger.e(b, "Failed to generate upload info for banners", e2);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.g
    public void a(String str) {
        try {
            synchronized (q) {
                try {
                    Logger.d(b, "Response from server: " + str);
                    JSONObject jSONObject = new JSONObject(str);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("response");
                    if (jSONArrayOptJSONArray != null) {
                        a aVar = new a(jSONObject.getString(j), jSONObject.getString(k), jSONObject.getString("signature"), jSONObject.getString(m));
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            String string = jSONArrayOptJSONArray.getJSONObject(i2).getString("action");
                            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.getJSONObject(i2).optJSONArray(e);
                            Logger.d(b, "Action = " + string + " Details: " + jSONArrayOptJSONArray2);
                            if (jSONArrayOptJSONArray2 != null) {
                                switch (string) {
                                    case "upload":
                                        Logger.d(b, "Handle upload request");
                                        a(aVar, jSONArrayOptJSONArray2);
                                        break;
                                    case "discard":
                                        Logger.d(b, "Handle discard request");
                                        a(jSONArrayOptJSONArray2);
                                        break;
                                    default:
                                        Logger.d(b, "Unrecognized action received from server: " + string);
                                        break;
                                }
                            }
                        }
                    } else {
                        Logger.d(b, "Response from server: no action required");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (JSONException e2) {
            Logger.e(b, "Failed to parse json response from server");
        } catch (Throwable th2) {
            Logger.e(b, "Failed to handle response from server", th2);
            new com.safedk.android.analytics.a.c().b(th2);
        }
    }

    private void a(a aVar, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                String string = jSONArray.getJSONObject(i2).getString("type");
                JSONArray jSONArray2 = jSONArray.getJSONObject(i2).getJSONArray(i);
                Logger.d(b, "Type = " + string + " Keys = " + jSONArray2);
                BrandSafetyUtils.AdType adTypeValueOf = BrandSafetyUtils.AdType.valueOf(string);
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    arrayList.add(new b(adTypeValueOf, jSONArray2.getString(i3)));
                }
            } catch (IllegalArgumentException e2) {
                Logger.e(b, "Ad type not supported", e2);
            } catch (JSONException e3) {
                Logger.e(b, "Failed to parse upload details from server", e3);
            } catch (Throwable th) {
                Logger.e(b, "Failed to parse upload details from server", th);
                new com.safedk.android.analytics.a.c().b(th);
            }
        }
        Collections.sort(arrayList);
        int size = arrayList.size() > this.t ? this.t : arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            b bVar = (b) arrayList.get(i4);
            f fVar = this.u.get(bVar.a);
            if (fVar != null) {
                fVar.a(aVar, bVar.b);
            } else {
                Logger.d(b, "Upload: Handler not found for ad type " + bVar.a.name());
            }
        }
    }

    private void a(JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                String string = jSONArray.getJSONObject(i2).getString("type");
                JSONArray jSONArray2 = jSONArray.getJSONObject(i2).getJSONArray(i);
                BrandSafetyUtils.AdType adTypeValueOf = BrandSafetyUtils.AdType.valueOf(string);
                f fVar = this.u.get(adTypeValueOf);
                if (fVar != null) {
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        fVar.c(jSONArray2.getString(i3));
                    }
                } else {
                    Logger.d(b, "Discard: Handler not found for ad type " + adTypeValueOf.name());
                }
            } catch (JSONException e2) {
                Logger.e(b, "Failed to parse upload details from server");
                return;
            } catch (Throwable th) {
                Logger.e(b, "Failed to parse upload details from server", th);
                new com.safedk.android.analytics.a.c().b(th);
                return;
            }
        }
    }

    class a {
        String a;
        String b;
        String c;
        String d;

        a(String str, String str2, String str3, String str4) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }

        String a() {
            return this.a;
        }

        String b() {
            return this.b;
        }

        String c() {
            return this.c;
        }

        String d() {
            return this.d;
        }
    }

    private class b implements Comparable {
        BrandSafetyUtils.AdType a;
        String b;

        b(BrandSafetyUtils.AdType adType, String str) {
            this.a = adType;
            this.b = str;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object compareTo) {
            return this.a.ordinal() - ((b) compareTo).a.ordinal();
        }
    }
}
