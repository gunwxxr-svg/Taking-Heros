package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
abstract class fp extends eb {
    private final AppLovinAdLoadListener a;
    private final fq b;

    fp(com.applovin.impl.a.g gVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskProcessVastResponse", appLovinSdkImpl);
        if (gVar == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        this.a = appLovinAdLoadListener;
        this.b = (fq) gVar;
    }

    public static fp a(gj gjVar, com.applovin.impl.a.g gVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        return new fs(gjVar, gVar, appLovinAdLoadListener, appLovinSdkImpl);
    }

    public static fp a(JSONObject jSONObject, JSONObject jSONObject2, m mVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        return new fr(new fq(jSONObject, jSONObject2, mVar, appLovinSdkImpl), appLovinAdLoadListener, appLovinSdkImpl);
    }

    void a(com.applovin.impl.a.h hVar) {
        this.e.e(this.c, "Failed to process VAST response due to VAST error code " + hVar);
        com.applovin.impl.a.n.a(this.b, this.a, hVar, -6, this.d);
    }

    protected void a(gj gjVar) {
        int iA = this.b.a();
        this.e.d(this.c, "Finished parsing XML at depth " + iA);
        this.b.a(gjVar);
        if (!com.applovin.impl.a.n.a(gjVar)) {
            if (!com.applovin.impl.a.n.b(gjVar)) {
                this.e.e(this.c, "VAST response is an error");
                a(com.applovin.impl.a.h.f);
                return;
            } else {
                this.e.d(this.c, "VAST response is inline. Rendering ad...");
                this.d.getTaskManager().a(new fv(this.b, this.a, this.d));
                return;
            }
        }
        int iIntValue = ((Integer) this.d.get(ee.du)).intValue();
        if (iA >= iIntValue) {
            this.e.e(this.c, "Reached beyond max wrapper depth of " + iIntValue);
            a(com.applovin.impl.a.h.e);
        } else {
            this.e.d(this.c, "VAST response is wrapper. Resolving...");
            this.d.getTaskManager().a(new ga(this.b, this.a, this.d));
        }
    }
}
