package com.safedk.android.analytics.brandsafety.creatives.b;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {
    private static final String n = "destAppId";
    private String o;

    public a(BrandSafetyUtils.AdType adType, String str, String str2, String str3, String str4, String str5) {
        super(adType, com.safedk.android.utils.b.g, str, str2, str3, str4);
        this.o = str5;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.b.c
    public JSONObject a() {
        JSONObject jSONObjectA = super.a();
        try {
            jSONObjectA.put(n, this.o);
        } catch (JSONException e) {
        }
        return jSONObjectA;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.b.c
    public boolean b() {
        return TextUtils.isEmpty(i()) || TextUtils.isEmpty(h());
    }
}
