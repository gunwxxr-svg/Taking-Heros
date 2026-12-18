package com.appnext.base.b;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.appnext.base.operations.imp.cdm;
import com.appnext.base.operations.imp.rcd;
import com.appnext.base.services.OperationService;
import com.appnext.base.services.ReceiverService;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextPackagemanagerBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpRetryException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;
import java.util.TreeMap;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class k {
    private static final String TAG = "SdkHelper";
    public static final int ku = 120000;
    private static final long kv = 1000;
    private static final long kw = 60000;
    private static final long kx = 3600000;
    private static final long ky = 86400000;
    private static Random kz;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/b/k;-><clinit>()V");
            safedk_k_clinit_270151596531ba6b5ed8449f5b926eab();
            startTimeStats.stopMeasure("Lcom/appnext/base/b/k;-><clinit>()V");
        }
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

    public static ComponentName safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;");
        return p1 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.startService(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static void safedk_k_clinit_270151596531ba6b5ed8449f5b926eab() {
        kz = new Random();
    }

    public static List<ApplicationInfo> a(PackageManager packageManager, int i) {
        ArrayList arrayList = new ArrayList();
        for (ApplicationInfo applicationInfo : AppNextPackagemanagerBridge.packageManagerGetInstalledApplications(packageManager, 128)) {
            if (applicationInfo != null && (applicationInfo.flags & 1) == i) {
                arrayList.add(applicationInfo);
            }
        }
        return arrayList;
    }

    public static boolean a(String str, String str2, com.appnext.base.a.b.c cVar) {
        try {
            switch (str2) {
                case "interval":
                    return ((com.appnext.base.operations.a) Class.forName(com.appnext.base.operations.d.getOperationClassName(str)).getConstructor(com.appnext.base.a.b.c.class, Bundle.class).newInstance(cVar, null)).hasPermission();
                case "monitoring":
                    return ((com.appnext.base.receivers.c) Class.forName(ReceiverService.getOperationClassName(str)).getConstructor(new Class[0]).newInstance(new Object[0])).hasPermission();
                default:
                    return false;
            }
        } catch (ClassNotFoundException e) {
            return false;
        } catch (InvocationTargetException e2) {
            e2.getCause().printStackTrace();
            com.appnext.base.b.a(e2.getCause());
            return false;
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return false;
        }
    }

    public static boolean a(Class cls) {
        try {
            return d.getContext().getPackageManager().queryIntentServices(new Intent(d.getContext(), (Class<?>) cls), 65536).size() > 0;
        } catch (Throwable th) {
            com.appnext.core.g.c(th);
            return false;
        }
    }

    public static List<String> m(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ArrayList arrayList = new ArrayList();
        if (context == null) {
            return arrayList;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (Build.VERSION.SDK_INT < 21) {
                try {
                    if (f.g(d.getContext(), "android.permission.GET_TASKS") && (runningTasks = activityManager.getRunningTasks(3)) != null && !runningTasks.isEmpty()) {
                        arrayList.add(runningTasks.get(0).baseActivity.getPackageName());
                    }
                } catch (Throwable th) {
                    com.appnext.base.b.a(th);
                }
            } else if (Build.VERSION.SDK_INT >= 21 && n(context.getApplicationContext())) {
                UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<UsageStats> listQueryUsageStats = usageStatsManager.queryUsageStats(4, jCurrentTimeMillis - 300000, jCurrentTimeMillis);
                if (listQueryUsageStats == null) {
                    return arrayList;
                }
                ListIterator<UsageStats> listIterator = listQueryUsageStats.listIterator();
                while (listIterator.hasNext()) {
                    UsageStats next = listIterator.next();
                    if (Build.VERSION.SDK_INT >= 23 && usageStatsManager.isAppInactive(next.getPackageName())) {
                        listIterator.remove();
                    }
                }
                if (listQueryUsageStats.size() > 0) {
                    TreeMap treeMap = new TreeMap();
                    for (UsageStats usageStats : listQueryUsageStats) {
                        treeMap.put(Long.valueOf(usageStats.getLastTimeUsed()), usageStats);
                    }
                    if (!treeMap.isEmpty()) {
                        arrayList.add(((UsageStats) treeMap.get(treeMap.lastKey())).getPackageName());
                    }
                }
            }
        } catch (Throwable th2) {
            com.appnext.base.b.a(th2);
        }
        return arrayList;
    }

    public static void cN() {
        ActivityManager activityManager = (ActivityManager) d.getContext().getSystemService("activity");
        d.getContext().getPackageManager();
        new TreeMap(Collections.reverseOrder());
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                Log.e("Running app", "Name : - " + runningAppProcessInfo.processName + " Importance - " + runningAppProcessInfo.importance + " Lru - " + runningAppProcessInfo.lru + " LastTrimLevel - " + runningAppProcessInfo.lastTrimLevel + " ImportanceReasonCode - " + runningAppProcessInfo.importanceReasonCode + " importanceReasonComponent - " + runningAppProcessInfo.importanceReasonComponent);
            }
        }
    }

    @TargetApi(21)
    public static boolean n(Context context) {
        return ((AppOpsManager) context.getSystemService("appops")).checkOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName()) == 0;
    }

    public static long aF(String str) {
        return i.cE().getLong(str + i.jY, 0L);
    }

    public static void d(String str, String str2, c.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.appnext.base.a.b.b(str, str2, aVar.getType()));
        b(str, arrayList);
    }

    public static void b(String str, List<com.appnext.base.a.b.b> list) {
        Intent intent = new Intent(d.getContext(), (Class<?>) OperationService.class);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, c.jn, str);
        JSONArray jSONArrayA = b.a(list, false);
        if (jSONArrayA != null && jSONArrayA.length() != 0) {
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "data", jSONArrayA.toString());
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "action", rcd.class.getSimpleName());
            a(d.getContext(), intent);
        }
    }

    public static long i(String str, String str2) {
        long jA = -1;
        try {
            if (!TextUtils.isDigitsOnly(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
                jA = 0;
            } else {
                long j = Long.parseLong(str);
                if ("time".equalsIgnoreCase(str2)) {
                    if (str.length() == 4) {
                        jA = a(Integer.parseInt(str.substring(0, 2)), Integer.parseInt(str.substring(2, 4)), 60, 60);
                    }
                } else if (c.jo.equalsIgnoreCase(str2)) {
                    jA = 1000 * j;
                } else if (c.jp.equalsIgnoreCase(str2)) {
                    jA = 60000 * j;
                } else if ("hour".equalsIgnoreCase(str2)) {
                    jA = kx * j;
                } else if (c.jr.equalsIgnoreCase(str2)) {
                    jA = 86400000 * j;
                }
            }
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
        return jA;
    }

    public static long c(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, i);
        calendar.set(12, i2);
        calendar.set(13, 0);
        if (new Date().after(calendar.getTime())) {
            calendar.add(5, 1);
        }
        return calendar.getTimeInMillis();
    }

    public static long a(int i, int i2, int i3, int i4) {
        return c(i, i2) + (((long) (kz.nextInt(i3 + i4) - i3)) * 1000);
    }

    public static void o(Context context) {
        try {
            List<com.appnext.base.a.b.c> listBm = com.appnext.base.a.a.aM().aR().bm();
            if (listBm != null && listBm.size() == 0) {
                com.appnext.base.a.a.aM().aR().a(new JSONObject("{ \"status\": \"on\", \"sample\": \"1\", \"sample_type\": \"hour\", \"cycle\": \"1\", \"cycle_type\": \"interval\", \"exact\": \"false\", \"key\": \"cdm\" }"));
                Intent intent = new Intent(context, (Class<?>) OperationService.class);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, c.jn, cdm.class.getSimpleName());
                a(context, intent);
            } else {
                com.appnext.base.a.aI().a(com.appnext.base.a.a.aM().aR().bm());
                com.appnext.base.a.aI().aJ();
            }
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
    }

    public static void a(Context context, Class cls, long j, com.appnext.base.a.b.c cVar) {
        long jI;
        if (context != null && cVar != null && cls != null) {
            if ("time".equalsIgnoreCase(cVar.bc())) {
                jI = 86400000;
            } else {
                jI = i(cVar.bb(), cVar.bc());
            }
            if (jI != -1) {
                AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                Intent intent = new Intent(context, (Class<?>) cls);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, c.jn, cVar.getKey());
                int iHashCode = cVar.bf().hashCode();
                l.k(" *** alarm *** ", String.valueOf(cVar.bf()));
                PendingIntent service = PendingIntent.getService(context, iHashCode, intent, C.SAMPLE_FLAG_DECODE_ONLY);
                if (cVar.bg()) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        alarmManager.setExactAndAllowWhileIdle(0, j, service);
                    } else if (Build.VERSION.SDK_INT >= 19) {
                        alarmManager.setExact(0, j, service);
                    } else {
                        alarmManager.set(0, j, service);
                    }
                } else {
                    alarmManager.setInexactRepeating(1, j, jI, service);
                }
                alarmManager.setInexactRepeating(1, j, jI, service);
            }
        }
    }

    public static boolean p(Context context) throws Exception {
        AdvertisingIdClient.Info infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(context);
        return infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb != null && safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb);
    }

    public static boolean q(Context context) {
        try {
            AdvertisingIdClient.Info infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(context);
            return infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb == null || safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb);
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            l.n(TAG, th.toString());
            return true;
        }
    }

    public static boolean b(String str, Map<String, String> map) {
        com.appnext.base.a.b.c cVarAv = e.cy().av(str);
        if (cVarAv == null || c.jy.equalsIgnoreCase(cVarAv.ba())) {
            return true;
        }
        if (map.isEmpty()) {
            return true;
        }
        String str2 = c.cv() + "/data";
        HashMap map2 = new HashMap();
        String strU = com.appnext.core.g.u(d.getContext());
        if (TextUtils.isEmpty(strU)) {
            strU = i.cE().getString(i.kc, "");
        }
        if (TextUtils.isEmpty(strU)) {
            return false;
        }
        map2.put("aid", strU);
        map2.put("cuid", strU + "_" + System.currentTimeMillis());
        map2.put("lvid", "4.6.9");
        try {
            map2.put("localdate", a(new Date()));
            map2.put("timezone", cO());
            map2.put("app_package", d.getPackageName());
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            map2.put("app_package", "");
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            map2.put(entry.getKey(), entry.getValue());
        }
        l.k(str, "-------Sending to server data for key = " + str + " ----------");
        for (Map.Entry entry2 : map2.entrySet()) {
            l.k(str, "---- " + ((String) entry2.getKey()) + " : " + ((String) entry2.getValue()) + " ----");
        }
        try {
            byte[] bArrA = com.appnext.core.g.a(str2, map2, false, 15000, c.a.HashMap);
            if (bArrA != null) {
                l.k(str, "result send data: " + new String(bArrA, "UTF-8"));
            }
            return true;
        } catch (HttpRetryException e) {
            l.n(str, "(Type:HttpRetryException)" + e.getMessage() + "  " + e.responseCode());
            return false;
        } catch (Throwable th2) {
            l.n(str, "(Type:Throwable) " + th2.getMessage());
            return false;
        }
    }

    public static String cO() {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault(), Locale.US);
        int i = (calendar.get(16) + calendar.get(15)) / 60000;
        char c = '+';
        if (i < 0) {
            c = '-';
            i = -i;
        }
        StringBuilder sb = new StringBuilder(9);
        sb.append("GMT");
        sb.append(c);
        a(sb, 2, i / 60);
        sb.append(':');
        a(sb, 2, i % 60);
        return sb.toString();
    }

    private static void a(StringBuilder sb, int i, int i2) {
        String string = Integer.toString(i2);
        for (int i3 = 0; i3 < i - string.length(); i3++) {
            sb.append('0');
        }
        sb.append(string);
    }

    public static String a(Date date) {
        return new SimpleDateFormat("EEE MMM dd HH:mm:ss", Locale.US).format(date) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + cO() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + new SimpleDateFormat("yyyy", Locale.US).format(date);
    }

    public static void j(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            i.cE().putString(str + i.kb, str2);
        }
    }

    public static String aG(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return i.cE().getString(str + i.kb, null);
    }

    public static Location a(double d, double d2, float f) {
        Location location = new Location("");
        location.setLatitude(d);
        location.setLongitude(d2);
        location.setAccuracy(f);
        return location;
    }

    public static void a(Context context, Intent intent) {
        try {
            safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(context, intent);
        } catch (Throwable th) {
        }
    }

    public static void e(String str, String str2, c.a aVar) {
        com.appnext.base.a.a.aM().aP().b(new com.appnext.base.a.b.b(str, str2, aVar.getType()));
    }

    public static Object a(String str, c.a aVar) {
        try {
            List<com.appnext.base.a.b.b> listAe = com.appnext.base.a.a.aM().aP().ae(str);
            if (listAe != null && !listAe.isEmpty()) {
                return b(listAe.get(0).aY(), aVar);
            }
        } catch (Throwable th) {
        }
        return null;
    }

    /* JADX INFO: renamed from: com.appnext.base.b.k$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] kA = null;

        static {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/k$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.appnext")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/b/k$1;-><clinit>()V");
                safedk_k$1_clinit_3caea3a1458550e39d55c5bae9d26adc();
                startTimeStats.stopMeasure("Lcom/appnext/base/b/k$1;-><clinit>()V");
            }
        }

        static void safedk_k$1_clinit_3caea3a1458550e39d55c5bae9d26adc() {
            kA = new int[c.a.values().length];
            try {
                kA[c.a.Integer.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                kA[c.a.Double.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                kA[c.a.Long.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                kA[c.a.Boolean.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                kA[c.a.Set.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                kA[c.a.JSONArray.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                kA[c.a.JSONObject.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    public static Object b(String str, c.a aVar) {
        try {
            Object jSONObject = str;
            switch (AnonymousClass1.kA[aVar.ordinal()]) {
                case 1:
                    jSONObject = Integer.valueOf(str);
                    break;
                case 2:
                    jSONObject = Double.valueOf(str);
                    break;
                case 3:
                    jSONObject = Long.valueOf(str);
                    break;
                case 4:
                    jSONObject = Boolean.valueOf(str);
                    break;
                case 5:
                    jSONObject = new HashSet(Arrays.asList(str.split(",")));
                    break;
                case 6:
                    jSONObject = new JSONArray(str);
                    break;
                case 7:
                    jSONObject = new JSONObject(str);
                    break;
            }
            return jSONObject;
        } catch (Throwable th) {
            return null;
        }
    }
}
