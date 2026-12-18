package com.applovin.impl.sdk;

import android.content.pm.ApplicationInfo;
import com.applovin.mediation.AppLovinMediationAdapterConfig;
import com.applovin.sdk.AppLovinLogger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class cq implements AppLovinMediationAdapterConfig {
    private final AppLovinSdkImpl a;
    private final AppLovinLogger b;
    private final String c;
    private final String d;
    private Map<String, String> f;
    private final Object e = new Object();
    private final Set<String> g = new HashSet(5);
    private final Map<String, String> h = new HashMap(5);

    cq(String str, AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (str == null) {
            throw new IllegalArgumentException("No classname specified");
        }
        this.a = appLovinSdkImpl;
        this.b = appLovinSdkImpl.getLogger();
        this.c = str.toLowerCase();
        this.d = "applovin.mediation." + str + ":config";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    private Map<String, String> a() {
        ?? r0;
        AppLovinLogger appLovinLogger = null;
        try {
            String str = (String) this.a.get(new ej(this.d, String.class));
            if (str == null || str.isEmpty()) {
                this.b.d("MediationAdapterConfigWrapper", "Last known config for '" + this.c + "' is missing");
                r0 = 0;
            } else {
                Map<String, String> mapA = by.a(new JSONObject(str));
                try {
                    appLovinLogger = this.b;
                    appLovinLogger.d("MediationAdapterConfigWrapper", "Last known config for '" + this.c + "' is: " + mapA);
                    r0 = mapA;
                } catch (Throwable th) {
                    th = th;
                    r0 = mapA;
                    this.b.e("MediationAdapterConfigWrapper", "Unable to load the last known configuration for " + this.c, th);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            r0 = appLovinLogger;
        }
        return r0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012 A[Catch: all -> 0x0019, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x000b, B:8:0x0010, B:10:0x0012), top: B:14:0x0005 }] */
    void a(Map<String, String> map) {
        synchronized (this.e) {
            if (map == null) {
                this.f = a();
            } else if (map.isEmpty()) {
                this.f = a();
            } else {
                this.f = map;
                b(map);
            }
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: Throwable -> 0x0023 */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void b(java.util.Map<java.lang.String, java.lang.String> r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
        L2:
            return
        L3:
            org.json.JSONObject r0 = com.applovin.impl.sdk.by.a(r6)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L23
            com.applovin.impl.sdk.ej r1 = new com.applovin.impl.sdk.ej     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = r5.d     // Catch: java.lang.Throwable -> L23
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L23
            com.applovin.impl.sdk.AppLovinSdkImpl r2 = r5.a     // Catch: java.lang.Throwable -> L23
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L23
            java.lang.Object r1 = r5.e     // Catch: java.lang.Throwable -> L23
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L23
            r5.f = r6     // Catch: java.lang.Throwable -> L20
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            goto L2
        L20:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L23
        L23:
            r0 = move-exception
            com.applovin.sdk.AppLovinLogger r1 = r5.b
            java.lang.String r2 = "MediationAdapterConfigWrapper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unable to save the last known configuration for "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = r5.c
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r1.e(r2, r3, r0)
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.cq.b(java.util.Map):void");
    }

    @Override // com.applovin.mediation.AppLovinMediationAdapterConfig
    public Boolean getBoolean(String str, Boolean bool) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        String string = getString(str, null);
        return string != null ? Boolean.valueOf(Boolean.parseBoolean(string)) : bool;
    }

    @Override // com.applovin.mediation.AppLovinMediationAdapterConfig
    public boolean getBoolean(String str) {
        return getBoolean(str, false).booleanValue();
    }

    @Override // com.applovin.mediation.AppLovinMediationAdapterConfig
    public int getInt(String str, int i) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        String string = getString(str, null);
        if (string == null || !gh.d(string)) {
            return i;
        }
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException e) {
            this.b.w("MediationAdapterConfigWrapper", "Unable to parse int for " + str, e);
            return i;
        }
    }

    @Override // com.applovin.mediation.AppLovinMediationAdapterConfig
    public long getLong(String str, long j) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        String string = getString(str, null);
        if (string == null) {
            return j;
        }
        try {
            String strTrim = string.replace("L", "").trim();
            return gh.d(strTrim) ? Long.parseLong(strTrim) : j;
        } catch (NumberFormatException e) {
            this.b.w("MediationAdapterConfigWrapper", "Unable to parse long for " + str, e);
            return j;
        }
    }

    @Override // com.applovin.mediation.AppLovinMediationAdapterConfig
    public String getString(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        synchronized (this.e) {
            if (this.f != null && this.f.containsKey(str)) {
                return this.f.get(str);
            }
            String str3 = "applovin.mediation." + this.c + ":" + str;
            if (this.h.containsKey(str3)) {
                return this.h.get(str3);
            }
            if (this.g.contains(str3)) {
                return str2;
            }
            try {
                ApplicationInfo applicationInfo = this.a.getApplicationContext().getPackageManager().getApplicationInfo(this.a.getApplicationContext().getPackageName(), 128);
                if (applicationInfo.metaData != null) {
                    String strValueOf = String.valueOf(applicationInfo.metaData.get(str3));
                    if (strValueOf != null) {
                        this.h.put(str3, strValueOf);
                        return strValueOf;
                    }
                    this.g.add(str3);
                }
            } catch (Throwable th) {
                this.b.e("MediationAdapterConfigWrapper", "Unable to load " + str + "from AndroidManifest.xml", th);
            }
            return str2;
        }
    }
}
