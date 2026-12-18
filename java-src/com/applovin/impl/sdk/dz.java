package com.applovin.impl.sdk;

import com.smaato.soma.bannerutilities.constant.Values;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
abstract class dz extends eb {
    protected dz(String str, AppLovinSdkImpl appLovinSdkImpl) {
        super(str, appLovinSdkImpl);
    }

    protected void a(String str, JSONObject jSONObject, ai aiVar) {
        ea eaVar = new ea(this, Values.POST, new JSONObject(), "Repeat" + this.c, this.d, aiVar);
        eaVar.a(aj.a(str, null, this.d));
        eaVar.b(aj.c(str, null, this.d));
        eaVar.a(jSONObject);
        eaVar.c(((Integer) this.d.get(ee.j)).intValue());
        eaVar.a(ee.m);
        eaVar.b(ee.q);
        eaVar.run();
    }
}
