package com.facebook.ads.internal.view.component.a;

import android.net.Uri;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static c a(e eVar) {
        c fVar;
        com.facebook.ads.internal.adapters.b.h hVarA = eVar.k() == 1 ? eVar.g().b().a() : eVar.g().b().b();
        com.facebook.ads.internal.adapters.b.l lVar = eVar.g().d().get(0);
        double dA = a.a(lVar);
        boolean zD = eVar.g().d().get(0).d();
        boolean zA = a.a(eVar.k(), eVar.j(), dA);
        com.facebook.ads.internal.a.b bVarA = com.facebook.ads.internal.a.c.a(eVar.a(), eVar.b(), "", Uri.parse(eVar.g().d().get(0).b().a()), new HashMap());
        if (zD && bVarA != null && (bVarA instanceof com.facebook.ads.internal.a.j)) {
            fVar = eVar.k() == 1 ? new j(eVar, hVarA) : new i(eVar, hVarA);
        } else if (zA) {
            fVar = new b(eVar, hVarA, eVar.k() == 2);
        } else {
            fVar = new f(eVar, a.a(dA), hVarA);
        }
        fVar.a(lVar, eVar.g().c(), dA);
        return fVar;
    }
}
