package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class fe extends fb {
    private final n a;

    fe(n nVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super(p.a("adtoken_zone", appLovinSdkImpl), appLovinAdLoadListener, appLovinSdkImpl);
        this.a = nVar;
    }

    @Override // com.applovin.impl.sdk.fb
    Map<String, String> b() {
        HashMap map = new HashMap(2);
        map.put("adtoken", gh.c(this.a.a()));
        map.put("adtoken_prefix", gh.c(this.a.c()));
        return map;
    }

    @Override // com.applovin.impl.sdk.fb
    protected m c() {
        return m.f;
    }
}
