package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinLogger;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class r {
    private final AppLovinSdkImpl a;
    private final AppLovinLogger b;
    private volatile boolean e;
    private final Object d = new Object();
    private LinkedHashSet<p> c = c();

    r(AppLovinSdkImpl appLovinSdkImpl) {
        this.a = appLovinSdkImpl;
        this.b = appLovinSdkImpl.getLogger();
    }

    private LinkedHashSet<p> b(JSONArray jSONArray) {
        LinkedHashSet<p> linkedHashSet = new LinkedHashSet<>(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectA = by.a(jSONArray, i, (JSONObject) null, this.a);
            this.b.d("AdZoneManager", "Loading zone: " + jSONObjectA + "...");
            linkedHashSet.add(p.a(by.a(jSONObjectA, "id", (String) null, this.a), jSONObjectA, this.a));
        }
        return linkedHashSet;
    }

    private LinkedHashSet<p> c() {
        LinkedHashSet<p> linkedHashSet = new LinkedHashSet<>();
        try {
            try {
                String str = (String) this.a.get(ej.d);
                if (gh.isValidString(str)) {
                    JSONArray jSONArray = new JSONArray(str);
                    if (jSONArray.length() > 0) {
                        linkedHashSet = b(jSONArray);
                    } else {
                        this.b.d("AdZoneManager", "Unable to inflate json string: " + str);
                    }
                }
            } catch (Throwable th) {
                this.b.e("AdZoneManager", "Encountered error retrieving persisted zones", th);
            }
            return linkedHashSet;
        } finally {
            if (!linkedHashSet.isEmpty()) {
                this.b.d("AdZoneManager", "Retrieved persisted zones: " + linkedHashSet);
                Iterator<p> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a(this.a);
                }
            }
        }
    }

    private void c(JSONArray jSONArray) {
        if (((Boolean) this.a.get(ee.cY)).booleanValue()) {
            this.b.d("AdZoneManager", "Persisting zones...");
            this.a.put(ej.d, jSONArray.toString());
        }
    }

    public LinkedHashSet<p> a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return new LinkedHashSet<>();
        }
        LinkedHashSet<p> linkedHashSet = new LinkedHashSet<>(jSONArray.length());
        LinkedHashSet<p> linkedHashSetB = null;
        synchronized (this.d) {
            if (!this.e) {
                this.b.d("AdZoneManager", "Found " + jSONArray.length() + " zone(s)...");
                linkedHashSetB = b(jSONArray);
                linkedHashSet = new LinkedHashSet<>(linkedHashSetB);
                linkedHashSet.removeAll(this.c);
                this.c = linkedHashSetB;
                this.e = true;
            }
        }
        if (linkedHashSetB == null) {
            return linkedHashSet;
        }
        c(jSONArray);
        this.b.d("AdZoneManager", "Finished loading zones");
        return linkedHashSet;
    }

    public boolean a() {
        return this.e;
    }

    public boolean a(p pVar) {
        boolean zContains;
        synchronized (this.d) {
            zContains = this.c.contains(pVar);
        }
        return zContains;
    }

    public LinkedHashSet<p> b() {
        LinkedHashSet<p> linkedHashSet;
        synchronized (this.d) {
            linkedHashSet = this.c;
        }
        return linkedHashSet;
    }
}
