package iqzone;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.app.ActivityCompat;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.inmobi.ads.InMobiAdRequest;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiNative;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.sdk.constants.Constants;
import com.p002iqzone.android.context.module.inmobi.InMobiRefreshedNativeAd;
import com.p002iqzone.p003postitial.CoreValues;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.tonyodev.fetch.FetchService;
import java.util.HashMap;
import java.util.Map;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: InMobiRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class bu implements aa {
    private static final Logger b = null;
    private static boolean c;
    private static Activity d;
    private static boolean e;
    private static boolean f;
    private static final Object j = null;
    public by a;
    private final Context g;
    private final fj h;
    private final x i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bu;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bu;-><clinit>()V");
            safedk_bu_clinit_fd59e01ebd21afb3c2aad925ae0ac7a1();
            startTimeStats.stopMeasure("Liqzone/bu;-><clinit>()V");
        }
    }

    public static void safedk_InMobiSdk_updateGDPRConsent_edb9801a993627f199785d045c701b6c(JSONObject p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/sdk/InMobiSdk;->updateGDPRConsent(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk;->updateGDPRConsent(Lorg/json/JSONObject;)V");
            InMobiSdk.updateGDPRConsent(p0);
            startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk;->updateGDPRConsent(Lorg/json/JSONObject;)V");
        }
    }

    static void safedk_bu_clinit_fd59e01ebd21afb3c2aad925ae0ac7a1() {
        b = LoggerFactory.getLogger(bu.class);
        j = new Object();
    }

    public bu(Context context, fj iQzoneContext, x controlObject) {
        this.i = controlObject;
        this.g = context;
        this.h = iQzoneContext;
    }

    public static synchronized void a(Activity activity) {
        synchronized (j) {
            d = activity;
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
        Activity myActivity;
        long sleepTime;
        long timeout;
        try {
            fq terminationType = this.i.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            String ACCOUNT_ID = parsedParams.get("INMOBI_ACCOUNT_ID");
            String PLACEMENT_ID = parsedParams.get("INMOBI_PLACEMENT_ID");
            if (ACCOUNT_ID == null || PLACEMENT_ID == null) {
                b.debug("no ZONE_ID or APP_ID " + ACCOUNT_ID + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + PLACEMENT_ID);
                return new ac() { // from class: iqzone.bu.1
                };
            }
            boolean bannerMode = false;
            String bannerModeString = parsedParams.get("BANNER_MODE");
            if (bannerModeString != null) {
                bannerMode = Boolean.parseBoolean(bannerModeString);
            }
            boolean bannerMode2 = false;
            String bannerModeString2 = parsedParams.get("BANNER_MODE_TWO");
            if (bannerModeString2 != null) {
                bannerMode2 = Boolean.parseBoolean(bannerModeString2);
            }
            boolean nativeMode = false;
            String nativeModeString = parsedParams.get("NATIVE_MODE");
            if (nativeModeString != null) {
                nativeMode = Boolean.parseBoolean(nativeModeString);
            }
            synchronized (j) {
                myActivity = d;
            }
            if (myActivity == null) {
                b.debug("activity null 1");
                return new ac() { // from class: iqzone.bu.12
                };
            }
            boolean initWas = c;
            a(myActivity, ACCOUNT_ID, parsedParams);
            if (parsedParams.containsKey("INMOBI_SLEEP_TIME")) {
                String sleepParam = parsedParams.get("INMOBI_SLEEP_TIME");
                if (sleepParam.equalsIgnoreCase("skip")) {
                    return new ac() { // from class: iqzone.bu.19
                    };
                }
                sleepTime = Long.parseLong(sleepParam);
            } else if (!initWas) {
                sleepTime = 1;
            } else {
                sleepTime = 500;
            }
            Thread.sleep(sleepTime);
            b.debug("ZONE_ID APP_ID " + ACCOUNT_ID + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + PLACEMENT_ID);
            switch (AnonymousClass18.a[adSpec.ordinal()]) {
                case 1:
                case 2:
                    if (bannerMode) {
                        return a(FetchService.ACTION_LOGGING, 480, parsedParams);
                    }
                    if (bannerMode2) {
                        return b(FetchService.ACTION_LOGGING, 480, parsedParams);
                    }
                    if (nativeMode) {
                        return a(parsedParams);
                    }
                    if (this.a == null) {
                        this.a = new by(this.g, ACCOUNT_ID, PLACEMENT_ID);
                    }
                    this.a.d();
                    this.a.c();
                    this.a.b(myActivity);
                    nf watch = new nf();
                    watch.a();
                    do {
                        if (this.a != null && this.a.a()) {
                            return new ac() { // from class: iqzone.bu.20
                            };
                        }
                        if (this.a != null && this.a.e()) {
                            FrameLayout frameLayout = new FrameLayout(this.g);
                            kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.bu.21
                                @Override // iqzone.kw
                                public Void a(fi adLaunchType) {
                                    bu.b.debug("starting " + adLaunchType);
                                    return null;
                                }
                            };
                            return new bv(System.currentTimeMillis(), onStart, new ai(this.h, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.bu.22
                                @Override // iqzone.go
                                public void a() {
                                }

                                @Override // iqzone.go
                                public void b() {
                                }
                            }, new kw<Void, Activity>() { // from class: iqzone.bu.23
                                @Override // iqzone.kw
                                public Void a(Activity activity) {
                                    bu.b.debug("Showing ad " + bu.this.a);
                                    if (bu.this.a != null && bu.this.a.e()) {
                                        bu.b.debug("Showing ad2 " + bu.this.a);
                                        bu.this.a.a(activity);
                                        return null;
                                    }
                                    return null;
                                }
                            }, this.a.b());
                        }
                        try {
                            Thread.sleep(100L);
                            if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
                                timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
                            } else {
                                timeout = 3500;
                            }
                        } catch (InterruptedException e2) {
                            return new ac() { // from class: iqzone.bu.24
                            };
                        }
                    } while (watch.c() <= timeout);
                    return new ac() { // from class: iqzone.bu.25
                    };
                case 3:
                case 4:
                    return b(FetchService.ACTION_LOGGING, 50, parsedParams);
                default:
                    return new ac() { // from class: iqzone.bu.2
                    };
            }
        } catch (Throwable t) {
            b.error(HttpFunctions.ERROR_PREFIX, t);
        }
    }

    /* JADX INFO: renamed from: iqzone.bu$18, reason: invalid class name */
    /* JADX INFO: compiled from: InMobiRefreshable.java */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass18 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bu$18;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/bu$18;-><clinit>()V");
                safedk_bu$18_clinit_7a0cd7c9ae8fdbecb0acd5493bea5bf6();
                startTimeStats.stopMeasure("Liqzone/bu$18;-><clinit>()V");
            }
        }

        static void safedk_bu$18_clinit_7a0cd7c9ae8fdbecb0acd5493bea5bf6() {
            a = new int[v.values().length];
            try {
                a[v.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[v.g.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[v.c.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[v.f.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private void a(final Activity myActivity, final String ACCOUNT_ID, final Map<String, String> parsedParams) {
        b.debug("doing init");
        myActivity.runOnUiThread(new Runnable() { // from class: iqzone.bu.3
            public static void safedk_InMobiSdk_init_014581e2f2b1ec0a4c94b361df9e32a3(Context p0, String p1) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/sdk/InMobiSdk;->init(Landroid/content/Context;Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk;->init(Landroid/content/Context;Ljava/lang/String;)V");
                    InMobiSdk.init(p0, p1);
                    startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk;->init(Landroid/content/Context;Ljava/lang/String;)V");
                }
            }

            public static void safedk_InMobiSdk_init_ff98dd5b102107aaa2a72a34560904c8(Context p0, String p1, JSONObject p2) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/sdk/InMobiSdk;->init(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk;->init(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V");
                    InMobiSdk.init(p0, p1, p2);
                    startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk;->init(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V");
                }
            }

            public static void safedk_InMobiSdk_setGender_9049f495c201e29d383752f50142928d(InMobiSdk.Gender p0) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/sdk/InMobiSdk;->setGender(Lcom/inmobi/sdk/InMobiSdk$Gender;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk;->setGender(Lcom/inmobi/sdk/InMobiSdk$Gender;)V");
                    InMobiSdk.setGender(p0);
                    startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk;->setGender(Lcom/inmobi/sdk/InMobiSdk$Gender;)V");
                }
            }

            public static void safedk_InMobiSdk_setLocation_181bda258751104f759db7e927d4165d(Location p0) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/sdk/InMobiSdk;->setLocation(Landroid/location/Location;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk;->setLocation(Landroid/location/Location;)V");
                    InMobiSdk.setLocation(p0);
                    startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk;->setLocation(Landroid/location/Location;)V");
                }
            }

            public static void safedk_InMobiSdk_setLogLevel_f8726f1b2732dbd8e555df92050d4ff2(InMobiSdk.LogLevel p0) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/sdk/InMobiSdk;->setLogLevel(Lcom/inmobi/sdk/InMobiSdk$LogLevel;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk;->setLogLevel(Lcom/inmobi/sdk/InMobiSdk$LogLevel;)V");
                    InMobiSdk.setLogLevel(p0);
                    startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk;->setLogLevel(Lcom/inmobi/sdk/InMobiSdk$LogLevel;)V");
                }
            }

            public static void safedk_Logger_a_585a650c6f88f91d55513fc54708165e(com.inmobi.commons.core.utilities.Logger.InternalLogLevel p0) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/commons/core/utilities/Logger;->a(Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/Logger;->a(Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;)V");
                    com.inmobi.commons.core.utilities.Logger.a(p0);
                    startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/Logger;->a(Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;)V");
                }
            }

            public static InMobiSdk.Gender safedk_getSField_InMobiSdk$Gender_FEMALE_385922670b89f2cab218760d27841ad7() {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: SField> Lcom/inmobi/sdk/InMobiSdk$Gender;->FEMALE:Lcom/inmobi/sdk/InMobiSdk$Gender;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    return (InMobiSdk.Gender) DexBridge.generateEmptyObject("Lcom/inmobi/sdk/InMobiSdk$Gender;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk$Gender;->FEMALE:Lcom/inmobi/sdk/InMobiSdk$Gender;");
                InMobiSdk.Gender gender = InMobiSdk.Gender.FEMALE;
                startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk$Gender;->FEMALE:Lcom/inmobi/sdk/InMobiSdk$Gender;");
                return gender;
            }

            public static InMobiSdk.Gender safedk_getSField_InMobiSdk$Gender_MALE_3b937444ecbfeb032bf529869cf45b5a() {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: SField> Lcom/inmobi/sdk/InMobiSdk$Gender;->MALE:Lcom/inmobi/sdk/InMobiSdk$Gender;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    return (InMobiSdk.Gender) DexBridge.generateEmptyObject("Lcom/inmobi/sdk/InMobiSdk$Gender;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk$Gender;->MALE:Lcom/inmobi/sdk/InMobiSdk$Gender;");
                InMobiSdk.Gender gender = InMobiSdk.Gender.MALE;
                startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk$Gender;->MALE:Lcom/inmobi/sdk/InMobiSdk$Gender;");
                return gender;
            }

            public static InMobiSdk.LogLevel safedk_getSField_InMobiSdk$LogLevel_DEBUG_4ca16213295dcadbe9820e45417ce0aa() {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: SField> Lcom/inmobi/sdk/InMobiSdk$LogLevel;->DEBUG:Lcom/inmobi/sdk/InMobiSdk$LogLevel;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    return (InMobiSdk.LogLevel) DexBridge.generateEmptyObject("Lcom/inmobi/sdk/InMobiSdk$LogLevel;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk$LogLevel;->DEBUG:Lcom/inmobi/sdk/InMobiSdk$LogLevel;");
                InMobiSdk.LogLevel logLevel = InMobiSdk.LogLevel.DEBUG;
                startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk$LogLevel;->DEBUG:Lcom/inmobi/sdk/InMobiSdk$LogLevel;");
                return logLevel;
            }

            public static com.inmobi.commons.core.utilities.Logger.InternalLogLevel safedk_getSField_Logger$InternalLogLevel_INTERNAL_b072c63b467c02fb861adafbe88722ab() {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: SField> Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;->INTERNAL:Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    return (com.inmobi.commons.core.utilities.Logger.InternalLogLevel) DexBridge.generateEmptyObject("Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;->INTERNAL:Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;");
                com.inmobi.commons.core.utilities.Logger.InternalLogLevel internalLogLevel = com.inmobi.commons.core.utilities.Logger.InternalLogLevel.INTERNAL;
                startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;->INTERNAL:Lcom/inmobi/commons/core/utilities/Logger$InternalLogLevel;");
                return internalLogLevel;
            }

            @Override // java.lang.Runnable
            public void run() {
                bu.b.debug("doing init 2");
                if (parsedParams.containsKey("ENABLE_INMOBI_LOGGING")) {
                    safedk_InMobiSdk_setLogLevel_f8726f1b2732dbd8e555df92050d4ff2(safedk_getSField_InMobiSdk$LogLevel_DEBUG_4ca16213295dcadbe9820e45417ce0aa());
                    safedk_Logger_a_585a650c6f88f91d55513fc54708165e(safedk_getSField_Logger$InternalLogLevel_INTERNAL_b072c63b467c02fb861adafbe88722ab());
                }
                try {
                    if (!bu.c) {
                        try {
                            JSONObject consentObject = new JSONObject();
                            consentObject.put(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE, bu.e);
                            consentObject.put("gdpr", bu.f ? "1" : "0");
                            safedk_InMobiSdk_init_ff98dd5b102107aaa2a72a34560904c8(myActivity, ACCOUNT_ID, consentObject);
                        } catch (JSONException json) {
                            bu.b.error("ERROR", (Throwable) json);
                            safedk_InMobiSdk_init_014581e2f2b1ec0a4c94b361df9e32a3(myActivity, ACCOUNT_ID);
                        }
                        boolean unused = bu.c = true;
                    }
                } catch (Exception e2) {
                    bu.b.error("ERROR", (Throwable) e2);
                }
                try {
                    LocationManager locationManager = (LocationManager) bu.this.g.getSystemService(com.my.target.i.LOCATION);
                    if (ActivityCompat.checkSelfPermission(bu.this.g, "android.permission.ACCESS_FINE_LOCATION") != 0 && ActivityCompat.checkSelfPermission(bu.this.g, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                        Location lastKnownLocation = locationManager.getLastKnownLocation("gps");
                        safedk_InMobiSdk_setLocation_181bda258751104f759db7e927d4165d(lastKnownLocation);
                    }
                } catch (Throwable t) {
                    bu.b.error("ERROR from getLocation(): ", t);
                }
                if (parsedParams.containsKey("USER_DATA_GENDER")) {
                    if (((String) parsedParams.get("USER_DATA_GENDER")).equalsIgnoreCase("m")) {
                        safedk_InMobiSdk_setGender_9049f495c201e29d383752f50142928d(safedk_getSField_InMobiSdk$Gender_MALE_3b937444ecbfeb032bf529869cf45b5a());
                    } else if (((String) parsedParams.get("USER_DATA_GENDER")).equalsIgnoreCase("f")) {
                        safedk_InMobiSdk_setGender_9049f495c201e29d383752f50142928d(safedk_getSField_InMobiSdk$Gender_FEMALE_385922670b89f2cab218760d27841ad7());
                    }
                }
            }
        });
    }

    private ad a(final int width, final int height, final Map<String, String> parsedParams) {
        long timeout;
        boolean interrupt;
        parsedParams.get("INMOBI_ACCOUNT_ID");
        final String PLACEMENT_ID = parsedParams.get("INMOBI_PLACEMENT_ID");
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.bu.4
            @Override // iqzone.mw, iqzone.my
            public synchronized void a(ad refreshedAd) {
                try {
                    super.a(refreshedAd);
                    notifyAll();
                } catch (Throwable th) {
                    notifyAll();
                    throw th;
                }
            }
        };
        mw<ao> adLoadingProvider = new mw<>();
        mw<Boolean> interrupted = new mw<>();
        interrupted.a(false);
        if (d == null) {
            b.info("activity null returning no ad");
            return new ac() { // from class: iqzone.bu.5
            };
        }
        this.h.a().a(new Runnable() { // from class: iqzone.bu.6
            public static InMobiAdRequest safedk_InMobiAdRequest$Builder_build_5e6720afb37bb634a4861fb9370c988c(InMobiAdRequest.Builder p0) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiAdRequest$Builder;->build()Lcom/inmobi/ads/InMobiAdRequest;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequest$Builder;->build()Lcom/inmobi/ads/InMobiAdRequest;");
                InMobiAdRequest inMobiAdRequestBuild = p0.build();
                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequest$Builder;->build()Lcom/inmobi/ads/InMobiAdRequest;");
                return inMobiAdRequestBuild;
            }

            public static InMobiAdRequest.Builder safedk_InMobiAdRequest$Builder_init_c917da956a3df86c7be531f9cff373e8(long p0) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiAdRequest$Builder;-><init>(J)V");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequest$Builder;-><init>(J)V");
                InMobiAdRequest.Builder builder = new InMobiAdRequest.Builder(p0);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequest$Builder;-><init>(J)V");
                return builder;
            }

            public static InMobiAdRequest.Builder safedk_InMobiAdRequest$Builder_setSlotSize_9fd09d1d4b5d2e5726b92ffbc1cb1a4c(InMobiAdRequest.Builder p0, int p1, int p2) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiAdRequest$Builder;->setSlotSize(II)Lcom/inmobi/ads/InMobiAdRequest$Builder;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequest$Builder;->setSlotSize(II)Lcom/inmobi/ads/InMobiAdRequest$Builder;");
                InMobiAdRequest.Builder slotSize = p0.setSlotSize(p1, p2);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequest$Builder;->setSlotSize(II)Lcom/inmobi/ads/InMobiAdRequest$Builder;");
                return slotSize;
            }

            public static void safedk_InMobiBanner_requestAd_03c0209bda8848ef5e6c303a6906c742(Context p0, InMobiAdRequest p1, InMobiBanner.BannerAdRequestListener p2) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->requestAd(Landroid/content/Context;Lcom/inmobi/ads/InMobiAdRequest;Lcom/inmobi/ads/InMobiBanner$BannerAdRequestListener;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiBanner;->requestAd(Landroid/content/Context;Lcom/inmobi/ads/InMobiAdRequest;Lcom/inmobi/ads/InMobiBanner$BannerAdRequestListener;)V");
                    InMobiBanner.requestAd(p0, p1, p2);
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->requestAd(Landroid/content/Context;Lcom/inmobi/ads/InMobiAdRequest;Lcom/inmobi/ads/InMobiBanner$BannerAdRequestListener;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                bu.b.debug("doing request");
                InMobiAdRequest inMobiAdRequest = safedk_InMobiAdRequest$Builder_build_5e6720afb37bb634a4861fb9370c988c(safedk_InMobiAdRequest$Builder_setSlotSize_9fd09d1d4b5d2e5726b92ffbc1cb1a4c(safedk_InMobiAdRequest$Builder_init_c917da956a3df86c7be531f9cff373e8(Long.parseLong(PLACEMENT_ID)), width, height));
                InMobiBanner.BannerAdRequestListener listener = new InMobiBanner.BannerAdRequestListener() { // from class: iqzone.bu.6.1
                    public static InMobiAdRequestStatus.StatusCode safedk_InMobiAdRequestStatus_getStatusCode_4627463983bd3fae5c58a1a8ebe6cda2(InMobiAdRequestStatus p0) {
                        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiAdRequestStatus;->getStatusCode()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                            return (InMobiAdRequestStatus.StatusCode) DexBridge.generateEmptyObject("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus;->getStatusCode()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
                        InMobiAdRequestStatus.StatusCode statusCode = p0.getStatusCode();
                        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus;->getStatusCode()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
                        return statusCode;
                    }

                    public static InMobiAdRequestStatus.StatusCode safedk_getSField_InMobiAdRequestStatus$StatusCode_NO_ERROR_a4251319a299b2ffbed46cb394133b4c() {
                        com.safedk.android.utils.Logger.d("inMobi|SafeDK: SField> Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;->NO_ERROR:Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                            return (InMobiAdRequestStatus.StatusCode) DexBridge.generateEmptyObject("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;->NO_ERROR:Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
                        InMobiAdRequestStatus.StatusCode statusCode = InMobiAdRequestStatus.StatusCode.NO_ERROR;
                        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;->NO_ERROR:Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
                        return statusCode;
                    }

                    @Override // com.inmobi.ads.InMobiBanner.BannerAdRequestListener
                    public void onAdRequestCompleted(InMobiAdRequestStatus status, InMobiBanner bannerAd) {
                        bu.b.debug("request completeed");
                        if (safedk_InMobiAdRequestStatus_getStatusCode_4627463983bd3fae5c58a1a8ebe6cda2(status) != safedk_getSField_InMobiAdRequestStatus$StatusCode_NO_ERROR_a4251319a299b2ffbed46cb394133b4c() || bannerAd == null) {
                            bu.b.info("ad null returning no ad");
                            pushProvider.a(new ac() { // from class: iqzone.bu.6.1.3
                            });
                            return;
                        }
                        bu.b.debug("created not null");
                        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.bu.6.1.1
                            @Override // iqzone.kw
                            public Void a(fi value) {
                                bu.b.debug("onStart");
                                return null;
                            }
                        };
                        long loadedTime = System.currentTimeMillis();
                        bw loadedRefreshableAd = new bw(loadedTime, onStart, new ai(bu.this.h, bannerAd), parsedParams, new go() { // from class: iqzone.bu.6.1.2
                            @Override // iqzone.go
                            public void a() {
                            }

                            @Override // iqzone.go
                            public void b() {
                            }
                        });
                        pushProvider.a(loadedRefreshableAd);
                    }
                };
                safedk_InMobiBanner_requestAd_03c0209bda8848ef5e6c303a6906c742(bu.d, inMobiAdRequest, listener);
            }
        });
        if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
            timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
        } else {
            timeout = 3500;
        }
        nf timeoutWatch = new nf();
        timeoutWatch.a();
        synchronized (pushProvider) {
            do {
                if (pushProvider.b() == null) {
                    interrupt = false;
                    try {
                        pushProvider.wait(20L);
                    } catch (InterruptedException e2) {
                        interrupt = true;
                    }
                    if (timeout < timeoutWatch.c()) {
                        b.info("TIMEOUT EXPIRED");
                        interrupt = true;
                    }
                } else {
                    ad loadedAd = pushProvider.b();
                    b.debug("returning ad unit " + loadedAd);
                    return pushProvider.b();
                }
            } while (!interrupt);
            interrupted.a(true);
            ao adLoading = adLoadingProvider.b();
            if (adLoading != null) {
                adLoading.a();
            }
            b.error("Interrupted during refresh");
            return new ac() { // from class: iqzone.bu.7
            };
        }
    }

    private ad a(final Map<String, String> parsedParams) {
        Activity myActivity;
        long timeout;
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.bu.8
            @Override // iqzone.mw, iqzone.my
            public synchronized void a(ad refreshedAd) {
                try {
                    super.a(refreshedAd);
                    notifyAll();
                } catch (Throwable th) {
                    notifyAll();
                    throw th;
                }
            }
        };
        parsedParams.get("INMOBI_ACCOUNT_ID");
        final String PLACEMENT_ID = parsedParams.get("INMOBI_PLACEMENT_ID");
        mw<ao> adLoadingProvider = new mw<>();
        mw<Boolean> interrupted = new mw<>();
        interrupted.a(false);
        synchronized (j) {
            myActivity = d;
        }
        if (myActivity == null) {
            b.info("activity null returning no ad");
            return new ac() { // from class: iqzone.bu.9
            };
        }
        final InMobiNative.NativeAdListener nativeAdListener = new InMobiNative.NativeAdListener() { // from class: iqzone.bu.10
            public static String safedk_InMobiAdRequestStatus_getMessage_0772981a48e8823f9661134c56627bcb(InMobiAdRequestStatus p0) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiAdRequestStatus;->getMessage()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus;->getMessage()Ljava/lang/String;");
                String message = p0.getMessage();
                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus;->getMessage()Ljava/lang/String;");
                return message;
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onAdLoadSucceeded(InMobiNative inMobiNative) {
                bu.b.debug("Succeeded to load inmobi native");
                RelativeLayout parent = new RelativeLayout(bu.this.g);
                parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.bu.10.1
                    @Override // iqzone.kw
                    public Void a(fi value) {
                        return null;
                    }
                };
                long loadedTime = System.currentTimeMillis();
                InMobiRefreshedNativeAd loadedRefreshableAd = new InMobiRefreshedNativeAd(loadedTime, onStart, new ai(bu.this.h, parent), parsedParams, new go() { // from class: iqzone.bu.10.2
                    @Override // iqzone.go
                    public void a() {
                    }

                    @Override // iqzone.go
                    public void b() {
                    }
                }, inMobiNative);
                pushProvider.a(loadedRefreshableAd);
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onAdLoadFailed(InMobiNative inMobiNative, InMobiAdRequestStatus inMobiAdRequestStatus) {
                bu.b.debug("failed to load inmobi native " + safedk_InMobiAdRequestStatus_getMessage_0772981a48e8823f9661134c56627bcb(inMobiAdRequestStatus));
                pushProvider.a(new ac() { // from class: iqzone.bu.10.3
                });
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onAdFullScreenDismissed(InMobiNative inMobiNative) {
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onAdFullScreenWillDisplay(InMobiNative inMobiNative) {
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onAdFullScreenDisplayed(InMobiNative inMobiNative) {
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onUserWillLeaveApplication(InMobiNative inMobiNative) {
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onAdImpressed(@NonNull InMobiNative inMobiNative) {
                bu.b.debug("inmobi native ad impression");
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onAdClicked(@NonNull InMobiNative inMobiNative) {
                bu.b.debug("inmobi native ad clicked");
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onMediaPlaybackComplete(@NonNull InMobiNative inMobiNative) {
                bu.b.debug("inmobi native media playback complete");
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onAdStatusChanged(@NonNull InMobiNative inMobiNative) {
                bu.b.debug("inmobi native ad status changed");
            }

            @Override // com.inmobi.ads.InMobiNative.NativeAdListener
            public void onUserSkippedMedia(@NonNull InMobiNative inMobiNative) {
            }
        };
        d.runOnUiThread(new Runnable() { // from class: iqzone.bu.11
            public static InMobiNative safedk_InMobiNative_init_05266d0a16a977b862456520161430c2(Context p0, long p1, InMobiNative.NativeAdListener p2) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;-><init>(Landroid/content/Context;JLcom/inmobi/ads/InMobiNative$NativeAdListener;)V");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;-><init>(Landroid/content/Context;JLcom/inmobi/ads/InMobiNative$NativeAdListener;)V");
                InMobiNative inMobiNative = new InMobiNative(p0, p1, p2);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;-><init>(Landroid/content/Context;JLcom/inmobi/ads/InMobiNative$NativeAdListener;)V");
                return inMobiNative;
            }

            public static void safedk_InMobiNative_load_38254db36cbf08f28fdab70d6fb4f124(InMobiNative p0) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiNative;->load()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiNative;->load()V");
                    p0.load();
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiNative;->load()V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                InMobiNative nativeAd = safedk_InMobiNative_init_05266d0a16a977b862456520161430c2(bu.d, Long.parseLong(PLACEMENT_ID), nativeAdListener);
                safedk_InMobiNative_load_38254db36cbf08f28fdab70d6fb4f124(nativeAd);
            }
        });
        if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
            timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
        } else {
            timeout = 3500;
        }
        nf timeoutWatch = new nf();
        timeoutWatch.a();
        synchronized (pushProvider) {
            while (pushProvider.b() == null) {
                boolean interrupt = false;
                try {
                    pushProvider.wait(20L);
                } catch (InterruptedException e2) {
                    interrupt = true;
                }
                if (timeout < timeoutWatch.c()) {
                    b.info("TIMEOUT EXPIRED");
                    interrupt = true;
                }
                if (interrupt) {
                    interrupted.a(true);
                    ao adLoading = adLoadingProvider.b();
                    if (adLoading != null) {
                        adLoading.a();
                    }
                    b.error("Interrupted during refresh");
                    return new ac() { // from class: iqzone.bu.13
                    };
                }
            }
            ad loadedAd = pushProvider.b();
            b.debug("returning ad unit " + loadedAd);
            return pushProvider.b();
        }
    }

    private ad b(final int width, final int height, final Map<String, String> parsedParams) {
        long timeout;
        boolean interrupt;
        b.info("static banner type");
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.bu.14
            @Override // iqzone.mw, iqzone.my
            public synchronized void a(ad refreshedAd) {
                try {
                    super.a(refreshedAd);
                    notifyAll();
                } catch (Throwable th) {
                    notifyAll();
                    throw th;
                }
            }
        };
        mw<ao> adLoadingProvider = new mw<>();
        mw<Boolean> interrupted = new mw<>();
        interrupted.a(false);
        if (d == null) {
            b.info("activity null returning no ad");
            return new ac() { // from class: iqzone.bu.15
            };
        }
        af handler = new af(Looper.getMainLooper());
        parsedParams.get("INMOBI_ACCOUNT_ID");
        final String PLACEMENT_ID = parsedParams.get("INMOBI_PLACEMENT_ID");
        handler.post(new Runnable() { // from class: iqzone.bu.16
            public static void safedk_InMobiBanner_load_599ea5787007b1f222cf2df2c97af757(InMobiBanner p0) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->load()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiBanner;->load()V");
                    p0.load();
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->load()V");
                }
            }

            public static void safedk_InMobiBanner_setBannerSize_c7955b6536121f30fc3e2410f035c2e1(InMobiBanner p0, int p1, int p2) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->setBannerSize(II)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiBanner;->setBannerSize(II)V");
                    p0.setBannerSize(p1, p2);
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->setBannerSize(II)V");
                }
            }

            public static void safedk_InMobiBanner_setEnableAutoRefresh_904605de2a59817b8f1b63b36588ff6f(InMobiBanner p0, boolean p1) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->setEnableAutoRefresh(Z)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiBanner;->setEnableAutoRefresh(Z)V");
                    p0.setEnableAutoRefresh(p1);
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->setEnableAutoRefresh(Z)V");
                }
            }

            public static void safedk_InMobiBanner_setExtras_3d6daf640642351e0bc582c63f520e28(InMobiBanner p0, Map p1) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->setExtras(Ljava/util/Map;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiBanner;->setExtras(Ljava/util/Map;)V");
                    p0.setExtras(p1);
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->setExtras(Ljava/util/Map;)V");
                }
            }

            public static void safedk_InMobiBanner_setListener_16d0dfca2c3f652c4fa5f1c955a21831(InMobiBanner p0, InMobiBanner.BannerAdListener p1) {
                com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->setListener(Lcom/inmobi/ads/InMobiBanner$BannerAdListener;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiBanner;->setListener(Lcom/inmobi/ads/InMobiBanner$BannerAdListener;)V");
                    p0.setListener(p1);
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->setListener(Lcom/inmobi/ads/InMobiBanner$BannerAdListener;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                final InMobiBanner bannerAd = new InMobiBanner(bu.d, Long.parseLong(PLACEMENT_ID));
                Map<String, String> map = new HashMap<>();
                map.put("tp", "c_iqzone");
                map.put("tp-ver", String.valueOf(CoreValues.getCV()));
                safedk_InMobiBanner_setExtras_3d6daf640642351e0bc582c63f520e28(bannerAd, map);
                safedk_InMobiBanner_setListener_16d0dfca2c3f652c4fa5f1c955a21831(bannerAd, new InMobiBanner.BannerAdListener() { // from class: iqzone.bu.16.1
                    public static String safedk_InMobiAdRequestStatus_getMessage_0772981a48e8823f9661134c56627bcb(InMobiAdRequestStatus p0) {
                        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiAdRequestStatus;->getMessage()Ljava/lang/String;");
                        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus;->getMessage()Ljava/lang/String;");
                        String message = p0.getMessage();
                        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus;->getMessage()Ljava/lang/String;");
                        return message;
                    }

                    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
                    public void onAdLoadSucceeded(InMobiBanner inMobiBanner) {
                        bu.b.info("loaded success");
                        if (inMobiBanner != null) {
                            bu.b.debug("created not null");
                            kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.bu.16.1.1
                                @Override // iqzone.kw
                                public Void a(fi value) {
                                    bu.b.debug("onStart");
                                    return null;
                                }
                            };
                            long loadedTime = System.currentTimeMillis();
                            bw loadedRefreshableAd = new bw(loadedTime, onStart, new ai(bu.this.h, bannerAd), parsedParams, new go() { // from class: iqzone.bu.16.1.2
                                @Override // iqzone.go
                                public void a() {
                                }

                                @Override // iqzone.go
                                public void b() {
                                }
                            });
                            pushProvider.a(loadedRefreshableAd);
                            return;
                        }
                        bu.b.info("ad null returning no ad");
                        pushProvider.a(new ac() { // from class: iqzone.bu.16.1.3
                        });
                    }

                    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
                    public void onAdLoadFailed(InMobiBanner inMobiBanner, InMobiAdRequestStatus inMobiAdRequestStatus) {
                        bu.b.info("onAdLoadFailed " + safedk_InMobiAdRequestStatus_getMessage_0772981a48e8823f9661134c56627bcb(inMobiAdRequestStatus));
                        pushProvider.a(new ac() { // from class: iqzone.bu.16.1.4
                        });
                    }

                    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
                    public void onAdDisplayed(InMobiBanner inMobiBanner) {
                        bu.b.info("onAdDisplayed ");
                    }

                    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
                    public void onAdDismissed(InMobiBanner inMobiBanner) {
                        bu.b.info("onAdDisplayed ");
                    }

                    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
                    public void onAdInteraction(InMobiBanner inMobiBanner, Map<Object, Object> map2) {
                        bu.b.info("onAdDisplayed ");
                    }

                    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
                    public void onUserLeftApplication(InMobiBanner inMobiBanner) {
                        bu.b.info("onAdDisplayed ");
                    }

                    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
                    public void onAdRewardActionCompleted(InMobiBanner inMobiBanner, Map<Object, Object> map2) {
                        bu.b.info("onAdDisplayed ");
                    }
                });
                safedk_InMobiBanner_setEnableAutoRefresh_904605de2a59817b8f1b63b36588ff6f(bannerAd, false);
                safedk_InMobiBanner_setBannerSize_c7955b6536121f30fc3e2410f035c2e1(bannerAd, width, height);
                safedk_InMobiBanner_load_599ea5787007b1f222cf2df2c97af757(bannerAd);
            }
        });
        if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
            timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
        } else {
            timeout = 3500;
        }
        nf timeoutWatch = new nf();
        timeoutWatch.a();
        synchronized (pushProvider) {
            do {
                if (pushProvider.b() == null) {
                    interrupt = false;
                    try {
                        pushProvider.wait(20L);
                    } catch (InterruptedException e2) {
                        interrupt = true;
                    }
                    if (timeout < timeoutWatch.c()) {
                        b.info("TIMEOUT EXPIRED");
                        interrupt = true;
                    }
                } else {
                    ad loadedAd = pushProvider.b();
                    b.debug("returning ad unit " + loadedAd);
                    return pushProvider.b();
                }
            } while (!interrupt);
            interrupted.a(true);
            ao adLoading = adLoadingProvider.b();
            if (adLoading != null) {
                adLoading.a();
            }
            b.error("Interrupted during refresh");
            return new ac() { // from class: iqzone.bu.17
            };
        }
    }

    public static void a(boolean consentAvailable, boolean gdprApplies) {
        e = consentAvailable;
        f = gdprApplies;
        try {
            JSONObject consentObject = new JSONObject();
            consentObject.put(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE, consentAvailable);
            consentObject.put("gdpr", gdprApplies ? "1" : "0");
            safedk_InMobiSdk_updateGDPRConsent_edb9801a993627f199785d045c701b6c(consentObject);
        } catch (JSONException json) {
            b.debug("JSON ERROR", (Throwable) json);
        }
    }
}
