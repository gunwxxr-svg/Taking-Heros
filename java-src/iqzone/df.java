package iqzone;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.vungle.warren.Vungle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VungleRefreshable.java */
/* JADX INFO: loaded from: classes3.dex */
public class df implements aa {
    public static Set<WeakReference<di>> a;
    private static final Logger b = null;
    private static Activity c;
    private static boolean d;
    private static boolean e;
    private static final Object i = null;
    private final Context f;
    private final fj g;
    private final x h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/df;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/df;-><clinit>()V");
            safedk_df_clinit_b9aa4b9c4004cec50772b6b973f9beae();
            startTimeStats.stopMeasure("Liqzone/df;-><clinit>()V");
        }
    }

    public static boolean safedk_Vungle_isInitialized_11a0c0ec0da9e0c047ac25c7ba501bcf() {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->isInitialized()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/Vungle;->isInitialized()Z");
        boolean zIsInitialized = Vungle.isInitialized();
        startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->isInitialized()Z");
        return zIsInitialized;
    }

    public static void safedk_Vungle_updateConsentStatus_9550257cf1f9aa003919d0e90bb4ce29(Vungle.Consent p0) {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->updateConsentStatus(Lcom/vungle/warren/Vungle$Consent;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/Vungle;->updateConsentStatus(Lcom/vungle/warren/Vungle$Consent;)V");
            Vungle.updateConsentStatus(p0);
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->updateConsentStatus(Lcom/vungle/warren/Vungle$Consent;)V");
        }
    }

    public static Vungle.Consent safedk_getSField_Vungle$Consent_OPTED_IN_bafe1f413da5e16200391e5f2087be8b() {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: SField> Lcom/vungle/warren/Vungle$Consent;->OPTED_IN:Lcom/vungle/warren/Vungle$Consent;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            return (Vungle.Consent) DexBridge.generateEmptyObject("Lcom/vungle/warren/Vungle$Consent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/Vungle$Consent;->OPTED_IN:Lcom/vungle/warren/Vungle$Consent;");
        Vungle.Consent consent = Vungle.Consent.OPTED_IN;
        startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle$Consent;->OPTED_IN:Lcom/vungle/warren/Vungle$Consent;");
        return consent;
    }

    public static Vungle.Consent safedk_getSField_Vungle$Consent_OPTED_OUT_460da503a951b5011de63f8c2bc4d628() {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: SField> Lcom/vungle/warren/Vungle$Consent;->OPTED_OUT:Lcom/vungle/warren/Vungle$Consent;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            return (Vungle.Consent) DexBridge.generateEmptyObject("Lcom/vungle/warren/Vungle$Consent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/Vungle$Consent;->OPTED_OUT:Lcom/vungle/warren/Vungle$Consent;");
        Vungle.Consent consent = Vungle.Consent.OPTED_OUT;
        startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle$Consent;->OPTED_OUT:Lcom/vungle/warren/Vungle$Consent;");
        return consent;
    }

    static void safedk_df_clinit_b9aa4b9c4004cec50772b6b973f9beae() {
        b = LoggerFactory.getLogger(aq.class);
        a = new HashSet();
        i = new Object();
    }

    public df(Context context, fj iQzoneContext, x controlObject) {
        this.h = controlObject;
        this.f = context;
        this.g = iQzoneContext;
    }

    public static synchronized void a(Activity activity) {
        synchronized (i) {
            try {
                c = activity;
                synchronized (a) {
                    Set<WeakReference<di>> toRemove = new HashSet<>();
                    for (WeakReference<di> weakSession : a) {
                        di sessionizer = weakSession.get();
                        if (sessionizer == null) {
                            toRemove.add(weakSession);
                        } else if (activity != null && sessionizer != null) {
                            sessionizer.a(activity);
                        } else {
                            b.debug("YuMe activity null");
                            if (sessionizer != null) {
                                sessionizer.e();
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
        long timeout;
        try {
            fq terminationType = this.h.a().b();
            Map<String, String> parsedParams = a(terminationType.e());
            b.debug("vungle refreshable starting");
            String APP_ID = parsedParams.get("VUNGLE_APP_ID");
            String PLACEMENT_ID = parsedParams.get("VUNGLE_PLACEMENT_ID");
            if (APP_ID == null) {
                b.debug("no ZONE_ID or APP_ID " + APP_ID);
                return new ac() { // from class: iqzone.df.1
                };
            }
            boolean nativeMode = false;
            String nativeModeString = parsedParams.get("NATIVE_MODE");
            if (nativeModeString != null) {
                nativeMode = Boolean.parseBoolean(nativeModeString);
            }
            b.debug("vungle VUNGLE_APP_ID VUNGLE_PLACEMENT_ID " + APP_ID + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + PLACEMENT_ID);
            di sessionizer = new di(this.f, APP_ID, PLACEMENT_ID, false, parsedParams);
            synchronized (a) {
                a.add(new WeakReference<>(sessionizer));
            }
            sessionizer.d();
            sessionizer.c();
            if (c != null) {
                sessionizer.a(c);
            }
            nf watch = new nf();
            watch.a();
            switch (AnonymousClass3.a[adSpec.ordinal()]) {
                case 1:
                case 2:
                    if (nativeMode) {
                        return new ac() { // from class: iqzone.df.4
                        };
                    }
                    while (!sessionizer.a()) {
                        if (sessionizer.f()) {
                            b.debug("vungle ad loaded triggered");
                            FrameLayout frameLayout = new FrameLayout(this.f);
                            kw<Void, fi> onStart = new kw<Void, fi>() { // from class: iqzone.df.6
                                @Override // iqzone.kw
                                public Void a(fi adLaunchType) {
                                    df.b.debug("starting " + adLaunchType);
                                    return null;
                                }
                            };
                            final dh mySession = sessionizer.b();
                            return new dg(System.currentTimeMillis(), onStart, new ai(this.g, frameLayout), new HashMap(parsedParams), new go() { // from class: iqzone.df.7
                                @Override // iqzone.go
                                public void a() {
                                }

                                @Override // iqzone.go
                                public void b() {
                                }
                            }, new kw<Void, Activity>() { // from class: iqzone.df.8
                                @Override // iqzone.kw
                                public Void a(Activity activity) {
                                    if (mySession != null) {
                                        mySession.b(activity);
                                        return null;
                                    }
                                    return null;
                                }
                            }, mySession);
                        }
                        try {
                            Thread.sleep(100L);
                            if (parsedParams.containsKey("LOAD_TIMEOUT_MS")) {
                                timeout = Long.parseLong(parsedParams.get("LOAD_TIMEOUT_MS"));
                            } else {
                                timeout = 4750;
                            }
                            if (watch.c() > timeout) {
                                b.debug("vungle timeout triggered");
                                return new ac() { // from class: iqzone.df.10
                                };
                            }
                        } catch (InterruptedException e2) {
                            b.debug("vungle interrupted triggered");
                            return new ac() { // from class: iqzone.df.9
                            };
                        }
                    }
                    b.debug("vungle ad failed triggered");
                    return new ac() { // from class: iqzone.df.5
                    };
                default:
                    return new ac() { // from class: iqzone.df.11
                    };
            }
            b.error(HttpFunctions.ERROR_PREFIX, t);
            return new ac() { // from class: iqzone.df.2
            };
        } catch (Throwable t) {
            b.error(HttpFunctions.ERROR_PREFIX, t);
            return new ac() { // from class: iqzone.df.2
            };
        }
    }

    /* JADX INFO: renamed from: iqzone.df$3, reason: invalid class name */
    /* JADX INFO: compiled from: VungleRefreshable.java */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/df$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/df$3;-><clinit>()V");
                safedk_df$3_clinit_ed2152268c3b19ef6814950a41d69e14();
                startTimeStats.stopMeasure("Liqzone/df$3;-><clinit>()V");
            }
        }

        static void safedk_df$3_clinit_ed2152268c3b19ef6814950a41d69e14() {
            a = new int[v.values().length];
            try {
                a[v.g.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[v.a.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public static void a() {
        a(e, d);
    }

    public static void a(boolean consentAvailable, boolean gdprApplies) {
        d = gdprApplies;
        e = consentAvailable;
        if (gdprApplies && safedk_Vungle_isInitialized_11a0c0ec0da9e0c047ac25c7ba501bcf()) {
            if (consentAvailable) {
                safedk_Vungle_updateConsentStatus_9550257cf1f9aa003919d0e90bb4ce29(safedk_getSField_Vungle$Consent_OPTED_IN_bafe1f413da5e16200391e5f2087be8b());
            } else {
                safedk_Vungle_updateConsentStatus_9550257cf1f9aa003919d0e90bb4ce29(safedk_getSField_Vungle$Consent_OPTED_OUT_460da503a951b5011de63f8c2bc4d628());
            }
        }
    }
}
