package com.facebook.ads.internal.k;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final String a;
    private final Map<String, String> b;
    private final String c;

    public b(String str, Map<String, String> map) {
        this(str, map, false);
    }

    public b(String str, Map<String, String> map, boolean z) {
        this.a = str;
        this.b = map;
        this.c = z ? "1" : "0";
    }

    public Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("stacktrace", this.a);
        map.put("caught_exception", this.c);
        map.putAll(this.b);
        return map;
    }
}
