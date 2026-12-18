package com.applovin.impl.sdk;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class ba {
    private final AppLovinSdkImpl a;
    private final Map<String, Long> b = new HashMap();

    ba(AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = appLovinSdkImpl;
    }

    private void d() {
        try {
            this.a.put(ej.h, b().toString());
        } catch (Throwable th) {
            this.a.getLogger().e("GlobalStatsManager", "Unable to save stats", th);
        }
    }

    long a(String str) {
        return a(str, 1L);
    }

    long a(String str, long j) {
        long jLongValue;
        synchronized (this.b) {
            Long l = this.b.get(str);
            if (l == null) {
                l = 0L;
            }
            jLongValue = l.longValue() + j;
            this.b.put(str, Long.valueOf(jLongValue));
        }
        d();
        return jLongValue;
    }

    void a() {
        synchronized (this.b) {
            this.b.clear();
        }
        d();
    }

    long b(String str) {
        long jLongValue;
        synchronized (this.b) {
            Long l = this.b.get(str);
            if (l == null) {
                l = 0L;
            }
            jLongValue = l.longValue();
        }
        return jLongValue;
    }

    JSONObject b() throws JSONException {
        JSONObject jSONObject;
        synchronized (this.b) {
            jSONObject = new JSONObject();
            for (Map.Entry<String, Long> entry : this.b.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    void b(String str, long j) {
        synchronized (this.b) {
            this.b.put(str, Long.valueOf(j));
        }
        d();
    }

    void c() {
        try {
            JSONObject jSONObject = new JSONObject((String) this.a.get(ej.h, "{}"));
            synchronized (this.b) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        this.b.put(next, Long.valueOf(jSONObject.getLong(next)));
                    } catch (JSONException e) {
                    }
                }
            }
        } catch (Throwable th) {
            this.a.getLogger().e("GlobalStatsManager", "Unable to load stats", th);
        }
    }

    void c(String str) {
        synchronized (this.b) {
            this.b.remove(str);
        }
        d();
    }
}
