package com.mintegral.msdk.base.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.facebook.ads.AudienceNetworkActivity;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.internal.partials.MintegralPackagemanagerBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.springframework.util.ClassUtils;

/* JADX INFO: compiled from: CommonUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l {
    static List<String> a;
    private static String b;
    private static Pattern c;
    private static int d;
    private static boolean e;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/l;-><clinit>()V");
            safedk_l_clinit_c2fe533a43dc9286b0c822da33ce6c39();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/l;-><clinit>()V");
        }
    }

    public static <T extends String> boolean a(T t) {
        return t == null || t.length() == 0;
    }

    public static <T extends String> boolean b(T t) {
        return t != null && t.length() > 0;
    }

    public static boolean a(Context context) {
        try {
            NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = MintegralNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoConnectivityManagerGetActiveNetworkInfo != null && "wifi".equals(networkInfoConnectivityManagerGetActiveNetworkInfo.getTypeName().toLowerCase(Locale.US))) {
                return true;
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static boolean b(Context context) {
        try {
            return MintegralNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity")) != null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean a(Context context, String str) {
        if (a == null) {
            a = new ArrayList();
            try {
                PackageManager packageManager = context.getPackageManager();
                if (com.mintegral.msdk.base.controller.a.b == null || com.mintegral.msdk.base.controller.a.b.size() == 0) {
                    com.mintegral.msdk.base.controller.a.b = new ArrayList();
                    List<PackageInfo> listPackageManagerGetInstalledPackages = MintegralPackagemanagerBridge.packageManagerGetInstalledPackages(packageManager, 0);
                    List<String> listB = com.mintegral.msdk.base.controller.a.d().b();
                    for (int i = 0; i < listPackageManagerGetInstalledPackages.size(); i++) {
                        PackageInfo packageInfo = listPackageManagerGetInstalledPackages.get(i);
                        if ((packageInfo.applicationInfo.flags & 1) <= 0) {
                            com.mintegral.msdk.base.controller.a.b.add(packageInfo.packageName);
                        } else if (listB != null && listB.size() > 0 && listB.contains(packageInfo.packageName)) {
                            com.mintegral.msdk.base.controller.a.b.add(packageInfo.packageName);
                        }
                    }
                }
                for (int i2 = 0; i2 < com.mintegral.msdk.base.controller.a.b.size(); i2++) {
                    a.add(com.mintegral.msdk.base.controller.a.b.get(i2));
                }
                return a.contains(str);
            } catch (Throwable th) {
                if (MIntegralConstans.DEBUG) {
                    th.printStackTrace();
                }
                return false;
            }
        }
        return a.contains(str);
    }

    public static boolean a() {
        return e;
    }

    public static void c(Context context) {
        try {
            if (a(context, "com.instagram.android") || a(context, "com.facebook.katana")) {
                e = true;
            } else {
                e = false;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int a(Context context, float f) {
        return (int) ((context.getResources().getDisplayMetrics().density * f) + 0.5f);
    }

    public static int d(Context context) {
        return (int) ((context.getResources().getDisplayMetrics().scaledDensity * 30.0f) + 0.5f);
    }

    public static long a(File file) throws Exception {
        FileInputStream fileInputStreamFileInputStreamCtor;
        long jFileInputStreamAvailable = 0;
        FileInputStream fileInputStream = null;
        try {
            if (MintegralFilesBridge.fileExists(file)) {
                fileInputStreamFileInputStreamCtor = MintegralFilesBridge.fileInputStreamCtor(file);
                try {
                    jFileInputStreamAvailable = MintegralFilesBridge.fileInputStreamAvailable(fileInputStreamFileInputStreamCtor);
                } catch (Exception e2) {
                    if (fileInputStreamFileInputStreamCtor != null) {
                        try {
                            fileInputStreamFileInputStreamCtor.close();
                        } catch (Exception e3) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStreamFileInputStreamCtor;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e4) {
                        }
                    }
                    throw th;
                }
            } else {
                MintegralFilesBridge.fileCreateNewFile(file);
                h.d("获取文件大小", "文件不存在!");
                fileInputStreamFileInputStreamCtor = null;
            }
            if (fileInputStreamFileInputStreamCtor != null) {
                try {
                    fileInputStreamFileInputStreamCtor.close();
                } catch (Exception e5) {
                }
            }
        } catch (Exception e6) {
            fileInputStreamFileInputStreamCtor = null;
        } catch (Throwable th2) {
            th = th2;
        }
        return jFileInputStreamAvailable;
    }

    public static int e(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static float f(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    static void safedk_l_clinit_c2fe533a43dc9286b0c822da33ce6c39() {
        b = "[一-龥]";
        c = Pattern.compile("[一-龥]");
        d = 1;
        e = true;
    }

    public static int b() {
        int i = d;
        d = i + 1;
        return i;
    }

    public static Drawable a(Bitmap bitmap) {
        if (bitmap != null) {
            return new BitmapDrawable(bitmap);
        }
        return null;
    }

    public static String a(JSONArray jSONArray) {
        String strK = com.mintegral.msdk.base.controller.a.d().k();
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(strK);
        if (aVarB == null) {
            com.mintegral.msdk.b.b.a();
            aVarB = com.mintegral.msdk.b.b.b();
        }
        int iY = aVarB.Y();
        if (jSONArray.length() > iY) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < iY; i++) {
                try {
                    jSONArray2.put(jSONArray.get(i));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            return jSONArray2.toString();
        }
        return jSONArray.toString();
    }

    public static boolean a(String str, Context context) {
        boolean z;
        try {
            if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
                z = true;
                h.a("CommonUtils", "Permission " + str + " is granted");
            } else {
                h.a("CommonUtils", "Permission " + str + " is NOT granted");
                z = false;
            }
            return z;
        } catch (Exception e2) {
            return false;
        }
    }

    public static boolean a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                return campaignEx.getRetarget_offer() == 1;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    public static void a(List<CampaignEx> list) {
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                CampaignEx campaignEx = list.get(i);
                if (!a(com.mintegral.msdk.base.controller.a.d().i(), campaignEx.getPackageName()) && campaignEx != null && campaignEx.getOfferType() == 99) {
                    arrayList.add(campaignEx);
                }
            }
            com.mintegral.msdk.base.b.r.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).a(arrayList);
        }
    }

    public static int g(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            List<PackageInfo> listPackageManagerGetInstalledPackages = MintegralPackagemanagerBridge.packageManagerGetInstalledPackages(context.getPackageManager(), 0);
            if (listPackageManagerGetInstalledPackages == null || listPackageManagerGetInstalledPackages.size() <= 0) {
                return -1;
            }
            return listPackageManagerGetInstalledPackages.size();
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public static double c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0.0d;
            }
            return Double.parseDouble(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0d;
        }
    }

    public static int a(Object obj) {
        if (obj == null) {
            return 0;
        }
        try {
            if (!(obj instanceof String)) {
                return 0;
            }
            return Integer.parseInt((String) obj);
        } catch (Throwable th) {
            h.c("CommonUtils", th.getMessage(), th);
            return 0;
        }
    }

    public static double a(Double d2) {
        try {
            h.b("CommonUtils", "format before num:" + d2);
            String str = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.US)).format(d2);
            h.b("CommonUtils", "format after format:" + str);
            if (t.b(str)) {
                return Double.parseDouble(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return 0.0d;
    }

    private static DisplayMetrics o(Context context) {
        if (context == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            Class.forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class).invoke(((WindowManager) context.getSystemService("window")).getDefaultDisplay(), displayMetrics);
            return displayMetrics;
        } catch (Throwable th) {
            th.printStackTrace();
            return context.getResources().getDisplayMetrics();
        }
    }

    public static int h(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return o(context).heightPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int i(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return o(context).widthPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int j(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().widthPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int k(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().heightPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static void a(View view) {
        if (view != null) {
            try {
                if (Build.VERSION.SDK_INT >= 11) {
                    view.setSystemUiVisibility(4102);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static int l(Context context) {
        try {
            if (context.getResources().getIdentifier("config_showNavigationBar", "bool", "android") != 0) {
                return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("navigation_bar_height", "dimen", "android"));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return 0;
    }

    public static boolean m(Context context) {
        boolean z;
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
            boolean z2 = identifier > 0 ? resources.getBoolean(identifier) : false;
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                String str = (String) cls.getMethod("get", String.class).invoke(cls, "qemu.hw.mainkeys");
                if ("1".equals(str)) {
                    return false;
                }
                if ("0".equals(str)) {
                    return true;
                }
                return z2;
            } catch (Throwable th) {
                th = th;
                z = z2;
                h.c("CommonUtils", th.getMessage(), th);
                return z;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    public static void a(ImageView imageView) {
        if (imageView != null) {
            try {
                imageView.setImageResource(0);
                imageView.setImageDrawable(null);
                imageView.setImageURI(null);
                imageView.setImageBitmap(null);
            } catch (Throwable th) {
                if (MIntegralConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    public static List<String> b(JSONArray jSONArray) {
        ArrayList arrayList;
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String strOptString = jSONArray.optString(i);
                        if (t.b(strOptString)) {
                            arrayList.add(strOptString);
                        }
                    }
                } else {
                    arrayList = null;
                }
            } catch (Throwable th) {
                h.c("CommonUtils", th.getMessage(), th);
                return null;
            }
        } else {
            arrayList = null;
        }
        return arrayList;
    }

    public static String d(String str) {
        try {
            if (t.b(str)) {
                return URLEncoder.encode(str, AudienceNetworkActivity.WEBVIEW_ENCODING);
            }
        } catch (Throwable th) {
            h.c("CommonUtils", th.getMessage(), th);
        }
        return "";
    }

    public static boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static boolean n(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isScreenOn();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static List<com.mintegral.msdk.base.entity.j> d() {
        BufferedReader bufferedReader;
        String[] strArrSplit;
        try {
            h.b("CommonUtils", "============getActivePbDatas strat");
            ArrayList arrayList = new ArrayList();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("ps").getInputStream()), 1024);
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                if (line.startsWith("u0_") && (strArrSplit = line.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) != null && strArrSplit.length > 0) {
                                    String str = strArrSplit[strArrSplit.length - 1];
                                    arrayList.add(str);
                                    h.d("CommonUtils", "line:" + line + "  =====pg:" + str);
                                }
                            } else {
                                try {
                                    break;
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
            } catch (Exception e6) {
                e = e6;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                throw th;
            }
            ArrayList arrayList2 = new ArrayList();
            List<PackageInfo> listPackageManagerGetInstalledPackages = MintegralPackagemanagerBridge.packageManagerGetInstalledPackages(com.mintegral.msdk.base.controller.a.d().i().getPackageManager(), 0);
            List<String> listB = com.mintegral.msdk.base.controller.a.d().b();
            for (int i = 0; i < listPackageManagerGetInstalledPackages.size(); i++) {
                PackageInfo packageInfo = listPackageManagerGetInstalledPackages.get(i);
                if ((packageInfo.applicationInfo.flags & 1) <= 0) {
                    arrayList2.add(packageInfo.packageName);
                } else if (listB != null && listB.size() > 0 && listB.contains(packageInfo.packageName)) {
                    arrayList2.add(packageInfo.packageName);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                String str2 = (String) arrayList.get(i2);
                if (arrayList2.contains(str2)) {
                    h.b("CommonUtils", "后台活跃包名 pg:" + str2);
                    com.mintegral.msdk.base.entity.j jVar = new com.mintegral.msdk.base.entity.j();
                    jVar.a = str2;
                    arrayList3.add(jVar);
                }
            }
            h.b("CommonUtils", "=============getActivePbDatas end");
            return arrayList3;
        } catch (Throwable th3) {
            h.c("CommonUtils", th3.getMessage(), th3);
            return null;
        }
    }

    public static String e() {
        String str = "";
        try {
            str = UUID.randomUUID().toString() + System.currentTimeMillis();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (t.a(str)) {
            return new StringBuilder().append(System.currentTimeMillis()).toString();
        }
        return str;
    }

    public static String b(List<String> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (String str : list) {
                        if (t.b(str)) {
                            jSONArray.put(str);
                        }
                    }
                    return jSONArray.toString();
                }
            } catch (Throwable th) {
                h.c("CommonUtils", th.getMessage(), th);
                return ClassUtils.ARRAY_SUFFIX;
            }
        }
        return ClassUtils.ARRAY_SUFFIX;
    }
}
