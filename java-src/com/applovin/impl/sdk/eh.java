package com.applovin.impl.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdkSettings;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class eh {
    private final AppLovinSdkImpl a;
    private final AppLovinLogger b;
    private final Context c;
    private final SharedPreferences d;
    private final Object[] e = new Object[ee.b()];

    eh(AppLovinSdkImpl appLovinSdkImpl) {
        this.a = appLovinSdkImpl;
        this.b = appLovinSdkImpl.getLogger();
        this.c = appLovinSdkImpl.getApplicationContext();
        this.d = this.c.getSharedPreferences("com.applovin.sdk.1", 0);
    }

    private static Object a(String str, JSONObject jSONObject, Object obj) throws JSONException {
        if (obj instanceof Boolean) {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        }
        if (obj instanceof Float) {
            return Float.valueOf((float) jSONObject.getDouble(str));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(jSONObject.getInt(str));
        }
        if (obj instanceof Long) {
            return Long.valueOf(jSONObject.getLong(str));
        }
        if (obj instanceof String) {
            return jSONObject.getString(str);
        }
        throw new RuntimeException("SDK Error: unknown value type: " + obj.getClass());
    }

    private String d() {
        return "com.applovin.sdk." + gh.a(this.a.getSdkKey()) + ".";
    }

    public eg<?> a(String str, eg<?> egVar) {
        for (eg<?> egVar2 : ee.a()) {
            if (egVar2.b().equals(str)) {
                return egVar2;
            }
        }
        return egVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0053 -> B:22:0x001c). Please report as a decompilation issue!!! */
    public <T> T a(eg<T> egVar) {
        T tC;
        if (egVar == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        synchronized (this.e) {
            try {
                Object obj = this.e[egVar.a()];
                tC = obj != null ? egVar.a(obj) : egVar.c();
            } catch (Throwable th) {
                this.a.getLogger().e("SettingsManager", "Unable to retrieve value for setting " + egVar.b() + "; using default...");
                tC = egVar.c();
            }
        }
        return tC;
    }

    void a() {
        if (this.c == null) {
            throw new IllegalArgumentException("No context specified");
        }
        this.b.i("SettingsManager", "Saving settings with the application...");
        String strD = d();
        synchronized (this.e) {
            for (eg<?> egVar : ee.a()) {
                Object obj = this.e[egVar.a()];
                if (obj != null) {
                    this.a.put(strD + egVar.b(), obj, this.d);
                }
            }
        }
        this.b.d("SettingsManager", "Settings saved with the application.");
    }

    public <T> void a(eg<?> egVar, Object obj) {
        if (egVar == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        if (obj == null) {
            throw new IllegalArgumentException("No new value specified");
        }
        synchronized (this.e) {
            this.e[egVar.a()] = obj;
        }
        this.b.d("SettingsManager", "Setting update: " + egVar.b() + " set to \"" + obj + "\"");
    }

    void a(AppLovinSdkSettings appLovinSdkSettings) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.b.i("SettingsManager", "Loading user-defined settings...");
        if (appLovinSdkSettings == null) {
            return;
        }
        synchronized (this.e) {
            if (((Boolean) this.a.get(ee.l)).booleanValue()) {
                this.e[ee.l.a()] = Boolean.valueOf(appLovinSdkSettings.isVerboseLoggingEnabled());
            }
            long bannerAdRefreshSeconds = appLovinSdkSettings.getBannerAdRefreshSeconds();
            if (bannerAdRefreshSeconds >= 0) {
                this.e[ee.D.a()] = Long.valueOf(bannerAdRefreshSeconds > 0 ? Math.max(30L, bannerAdRefreshSeconds) : 0L);
                this.e[ee.C.a()] = true;
            } else if (bannerAdRefreshSeconds == -1) {
                this.e[ee.C.a()] = false;
            }
            if (((Boolean) this.a.get(ee.d)).booleanValue()) {
                String autoPreloadSizes = appLovinSdkSettings.getAutoPreloadSizes();
                if (!gh.isValidString(autoPreloadSizes)) {
                    autoPreloadSizes = HlsMediaPlaylist.ENCRYPTION_METHOD_NONE;
                }
                if (autoPreloadSizes.equals(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE)) {
                    this.e[ee.N.a()] = "";
                    this.e[ee.O.a()] = "";
                } else {
                    this.e[ee.N.a()] = autoPreloadSizes;
                    this.e[ee.O.a()] = autoPreloadSizes;
                }
            }
            if (((Boolean) this.a.get(ee.e)).booleanValue()) {
                String autoPreloadTypes = appLovinSdkSettings.getAutoPreloadTypes();
                if (!gh.isValidString(autoPreloadTypes)) {
                    autoPreloadTypes = HlsMediaPlaylist.ENCRYPTION_METHOD_NONE;
                }
                if (HlsMediaPlaylist.ENCRYPTION_METHOD_NONE.equals(autoPreloadTypes)) {
                    z = false;
                    z2 = false;
                    z3 = false;
                } else {
                    z = false;
                    z2 = false;
                    z3 = false;
                    for (String str : ad.a(autoPreloadTypes)) {
                        if (str.equals(AppLovinAdType.REGULAR.getLabel())) {
                            z4 = z;
                            z3 = true;
                        } else if (str.equals(AppLovinAdType.INCENTIVIZED.getLabel()) || str.contains("INCENT") || str.contains("REWARD")) {
                            z4 = z;
                            z2 = true;
                        } else {
                            z4 = str.equals(AppLovinAdType.NATIVE.getLabel()) ? true : z;
                        }
                        z = z4;
                    }
                }
                if (!z3) {
                    this.e[ee.N.a()] = "";
                    this.e[ee.O.a()] = "";
                }
                this.e[ee.P.a()] = Boolean.valueOf(z2);
                this.e[ee.Q.a()] = Boolean.valueOf(z2);
                this.e[ee.bt.a()] = Boolean.valueOf(z);
            }
            if (appLovinSdkSettings instanceof bx) {
                for (Map.Entry<eg<?>, Object> entry : ((bx) appLovinSdkSettings).b().entrySet()) {
                    this.e[entry.getKey().a()] = entry.getValue();
                }
            }
        }
    }

    void a(JSONObject jSONObject) {
        this.b.d("SettingsManager", "Loading settings from JSON array...");
        synchronized (this.e) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && next.length() > 0) {
                    try {
                        try {
                            eg<?> egVarA = a(next, (eg<?>) null);
                            if (egVarA != null) {
                                Object objA = a(next, jSONObject, egVarA.c());
                                this.e[egVarA.a()] = objA;
                                this.b.d("SettingsManager", "Setting update: " + egVarA.b() + " set to \"" + objA + "\"");
                            } else {
                                this.b.w("SettingsManager", "Unknown setting recieved: " + next);
                            }
                        } catch (JSONException e) {
                            this.b.e("SettingsManager", "Unable to parse JSON settings array", e);
                        }
                    } catch (Throwable th) {
                        this.b.e("SettingsManager", "Unable to convert setting object ", th);
                    }
                }
            }
        }
    }

    public List<String> b(eg<String> egVar) {
        return ad.a((String) a(egVar));
    }

    void b() {
        if (this.c == null) {
            throw new IllegalArgumentException("No context specified");
        }
        this.b.i("SettingsManager", "Loading settings saved with the application...");
        String strD = d();
        synchronized (this.e) {
            for (eg<?> egVar : ee.a()) {
                try {
                    String str = strD + egVar.b();
                    Object objC = egVar.c();
                    Object obj = this.a.get(str, objC, objC.getClass(), this.d);
                    if (obj != null) {
                        this.e[egVar.a()] = obj;
                    } else {
                        this.b.e("SettingsManager", "Unable to find value for setting: " + str);
                    }
                } catch (Exception e) {
                    this.b.e("SettingsManager", "Unable to load \"" + egVar.b() + "\"", e);
                }
            }
        }
    }

    void c() {
        synchronized (this.e) {
            Arrays.fill(this.e, (Object) null);
        }
        this.a.clear(this.d);
    }
}
