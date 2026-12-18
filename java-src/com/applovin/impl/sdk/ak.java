package com.applovin.impl.sdk;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.applovin.adview.AppLovinInterstitialActivity;
import com.applovin.mediation.AppLovinMediationAdapterInfo;
import com.applovin.mediation.AppLovinMediationAdapterStats;
import com.applovin.mediation.AppLovinMediationAdapterStatus;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mopub.common.AdType;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinFilesBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import mf.org.apache.xerces.impl.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class ak {
    private static final Queue<String> a = null;
    private static String f;
    private static String g;
    private static int h;
    private final AppLovinSdkImpl b;
    private final AppLovinLogger c;
    private final Context d;
    private final Map<Class, Object> e;
    private final AtomicReference<an> i = new AtomicReference<>();

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ak;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ak;-><clinit>()V");
            safedk_ak_clinit_d22160edd0e38f3f86baf99f7d0e4ca4();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ak;-><clinit>()V");
        }
    }

    ak(AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.b = appLovinSdkImpl;
        this.c = appLovinSdkImpl.getLogger();
        this.d = appLovinSdkImpl.getApplicationContext();
        this.e = Collections.synchronizedMap(new HashMap());
    }

    private aq a(aq aqVar) {
        if (aqVar == null) {
            aqVar = new aq();
        }
        aqVar.w = af.a(this.d);
        aqVar.x = af.b(this.d);
        if (((Boolean) this.b.get(ee.cp)).booleanValue()) {
            aqVar.r = k();
        } else {
            aqVar.r = null;
        }
        if (((Boolean) this.b.get(ee.co)).booleanValue()) {
            aqVar.q = m();
        }
        try {
            AudioManager audioManager = (AudioManager) this.d.getSystemService("audio");
            if (audioManager != null) {
                aqVar.s = (int) (audioManager.getStreamVolume(3) * ((Float) this.b.get(ee.cv)).floatValue());
            }
        } catch (Throwable th) {
            this.c.e("DataCollector", "Unable to collect volume", th);
        }
        if (((Boolean) this.b.get(ee.cy)).booleanValue()) {
            if (f == null) {
                String strQ = q();
                if (gh.isValidString(strQ)) {
                    f = strQ;
                } else {
                    f = "";
                }
            }
            if (gh.isValidString(f)) {
                aqVar.t = f;
            }
        }
        String str = (String) this.b.getSettingsManager().a(ee.cm);
        if (g == null || !str.equalsIgnoreCase(g)) {
            try {
                g = str;
                PackageInfo packageInfo = this.d.getPackageManager().getPackageInfo(str, 0);
                aqVar.p = packageInfo.versionCode;
                h = packageInfo.versionCode;
            } catch (Throwable th2) {
                h = 0;
            }
        } else {
            aqVar.p = h;
        }
        return aqVar;
    }

    private String a(AppLovinMediationAdapterInfo appLovinMediationAdapterInfo) {
        if (appLovinMediationAdapterInfo == null) {
            return null;
        }
        return appLovinMediationAdapterInfo.getVersion();
    }

    private void a(Map<String, String> map) {
        Collection<AppLovinMediationAdapterInfo> adapterInfo = this.b.getMediationService().getAdapterInfo();
        if (adapterInfo != null && !adapterInfo.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (AppLovinMediationAdapterInfo appLovinMediationAdapterInfo : adapterInfo) {
                if (appLovinMediationAdapterInfo.getStatus() == AppLovinMediationAdapterStatus.READY) {
                    sb.append(appLovinMediationAdapterInfo.getName());
                    String strA = a(appLovinMediationAdapterInfo);
                    if (!TextUtils.isEmpty(strA)) {
                        sb.append(":");
                        sb.append(strA);
                    }
                    sb.append(",");
                }
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            if (sb.length() > 0) {
                map.put("aa", sb.toString());
            }
        }
        AppLovinMediationAdapterStats lastAdapterStats = this.b.getMediationService().getLastAdapterStats();
        if (lastAdapterStats != null) {
            map.put("lman", lastAdapterStats.getAdapterName());
            map.put("lmat", String.valueOf(lastAdapterStats.getLastAdLoadMillis()));
        }
    }

    static boolean a(String str, Context context) {
        if (str == null) {
            throw new IllegalArgumentException("No permission name specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    private boolean a(String str, eg<String> egVar) {
        Iterator<String> it = ad.a((String) this.b.get(egVar)).iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    private String b(int i) {
        String str;
        JSONObject jSONObject = new JSONObject(f());
        PriorityQueue priorityQueue = new PriorityQueue(a);
        while (true) {
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(Charset.defaultCharset()), 2);
            if (strEncodeToString.length() <= i) {
                return strEncodeToString;
            }
            do {
                str = (String) priorityQueue.poll();
                if (jSONObject.has(str)) {
                    break;
                }
            } while (!priorityQueue.isEmpty());
            if (TextUtils.isEmpty(str)) {
                this.c.e("DataCollector", "Unable to generate base64 request parameters with max length: " + i);
                return "";
            }
            jSONObject.remove(str);
        }
    }

    private String b(String str) {
        int length = str.length();
        int[] iArr = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        int length2 = iArr.length;
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = str.charAt(i);
            for (int i2 = length2 - 1; i2 >= 0; i2--) {
                cArr[i] = (char) (cArr[i] ^ iArr[i2]);
            }
        }
        String str2 = new String(cArr);
        return str2 != null ? str2 : "";
    }

    private Map<String, String> f() {
        return a(null, false, true);
    }

    private String g() {
        return (ae.c() && ae.a((Class<?>) AppLovinInterstitialActivity.class, this.d)) ? "custom_size,launch_app,video" : "custom_size,launch_app";
    }

    private String h() {
        try {
            int iA = gh.a(this.d);
            if (iA == 1) {
                return "portrait";
            }
            return iA == 2 ? "landscape" : "none";
        } catch (Throwable th) {
            this.b.getLogger().e("DataCollector", "Encountered error while attempting to collect application orientation", th);
            return "none";
        }
    }

    private an i() {
        try {
            ContentResolver contentResolver = this.d.getContentResolver();
            String string = Settings.Secure.getString(contentResolver, "advertising_id");
            an anVar = new an();
            if (string == null) {
                string = "";
            }
            anVar.b = string;
            anVar.a = Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 0;
            return anVar;
        } catch (Settings.SettingNotFoundException e) {
            this.c.e("DataCollector", "Unable to determine if FireOS limited ad tracking is turned on", e);
            return null;
        } catch (Throwable th) {
            this.c.e("DataCollector", "Unable to collect FireOS IDFA", th);
            return null;
        }
    }

    private an j() {
        Object objInvoke;
        try {
            Class<?> cls = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
            if (cls != null && (objInvoke = cls.getMethod("getAdvertisingIdInfo", Context.class).invoke(null, this.d)) != null) {
                Class<?> cls2 = objInvoke.getClass();
                Object objInvoke2 = cls2.getMethod("isLimitAdTrackingEnabled", (Class[]) null).invoke(objInvoke, (Object[]) null);
                String str = (String) cls2.getMethod("getId", (Class[]) null).invoke(objInvoke, (Object[]) null);
                String str2 = str == null ? "" : str;
                an anVar = new an();
                anVar.a = ((Boolean) objInvoke2).booleanValue();
                anVar.b = str2;
                return anVar;
            }
        } catch (ClassNotFoundException e) {
            this.c.userError("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", e);
        } catch (Throwable th) {
            this.c.e("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", th);
        }
        return new an();
    }

    private ap k() {
        try {
            ap apVar = new ap();
            Intent intentRegisterReceiver = this.d.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = intentRegisterReceiver != null ? safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "level", -1) : -1;
            int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 = intentRegisterReceiver != null ? safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "scale", -1) : -1;
            if (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 <= 0 || iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 <= 0) {
                apVar.b = -1;
            } else {
                apVar.b = (int) ((iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 / iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37) * 100.0f);
            }
            apVar.a = intentRegisterReceiver != null ? safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "status", -1) : -1;
            return apVar;
        } catch (Throwable th) {
            this.c.e("DataCollector", "Unable to collect battery info", th);
            return null;
        }
    }

    private double l() {
        return Math.round((((double) TimeZone.getDefault().getOffset(new Date().getTime())) * 10.0d) / 3600000.0d) / 10.0d;
    }

    private boolean m() {
        try {
            return n() || o();
        } catch (Throwable th) {
            return false;
        }
    }

    private boolean n() {
        String str = Build.TAGS;
        return str != null && str.contains(b("lz}$blpz"));
    }

    private boolean o() {
        for (String str : new String[]{"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"}) {
            if (AppLovinFilesBridge.fileExists(new File(b(str)))) {
                return true;
            }
        }
        return false;
    }

    private boolean p() {
        return a(Build.DEVICE, ee.cr) || a(Build.HARDWARE, ee.cq) || a(Build.MANUFACTURER, ee.cs) || a(Build.MODEL, ee.ct);
    }

    private String q() {
        AtomicReference atomicReference = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        new Handler(this.d.getMainLooper()).post(new al(this, atomicReference, countDownLatch));
        try {
            countDownLatch.await(((Long) this.b.get(ee.cz)).longValue(), TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
        }
        return (String) atomicReference.get();
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    static void safedk_ak_clinit_d22160edd0e38f3f86baf99f7d0e4ca4() {
        a = new LinkedList();
        a.add("act");
        a.add("acm");
        a.add("adr");
        a.add("build");
        a.add("volume");
        a.add("ua");
    }

    ab a(int i) {
        return new ab(b(i), this.i.get() != null);
    }

    aq a() {
        TelephonyManager telephonyManager;
        Object obj = this.e.get(aq.class);
        if (obj != null) {
            return a((aq) obj);
        }
        aq aqVar = new aq();
        aqVar.k = Locale.getDefault();
        aqVar.a = Build.MODEL;
        aqVar.b = Build.VERSION.RELEASE;
        aqVar.c = b();
        aqVar.d = Build.MANUFACTURER;
        aqVar.e = Build.BRAND;
        aqVar.f = Build.HARDWARE;
        aqVar.h = Build.VERSION.SDK_INT;
        aqVar.g = Build.DEVICE;
        aqVar.l = h();
        aqVar.o = l();
        aqVar.u = p();
        try {
            aqVar.v = ((SensorManager) this.d.getSystemService("sensor")).getDefaultSensor(4) != null;
        } catch (Throwable th) {
            this.c.e("DataCollector", "Unable to retrieve gyroscope availability", th);
        }
        if (a("android.permission.READ_PHONE_STATE") && (telephonyManager = (TelephonyManager) this.d.getSystemService("phone")) != null) {
            aqVar.i = telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH);
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            try {
                aqVar.j = URLEncoder.encode(networkOperatorName, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                aqVar.j = networkOperatorName;
            }
        }
        try {
            DisplayMetrics displayMetrics = this.d.getResources().getDisplayMetrics();
            aqVar.m = displayMetrics.density;
            aqVar.n = displayMetrics.densityDpi;
        } catch (Throwable th2) {
        }
        this.e.put(aq.class, aqVar);
        return a(aqVar);
    }

    Map<String, String> a(Map<String, String> map, boolean z, boolean z2) {
        an anVarD;
        HashMap map2 = new HashMap();
        aq aqVarA = a();
        map2.put("brand", gh.c(aqVarA.d));
        map2.put("brand_name", gh.c(aqVarA.e));
        map2.put("hardware", gh.c(aqVarA.f));
        map2.put("carrier", gh.c(aqVarA.j));
        map2.put(TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, gh.c(aqVarA.i));
        map2.put(Constants.LOCALE_PROPERTY, gh.c(aqVarA.k.toString()));
        map2.put("model", gh.c(aqVarA.a));
        map2.put("os", gh.c(aqVarA.b));
        map2.put("platform", gh.c(aqVarA.c));
        map2.put("revision", gh.c(aqVarA.g));
        map2.put("orientation_lock", aqVarA.l);
        map2.put("tz_offset", String.valueOf(aqVarA.o));
        map2.put("wvvc", String.valueOf(aqVarA.p));
        map2.put("adns", String.valueOf(aqVarA.m));
        map2.put("adnsd", String.valueOf(aqVarA.n));
        map2.put("sim", aqVarA.u ? "1" : "0");
        map2.put("gy", String.valueOf(aqVarA.v));
        ap apVar = aqVarA.r;
        if (apVar != null) {
            map2.put("act", String.valueOf(apVar.a));
            map2.put("acm", String.valueOf(apVar.b));
        }
        map2.put("adr", aqVarA.q ? "1" : "0");
        map2.put("volume", String.valueOf(aqVarA.s));
        String str = aqVarA.t;
        if (AppLovinSdkUtils.isValidString(str)) {
            map2.put("ua", gh.c(str));
        }
        Boolean bool = aqVarA.w;
        if (bool != null) {
            map2.put("huc", bool.toString());
        }
        Boolean bool2 = aqVarA.x;
        if (bool2 != null) {
            map2.put("aru", bool2.toString());
        }
        ao aoVarC = c();
        map2.put("accept", g());
        map2.put("api_did", this.b.get(ee.f));
        map2.put(TapjoyConstants.TJC_APP_VERSION_NAME, gh.c(aoVarC.b));
        map2.put("build", Integer.toString(98));
        map2.put("format", AdType.STATIC_NATIVE);
        map2.put("ia", Long.toString(aoVarC.e));
        gh.a("mediation_provider", gh.c(this.b.getMediationProvider()), map2);
        map2.put("network", aj.a(this.b));
        gh.a("plugin_version", (String) this.b.get(ee.I), map2);
        map2.put("preloading", String.valueOf(z));
        map2.put("sc", this.b.get(ee.A));
        map2.put("sdk_key", this.b.getSdkKey());
        map2.put(com.safedk.android.utils.d.g, AppLovinSdk.VERSION);
        gh.a("test_ads", Boolean.valueOf(this.b.getSettings().isTestAdsEnabled()), map2);
        map2.put("installer_name", aoVarC.d);
        map2.put("v1", Boolean.toString(ae.a("android.permission.WRITE_EXTERNAL_STORAGE", this.d)));
        map2.put("v2", Boolean.toString(ae.a((Class<?>) AppLovinInterstitialActivity.class, this.d)));
        map2.put("v3", Boolean.toString(ae.a(this.d)));
        map2.put("v4", Boolean.toString(ae.b(this.d)));
        if (((Boolean) this.b.get(ee.R)).booleanValue()) {
            ba baVarA = this.b.a();
            map2.put("li", String.valueOf(baVarA.b("ad_imp")));
            map2.put("si", String.valueOf(baVarA.b("ad_imp_session")));
        }
        map2.put("vz", gh.a(this.d.getPackageName(), this.b));
        Point pointC = ae.c(this.d);
        map2.put("dx", Integer.toString(pointC.x));
        map2.put("dy", Integer.toString(pointC.y));
        if (this.b.isSessionTrackingEnabled()) {
            map2.put("pnr", Boolean.toString(this.b.j()));
        }
        if (z2) {
            anVarD = this.i.get();
            if (anVarD == null) {
                anVarD = new an();
                map2.put("inc", Boolean.toString(true));
            }
            e();
        } else {
            anVarD = this.b.getDataCollector().d();
        }
        String str2 = anVarD.b;
        if (gh.isValidString(str2)) {
            map2.put("idfa", str2);
        }
        map2.put("dnt", Boolean.toString(anVarD.a));
        if (map != null) {
            map2.putAll(map);
        }
        a(map2);
        return map2;
    }

    boolean a(String str) {
        return a(str, this.d);
    }

    String b() {
        return this.b.isFireOS() ? "fireos" : "android";
    }

    ao c() {
        PackageInfo packageInfo;
        String installerPackageName;
        Object obj = this.e.get(ao.class);
        if (obj != null) {
            return (ao) obj;
        }
        ApplicationInfo applicationInfo = this.d.getApplicationInfo();
        long jLastModified = new File(applicationInfo.sourceDir).lastModified();
        PackageManager packageManager = this.d.getPackageManager();
        try {
            packageInfo = packageManager.getPackageInfo(this.d.getPackageName(), 0);
            try {
                installerPackageName = packageManager.getInstallerPackageName(applicationInfo.packageName);
            } catch (PackageManager.NameNotFoundException e) {
                installerPackageName = null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            packageInfo = null;
        }
        ao aoVar = new ao();
        aoVar.c = applicationInfo.packageName;
        if (installerPackageName == null) {
            installerPackageName = "";
        }
        aoVar.d = installerPackageName;
        aoVar.e = jLastModified;
        aoVar.a = String.valueOf(packageManager.getApplicationLabel(applicationInfo));
        aoVar.b = packageInfo != null ? packageInfo.versionName : "";
        this.e.put(ao.class, aoVar);
        return aoVar;
    }

    an d() {
        an anVarJ;
        if (this.b.isFireOS()) {
            an anVarI = i();
            if (anVarI == null) {
                anVarJ = ((Boolean) this.b.get(ee.ch)).booleanValue() ? j() : new an();
            } else {
                anVarJ = anVarI;
            }
        } else {
            anVarJ = j();
        }
        if (!((Boolean) this.b.get(ee.bL)).booleanValue()) {
            return new an();
        }
        if (!anVarJ.a || ((Boolean) this.b.get(ee.bK)).booleanValue()) {
            return anVarJ;
        }
        anVarJ.b = "";
        return anVarJ;
    }

    void e() {
        this.b.getTaskManager().a(new eu(this.b, new am(this)), fi.b);
    }
}
