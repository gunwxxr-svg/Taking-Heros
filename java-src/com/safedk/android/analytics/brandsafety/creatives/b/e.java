package com.safedk.android.analytics.brandsafety.creatives.b;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e extends c {
    private static final String n = "sdkAdType";
    private static final String o = "videoLength";
    private static final String p = "customEndCard";
    private static final String q = "playableUrl";
    private static final String r = "cpvi";
    private static final String s = "customEndCard";
    private static final String t = "playableAd";
    private String u;
    private String v;
    private String w;
    private int x;

    public e(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7) {
        super(BrandSafetyUtils.AdType.INTERSTITIAL, com.safedk.android.utils.b.e, str, str2, str3, str4);
        this.u = str5;
        this.x = i;
        this.v = str7;
        this.w = str6;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.b.c
    public JSONObject a() {
        JSONObject jSONObjectA = super.a();
        try {
            jSONObjectA.put(n, this.u);
            jSONObjectA.put("videoLength", this.x);
            jSONObjectA.put("customEndCard", this.v);
            jSONObjectA.put(q, this.w);
        } catch (JSONException e) {
        }
        return jSONObjectA;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.b.c
    public boolean b() {
        boolean z = TextUtils.isEmpty(i()) || TextUtils.isEmpty(h());
        if (!z) {
            switch (this.u) {
                case "cpvi":
                    return TextUtils.isEmpty(this.m);
                case "customEndCard":
                    return TextUtils.isEmpty(this.v);
                case "playableAd":
                    return TextUtils.isEmpty(this.w);
                default:
                    return z;
            }
        }
        return z;
    }
}
