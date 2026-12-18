package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.NonNull;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.integralads.avid.library.adcolony.BuildConfig;
import com.integralads.avid.library.adcolony.session.ExternalAvidAdSessionContext;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.mopub.common.GpsHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.internal.partials.AdColonyNetworkBridge;
import com.safedk.android.internal.partials.AdColonyThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.network.VungleApiClient;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class l implements p.a {
    private static volatile String I = null;
    static final String a = "026ae9c9824b3e483fa6c71fa88f57ae27816141";
    static final String b = "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5";
    static String e;
    private JSONObject A;
    private String D;
    private String E;
    private String F;
    private String G;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private int U;
    private Application.ActivityLifecycleCallbacks X;
    private ExternalAvidAdSessionContext Y;
    n c;
    aj d;
    boolean f;
    private m g;
    private ag h;
    private q i;
    private ao j;
    private d k;
    private o l;
    private t m;
    private at n;
    private ar o;
    private ADCCrashReportManager p;
    private ac q;
    private c r;
    private az s;
    private AdColonyInterstitial t;
    private AdColonyRewardListener u;
    private AdColonyAppOptions w;
    private af x;
    private boolean y;
    private af z;
    private HashMap<String, AdColonyCustomMessageListener> v = new HashMap<>();
    private HashMap<String, AdColonyZone> B = new HashMap<>();
    private HashMap<Integer, ay> C = new HashMap<>();
    private String H = "";
    private int V = 1;
    private final int W = 120;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/l;-><clinit>()V");
            safedk_l_clinit_6a6d8c8fff17b48d322dbf547b28798d();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/l;-><clinit>()V");
        }
    }

    public static String safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(AdvertisingIdClient.Info p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
        String id = p0.getId();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
        return id;
    }

    public static boolean safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(AdvertisingIdClient.Info p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
        boolean zIsLimitAdTrackingEnabled = p0.isLimitAdTrackingEnabled();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
        return zIsLimitAdTrackingEnabled;
    }

    public static AdvertisingIdClient.Info safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(Context p0) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(p0);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
        return advertisingIdInfo;
    }

    public static ExternalAvidAdSessionContext safedk_ExternalAvidAdSessionContext_init_5f654f1d1258d84a27b78ca0417354fc(String p0, boolean p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;-><init>(Ljava/lang/String;Z)V");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;-><init>(Ljava/lang/String;Z)V");
        ExternalAvidAdSessionContext externalAvidAdSessionContext = new ExternalAvidAdSessionContext(p0, p1);
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;-><init>(Ljava/lang/String;Z)V");
        return externalAvidAdSessionContext;
    }

    l() {
    }

    static void safedk_l_clinit_6a6d8c8fff17b48d322dbf547b28798d() {
        e = "https://adc3-launch.adcolony.com/v4/launch";
        I = "";
    }

    Activity a() {
        return a.c();
    }

    void a(AdColonyAppOptions adColonyAppOptions, boolean z) {
        this.L = z;
        this.w = adColonyAppOptions;
        this.p = new ADCCrashReportManager();
        this.h = new ag();
        this.g = new m();
        this.i = new q();
        this.i.a();
        this.j = new ao();
        this.j.a();
        this.k = new d();
        this.k.a();
        this.l = new o();
        this.m = new t();
        this.m.a();
        this.q = new ac();
        ac acVar = this.q;
        ac.c();
        this.o = new ar();
        this.o.a();
        this.n = new at();
        this.n.a();
        this.c = new n();
        this.c.e();
        this.d = new aj();
        this.D = this.d.c();
        AdColony.a(a.c(), adColonyAppOptions);
        if (!z) {
            this.P = AdColonyFilesBridge.fileExists(new File(this.o.g() + a));
            this.Q = AdColonyFilesBridge.fileExists(new File(this.o.g() + b));
            this.O = this.P && this.Q && y.b(y.c(new StringBuilder().append(this.o.g()).append(a).toString()), GeneralPropertiesWorker.SDK_VERSION).equals(this.c.D());
            if (this.P) {
                this.A = y.c(this.o.g() + a);
                b(this.A);
            }
            e(this.O);
            J();
        }
        a.a("Module.load", new ah() { // from class: com.adcolony.sdk.l.1
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                l.this.a(afVar);
            }
        });
        a.a("Module.unload", new ah() { // from class: com.adcolony.sdk.l.12
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                l.this.f(afVar);
            }
        });
        a.a("AdColony.on_configured", new ah() { // from class: com.adcolony.sdk.l.13
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                l.this.M = true;
                if (l.this.S) {
                    JSONObject jSONObjectA = y.a();
                    JSONObject jSONObjectA2 = y.a();
                    y.a(jSONObjectA2, TapjoyConstants.TJC_APP_VERSION_NAME, aw.b());
                    y.a(jSONObjectA, "app_bundle_info", jSONObjectA2);
                    new af("AdColony.on_update", 1, jSONObjectA).b();
                    l.this.S = false;
                }
                if (l.this.T) {
                    new af("AdColony.on_install", 1).b();
                }
                if (ac.l != null) {
                    ac.l.b(y.b(afVar.c(), "app_session_id"));
                }
                if (AdColonyEventTracker.b()) {
                    AdColonyEventTracker.a();
                }
                int iA = y.a(afVar.c(), "concurrent_requests", 4);
                if (iA != l.this.i.b()) {
                    l.this.i.a(iA);
                }
            }
        });
        a.a("AdColony.get_app_info", new ah() { // from class: com.adcolony.sdk.l.14
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                l.this.g(afVar);
            }
        });
        a.a("AdColony.v4vc_reward", new ah() { // from class: com.adcolony.sdk.l.15
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                l.this.d(afVar);
            }
        });
        a.a("AdColony.zone_info", new ah() { // from class: com.adcolony.sdk.l.16
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                l.this.e(afVar);
            }
        });
        a.a("AdColony.probe_launch_server", new ah() { // from class: com.adcolony.sdk.l.17
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                l.this.a(true, true);
            }
        });
        a.a("Crypto.sha1", new ah() { // from class: com.adcolony.sdk.l.18
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                JSONObject jSONObjectA = y.a();
                y.a(jSONObjectA, "sha1", aw.c(y.b(afVar.c(), "data")));
                afVar.a(jSONObjectA).b();
            }
        });
        a.a("Crypto.crc32", new ah() { // from class: com.adcolony.sdk.l.19
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                JSONObject jSONObjectA = y.a();
                y.b(jSONObjectA, "crc32", aw.b(y.b(afVar.c(), "data")));
                afVar.a(jSONObjectA).b();
            }
        });
        a.a("Crypto.uuid", new ah() { // from class: com.adcolony.sdk.l.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                int iC = y.c(afVar.c(), "number");
                JSONObject jSONObjectA = y.a();
                y.a(jSONObjectA, "uuids", aw.a(iC));
                afVar.a(jSONObjectA).b();
            }
        });
        a.a("Device.query_advertiser_info", new ah() { // from class: com.adcolony.sdk.l.3
            @Override // com.adcolony.sdk.ah
            public void a(final af afVar) {
                final Activity activityC = a.c();
                if (activityC != null) {
                    AdColonyThreadBridge.executorExecute(aw.b, new Runnable() { // from class: com.adcolony.sdk.l.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            l.this.a(activityC, afVar);
                        }
                    });
                }
            }
        });
        a.a("AdColony.controller_version", new ah() { // from class: com.adcolony.sdk.l.4
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                l.this.c.f = y.b(afVar.c(), "version");
                if (ac.l != null) {
                    ac.l.a(l.this.c.f);
                }
                new aa.a().a("Controller version: ").a(l.this.c.f).a(aa.d);
            }
        });
        int iA = aw.a(this.o);
        this.S = iA == 1;
        this.T = iA == 2;
    }

    private boolean E() {
        if (this.L || !this.c.d().contains("arm") || ADCNative.nativeNeonSupported()) {
            return true;
        }
        new aa.a().a("ARM architechture without NEON support. Disabling AdColony.").a(aa.g);
        a(true);
        return false;
    }

    private boolean e(boolean z) {
        return a(z, false);
    }

    String b() {
        return this.H;
    }

    JSONObject c() {
        return this.A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(boolean z, boolean z2) {
        if (!a.d()) {
            return false;
        }
        this.R = z2;
        this.O = z;
        if (z && !z2 && !I()) {
            return false;
        }
        F();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        AdColonyThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.adcolony.sdk.l.5
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectA = y.a();
                y.a(jSONObjectA, "url", l.e);
                y.a(jSONObjectA, "content_type", "application/json");
                y.a(jSONObjectA, AppLovinEventTypes.USER_VIEWED_CONTENT, l.this.c.a(l.this.c).toString());
                new aa.a().a("Launch: ").a(l.this.c.a(l.this.c).toString()).a(aa.b);
                new aa.a().a("Saving Launch to ").a(l.this.o.g()).a(l.a).a(aa.d);
                l.this.i.a(new p(new af("WebServices.post", 0, jSONObjectA), l.this));
            }
        }));
    }

    private boolean a(JSONObject jSONObject) {
        if (!this.O) {
            new aa.a().a("Non-standard launch. Downloading new controller.").a(aa.f);
            return true;
        }
        if (this.A != null && y.b(y.f(this.A, "controller"), "sha1").equals(y.b(y.f(jSONObject, "controller"), "sha1"))) {
            return false;
        }
        new aa.a().a("Controller sha1 does not match, downloading new controller.").a(aa.f);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(af afVar) {
        a(y.c(afVar.c(), "id"));
    }

    void a(boolean z) {
        this.L = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(af afVar) {
        JSONObject jSONObject = this.w.d;
        y.a(jSONObject, "app_id", this.w.a);
        y.a(jSONObject, "zone_ids", this.w.c);
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "options", jSONObject);
        afVar.a(jSONObjectA).b();
    }

    boolean a(final af afVar) {
        final Activity activityC = a.c();
        if (activityC == null) {
            return false;
        }
        try {
            final int iC = afVar.c().has("id") ? y.c(afVar.c(), "id") : 0;
            if (iC <= 0) {
                iC = this.h.d();
            }
            a(iC);
            boolean zD = y.d(afVar.c(), "is_webview");
            final boolean zD2 = y.d(afVar.c(), "is_display_module");
            if (zD) {
                aw.a(new Runnable() { // from class: com.adcolony.sdk.l.6
                    @Override // java.lang.Runnable
                    public void run() {
                        ay ayVar = new ay(activityC.getApplicationContext(), l.this.h.d(), zD2);
                        ayVar.a(true, afVar);
                        l.this.C.put(Integer.valueOf(ayVar.a()), ayVar);
                    }
                });
            } else {
                final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                executorServiceNewSingleThreadExecutor.submit(new Runnable() { // from class: com.adcolony.sdk.l.7
                    @Override // java.lang.Runnable
                    public void run() {
                        JSONObject jSONObjectF = y.f(afVar.c(), TJAdUnitConstants.String.VIDEO_INFO);
                        l lVarA = a.a();
                        if (iC == 1 && lVarA.d() != null) {
                            y.a(jSONObjectF, "options", lVarA.d().d());
                        }
                        l.this.h.a(new ADCVMModule(activityC, iC, y.b(afVar.c(), "filepath"), jSONObjectF, executorServiceNewSingleThreadExecutor));
                    }
                });
                JSONObject jSONObjectA = y.a();
                y.a(jSONObjectA, "success", true);
                y.b(jSONObjectA, "id", iC);
                afVar.a(jSONObjectA).b();
            }
            return true;
        } catch (RuntimeException e2) {
            new aa.a().a("Failed to create AdUnit file://").a(y.b(afVar.c(), "filepath")).a(aa.h);
            new aa.a().a(e2.toString()).a(aa.h);
            e2.printStackTrace();
            return false;
        }
    }

    void b(af afVar) {
        this.x = afVar;
    }

    void c(af afVar) {
        this.z = afVar;
    }

    private void G() {
        if (a.a().l().e()) {
            this.U++;
            this.V = this.V * this.U <= 120 ? this.V * this.U : 120;
            aw.a(new Runnable() { // from class: com.adcolony.sdk.l.8
                @Override // java.lang.Runnable
                public void run() {
                    new Handler().postDelayed(new Runnable() { // from class: com.adcolony.sdk.l.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (a.a().l().e()) {
                                l.this.F();
                            }
                        }
                    }, l.this.V * 1000);
                }
            });
            return;
        }
        new aa.a().a("Max launch server download attempts hit, or AdColony is no longer").a(" active.").a(aa.f);
    }

    @Override // com.adcolony.sdk.p.a
    public void a(p pVar, af afVar, Map<String, List<String>> map) {
        if (pVar.a.equals(e)) {
            if (pVar.c) {
                new aa.a().a("Launch: ").a(pVar.b).a(aa.b);
                JSONObject jSONObjectA = y.a(pVar.b);
                y.a(jSONObjectA, GeneralPropertiesWorker.SDK_VERSION, this.c.D());
                y.h(jSONObjectA, this.o.g() + a);
                if (!c(jSONObjectA)) {
                    if (!this.O) {
                        new aa.a().a("Incomplete or disabled launch server response. ").a("Disabling AdColony until next launch.").a(aa.g);
                        a(true);
                        return;
                    }
                    return;
                }
                if (a(jSONObjectA)) {
                    new aa.a().a("Controller missing or out of date. Downloading controller").a(aa.d);
                    JSONObject jSONObjectA2 = y.a();
                    y.a(jSONObjectA2, "url", this.E);
                    y.a(jSONObjectA2, "filepath", this.o.g() + b);
                    this.i.a(new p(new af("WebServices.download", 0, jSONObjectA2), this));
                }
                this.A = jSONObjectA;
                return;
            }
            G();
            return;
        }
        if (pVar.a.equals(this.E)) {
            if (!c(this.F)) {
                new aa.a().a("Downloaded controller sha1 does not match, retrying.").a(aa.e);
                G();
            } else if (!this.O && !this.R) {
                aw.a(new Runnable() { // from class: com.adcolony.sdk.l.9
                    @Override // java.lang.Runnable
                    public void run() {
                        new aa.a().a("Loaded library. Success=" + l.this.I()).a(aa.b);
                    }
                });
            }
        }
    }

    private boolean H() {
        if (!this.N) {
            try {
                System.loadLibrary("js");
                System.loadLibrary(BuildConfig.SDK_NAME);
            } catch (UnsatisfiedLinkError e2) {
                a(true);
                new aa.a().a("Expecting libadcolony.so in libs folder but it was not found.").a(" Disabling AdColony until next launch.").a(aa.g);
                return false;
            }
        }
        this.N = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I() {
        if (!H()) {
            return false;
        }
        this.p.a();
        this.p.b();
        this.h.a();
        E();
        return true;
    }

    private boolean c(String str) {
        Activity activityC = a.c();
        if (activityC != null) {
            File file = new File(activityC.getFilesDir().getAbsolutePath() + "/adc3/" + b);
            if (AdColonyFilesBridge.fileExists(file)) {
                return aw.a(str, file);
            }
        }
        return false;
    }

    boolean a(Context context, af afVar) {
        if (context == null) {
            return false;
        }
        AdvertisingIdClient.Info infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb = null;
        try {
            infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(context);
        } catch (Exception e2) {
            e2.printStackTrace();
            if (Build.MANUFACTURER.equals(VungleApiClient.MANUFACTURER_AMAZON)) {
                return false;
            }
            new aa.a().a("Advertising ID is not available. Collecting Android ID instead of").a(" Advertising ID.").a(aa.e);
            return false;
        } catch (NoClassDefFoundError e3) {
            new aa.a().a("Google Play Services ads dependencies are missing. Collecting ").a("Android ID instead of Advertising ID.").a(aa.e);
            return false;
        } catch (NoSuchMethodError e4) {
            new aa.a().a("Google Play Services is out of date, please update to GPS 4.0+. ").a("Collecting Android ID instead of Advertising ID.").a(aa.e);
        }
        if (infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb == null) {
            return false;
        }
        this.c.a = safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb);
        ac.l.g.put(GpsHelper.ADVERTISING_ID_KEY, this.c.a);
        this.c.c = safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb);
        this.c.b = true;
        if (afVar != null) {
            JSONObject jSONObjectA = y.a();
            y.a(jSONObjectA, "advertiser_id", this.c.c());
            y.a(jSONObjectA, "limit_ad_tracking", this.c.g());
            afVar.a(jSONObjectA).b();
        }
        return true;
    }

    void a(AdColonyAppOptions adColonyAppOptions) {
        synchronized (this.k.c()) {
            Iterator<Map.Entry<String, AdColonyInterstitial>> it = this.k.c().entrySet().iterator();
            while (it.hasNext()) {
                AdColonyInterstitial value = it.next().getValue();
                AdColonyInterstitialListener listener = value.getListener();
                value.a(true);
                if (listener != null) {
                    listener.onExpiring(value);
                }
            }
            this.k.c().clear();
        }
        this.M = false;
        a(1);
        this.B.clear();
        this.w = adColonyAppOptions;
        this.h.a();
        a(true, true);
    }

    boolean a(int i) {
        if (this.h.a(i) == null) {
            return false;
        }
        if (this.C.containsKey(Integer.valueOf(i))) {
            ay ayVar = this.C.get(Integer.valueOf(i));
            if (ayVar.g()) {
                AdColonyNetworkBridge.webviewLoadUrl(ayVar, "about:blank");
                ayVar.clearCache(true);
                ayVar.removeAllViews();
                ayVar.a(true);
            }
            this.C.remove(Integer.valueOf(i));
        }
        if (this.z != null) {
            this.z.b();
            this.z = null;
            this.y = false;
        }
        new aa.a().a("Destroying module with id = ").a(i).a(aa.d);
        return true;
    }

    private void b(JSONObject jSONObject) {
        if (!ADCVMModule.a) {
            JSONObject jSONObjectF = y.f(jSONObject, "logging");
            ac.k = y.a(jSONObjectF, "send_level", 1);
            ac.a = y.d(jSONObjectF, "log_private");
            ac.i = y.a(jSONObjectF, "print_level", 3);
            ADCCrashReportManager.a = y.d(jSONObjectF, "enable_crash_reporting");
            if (ADCCrashReportManager.a && H()) {
                this.p.a();
                this.p.b();
            }
            this.q.a(y.g(jSONObjectF, "modules"));
        }
        this.c.a(y.f(jSONObject, TtmlNode.TAG_METADATA));
        this.H = y.b(y.f(jSONObject, "controller"), "version");
    }

    private boolean c(JSONObject jSONObject) {
        if (jSONObject == null) {
            new aa.a().a("Launch response verification failed - response is null or unknown").a(aa.d);
            return false;
        }
        try {
            JSONObject jSONObjectF = y.f(jSONObject, "controller");
            this.E = y.b(jSONObjectF, "url");
            this.F = y.b(jSONObjectF, "sha1");
            this.G = y.b(jSONObject, "status");
            I = y.b(jSONObject, "pie");
            if (AdColonyEventTracker.b()) {
                AdColonyEventTracker.a();
            }
            b(jSONObject);
        } catch (Exception e2) {
            try {
                AdColonyFilesBridge.fileDelete(new File(this.o.g() + a));
            } catch (Exception e3) {
            }
        }
        if (this.G.equals("disable")) {
            try {
                AdColonyFilesBridge.fileDelete(new File(this.o.g() + b));
            } catch (Exception e4) {
            }
            new aa.a().a("Launch server response with disabled status. Disabling AdColony ").a("until next launch.").a(aa.f);
            a(true);
            return false;
        }
        if (!this.E.equals("") && !this.G.equals("")) {
            return true;
        }
        new aa.a().a("Missing controller status or URL. Disabling AdColony until next ").a("launch.").a(aa.g);
        return false;
    }

    boolean d(final af afVar) {
        if (this.u == null) {
            return false;
        }
        aw.a(new Runnable() { // from class: com.adcolony.sdk.l.10
            @Override // java.lang.Runnable
            public void run() {
                l.this.u.onReward(new AdColonyReward(afVar));
            }
        });
        return true;
    }

    void e(af afVar) {
        AdColonyZone adColonyZone;
        if (this.L) {
            new aa.a().a("AdColony is disabled. Ignoring zone_info message.").a(aa.f);
            return;
        }
        String strB = y.b(afVar.c(), "zone_id");
        if (this.B.containsKey(strB)) {
            adColonyZone = this.B.get(strB);
        } else {
            adColonyZone = new AdColonyZone(strB);
            this.B.put(strB, adColonyZone);
        }
        adColonyZone.a(afVar);
    }

    /* JADX INFO: renamed from: com.adcolony.sdk.l$11, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass11 implements Application.ActivityLifecycleCallbacks {
        final /* synthetic */ l a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass11(l lVar) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$11;-><init>(Lcom/adcolony/sdk/l;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(lVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/l$11;-><init>(Lcom/adcolony/sdk/l;)V");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$11;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/l$11;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_l$11_onActivityCreated_5442b5c5ab6c49a8f117f6f26121868d(activity, bundle);
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/l$11;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$11;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/l$11;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_l$11_onActivityDestroyed_180b2b65c6e02b99b81cfda302b5e0d0(activity);
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/l$11;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$11;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/l$11;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_l$11_onActivityPaused_27969ecffbf8aa5c59ca77bd0c574e50(activity);
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/l$11;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$11;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/l$11;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_l$11_onActivityResumed_3492b31042e254f6f62d2638fe9a0ce7(activity);
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/l$11;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$11;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/l$11;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_l$11_onActivitySaveInstanceState_8e3e0357d3c027bf8c935daeca1caf69(activity, bundle);
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/l$11;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$11;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/l$11;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_l$11_onActivityStarted_193bd00814cbafb76d51ad189dadd385(activity);
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/l$11;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$11;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/l$11;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_l$11_onActivityStopped_1cdbf3e43b853261f3c0c15595d4d8b8(activity);
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/l$11;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        private AnonymousClass11(l p1, StartTimeStats p2) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$11;-><init>(Lcom/adcolony/sdk/l;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/l$11;-><init>(Lcom/adcolony/sdk/l;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
            }
        }

        public void safedk_l$11_onActivityResumed_3492b31042e254f6f62d2638fe9a0ce7(Activity p0) {
            a.b = true;
            a.a(p0);
            Activity activityC = a.c();
            if (activityC != null && this.a.j.c() && (activityC instanceof b) && !((b) activityC).g) {
                new aa.a().a("Ignoring onActivityResumed").a(aa.d);
                return;
            }
            new aa.a().a("onActivityResumed() Activity Lifecycle Callback").a(aa.d);
            a.a(p0);
            if (this.a.x != null) {
                this.a.x.a(this.a.x.c()).b();
                this.a.x = null;
            }
            this.a.K = false;
            this.a.j.d(true);
            this.a.j.e(true);
            this.a.j.f(false);
            if (this.a.f && !this.a.j.e()) {
                this.a.j.a(true);
            }
            this.a.l.a();
            if (ac.l == null || ac.l.d == null || ac.l.d.isShutdown()) {
                AdColony.a(p0, a.a().w);
            }
        }

        public void safedk_l$11_onActivityPaused_27969ecffbf8aa5c59ca77bd0c574e50(Activity p0) {
            a.b = false;
            this.a.j.d(false);
            this.a.j.e(true);
            a.a().c.E();
        }

        public void safedk_l$11_onActivityDestroyed_180b2b65c6e02b99b81cfda302b5e0d0(Activity p0) {
        }

        public void safedk_l$11_onActivityStarted_193bd00814cbafb76d51ad189dadd385(Activity p0) {
        }

        public void safedk_l$11_onActivityStopped_1cdbf3e43b853261f3c0c15595d4d8b8(Activity p0) {
        }

        public void safedk_l$11_onActivityCreated_5442b5c5ab6c49a8f117f6f26121868d(Activity p0, Bundle p1) {
            if (!this.a.j.e()) {
                this.a.j.a(true);
            }
            a.a(p0);
        }

        public void safedk_l$11_onActivitySaveInstanceState_8e3e0357d3c027bf8c935daeca1caf69(Activity p0, Bundle p1) {
        }
    }

    private void J() {
        Activity activityC = a.c();
        if (activityC != null && this.X == null) {
            this.X = new AnonymousClass11(this);
            Application application = activityC.getApplication();
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.X;
            if (activityLifecycleCallbacks != null) {
                application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        }
    }

    AdColonyAppOptions d() {
        if (this.w == null) {
            this.w = new AdColonyAppOptions();
        }
        return this.w;
    }

    boolean e() {
        return this.w != null;
    }

    void b(@NonNull AdColonyAppOptions adColonyAppOptions) {
        this.w = adColonyAppOptions;
    }

    HashMap<String, AdColonyZone> f() {
        return this.B;
    }

    void b(boolean z) {
        this.K = z;
    }

    boolean g() {
        return this.K;
    }

    boolean h() {
        return this.L;
    }

    AdColonyRewardListener i() {
        return this.u;
    }

    void a(AdColonyRewardListener adColonyRewardListener) {
        this.u = adColonyRewardListener;
    }

    t j() {
        if (this.m == null) {
            this.m = new t();
            this.m.a();
        }
        return this.m;
    }

    ADCCrashReportManager k() {
        if (this.p == null) {
            this.p = new ADCCrashReportManager();
        }
        this.p.a();
        return this.p;
    }

    ao l() {
        if (this.j == null) {
            this.j = new ao();
            this.j.a();
        }
        return this.j;
    }

    d m() {
        if (this.k == null) {
            this.k = new d();
            this.k.a();
        }
        return this.k;
    }

    n n() {
        if (this.c == null) {
            this.c = new n();
            this.c.e();
        }
        return this.c;
    }

    ar o() {
        if (this.o == null) {
            this.o = new ar();
            this.o.a();
        }
        return this.o;
    }

    aj p() {
        if (this.d == null) {
            this.d = new aj();
        }
        return this.d;
    }

    ag q() {
        if (this.h == null) {
            this.h = new ag();
            this.h.a();
        }
        return this.h;
    }

    o r() {
        if (this.l == null) {
            this.l = new o();
        }
        return this.l;
    }

    c s() {
        return this.r;
    }

    void a(c cVar) {
        this.r = cVar;
    }

    az t() {
        return this.s;
    }

    void a(az azVar) {
        this.s = azVar;
    }

    AdColonyInterstitial u() {
        return this.t;
    }

    void a(AdColonyInterstitial adColonyInterstitial) {
        this.t = adColonyInterstitial;
    }

    String v() {
        return this.D;
    }

    void a(String str) {
        this.D = str;
    }

    boolean w() {
        return this.J;
    }

    void c(boolean z) {
        this.J = z;
    }

    HashMap<Integer, ay> x() {
        return this.C;
    }

    boolean y() {
        return this.y;
    }

    void d(boolean z) {
        this.y = z;
    }

    void b(@NonNull String str) {
        e = str;
    }

    HashMap<String, AdColonyCustomMessageListener> z() {
        return this.v;
    }

    boolean A() {
        return this.M;
    }

    boolean B() {
        return this.N;
    }

    static String C() {
        return I;
    }

    ExternalAvidAdSessionContext D() {
        if (this.Y == null) {
            this.Y = safedk_ExternalAvidAdSessionContext_init_5f654f1d1258d84a27b78ca0417354fc("3.3.4", true);
        }
        return this.Y;
    }
}
