package com.applovin.impl.sdk;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class dr {
    private static dr d;
    private final Map<ar, String> a = new HashMap(1);
    private final Map<ar, Map<String, String>> b = new HashMap(1);
    private final Object c = new Object();

    private dr() {
    }

    public static synchronized dr a() {
        if (d == null) {
            d = new dr();
        }
        return d;
    }

    public Map<String, String> a(ar arVar) {
        Map<String, String> mapRemove;
        synchronized (this.c) {
            mapRemove = this.b.remove(arVar);
        }
        return mapRemove;
    }

    public void a(ar arVar, String str) {
        synchronized (this.c) {
            this.a.put(arVar, str);
        }
    }

    public void a(ar arVar, Map<String, String> map) {
        synchronized (this.c) {
            this.b.put(arVar, map);
        }
    }

    public String b(ar arVar) {
        String strRemove;
        synchronized (this.c) {
            strRemove = this.a.remove(arVar);
        }
        return strRemove;
    }
}
