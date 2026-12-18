package com.applovin.impl.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class e extends LinkedHashMap<String, d> {
    final /* synthetic */ b a;

    private e(b bVar) {
        this.a = bVar;
    }

    /* synthetic */ e(b bVar, c cVar) {
        this(bVar);
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<String, d> entry) {
        return size() > ((Integer) this.a.a.get(ee.dO)).intValue();
    }
}
