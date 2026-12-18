package com.applovin.impl.sdk;

import com.applovin.nativeAds.AppLovinNativeAdLoadListener;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class fd extends fb {
    private final int a;
    private final AppLovinNativeAdLoadListener b;

    public fd(String str, int i, AppLovinSdkImpl appLovinSdkImpl, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        super(p.b(str, appLovinSdkImpl), null, appLovinSdkImpl);
        this.a = i;
        this.b = appLovinNativeAdLoadListener;
    }

    @Override // com.applovin.impl.sdk.fb
    protected eb a(JSONObject jSONObject) {
        return new fu(jSONObject, this.d, this.b);
    }

    @Override // com.applovin.impl.sdk.fb
    protected String a(Map<String, String> map) {
        return aj.b("nad", map, this.d);
    }

    @Override // com.applovin.impl.sdk.fb
    protected void a(int i) {
        if (this.b != null) {
            this.b.onNativeAdsFailedToLoad(i);
        }
    }

    @Override // com.applovin.impl.sdk.fb
    protected String b(Map<String, String> map) {
        return aj.d("nad", map, this.d);
    }

    @Override // com.applovin.impl.sdk.fb
    Map<String, String> b() {
        Map<String, String> mapB = super.b();
        mapB.put("slot_count", Integer.toString(this.a));
        return mapB;
    }
}
