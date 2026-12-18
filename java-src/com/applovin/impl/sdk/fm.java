package com.applovin.impl.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class fm extends eb {
    private final JSONObject a;
    private final JSONObject b;

    fm(JSONObject jSONObject, JSONObject jSONObject2, AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskLoadAdapterAd", appLovinSdkImpl);
        if (jSONObject == null) {
            throw new IllegalArgumentException("No ad object specified");
        }
        if (jSONObject2 == null) {
            throw new IllegalArgumentException("No response specified");
        }
        this.a = jSONObject;
        this.b = jSONObject2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.d.getMediationService().a(new co(this.a, this.b, m.e, this.d));
        } catch (Throwable th) {
            this.e.e(this.c, "Unable to prepare adapter ad", th);
        }
    }
}
