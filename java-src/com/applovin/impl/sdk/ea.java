package com.applovin.impl.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class ea extends fw<JSONObject> {
    final /* synthetic */ ai a;
    final /* synthetic */ dz b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ea(dz dzVar, String str, JSONObject jSONObject, String str2, AppLovinSdkImpl appLovinSdkImpl, ai aiVar) {
        super(str, jSONObject, str2, appLovinSdkImpl);
        this.b = dzVar;
        this.a = aiVar;
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(int i) {
        this.a.a(i);
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(JSONObject jSONObject, int i) {
        this.a.a(jSONObject, i);
    }
}
