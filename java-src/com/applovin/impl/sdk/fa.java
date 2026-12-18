package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class fa extends fb {
    private final List<String> a;

    fa(List<String> list, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super(p.a(a(list), appLovinSdkImpl), appLovinAdLoadListener, appLovinSdkImpl);
        this.a = Collections.unmodifiableList(list);
    }

    private static String a(List<String> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("No zone identifiers specified");
        }
        return list.get(0);
    }

    @Override // com.applovin.impl.sdk.fb
    Map<String, String> b() {
        HashMap map = new HashMap(1);
        map.put("zone_ids", gh.c(ad.a(this.a, this.a.size())));
        return map;
    }

    @Override // com.applovin.impl.sdk.fb
    protected m c() {
        return m.d;
    }
}
