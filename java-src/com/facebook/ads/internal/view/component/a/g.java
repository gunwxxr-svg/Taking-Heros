package com.facebook.ads.internal.view.component.a;

import android.net.Uri;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class g {
    public static l a(e eVar, int i, int i2, boolean z) {
        com.facebook.ads.internal.adapters.b.h hVarA = eVar.k() == 1 ? eVar.g().b().a() : eVar.g().b().b();
        com.facebook.ads.internal.adapters.b.l lVar = eVar.g().d().get(0);
        com.facebook.ads.internal.a.b bVarA = com.facebook.ads.internal.a.c.a(eVar.a(), eVar.b(), eVar.g().c(), Uri.parse(eVar.g().d().get(0).b().a()), new HashMap(), false, true);
        if (!eVar.g().d().get(0).d() || !(bVarA instanceof com.facebook.ads.internal.a.i)) {
            return null;
        }
        h hVar = new h(eVar, hVarA, i, i2, (com.facebook.ads.internal.a.i) bVarA, z);
        hVar.a(lVar);
        return hVar;
    }
}
