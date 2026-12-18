package com.safedk.android.analytics.a;

import android.content.pm.PackageManager;
import android.support.annotation.Nullable;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.CaughtCrashEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d extends c {
    private static final String g = "percent";
    private static final String h = "isSdkSpecific";
    private static final String i = "payload";
    private static final String j = "params";
    private static final String k = "url";
    private static final String l = "CreativeInfoReporter";
    private static d n;
    private static Map<String, a> m = new HashMap();
    private static Map<String, a> o = new HashMap();

    private static class a {
        int a;

        a(int i) {
            this.a = i;
        }
    }

    public static d b() {
        if (n == null) {
            n = new d();
            c();
            d();
        }
        return n;
    }

    private d() {
    }

    private static void c() {
        JSONObject jSONObjectU = SafeDK.getInstance().u();
        if (jSONObjectU != null) {
            Logger.d(l, "parsing creative info rules");
            try {
                Iterator<String> itKeys = jSONObjectU.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    int iOptInt = jSONObjectU.getJSONObject(next).optInt(g, 0);
                    Logger.d(l, "parsing uuid " + next + " percent " + iOptInt);
                    m.put(next, new a(iOptInt));
                }
            } catch (Throwable th) {
            }
        }
    }

    private static void d() {
        JSONObject jSONObjectV = SafeDK.getInstance().v();
        if (jSONObjectV != null) {
            Logger.d(l, "parsing creative info url rules");
            try {
                Iterator<String> itKeys = jSONObjectV.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    int iOptInt = jSONObjectV.getJSONObject(next).optInt(g, 0);
                    Logger.d(l, "parsing url portion " + next + " percent " + iOptInt);
                    o.put(next, new a(iOptInt));
                }
            } catch (Throwable th) {
            }
        }
    }

    public void a(Throwable th, String str, String str2, String str3, Map<String, List<String>> map) {
        try {
            if (this.e == null) {
                Logger.d(l, "Cannot document sdk payload due to null context");
                return;
            }
            if (str2 != null) {
                a aVarD = d(str2);
                if (aVarD != null) {
                    if (new Random().nextInt(100) >= aVarD.a) {
                        Logger.d(l, "filtering out sdk payload due to percentage threshold");
                        return;
                    }
                } else {
                    return;
                }
            }
            Logger.d(l, "report SDK payload for url: " + str3);
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        key = "NULL";
                    }
                    jSONObject.put(key, entry.getValue().toString());
                }
            }
            jSONObject.put("url", str3);
            StatsCollector.b().a(new CaughtCrashEvent(SafeDK.a, a(th, a(th), b(SafeDK.a), true, str, jSONObject)));
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e(l, "Failed to report SDK payload", e);
        } catch (JSONException e2) {
            Logger.e(l, "Failed to report SDK payload", e2);
        } catch (Throwable th2) {
        }
    }

    public void a(Throwable th, String str, String str2, Map<String, List<String>> map) {
        a(th, str, (String) null, str2, map);
    }

    @Nullable
    private a d(String str) {
        return m.get(SdksMapping.getSdkUUIDByPackage(str));
    }

    public boolean c(String str) {
        boolean z = false;
        for (String str2 : o.keySet()) {
            a aVar = o.get(str2);
            if (aVar != null && new Random().nextInt(100) < aVar.a) {
                boolean zContains = str.contains(str2);
                if (zContains) {
                    Logger.d(l, "report SDK payload for portion: " + str2);
                    return zContains;
                }
                z = zContains;
            }
        }
        return z;
    }

    protected JSONObject a(Throwable th, g gVar, JSONObject jSONObject, boolean z, String str, JSONObject jSONObject2) throws JSONException, PackageManager.NameNotFoundException {
        JSONObject jSONObjectA = a(th, gVar, jSONObject, z);
        jSONObjectA.put(h, true);
        jSONObjectA.put(i, str);
        jSONObjectA.put(j, jSONObject2);
        return jSONObjectA;
    }
}
