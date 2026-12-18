package com.facebook.ads.internal.view.e.a;

import com.facebook.ads.internal.adapters.b.l;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private final int a;
    private final int b;
    private final l c;

    b(int i, int i2, l lVar) {
        this.a = i;
        this.b = i2;
        this.c = lVar;
    }

    public Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("cardind", this.a + "");
        map.put("cardcnt", this.b + "");
        return map;
    }

    public int b() {
        return this.a;
    }

    public l c() {
        return this.c;
    }
}
