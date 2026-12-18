package com.applovin.impl.sdk;

import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class d {
    private final String a;
    private final String b;
    private final String c;
    private final long d;
    private final Map<String, Long> e;

    private d(String str, String str2, String str3) {
        this.e = new HashMap();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = System.currentTimeMillis();
    }

    /* synthetic */ d(String str, String str2, String str3, c cVar) {
        this(str, str2, str3);
    }

    private JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pk", this.a);
        jSONObject.put(CampaignEx.JSON_KEY_ST_TS, this.d);
        if (!TextUtils.isEmpty(this.b)) {
            jSONObject.put("sk1", this.b);
        }
        if (!TextUtils.isEmpty(this.c)) {
            jSONObject.put("sk2", this.c);
        }
        for (Map.Entry<String, Long> entry : this.e.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() throws JSONException {
        return a().toString();
    }

    void a(String str, long j) {
        this.e.put(str, Long.valueOf(j));
    }

    public String toString() {
        return "[AdEventStats pk: " + this.a + ", size: " + this.e.size() + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
