package com.applovin.impl.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class ex extends fw<JSONObject> {
    final /* synthetic */ ew a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ex(ew ewVar, String str, JSONObject jSONObject, String str2, AppLovinSdkImpl appLovinSdkImpl) {
        super(str, jSONObject, str2, appLovinSdkImpl);
        this.a = ewVar;
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(int i) {
        this.a.h.onPostbackFailure(this.a.a, i);
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(JSONObject jSONObject, int i) {
        this.a.h.onPostbackSuccess(this.a.a);
    }
}
