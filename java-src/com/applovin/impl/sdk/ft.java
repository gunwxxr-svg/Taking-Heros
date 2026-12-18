package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdk;
import com.ironsource.sdk.constants.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class ft extends eb {
    private final JSONObject a;
    private final JSONObject b;
    private final AppLovinAdLoadListener h;
    private final m i;

    ft(JSONObject jSONObject, JSONObject jSONObject2, m mVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskRenderAppLovinAd", appLovinSdkImpl);
        this.a = jSONObject;
        this.b = jSONObject2;
        this.i = mVar;
        this.h = appLovinAdLoadListener;
    }

    private fi a(String str) {
        return Constants.ParametersKeys.MAIN.equalsIgnoreCase(str) ? fi.a : fi.b;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.d(this.c, "Rendering ad...");
        l lVar = new l(this.a, this.b, this.i, this.d);
        boolean zBooleanValue = by.a(this.a, "vs_cache_immediately", (Boolean) false, (AppLovinSdk) this.d).booleanValue();
        boolean zBooleanValue2 = by.a(this.a, "vs_load_immediately", (Boolean) true, (AppLovinSdk) this.d).booleanValue();
        String strA = by.a(this.a, "vs_ad_cache_priority", "background", this.d);
        this.e.d(this.c, "Creating cache task...");
        ep epVar = new ep(lVar, this.h, this.d);
        epVar.a(zBooleanValue2);
        if (!lVar.b() || zBooleanValue) {
            this.d.getTaskManager().a(epVar);
        } else {
            this.d.getTaskManager().a(epVar, a(strA));
        }
    }
}
