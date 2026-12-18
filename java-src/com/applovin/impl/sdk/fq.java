package com.applovin.impl.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class fq extends com.applovin.impl.a.g {
    fq(JSONObject jSONObject, JSONObject jSONObject2, m mVar, AppLovinSdkImpl appLovinSdkImpl) {
        super(jSONObject, jSONObject2, mVar, appLovinSdkImpl);
    }

    void a(gj gjVar) {
        if (gjVar == null) {
            throw new IllegalArgumentException("No aggregated vast response specified");
        }
        this.a.add(gjVar);
    }
}
