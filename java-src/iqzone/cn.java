package iqzone;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.AdDimension;
import com.smaato.soma.AdDownloaderInterface;
import com.smaato.soma.AdListenerInterface;
import com.smaato.soma.AdSettings;
import com.smaato.soma.BannerStateListener;
import com.smaato.soma.BannerView;
import com.smaato.soma.BaseView;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.SOMA;
import com.smaato.soma.bannerutilities.constant.BannerStatus;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.nativead.NativeAd;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SmaatoRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class cn implements aa {
    public static Set<WeakReference<cs>> a;
    private static final Logger b = null;
    private static Activity c;
    private static boolean d;
    private static boolean e;
    private static final Object i = null;
    private final Context f;
    private final fj g;
    private final x h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cn;-><clinit>()V");
            safedk_cn_clinit_d9dc256dc0ac2e09c7f96cafcb2d4be1();
            startTimeStats.stopMeasure("Liqzone/cn;-><clinit>()V");
        }
    }

    public static UserSettings safedk_UserSettings_init_2d075192e87d9254b5df69cba4de35f6() {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;-><init>()V");
        UserSettings userSettings = new UserSettings();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;-><init>()V");
        return userSettings;
    }

    public static void safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(UserSettings p0, UserSettings.Gender p1) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
            p0.setUserGender(p1);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
        }
    }

    public static UserSettings.Gender safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75() {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        UserSettings.Gender gender = UserSettings.Gender.FEMALE;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        return gender;
    }

    public static UserSettings.Gender safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482() {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        UserSettings.Gender gender = UserSettings.Gender.MALE;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        return gender;
    }

    static void safedk_cn_clinit_d9dc256dc0ac2e09c7f96cafcb2d4be1() {
        b = LoggerFactory.getLogger(cn.class);
        a = new HashSet();
        i = new Object();
    }

    public cn(Context context, fj iQzoneContext, x controlObject) {
        this.h = controlObject;
        this.f = context;
        this.g = iQzoneContext;
    }

    public static synchronized void a(Activity activity) {
        synchronized (i) {
            try {
                c = activity;
                synchronized (a) {
                    Set<WeakReference<cs>> toRemove = new HashSet<>();
                    for (WeakReference<cs> weakSession : a) {
                        cs sessionizer = weakSession.get();
                        if (sessionizer == null) {
                            toRemove.add(weakSession);
                        } else if (activity != null && sessionizer != null) {
                            sessionizer.b(activity);
                        } else {
                            b.debug("YuMe activity null");
                            if (sessionizer != null) {
                                sessionizer.f();
                            }
                        }
                    }
                    a.removeAll(toRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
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
            b.debug("smaato refresh");
            fq terminationType = this.h.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            String PUBLISHER_ID = parsedParams.get("SMAATO_PUBLISHER");
            String AD_SPACE_ID = parsedParams.get("SMAATO_ADSPACE");
            if (AD_SPACE_ID == null || PUBLISHER_ID == null) {
                b.debug("no ZONE_ID or APP_ID " + PUBLISHER_ID + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + AD_SPACE_ID);
                return new ac() { // from class: iqzone.cn.1
                };
            }
            boolean nativeMode = false;
            String nativeModeString = parsedParams.get("NATIVE_MODE");
            if (nativeModeString != null) {
                nativeMode = Boolean.parseBoolean(nativeModeString);
            }
            synchronized (i) {
                myActivity = c;
            }
            if (myActivity == null) {
                b.debug("activity null 1");
                return new ac() { // from class: iqzone.cn.12
                };
            }
            if (parsedParams.containsKey("SMAATO_SLEEP_TIME")) {
                String sleepParam = parsedParams.get("SMAATO_SLEEP_TIME");
                if (sleepParam.equalsIgnoreCase("skip")) {
                    return new ac() { // from class: iqzone.cn.13
                    };
                }
                sleepTime = Long.parseLong(sleepParam);
            } else {
                sleepTime = 500;
            }
            Thread.sleep(sleepTime);
            b.debug("ZONE_ID APP_ID " + AD_SPACE_ID + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + PUBLISHER_ID);
            switch (AnonymousClass11.a[adSpec.ordinal()]) {
                case 1:
                case 2:
                    if (nativeMode) {
                        return b(parsedParams);
                    }
                    b.debug("smaato interstitial load ");
                    final cs sessionizer = new cs(this.f, AD_SPACE_ID, PUBLISHER_ID, adSpec == v.a, parsedParams);
                    synchronized (a) {
                        a.add(new WeakReference<>(sessionizer));
                        break;
                    }
                    sessionizer.e();
                    sessionizer.b(myActivity);
                    sessionizer.d();
                    nf watch = new nf();
                    watch.a();
                    while (!sessionizer.a()) {
                        if (sessionizer.g()) {
                            FrameLayout frameLayout = new FrameLayout(this.f);
                            kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.cn.15
                                @Override // iqzone.kw
                                public Void a(fi adLaunchType) {
                                    cn.b.debug("starting " + adLaunchType);
                                    return null;
                                }
                            };
                            return new co(System.currentTimeMillis(), onStart, new ai(this.g, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.cn.16
                                @Override // iqzone.go
                                public void a() {
                                }

                                @Override // iqzone.go
                                public void b() {
                                    sessionizer.b();
                                }
                            }, new kw<Void, Activity>() { // from class: iqzone.cn.17
                                @Override // iqzone.kw
                                public Void a(Activity activity) {
                                    cn.b.debug("Showing ad " + sessionizer);
                                    if (sessionizer != null && sessionizer.g()) {
                                        cn.b.debug("Showing ad2 " + sessionizer);
                                        sessionizer.a(activity);
                                        return null;
                                    }
                                    return null;
                                }
                            }, sessionizer.c());
                        }
                        try {
                            Thread.sleep(100L);
                            if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
                                timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
                            } else {
                                timeout = 3500;
                            }
                            if (watch.c() > timeout) {
                                return new ac() { // from class: iqzone.cn.19
                                };
                            }
                        } catch (InterruptedException e2) {
                            return new ac() { // from class: iqzone.cn.18
                            };
                        }
                    }
                    return new ac() { // from class: iqzone.cn.14
                    };
                case 3:
                case 4:
                    return a(parsedParams, adSpec);
                default:
                    break;
            }
        } catch (Throwable t) {
            b.error(HttpFunctions.ERROR_PREFIX, t);
        }
        return new ac() { // from class: iqzone.cn.2
        };
    }

    /* JADX INFO: renamed from: iqzone.cn$11, reason: invalid class name */
    /* JADX INFO: compiled from: SmaatoRefreshable.java */
    static /* synthetic */ class AnonymousClass11 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cn$11;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/cn$11;-><clinit>()V");
                safedk_cn$11_clinit_b8e072f874e28965c19669578033aafd();
                startTimeStats.stopMeasure("Liqzone/cn$11;-><clinit>()V");
            }
        }

        static void safedk_cn$11_clinit_b8e072f874e28965c19669578033aafd() {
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

    private ad a(final Map<String, String> parsedParams, final v adSpec) {
        long timeout;
        boolean interrupt;
        final String PUBLISHER_ID = parsedParams.get("SMAATO_PUBLISHER");
        final String AD_SPACE_ID = parsedParams.get("SMAATO_ADSPACE");
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.cn.3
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
        if (c == null) {
            b.info("activity null returning no ad");
            return new ac() { // from class: iqzone.cn.4
            };
        }
        a(parsedParams);
        this.g.a().a(new Runnable() { // from class: iqzone.cn.5
            public static void safedk_AdSettings_setAdDimension_a7f5aa9685f74e44d2987ffb09068ede(AdSettings p0, AdDimension p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setAdDimension(Lcom/smaato/soma/AdDimension;)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setAdDimension(Lcom/smaato/soma/AdDimension;)V");
                    p0.setAdDimension(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setAdDimension(Lcom/smaato/soma/AdDimension;)V");
                }
            }

            public static void safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(AdSettings p0, long p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                    p0.setAdspaceId(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                }
            }

            public static void safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(AdSettings p0, long p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                    p0.setPublisherId(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                }
            }

            public static void safedk_BannerView_addAdListener_2945bb655504e13a33a1dc304c9a1e1a(BannerView p0, AdListenerInterface p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->addAdListener(Lcom/smaato/soma/AdListenerInterface;)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->addAdListener(Lcom/smaato/soma/AdListenerInterface;)V");
                    p0.addAdListener(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->addAdListener(Lcom/smaato/soma/AdListenerInterface;)V");
                }
            }

            public static void safedk_BannerView_asyncLoadNewBanner_d435af42de8bd695c6a18e95ac69b947(BannerView p0) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->asyncLoadNewBanner()V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->asyncLoadNewBanner()V");
                    p0.asyncLoadNewBanner();
                    startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->asyncLoadNewBanner()V");
                }
            }

            public static AdSettings safedk_BannerView_getAdSettings_75a99c23a1be35b1c502ba044527f219(BannerView p0) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                if (!DexBridge.isSDKEnabled("com.smaato")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                AdSettings adSettings = p0.getAdSettings();
                startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                return adSettings;
            }

            public static UserSettings safedk_BannerView_getUserSettings_1fd56b2e0bf0deea636ec4eb5e286e06(BannerView p0) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
                if (!DexBridge.isSDKEnabled("com.smaato")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
                UserSettings userSettings = p0.getUserSettings();
                startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->getUserSettings()Lcom/smaato/soma/internal/requests/settings/UserSettings;");
                return userSettings;
            }

            public static void safedk_BannerView_setAutoReloadEnabled_57a9f8e3adc5e7f20516ff7f1dd99fa5(BannerView p0, boolean p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->setAutoReloadEnabled(Z)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->setAutoReloadEnabled(Z)V");
                    p0.setAutoReloadEnabled(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->setAutoReloadEnabled(Z)V");
                }
            }

            public static void safedk_BannerView_setBannerStateListener_061024ac4f5aeacae1b75a60ea675984(BannerView p0, BannerStateListener p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->setBannerStateListener(Lcom/smaato/soma/BannerStateListener;)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->setBannerStateListener(Lcom/smaato/soma/BannerStateListener;)V");
                    p0.setBannerStateListener(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->setBannerStateListener(Lcom/smaato/soma/BannerStateListener;)V");
                }
            }

            public static void safedk_BannerView_setLocationUpdateEnabled_750a566624c201742c8f30f24c3c69b8(BannerView p0, boolean p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->setLocationUpdateEnabled(Z)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->setLocationUpdateEnabled(Z)V");
                    p0.setLocationUpdateEnabled(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->setLocationUpdateEnabled(Z)V");
                }
            }

            public static void safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(UserSettings p0, UserSettings.Gender p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
                    p0.setUserGender(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
                }
            }

            public static AdDimension safedk_getSField_AdDimension_MEDIUMRECTANGLE_d473f7c24bf07f44c27f36550a50f6ef() {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/AdDimension;->MEDIUMRECTANGLE:Lcom/smaato/soma/AdDimension;");
                if (!DexBridge.isSDKEnabled("com.smaato")) {
                    return (AdDimension) DexBridge.generateEmptyObject("Lcom/smaato/soma/AdDimension;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdDimension;->MEDIUMRECTANGLE:Lcom/smaato/soma/AdDimension;");
                AdDimension adDimension = AdDimension.MEDIUMRECTANGLE;
                startTimeStats.stopMeasure("Lcom/smaato/soma/AdDimension;->MEDIUMRECTANGLE:Lcom/smaato/soma/AdDimension;");
                return adDimension;
            }

            public static UserSettings.Gender safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75() {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                if (!DexBridge.isSDKEnabled("com.smaato")) {
                    return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                UserSettings.Gender gender = UserSettings.Gender.FEMALE;
                startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                return gender;
            }

            public static UserSettings.Gender safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482() {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                if (!DexBridge.isSDKEnabled("com.smaato")) {
                    return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                UserSettings.Gender gender = UserSettings.Gender.MALE;
                startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
                return gender;
            }

            @Override // java.lang.Runnable
            public void run() {
                cn.b.debug("doing request");
                final BannerView mBanner = new BannerView(cn.this.f);
                safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(safedk_BannerView_getAdSettings_75a99c23a1be35b1c502ba044527f219(mBanner), Integer.parseInt(PUBLISHER_ID));
                safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(safedk_BannerView_getAdSettings_75a99c23a1be35b1c502ba044527f219(mBanner), Integer.parseInt(AD_SPACE_ID));
                safedk_BannerView_setLocationUpdateEnabled_750a566624c201742c8f30f24c3c69b8(mBanner, true);
                if (adSpec == v.c) {
                    safedk_AdSettings_setAdDimension_a7f5aa9685f74e44d2987ffb09068ede(safedk_BannerView_getAdSettings_75a99c23a1be35b1c502ba044527f219(mBanner), safedk_getSField_AdDimension_MEDIUMRECTANGLE_d473f7c24bf07f44c27f36550a50f6ef());
                }
                safedk_BannerView_setAutoReloadEnabled_57a9f8e3adc5e7f20516ff7f1dd99fa5(mBanner, false);
                if (parsedParams.containsKey("USER_DATA_GENDER")) {
                    if (((String) parsedParams.get("USER_DATA_GENDER")).equalsIgnoreCase("m")) {
                        safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(safedk_BannerView_getUserSettings_1fd56b2e0bf0deea636ec4eb5e286e06(mBanner), safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482());
                    } else if (((String) parsedParams.get("USER_DATA_GENDER")).equalsIgnoreCase("f")) {
                        safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(safedk_BannerView_getUserSettings_1fd56b2e0bf0deea636ec4eb5e286e06(mBanner), safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75());
                    }
                }
                safedk_BannerView_setBannerStateListener_061024ac4f5aeacae1b75a60ea675984(mBanner, new BannerStateListener() { // from class: iqzone.cn.5.1
                    @Override // com.smaato.soma.BannerStateListener
                    public void onWillOpenLandingPage(BaseView baseView) {
                        cn.b.debug("onWillOpenLandingPage");
                    }

                    @Override // com.smaato.soma.BannerStateListener
                    public void onWillCloseLandingPage(BaseView baseView) {
                        cn.b.debug("onWillCloseLandingPage");
                    }
                });
                safedk_BannerView_addAdListener_2945bb655504e13a33a1dc304c9a1e1a(mBanner, new AdListenerInterface() { // from class: iqzone.cn.5.2
                    public static BannerStatus safedk_ReceivedBannerInterface_getStatus_0b0e2fd3b17276219885cc579cfe69c0(ReceivedBannerInterface p0) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/ReceivedBannerInterface;->getStatus()Lcom/smaato/soma/bannerutilities/constant/BannerStatus;");
                        if (!DexBridge.isSDKEnabled("com.smaato")) {
                            return (BannerStatus) DexBridge.generateEmptyObject("Lcom/smaato/soma/bannerutilities/constant/BannerStatus;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ReceivedBannerInterface;->getStatus()Lcom/smaato/soma/bannerutilities/constant/BannerStatus;");
                        BannerStatus status = p0.getStatus();
                        startTimeStats.stopMeasure("Lcom/smaato/soma/ReceivedBannerInterface;->getStatus()Lcom/smaato/soma/bannerutilities/constant/BannerStatus;");
                        return status;
                    }

                    public static BannerStatus safedk_getSField_BannerStatus_ERROR_1eba99301b7013a0013d5c31bfc7f3ad() {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/bannerutilities/constant/BannerStatus;->ERROR:Lcom/smaato/soma/bannerutilities/constant/BannerStatus;");
                        if (!DexBridge.isSDKEnabled("com.smaato")) {
                            return (BannerStatus) DexBridge.generateEmptyObject("Lcom/smaato/soma/bannerutilities/constant/BannerStatus;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/bannerutilities/constant/BannerStatus;->ERROR:Lcom/smaato/soma/bannerutilities/constant/BannerStatus;");
                        BannerStatus bannerStatus = BannerStatus.ERROR;
                        startTimeStats.stopMeasure("Lcom/smaato/soma/bannerutilities/constant/BannerStatus;->ERROR:Lcom/smaato/soma/bannerutilities/constant/BannerStatus;");
                        return bannerStatus;
                    }

                    @Override // com.smaato.soma.AdListenerInterface
                    public void onReceiveAd(AdDownloaderInterface adDownloader, ReceivedBannerInterface banner) {
                        if (safedk_ReceivedBannerInterface_getStatus_0b0e2fd3b17276219885cc579cfe69c0(banner) == safedk_getSField_BannerStatus_ERROR_1eba99301b7013a0013d5c31bfc7f3ad()) {
                            pushProvider.a(new ac() { // from class: iqzone.cn.5.2.1
                            });
                            return;
                        }
                        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.cn.5.2.2
                            @Override // iqzone.kw
                            public Void a(fi value) {
                                cn.b.debug("onStart");
                                return null;
                            }
                        };
                        long loadedTime = System.currentTimeMillis();
                        cp loadedRefreshableAd = new cp(loadedTime, onStart, new ai(cn.this.g, mBanner), parsedParams, new go() { // from class: iqzone.cn.5.2.3
                            public static void safedk_BannerView_destroy_be5b2bb2c86843a811b2be60b13e9547(BannerView p0) {
                                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/BannerView;->destroy()V");
                                if (DexBridge.isSDKEnabled("com.smaato")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/BannerView;->destroy()V");
                                    p0.destroy();
                                    startTimeStats.stopMeasure("Lcom/smaato/soma/BannerView;->destroy()V");
                                }
                            }

                            @Override // iqzone.go
                            public void a() {
                            }

                            @Override // iqzone.go
                            public void b() {
                                safedk_BannerView_destroy_be5b2bb2c86843a811b2be60b13e9547(mBanner);
                            }
                        });
                        pushProvider.a(loadedRefreshableAd);
                    }
                });
                safedk_BannerView_asyncLoadNewBanner_d435af42de8bd695c6a18e95ac69b947(mBanner);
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
            return new ac() { // from class: iqzone.cn.6
            };
        }
    }

    private ad b(final Map<String, String> parsedParams) {
        final Activity myActivity;
        long timeout;
        if (!cr.a) {
            UserSettings settings = safedk_UserSettings_init_2d075192e87d9254b5df69cba4de35f6();
            if (parsedParams.containsKey("USER_DATA_GENDER")) {
                if (parsedParams.get("USER_DATA_GENDER").equalsIgnoreCase("m")) {
                    safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(settings, safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482());
                } else if (parsedParams.get("USER_DATA_GENDER").equalsIgnoreCase("f")) {
                    safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(settings, safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75());
                }
            }
            try {
                Method method = SOMA.class.getMethod(com.my.target.m.at, Application.class, UserSettings.class);
                method.invoke(null, c.getApplication(), settings);
            } catch (Exception e2) {
                b.error("ERROR", (Throwable) e2);
                try {
                    Method method2 = SOMA.class.getMethod(com.my.target.m.at, Application.class);
                    method2.invoke(null, c.getApplication());
                } catch (Exception e3) {
                    b.error("ERROR", (Throwable) e2);
                }
            }
            cr.a = true;
        }
        final mw<ad> pushProvider = new mw<ad>() { // from class: iqzone.cn.7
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
        final String PUBLISHER_ID = parsedParams.get("SMAATO_PUBLISHER");
        final String AD_SPACE_ID = parsedParams.get("SMAATO_ADSPACE");
        mw<ao> adLoadingProvider = new mw<>();
        mw<Boolean> interrupted = new mw<>();
        interrupted.a(false);
        synchronized (i) {
            myActivity = c;
        }
        if (myActivity == null) {
            b.info("activity null returning no ad");
            return new ac() { // from class: iqzone.cn.8
            };
        }
        Handler handler = new af(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: iqzone.cn.9
            public static void safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(AdSettings p0, long p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                    p0.setAdspaceId(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setAdspaceId(J)V");
                }
            }

            public static void safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(AdSettings p0, long p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                    p0.setPublisherId(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/AdSettings;->setPublisherId(J)V");
                }
            }

            public static void safedk_NativeAd_asyncLoadNativeType_e076a4aa2c53725a9095422b403ba289(NativeAd p0, NativeAd.NativeType p1, NativeAd.NativeAdTypeListener p2) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->asyncLoadNativeType(Lcom/smaato/soma/nativead/NativeAd$NativeType;Lcom/smaato/soma/nativead/NativeAd$NativeAdTypeListener;)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->asyncLoadNativeType(Lcom/smaato/soma/nativead/NativeAd$NativeType;Lcom/smaato/soma/nativead/NativeAd$NativeAdTypeListener;)V");
                    p0.asyncLoadNativeType(p1, p2);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->asyncLoadNativeType(Lcom/smaato/soma/nativead/NativeAd$NativeType;Lcom/smaato/soma/nativead/NativeAd$NativeAdTypeListener;)V");
                }
            }

            public static void safedk_NativeAd_asyncLoadNewBanner_7470f357c4be66678d7cb7f34e144eda(NativeAd p0) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->asyncLoadNewBanner()V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->asyncLoadNewBanner()V");
                    p0.asyncLoadNewBanner();
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->asyncLoadNewBanner()V");
                }
            }

            public static AdSettings safedk_NativeAd_getAdSettings_26f293c6baf8ba952ca42ce9301e3423(NativeAd p0) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                if (!DexBridge.isSDKEnabled("com.smaato")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                AdSettings adSettings = p0.getAdSettings();
                startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->getAdSettings()Lcom/smaato/soma/AdSettings;");
                return adSettings;
            }

            public static NativeAd safedk_NativeAd_init_ebf85188e7e3bbeb171267ca358a56d5(Context p0) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;-><init>(Landroid/content/Context;)V");
                if (!DexBridge.isSDKEnabled("com.smaato")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;-><init>(Landroid/content/Context;)V");
                NativeAd nativeAd = new NativeAd(p0);
                startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;-><init>(Landroid/content/Context;)V");
                return nativeAd;
            }

            public static void safedk_NativeAd_setHeightWithoutDensity_78949e8592144ba94473cbca4759dc6a(NativeAd p0, int p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->setHeightWithoutDensity(I)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->setHeightWithoutDensity(I)V");
                    p0.setHeightWithoutDensity(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->setHeightWithoutDensity(I)V");
                }
            }

            public static NativeAd safedk_NativeAd_setMainLayout_89bf64830b5f64f1f4a6522b511b09cd(NativeAd p0, RelativeLayout p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->setMainLayout(Landroid/widget/RelativeLayout;)Lcom/smaato/soma/nativead/NativeAd;");
                if (!DexBridge.isSDKEnabled("com.smaato")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->setMainLayout(Landroid/widget/RelativeLayout;)Lcom/smaato/soma/nativead/NativeAd;");
                NativeAd mainLayout = p0.setMainLayout(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->setMainLayout(Landroid/widget/RelativeLayout;)Lcom/smaato/soma/nativead/NativeAd;");
                return mainLayout;
            }

            public static void safedk_NativeAd_setTitleTextSize_a94cfb8b16e7f643de6fa231f1ed6326(NativeAd p0, int p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->setTitleTextSize(I)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->setTitleTextSize(I)V");
                    p0.setTitleTextSize(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->setTitleTextSize(I)V");
                }
            }

            public static void safedk_NativeAd_setWidthWithoutDensity_fc6180841795d03f0e3608af7e7eb20b(NativeAd p0, int p1) {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->setWidthWithoutDensity(I)V");
                if (DexBridge.isSDKEnabled("com.smaato")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->setWidthWithoutDensity(I)V");
                    p0.setWidthWithoutDensity(p1);
                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->setWidthWithoutDensity(I)V");
                }
            }

            public static NativeAd.NativeType safedk_getSField_NativeAd$NativeType_APP_WALL_f9bd8daf61d89e7acf56c3b52ceb9e7b() {
                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/nativead/NativeAd$NativeType;->APP_WALL:Lcom/smaato/soma/nativead/NativeAd$NativeType;");
                if (!DexBridge.isSDKEnabled("com.smaato")) {
                    return (NativeAd.NativeType) DexBridge.generateEmptyObject("Lcom/smaato/soma/nativead/NativeAd$NativeType;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd$NativeType;->APP_WALL:Lcom/smaato/soma/nativead/NativeAd$NativeType;");
                NativeAd.NativeType nativeType = NativeAd.NativeType.APP_WALL;
                startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd$NativeType;->APP_WALL:Lcom/smaato/soma/nativead/NativeAd$NativeType;");
                return nativeType;
            }

            @Override // java.lang.Runnable
            public void run() {
                final NativeAd nativeAd = safedk_NativeAd_init_ebf85188e7e3bbeb171267ca358a56d5(myActivity);
                RelativeLayout nativeRelativeLayout = new RelativeLayout(myActivity);
                safedk_NativeAd_setMainLayout_89bf64830b5f64f1f4a6522b511b09cd(nativeAd, nativeRelativeLayout);
                safedk_AdSettings_setPublisherId_6866814aa81d4b8cfedee420edaf6c80(safedk_NativeAd_getAdSettings_26f293c6baf8ba952ca42ce9301e3423(nativeAd), Integer.parseInt(PUBLISHER_ID));
                safedk_AdSettings_setAdspaceId_ac08eb54806ebbf394a4778b944d371e(safedk_NativeAd_getAdSettings_26f293c6baf8ba952ca42ce9301e3423(nativeAd), Integer.parseInt(AD_SPACE_ID));
                safedk_NativeAd_setTitleTextSize_a94cfb8b16e7f643de6fa231f1ed6326(nativeAd, 15);
                safedk_NativeAd_setWidthWithoutDensity_fc6180841795d03f0e3608af7e7eb20b(nativeAd, 80);
                safedk_NativeAd_setHeightWithoutDensity_78949e8592144ba94473cbca4759dc6a(nativeAd, 80);
                safedk_NativeAd_asyncLoadNativeType_e076a4aa2c53725a9095422b403ba289(nativeAd, safedk_getSField_NativeAd$NativeType_APP_WALL_f9bd8daf61d89e7acf56c3b52ceb9e7b(), new NativeAd.NativeAdTypeListener() { // from class: iqzone.cn.9.1
                    public static TextView safedk_NativeAd_getTitleView_98ab192eea7fad919cb1f0db68a6b975(NativeAd p0) {
                        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->getTitleView()Landroid/widget/TextView;");
                        if (!DexBridge.isSDKEnabled("com.smaato")) {
                            return new TextView(SafeDK.getInstance().getApplicationContext());
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->getTitleView()Landroid/widget/TextView;");
                        TextView titleView = p0.getTitleView();
                        startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->getTitleView()Landroid/widget/TextView;");
                        return titleView;
                    }

                    @Override // com.smaato.soma.nativead.NativeAd.NativeAdTypeListener
                    public void onAdResponse(final ViewGroup createdNativeLayout) {
                        safedk_NativeAd_getTitleView_98ab192eea7fad919cb1f0db68a6b975(nativeAd).setTextColor(-16776961);
                        cn.b.debug("Succeeded to load inmobi native");
                        RelativeLayout parent = new RelativeLayout(cn.this.f);
                        parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                        kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.cn.9.1.1
                            public static void safedk_NativeAd_bindAdResponse_78a663effbb5fbdd8efb5c5c6f157e62(NativeAd p0, ViewGroup p1) {
                                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->bindAdResponse(Landroid/view/ViewGroup;)V");
                                if (DexBridge.isSDKEnabled("com.smaato")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->bindAdResponse(Landroid/view/ViewGroup;)V");
                                    p0.bindAdResponse(p1);
                                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->bindAdResponse(Landroid/view/ViewGroup;)V");
                                }
                            }

                            public static void safedk_NativeAd_registerImpression_40624c71345e1ae9d22c1006d42f072e(NativeAd p0) {
                                com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/nativead/NativeAd;->registerImpression()V");
                                if (DexBridge.isSDKEnabled("com.smaato")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;->registerImpression()V");
                                    p0.registerImpression();
                                    startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;->registerImpression()V");
                                }
                            }

                            @Override // iqzone.kw
                            public Void a(fi value) {
                                safedk_NativeAd_bindAdResponse_78a663effbb5fbdd8efb5c5c6f157e62(nativeAd, createdNativeLayout);
                                safedk_NativeAd_registerImpression_40624c71345e1ae9d22c1006d42f072e(nativeAd);
                                return null;
                            }
                        };
                        long loadedTime = System.currentTimeMillis();
                        cq loadedRefreshableAd = new cq(loadedTime, onStart, new ai(cn.this.g, parent), parsedParams, new go() { // from class: iqzone.cn.9.1.2
                            @Override // iqzone.go
                            public void a() {
                            }

                            @Override // iqzone.go
                            public void b() {
                            }
                        }, nativeAd);
                        pushProvider.a(loadedRefreshableAd);
                    }

                    @Override // com.smaato.soma.nativead.NativeAd.NativeAdTypeListener
                    public void onError(ErrorCode errorCode, String errorMessage) {
                        cn.b.error(errorMessage);
                        pushProvider.a(new ac() { // from class: iqzone.cn.9.1.3
                        });
                    }
                });
                safedk_NativeAd_asyncLoadNewBanner_7470f357c4be66678d7cb7f34e144eda(nativeAd);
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
                } catch (InterruptedException e4) {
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
                    return new ac() { // from class: iqzone.cn.10
                    };
                }
            }
            ad loadedAd = pushProvider.b();
            b.debug("returning ad unit " + loadedAd);
            return pushProvider.b();
        }
    }

    public void a(Map<String, String> params) {
        String gdprConsentKey;
        String gdprKey;
        String trueValue;
        String falseValue;
        if (params.containsKey("GDPR_CONSENT_KEY")) {
            gdprConsentKey = params.get("GDPR_CONSENT_KEY");
        } else {
            gdprConsentKey = "gdpr_consent";
        }
        if (params.containsKey("GDPR_KEY")) {
            gdprKey = params.get("GDPR_KEY");
        } else {
            gdprKey = "gdpr";
        }
        if (params.containsKey("TRUE_VALUE")) {
            trueValue = params.get("TRUE_VALUE");
        } else {
            trueValue = "1";
        }
        if (params.containsKey("FALSE_VALUE")) {
            falseValue = params.get("FALSE_VALUE");
        } else {
            falseValue = "0";
        }
        if (e && cl.b(this.f) == ct.a) {
            cl.a(this.f, ct.c);
            try {
                JSONObject consentObject = new JSONObject();
                consentObject.put(gdprConsentKey, d ? trueValue : falseValue);
                if (!e) {
                    trueValue = falseValue;
                }
                consentObject.put(gdprKey, trueValue);
                consentObject.put("iqzone_set", "true");
                Log.d("SEAN", "consentStringWrite " + consentObject.toString());
                cl.a(this.f, consentObject.toString());
                return;
            } catch (JSONException json) {
                b.debug("JSON ERROR", (Throwable) json);
                return;
            }
        }
        String consentString = cl.a(this.f);
        if (consentString != null && !consentString.trim().isEmpty()) {
            try {
                Log.d("SEAN", "consentString " + consentString);
                JSONObject consentObjectRead = new JSONObject(consentString);
                if (consentObjectRead.has("iqzone_set")) {
                    cl.a(this.f, e ? ct.c : ct.b);
                    JSONObject consentObject2 = new JSONObject();
                    consentObject2.put(gdprConsentKey, d ? trueValue : falseValue);
                    if (!e) {
                        trueValue = falseValue;
                    }
                    consentObject2.put(gdprKey, trueValue);
                    consentObject2.put("iqzone_set", "true");
                    cl.a(this.f, consentObject2.toString());
                }
            } catch (JSONException e2) {
                b.error("ERROR", (Throwable) e2);
            }
        }
    }

    public static void a(boolean consentAvailable, boolean gdprApplies) {
        d = consentAvailable;
        e = gdprApplies;
    }
}
