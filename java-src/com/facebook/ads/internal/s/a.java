package com.facebook.ads.internal.s;

import android.text.TextUtils;
import com.facebook.ads.internal.w.b.k;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private final String a;
    private final double b = System.currentTimeMillis() / 1000.0d;
    private final double c;
    private final String d;
    private final Map<String, String> e;
    private final f f;
    private final g g;
    private final boolean h;

    /* JADX INFO: renamed from: com.facebook.ads.internal.s.a$a, reason: collision with other inner class name */
    public static class C0050a {
        private String a;
        private double b;
        private String c;
        private Map<String, String> d;
        private f e;
        private g f;
        private boolean g;

        public C0050a a(double d) {
            this.b = d;
            return this;
        }

        public C0050a a(f fVar) {
            this.e = fVar;
            return this;
        }

        public C0050a a(g gVar) {
            this.f = gVar;
            return this;
        }

        public C0050a a(String str) {
            this.a = str;
            return this;
        }

        public C0050a a(Map<String, String> map) {
            this.d = map;
            return this;
        }

        public C0050a a(boolean z) {
            this.g = z;
            return this;
        }

        public a a() {
            return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        public C0050a b(String str) {
            this.c = str;
            return this;
        }
    }

    public a(String str, double d, String str2, Map<String, String> map, f fVar, g gVar, boolean z) {
        this.a = str;
        this.c = d;
        this.d = str2;
        this.f = fVar;
        this.g = gVar;
        this.h = z;
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        if (f()) {
            map2.put("analog", k.a(com.facebook.ads.internal.l.a.a()));
        }
        this.e = a(map2);
    }

    private static Map<String, String> a(Map<String, String> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value != null) {
                map2.put(key, value);
            }
        }
        return map2;
    }

    public String a() {
        return this.a;
    }

    public double b() {
        return this.b;
    }

    public double c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public Map<String, String> e() {
        return this.e;
    }

    final boolean f() {
        return this.f == f.a;
    }

    final boolean g() {
        return !TextUtils.isEmpty(this.a);
    }

    public f h() {
        return this.f;
    }

    public g i() {
        return this.g;
    }
}
