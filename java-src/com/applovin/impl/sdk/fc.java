package com.applovin.impl.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class fc extends fw<JSONObject> {
    final /* synthetic */ fb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    fc(fb fbVar, String str, JSONObject jSONObject, String str2, AppLovinSdkImpl appLovinSdkImpl) {
        super(str, jSONObject, str2, appLovinSdkImpl);
        this.a = fbVar;
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(int i) {
        this.a.b(i);
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(JSONObject jSONObject, int i) {
        if (i != 200) {
            this.a.b(i);
            return;
        }
        by.b(jSONObject, "fetch_ad_latency_millis", this.h.a(), this.d);
        by.b(jSONObject, "fetch_ad_response_size", this.h.b(), this.d);
        this.a.b(jSONObject);
    }
}
