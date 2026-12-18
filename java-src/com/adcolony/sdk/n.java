package com.adcolony.sdk;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.safedk.android.internal.partials.AdColonyThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import mf.org.apache.xerces.impl.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class n {
    static final String g = "Production";
    boolean b;
    boolean c;
    String a = "";
    JSONObject d = y.a();
    int e = 2;
    private String h = "android";
    private String i = "android_native";
    String f = "";
    private JSONArray j = y.b();

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    n() {
    }

    void a(JSONObject jSONObject) {
        this.d = jSONObject;
    }

    JSONObject a() {
        return this.d;
    }

    String b() {
        Activity activityC = com.adcolony.sdk.a.c();
        return activityC == null ? "" : Settings.Secure.getString(activityC.getContentResolver(), "android_id");
    }

    String c() {
        return this.a;
    }

    String d() {
        return System.getProperty("os.arch").toLowerCase();
    }

    void e() {
        this.b = false;
        com.adcolony.sdk.a.a("Device.get_info", new ah() { // from class: com.adcolony.sdk.n.1
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                aw.a(new Runnable() { // from class: com.adcolony.sdk.n.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (n.this.s() < 14) {
                            AdColonyThreadBridge.asyncTaskExecute(n.this.new a(afVar, n.this, false), new Void[0]);
                        } else {
                            AdColonyThreadBridge.asyncTaskExecuteOnExecutor(n.this.new a(afVar, n.this, false), AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                        }
                    }
                });
            }
        });
        com.adcolony.sdk.a.a("Device.application_exists", new ah() { // from class: com.adcolony.sdk.n.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                JSONObject jSONObjectA = y.a();
                y.a(jSONObjectA, "result", aw.a(y.b(afVar.c(), "name")));
                y.a(jSONObjectA, "success", true);
                afVar.a(jSONObjectA).b();
            }
        });
    }

    String f() {
        return t() ? "tablet" : "phone";
    }

    boolean g() {
        return this.c;
    }

    String h() {
        Activity activityC = com.adcolony.sdk.a.c();
        if (activityC == null) {
            return "";
        }
        TelephonyManager telephonyManager = (TelephonyManager) activityC.getSystemService("phone");
        String networkOperatorName = telephonyManager == null ? "" : telephonyManager.getNetworkOperatorName();
        if (networkOperatorName.length() == 0) {
            return "unknown";
        }
        return networkOperatorName;
    }

    int i() {
        Activity activityC = com.adcolony.sdk.a.c();
        if (activityC == null) {
            return 0;
        }
        ActivityManager activityManager = (ActivityManager) activityC.getApplicationContext().getSystemService("activity");
        return activityManager == null ? 0 : activityManager.getMemoryClass();
    }

    String j() {
        Activity activityC = com.adcolony.sdk.a.c();
        if (activityC == null) {
            return "";
        }
        TelephonyManager telephonyManager = (TelephonyManager) activityC.getSystemService("phone");
        String simCountryIso = telephonyManager == null ? null : telephonyManager.getSimCountryIso();
        return simCountryIso == null ? "" : simCountryIso;
    }

    String k() {
        return TimeZone.getDefault().getID();
    }

    int l() {
        return TimeZone.getDefault().getOffset(15L) / 60000;
    }

    int m() {
        TimeZone timeZone = TimeZone.getDefault();
        if (timeZone.inDaylightTime(new Date())) {
            return timeZone.getDSTSavings() / 60000;
        }
        return 0;
    }

    long n() {
        Runtime runtime = Runtime.getRuntime();
        return (runtime.totalMemory() - runtime.freeMemory()) / ((long) 1048576);
    }

    float o() {
        Activity activityC = com.adcolony.sdk.a.c();
        if (activityC == null) {
            return 0.0f;
        }
        return activityC.getResources().getDisplayMetrics().density;
    }

    String p() {
        Activity activityC = com.adcolony.sdk.a.c();
        return activityC == null ? "" : bd.a(activityC);
    }

    int q() {
        Activity activityC = com.adcolony.sdk.a.c();
        if (activityC == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activityC.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    int r() {
        Activity activityC = com.adcolony.sdk.a.c();
        if (activityC == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activityC.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    int s() {
        return Build.VERSION.SDK_INT;
    }

    double a(Context context) {
        Intent intentRegisterReceiver;
        if (context == null || (intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null) {
            return 0.0d;
        }
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "level", -1);
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "scale", -1);
        if (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 < 0 || iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 < 0) {
            return 0.0d;
        }
        return ((double) iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36) / ((double) iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37);
    }

    boolean t() {
        Activity activityC = com.adcolony.sdk.a.c();
        if (activityC == null) {
            return false;
        }
        DisplayMetrics displayMetrics = activityC.getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels / displayMetrics.xdpi;
        float f2 = displayMetrics.heightPixels / displayMetrics.ydpi;
        return Math.sqrt((double) ((f2 * f2) + (f * f))) >= 6.0d;
    }

    String u() {
        return Locale.getDefault().getLanguage();
    }

    String v() {
        return Locale.getDefault().getCountry();
    }

    String w() {
        return "";
    }

    String x() {
        return Build.MANUFACTURER;
    }

    String y() {
        return Build.MODEL;
    }

    String z() {
        return Build.VERSION.RELEASE;
    }

    JSONArray A() {
        return this.j;
    }

    int B() {
        Activity activityC = com.adcolony.sdk.a.c();
        if (activityC == null) {
            return 2;
        }
        switch (activityC.getResources().getConfiguration().orientation) {
            case 1:
                return 0;
            case 2:
                return 1;
            default:
                return 2;
        }
    }

    int C() {
        Activity activityC = com.adcolony.sdk.a.c();
        if (activityC == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activityC.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }

    String D() {
        return "3.3.4";
    }

    boolean E() {
        if (!com.adcolony.sdk.a.d()) {
            return false;
        }
        int iB = B();
        switch (iB) {
            case 0:
                if (this.e != 1) {
                    return false;
                }
                new aa.a().a("Sending device info update").a(aa.d);
                this.e = iB;
                if (s() < 14) {
                    AdColonyThreadBridge.asyncTaskExecute(new a(null, this, true), new Void[0]);
                } else {
                    AdColonyThreadBridge.asyncTaskExecuteOnExecutor(new a(null, this, true), AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                }
                return true;
            case 1:
                if (this.e != 0) {
                    return false;
                }
                new aa.a().a("Sending device info update").a(aa.d);
                this.e = iB;
                if (s() < 14) {
                    AdColonyThreadBridge.asyncTaskExecute(new a(null, this, true), new Void[0]);
                } else {
                    AdColonyThreadBridge.asyncTaskExecuteOnExecutor(new a(null, this, true), AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                }
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    class a extends AsyncTask<Void, Void, JSONObject> {
        af a;
        n b;
        boolean c;

        a(af afVar, n nVar, boolean z) {
            this.a = afVar;
            this.b = nVar;
            this.c = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public JSONObject doInBackground(Void... voidArr) {
            if (Build.VERSION.SDK_INT < 14) {
                return null;
            }
            return n.this.a(this.b);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(JSONObject jSONObject) {
            if (this.c) {
                new af("Device.update_info", 1, jSONObject).b();
            } else {
                this.a.a(jSONObject).b();
            }
        }
    }

    JSONObject a(n nVar) {
        JSONObject jSONObjectA = y.a();
        l lVarA = com.adcolony.sdk.a.a();
        y.a(jSONObjectA, "carrier_name", nVar.h());
        y.a(jSONObjectA, "data_path", com.adcolony.sdk.a.a().o().e());
        y.b(jSONObjectA, "device_api", nVar.s());
        y.a(jSONObjectA, "device_id", nVar.p());
        y.b(jSONObjectA, "display_width", nVar.q());
        y.b(jSONObjectA, "display_height", nVar.r());
        y.b(jSONObjectA, "screen_width", nVar.q());
        y.b(jSONObjectA, "screen_height", nVar.r());
        y.b(jSONObjectA, "display_dpi", nVar.C());
        y.a(jSONObjectA, "device_type", nVar.f());
        y.a(jSONObjectA, "locale_language_code", nVar.u());
        y.a(jSONObjectA, "ln", nVar.u());
        y.a(jSONObjectA, "locale_country_code", nVar.v());
        y.a(jSONObjectA, Constants.LOCALE_PROPERTY, nVar.v());
        y.a(jSONObjectA, TapjoyConstants.TJC_DEVICE_MAC_ADDRESS, nVar.w());
        y.a(jSONObjectA, "manufacturer", nVar.x());
        y.a(jSONObjectA, "device_brand", nVar.x());
        y.a(jSONObjectA, "media_path", com.adcolony.sdk.a.a().o().d());
        y.a(jSONObjectA, "temp_storage_path", com.adcolony.sdk.a.a().o().f());
        y.b(jSONObjectA, "memory_class", nVar.i());
        y.b(jSONObjectA, "network_speed", 20);
        y.a(jSONObjectA, "memory_used_mb", nVar.n());
        y.a(jSONObjectA, "model", nVar.y());
        y.a(jSONObjectA, ApiHelperImpl.PARAM_DEVICE_MODEL, nVar.y());
        y.a(jSONObjectA, TapjoyConstants.TJC_SDK_TYPE, "android_native");
        y.a(jSONObjectA, com.safedk.android.utils.d.g, nVar.D());
        y.a(jSONObjectA, "network_type", lVarA.d.c());
        y.a(jSONObjectA, TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, nVar.z());
        y.a(jSONObjectA, "os_name", "android");
        y.a(jSONObjectA, "platform", "android");
        y.a(jSONObjectA, "arch", nVar.d());
        y.a(jSONObjectA, "user_id", y.b(lVarA.d().d, "user_id"));
        y.a(jSONObjectA, "app_id", lVarA.d().a);
        y.a(jSONObjectA, "app_bundle_name", aw.d());
        y.a(jSONObjectA, "app_bundle_version", aw.b());
        y.a(jSONObjectA, "battery_level", nVar.a(com.adcolony.sdk.a.c()));
        y.a(jSONObjectA, "cell_service_country_code", nVar.j());
        y.a(jSONObjectA, "timezone_ietf", nVar.k());
        y.b(jSONObjectA, "timezone_gmt_m", nVar.l());
        y.b(jSONObjectA, "timezone_dst_m", nVar.m());
        y.a(jSONObjectA, "launch_metadata", nVar.a());
        y.a(jSONObjectA, "controller_version", lVarA.b());
        this.e = nVar.B();
        y.b(jSONObjectA, "current_orientation", this.e);
        JSONArray jSONArrayB = y.b();
        if (aw.a("com.android.vending")) {
            jSONArrayB.put("google");
        }
        if (aw.a("com.amazon.venezia")) {
            jSONArrayB.put("amazon");
        }
        y.a(jSONObjectA, "available_stores", jSONArrayB);
        this.j = aw.b((Context) com.adcolony.sdk.a.c());
        y.a(jSONObjectA, ApiHelperImpl.PARAM_PERMISSIONS, this.j);
        int i = 40;
        while (!nVar.b && i > 0) {
            try {
                Thread.sleep(50L);
                i--;
            } catch (Exception e) {
            }
        }
        y.a(jSONObjectA, "advertiser_id", nVar.c());
        y.a(jSONObjectA, "limit_tracking", nVar.g());
        if (nVar.c() == null || nVar.c().equals("")) {
            y.a(jSONObjectA, "android_id_sha1", aw.c(nVar.b()));
        }
        return jSONObjectA;
    }
}
