package com.safedk.android;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.a.e;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.analytics.brandsafety.h;
import com.safedk.android.analytics.brandsafety.l;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.analytics.c;
import com.safedk.android.internal.DeviceData;
import com.safedk.android.internal.b;
import com.safedk.android.internal.f;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.d;
import com.safedk.android.utils.g;
import java.io.File;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SafeDK implements com.safedk.android.internal.a {
    public static final String a = "com.safedk";
    public static final String b = "start";
    private static final String c = "SafeDK";
    private static final String d = "SafeDK";
    private static final String e = "https://config.safedk.com/";
    private static final String f = "https://api.safedk.com";
    private static final String g = "com.safedk.AppID";
    private static final String h = "com.safedk.ConfigPrefix";
    private static final String i = "com.safedk.APIPrefix";
    private static final String j = "com.safedk.DebugMode";
    private static final String k = "com.safedk.MaximumStatsSetSize";
    private static final String l = "com.safedk.AggregationThreshold";
    private static final long n = 60000;
    private static final long o = 10000;
    private static String p;
    private static String q;
    private static String r;
    private static int s;
    private static String t;
    private static boolean u;
    private static boolean v;
    private static boolean w;
    private static Context y;
    private long B;
    private DeviceData F;
    private com.safedk.android.analytics.a I;
    private c K;
    private d L;
    private m R;
    private static final List<String> m = Arrays.asList("com.android.vending", "com.amazon.venezia", "com.sec.android.app.samsungapps");
    private static SafeDK x = null;
    private static com.safedk.android.internal.c z = new com.safedk.android.internal.c();
    private static volatile long M = 0;
    private int A = 0;
    private String C = null;
    private String D = null;
    private boolean E = false;
    private com.safedk.android.analytics.brandsafety.d G = null;
    private InterstitialFinder H = null;
    private boolean J = false;
    private HashMap<String, String> N = new HashMap<>();
    private AtomicBoolean O = new AtomicBoolean(false);
    private int P = 0;
    private int Q = 0;

    private SafeDK(Context context) {
        this.F = null;
        y = context;
        this.F = new DeviceData(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("SafeDKToggles", 0);
        this.L = new d(sharedPreferences);
        b(sharedPreferences);
        B();
        if (z.c() && z.d()) {
            Logger.i("SafeDK", "SafeDK Device ID: " + this.C);
        }
    }

    private void a(SharedPreferences sharedPreferences) {
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            if (!entry.getKey().equals(d.d) && !entry.getKey().equals(d.e)) {
                if (entry.getKey().equals(d.b)) {
                    this.B = sharedPreferences.getLong(d.b, 0L);
                } else if (entry.getKey().equals(d.a)) {
                    this.C = sharedPreferences.getString(d.a, null);
                } else if (entry.getKey().equals(d.h)) {
                    z.a(sharedPreferences.getBoolean(d.h, true));
                } else if (entry.getKey().equals(d.i)) {
                    z.b(sharedPreferences.getBoolean(d.i, true));
                } else if (entry.getKey().equals(d.j)) {
                    z.c(sharedPreferences.getBoolean(d.j, false));
                } else if (entry.getKey().equals("settings")) {
                    z.a(sharedPreferences.getString("settings", "{}"));
                } else {
                    try {
                        z.a(entry.getKey(), new f((String) entry.getValue()));
                    } catch (Exception e2) {
                        Logger.e("SafeDK", "Failed to read toggles from shared preferences", e2);
                    }
                }
            }
        }
    }

    private void B() {
        try {
            ApplicationInfo applicationInfo = y.getPackageManager().getApplicationInfo(y.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                a(applicationInfo);
                b(applicationInfo);
                c(applicationInfo);
                d(applicationInfo);
            } else {
                Logger.e("SafeDK", "SafeDK meta data is missing from manifest file");
            }
            this.L.a(s);
        } catch (PackageManager.NameNotFoundException e2) {
            Logger.d("SafeDK", "Couldn't get application's meta data");
        }
    }

    private void a(ApplicationInfo applicationInfo) {
        try {
            try {
                PackageInfo packageInfo = y.getPackageManager().getPackageInfo(y.getPackageName(), 0);
                Logger.d("SafeDK", "package is: " + packageInfo.packageName);
                v = m.contains(y.getPackageManager().getInstallerPackageName(packageInfo.packageName));
                u = (applicationInfo.flags & 2) != 0;
                w = z.b();
                if (w) {
                    Logger.i("SafeDK", "SafeDK Device is in Test Mode");
                }
                r = extractAppIdentifier(applicationInfo.metaData);
                Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendPath("apps").appendPath("cfg").appendPath(r).appendPath(String.valueOf(packageInfo.versionCode)).appendQueryParameter("store", String.valueOf(v));
                if (v) {
                    builderAppendQueryParameter = builderAppendQueryParameter.appendQueryParameter("versionName", packageInfo.versionName);
                }
                if (w) {
                    builderAppendQueryParameter = builderAppendQueryParameter.appendQueryParameter("is_testing", "true").appendQueryParameter("timestamp", String.valueOf(System.currentTimeMillis()));
                }
                String string = builderAppendQueryParameter.build().toString();
                q = extractUrlPrefix(applicationInfo.metaData);
                s = packageInfo.versionCode;
                t = packageInfo.versionName;
                this.D = extractAppIdentifier(applicationInfo.metaData);
                String string2 = applicationInfo.metaData.getString(h);
                if (string2 == null) {
                    p = getDefaultConfig() + string;
                    return;
                }
                if (!string2.endsWith(File.separator)) {
                    string2 = string2 + File.separator;
                }
                if (string.startsWith(File.separator)) {
                    string = string.substring(1);
                }
                p = string2 + string;
                Logger.d("SafeDK", "basePrefix != null, configUrl:" + p);
            } catch (PackageManager.NameNotFoundException e2) {
                Logger.d("SafeDK", "Bad URL; won't update toggles");
            }
        } catch (Throwable th) {
            Logger.e("SafeDK", "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private static String extractAppIdentifier(Bundle metaData) {
        return metaData.getString(g);
    }

    private static String extractUrlPrefix(Bundle metaData) {
        return metaData.getString(i, f);
    }

    private static String getDefaultConfig() {
        return e;
    }

    private void b(ApplicationInfo applicationInfo) {
        boolean z2 = false;
        if (z.d() && z.c() && applicationInfo.metaData.getBoolean(j, false)) {
            z2 = true;
        }
        Logger.setDebugMode(z2);
    }

    private void c(ApplicationInfo applicationInfo) {
        z.a(applicationInfo.metaData.getInt(k, 5000));
    }

    private void d(ApplicationInfo applicationInfo) {
        z.b(applicationInfo.metaData.getInt(l, 500));
    }

    private void C() {
        this.C = UUID.randomUUID().toString();
        this.L.a(this.C);
    }

    public static synchronized SafeDK a(Context context) {
        if (x == null) {
            StartTimeStats.getInstance().startMeasure(a, "start");
            x = new SafeDK(context);
            x.G();
            StartTimeStats.getInstance().stopMeasure("start");
        } else {
            Logger.d("SafeDK", "SafeDK already started");
        }
        return x;
    }

    public static void a(Application application) {
        if (Build.VERSION.SDK_INT >= 14) {
            application.registerActivityLifecycleCallbacks(b.getInstance());
        }
    }

    public static SafeDK getInstance() {
        return x;
    }

    public boolean a() {
        return new Random().nextDouble() * 100.0d < z.f();
    }

    public ConcurrentHashMap<String, f> b() {
        return z.a();
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                ConcurrentHashMap<String, f> concurrentHashMapB = b();
                if (concurrentHashMapB != null) {
                    concurrentHashMapB.remove(f.b);
                    for (String str : concurrentHashMapB.keySet()) {
                        JSONArray jSONArrayB = concurrentHashMapB.get(str).b();
                        if (jSONArrayB.length() > 0) {
                            try {
                                jSONObject.put(str, jSONArrayB);
                            } catch (JSONException e2) {
                                Logger.e("SafeDK", "Failed to get deactivated toggles", e2);
                            }
                        }
                    }
                }
                return jSONObject;
            } catch (Throwable th) {
                Logger.e("SafeDK", "Caught exception", th);
                new com.safedk.android.analytics.a.c().b(th);
                return jSONObject;
            }
        } catch (Throwable th2) {
            return jSONObject;
        }
    }

    public f a(String str) {
        return !z.c() ? new f() : d(str);
    }

    private void D() {
        Logger.d("SafeDK", "Initializing SafeDK, url: " + p);
        Logger.d("SafeDK", "Downloading configuration");
        new Thread(new com.safedk.android.a.b(new com.safedk.android.a.d() { // from class: com.safedk.android.SafeDK.1
            @Override // com.safedk.android.a.d
            public void a(String str, String str2) {
                Logger.d("SafeDK", "Configuration download succeeded");
                SafeDK.this.B = System.currentTimeMillis();
                if (str != null) {
                    SafeDK.this.c(str, str2);
                }
                if (SafeDK.z.b()) {
                    Logger.i("SafeDK", "Configuration response received from server. " + SafeDK.z.a(SafeDK.this.F));
                }
                SafeDK.this.F();
            }

            @Override // com.safedk.android.a.d
            public void a(String str) {
                Logger.e("SafeDK", "Config download error: " + str);
                SafeDK.this.F();
            }

            @Override // com.safedk.android.a.d
            public void b(String str) {
                Logger.e("SafeDK", "Config download failed: " + str);
                SafeDK.this.F();
            }
        }, p, this.L.k())).start();
    }

    private void E() {
        Logger.d("SafeDK", "on downloadConfigurationInBackground()");
        if (z.O()) {
            Logger.d("SafeDK", "Downloading configuration in background");
            new Thread(new com.safedk.android.a.b(new com.safedk.android.a.d() { // from class: com.safedk.android.SafeDK.2
                @Override // com.safedk.android.a.d
                public void a(String str, String str2) {
                    Logger.d("SafeDK", "Configuration download succeeded");
                    SafeDK.z.d(false);
                    SafeDK.this.B = System.currentTimeMillis();
                    if (SafeDK.z.c(str)) {
                        SafeDK.this.d(str, str2);
                        SafeDK.this.K();
                    }
                }

                @Override // com.safedk.android.a.d
                public void a(String str) {
                    SafeDK.z.d(false);
                    Logger.e("SafeDK", "Config download error: " + str);
                }

                @Override // com.safedk.android.a.d
                public void b(String str) {
                    SafeDK.z.d(false);
                    Logger.e("SafeDK", "Config download failed: " + str);
                }
            }, p, this.L.k())).start();
        } else {
            Logger.d("SafeDK", "Download already in progress");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        a(true);
    }

    private void a(boolean z2) {
        Display defaultDisplay;
        if (z2) {
            try {
                Logger.d("SafeDK", "Configuration download completed");
            } catch (Throwable th) {
                new com.safedk.android.analytics.a.c().b(th);
                return;
            }
        }
        if (this.A == 0) {
            boolean zA = g.a(y);
            if (z.d()) {
                b(zA);
                H();
                if (this.I == null) {
                    this.I = new com.safedk.android.analytics.a(y, z.m());
                }
                b.getInstance().registerBackgroundForegroundListener(this);
                I();
                if (z.l() && StatsReporter.c() && zA) {
                    HashMap map = new HashMap();
                    map.put(BrandSafetyUtils.AdType.BANNER.name(), new com.safedk.android.analytics.brandsafety.c(z.v(), z.x(), ""));
                    map.put(BrandSafetyUtils.AdType.MEDIUMRECTANGLE.name(), new l(z.v(), z.x(), ""));
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    WindowManager windowManager = (WindowManager) y.getSystemService("window");
                    this.P = 0;
                    this.Q = 0;
                    if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                        defaultDisplay.getMetrics(displayMetrics);
                        this.P = displayMetrics.heightPixels;
                        this.Q = displayMetrics.widthPixels;
                    }
                    this.R = new m(BrandSafetyUtils.AdType.NATIVE.name(), 0, 0, z.v(), z.x(), BrandSafetyUtils.AdType.NATIVE, 0.0f, this.N, this.Q, this.P);
                    map.put(BrandSafetyUtils.AdType.NATIVE.name(), this.R);
                    new h();
                    this.G = new com.safedk.android.analytics.brandsafety.d(z.g(), z.y(), z.p(), z.u(), map, this.N);
                    this.H = new InterstitialFinder(z.p(), z.r(), z.s(), z.t(), z.v());
                }
                if (zA) {
                    M = System.currentTimeMillis();
                    new Thread(new e(q, r, s, t, u, this.C, this.L, w, v, !b.getInstance().isInBackground())).start();
                }
            }
            this.O.set(true);
        }
        this.A++;
    }

    private static boolean a(String str, String str2, int i2, String str3, boolean z2, String str4, d dVar, boolean z3) {
        if (M == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - M < 10000) {
            return false;
        }
        Logger.d("SafeDK", "reporting device from foreground");
        new Thread(new e(str, str2, i2, str3, z2, str4, dVar, z3, v, true)).start();
        M = jCurrentTimeMillis;
        return true;
    }

    private void b(boolean z2) {
        int iH = z.h();
        int i2 = z.i();
        double dJ = z.j();
        double dK = z.k();
        int iF = z.F();
        int iG = z.G();
        StatsReporter.a(this.F, getUserId(), this.D, dJ, dK, q, w, !z.K());
        StatsCollector.b().a(iH, i2, z2, b.getInstance().isInBackground(), iF, iG, StatsReporter.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, String str2) {
        if (z.a(str, this.F)) {
            d(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str, String str2) {
        Logger.d("SafeDK", "Writing to shared preferences");
        this.L.b(str, str2);
    }

    private synchronized f d(String str) {
        f fVar;
        try {
            if (!z.a().containsKey(str)) {
                z.a(str, new f());
            }
            z.b(str);
            fVar = z.a().get(str);
        } catch (Throwable th) {
            try {
                z.b(str);
                Logger.e("SafeDK", "Caught exception", th);
            } catch (Throwable th2) {
            }
            new com.safedk.android.analytics.a.c().b(th);
            fVar = new f();
        }
        return fVar;
    }

    public String getUserId() {
        return this.C;
    }

    public boolean isConfigurationAvailable() {
        return this.O.get();
    }

    public JSONArray getDeactivatedSDKs() {
        return z.P();
    }

    public String d() {
        return this.D;
    }

    public static int e() {
        return s;
    }

    public boolean f() {
        return w;
    }

    private void G() {
        if (!z.c()) {
            Logger.d("SafeDK", "SafeDK is disabled.");
            this.A++;
            return;
        }
        if (z.d()) {
            H();
            I();
        }
        if (J()) {
            D();
        } else {
            Logger.d("SafeDK", "Not downloading configuration due to short interval since last download");
            a(false);
        }
    }

    private synchronized void H() {
        if (!this.J) {
            com.safedk.android.analytics.a.c cVar = new com.safedk.android.analytics.a.c(y, Thread.getDefaultUncaughtExceptionHandler(), q, z.q());
            Thread.setDefaultUncaughtExceptionHandler(cVar);
            cVar.a();
            b.getInstance().registerBackgroundForegroundListener(this);
            if (!b.getInstance().isInBackground()) {
                z();
            }
            this.J = true;
        }
    }

    private synchronized void I() {
        try {
            if (this.K == null) {
                this.K = new c(y);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                y.registerReceiver(this.K, intentFilter);
            }
        } catch (Throwable th) {
        }
    }

    public Context g() {
        return y;
    }

    public boolean h() {
        return z.e() || i();
    }

    public boolean i() {
        try {
            return z.J().contains(this.C);
        } catch (Throwable th) {
            Logger.e("SafeDK", "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
            return false;
        }
    }

    public static boolean j() {
        return z.D();
    }

    public boolean k() {
        return !z.M();
    }

    public boolean l() {
        return !z.n();
    }

    public boolean m() {
        return z.o();
    }

    public DeviceData n() {
        return this.F;
    }

    public com.safedk.android.analytics.brandsafety.d o() {
        return this.G;
    }

    public void a(String str, String str2) {
        Logger.d("SafeDK", String.format("added native view address: %s from sdk: %s", str, str2));
        this.N.put(str, str2);
    }

    public InterstitialFinder p() {
        return this.H;
    }

    public String q() {
        return q;
    }

    public int r() {
        return z.w();
    }

    public int s() {
        return z.x();
    }

    public boolean t() {
        return z.K();
    }

    public JSONObject u() {
        return z.H();
    }

    public JSONObject v() {
        return z.I();
    }

    public int w() {
        return this.Q;
    }

    public int x() {
        return this.P;
    }

    private void b(SharedPreferences sharedPreferences) {
        Logger.d("SafeDK", "Reading configuration from shared preferences");
        try {
            this.C = this.L.c();
            if (this.C == null) {
                C();
            }
            this.F.a(this.C);
            this.B = this.L.d();
            if (!this.L.l()) {
                Logger.d("SafeDK", "Configuration in SharedPreferences has no signature field");
                a(sharedPreferences);
            } else {
                String strE = this.L.e();
                if (!strE.isEmpty()) {
                    Logger.d("SafeDK", "Parsing configuration from shared preferences");
                    z.a(strE, this.F);
                }
            }
        } catch (Throwable th) {
            Logger.e("SafeDK", "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
        if (z.b()) {
            Logger.i("SafeDK", "Configuration loaded from Disk. " + z.a(this.F));
        }
    }

    private boolean J() {
        try {
            int iB = z.B();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.L.d();
            long j2 = iB * 60000;
            if (z.d()) {
                return j2 <= jCurrentTimeMillis;
            }
            return jCurrentTimeMillis >= (z.E() * 60) * 1000;
        } catch (Throwable th) {
            Logger.e("SafeDK", "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
            return true;
        }
    }

    @Override // com.safedk.android.internal.a
    public synchronized void y() {
        try {
            Logger.d("SafeDK", "SafeDK onBackground");
            if (this.I != null) {
                this.I.interrupt();
                this.I = null;
            }
            if (z.N()) {
                if (System.currentTimeMillis() - this.B > z.C() * 60000) {
                    E();
                } else if (this.E) {
                    K();
                }
            }
        } catch (Throwable th) {
            Logger.e("SafeDK", "Failed to perform onBackground", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    @Override // com.safedk.android.internal.a
    public synchronized void z() {
        Logger.d("SafeDK", "onForeground");
        if (this.I == null) {
            this.I = new com.safedk.android.analytics.a(y, z.m());
            this.I.start();
        }
        if (z.d()) {
            boolean zA = a(q, r, s, t, u, this.C, this.L, w);
            long jH = this.L.h();
            if (!zA && jH == 0) {
                Logger.d("SafeDKDevices", "didn't report from foreground");
                long jCurrentTimeMillis = System.currentTimeMillis() + e.a(this.C);
                if (new Date(this.L.i()).getDate() != new Date(jCurrentTimeMillis).getDate()) {
                    Logger.d("SafeDKDevices", "setting real lastForegroundTime");
                    this.L.a(jCurrentTimeMillis);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (b.getInstance().isInBackground()) {
            Runtime.getRuntime().exit(0);
        } else {
            Logger.d("SafeDK", "Application in foreground! kill next time you go to background");
            this.E = true;
        }
    }

    public synchronized void a(Activity activity) {
        Logger.d("SafeDK", "Starting interstitial finder in activity " + activity.getClass().getName());
        if (this.H != null) {
            this.H.a(activity);
        }
    }

    public synchronized void b(Activity activity) {
        Logger.d("SafeDK", "Stopping interstitial finder in activity " + activity.getClass().getName());
        if (this.H != null) {
            this.H.b(activity);
        }
    }

    public synchronized void b(String str) {
        if (this.H != null) {
            this.H.a(str);
        }
    }

    public synchronized void c(Activity activity) {
        if (this.R != null && (this.P == 0 || this.Q == 0)) {
            DisplayMetrics displayMetricsA = g.a(activity);
            this.Q = displayMetricsA.widthPixels;
            this.P = displayMetricsA.heightPixels;
            this.R.a(this.Q, this.P);
            Logger.d("SafeDK", String.format("screen metrics set: width: %d, height: %d", Integer.valueOf(this.Q), Integer.valueOf(this.P)));
        }
        Logger.d("SafeDK", "onForegroundActivity " + activity.getClass().getName());
    }

    public synchronized void d(Activity activity) {
        Logger.d("SafeDK", "onBackgroundActivity " + activity.getClass().getName());
    }

    public void b(String str, String str2) {
        Logger.d("SafeDK", String.format("Adding version to %s, version: %s ", str, str2));
        this.L.a(str, str2);
    }

    public String c(String str) {
        String string = null;
        Logger.d("SafeDK", "getSdkVersion: " + str);
        try {
            JSONObject jSONObject = this.L.j().getJSONObject(str);
            if (jSONObject != null) {
                string = jSONObject.getString(d.g);
                Logger.d("SafeDK", "return sdk version: " + string);
            }
        } catch (Throwable th) {
        }
        return string;
    }
}
