package com.applovin.impl.sdk;

import android.content.pm.ApplicationInfo;
import com.applovin.mediation.AppLovinMediationAdapter;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinMediationProvider;
import com.integralads.avid.library.inmobi.BuildConfig;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class cr {
    private static final Map<String, String> a = null;
    private final AppLovinSdkImpl b;
    private final AppLovinLogger c;
    private final Object d = new Object();
    private final Map<String, ct> e = new HashMap();
    private final Collection<String> f = new HashSet();
    private final Collection<cs> g = new HashSet();

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/cr;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/cr;-><clinit>()V");
            safedk_cr_clinit_a033fda56a12776afbca9d133d697ad3();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/cr;-><clinit>()V");
        }
    }

    cr(AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.b = appLovinSdkImpl;
        this.c = appLovinSdkImpl.getLogger();
    }

    private ct a(cs csVar, Map<String, String> map) {
        if (csVar == null) {
            throw new IllegalArgumentException("No adapter spec specified");
        }
        synchronized (this.d) {
            String strA = csVar.a();
            if (this.f.contains(strA)) {
                this.c.d("MediationAdapterManager", "Not attempting to load " + csVar + " due to prior errors");
                return null;
            }
            if (this.e.containsKey(strA)) {
                return this.e.get(strA);
            }
            ct ctVarB = b(csVar, map);
            if (ctVarB != null) {
                this.c.d("MediationAdapterManager", "Loaded " + csVar);
                this.e.put(strA, ctVarB);
                return ctVarB;
            }
            this.c.e("MediationAdapterManager", "Failed to load " + csVar);
            this.f.add(strA);
            return null;
        }
    }

    private String a(String str) {
        String string;
        if (!gh.isValidString(str)) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = this.b.getApplicationContext().getPackageManager().getApplicationInfo(this.b.getApplicationContext().getPackageName(), 128);
            Collection<cs> collectionB = cs.b(applicationInfo.metaData.getString("applovin.mediation:load"), this.c);
            if (collectionB.isEmpty()) {
                string = applicationInfo.metaData.getString("applovin.mediation." + str + ":class");
            } else {
                for (cs csVar : collectionB) {
                    if (csVar.b().equalsIgnoreCase(str) && gh.isValidString(csVar.a())) {
                        string = csVar.a();
                    }
                }
                string = applicationInfo.metaData.getString("applovin.mediation." + str + ":class");
            }
            return string;
        } catch (Throwable th) {
            this.c.e("MediationAdapterManager", "Unable to retrieve classname from Android Manifest for adapter name: " + str, th);
            return null;
        }
    }

    private void a(Collection<cs> collection, String str) {
        for (cs csVar : collection) {
            ct ctVarA = a(csVar.b(), csVar.a(), null);
            if (ctVarA != null) {
                this.c.i("MediationAdapterManager", "Loaded " + str + " adapter: " + ctVarA);
            }
        }
    }

    private ct b(cs csVar, Map<String, String> map) {
        ct ctVar;
        try {
            Class<?> cls = Class.forName(csVar.a());
            if (cls != null) {
                Object objNewInstance = cls.newInstance();
                if (objNewInstance instanceof AppLovinMediationAdapter) {
                    ct ctVar2 = new ct(csVar.b(), (AppLovinMediationAdapter) objNewInstance, this.b);
                    ctVar2.a(map);
                    if (ctVar2.b()) {
                        ctVar = ctVar2;
                    } else {
                        this.c.userError("MediationAdapterManager", "Failed to initialize " + csVar);
                        ctVar = null;
                    }
                } else {
                    this.c.userError("MediationAdapterManager", csVar + " error: not an instance of '" + AppLovinMediationAdapter.class.getName() + "'.");
                    ctVar = null;
                }
            } else {
                this.c.userError("MediationAdapterManager", "No class found for " + csVar);
                ctVar = null;
            }
            return ctVar;
        } catch (Throwable th) {
            this.c.userError("MediationAdapterManager", "Failed to load: " + csVar, th);
            return null;
        }
    }

    private Collection<cs> e() {
        try {
            ApplicationInfo applicationInfo = this.b.getApplicationContext().getPackageManager().getApplicationInfo(this.b.getApplicationContext().getPackageName(), 128);
            if (applicationInfo.metaData == null) {
                return Collections.emptyList();
            }
            String string = applicationInfo.metaData.getString("applovin.mediation:load");
            Collection<cs> collectionB = cs.b(string, this.c);
            if (collectionB == null || collectionB.isEmpty()) {
                this.c.d("MediationAdapterManager", "No adapter specs found in: '" + string + "'");
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList(collectionB.size());
            for (cs csVar : collectionB) {
                if (!gh.isValidString(csVar.b())) {
                    this.c.userError("MediationAdapterManager", "Ignored loading of adapter with class " + csVar.a() + ": no name specified");
                } else if (gh.isValidString(csVar.a())) {
                    arrayList.add(csVar);
                } else {
                    String string2 = applicationInfo.metaData.getString("applovin.mediation." + csVar.b() + ":class");
                    if (gh.isValidString(string2)) {
                        arrayList.add(new cs(csVar.b(), string2));
                    } else {
                        String str = a.get(csVar.b());
                        if (gh.isValidString(str)) {
                            arrayList.add(new cs(csVar.b(), str));
                        } else {
                            this.c.userError("MediationAdapterManager", "Ignored loading of " + csVar.b() + ": no default adapter class found");
                        }
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            this.c.userError("MediationAdapterManager", "Unable to load applovin.mediation:loadfrom AndroidManifest.xml", th);
            return Collections.emptyList();
        }
    }

    private Collection<cs> f() {
        return cs.b((String) this.b.get(ej.e), this.c);
    }

    private void g() {
        String strA;
        synchronized (this.d) {
            strA = cs.a(this.g);
        }
        this.b.put(ej.e, strA);
    }

    static void safedk_cr_clinit_a033fda56a12776afbca9d133d697ad3() {
        a = new HashMap();
        a.put("chartboost", "com.applovin.mediation.impl.AppLovinChartboostMediationAdapter");
        a.put("facebook", "com.applovin.mediation.impl.AppLovinFacebookMediationAdapter");
        a.put("google", "com.applovin.mediation.impl.AppLovinGoogleMediationAdapter");
        a.put(AppLovinMediationProvider.HEYZAP, "com.applovin.mediation.impl.AppLovinHeyzapMediationAdapter");
        a.put(BuildConfig.SDK_NAME, "com.applovin.mediation.impl.AppLovinInMobiMediationAdapter");
        a.put("mopub", "com.applovin.mediation.impl.AppLovinMoPubMediationAdapter");
        a.put(AppLovinMediationProvider.IRONSOURCE, "com.applovin.mediation.impl.AppLovinIronSourceMediationAdapter");
        a.put(com.soomla.traceback.integrations.vungle.h.INTEGRATION_NAME, "com.applovin.mediation.impl.AppLovinVungleMediationAdapter");
        a.put(TapjoyConstants.TJC_PLUGIN_UNITY, "com.applovin.mediation.impl.AppLovinUnityMediationAdapter");
    }

    ct a(String str, String str2, Map<String, String> map) {
        String strA;
        if (!gh.isValidString(str)) {
            this.c.e("MediationAdapterManager", "No adapter name provided for " + str2 + ", not loading the adapter ");
            return null;
        }
        if (gh.isValidString(str2)) {
            this.c.d("MediationAdapterManager", "Loading adapter using explicit classname: " + str2);
            strA = str2;
        } else if (map == null || !map.containsKey("class")) {
            strA = a(str);
            if (!gh.isValidString(strA)) {
                strA = a.get(str.toLowerCase(Locale.ENGLISH));
                if (!gh.isValidString(strA)) {
                    this.c.w("MediationAdapterManager", "Unable to find default classname for '" + str + "'");
                    return null;
                }
                this.c.d("MediationAdapterManager", "Loading '" + str + "' adapter using resolved default classname: " + strA);
            }
        } else {
            strA = map.get("class");
            if (!gh.isValidString(strA)) {
                this.c.w("MediationAdapterManager", "Invalid configured classname for '" + str + "'");
                return null;
            }
            this.c.d("MediationAdapterManager", "Loading '" + str + "' adapter using configured classname: " + strA);
        }
        return a(new cs(str, strA), map);
    }

    void a() {
        synchronized (this.d) {
            if (((Boolean) this.b.get(ee.dG)).booleanValue()) {
                a(f(), "last used");
            }
            if (((Boolean) this.b.get(ee.dH)).booleanValue()) {
                a(e(), "AndroidManifest");
            }
        }
    }

    void a(ct ctVar) {
        if (ctVar == null) {
            return;
        }
        cs csVar = new cs(ctVar.a(), ctVar.f());
        synchronized (this.d) {
            if (!this.g.contains(csVar)) {
                this.g.add(csVar);
                g();
            }
        }
    }

    Collection<String> b() {
        ArrayList arrayList;
        synchronized (this.d) {
            arrayList = new ArrayList(this.f);
        }
        return arrayList;
    }

    Collection<ct> c() {
        ArrayList arrayList;
        synchronized (this.d) {
            arrayList = new ArrayList(this.e.values());
        }
        return arrayList;
    }
}
