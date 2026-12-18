package com.facebook.ads.internal.k;

import com.facebook.ads.internal.w.b.o;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a extends d {
    public a(String str, String str2) {
        double dB = o.b();
        String strC = o.c();
        HashMap map = new HashMap();
        map.put("key", str);
        map.put("value", str2);
        super(dB, strC, map);
    }

    @Override // com.facebook.ads.internal.k.d
    public String a() {
        return "client_response";
    }
}
