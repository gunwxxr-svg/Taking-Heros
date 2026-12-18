package com.applovin.impl.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class ez extends fw<JSONObject> {
    final /* synthetic */ ey a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ez(ey eyVar, String str, JSONObject jSONObject, String str2, AppLovinSdkImpl appLovinSdkImpl) {
        super(str, jSONObject, str2, appLovinSdkImpl);
        this.a = eyVar;
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(int i) {
        this.e.e(a(), "Unable to fetch basic SDK settings: server returned " + i);
        this.d.a(false);
    }

    @Override // com.applovin.impl.sdk.fw, com.applovin.impl.sdk.ai
    public void a(JSONObject jSONObject, int i) {
        aj.a(jSONObject, this.d);
        this.e.i(a(), "Executing initialize SDK...");
        this.d.getTaskManager().a(new ff(this.d));
        aj.b(jSONObject, this.d);
        this.e.i(a(), "Finished executing initialize SDK");
    }
}
