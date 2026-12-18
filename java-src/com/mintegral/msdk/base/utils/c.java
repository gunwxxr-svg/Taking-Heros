package com.mintegral.msdk.base.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.optimize.SensitiveDataUtil;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: CommonDeviceUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private static String a;
    private static int b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    private static String h;
    private static int i;
    private static String j;
    private static String k;
    private static String l;
    private static String m;
    private static String n;
    private static String o;
    private static String p;
    private static String q;
    private static int r;
    private static String s;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;-><clinit>()V");
            safedk_c_clinit_b940fa180d1e468a229f9db3b8577c3e();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_b940fa180d1e468a229f9db3b8577c3e() {
        b = 0;
        e = "";
        f = "";
        g = "";
        h = "";
        i = 0;
        j = "";
        k = "";
        l = "";
        m = "";
        n = "";
        o = "";
        p = "";
        q = "";
        r = -1;
        s = "";
    }

    public static void a(Context context) {
        try {
            i();
            l(context);
            i(context);
            h(context);
            f(context);
            c();
            e();
            c(context);
            b(context);
            g(context);
            k();
            e(context);
            h();
            o(context);
            try {
                int iJ = j();
                if (iJ >= 17 && iJ < 21) {
                    r = Settings.Global.getInt(com.mintegral.msdk.base.controller.a.d().i().getContentResolver(), "install_non_market_apps", 0);
                } else if (iJ >= 21 || (iJ < 17 && iJ > 10)) {
                    r = Settings.Secure.getInt(com.mintegral.msdk.base.controller.a.d().i().getContentResolver(), "install_non_market_apps", 0);
                }
            } catch (Throwable th) {
            }
            h.d("CommonDeviceUtil", "getUnknowSourceStateForPrivate:" + r);
            com.mintegral.msdk.base.common.a.o = l.a("android.permission.WRITE_EXTERNAL_STORAGE", context);
            com.mintegral.msdk.base.common.a.n = l.a("android.permission.ACCESS_NETWORK_STATE", context);
            com.mintegral.msdk.base.common.a.q = l.a("android.permission.GET_TASKS", context);
            com.mintegral.msdk.base.common.a.p = l.a("android.permission.ACCESS_COARSE_LOCATION", context);
            if (l.a("android.permission.READ_PHONE_STATE", context)) {
                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                    String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                    if (l.b(simOperator) && simOperator.length() > 3) {
                        p = simOperator.substring(0, 3);
                        q = simOperator.substring(3, simOperator.length());
                    }
                }
            }
        } catch (Exception e2) {
        }
    }

    public static String b(Context context) {
        try {
            return SensitiveDataUtil.getIMEI(context);
        } catch (Throwable th) {
            h.c("CommonDeviceUtil", th.getMessage(), th);
            return null;
        }
    }

    public static String a() {
        return p;
    }

    public static String b() {
        return q;
    }

    public static String c(Context context) {
        try {
            if (TextUtils.isEmpty(c)) {
                c = SensitiveDataUtil.getAndroidID(context);
            }
        } catch (Throwable th) {
            h.c("CommonDeviceUtil", th.getMessage(), th);
        }
        return c;
    }

    public static String d(Context context) {
        d = null;
        try {
            if (TextUtils.isEmpty(d)) {
                String androidID = SensitiveDataUtil.getAndroidID(context);
                d = androidID;
                d = CommonMD5.getUPMD5(androidID);
            }
        } catch (Throwable th) {
            h.c("CommonDeviceUtil", th.getMessage(), th);
        }
        return d;
    }

    public static String c() {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        return !com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MODEL;
    }

    public static String d() {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        return !com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MANUFACTURER + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Build.MODEL;
    }

    public static String e() {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        return !com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.BRAND;
    }

    public static String e(Context context) {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(l)) {
            if (context == null) {
                return Values.LANGUAGE;
            }
            String language = context.getResources().getConfiguration().locale.getLanguage();
            l = language;
            return language;
        }
        return l;
    }

    public static int f(Context context) {
        Configuration configuration;
        if (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null) {
            return 1;
        }
        int i2 = configuration.orientation;
        if (i2 == 2) {
            return 2;
        }
        if (i2 == 1) {
        }
        return 1;
    }

    public static String g(Context context) {
        try {
            if (TextUtils.isEmpty(k)) {
                k = SensitiveDataUtil.getMacAddress(context);
            }
        } catch (Throwable th) {
            h.c("CommonDeviceUtil", th.getMessage(), th);
        }
        return k;
    }

    public static int h(Context context) {
        if (i == 0) {
            try {
                int i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                i = i2;
                return i2;
            } catch (Exception e2) {
                e2.printStackTrace();
                return -1;
            }
        }
        return i;
    }

    public static String i(Context context) {
        try {
            if (TextUtils.isEmpty(h)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                h = str;
                return str;
            }
            return h;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static int j(Context context) {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        HashMap mapP = p(context);
        return mapP.get("width") == null ? displayMetrics.widthPixels : ((Integer) mapP.get("width")).intValue();
    }

    public static int k(Context context) {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        HashMap mapP = p(context);
        return mapP.get("height") == null ? displayMetrics.heightPixels : ((Integer) mapP.get("height")).intValue();
    }

    private static HashMap p(Context context) {
        HashMap map = new HashMap();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            Class.forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class).invoke(defaultDisplay, displayMetrics);
            map.put("height", Integer.valueOf(displayMetrics.heightPixels));
            map.put("width", Integer.valueOf(displayMetrics.widthPixels));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return map;
    }

    public static String l(Context context) {
        try {
            if (TextUtils.isEmpty(g)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                g = str;
                return str;
            }
            return g;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00e9 A[Catch: Throwable -> 0x010c, TRY_LEAVE, TryCatch #2 {Throwable -> 0x010c, blocks: (B:8:0x0025, B:12:0x0032, B:17:0x0065, B:20:0x00b4, B:23:0x00e1, B:25:0x00e9, B:39:0x011d, B:37:0x0118, B:32:0x0107, B:40:0x0121, B:22:0x00bc, B:19:0x006d, B:14:0x0041, B:16:0x0049), top: B:48:0x0025, inners: #1, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String m(Context context) {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
            return null;
        }
        if (TextUtils.isEmpty(e)) {
            try {
                e = s.b(context, "mintegral_ua", "").toString();
            } catch (Throwable th) {
                h.c("CommonDeviceUtil", th.getMessage(), th);
            }
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                h.a("CommonDeviceUtil", "get ua in mainThread");
                if (TextUtils.isEmpty(e)) {
                    try {
                        if (o() > 17) {
                            e = WebSettings.getDefaultUserAgent(context);
                            h.a("CommonDeviceUtil", "getDefaultUserAgent:" + e);
                            if (TextUtils.isEmpty(e)) {
                                try {
                                    Constructor declaredConstructor = WebSettings.class.getDeclaredConstructor(Context.class, WebView.class);
                                    declaredConstructor.setAccessible(true);
                                    e = ((WebSettings) declaredConstructor.newInstance(context, null)).getUserAgentString();
                                    declaredConstructor.setAccessible(false);
                                    h.a("CommonDeviceUtil", "invoke getUserAgentString:" + e);
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                                if (TextUtils.isEmpty(e)) {
                                    try {
                                        e = new WebView(context).getSettings().getUserAgentString();
                                        h.a("CommonDeviceUtil", "getUserAgentString:" + e);
                                    } catch (Throwable th3) {
                                        th3.printStackTrace();
                                    }
                                }
                                if (TextUtils.isEmpty(e)) {
                                    n();
                                }
                            }
                        } else if (TextUtils.isEmpty(e)) {
                            Constructor declaredConstructor2 = WebSettings.class.getDeclaredConstructor(Context.class, WebView.class);
                            declaredConstructor2.setAccessible(true);
                            e = ((WebSettings) declaredConstructor2.newInstance(context, null)).getUserAgentString();
                            declaredConstructor2.setAccessible(false);
                            h.a("CommonDeviceUtil", "invoke getUserAgentString:" + e);
                            if (TextUtils.isEmpty(e)) {
                                e = new WebView(context).getSettings().getUserAgentString();
                                h.a("CommonDeviceUtil", "getUserAgentString:" + e);
                            }
                            if (TextUtils.isEmpty(e)) {
                                n();
                            }
                        }
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
            } else {
                h.a("CommonDeviceUtil", "get ua in subThread");
                n();
            }
        } catch (Throwable th5) {
            h.c("CommonDeviceUtil", th5.getMessage(), th5);
        }
        try {
            s.a(context, "mintegral_ua", e);
        } catch (Throwable th6) {
            h.c("CommonDeviceUtil", th6.getMessage(), th6);
        }
        return e;
    }

    public static String f() {
        if (TextUtils.isEmpty(e)) {
            m(com.mintegral.msdk.base.controller.a.d().i());
        }
        return e;
    }

    private static void n() {
        String str = Build.VERSION.RELEASE;
        String strC = c();
        String str2 = Build.ID;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strC) && !TextUtils.isEmpty(str2)) {
            e = "Mozilla/5.0 (Linux; Android " + str + "; " + strC + " Build/" + str2 + ") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
        } else {
            e = "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
        }
        h.a("CommonDeviceUtil", "append ua:" + e);
    }

    public static int n(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo;
        try {
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA) && context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && com.mintegral.msdk.base.common.a.n && (networkInfoConnectivityManagerGetActiveNetworkInfo = MintegralNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager)) != null) {
                if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() == 1) {
                    return 9;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager == null) {
                    return 1;
                }
                switch (telephonyManager.getNetworkType()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 3;
                    case 13:
                        return 4;
                    default:
                        return 1;
                }
            }
            return 1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    public static int g() {
        return r;
    }

    public static String a(Context context, int i2) {
        if (i2 == 1 || i2 == 9) {
            return "";
        }
        try {
            if (com.mintegral.msdk.base.common.a.n) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager == null) {
                    return "";
                }
                return String.valueOf(telephonyManager.getNetworkType());
            }
        } catch (Throwable th) {
            h.c("CommonDeviceUtil", th.getMessage(), th);
        }
        return "";
    }

    public static String h() {
        try {
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA) || j() > 25) {
                return "";
            }
            if (TextUtils.isEmpty(m)) {
                MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.utils.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            String unused = c.m = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }));
                return m;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return m;
    }

    public static String i() {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(f)) {
            f = String.valueOf(j());
        }
        return f;
    }

    private static int o() {
        try {
            if (!TextUtils.isEmpty(f)) {
                return 0;
            }
            return j();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int j() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static void a(String str) {
        a = str;
    }

    public static String k() {
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_DEVICE_ID) || a == null) {
            return "";
        }
        return a;
    }

    public static String o(Context context) {
        if (TextUtils.isEmpty(n)) {
            try {
                String str = context.getPackageManager().getPackageInfo("com.android.vending", 0).versionName;
                n = str;
                return str;
            } catch (Exception e2) {
                return "";
            }
        }
        return n;
    }

    public static UUID l() {
        try {
            return UUID.randomUUID();
        } catch (Throwable th) {
            h.c("CommonDeviceUtil", th.getMessage(), th);
            return null;
        }
    }

    public static int m() {
        TelephonyManager telephonyManager;
        CellLocation cellLocation;
        try {
            if (com.mintegral.msdk.base.common.a.p && (telephonyManager = (TelephonyManager) com.mintegral.msdk.base.controller.a.d().i().getSystemService("phone")) != null && (cellLocation = telephonyManager.getCellLocation()) != null && (cellLocation instanceof GsmCellLocation)) {
                return ((GsmCellLocation) cellLocation).getCid();
            }
        } catch (Throwable th) {
            h.c("CommonDeviceUtil", th.getMessage(), th);
        }
        return 0;
    }

    public static String a(String str, Context context) {
        try {
            if (!TextUtils.isEmpty(s)) {
                return s;
            }
            if (!TextUtils.isEmpty(str) && context != null) {
                s = context.getPackageManager().getInstallerPackageName(str);
                h.a("CommonDeviceUtil", "PKGSource:" + s);
            }
            return s;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
