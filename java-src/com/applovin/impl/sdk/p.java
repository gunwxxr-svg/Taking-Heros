package com.applovin.impl.sdk;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class p {
    private static final Map<String, p> a = null;
    private static final Object b = null;
    private AppLovinSdkImpl c;
    private AppLovinLogger d;
    private JSONObject e;
    private final String f;
    private String g;
    private AppLovinAdSize h;
    private AppLovinAdType i;
    private q j;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/p;-><clinit>()V");
            safedk_p_clinit_8f2c5fc10b71e71df385ee636b605ee9();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/p;-><clinit>()V");
        }
    }

    private p(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, q qVar, String str, AppLovinSdkImpl appLovinSdkImpl) {
        if (TextUtils.isEmpty(str) && (appLovinAdType == null || appLovinAdSize == null || qVar == q.a)) {
            throw new IllegalArgumentException("No zone identifier or type/size/mediation type specified");
        }
        this.c = appLovinSdkImpl;
        this.d = appLovinSdkImpl != null ? appLovinSdkImpl.getLogger() : null;
        this.h = appLovinAdSize;
        this.i = appLovinAdType;
        this.j = qVar;
        if (TextUtils.isEmpty(str)) {
            this.f = (appLovinAdSize.getLabel() + "_" + appLovinAdType.getLabel() + "_" + qVar.toString()).toLowerCase(Locale.ENGLISH);
        } else {
            this.f = str.toLowerCase(Locale.ENGLISH);
            this.g = str.toLowerCase(Locale.ENGLISH);
        }
    }

    private eg a(String str, eg egVar) {
        return this.c.retrieveSetting(str + this.f, egVar);
    }

    public static p a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, q qVar, AppLovinSdkImpl appLovinSdkImpl) {
        return a(appLovinAdSize, appLovinAdType, qVar, null, appLovinSdkImpl);
    }

    public static p a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, q qVar, String str, AppLovinSdkImpl appLovinSdkImpl) {
        p pVar = new p(appLovinAdSize, appLovinAdType, qVar, str, appLovinSdkImpl);
        synchronized (b) {
            String str2 = pVar.f;
            if (a.containsKey(str2)) {
                pVar = a.get(str2);
            } else {
                a.put(str2, pVar);
            }
        }
        return pVar;
    }

    public static p a(String str, AppLovinSdkImpl appLovinSdkImpl) {
        return a(null, null, q.a, str, appLovinSdkImpl);
    }

    public static p a(String str, JSONObject jSONObject, AppLovinSdkImpl appLovinSdkImpl) {
        p pVarA = a(str, appLovinSdkImpl);
        pVarA.e = jSONObject;
        return pVarA;
    }

    private boolean a(eg<String> egVar, AppLovinAdSize appLovinAdSize) {
        return ((String) this.c.get(egVar)).toUpperCase(Locale.ENGLISH).contains(appLovinAdSize.getLabel());
    }

    public static p b(String str, AppLovinSdkImpl appLovinSdkImpl) {
        return a(AppLovinAdSize.NATIVE, AppLovinAdType.NATIVE, q.b, str, appLovinSdkImpl);
    }

    public static Collection<p> b(AppLovinSdkImpl appLovinSdkImpl) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(8);
        Collections.addAll(linkedHashSet, c(appLovinSdkImpl), d(appLovinSdkImpl), e(appLovinSdkImpl), f(appLovinSdkImpl), g(appLovinSdkImpl), h(appLovinSdkImpl), i(appLovinSdkImpl), j(appLovinSdkImpl));
        return Collections.unmodifiableSet(linkedHashSet);
    }

    public static p c(AppLovinSdkImpl appLovinSdkImpl) {
        return a(AppLovinAdSize.BANNER, AppLovinAdType.REGULAR, q.b, appLovinSdkImpl);
    }

    public static p d(AppLovinSdkImpl appLovinSdkImpl) {
        return a(AppLovinAdSize.MREC, AppLovinAdType.REGULAR, q.b, appLovinSdkImpl);
    }

    public static p e(AppLovinSdkImpl appLovinSdkImpl) {
        return a(AppLovinAdSize.LEADER, AppLovinAdType.REGULAR, q.b, appLovinSdkImpl);
    }

    public static p f(AppLovinSdkImpl appLovinSdkImpl) {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.REGULAR, q.b, appLovinSdkImpl);
    }

    public static p g(AppLovinSdkImpl appLovinSdkImpl) {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.REGULAR, q.c, appLovinSdkImpl);
    }

    public static p h(AppLovinSdkImpl appLovinSdkImpl) {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED, q.b, appLovinSdkImpl);
    }

    public static p i(AppLovinSdkImpl appLovinSdkImpl) {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED, q.c, appLovinSdkImpl);
    }

    public static p j(AppLovinSdkImpl appLovinSdkImpl) {
        return a(AppLovinAdSize.NATIVE, AppLovinAdType.NATIVE, q.b, appLovinSdkImpl);
    }

    private boolean n() {
        boolean zBooleanValue;
        try {
            if (!TextUtils.isEmpty(this.g)) {
                zBooleanValue = true;
            } else if (d() == q.b) {
                zBooleanValue = AppLovinAdType.INCENTIVIZED.equals(c()) ? ((Boolean) this.c.get(ee.P)).booleanValue() : a(ee.N, b());
            } else if (d() == q.c) {
                zBooleanValue = AppLovinAdType.INCENTIVIZED.equals(c()) ? ((Boolean) this.c.get(ee.Q)).booleanValue() : a(ee.O, b());
            } else {
                zBooleanValue = false;
            }
            return zBooleanValue;
        } catch (Throwable th) {
            this.d.e("AdZone", "Unable to safely test preload merge capability", th);
            return false;
        }
    }

    static void safedk_p_clinit_8f2c5fc10b71e71df385ee636b605ee9() {
        a = new HashMap();
        b = new Object();
    }

    String a() {
        return this.f;
    }

    void a(AppLovinSdkImpl appLovinSdkImpl) {
        this.c = appLovinSdkImpl;
        this.d = appLovinSdkImpl.getLogger();
    }

    AppLovinAdSize b() {
        if (this.h == null && by.a(this.e, "ad_size")) {
            this.h = new AppLovinAdSize(by.a(this.e, "ad_size", (String) null, this.c));
        }
        return this.h;
    }

    AppLovinAdType c() {
        if (this.i == null && by.a(this.e, "ad_type")) {
            this.i = new AppLovinAdType(by.a(this.e, "ad_type", (String) null, this.c));
        }
        return this.i;
    }

    q d() {
        if (this.j == q.a && by.a(this.e, "type")) {
            this.j = q.a(by.a(this.e, "type", (String) null, this.c));
        }
        return this.j;
    }

    public boolean e() {
        return AppLovinAdSize.NATIVE.equals(b()) && AppLovinAdType.NATIVE.equals(c());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f.equalsIgnoreCase(((p) obj).f);
    }

    public int f() {
        if (by.a(this.e, "capacity")) {
            return by.a(this.e, "capacity", 0, (AppLovinSdk) this.c);
        }
        if (TextUtils.isEmpty(this.g)) {
            return ((Integer) this.c.get(a("preload_capacity_", ee.ar))).intValue();
        }
        return e() ? ((Integer) this.c.get(ee.aM)).intValue() : ((Integer) this.c.get(ee.aL)).intValue();
    }

    public int g() {
        if (by.a(this.e, "extended_capacity")) {
            return by.a(this.e, "extended_capacity", 0, (AppLovinSdk) this.c);
        }
        if (TextUtils.isEmpty(this.g)) {
            return ((Integer) this.c.get(a("extended_preload_capacity_", ee.aB))).intValue();
        }
        if (e()) {
            return 0;
        }
        return ((Integer) this.c.get(ee.aN)).intValue();
    }

    public int h() {
        return by.a(this.e, "preload_count", 0, (AppLovinSdk) this.c);
    }

    public int hashCode() {
        return this.f.hashCode();
    }

    public boolean i() {
        if (by.a(this.e, "refresh_enabled")) {
            return by.a(this.e, "refresh_enabled", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
        }
        if (AppLovinAdSize.BANNER.equals(b())) {
            return ((Boolean) this.c.get(ee.C)).booleanValue();
        }
        if (AppLovinAdSize.MREC.equals(b())) {
            return ((Boolean) this.c.get(ee.E)).booleanValue();
        }
        if (AppLovinAdSize.LEADER.equals(b())) {
            return ((Boolean) this.c.get(ee.G)).booleanValue();
        }
        return false;
    }

    public long j() {
        if (by.a(this.e, "refresh_seconds")) {
            return by.a(this.e, "refresh_seconds", 0, (AppLovinSdk) this.c);
        }
        if (AppLovinAdSize.BANNER.equals(b())) {
            return ((Long) this.c.get(ee.D)).longValue();
        }
        if (AppLovinAdSize.MREC.equals(b())) {
            return ((Long) this.c.get(ee.F)).longValue();
        }
        if (AppLovinAdSize.LEADER.equals(b())) {
            return ((Long) this.c.get(ee.H)).longValue();
        }
        return -1L;
    }

    public boolean k() {
        if (!((Boolean) this.c.get(ee.J)).booleanValue() || !n()) {
            return false;
        }
        if (TextUtils.isEmpty(this.g)) {
            eg egVarA = a("preload_merge_init_tasks_", (eg) null);
            if (egVarA == null || !((Boolean) this.c.get(egVarA)).booleanValue()) {
                return false;
            }
            return f() > 0;
        }
        if (this.e != null && h() == 0) {
            return false;
        }
        String upperCase = ((String) this.c.get(ee.N)).toUpperCase(Locale.ENGLISH);
        if (upperCase.contains(AppLovinAdSize.INTERSTITIAL.getLabel()) || upperCase.contains(AppLovinAdSize.BANNER.getLabel()) || upperCase.contains(AppLovinAdSize.MREC.getLabel()) || upperCase.contains(AppLovinAdSize.LEADER.getLabel())) {
            return ((Boolean) this.c.get(ee.bl)).booleanValue();
        }
        return this.c.getZoneManager().a(this) && h() > 0 && ((Boolean) this.c.get(ee.cX)).booleanValue();
    }

    public boolean l() {
        if (by.a(this.e, "wrapped_ads_enabled")) {
            return by.a(this.e, "wrapped_ads_enabled", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
        }
        return b() != null ? this.c.getAsList(ee.cU).contains(b().getLabel()) : ((Boolean) this.c.get(ee.cT)).booleanValue();
    }

    public boolean m() {
        return b(this.c).contains(this);
    }

    public String toString() {
        return "AdZone{identifier=" + this.f + ", zoneObject=" + this.e + '}';
    }
}
