package com.applovin.impl.sdk;

import android.text.TextUtils;
import android.util.Base64;
import com.safedk.android.internal.special.SpecialsBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class n {
    private final AppLovinSdkImpl a;
    private final String b;

    n(String str, AppLovinSdkImpl appLovinSdkImpl) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Identifier is empty");
        }
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.b = str;
        this.a = appLovinSdkImpl;
    }

    private String a(eg egVar) {
        for (String str : this.a.getAsList(egVar)) {
            if (this.b.startsWith(str)) {
                return str;
            }
        }
        return null;
    }

    String a() {
        return this.b;
    }

    o b() {
        if (a(ee.dq) != null) {
            return o.b;
        }
        return a(ee.dr) != null ? o.c : o.a;
    }

    String c() {
        String strA = a(ee.dq);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strA2 = a(ee.dr);
        if (TextUtils.isEmpty(strA2)) {
            return null;
        }
        return strA2;
    }

    JSONObject d() {
        if (b() == o.c) {
            try {
                try {
                    JSONObject jSONObject = new JSONObject(SpecialsBridge.stringInit(Base64.decode(this.b.substring(c().length()), 0), "UTF-8"));
                    this.a.getLogger().d("AdToken", "Decoded token into ad response: " + jSONObject);
                    return jSONObject;
                } catch (JSONException e) {
                    this.a.getLogger().e("AdToken", "Unable to decode token '" + this.b + "' into JSON", e);
                    return null;
                }
            } catch (Throwable th) {
                this.a.getLogger().e("AdToken", "Unable to process ad response from token '" + this.b + "'", th);
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.b != null) {
            return this.b.equals(nVar.b);
        }
        return nVar.b == null;
    }

    public int hashCode() {
        if (this.b != null) {
            return this.b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "AdToken{id=" + gh.a(32, this.b) + ", type=" + b() + '}';
    }
}
