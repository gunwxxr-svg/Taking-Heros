package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: IronSourceRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class ca implements aa {
    public static Set<WeakReference<cd>> a;
    private static final Logger b = null;
    private static Activity c;
    private static boolean d;
    private static boolean e;
    private static boolean k;
    private static boolean l;
    private static final Object o = null;
    private final Context f;
    private final fj g;
    private final x h;
    private final ExecutorService i;
    private String j;
    private cd m;
    private String n;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ca;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ca;-><clinit>()V");
            safedk_ca_clinit_851d0da2e6dbe4d2607a7727a055e4f7();
            startTimeStats.stopMeasure("Liqzone/ca;-><clinit>()V");
        }
    }

    public static void safedk_IntegrationHelper_validateIntegration_a4c5ecc6a075017c4b3f6a83f411d8ab(Activity p0) {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/integration/IntegrationHelper;->validateIntegration(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/integration/IntegrationHelper;->validateIntegration(Landroid/app/Activity;)V");
            IntegrationHelper.validateIntegration(p0);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/integration/IntegrationHelper;->validateIntegration(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_IronSource_initISDemandOnly_d8c75f7c7fc0a72b5d34e07fad2eafe9(Activity p0, String p1, IronSource.AD_UNIT[] p2) {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->initISDemandOnly(Landroid/app/Activity;Ljava/lang/String;[Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->initISDemandOnly(Landroid/app/Activity;Ljava/lang/String;[Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V");
            IronSource.initISDemandOnly(p0, p1, p2);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->initISDemandOnly(Landroid/app/Activity;Ljava/lang/String;[Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V");
        }
    }

    public static void safedk_IronSource_init_7e2c04c9c1ebe22ead976436459b4a3e(Activity p0, String p1, IronSource.AD_UNIT[] p2) {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->init(Landroid/app/Activity;Ljava/lang/String;[Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource;->init(Landroid/app/Activity;Ljava/lang/String;[Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V");
            IronSource.init(p0, p1, p2);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->init(Landroid/app/Activity;Ljava/lang/String;[Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V");
        }
    }

    public static IronSource.AD_UNIT safedk_getSField_IronSource$AD_UNIT_INTERSTITIAL_0551c4a08216b60f5f4e9964306d13b3() {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: SField> Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;->INTERSTITIAL:Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return (IronSource.AD_UNIT) DexBridge.generateEmptyObject("Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;->INTERSTITIAL:Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;->INTERSTITIAL:Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        return ad_unit;
    }

    public static IronSource.AD_UNIT safedk_getSField_IronSource$AD_UNIT_REWARDED_VIDEO_c22638ce7cce3dc3da1fea258f90f715() {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: SField> Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;->REWARDED_VIDEO:Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.e)) {
            return (IronSource.AD_UNIT) DexBridge.generateEmptyObject("Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.e, "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;->REWARDED_VIDEO:Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;->REWARDED_VIDEO:Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        return ad_unit;
    }

    static void safedk_ca_clinit_851d0da2e6dbe4d2607a7727a055e4f7() {
        b = LoggerFactory.getLogger(ca.class);
        a = new HashSet();
        o = new Object();
    }

    public ca(Context context, fj iQzoneContext, x controlObject, ExecutorService bulkThreads) {
        this.h = controlObject;
        this.f = context;
        this.g = iQzoneContext;
        this.i = bulkThreads;
    }

    public static synchronized void a(Activity myActivity) {
        synchronized (o) {
            c = myActivity;
        }
    }

    private static Map<String, String> a(String magicString) {
        b.info("parsing params " + magicString);
        Map<String, String> returnVals = new HashMap<>();
        String[] split = magicString.split(";");
        for (String splitItem : split) {
            if (splitItem.contains(Constants.RequestParameters.EQUAL)) {
                String[] splitAgain = splitItem.split(Constants.RequestParameters.EQUAL);
                String key = splitAgain[0];
                String value = splitAgain[1];
                returnVals.put(key, value);
                b.debug("key = " + key);
                b.debug("value = " + value);
            }
        }
        return returnVals;
    }

    @Override // iqzone.aa
    public ad a(v adSpec, Map<String, String> systemParams) {
        Activity activity;
        long timeout;
        try {
            fq terminationType = this.h.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            this.j = parsedParams.get("IRONSOURCE_APP_KEY");
            b.debug("IRONSOURCE_APP_KEY = " + this.j);
            this.n = parsedParams.get("IRONSOURCE_INSTANCE_ID");
            b.debug("IRONSOURCE_INSTANCE_ID = " + this.n);
            b.debug("IRONSOURCE_INITIALIZATION 9 initializedVideo = " + k);
            b.debug("IRONSOURCE_INITIALIZATION 9 initializedInterstitial = " + l);
            b.debug("myActivity = " + c);
            synchronized (o) {
                activity = c;
            }
            if (activity == null) {
                b.error("no activity set for ironsource");
                return new ac() { // from class: iqzone.ca.1
                };
            }
            safedk_IntegrationHelper_validateIntegration_a4c5ecc6a075017c4b3f6a83f411d8ab(activity);
            String initSleep = parsedParams.get("INIT_SLEEP");
            int initSleepInt = 500;
            if (initSleep != null) {
                try {
                    initSleepInt = Integer.parseInt(initSleep);
                } catch (Throwable t) {
                    b.debug("ERROR", t);
                }
            }
            switch (AnonymousClass3.a[adSpec.ordinal()]) {
                case 1:
                    if (!k) {
                        k = true;
                        if (this.n != null && !this.n.isEmpty() && !cc.a.contains(safedk_getSField_IronSource$AD_UNIT_REWARDED_VIDEO_c22638ce7cce3dc3da1fea258f90f715())) {
                            cc.a.add(safedk_getSField_IronSource$AD_UNIT_REWARDED_VIDEO_c22638ce7cce3dc3da1fea258f90f715());
                            b.debug("IRONSOURCE_INITIALIZATION Rewarded instance");
                            safedk_IronSource_initISDemandOnly_d8c75f7c7fc0a72b5d34e07fad2eafe9(activity, this.j, new IronSource.AD_UNIT[]{safedk_getSField_IronSource$AD_UNIT_REWARDED_VIDEO_c22638ce7cce3dc3da1fea258f90f715()});
                        } else {
                            b.debug("IRONSOURCE_INITIALIZATION Rewarded non-instance");
                            safedk_IronSource_init_7e2c04c9c1ebe22ead976436459b4a3e(activity, this.j, new IronSource.AD_UNIT[]{safedk_getSField_IronSource$AD_UNIT_REWARDED_VIDEO_c22638ce7cce3dc3da1fea258f90f715()});
                        }
                        Thread.sleep(initSleepInt);
                    }
                    break;
                case 2:
                    if (!l) {
                        l = true;
                        b.debug("IRONSOURCE_INITIALIZATION Interstitial");
                        if (this.n != null && !this.n.isEmpty() && !cc.a.contains(safedk_getSField_IronSource$AD_UNIT_INTERSTITIAL_0551c4a08216b60f5f4e9964306d13b3())) {
                            cc.a.add(safedk_getSField_IronSource$AD_UNIT_INTERSTITIAL_0551c4a08216b60f5f4e9964306d13b3());
                            b.debug("IRONSOURCE_INITIALIZATION Interstitial instance");
                            safedk_IronSource_initISDemandOnly_d8c75f7c7fc0a72b5d34e07fad2eafe9(activity, this.j, new IronSource.AD_UNIT[]{safedk_getSField_IronSource$AD_UNIT_INTERSTITIAL_0551c4a08216b60f5f4e9964306d13b3()});
                        } else {
                            b.debug("IRONSOURCE_INITIALIZATION Interstitial non-instance");
                            safedk_IronSource_init_7e2c04c9c1ebe22ead976436459b4a3e(activity, this.j, new IronSource.AD_UNIT[]{safedk_getSField_IronSource$AD_UNIT_INTERSTITIAL_0551c4a08216b60f5f4e9964306d13b3()});
                        }
                        Thread.sleep(initSleepInt);
                    }
                    break;
            }
            String skipLess = parsedParams.get("SKIP_VERSIONS_LESS_THAN");
            if (skipLess == null) {
                skipLess = "16";
            }
            if (Build.VERSION.SDK_INT < Integer.parseInt(skipLess)) {
                return new ac() { // from class: iqzone.ca.4
                };
            }
            if (this.m == null) {
                b.debug("IronSource refresh sessionizer == null");
                this.m = new cd(this.g, this.f, this.j, this.n, parsedParams, adSpec, this.i);
            }
            if (activity != null) {
                b.debug("IronSource refresh  activity != null");
                this.m.a(activity);
            }
            this.m.c();
            this.m.b();
            final cc mySession = this.m.a();
            nf watch = new nf();
            watch.a();
            do {
                b.debug("IronSource  refresh while (true)");
                if (mySession != null) {
                    if (mySession.b()) {
                        return new ac() { // from class: iqzone.ca.5
                        };
                    }
                    if (mySession.a()) {
                        b.debug("IronSource  refresh sessionizer.isAdAvailable()");
                        if (mySession.b()) {
                            b.debug("IronSource refresh  sessionizer.failedLoad()");
                            return new ac() { // from class: iqzone.ca.6
                            };
                        }
                        FrameLayout frameLayout = new FrameLayout(this.f);
                        b.debug("IronSource  refresh new FrameLayout(context)");
                        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.ca.7
                            @Override // iqzone.kw
                            public Void a(fi adLaunchType) {
                                ca.b.debug("starting " + adLaunchType);
                                return null;
                            }
                        };
                        b.debug("IronSource  refresh after onStart");
                        return new cb(System.currentTimeMillis(), onStart, new ai(this.g, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.ca.8
                            @Override // iqzone.go
                            public void a() {
                            }

                            @Override // iqzone.go
                            public void b() {
                            }
                        }, new kw<Void, Activity>() { // from class: iqzone.ca.9
                            @Override // iqzone.kw
                            public Void a(Activity activity2) {
                                ca.b.debug("IronSource  refresh callback b4 adavail");
                                if (mySession != null && mySession.a()) {
                                    ca.b.debug("IronSource  refresh sessionizer.isAdAvailable()");
                                    mySession.b(activity2);
                                    return null;
                                }
                                return null;
                            }
                        }, mySession);
                    }
                }
                try {
                    Thread.sleep(100L);
                    if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
                        timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
                    } else {
                        timeout = 3500;
                    }
                } catch (InterruptedException e2) {
                    return new ac() { // from class: iqzone.ca.10
                    };
                }
            } while (watch.c() <= timeout);
            return new ac() { // from class: iqzone.ca.11
            };
        } catch (Throwable t2) {
            b.error("failed to load IronSource ad " + t2.getLocalizedMessage());
            b.error("ERROR: " + t2.getMessage(), t2);
            return new ac() { // from class: iqzone.ca.2
            };
        }
    }

    /* JADX INFO: renamed from: iqzone.ca$3, reason: invalid class name */
    /* JADX INFO: compiled from: IronSourceRefreshable.java */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ca$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/ca$3;-><clinit>()V");
                safedk_ca$3_clinit_7cf1ffa7a067dab3410919af4de24d56();
                startTimeStats.stopMeasure("Liqzone/ca$3;-><clinit>()V");
            }
        }

        static void safedk_ca$3_clinit_7cf1ffa7a067dab3410919af4de24d56() {
            a = new int[v.values().length];
            try {
                a[v.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[v.g.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public static void a(boolean consentAvailable, boolean gdprApplies) {
        d = consentAvailable;
        e = gdprApplies;
    }
}
