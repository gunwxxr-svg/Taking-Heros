package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.mintegral.msdk.MIntegralConstans;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinSdkImpl extends AppLovinSdk {
    private static Context a;
    private String E;
    private String b;
    private AppLovinSdkSettings c;
    private WeakReference<Activity> d;
    private long e;
    private AppLovinLogger f;
    private fh g;
    private eh h;
    private ag i;
    private ba j;
    private b k;
    private az l;
    private k m;
    private dh n;
    private ak o;
    private ek p;
    private r q;
    private AppLovinAdServiceImpl r;
    private dj s;
    private PostbackServiceImpl t;
    private EventServiceImpl u;
    private MediationServiceImpl v;
    private ds w;
    private ec x;
    private final Object y = new Object();
    private boolean z = false;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;

    public static Context getStaticApplicationContext() {
        return a;
    }

    private static boolean k() {
        return (Build.VERSION.RELEASE.startsWith("1.") || Build.VERSION.RELEASE.startsWith(MIntegralConstans.NATIVE_VIDEO_VERSION) || Build.VERSION.RELEASE.startsWith("2.1")) ? false : true;
    }

    private void l() {
        try {
            if (((Integer) get(ej.c, 0)).intValue() < 812) {
                Log.i(AppLovinLogger.SDK_TAG, "SDK has been updated since last run. Continuing...");
                getSettingsManager().c();
                getSettingsManager().a();
            } else {
                Log.d(AppLovinLogger.SDK_TAG, "SDK has not been updated since last run. Continuing...");
            }
        } catch (Exception e) {
            getLogger().e("AppLovinSdkImpl", "Unable to check for SDK update", e);
        } finally {
            put(ej.c, Integer.valueOf(AppLovinSdk.VERSION_CODE));
        }
    }

    public static void reinitializeAll() {
        synchronized (sdkInstancesLock) {
            for (AppLovinSdkImpl appLovinSdkImpl : sdkInstances) {
                appLovinSdkImpl.g();
            }
        }
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    ba a() {
        return this.j;
    }

    void a(boolean z) {
        synchronized (this.y) {
            this.z = false;
            this.A = z;
        }
        getTaskManager().b();
    }

    b b() {
        return this.k;
    }

    k c() {
        return this.m;
    }

    public boolean checkCorrectInitialization(Context context) {
        try {
            getLogger().d(AppLovinLogger.SDK_TAG, "Checking if SDK is initialized in main activity or application context...");
            Intent intent = new Intent("android.intent.action.MAIN");
            safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, context.getPackageName());
            String stackTraceString = Log.getStackTraceString(new Throwable());
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            if (listQueryIntentActivities != null) {
                getLogger().d(AppLovinLogger.SDK_TAG, "Found " + listQueryIntentActivities.size() + " main activities for this application");
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    if (stackTraceString.contains(it.next().activityInfo.name)) {
                        return true;
                    }
                }
            }
            if (stackTraceString.contains(getApplicationContext().getClass().getName())) {
                getLogger().d(AppLovinLogger.SDK_TAG, "SDK initialized in application context");
                return true;
            }
            getLogger().w(AppLovinLogger.SDK_TAG, "AppLovin SDK was initialized too late in session; SDK should always be initialized within main activity, application context, and/or any relevant entry points");
            getLogger().w(AppLovinLogger.SDK_TAG, "Initialization instead happened from: " + stackTraceString);
            return false;
        } catch (Throwable th) {
            getLogger().e(AppLovinLogger.SDK_TAG, "Error checking if SDK is initialized in main activity or application context...", th);
        }
    }

    public void clear(SharedPreferences sharedPreferences) {
        this.p.a(sharedPreferences);
    }

    dh d() {
        return this.n;
    }

    boolean e() {
        boolean z;
        synchronized (this.y) {
            z = this.z;
        }
        return z;
    }

    void f() {
        synchronized (this.y) {
            if (!this.z && !this.A) {
                g();
            }
        }
    }

    void g() {
        synchronized (this.y) {
            this.z = true;
            getTaskManager().a();
            getTaskManager().a(new ey(this), fi.a);
        }
    }

    public <T> T get(eg<T> egVar) {
        return (T) this.h.a(egVar);
    }

    public <T> T get(ej<T> ejVar) {
        return (T) get(ejVar, null);
    }

    public <T> T get(ej<T> ejVar, T t) {
        return (T) this.p.b(ejVar, t);
    }

    public <T> T get(ej<T> ejVar, T t, SharedPreferences sharedPreferences) {
        return (T) this.p.b(ejVar, t, sharedPreferences);
    }

    public <T> T get(String str, T t, Class cls, SharedPreferences sharedPreferences) {
        return (T) this.p.a(str, t, cls, sharedPreferences);
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public AppLovinAdServiceImpl getAdService() {
        return this.r;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public Context getApplicationContext() {
        return a;
    }

    public List<String> getAsList(eg egVar) {
        return this.h.b(egVar);
    }

    public ag getConnectionManager() {
        return this.i;
    }

    public ak getDataCollector() {
        return this.o;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public AppLovinEventService getEventService() {
        return this.u;
    }

    public az getFileManager() {
        return this.l;
    }

    public Activity getInitializationActivity() {
        if (this.d != null) {
            return this.d.get();
        }
        return null;
    }

    public long getInitializedTimeMillis() {
        return this.e;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public AppLovinLogger getLogger() {
        return this.f;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public String getMediationProvider() {
        return this.E;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public MediationServiceImpl getMediationService() {
        return this.v;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public dj getNativeAdService() {
        return this.s;
    }

    public ds getPersistentPostbackManager() {
        return this.w;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public PostbackServiceImpl getPostbackService() {
        return this.t;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public String getSdkKey() {
        return this.b;
    }

    public ec getSessionTracker() {
        return this.x;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public AppLovinSdkSettings getSettings() {
        return this.c;
    }

    public eh getSettingsManager() {
        return this.h;
    }

    public fh getTaskManager() {
        return this.g;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public String getUserIdentifier() {
        return gg.a();
    }

    public r getZoneManager() {
        return this.q;
    }

    void h() {
        this.h.c();
        this.h.a();
        this.j.a();
        this.k.b();
        g();
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public boolean hasCriticalErrors() {
        return this.B || this.C;
    }

    void i() {
        this.x.a(a);
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public void initialize(String str, AppLovinSdkSettings appLovinSdkSettings, Context context) {
        this.b = str;
        this.c = appLovinSdkSettings;
        this.e = System.currentTimeMillis();
        a = context.getApplicationContext();
        if (context instanceof Activity) {
            this.d = new WeakReference<>((Activity) context);
        }
        try {
            z zVar = new z(this);
            this.f = zVar;
            this.p = new ek(this);
            this.h = new eh(this);
            this.h.b();
            l();
            this.g = new fh(this);
            this.i = new ag(this);
            this.j = new ba(this);
            this.k = new b(this);
            this.l = new az(this);
            this.o = new ak(this);
            this.q = new r(this);
            this.r = new AppLovinAdServiceImpl(this);
            this.s = new dj(this);
            this.t = new PostbackServiceImpl(this);
            this.u = new EventServiceImpl(this);
            this.v = new MediationServiceImpl(this);
            this.w = new ds(this);
            this.m = new k(this);
            this.n = new dh(this);
            this.x = new ec(this);
            if (!k()) {
                this.B = true;
                Log.e(AppLovinLogger.SDK_TAG, "Unable to initialize AppLovin SDK: Android SDK version has to be at least level 8");
            }
            if (!gh.isValidString(str)) {
                this.C = true;
                Log.e(AppLovinLogger.SDK_TAG, "Unable to find AppLovin SDK key. Please add     meta-data android:name=\"applovin.sdk.key\" android:value=\"YOUR_SDK_KEY_HERE\" into AndroidManifest.xml.");
                StringWriter stringWriter = new StringWriter();
                new Throwable("").printStackTrace(AppLovinFilesBridge.printWriterCtor(stringWriter));
                Log.e(AppLovinLogger.SDK_TAG, "Called with an invalid SDK key from: " + stringWriter.toString());
            }
            if (hasCriticalErrors()) {
                a(false);
                return;
            }
            if (appLovinSdkSettings instanceof bx) {
                zVar.a(((bx) appLovinSdkSettings).a());
            }
            if (appLovinSdkSettings instanceof AppLovinInternalSdkSettings) {
                this.h.a(ee.l, Boolean.valueOf(appLovinSdkSettings.isVerboseLoggingEnabled()));
                this.h.a();
            } else if (((Boolean) this.h.a(ee.b)).booleanValue()) {
                appLovinSdkSettings.setTestAdsEnabled(gh.b(context));
                appLovinSdkSettings.setVerboseLogging(gh.c(context));
                this.h.a(appLovinSdkSettings);
                this.h.a();
            }
            g();
        } catch (Throwable th) {
            Log.e(AppLovinLogger.SDK_TAG, "Failed to load AppLovin SDK, ad serving will be disabled", th);
            a(false);
        }
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public void initializeSdk() {
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public boolean isEnabled() {
        boolean z;
        synchronized (this.y) {
            z = this.A;
        }
        return z;
    }

    public boolean isFireOS() {
        Iterator<String> it = ad.a((String) get(ee.cg)).iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(Build.MANUFACTURER)) {
                return true;
            }
        }
        return false;
    }

    public boolean isInitializedInMainActivity() {
        return this.D;
    }

    public boolean isSessionTrackingEnabled() {
        return this.x.c();
    }

    boolean j() {
        return this.x.d();
    }

    public <T> void put(ej<T> ejVar, T t) {
        this.p.a(ejVar, t);
    }

    public <T> void put(ej<T> ejVar, T t, SharedPreferences sharedPreferences) {
        this.p.a(ejVar, t, sharedPreferences);
    }

    public <T> void put(String str, T t, SharedPreferences sharedPreferences) {
        this.p.a(str, t, sharedPreferences);
    }

    public <T> void remove(ej<T> ejVar) {
        this.p.a(ejVar);
    }

    public <T> eg retrieveSetting(String str, eg<T> egVar) {
        return this.h.a(str, (eg<?>) egVar);
    }

    public void setInitializedInMainActivity(boolean z) {
        this.D = z;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public void setMediationProvider(String str) {
        this.E = str;
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public void setPluginVersion(String str) {
        this.h.a(ee.I, str);
        this.h.a();
    }

    @Override // com.applovin.sdk.AppLovinSdk
    public void setUserIdentifier(String str) {
        gg.a(str);
    }
}
