package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import com.smaato.soma.bannerutilities.constant.Values;

/* JADX INFO: loaded from: classes2.dex */
class ga extends eb {
    private com.applovin.impl.a.g a;
    private final AppLovinAdLoadListener b;

    ga(com.applovin.impl.a.g gVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskResolveVastWrapper", appLovinSdkImpl);
        this.b = appLovinAdLoadListener;
        this.a = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.e.e(this.c, "Failed to resolve VAST wrapper due to error code " + i);
        if (i == -103) {
            gh.a(this.b, this.a.g(), i, this.d);
        } else {
            com.applovin.impl.a.n.a(this.a, this.b, i == -102 ? com.applovin.impl.a.h.d : com.applovin.impl.a.h.c, i, this.d);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String strA = com.applovin.impl.a.n.a(this.a);
        if (!gh.isValidString(strA)) {
            this.e.e(this.c, "Resolving VAST failed. Could not find resolution URL");
            a(-1);
            return;
        }
        this.e.d(this.c, "Resolving VAST ad with depth " + this.a.a() + " at " + strA);
        try {
            gb gbVar = new gb(this, Values.GET, gj.a, "RepeatResolveVastWrapper", this.d);
            gbVar.a(strA);
            gbVar.b(((Integer) this.d.get(ee.dw)).intValue());
            gbVar.c(((Integer) this.d.get(ee.dv)).intValue());
            this.d.getTaskManager().a(gbVar);
        } catch (Throwable th) {
            this.e.e(this.c, "Unable to resolve VAST wrapper", th);
            a(-1);
        }
    }
}
