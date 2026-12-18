package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinLogger;
import com.google.android.gms.common.stats.LoggingConstants;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class b {
    private final AppLovinSdkImpl a;
    private final AppLovinLogger b;
    private final Object c = new Object();
    private final e d = new e(this, null);

    b(AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = appLovinSdkImpl;
        this.b = appLovinSdkImpl.getLogger();
    }

    private d a(s sVar) {
        d dVar;
        synchronized (this.c) {
            String strO = sVar.o();
            dVar = this.d.get(strO);
            if (dVar == null) {
                dVar = new d(strO, sVar.p(), sVar.q(), null);
                this.d.put(strO, dVar);
            }
        }
        return dVar;
    }

    private void a(JSONObject jSONObject) {
        c cVar = new c(this, Values.POST, new JSONObject(), "RepeatSubmitAdEvents", this.a);
        cVar.a(c());
        cVar.a(jSONObject);
        cVar.b(d());
        cVar.b(((Integer) this.a.get(ee.dM)).intValue());
        cVar.c(((Integer) this.a.get(ee.dN)).intValue());
        cVar.a(ee.m);
        cVar.b(ee.q);
        this.a.getTaskManager().a(cVar, fi.b);
    }

    private String c() {
        return aj.a("s", null, this.a);
    }

    private String d() {
        return aj.c("s", null, this.a);
    }

    private void e() {
        HashSet hashSet;
        synchronized (this.c) {
            hashSet = new HashSet(this.d.size());
            for (d dVar : this.d.values()) {
                try {
                    String strB = dVar.b();
                    if (strB != null) {
                        hashSet.add(strB);
                    }
                } catch (JSONException e) {
                    this.b.e("AdEventStatsManager", "Failed to serialize " + dVar, e);
                }
            }
        }
        this.a.put(ej.i, hashSet);
    }

    void a() {
        if (((Boolean) this.a.get(ee.dL)).booleanValue()) {
            if (!ae.b()) {
                this.b.d("AdEventStatsManager", "Not loading new event stat due to old Android version...");
                return;
            }
            Set<String> set = (Set) this.a.get(ej.i, new HashSet(0));
            this.a.remove(ej.i);
            if (set == null || set.isEmpty()) {
                this.b.d("AdEventStatsManager", "No serialized ad events found");
                return;
            }
            this.b.d("AdEventStatsManager", "De-serializing " + set.size() + " stat ad events");
            JSONArray jSONArray = new JSONArray();
            for (String str : set) {
                try {
                    jSONArray.put(new JSONObject(str));
                } catch (JSONException e) {
                    this.b.e("AdEventStatsManager", "Failed to parse: " + str, e);
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(LoggingConstants.LOG_FILE_PREFIX, jSONArray);
                a(jSONObject);
            } catch (JSONException e2) {
                this.b.e("AdEventStatsManager", "Failed to create stats to submit", e2);
            }
        }
    }

    void a(a aVar, long j, s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("No key specified");
        }
        if (((Boolean) this.a.get(ee.dL)).booleanValue()) {
            synchronized (this.c) {
                a(sVar).a(aVar.a(), j);
            }
            e();
        }
    }

    void b() {
        synchronized (this.c) {
            this.d.clear();
        }
    }
}
