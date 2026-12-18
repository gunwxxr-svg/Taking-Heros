package com.applovin.impl.sdk;

import android.content.SharedPreferences;
import com.applovin.sdk.AppLovinLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ds {
    private final AppLovinSdkImpl a;
    private final AppLovinLogger b;
    private ArrayList<du> c;
    private ArrayList<du> d;
    private final Object e;
    private final SharedPreferences f;

    ds(AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = appLovinSdkImpl;
        this.b = appLovinSdkImpl.getLogger();
        this.f = appLovinSdkImpl.getApplicationContext().getSharedPreferences("com.applovin.sdk.impl.postbackQueue.domain", 0);
        this.e = new Object();
        this.c = c();
        this.d = new ArrayList<>();
    }

    private void a(du duVar) {
        synchronized (this.e) {
            b(duVar);
            c(duVar);
        }
    }

    private du b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("attemptNumber");
            return new du(jSONObject.getString("targetUrl"), by.a(jSONObject.getJSONObject("requestBody")), i, jSONObject.getString("backupUrl"));
        } catch (Exception e) {
            this.b.w("PersistentPostbackManager", "Unable to inflate postback request from JSON.", e);
            return null;
        }
    }

    private void b(du duVar) {
        synchronized (this.e) {
            if (this.c.size() < ((Integer) this.a.get(ee.bT)).intValue()) {
                this.c.add(duVar);
                d();
                this.b.d("PersistentPostbackManager", "Enqueued postback: " + duVar);
            } else {
                this.b.w("PersistentPostbackManager", "Persistent queue has reached maximum size; postback retried in memory only." + duVar);
            }
        }
    }

    private ArrayList<du> c() {
        if (!ae.b()) {
            this.b.d("PersistentPostbackManager", "Loading new postback queue due to old Android version...");
            return new ArrayList<>();
        }
        Set<String> set = (Set) this.a.get(ej.b, new LinkedHashSet(0), this.f);
        ArrayList<du> arrayList = new ArrayList<>(Math.max(1, set.size()));
        int iIntValue = ((Integer) this.a.get(ee.bU)).intValue();
        this.b.d("PersistentPostbackManager", "Deserializing " + set.size() + " postback(s).");
        for (String str : set) {
            du duVarB = b(str);
            if (duVarB == null) {
                this.b.e("PersistentPostbackManager", "Unable to deserialize postback json: " + str);
            } else if (duVarB.a() > iIntValue) {
                arrayList.add(duVarB);
            } else {
                this.b.d("PersistentPostbackManager", "Skipping deserialization because maximum attempt count exceeded for postback: " + duVarB);
            }
        }
        this.b.d("PersistentPostbackManager", "Successfully loaded postback queue with " + arrayList.size() + " postback(s).");
        return arrayList;
    }

    private void c(du duVar) {
        this.b.d("PersistentPostbackManager", "Preparing to submit postback..." + duVar);
        if (this.a.e()) {
            this.b.d("PersistentPostbackManager", "Skipping postback dispatch because SDK is still initializing - postback will be dispatched afterwards");
            return;
        }
        synchronized (this.e) {
            duVar.a(duVar.a() + 1);
            d();
        }
        int iIntValue = ((Integer) this.a.get(ee.bU)).intValue();
        if (duVar.a() <= iIntValue) {
            this.a.getPostbackService().dispatchPostbackAsync(duVar.b(), duVar.d(), duVar.c(), new dt(this, duVar));
        } else {
            this.b.w("PersistentPostbackManager", "Exceeded maximum persisted attempt count of " + iIntValue + ". Dequeuing postback: " + duVar);
            d(duVar);
        }
    }

    private void d() {
        if (!ae.c()) {
            this.b.d("PersistentPostbackManager", "Skipping writing postback queue to disk due to old Android version...");
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.c.size());
        Iterator<du> it = this.c.iterator();
        while (it.hasNext()) {
            String strF = f(it.next());
            if (strF != null) {
                linkedHashSet.add(strF);
            }
        }
        this.a.put(ej.b, linkedHashSet);
        this.b.d("PersistentPostbackManager", "Wrote updated postback queue to disk.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(du duVar) {
        synchronized (this.e) {
            this.c.remove(duVar);
            d();
        }
        this.b.d("PersistentPostbackManager", "Dequeued successfully transmitted postback: " + duVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(du duVar) {
        synchronized (this.e) {
            this.d.add(duVar);
        }
    }

    private String f(du duVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("attemptNumber", duVar.a());
            jSONObject.put("targetUrl", duVar.b());
            String strC = duVar.c();
            if (gh.isValidString(strC)) {
                jSONObject.put("backupUrl", strC);
            }
            Map<String, String> mapD = duVar.d();
            if (mapD != null) {
                jSONObject.put("requestBody", new JSONObject(mapD));
            }
            return jSONObject.toString();
        } catch (Exception e) {
            this.b.w("PersistentPostbackManager", "Unable to serialize postback request to JSON.", e);
            return null;
        }
    }

    public void a() {
        synchronized (this.e) {
            if (this.c != null) {
                Iterator it = new ArrayList(this.c).iterator();
                while (it.hasNext()) {
                    c((du) it.next());
                }
            }
        }
    }

    public void a(String str) {
        a(str, (Map<String, String>) null);
    }

    public void a(String str, Map<String, String> map) {
        a(str, map, true);
    }

    public void a(String str, Map<String, String> map, boolean z) {
        a(str, map, z, null);
    }

    public void a(String str, Map<String, String> map, boolean z, String str2) {
        if (gh.isValidString(str)) {
            if (z) {
                String str3 = "&postback_ts=" + System.currentTimeMillis();
                str = str + str3;
                if (gh.isValidString(str2)) {
                    str2 = str2 + str3;
                }
            }
            a(new du(str, map, 0, str2));
        }
    }

    public void b() {
        synchronized (this.e) {
            Iterator<du> it = this.d.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
            this.d.clear();
        }
    }
}
