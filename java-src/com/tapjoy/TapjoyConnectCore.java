package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.safedk.android.internal.partials.TapJoyPackagemanagerBridge;
import com.safedk.android.internal.partials.TapJoyThreadBridge;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.bm;
import com.tapjoy.internal.bs;
import com.tapjoy.internal.ct;
import com.tapjoy.internal.dc;
import com.tapjoy.internal.dx;
import com.tapjoy.internal.ed;
import com.tapjoy.internal.ee;
import com.tapjoy.internal.ek;
import com.tapjoy.internal.er;
import com.tapjoy.internal.ev;
import com.tapjoy.internal.fd;
import com.tapjoy.internal.gb;
import com.tapjoy.internal.ge;
import com.tapjoy.internal.gp;
import com.tapjoy.internal.y;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes3.dex */
public class TapjoyConnectCore {
    private static float A = 0.0f;
    private static int B = 0;
    private static String C = null;
    private static String D = null;
    public static final float DEFAULT_CURRENCY_MULTIPLIER = 1.0f;
    private static String E;
    private static String F;
    private static String G;
    private static String H;
    private static String I;
    private static String J;
    private static String K;
    private static String L;
    private static String M;
    private static String N;
    private static String O;
    private static String P;
    private static float Q;
    private static boolean R;
    private static String S;
    private static String T;
    private static String U;
    private static String V;
    private static String W;
    private static long Z;
    protected static int a;
    private static Integer aA;
    private static Long aB;
    private static Long aC;
    private static Long aD;
    private static String aE;
    private static Integer aF;
    private static Double aG;
    private static Double aH;
    private static Long aI;
    private static Integer aJ;
    private static Integer aK;
    private static Integer aL;
    private static String aM;
    private static String aN;
    private static String aO;
    private static boolean ab;
    private static PackageManager ac;
    private static Hashtable ae;
    private static String af;
    private static Map ag;
    private static String ah;
    private static String ai;
    private static String aj;
    private static String ak;
    private static Integer al;
    private static String am;
    private static String an;
    private static Long ao;
    private static String ap;
    private static Integer aq;
    private static Integer ar;
    private static String as;
    private static String at;
    private static String au;
    private static String av;
    private static String aw;
    private static Set ax;
    private static Integer ay;
    private static Integer az;
    protected static int b;
    protected static String c;
    protected static boolean d;
    protected static String e;
    protected static String f;
    private static Context g;
    private static String h;
    private static TapjoyConnectCore i;
    private static TapjoyURLConnection j;
    private static TJConnectListener k;
    private static TJSetUserIDListener l;
    private static Vector m;
    private static String n;
    private static String o;
    private static String p;
    private static String q;
    private static String r;
    private static String s;
    private static String t;
    private static String u;
    private static String v;
    private static String w;
    private static String x;
    private static String y;
    private static int z;
    private long X = 0;
    private boolean Y = false;
    private boolean aa;
    private TapjoyGpsHelper ad;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TapjoyConnectCore;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TapjoyConnectCore;-><clinit>()V");
            safedk_TapjoyConnectCore_clinit_bcd86e6af5a04df6128522411faf7bdc();
            startTimeStats.stopMeasure("Lcom/tapjoy/TapjoyConnectCore;-><clinit>()V");
        }
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    static void safedk_TapjoyConnectCore_clinit_bcd86e6af5a04df6128522411faf7bdc() {
        g = null;
        h = null;
        i = null;
        j = null;
        k = null;
        l = null;
        m = new Vector(Arrays.asList(TapjoyConstants.dependencyClassNames));
        n = "";
        o = "";
        p = "";
        q = "";
        r = "";
        s = "";
        t = "";
        u = "";
        v = "";
        w = "";
        x = "";
        y = "";
        z = 1;
        A = 1.0f;
        B = 1;
        C = "";
        D = "";
        E = "";
        F = "";
        G = "";
        H = "";
        I = "";
        J = "";
        K = "";
        L = "";
        M = "";
        N = TapjoyConstants.TJC_PLUGIN_NATIVE;
        O = "";
        P = "";
        Q = 1.0f;
        R = false;
        S = "";
        T = "";
        U = "";
        V = "";
        W = null;
        Z = 0L;
        a = 0;
        b = 0;
        c = "";
        e = "";
        f = "";
        ae = TapjoyConnectFlag.CONNECT_FLAG_DEFAULTS;
        af = "";
        ag = new ConcurrentHashMap();
    }

    public static TapjoyConnectCore getInstance() {
        return i;
    }

    public static void requestTapjoyConnect(Context applicationContext, String apiKey) throws TapjoyIntegrationException {
        requestTapjoyConnect(applicationContext, apiKey, null);
    }

    public static void requestTapjoyConnect(Context applicationContext, String apiKey, Hashtable hashtable) throws TapjoyIntegrationException {
        requestTapjoyConnect(applicationContext, apiKey, hashtable, null);
    }

    public static void requestTapjoyConnect(Context applicationContext, String apiKey, Hashtable hashtable, TJConnectListener tapjoyConnectListener) throws TapjoyIntegrationException {
        try {
            er erVar = new er(apiKey);
            if (erVar.a != er.a.SDK_ANDROID) {
                throw new IllegalArgumentException("The given API key was not for Android.");
            }
            h = apiKey;
            v = erVar.b;
            L = erVar.c;
            M = erVar.d;
            if (hashtable != null) {
                ae.putAll(hashtable);
                fd.b().a(hashtable);
            }
            gb.a(applicationContext).j = apiKey;
            k = tapjoyConnectListener;
            i = new TapjoyConnectCore(applicationContext);
        } catch (IllegalArgumentException e2) {
            throw new TapjoyIntegrationException(e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x036d  */
    public TapjoyConnectCore(Context applicationContext) {
        WifiInfo connectionInfo;
        boolean zD;
        this.aa = false;
        g = applicationContext;
        fd.a().a(applicationContext);
        j = new TapjoyURLConnection();
        ac = g.getPackageManager();
        this.ad = new TapjoyGpsHelper(g);
        try {
            if (ae == null) {
                ae = new Hashtable();
            }
            i();
            int identifier = g.getResources().getIdentifier("raw/tapjoy_config", null, g.getPackageName());
            Properties properties = new Properties();
            try {
                properties.load(g.getResources().openRawResource(identifier));
                a(properties);
            } catch (Exception e2) {
            }
            if (ct.c(getConnectFlagValue("unit_test_mode"))) {
                j();
            }
            String string = Settings.Secure.getString(g.getContentResolver(), "android_id");
            n = string;
            if (string != null) {
                n = n.toLowerCase();
            }
            try {
                w = ac.getPackageInfo(g.getPackageName(), 0).versionName;
                t = "android";
                D = "android";
                r = Build.MODEL;
                s = Build.MANUFACTURER;
                u = Build.VERSION.RELEASE;
                x = "11.12.1";
                y = TapjoyConstants.TJC_BRIDGE_VERSION_NUMBER;
                try {
                    if (Build.VERSION.SDK_INT > 3) {
                        TapjoyDisplayMetricsUtil tapjoyDisplayMetricsUtil = new TapjoyDisplayMetricsUtil(g);
                        z = tapjoyDisplayMetricsUtil.getScreenDensityDPI();
                        A = tapjoyDisplayMetricsUtil.getScreenDensityScale();
                        B = tapjoyDisplayMetricsUtil.getScreenLayoutSize();
                    }
                } catch (Exception e3) {
                    TapjoyLog.e("TapjoyConnect", "Error getting screen density/dimensions/layout: " + e3.toString());
                }
                if (e("android.permission.ACCESS_WIFI_STATE")) {
                    try {
                        WifiManager wifiManager = (WifiManager) g.getSystemService("wifi");
                        if (wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                            String macAddress = connectionInfo.getMacAddress();
                            p = macAddress;
                            if (macAddress != null) {
                                p = p.replace(":", "").toLowerCase();
                            }
                        }
                    } catch (Exception e4) {
                        TapjoyLog.e("TapjoyConnect", "Error getting device mac address: " + e4.toString());
                    }
                } else {
                    TapjoyLog.d("TapjoyConnect", "*** ignore macAddress");
                }
                TelephonyManager telephonyManager = (TelephonyManager) g.getSystemService("phone");
                if (telephonyManager != null) {
                    E = telephonyManager.getNetworkOperatorName();
                    F = telephonyManager.getNetworkCountryIso();
                    String networkOperator = telephonyManager.getNetworkOperator();
                    if (networkOperator != null && (networkOperator.length() == 5 || networkOperator.length() == 6)) {
                        G = networkOperator.substring(0, 3);
                        H = networkOperator.substring(3);
                    }
                }
                SharedPreferences sharedPreferences = g.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
                String string2 = sharedPreferences.getString(TapjoyConstants.PREF_INSTALL_ID, "");
                q = string2;
                if (string2 == null || q.length() == 0) {
                    try {
                        q = TapjoyUtil.SHA256(UUID.randomUUID().toString() + System.currentTimeMillis());
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(TapjoyConstants.PREF_INSTALL_ID, q);
                        editorEdit.commit();
                    } catch (Exception e5) {
                        TapjoyLog.e("TapjoyConnect", "Error generating install id: " + e5.toString());
                    }
                }
                if (getConnectFlagValue(TapjoyConnectFlag.STORE_NAME) != null && getConnectFlagValue(TapjoyConnectFlag.STORE_NAME).length() > 0) {
                    K = getConnectFlagValue(TapjoyConnectFlag.STORE_NAME);
                    if (!new ArrayList(Arrays.asList(TapjoyConnectFlag.STORE_ARRAY)).contains(K)) {
                        TapjoyLog.w("TapjoyConnect", "Warning -- undefined STORE_NAME: " + K);
                    }
                }
                try {
                    String str = K;
                    Intent intent = new Intent("android.intent.action.VIEW");
                    if (str.length() <= 0) {
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse("market://details"));
                        if (ac.queryIntentActivities(intent, 0).size() > 0) {
                            zD = true;
                        } else {
                            zD = false;
                        }
                    } else if (str.equals(TapjoyConnectFlag.STORE_GFAN)) {
                        zD = d("com.mappn.gfan");
                    } else if (str.equals(TapjoyConnectFlag.STORE_SKT)) {
                        zD = d("com.skt.skaf.TSCINSTALL");
                    } else {
                        zD = false;
                    }
                    R = zD;
                } catch (Exception e6) {
                    TapjoyLog.e("TapjoyConnect", "Error trying to detect store intent on devicee: " + e6.toString());
                }
                g();
                if (getConnectFlagValue(TapjoyConnectFlag.DISABLE_PERSISTENT_IDS) != null && getConnectFlagValue(TapjoyConnectFlag.DISABLE_PERSISTENT_IDS).length() > 0) {
                    f = getConnectFlagValue(TapjoyConnectFlag.DISABLE_PERSISTENT_IDS);
                }
                if (getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK) != null && getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK).length() > 0) {
                    e = getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK);
                }
                if (getConnectFlagValue(TapjoyConnectFlag.USER_ID) != null && getConnectFlagValue(TapjoyConnectFlag.USER_ID).length() > 0) {
                    TapjoyLog.i("TapjoyConnect", "Setting userID to: " + getConnectFlagValue(TapjoyConnectFlag.USER_ID));
                    setUserID(getConnectFlagValue(TapjoyConnectFlag.USER_ID), null);
                }
                P = TapjoyUtil.getRedirectDomain(getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL));
                if (ae != null) {
                    h();
                }
                callConnect();
                this.aa = true;
            } catch (PackageManager.NameNotFoundException e7) {
                throw new TapjoyException(e7.getMessage());
            }
        } catch (TapjoyIntegrationException e8) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, e8.getMessage()));
            d();
            ev.b.notifyObservers(Boolean.FALSE);
        } catch (TapjoyException e9) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, e9.getMessage()));
            d();
            ev.b.notifyObservers(Boolean.FALSE);
        }
    }

    private static void d() {
        if (!ct.c(M)) {
            gb.a().a(g, h, "11.12.1", TapjoyConfig.TJC_ANALYTICS_SERVICE_URL, M, L);
        }
        if (k != null) {
            k.onConnectFailure();
        }
    }

    public void callConnect() {
        fetchAdvertisingID();
    }

    public void fetchAdvertisingID() {
        TapJoyThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.tapjoy.TapjoyConnectCore.1
            @Override // java.lang.Runnable
            public final void run() {
                TapjoyConnectCore.this.ad.loadAdvertisingId();
                if (TapjoyConnectCore.this.ad.isGooglePlayServicesAvailable() && TapjoyConnectCore.this.ad.isGooglePlayManifestConfigured()) {
                    TapjoyConnectCore.b = TapjoyConnectCore.this.ad.getDeviceGooglePlayServicesVersion();
                    TapjoyConnectCore.a = TapjoyConnectCore.this.ad.getPackagedGooglePlayServicesVersion();
                }
                if (TapjoyConnectCore.this.ad.isAdIdAvailable()) {
                    TapjoyConnectCore.d = TapjoyConnectCore.this.ad.isAdTrackingEnabled();
                    TapjoyConnectCore.c = TapjoyConnectCore.this.ad.getAdvertisingId();
                    gb gbVarA = gb.a();
                    String str = TapjoyConnectCore.c;
                    boolean z2 = !TapjoyConnectCore.d;
                    ge geVar = gbVarA.f;
                    String strA = geVar.c.A.a();
                    geVar.b.q = str;
                    geVar.b.r = Boolean.valueOf(z2);
                    geVar.c.A.a(str);
                    geVar.c.B.a(z2);
                    gp.a(str, z2);
                    if (!ct.c(strA) && !str.equals(strA)) {
                        geVar.c.a(false);
                    }
                }
                if (TapjoyConnectCore.m()) {
                    TapjoyLog.i("TapjoyConnect", "Disabling persistent IDs. Do this only if you are not using Tapjoy to manage currency.");
                }
                TapjoyConnectCore.this.completeConnectCall();
            }
        }));
    }

    public void appPause() {
        this.Y = true;
    }

    public void appResume() {
        if (this.Y) {
            n();
            this.Y = false;
        }
    }

    public static Map getURLParams() {
        Map genericURLParams = getGenericURLParams();
        genericURLParams.putAll(getTimeStampAndVerifierParams());
        return genericURLParams;
    }

    public static Map getGenericURLParams() {
        Map mapE = e();
        TapjoyUtil.safePut(mapE, "app_id", v, true);
        return mapE;
    }

    private static Map e() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_PLUGIN, N, true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_SDK_TYPE, O, true);
        TapjoyUtil.safePut(map3, "app_id", v, true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_LIBRARY_VERSION, x, true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_LIBRARY_REVISION, TapjoyRevision.GIT_REVISION, true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_BRIDGE_VERSION, y, true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_APP_VERSION_NAME, w, true);
        map2.putAll(map3);
        HashMap map4 = new HashMap();
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_NAME, r, true);
        TapjoyUtil.safePut(map4, "platform", D, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, u, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_MANUFACTURER, s, true);
        TapjoyUtil.safePut(map4, "device_type", t, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_SCREEN_LAYOUT_SIZE, new StringBuilder().append(B).toString(), true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_STORE_NAME, K, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_STORE_VIEW, String.valueOf(R), true);
        TapjoyUtil.safePut(map4, "carrier_name", E, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_CARRIER_COUNTRY_CODE, F, true);
        TapjoyUtil.safePut(map4, "mobile_network_code", H, true);
        TapjoyUtil.safePut(map4, "mobile_country_code", G, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, Locale.getDefault().getCountry(), true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_LANGUAGE, Locale.getDefault().getLanguage(), true);
        I = getConnectionType();
        TapjoyUtil.safePut(map4, "connection_type", I, true);
        J = getConnectionSubType();
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_CONNECTION_SUBTYPE, J, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_SCREEN_DENSITY, new StringBuilder().append(z).toString(), true);
        map2.putAll(map4);
        HashMap map5 = new HashMap();
        if (l()) {
            TapjoyUtil.safePut(map5, "advertising_id", c, true);
            TapjoyUtil.safePut(map5, TapjoyConstants.TJC_AD_TRACKING_ENABLED, String.valueOf(d), true);
        }
        if (!m()) {
            TapjoyUtil.safePut(map5, "android_id", n, true);
            TapjoyUtil.safePut(map5, TapjoyConstants.TJC_DEVICE_MAC_ADDRESS, p, true);
        }
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_INSTALL_ID, q, true);
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_USER_ID, C, true);
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_ADVERTISING_ID_CHECK_DISABLED, e, true);
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_PERSISTENT_ID_DISABLED, f, true);
        if (a != 0) {
            TapjoyUtil.safePut(map5, TapjoyConstants.TJC_PACKAGED_GOOGLE_PLAY_SERVICES_VERSION, Integer.toString(a), true);
        }
        if (b != 0) {
            TapjoyUtil.safePut(map5, TapjoyConstants.TJC_DEVICE_GOOGLE_PLAY_SERVICES_VERSION, Integer.toString(b), true);
        }
        if (o == null || o.length() == 0 || System.currentTimeMillis() - Z > TapjoyConstants.SESSION_ID_INACTIVITY_TIME) {
            o = n();
        } else {
            Z = System.currentTimeMillis();
        }
        TapjoyUtil.safePut(map5, "session_id", o, true);
        map2.putAll(map5);
        HashMap map6 = new HashMap();
        TapjoyUtil.safePut(map6, TapjoyConstants.TJC_APP_GROUP_ID, S, true);
        TapjoyUtil.safePut(map6, "store", T, true);
        TapjoyUtil.safePut(map6, TapjoyConstants.TJC_ANALYTICS_API_KEY, U, true);
        TapjoyUtil.safePut(map6, TapjoyConstants.TJC_MANAGED_DEVICE_ID, V, true);
        map2.putAll(map6);
        if (TapjoyCache.getInstance() != null && TapjoyCache.getInstance().getCachedOfferIDs() != null && TapjoyCache.getInstance().getCachedOfferIDs().length() > 0) {
            TapjoyUtil.safePut(map2, TapjoyConstants.TJC_CACHED_OFFERS, TapjoyCache.getInstance().getCachedOfferIDs(), true);
        }
        TapjoyUtil.safePut(map2, TapjoyConstants.TJC_CURRENCY_MULTIPLIER, Float.toString(Q), true);
        map.putAll(map2);
        HashMap map7 = new HashMap();
        g();
        HashMap map8 = new HashMap();
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_ANALYTICS_ID, ah, true);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_PACKAGE_ID, ai, true);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_PACKAGE_SIGN, aj, true);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_DEVICE_DISPLAY_DENSITY, aJ);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_DEVICE_DISPLAY_WIDTH, aK);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_DEVICE_DISPLAY_HEIGHT, aL);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_DEVICE_COUNTRY_SIM, aM, true);
        TapjoyUtil.safePut(map8, "timezone", aN, true);
        map7.putAll(map8);
        HashMap map9 = new HashMap();
        TapjoyUtil.safePut(map9, TapjoyConstants.TJC_PACKAGE_VERSION, ak, true);
        TapjoyUtil.safePut(map9, TapjoyConstants.TJC_PACKAGE_REVISION, al);
        TapjoyUtil.safePut(map9, TapjoyConstants.TJC_PACKAGE_DATA_VERSION, am, true);
        TapjoyUtil.safePut(map9, TapjoyConstants.TJC_INSTALLER, an, true);
        if (ct.c(K)) {
            TapjoyUtil.safePut(map9, TapjoyConstants.TJC_STORE_NAME, aO, true);
        }
        map7.putAll(map9);
        map7.putAll(f());
        map.putAll(map7);
        return map;
    }

    public static Map getTimeStampAndVerifierParams() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strA = a(jCurrentTimeMillis);
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, "timestamp", String.valueOf(jCurrentTimeMillis), true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_VERIFIER, strA, true);
        return map;
    }

    private static Map f() {
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_INSTALLED, ao);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_REFERRER, ap, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_LEVEL, aq);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_FRIEND_COUNT, ar);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_1, as, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_2, at, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_3, au, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_4, av, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_5, aw, true);
        Iterator it = ax.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            TapjoyUtil.safePut(map, "user_tags[" + i2 + Constants.RequestParameters.RIGHT_BRACKETS, (String) it.next(), true);
            i2++;
        }
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_WEEKLY_FREQUENCY, ay);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_MONTHLY_FREQUENCY, az);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SESSION_TOTAL_COUNT, aA);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SESSION_TOTAL_LENGTH, aB);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SESSION_LAST_AT, aC);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SESSION_LAST_LENGTH, aD);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_CURRENCY, aE, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_TOTAL_COUNT, aF);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_TOTAL_PRICE, aG);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_LAST_PRICE, aH);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_LAST_AT, aI);
        return map;
    }

    private static void g() {
        ee eeVarA = gb.a(g).a(true);
        ed edVar = eeVarA.d;
        ah = edVar.h;
        ai = edVar.r;
        aj = edVar.s;
        aJ = edVar.m;
        aK = edVar.n;
        aL = edVar.o;
        aM = edVar.u;
        aN = edVar.q;
        dx dxVar = eeVarA.e;
        ak = dxVar.e;
        al = dxVar.f;
        am = dxVar.g;
        an = dxVar.h;
        aO = dxVar.i;
        ek ekVar = eeVarA.f;
        ao = ekVar.s;
        ap = ekVar.t;
        aq = ekVar.J;
        ar = ekVar.K;
        as = ekVar.L;
        at = ekVar.M;
        au = ekVar.N;
        av = ekVar.O;
        aw = ekVar.P;
        ax = new HashSet(ekVar.Q);
        ay = ekVar.u;
        az = ekVar.v;
        aA = ekVar.x;
        aB = ekVar.y;
        aC = ekVar.z;
        aD = ekVar.A;
        aE = ekVar.B;
        aF = ekVar.C;
        aG = ekVar.D;
        aH = ekVar.F;
        aI = ekVar.E;
    }

    private static void h() {
        TapjoyLog.i("TapjoyConnect", "Connect Flags:");
        TapjoyLog.i("TapjoyConnect", "--------------------");
        for (Map.Entry entry : ae.entrySet()) {
            TapjoyLog.i("TapjoyConnect", "key: " + ((String) entry.getKey()) + ", value: " + Uri.encode(entry.getValue().toString()));
        }
        TapjoyLog.i("TapjoyConnect", "hostURL: [" + getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL) + Constants.RequestParameters.RIGHT_BRACKETS);
        TapjoyLog.i("TapjoyConnect", "redirectDomain: [" + P + Constants.RequestParameters.RIGHT_BRACKETS);
        TapjoyLog.i("TapjoyConnect", "--------------------");
    }

    private static void i() {
        try {
            if (ac != null) {
                ApplicationInfo applicationInfo = ac.getApplicationInfo(g.getPackageName(), 128);
                if (applicationInfo != null && applicationInfo.metaData != null) {
                    for (String str : TapjoyConnectFlag.FLAG_ARRAY) {
                        String string = applicationInfo.metaData.getString("tapjoy." + str);
                        if (string != null) {
                            TapjoyLog.d("TapjoyConnect", "Found manifest flag: " + str + ", " + string);
                            a(str, string);
                        }
                    }
                    TapjoyLog.d("TapjoyConnect", "Metadata successfully loaded");
                    return;
                }
                TapjoyLog.d("TapjoyConnect", "No metadata present.");
            }
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error reading manifest meta-data -- " + e2.toString()));
        }
    }

    private static void a(Properties properties) {
        Enumeration enumerationKeys = properties.keys();
        while (enumerationKeys.hasMoreElements()) {
            try {
                String str = (String) enumerationKeys.nextElement();
                a(str, (String) SpecialsBridge.hashtableGet(properties, str));
            } catch (ClassCastException e2) {
                TapjoyLog.e("TapjoyConnect", "Error parsing configuration properties in tapjoy_config.txt");
            }
        }
    }

    private void j() throws TapjoyIntegrationException {
        String str;
        try {
            List<ActivityInfo> listAsList = Arrays.asList(ac.getPackageInfo(g.getPackageName(), 1).activities);
            if (listAsList != null) {
                for (ActivityInfo activityInfo : listAsList) {
                    if (m.contains(activityInfo.name)) {
                        int iIndexOf = m.indexOf(activityInfo.name);
                        try {
                            Class.forName((String) m.get(iIndexOf));
                            Vector vector = new Vector();
                            if ((activityInfo.configChanges & 128) != 128) {
                                vector.add("orientation");
                            }
                            if ((activityInfo.configChanges & 32) != 32) {
                                vector.add("keyboardHidden");
                            }
                            if (vector.size() != 0) {
                                if (vector.size() == 1) {
                                    throw new TapjoyIntegrationException(vector.toString() + " property is not specified in manifest configChanges for " + ((String) m.get(iIndexOf)));
                                }
                                throw new TapjoyIntegrationException(vector.toString() + " properties are not specified in manifest configChanges for " + ((String) m.get(iIndexOf)));
                            }
                            if (Build.VERSION.SDK_INT >= 13 && (activityInfo.configChanges & 1024) != 1024) {
                                TapjoyLog.w("TapjoyConnect", "WARNING -- screenSize property is not specified in manifest configChanges for " + ((String) m.get(iIndexOf)));
                            }
                            if (Build.VERSION.SDK_INT >= 11 && activityInfo.name.equals("com.tapjoy.TJAdUnitActivity") && (activityInfo.flags & 512) != 512) {
                                throw new TapjoyIntegrationException("'hardwareAccelerated' property not specified in manifest for " + ((String) m.get(iIndexOf)));
                            }
                            m.remove(iIndexOf);
                        } catch (ClassNotFoundException e2) {
                            throw new TapjoyIntegrationException("[ClassNotFoundException] Could not find dependency class " + ((String) m.get(iIndexOf)));
                        }
                    }
                }
            }
            if (m.size() != 0) {
                if (m.size() == 1) {
                    throw new TapjoyIntegrationException("Missing " + m.size() + " dependency class in manifest: " + m.toString());
                }
                throw new TapjoyIntegrationException("Missing " + m.size() + " dependency classes in manifest: " + m.toString());
            }
            k();
            try {
                try {
                    Class.forName("com.tapjoy.TJAdUnitJSBridge").getMethod(TJAdUnitConstants.String.CLOSE_REQUESTED, Boolean.class);
                    String str2 = (String) TapjoyUtil.getResource("mraid.js");
                    String strCopyTextFromJarIntoString = str2 == null ? TapjoyUtil.copyTextFromJarIntoString("js/mraid.js", g) : str2;
                    if (strCopyTextFromJarIntoString == null) {
                        try {
                            InputStream inputStreamOpenRawResource = g.getResources().openRawResource(g.getResources().getIdentifier("mraid", "raw", g.getPackageName()));
                            byte[] bArr = new byte[inputStreamOpenRawResource.available()];
                            inputStreamOpenRawResource.read(bArr);
                            str = new String(bArr);
                            try {
                                TapjoyUtil.setResource("mraid.js", str);
                            } catch (Exception e3) {
                            }
                        } catch (Exception e4) {
                            str = strCopyTextFromJarIntoString;
                        }
                    } else {
                        str = strCopyTextFromJarIntoString;
                    }
                    if (str != null) {
                        if (getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK) != null && getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK).equals("true")) {
                            TapjoyLog.i("TapjoyConnect", "Skipping integration check for Google Play Services and Advertising ID. Do this only if you do not have access to Google Play Services.");
                            return;
                        } else {
                            this.ad.checkGooglePlayIntegration();
                            return;
                        }
                    }
                    throw new TapjoyIntegrationException("ClassNotFoundException: mraid.js was not found.");
                } catch (NoSuchMethodException e5) {
                    throw new TapjoyIntegrationException("Try configuring Proguard or other code obfuscators to ignore com.tapjoy classes. Visit http://dev.tapjoy.comfor more information.");
                }
            } catch (ClassNotFoundException e6) {
                throw new TapjoyIntegrationException("ClassNotFoundException: com.tapjoy.TJAdUnitJSBridge was not found.");
            }
        } catch (PackageManager.NameNotFoundException e7) {
            throw new TapjoyIntegrationException("NameNotFoundException: Could not find package.");
        }
    }

    private static void k() throws TapjoyIntegrationException {
        Vector vector = new Vector();
        for (String str : TapjoyConstants.dependencyPermissions) {
            if (!e(str)) {
                vector.add(str);
            }
        }
        if (vector.size() != 0) {
            if (vector.size() == 1) {
                throw new TapjoyIntegrationException("Missing 1 permission in manifest: " + vector.toString());
            }
            throw new TapjoyIntegrationException("Missing " + vector.size() + " permissions in manifest: " + vector.toString());
        }
        Vector vector2 = new Vector();
        for (String str2 : TapjoyConstants.optionalPermissions) {
            if (!e(str2)) {
                vector2.add(str2);
            }
        }
        if (vector2.size() != 0) {
            if (vector2.size() == 1) {
                TapjoyLog.w("TapjoyConnect", "WARNING -- " + vector2.toString() + " permission was not found in manifest. The exclusion of this permission could cause problems.");
            } else {
                TapjoyLog.w("TapjoyConnect", "WARNING -- " + vector2.toString() + " permissions were not found in manifest. The exclusion of these permissions could cause problems.");
            }
        }
    }

    private static boolean l() {
        return c != null && c.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m() {
        return l() && getConnectFlagValue(TapjoyConnectFlag.DISABLE_PERSISTENT_IDS) != null && getConnectFlagValue(TapjoyConnectFlag.DISABLE_PERSISTENT_IDS).equals("true");
    }

    private static boolean a(String str, boolean z2) throws Throwable {
        bs bsVar;
        bs bsVarB;
        long jLongValue;
        bs bsVar2 = null;
        try {
            try {
                bsVarB = bs.b(str);
                try {
                    Map mapD = bsVarB.d();
                    String strA = ct.a((String) mapD.get(TapjoyConstants.TJC_APP_GROUP_ID));
                    String strA2 = ct.a((String) mapD.get("store"));
                    String strA3 = ct.a((String) mapD.get(TapjoyConstants.TJC_ANALYTICS_API_KEY));
                    String strA4 = ct.a((String) mapD.get(TapjoyConstants.TJC_MANAGED_DEVICE_ID));
                    String strA5 = ct.a((String) mapD.get(TapjoyConstants.TJC_PACKAGE_NAMES));
                    Object obj = mapD.get("cache_max_age");
                    er erVar = new er(strA3);
                    if (erVar.a != er.a.RPC_ANALYTICS) {
                        throw new IOException("Invalid analytics_api_key");
                    }
                    String str2 = erVar.b;
                    if (!str2.regionMatches(13, "-8000-8000-", 0, 11)) {
                        throw new IllegalArgumentException("The given UUID did not come from 5Rocks.");
                    }
                    String string = new StringBuffer().append(str2.substring(0, 8)).append(str2.substring(24, 30)).append(str2.substring(9, 13)).append(str2.substring(30)).toString();
                    String str3 = erVar.c;
                    String str4 = strA == null ? string : strA;
                    gb.a().a(g, strA3, "11.12.1", TapjoyConfig.TJC_ANALYTICS_SERVICE_URL, string, str3);
                    S = str4;
                    T = strA2;
                    U = strA3;
                    V = strA4;
                    ArrayList arrayList = new ArrayList();
                    if (strA5 != null) {
                        for (String str5 : strA5.split(",")) {
                            String strTrim = str5.trim();
                            if (strTrim.length() > 0) {
                                arrayList.add(strTrim);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        a(arrayList);
                    }
                    bsVarB.close();
                    if (!z2) {
                        try {
                            if (obj instanceof String) {
                                try {
                                    jLongValue = Long.parseLong(((String) obj).trim());
                                } catch (NumberFormatException e2) {
                                    jLongValue = 0;
                                }
                            } else if (obj instanceof Number) {
                                try {
                                    jLongValue = ((Number) obj).longValue();
                                } catch (NumberFormatException e3) {
                                    jLongValue = 0;
                                }
                            } else {
                                jLongValue = 0;
                            }
                            if (jLongValue <= 0) {
                                TapjoyAppSettings.getInstance().removeConnectResult();
                            } else {
                                TapjoyAppSettings.getInstance().saveConnectResultAndParams(str, p(), (jLongValue * 1000) + y.b());
                            }
                            fd fdVarA = fd.a();
                            Object obj2 = mapD.get(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS);
                            if (obj2 instanceof Map) {
                                try {
                                    fdVarA.a.a((Map) obj2);
                                    fdVarA.c().edit().putString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, bm.a(obj2)).apply();
                                } catch (Exception e4) {
                                }
                            } else if (obj2 == null) {
                                fdVarA.a.a((Map) null);
                                fdVarA.c().edit().remove(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS).apply();
                            }
                        } catch (IOException e5) {
                            e = e5;
                            bsVar2 = null;
                            try {
                                TapjoyLog.v("TapjoyConnect", e.getMessage());
                                dc.a(bsVar2);
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                bsVar = bsVar2;
                                dc.a(bsVar);
                                throw th;
                            }
                        } catch (RuntimeException e6) {
                            e = e6;
                            bsVarB = null;
                            TapjoyLog.v("TapjoyConnect", e.getMessage());
                            dc.a(bsVarB);
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            bsVar = null;
                            dc.a(bsVar);
                            throw th;
                        }
                    }
                    dc.a(null);
                    return true;
                } catch (IOException e7) {
                    e = e7;
                    bsVar2 = bsVarB;
                } catch (RuntimeException e8) {
                    e = e8;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e9) {
            e = e9;
        } catch (RuntimeException e10) {
            e = e10;
            bsVarB = null;
        } catch (Throwable th4) {
            th = th4;
            bsVar = null;
        }
    }

    private static synchronized void a(List list) {
        af = "";
        for (ApplicationInfo applicationInfo : TapJoyPackagemanagerBridge.packageManagerGetInstalledApplications(ac, 0)) {
            if ((applicationInfo.flags & 1) != 1 && list.contains(applicationInfo.packageName)) {
                TapjoyLog.d("TapjoyConnect", "MATCH: installed packageName: " + applicationInfo.packageName);
                if (af.length() > 0) {
                    af += ",";
                }
                af += applicationInfo.packageName;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(String str) throws Throwable {
        bs bsVarB;
        try {
            try {
                bsVarB = bs.b(str);
                try {
                    if (!bsVarB.a()) {
                        bsVarB.close();
                        dc.a(null);
                        TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Completed Pay-Per-Action call failed."));
                        return false;
                    }
                    bsVarB.s();
                    TapjoyLog.d("TapjoyConnect", "Successfully sent completed Pay-Per-Action to Tapjoy server.");
                    bsVarB.close();
                    dc.a(null);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    TapjoyLog.v("TapjoyConnect", e.getMessage());
                    dc.a(bsVarB);
                } catch (RuntimeException e3) {
                    e = e3;
                    TapjoyLog.v("TapjoyConnect", e.getMessage());
                    dc.a(bsVarB);
                }
            } catch (Throwable th) {
                th = th;
                dc.a(null);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            bsVarB = null;
        } catch (RuntimeException e5) {
            e = e5;
            bsVarB = null;
        } catch (Throwable th2) {
            th = th2;
            dc.a(null);
            throw th;
        }
    }

    public void release() {
        i = null;
        j = null;
        TapjoyLog.d("TapjoyConnect", "Releasing core static instance.");
    }

    public static String getAppID() {
        return v;
    }

    public static String getUserID() {
        return C;
    }

    public static String getHostURL() {
        return getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL);
    }

    public static String getPlacementURL() {
        return getConnectFlagValue(TapjoyConnectFlag.PLACEMENT_URL);
    }

    public static String getConnectURL() {
        return TapjoyConfig.TJC_CONNECT_SERVICE_URL;
    }

    public static String getRedirectDomain() {
        return P;
    }

    public static String getCarrierName() {
        return E;
    }

    public static String getConnectionType() {
        String str = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) g.getSystemService("connectivity");
            if (connectivityManager != null && TapJoyNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager) != null) {
                switch (TapJoyNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager).getType()) {
                    case 1:
                    case 6:
                        str = "wifi";
                        break;
                    default:
                        str = TapjoyConstants.TJC_CONNECTION_TYPE_MOBILE;
                        break;
                }
                TapjoyLog.d("TapjoyConnect", "connectivity: " + TapJoyNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager).getType());
                TapjoyLog.d("TapjoyConnect", "connection_type: " + str);
            }
            return str;
        } catch (Exception e2) {
            String str2 = str;
            TapjoyLog.e("TapjoyConnect", "getConnectionType error: " + e2.toString());
            return str2;
        }
    }

    public static String getConnectionSubType() {
        String subtypeName;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) g.getSystemService("connectivity");
            if (connectivityManager == null) {
                return "";
            }
            subtypeName = TapJoyNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager).getSubtypeName();
            try {
                TapjoyLog.d("TapjoyConnect", "connection_sub_type: " + subtypeName);
                return subtypeName;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            subtypeName = "";
        }
        TapjoyLog.e("TapjoyConnect", "getConnectionSubType error: " + e.toString());
        return subtypeName;
    }

    private static boolean d(String str) {
        Iterator<ApplicationInfo> it = TapJoyPackagemanagerBridge.packageManagerGetInstalledApplications(ac, 0).iterator();
        while (it.hasNext()) {
            if (it.next().packageName.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    private static String n() {
        String strSHA256 = null;
        TapjoyLog.i("TapjoyConnect", "generating sessionID...");
        try {
            strSHA256 = TapjoyUtil.SHA256((System.currentTimeMillis() / 1000) + v);
            Z = System.currentTimeMillis();
            return strSHA256;
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", "unable to generate session id: " + e2.toString());
            return strSHA256;
        }
    }

    public static Context getContext() {
        return g;
    }

    private static String o() {
        if (m()) {
            return c;
        }
        if (p != null && p.length() > 0) {
            return p;
        }
        if (l()) {
            return c;
        }
        if (n != null && n.length() > 0) {
            return n;
        }
        TapjoyLog.e("TapjoyConnect", "Error -- no valid device identifier");
        return null;
    }

    private static String a(long j2) {
        try {
            return TapjoyUtil.SHA256(v + ":" + o() + ":" + j2 + ":" + L);
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error in computing verifier value -- " + e2.toString()));
            return "";
        }
    }

    public static String getAwardCurrencyVerifier(long time, int amount, String guid) {
        try {
            return TapjoyUtil.SHA256(v + ":" + o() + ":" + time + ":" + L + ":" + amount + ":" + guid);
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error in computing awardCurrencyVerifier -- " + e2.toString()));
            return "";
        }
    }

    private static String a(long j2, String str) {
        try {
            return TapjoyUtil.SHA256(v + ":" + o() + ":" + j2 + ":" + L + ":" + str);
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error in computing packageNamesVerifier -- " + e2.toString()));
            return "";
        }
    }

    public boolean isInitialized() {
        return this.aa;
    }

    public static void setPlugin(String name) {
        N = name;
    }

    public static void setSDKType(String name) {
        O = name;
    }

    public static void setUserID(String id, TJSetUserIDListener listener) {
        C = id;
        l = listener;
        TapjoyLog.d("TapjoyConnect", "URL parameters: " + getURLParams());
        TapJoyThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.tapjoy.TapjoyConnectCore.2
            @Override // java.lang.Runnable
            public final void run() {
                TapjoyLog.i("TapjoyConnect", "Setting userID to " + TapjoyConnectCore.C);
                TapjoyHttpURLResponse responseFromURL = TapjoyConnectCore.j.getResponseFromURL(TapjoyConnectCore.getHostURL() + TapjoyConstants.TJC_USER_ID_URL_PATH, TapjoyConnectCore.getURLParams());
                boolean zA = false;
                if (responseFromURL.response != null) {
                    zA = TapjoyConnectCore.a(responseFromURL.response);
                }
                TapjoyConnectCore.a(zA);
            }
        }));
    }

    public static void viewDidClose(String contentViewId) {
        TapjoyLog.d("TapjoyConnect", "viewDidClose: " + contentViewId);
        ag.remove(contentViewId);
        ev.e.notifyObservers();
    }

    public static void viewWillOpen(String contentViewId, int viewType) {
        TapjoyLog.d("TapjoyConnect", "viewWillOpen: " + contentViewId);
        ag.put(contentViewId, Integer.valueOf(viewType));
    }

    public static boolean isViewOpen() {
        TapjoyLog.d("TapjoyConnect", "isViewOpen: " + ag.size());
        return !ag.isEmpty();
    }

    public static boolean isFullScreenViewOpen() {
        Iterator it = ag.values().iterator();
        while (it.hasNext()) {
            switch (((Integer) it.next()).intValue()) {
                case 1:
                case 2:
                    return true;
                default:
                    break;
            }
        }
        return false;
    }

    public static void setViewShowing(boolean showing) {
        if (showing) {
            ag.put("", 1);
        } else {
            ag.clear();
        }
    }

    private static void a(String str, String str2) {
        if ((str.equals(TapjoyConnectFlag.SERVICE_URL) || str.equals(TapjoyConnectFlag.PLACEMENT_URL)) && !str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        SpecialsBridge.hashtablePut(ae, str, str2);
    }

    private static boolean e(String str) {
        return ac.checkPermission(str, g.getPackageName()) == 0;
    }

    public void actionComplete(String actionID) {
        TapjoyLog.i("TapjoyConnect", "actionComplete: " + actionID);
        Map mapE = e();
        TapjoyUtil.safePut(mapE, "app_id", actionID, true);
        mapE.putAll(getTimeStampAndVerifierParams());
        TapjoyLog.d("TapjoyConnect", "PPA URL parameters: " + mapE);
        TapJoyThreadBridge.threadStart(new Thread(new PPAThread(mapE)));
    }

    public void completeConnectCall() {
        boolean z2;
        String connectResult;
        TapjoyLog.d("TapjoyConnect", "starting connect call...");
        String hostURL = TapjoyConfig.TJC_CONNECT_SERVICE_URL;
        if (getHostURL() != TapjoyConfig.TJC_SERVICE_URL) {
            hostURL = getHostURL();
        }
        if (isConnected() || (connectResult = TapjoyAppSettings.getInstance().getConnectResult(p(), y.b())) == null || !a(connectResult, true)) {
            z2 = false;
        } else {
            TapjoyLog.i("TapjoyConnect", "Connect using stored connect result");
            ab = true;
            if (k != null) {
                k.onConnectSuccess();
            }
            ev.a.notifyObservers();
            z2 = true;
        }
        TapjoyHttpURLResponse responseFromURL = j.getResponseFromURL(hostURL + TapjoyConstants.TJC_CONNECT_URL_PATH, (Map) null, (Map) null, getURLParams());
        if (responseFromURL != null && responseFromURL.statusCode == 200) {
            if (a(responseFromURL.response, false)) {
                TapjoyLog.i("TapjoyConnect", "Successfully connected to Tapjoy");
                ab = true;
                for (Map.Entry entry : getGenericURLParams().entrySet()) {
                    TapjoyLog.d("TapjoyConnect", ((String) entry.getKey()) + ": " + ((String) entry.getValue()));
                }
                if (!z2) {
                    if (k != null) {
                        k.onConnectSuccess();
                    }
                    ev.a.notifyObservers();
                }
                ev.b.notifyObservers(Boolean.TRUE);
            } else {
                if (!z2) {
                    d();
                }
                ev.b.notifyObservers(Boolean.FALSE);
            }
            if (af.length() > 0) {
                Map genericURLParams = getGenericURLParams();
                TapjoyUtil.safePut(genericURLParams, TapjoyConstants.TJC_PACKAGE_NAMES, af, true);
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                String strA = a(jCurrentTimeMillis, af);
                TapjoyUtil.safePut(genericURLParams, "timestamp", String.valueOf(jCurrentTimeMillis), true);
                TapjoyUtil.safePut(genericURLParams, TapjoyConstants.TJC_VERIFIER, strA, true);
                TapjoyHttpURLResponse responseFromURL2 = new TapjoyURLConnection().getResponseFromURL(getHostURL() + TapjoyConstants.TJC_SDK_LESS_CONNECT, genericURLParams);
                if (responseFromURL2 != null && responseFromURL2.statusCode == 200) {
                    TapjoyLog.d("TapjoyConnect", "Successfully pinged sdkless api.");
                    return;
                }
                return;
            }
            return;
        }
        if (!z2) {
            d();
        }
        ev.b.notifyObservers(Boolean.FALSE);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public class PPAThread implements Runnable {
        private Map b;

        public PPAThread(Map map) {
            this.b = map;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            TapjoyHttpURLResponse responseFromURL = TapjoyConnectCore.j.getResponseFromURL(TapjoyConnectCore.getHostURL() + TapjoyConstants.TJC_CONNECT_URL_PATH, (Map) null, (Map) null, this.b);
            if (responseFromURL.response != null) {
                TapjoyConnectCore.c(responseFromURL.response);
            }
        }
    }

    public void setCurrencyMultiplier(float multiplier) {
        TapjoyLog.i("TapjoyConnect", "setVirtualCurrencyMultiplier: " + multiplier);
        Q = multiplier;
    }

    public float getCurrencyMultiplier() {
        return Q;
    }

    public static String getConnectFlagValue(String key) {
        if (ae == null || SpecialsBridge.hashtableGet(ae, key) == null) {
            return "";
        }
        return SpecialsBridge.hashtableGet(ae, key).toString();
    }

    public static String getSecretKey() {
        return L;
    }

    public static String getAndroidID() {
        return n;
    }

    public static String getSha1MacAddress() {
        try {
            return TapjoyUtil.SHA1(p);
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", "Error generating sha1 of macAddress: " + e2.toString());
            return null;
        }
    }

    public static String getMacAddress() {
        return p;
    }

    public static float getDeviceScreenDensityScale() {
        return A;
    }

    public static String getSupportURL(String currencyId) {
        if (currencyId == null) {
            currencyId = v;
        }
        return getHostURL() + "support_requests/new?currency_id=" + currencyId + "&app_id=" + v + "&udid=" + V + "&language_code=" + Locale.getDefault().getLanguage();
    }

    public static boolean isConnected() {
        return ab;
    }

    public static boolean isUnitTestMode() {
        return getConnectFlagValue("unit_test_mode") == "true";
    }

    private static String p() {
        String str = v + w + x + c + q;
        try {
            return TapjoyUtil.SHA1(str);
        } catch (Exception e2) {
            return str;
        }
    }

    static /* synthetic */ boolean a(String str) {
        Document documentBuildDocument = TapjoyUtil.buildDocument(str);
        if (documentBuildDocument != null) {
            String nodeTrimValue = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("PackageNames"));
            if (nodeTrimValue != null && nodeTrimValue.length() > 0) {
                Vector vector = new Vector();
                int i2 = 0;
                while (true) {
                    int iIndexOf = nodeTrimValue.indexOf(44, i2);
                    if (iIndexOf == -1) {
                        break;
                    }
                    TapjoyLog.d("TapjoyConnect", "parse: " + nodeTrimValue.substring(i2, iIndexOf).trim());
                    vector.add(nodeTrimValue.substring(i2, iIndexOf).trim());
                    i2 = iIndexOf + 1;
                }
                TapjoyLog.d("TapjoyConnect", "parse: " + nodeTrimValue.substring(i2).trim());
                vector.add(nodeTrimValue.substring(i2).trim());
                a(vector);
            }
            String nodeTrimValue2 = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("Success"));
            if (nodeTrimValue2 == null || !nodeTrimValue2.equals("true")) {
                return false;
            }
        }
        return true;
    }

    static /* synthetic */ void a(boolean z2) {
        if (z2) {
            TapjoyLog.i("TapjoyConnect", "Set userID is successful");
            if (l != null) {
                l.onSetUserIDSuccess();
                return;
            }
            return;
        }
        TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Failed to set userID"));
        if (l != null) {
            l.onSetUserIDFailure("Failed to set userID");
        }
    }
}
