package com.soomla.traceback.i;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaFilesBridge;
import com.safedk.android.internal.partials.SoomlaNetworkBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import com.tonyodev.fetch.FetchService;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class bq {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f1337;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1338;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static JSONObject f1339;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static JSONObject f1340;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String f1341;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String f1342;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String f1343;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static long f1344;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static char[] f1345;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bq;-><clinit>()V");
            safedk_bq_clinit_4aac554f61cc5654da10fc8f131cfff0();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bq;-><clinit>()V");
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

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static String m993(Context context) {
        int i = f1338 + 49;
        f1337 = i % 128;
        if (i % 2 != 0) {
        }
        if (f1341 == null) {
            int i2 = f1338 + 107;
            f1337 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                case 0:
                    String string = Settings.Secure.getString(context.getContentResolver(), m997(1, 59, (char) 0).intern());
                    f1341 = string;
                    switch (TextUtils.isEmpty(string) ? (char) 1 : (char) 0) {
                        case 0:
                            break;
                        default:
                            LogUtils.LogError(m997(10, 18, (char) 18304).intern(), m997(28, 25, (char) 0).intern());
                            f1341 = m997(53, 7, (char) 0).intern();
                            break;
                    }
                    break;
                default:
                    String string2 = Settings.Secure.getString(context.getContentResolver(), m997(0, 10, (char) 0).intern());
                    f1341 = string2;
                    switch (TextUtils.isEmpty(string2) ? 'W' : 'Y') {
                        case 'W':
                            LogUtils.LogError(m997(10, 18, (char) 18304).intern(), m997(28, 25, (char) 0).intern());
                            f1341 = m997(53, 7, (char) 0).intern();
                            break;
                    }
                    break;
            }
        }
        return f1341;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:30:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static String m985(Context context) {
        int i;
        int i2;
        Object obj = null;
        int i3 = f1338 + 21;
        f1337 = i3 % 128;
        if (i3 % 2 != 0) {
            String str = f1342;
            super.hashCode();
            switch (str == null ? (char) 1 : (char) 0) {
                case 1:
                    try {
                        f1342 = safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(context));
                    } catch (Error e) {
                        f1342 = m994(context, e);
                    } catch (Exception e2) {
                        f1342 = m994(context, e2);
                    }
                    if (f1342 == null) {
                        i = f1337 + 123;
                        f1338 = i % 128;
                        if (i % 2 == 0) {
                        }
                        f1342 = "";
                        i2 = f1338 + 123;
                        f1337 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                    }
                    break;
            }
        } else if (f1342 == null) {
            f1342 = safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(context));
            if (f1342 == null) {
                i = f1337 + 123;
                f1338 = i % 128;
                if (i % 2 == 0) {
                }
                f1342 = "";
                i2 = f1338 + 123;
                f1337 = i2 % 128;
                if (i2 % 2 != 0) {
                }
            }
        }
        switch (TextUtils.isEmpty(f1342) ? (char) 1 : (char) 0) {
            case 0:
                return f1342;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static String m998(Context context) {
        String strM985;
        int i;
        int i2 = f1338 + 5;
        f1337 = i2 % 128;
        switch (i2 % 2 != 0 ? '5' : 'Z') {
            case 'Z':
                strM985 = m985(context);
                if (strM985 == null) {
                    strM985 = m993(context);
                    i = f1337 + 61;
                    f1338 = i % 128;
                    if (i % 2 == 0) {
                    }
                }
                return strM985;
            default:
                strM985 = m985(context);
                Object obj = null;
                super.hashCode();
                switch (strM985 == null ? '%' : 'c') {
                    default:
                        strM985 = m993(context);
                        i = f1337 + 61;
                        f1338 = i % 128;
                        if (i % 2 == 0) {
                        }
                    case 'c':
                        return strM985;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static boolean m986() {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i = f1337 + 83;
        f1338 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                if (f1342 == null) {
                    return false;
                }
                break;
            default:
                String str = f1342;
                int length = (objArr2 == true ? 1 : 0).length;
                switch (str != null ? (char) 5 : 'D') {
                    case 5:
                        break;
                    default:
                        return false;
                }
                break;
        }
        int i2 = f1337 + 101;
        f1338 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        int i3 = f1338 + 3;
        f1337 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 26 : 'W') {
            case 'W':
                return true;
            default:
                int length2 = objArr.length;
                return true;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m994(Context context, Throwable th) {
        int i = f1338 + 1;
        f1337 = i % 128;
        if (i % 2 != 0) {
        }
        LogUtils.LogWarning(m997(10, 18, (char) 18304).intern(), m997(60, 56, (char) 0).intern());
        try {
            String strM1110 = g.m1105(context).m1110();
            int i2 = f1337 + 95;
            f1338 = i2 % 128;
            switch (i2 % 2 == 0 ? 'F' : 'N') {
                case 'F':
                    int i3 = 58 / 0;
                    return strM1110;
                default:
                    return strM1110;
            }
        } catch (Exception e) {
            LogUtils.LogWarning(m997(10, 18, (char) 18304).intern(), m997(116, 58, (char) 0).intern());
            if (LogUtils.logDebug) {
                Log.w(m997(10, 18, (char) 18304).intern(), th);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static String m996() {
        int i = f1337 + 37;
        f1338 = i % 128;
        if (i % 2 == 0) {
        }
        String str = Build.VERSION.RELEASE;
        int i2 = f1338 + 95;
        f1337 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m991(JSONObject jSONObject) {
        int i = f1337 + 97;
        f1338 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            jSONObject.put(m997(174, 4, (char) 0).intern(), m1002());
            int i2 = f1337 + 7;
            f1338 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 11 : 'Z') {
                case 'Z':
                    break;
                default:
                    Object[] objArr = null;
                    int length = objArr.length;
                    break;
            }
        } catch (JSONException e) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static synchronized JSONObject m1002() {
        int i = f1338 + 111;
        f1337 = i % 128;
        if (i % 2 != 0) {
        }
        if (f1340 == null) {
            f1340 = new JSONObject();
            try {
                f1340.put(m997(178, 1, (char) 29550).intern(), -1);
                f1340.put(m997(179, 1, (char) 8322).intern(), -1);
                int i2 = f1337 + 61;
                f1338 = i2 % 128;
                if (i2 % 2 == 0) {
                }
            } catch (JSONException e) {
            }
        }
        return f1340;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0056. Please report as an issue. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static synchronized void m989(Activity activity) {
        synchronized (bq.class) {
            try {
                int i = f1337 + 9;
                f1338 = i % 128;
                if (i % 2 == 0) {
                }
                if (activity != null) {
                    try {
                        JSONObject jSONObjectM1002 = m1002();
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                        jSONObjectM1002.put(m997(178, 1, (char) 29550).intern(), displayMetrics.widthPixels);
                        jSONObjectM1002.put(m997(179, 1, (char) 8322).intern(), displayMetrics.heightPixels);
                        int i2 = f1338 + 41;
                        f1337 = i2 % 128;
                        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                        }
                    } catch (Exception e) {
                        LogUtils.LogError(m997(10, 18, (char) 18304).intern(), m997(180, 25, (char) 5467).intern(), e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x00c4. Please report as an issue. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m990(Context context, JSONObject jSONObject) {
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService(m997(205, 8, (char) 29929).intern());
            switch (bp.m982(context, m997(213, 39, (char) 0).intern()) ? ':' : 'R') {
                case ':':
                    int i = f1337 + 7;
                    f1338 = i % 128;
                    if (i % 2 == 0) {
                    }
                    Location lastKnownLocation = locationManager.getLastKnownLocation(m997(252, 7, (char) 0).intern());
                    if (lastKnownLocation != null) {
                        String strIntern = m997(259, 4, (char) 0).intern();
                        String strIntern2 = m997(294, 1, (char) 34769).intern();
                        jSONObject.put(strIntern, new StringBuilder().append(lastKnownLocation.getLatitude()).append(strIntern2).append(lastKnownLocation.getLongitude()).append(strIntern2).append(lastKnownLocation.getAccuracy()).append(strIntern2).append(lastKnownLocation.getAltitude()).append(strIntern2).append(lastKnownLocation.getSpeed()).append(strIntern2).append(lastKnownLocation.getBearing()).toString());
                        int i2 = f1337 + 79;
                        f1338 = i2 % 128;
                        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
        } catch (Exception e) {
            LogUtils.LogError(m997(10, 18, (char) 18304).intern(), new StringBuilder().append(m997(263, 31, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        LogUtils.LogError(m997(10, 18, (char) 18304).intern(), new StringBuilder().append(m997(263, 31, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0085. Please report as an issue. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static void m995(Context context, JSONObject jSONObject) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(m997(295, 8, (char) 0).intern());
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            jSONObject.put(m997(303, 4, (char) 62700).intern(), memoryInfo.availMem / 1048576);
            jSONObject.put(m997(307, 4, (char) 0).intern(), memoryInfo.threshold / 1048576);
            switch (memoryInfo.lowMemory ? (char) 0 : '2') {
                case 0:
                    int i = f1338 + 83;
                    f1337 = i % 128;
                    if (i % 2 != 0) {
                    }
                    jSONObject.put(m997(FetchService.ACTION_PAUSE, 4, (char) 0).intern(), memoryInfo.lowMemory);
                    break;
            }
            if (Build.VERSION.SDK_INT >= 16) {
                int i2 = f1338 + 19;
                f1337 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                jSONObject.put(m997(FetchService.ACTION_PROCESS_PENDING, 4, (char) 0).intern(), memoryInfo.totalMem / 1048576);
                int i3 = f1337 + 65;
                f1338 = i3 % 128;
                switch (i3 % 2 == 0 ? '5' : (char) 24) {
                }
            }
            int i4 = f1338 + 23;
            f1337 = i4 % 128;
            if (i4 % 2 != 0) {
                Object obj = null;
                super.hashCode();
            }
        } catch (Throwable th) {
            LogUtils.LogError(m997(10, 18, (char) 18304).intern(), new StringBuilder().append(m997(FetchService.ACTION_REMOVE_ALL, 28, (char) 41496).intern()).append(th.getLocalizedMessage()).toString());
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m1000(bm bmVar, t tVar, JSONObject jSONObject) {
        int i = f1337 + 55;
        f1338 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            long totalRxBytes = TrafficStats.getTotalRxBytes();
            int iM1238 = tVar.m1238();
            long j = 0;
            switch (iM1238 != -1 ? (char) 23 : (char) 25) {
                case 23:
                    int i2 = f1337 + 43;
                    f1338 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    long uidRxBytes = TrafficStats.getUidRxBytes(iM1238);
                    int i3 = f1337 + 93;
                    f1338 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    j = uidRxBytes;
                    break;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put(m997(347, 3, (char) 0).intern(), m992());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (totalRxBytes != -1) {
                long totalRxBytes2 = TrafficStats.getTotalRxBytes();
                jSONObject.put(m997(350, 4, (char) 36544).intern(), Math.round((totalRxBytes2 - totalRxBytes) * (1000.0f / (jCurrentTimeMillis2 - jCurrentTimeMillis))));
                jSONObject.put(m997(354, 4, (char) 14575).intern(), totalRxBytes2);
            }
            if (iM1238 != -1) {
                switch (j != -1 ? (char) 0 : (char) 1) {
                    case 1:
                        break;
                    default:
                        int i4 = f1337 + 31;
                        f1338 = i4 % 128;
                        if (i4 % 2 == 0) {
                        }
                        long uidRxBytes2 = TrafficStats.getUidRxBytes(iM1238);
                        jSONObject.put(m997(358, 4, (char) 0).intern(), Math.round((uidRxBytes2 - j) * (1000.0f / (jCurrentTimeMillis2 - jCurrentTimeMillis))));
                        jSONObject.put(m997(362, 4, (char) 52671).intern(), uidRxBytes2);
                        break;
                }
            }
            jSONObject.put(m997(366, 4, (char) 30256).intern(), bmVar.m969());
        } catch (Throwable th) {
            LogUtils.LogError(m997(10, 18, (char) 18304).intern(), m997(370, 35, (char) 0).intern(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0105  */
    /* JADX WARN: Code duplicated, block: B:16:0x010b  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int m992() {
        int i;
        try {
            RandomAccessFile randomAccessFileRandomAccessFileCtor = SoomlaFilesBridge.randomAccessFileCtor(m997(IronSourceConstants.BANNER_AD_OPENED, 10, (char) 0).intern(), m997(415, 1, (char) 39773).intern());
            String[] strArrSplit = randomAccessFileRandomAccessFileCtor.readLine().split(m997(416, 1, (char) 0).intern());
            long j = Long.parseLong(strArrSplit[5]);
            long j2 = Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[4]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[7]) + Long.parseLong(strArrSplit[8]);
            try {
                Thread.sleep(100L);
            } catch (Exception e) {
            }
            randomAccessFileRandomAccessFileCtor.seek(0L);
            String line = randomAccessFileRandomAccessFileCtor.readLine();
            randomAccessFileRandomAccessFileCtor.close();
            String[] strArrSplit2 = line.split(m997(416, 1, (char) 0).intern());
            long j3 = Long.parseLong(strArrSplit2[5]);
            long j4 = Long.parseLong(strArrSplit2[2]) + Long.parseLong(strArrSplit2[3]) + Long.parseLong(strArrSplit2[4]) + Long.parseLong(strArrSplit2[6]) + Long.parseLong(strArrSplit2[7]) + Long.parseLong(strArrSplit2[8]);
            return Math.round(((j4 - j2) / ((j3 + j4) - (j + j2))) * 100.0f);
        } catch (FileNotFoundException e2) {
            i = f1338 + 87;
            f1337 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    int i2 = 90 / 0;
                    return -1;
                default:
                    return -1;
            }
        } catch (Throwable th) {
            LogUtils.LogError(m997(10, 18, (char) 18304).intern(), m997(IronSourceConstants.BANNER_RELOADED_AD_READY, 23, (char) 0).intern(), th);
            i = f1338 + 87;
            f1337 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    int i3 = 90 / 0;
                    return -1;
                default:
                    return -1;
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static void m1005(JSONObject jSONObject) {
        synchronized (bt.class) {
            if (f1339 != null) {
                br.m1014(jSONObject, f1339);
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m999(Context context, JSONObject jSONObject, boolean z) {
        int i = f1338 + 55;
        f1337 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(m997(440, 12, (char) 0).intern());
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(m997(452, 5, (char) 62598).intern());
            NetworkInfo networkInfoConnectivityManagerGetNetworkInfo = SoomlaNetworkBridge.connectivityManagerGetNetworkInfo(connectivityManager, 0);
            switch (networkInfoConnectivityManagerGetNetworkInfo != null ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    jSONObject.put(m997(457, 4, (char) 0).intern(), networkInfoConnectivityManagerGetNetworkInfo.getState());
                    if (networkInfoConnectivityManagerGetNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        jSONObject.put(m997(461, 5, (char) 24499).intern(), networkInfoConnectivityManagerGetNetworkInfo.getType());
                        jSONObject.put(m997(466, 4, (char) 38289).intern(), networkInfoConnectivityManagerGetNetworkInfo.getTypeName());
                        jSONObject.put(m997(470, 5, (char) 0).intern(), networkInfoConnectivityManagerGetNetworkInfo.getSubtype());
                        jSONObject.put(m997(475, 4, (char) 0).intern(), networkInfoConnectivityManagerGetNetworkInfo.getSubtypeName());
                        jSONObject.put(m997(479, 4, (char) 0).intern(), telephonyManager.getNetworkOperator());
                        jSONObject.put(m997(483, 4, (char) 35802).intern(), telephonyManager.getNetworkOperatorName());
                        jSONObject.put(m997(487, 4, (char) 54505).intern(), telephonyManager.getNetworkCountryIso());
                        switch (z ? '-' : '6') {
                            case '6':
                                break;
                            default:
                                int i2 = f1337 + 85;
                                f1338 = i2 % 128;
                                switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                                    case 1:
                                        jSONObject.put(m997(491, 4, (char) 0).intern(), telephonyManager.getSimOperator());
                                        jSONObject.put(m997(495, 4, (char) 0).intern(), telephonyManager.getSimOperatorName());
                                        break;
                                    default:
                                        jSONObject.put(m997(24575, 4, (char) 0).intern(), telephonyManager.getSimOperator());
                                        jSONObject.put(m997(23104, 5, (char) 0).intern(), telephonyManager.getSimOperatorName());
                                        break;
                                }
                                break;
                        }
                    }
                    break;
            }
            if (!bp.m982(context, m997(499, 41, (char) 0).intern())) {
                int i3 = f1338 + 23;
                f1337 = i3 % 128;
                if (i3 % 2 != 0) {
                }
                if (!bp.m982(context, m997(213, 39, (char) 0).intern())) {
                    return;
                }
            }
            jSONObject.put(m997(InterstitialFinder.c, 4, (char) 6346).intern(), telephonyManager.getCellLocation());
        } catch (Exception e) {
            LogUtils.LogError(m997(10, 18, (char) 18304).intern(), m997(544, 33, (char) 0).intern(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:39:0x0116 A[Catch: Exception -> 0x0123, TRY_LEAVE, TryCatch #0 {Exception -> 0x0123, blocks: (B:3:0x0008, B:10:0x002c, B:12:0x005b, B:15:0x0075, B:17:0x0079, B:19:0x00a5, B:21:0x00ab, B:26:0x00d1, B:33:0x00f1, B:39:0x0116, B:34:0x00fd, B:37:0x0112), top: B:47:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0147  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static void m1003(Context context, JSONObject jSONObject) {
        Object objSubstring;
        int i;
        char c;
        try {
            switch (bp.m982(context, m997(577, 36, (char) 665).intern()) ? ']' : 'R') {
                case 'R':
                    return;
                default:
                    int i2 = f1338 + 11;
                    f1337 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    WifiInfo connectionInfo = ((WifiManager) context.getSystemService(m997(613, 4, (char) 20766).intern())).getConnectionInfo();
                    jSONObject.put(m997(617, 4, (char) 48745).intern(), connectionInfo.getSupplicantState());
                    if (connectionInfo.getSupplicantState() == SupplicantState.COMPLETED) {
                        String strIntern = m997(621, 4, (char) 57933).intern();
                        String ssid = connectionInfo.getSSID();
                        switch (!TextUtils.isEmpty(ssid) ? (char) 26 : 'F') {
                            case 26:
                                if (ssid.length() > 1 && ssid.startsWith(m997(726, 1, (char) 35183).intern())) {
                                    int i3 = f1338 + 43;
                                    f1337 = i3 % 128;
                                    if (i3 % 2 == 0) {
                                        switch (ssid.endsWith(m997(726, 1, (char) 35183).intern()) ? (char) 1 : (char) 0) {
                                            case 0:
                                                objSubstring = ssid;
                                                break;
                                            default:
                                                i = f1337 + 61;
                                                f1338 = i % 128;
                                                if (i % 2 == 0) {
                                                    c = 'A';
                                                } else {
                                                    c = 29;
                                                }
                                                switch (c) {
                                                    case 29:
                                                        objSubstring = ssid.substring(1, ssid.length() - 1);
                                                        break;
                                                    default:
                                                        objSubstring = ssid.substring(0, ssid.length() / 0);
                                                        break;
                                                }
                                                break;
                                        }
                                    } else if (!ssid.endsWith(m997(6471, 0, (char) 35183).intern())) {
                                        objSubstring = ssid;
                                        break;
                                    } else {
                                        i = f1337 + 61;
                                        f1338 = i % 128;
                                        if (i % 2 == 0) {
                                            c = 'A';
                                        } else {
                                            c = 29;
                                        }
                                        switch (c) {
                                            case 29:
                                                objSubstring = ssid.substring(1, ssid.length() - 1);
                                                break;
                                            default:
                                                objSubstring = ssid.substring(0, ssid.length() / 0);
                                                break;
                                        }
                                    }
                                } else {
                                    objSubstring = ssid;
                                    break;
                                }
                                break;
                            default:
                                objSubstring = ssid;
                                break;
                        }
                        jSONObject.put(strIntern, objSubstring);
                        jSONObject.put(m997(625, 4, (char) 49457).intern(), connectionInfo.getRssi());
                        jSONObject.put(m997(629, 4, (char) 0).intern(), connectionInfo.getLinkSpeed());
                        return;
                    }
                    return;
            }
        } catch (Exception e) {
            LogUtils.LogError(m997(10, 18, (char) 18304).intern(), m997(633, 31, (char) 0).intern(), e);
        }
        LogUtils.LogError(m997(10, 18, (char) 18304).intern(), m997(633, 31, (char) 0).intern(), e);
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static void m1004(Intent intent) {
        synchronized (bt.class) {
            f1339 = new JSONObject();
            try {
                f1339.put(m997(664, 4, (char) 61820).intern(), safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, m997(668, 7, (char) 24560).intern(), -1));
                f1339.put(m997(685, 4, (char) 0).intern(), Math.round((safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, m997(675, 5, (char) 0).intern(), -1) * 100.0f) / safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, m997(680, 5, (char) 0).intern(), -1)));
            } catch (Exception e) {
                LogUtils.LogDebug(m997(10, 18, (char) 18304).intern(), new StringBuilder().append(m997(689, 37, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0085 A[Catch: all -> 0x00b5, FALL_THROUGH, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x000a, B:8:0x000d, B:10:0x0019, B:13:0x0031, B:14:0x0034, B:16:0x0040, B:18:0x0050, B:20:0x005c, B:21:0x005f, B:26:0x0089, B:25:0x0085), top: B:34:0x0005 }] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static synchronized String m987(Context context) {
        String str;
        synchronized (bq.class) {
            switch (f1343 == null ? (char) 0 : (char) 1) {
                default:
                    int i = f1337 + 97;
                    f1338 = i % 128;
                    if (i % 2 == 0) {
                    }
                    String country = context.getResources().getConfiguration().locale.getCountry();
                    f1343 = country;
                    switch (TextUtils.isEmpty(country) ? '=' : (char) 30) {
                        default:
                            int i2 = f1337 + 39;
                            f1338 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            String strM988 = m988(context, m1001(context));
                            f1343 = strM988;
                            if (TextUtils.isEmpty(strM988)) {
                                int i3 = f1337 + 63;
                                f1338 = i3 % 128;
                                switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                                    case 0:
                                        f1343 = null;
                                        LogUtils.LogWarning(m997(63, 27, (char) 18304).intern(), m997(27320, 17, (char) 0).intern());
                                        str = "";
                                        break;
                                    default:
                                        f1343 = null;
                                        LogUtils.LogWarning(m997(10, 18, (char) 18304).intern(), m997(727, 24, (char) 0).intern());
                                        str = "";
                                        break;
                                }
                            }
                        case 30:
                            str = f1343;
                            break;
                    }
                case 1:
                    str = f1343;
                    break;
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[Catch: IOException -> 0x006a, TRY_LEAVE, TryCatch #0 {IOException -> 0x006a, blocks: (B:9:0x0025, B:18:0x004a, B:20:0x0050, B:27:0x008a), top: B:35:0x0025 }] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m988(Context context, Location location) {
        String countryCode;
        int i;
        int i2 = f1337 + 67;
        f1338 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        if (location == null) {
            int i3 = f1337 + 77;
            f1338 = i3 % 128;
            if (i3 % 2 == 0) {
            }
            return null;
        }
        try {
            List<Address> fromLocation = new Geocoder(context).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
            switch (fromLocation != null ? (char) 31 : 'V') {
                case 31:
                    int i4 = f1338 + 37;
                    f1337 = i4 % 128;
                    switch (i4 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 1:
                            int size = fromLocation.size();
                            Object obj = null;
                            super.hashCode();
                            switch (size > 0 ? (char) 31 : (char) 22) {
                                case 22:
                                    break;
                                default:
                                    countryCode = fromLocation.get(0).getCountryCode();
                                    i = f1337 + 3;
                                    f1338 = i % 128;
                                    if (i % 2 == 0) {
                                    }
                                    break;
                            }
                            break;
                        default:
                            if (fromLocation.size() <= 0) {
                                countryCode = null;
                                break;
                            } else {
                                countryCode = fromLocation.get(0).getCountryCode();
                                i = f1337 + 3;
                                f1338 = i % 128;
                                if (i % 2 == 0) {
                                }
                            }
                            break;
                    }
                default:
                    countryCode = null;
                    break;
            }
        } catch (IOException e) {
            LogUtils.LogError(m997(10, 18, (char) 18304).intern(), m997(751, 51, (char) 0).intern(), e);
            countryCode = null;
        }
        return countryCode;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e A[Catch: Exception -> 0x006a, TRY_LEAVE, TryCatch #0 {Exception -> 0x006a, blocks: (B:3:0x0007, B:7:0x002a, B:9:0x0030, B:14:0x004a, B:16:0x004e), top: B:37:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x005e A[DONT_GENERATE, SYNTHETIC] */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static Location m1001(Context context) {
        char c;
        Object[] objArr = null;
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService(m997(205, 8, (char) 29929).intern());
            Iterator<String> it = locationManager.getAllProviders().iterator();
            int i = f1337 + 69;
            f1338 = i % 128;
            if (i % 2 == 0) {
            }
            Location location = null;
            while (it.hasNext()) {
                Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
                if (lastKnownLocation != null) {
                    int i2 = f1338 + 97;
                    f1337 = i2 % 128;
                    if (i2 % 2 == 0) {
                        switch (location != null ? '@' : (char) 22) {
                            case 22:
                                break;
                            default:
                                if (location.getTime() < lastKnownLocation.getTime()) {
                                    c = 1;
                                } else {
                                    c = 0;
                                }
                                switch (c) {
                                    case 0:
                                        lastKnownLocation = location;
                                        break;
                                }
                                break;
                        }
                    } else {
                        int i3 = 57 / 0;
                        if (location != null) {
                            if (location.getTime() < lastKnownLocation.getTime()) {
                                c = 1;
                            } else {
                                c = 0;
                            }
                            switch (c) {
                                case 0:
                                    lastKnownLocation = location;
                                    break;
                            }
                        }
                    }
                } else {
                    lastKnownLocation = location;
                }
                location = lastKnownLocation;
            }
            int i4 = f1337 + 51;
            f1338 = i4 % 128;
            if (i4 % 2 != 0) {
                return location;
            }
            int length = objArr.length;
            return location;
        } catch (Exception e) {
            return null;
        }
    }

    static void safedk_bq_clinit_4aac554f61cc5654da10fc8f131cfff0() {
        f1337 = 0;
        f1338 = 1;
        f1344 = 3320704291022302534L;
        char[] cArr = new char[802];
        ByteBuffer.wrap("\u0000aí(ÚèÇ µw¢7\u008fÀ|µjYW\u0012GÓª\u0089\u009dC\u0080\u001fòÔå\u009fÈ\u0004;.-Õ\u0010\u0080\u0003UuáX\u00adK[¾  ó\u0093\u008c\u0086U\u0000Cí)ÚùÇ¾µ|¢0\u008f\u0083|\u009ej\u0010W\u0010DÙ2v\u001f+\fæùôç[Ô.Áâ®¾\u009c}\u00891vúd[Q\u0003>Ô\u0000uí(ÚçÇ¼µw¢)\u008fÊ\u0000Tí4ÚõÇ»µv¢9\u008f\u0084|\u009ej_WVDÚ2g\u001f<\fíù¼ç:Ô\u0001ÁÂ®\u009a\u009cW\u0089\nvÊdmQ9>ù+¸\u0019{\u0006BóÁà\u008aÎ\u0014»\r¨©\u0096r\u0083$pý]\u00adKj8D%í\u0012 \u0000eí\\Ú«Èfµ:¢ñ\u008f½}Rj\u0007WØD\u00972\\\u001fP\fêú$\u0000Cí)ÚùÇ¾µ|¢0\u008f\u0083|\u009ej\u0010W\u0010DÙ2v\u001f+\fæùôç[Ô\u0004ÁÐ®\u0089\u009c@\u0089\fv×dwQ#>þ+±\u0019<\u0006+óÌàÀÎ\u0014»<¨¡\u0096j\u0083 pû]¶Ky8D%È\u0012\u0091\u0000Uí\u0017ÚâÈ|µ!¢´\u008f\u009b}nj\"WþD½2q\u001f:\f\u009búCç\u0014Ô¸\u0000sí/ÚöÇ·s\u0019 ê\u0015\u001eøoÏ¥Òæ 1·%\u009a\u008ciÔ\u007f\u001fBYQ\u008e'7\nt\u0019õìüò\"ÁIÔ\u0098»Ò\u0089\u0007\u009c\u0003c\u0096q6Dk+®t\u0085\u0099À®\u0006³ZÁ\u0085ÖÞû\"\bm\u0000aí(ÚèÇ µw¢7\u008fÀ|Äj@W\u0013DÎ2o\u001f!\fýù§çsÔ\u000fÁÈ®Â\u009cs\u0089;výdAQ\u0019>Ã+\u0089\u0019Z\u0006+óæà«Îk»6¨\u008f\u0096E\u0083\rpÆ]\u0091KQ8*\u0000pí'ÚÿÇ¡µq¢(\u008fÁ\u0000lí)ÚïÇ¢\u0000Eí4ÚþÇ½µj¢~\u008fÅ|\u008ejTW\u001fDÒ2e\u001fh\fâù»çyÔ\u0001ÁÒ®\u0085\u009c]\u0089\u0016v\u009edpQ%>°+¼\u0019o\u0006\róÆàÔÎ\u0014\u0087ý\u0000aí%ÚøÇ»µn¢7\u008fÐ|\u0093ô\u0081\u0019Ç.\u00013H\u0000mí+ÚøÇº\u0000mí+ÚàÇ¥\u0000mí+ÚøÇ¦¢]O,xæe¥\u0017r\u0000f-ÛÞ\u0097È\\õ\u001aæÍ\u0090t½7®¶[¡Egv\u0015cÑ\f\u0086>S+@ÔÓÆoó3\u009cï\u0089«»>¤Z\u0000cí6Úù\u008e®cñT?Ib8\u0081ÕÞâ\u0011ÿE\u0000gí6ÚÿÇ¢ÍØ \u0089\u0017A\n\u0015v^\u009b\u0001¬Ý±\u0094\u0000Eí4ÚþÇ½µj¢~\u008fÃ|\u008fjDW\u0002DÕ2l\u001f/\f®ù·çjÔ\u0015Á\u0086®\u008d\u009c\\\u0089\u001cv\u009edjQ/>ä+¡\u0019s\u0006\u0010óÃàÎÎA»\t¨¡\u0096a\u0083)\u0000/í6ÚþÇ½µ{¢q\u008f×|\u009ejQW\u0002\u009b/\u0000 \u0000Eí4ÚþÇ½µj¢~\u008fÃ|\u008fjDW\u0002DÕ2l\u001f/\f®ù·çjÔ\u0015Á\u0086®\u0099\u009cA\u0089\u0019vÙda\u0000cí)ÚâÇ¼µ}¢=\u008fÐ|\u0083jFW\u001fDÈ2{ôö\u0019¨.e3:Aû\u0000mí$ÚÿÇ¦_Þ²\u0097\u0085K\u0098\u0011êÂ\u0095üxµOiR3\u0000mí$ÚÿÇ¢µq\u0000mí$ÚÿÇ¢\u0000mí$ÚâÇ½\u008b·fþQ9LfÔ\u00849Í\u000e\u0006\u0013X\u0000mí$ÚÿÇ½\u0000mí$ÚÿÇ¼\u0000aí(ÚèÇ µw¢7\u008fÀ|Äj@W\u0013DÎ2o\u001f!\fýù§çsÔ\u000fÁÈ®Â\u009cs\u0089;výdAQ\u0019>Ã+\u0089\u0019_\u0006-óéà¼Îg»?¨\u009f\u0096J\u0083\u0003pÑ]\u0099KJ8-%å\u0012¾\u0018§õîÂ%ßt\u0000Eí4ÚþÇ½µj¢~\u008fÅ|\u008ejTW\u001fDÒ2e\u001fh\fãù»çxÔ\tÁÊ®\u0089\u009c\u0012\u0089\u0011vÐdbQ%>°+¢\u0019s\u0006BóÍà\u0098ÎQ»\u0014¨´\u0002øï±ØqÅ9·î ®\u008dY~]hÙU\u008aFW0ö\u001d¸\u000edû>åêÖ\u0096ÃQ¬[\u009eê\u008b¢tdfØS\u0080<Z)\u0010\u001bÒ\u0004²ñwâ>Ìò¹°ª\r\u0094Þ\u0081\u0081rNQi¼1\u008bô\u0096¥¾\u001eSId\u0096yÏâ:\u000fm8¨%ûÁF,\u0011\u001bÏ\u0006\u0090\u0000wí ÚÿÇ¢\u0000Eí4ÚþÇ½µj¢~\u008fÅ|\u008ejTW\u001fDÒ2e\u001fh\fùù½ç|Ô\tÁ\u0086®\u0085\u009c\\\u0089\u001evÑd$Q>>ÿ+ö\u0019y\u0006\u0014óÍà\u0080Î@ñ\u001e\u001cN+\u00806Â_\u0080²Ú\u0085\t\u0098Eê\u008fýËÐ0\u0000lí#ÚúÇ·µt\u0000sí%ÚíÇ¾µ}\u0000bí2ÚàÇ¤\u0000Eí4ÚþÇ½µj¢~\u008fÅ|\u008ejTW\u001fDÒ2e\u001fh\fìùµçnÔ\u0014ÁÃ®\u009e\u009cK\u0089XvÒdaQ<>õ+º\u0019o\u0006BóÜà\u0081Î\u0014»\u0010¨³\u0096i\u0083\"p¨]ø\u0089M\u0000Cí'ÚâÇ¼µw¢*\u008f\u0084|\u008djUW\u0002D\u009c2a\u001f'\fûùºçnÔ\u0012Áß®Ì\u009cQ\u0089\u0017vÚdaQd\u0000Eí>ÚïÇ·µh¢*\u008fÍ|\u0085j^WVDÓ2a\u001f+\fûù¦çiÔ@ÁÑ®\u0084\u009cW\u0089\u0016v\u009edcQ/>ä+¢\u0019u\u0006\fóÏàÎÎW»\u0015¨µ\u0096h\u00838pà]¡K>8\u0002%Ø\u0012\u009f\u0000[í\\Ú®Ègµ-¢õ\u008f®}Ij\tWÂ".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 802);
        f1345 = cArr;
        f1342 = null;
        f1341 = null;
        f1343 = null;
        f1340 = null;
        int i = f1338 + 19;
        f1337 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Switch 'out' block B:7:0x0015 for B:9:0x0019 already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static java.lang.String m997(int r8, int r9, char r10) {
        /*
            r1 = 1
            r2 = 0
            int r0 = com.soomla.traceback.i.bq.f1338
            int r0 = r0 + 93
            int r3 = r0 % 128
            com.soomla.traceback.i.bq.f1337 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L4b
            r0 = r1
        Lf:
            switch(r0) {
                case 1: goto L43;
                default: goto L12;
            }
        L12:
            char[] r0 = new char[r9]
            r3 = r0
        L15:
            if (r2 >= r9) goto L48
            r0 = 16
        L19:
            switch(r0) {
                case 16: goto L22;
                default: goto L1c;
            }
        L1c:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            return r0
        L22:
            char[] r0 = com.soomla.traceback.i.bq.f1345
            int r1 = r8 + r2
            char r0 = r0[r1]
            long r0 = (long) r0
            long r4 = (long) r2
            long r6 = com.soomla.traceback.i.bq.f1344
            long r4 = r4 * r6
            long r0 = r0 ^ r4
            long r4 = (long) r10
            long r0 = r0 ^ r4
            int r0 = (int) r0
            char r0 = (char) r0
            r3[r2] = r0
            int r2 = r2 + 1
            int r0 = com.soomla.traceback.i.bq.f1338
            int r0 = r0 + 125
            int r1 = r0 % 128
            com.soomla.traceback.i.bq.f1337 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L15
            goto L15
        L43:
            char[] r0 = new char[r9]
            r2 = r1
            r3 = r0
            goto L15
        L48:
            r0 = 27
            goto L19
        L4b:
            r0 = r2
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.bq.m997(int, int, char):java.lang.String");
    }
}
