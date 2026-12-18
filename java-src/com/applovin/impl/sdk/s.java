package com.applovin.impl.sdk;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdk;
import com.ironsource.sdk.constants.Constants;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s implements cn, AppLovinAd {
    protected final JSONObject a;
    protected final JSONObject b;
    protected final AppLovinSdkImpl c;
    protected final m d;
    protected final Object e;
    private p f;
    private final long g;
    private au h;

    s(JSONObject jSONObject, JSONObject jSONObject2, m mVar, AppLovinSdkImpl appLovinSdkImpl) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("No ad object specified");
        }
        if (jSONObject2 == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = jSONObject;
        this.b = jSONObject2;
        this.d = mVar;
        this.c = appLovinSdkImpl;
        this.e = new Object();
        this.g = System.currentTimeMillis();
    }

    private String a() {
        String string;
        synchronized (this.e) {
            string = this.a.toString();
        }
        char[] charArray = string.toCharArray();
        Arrays.sort(charArray);
        return new String(charArray) + getType() + getSize() + n();
    }

    void a(au auVar) {
        this.h = auVar;
    }

    public boolean equals(Object obj) {
        Object objB;
        if (!(obj instanceof au) || (objB = ((au) obj).b()) == null) {
            objB = obj;
        }
        if (this == objB) {
            return true;
        }
        if (objB == null || getClass() != objB.getClass()) {
            return false;
        }
        s sVar = (s) objB;
        if (this.f == null ? sVar.f != null : !this.f.equals(sVar.f)) {
            return false;
        }
        if (this.d != sVar.d) {
            return false;
        }
        return a().equals(sVar.a());
    }

    public boolean f() {
        this.c.getLogger().e("AppLovinAdBase", "Attempting to invoke hasVideoUrl() from base ad class");
        return false;
    }

    public long getAdIdNumber() {
        return by.a(this.a, "ad_id", -1L, (AppLovinSdk) this.c);
    }

    public String getAdValue(String str) {
        JSONObject jSONObjectA;
        if (TextUtils.isEmpty(str) || (jSONObjectA = by.a(this.a, "ad_values", (JSONObject) null, this.c)) == null || jSONObjectA.length() <= 0) {
            return null;
        }
        return by.a(jSONObjectA, str, (String) null, this.c);
    }

    public AppLovinAdSize getSize() {
        return AppLovinAdSize.fromString(by.a(this.b, "ad_size", (String) null, this.c));
    }

    public AppLovinAdType getType() {
        return AppLovinAdType.fromString(by.a(this.b, "ad_type", (String) null, this.c));
    }

    public String getZoneId() {
        if (t().m()) {
            return null;
        }
        return by.a(this.b, "zone_id", (String) null, this.c);
    }

    public int hashCode() {
        return this.f.hashCode() + a().hashCode() + this.d.ordinal();
    }

    public boolean isVideoAd() {
        return this.a.has("is_video_ad") ? by.a(this.a, "is_video_ad", (Boolean) false, (AppLovinSdk) this.c).booleanValue() : f();
    }

    public long l() {
        return this.g;
    }

    public q m() {
        return q.a(by.a(this.b, "type", q.b.toString(), this.c));
    }

    public String n() {
        String strA = by.a(this.a, "clcode", "", this.c);
        return gh.isValidString(strA) ? strA : by.a(this.b, "clcode", "", this.c);
    }

    String o() {
        return by.a(this.a, "pk", "NA", this.c);
    }

    String p() {
        return by.a(this.a, "sk1", (String) null, this.c);
    }

    String q() {
        return by.a(this.a, "sk2", (String) null, this.c);
    }

    long r() {
        return by.a(this.b, "fetch_ad_latency_millis", -1L, (AppLovinSdk) this.c);
    }

    long s() {
        return by.a(this.b, "fetch_ad_response_size", -1L, (AppLovinSdk) this.c);
    }

    public p t() {
        if (this.f != null) {
            return this.f;
        }
        this.f = p.a(getSize(), getType(), m(), by.a(this.b, "zone_id", (String) null, this.c), this.c);
        return this.f;
    }

    public String toString() {
        String string;
        synchronized (this.e) {
            string = this.a.toString();
        }
        return Constants.RequestParameters.LEFT_BRACKETS + getClass().getSimpleName() + " #" + getAdIdNumber() + " adType=" + getType() + ", adSize=" + getSize() + ", source=" + u() + ", adObject=" + string + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    m u() {
        return this.d;
    }

    au v() {
        return this.h;
    }
}
