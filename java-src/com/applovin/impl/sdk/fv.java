package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class fv extends eb {
    private com.applovin.impl.a.g a;
    private final AppLovinAdLoadListener b;

    fv(com.applovin.impl.a.g gVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskRenderVastAd", appLovinSdkImpl);
        if (gVar == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        this.b = appLovinAdLoadListener;
        this.a = gVar;
    }

    private void a(com.applovin.impl.a.h hVar, Throwable th) {
        this.e.e(this.c, "Failed to render valid VAST ad", th);
        com.applovin.impl.a.n.a(this.a, this.b, hVar, -6, this.d);
    }

    @Override // java.lang.Runnable
    public void run() {
        com.applovin.impl.a.k kVarA;
        com.applovin.impl.a.k kVar = null;
        this.e.d(this.c, "Rendering VAST ad...");
        String strA = "";
        String strA2 = "";
        int size = this.a.b().size();
        HashSet hashSet = new HashSet(size);
        HashSet hashSet2 = new HashSet(size);
        Iterator<gj> it = this.a.b().iterator();
        com.applovin.impl.a.f fVarA = null;
        com.applovin.impl.a.o oVarA = null;
        while (true) {
            kVarA = kVar;
            if (!it.hasNext()) {
                try {
                    break;
                } catch (Throwable th) {
                    a(com.applovin.impl.a.h.c, th);
                    return;
                }
            }
            gj next = it.next();
            gj gjVarC = next.c(com.applovin.impl.a.n.a(next) ? com.my.target.bj.fI : com.my.target.bj.fH);
            if (gjVarC != null) {
                gj gjVarC2 = gjVarC.c("AdSystem");
                if (gjVarC2 != null) {
                    kVarA = com.applovin.impl.a.k.a(gjVarC2, kVarA, this.d);
                }
                strA = com.applovin.impl.a.n.a(gjVarC, "AdTitle", strA);
                strA2 = com.applovin.impl.a.n.a(gjVarC, "Description", strA2);
                com.applovin.impl.a.n.a(gjVarC.a(com.my.target.bj.fJ), hashSet, this.a, this.d);
                com.applovin.impl.a.n.a(gjVarC.a("Error"), hashSet2, this.a, this.d);
                gj gjVarB = gjVarC.b(com.my.target.bj.fK);
                if (gjVarB != null) {
                    for (gj gjVar : gjVarB.d()) {
                        gj gjVarB2 = gjVar.b(com.my.target.bj.fM);
                        if (gjVarB2 != null) {
                            oVarA = com.applovin.impl.a.o.a(gjVarB2, oVarA, this.a, this.d);
                        } else {
                            gj gjVarC3 = gjVar.c(com.my.target.bj.gx);
                            if (gjVarC3 != null) {
                                gj gjVarC4 = gjVarC3.c(com.my.target.bj.gy);
                                if (gjVarC4 != null) {
                                    fVarA = com.applovin.impl.a.f.a(gjVarC4, fVarA, this.a, this.d);
                                }
                            } else {
                                this.e.e(this.c, "Received and will skip rendering for an unidentified creative: " + gjVar);
                            }
                        }
                    }
                }
            } else {
                this.e.e(this.c, "Did not find wrapper or inline response for node: " + next);
            }
            kVar = kVarA;
        }
        com.applovin.impl.a.a aVarA = com.applovin.impl.a.a.ar().a(this.d).a(this.a.c()).b(this.a.d()).a(this.a.e()).a(this.a.f()).a(strA).b(strA2).a(kVarA).a(oVarA).a(fVarA).a(hashSet).b(hashSet2).a();
        com.applovin.impl.a.h hVarA = com.applovin.impl.a.n.a(aVarA);
        if (hVarA == null) {
            this.d.getTaskManager().a(new et(aVarA, this.b, this.d));
        } else {
            a(hVarA, null);
        }
    }
}
