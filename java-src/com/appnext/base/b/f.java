package com.appnext.base.b;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.support.annotation.RequiresApi;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextFilesBridge;
import com.safedk.android.internal.partials.AppNextNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    public static final String TAG = null;
    static final /* synthetic */ boolean jS = false;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/b/f;-><clinit>()V");
            safedk_f_clinit_7d6bd7aa1efdfe83c1d00cd9a518dae2();
            startTimeStats.stopMeasure("Lcom/appnext/base/b/f;-><clinit>()V");
        }
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    static void safedk_f_clinit_7d6bd7aa1efdfe83c1d00cd9a518dae2() {
        jS = !f.class.desiredAssertionStatus();
        TAG = f.class.getSimpleName();
    }

    public static String cA() {
        return Build.VERSION.RELEASE;
    }

    public static String cB() {
        return Locale.getDefault().getLanguage();
    }

    public static String h(Context context) {
        String networkOperatorName;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager.getSimState() == 5 && !telephonyManager.getSimOperatorName().isEmpty()) {
                networkOperatorName = telephonyManager.getSimOperatorName();
            } else {
                networkOperatorName = !telephonyManager.getNetworkOperatorName().isEmpty() ? telephonyManager.getNetworkOperatorName() : null;
            }
            return networkOperatorName;
        } catch (Throwable th) {
            return null;
        }
    }

    public static long aw(String str) {
        if (!g(d.getContext(), "android.permission.READ_EXTERNAL_STORAGE") || TextUtils.isEmpty(str)) {
            return -1L;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            return ay(str);
        }
        return ax(str);
    }

    private static long ax(String str) {
        long blockCount = 0;
        if (g(d.getContext(), "android.permission.READ_EXTERNAL_STORAGE") && !TextUtils.isEmpty(str)) {
            try {
                if ("isfs".equalsIgnoreCase(str)) {
                    StatFs statFs = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getDataDirectory()));
                    return (((long) statFs.getBlockSize()) * ((long) statFs.getFreeBlocks())) / 1048576;
                }
                if ("iss".equalsIgnoreCase(str)) {
                    StatFs statFs2 = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getDataDirectory()));
                    return (long) c((((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize())) / 1048576);
                }
                if ("esfs".equalsIgnoreCase(str)) {
                    if (!g(d.getContext(), "android.permission.READ_EXTERNAL_STORAGE")) {
                        return 0L;
                    }
                    StatFs statFs3 = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()));
                    return (((long) statFs3.getBlockSize()) * ((long) statFs3.getFreeBlocks())) / 1048576;
                }
                if ("ess".equalsIgnoreCase(str)) {
                    if (g(d.getContext(), "android.permission.READ_EXTERNAL_STORAGE")) {
                        StatFs statFs4 = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()));
                        blockCount = (((long) statFs4.getBlockCount()) * ((long) statFs4.getBlockSize())) / 1048576;
                    }
                    return (long) c(blockCount);
                }
                if ("isfp".equalsIgnoreCase(str)) {
                    StatFs statFs5 = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getDataDirectory()));
                    return Math.round((((((long) statFs5.getFreeBlocks()) * ((long) statFs5.getBlockSize())) / 1048576) / c(((long) (statFs5.getBlockCount() * statFs5.getBlockSize())) / 1048576)) * 100.0d);
                }
                if ("esfp".equalsIgnoreCase(str) && g(d.getContext(), "android.permission.READ_EXTERNAL_STORAGE")) {
                    StatFs statFs6 = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()));
                    return Math.round((((((long) statFs6.getFreeBlocks()) * ((long) statFs6.getBlockSize())) / 1048576) / c((((long) statFs6.getBlockCount()) * ((long) statFs6.getBlockSize())) / 1048576)) * 100.0d);
                }
                return -1L;
            } catch (Throwable th) {
                l.n(TAG, th.toString());
                return -1L;
            }
        }
        return -1L;
    }

    @RequiresApi(api = 18)
    private static long ay(String str) {
        long blockCountLong = 0;
        if (g(d.getContext(), "android.permission.READ_EXTERNAL_STORAGE") && !TextUtils.isEmpty(str)) {
            try {
                if ("isfs".equalsIgnoreCase(str)) {
                    StatFs statFs = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getDataDirectory()));
                    return (statFs.getBlockSizeLong() * statFs.getFreeBlocksLong()) / 1048576;
                }
                if ("iss".equalsIgnoreCase(str)) {
                    StatFs statFs2 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                    return (long) c((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576);
                }
                if ("esfs".equalsIgnoreCase(str)) {
                    if (!g(d.getContext(), "android.permission.READ_EXTERNAL_STORAGE")) {
                        return 0L;
                    }
                    StatFs statFs3 = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()));
                    return (statFs3.getBlockSizeLong() * statFs3.getFreeBlocksLong()) / 1048576;
                }
                if ("ess".equalsIgnoreCase(str)) {
                    if (g(d.getContext(), "android.permission.READ_EXTERNAL_STORAGE")) {
                        StatFs statFs4 = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()));
                        blockCountLong = (statFs4.getBlockCountLong() * statFs4.getBlockSizeLong()) / 1048576;
                    }
                    return (long) c(blockCountLong);
                }
                if ("isfp".equalsIgnoreCase(str)) {
                    StatFs statFs5 = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getDataDirectory()));
                    return Math.round(((statFs5.getAvailableBlocksLong() * statFs5.getBlockSizeLong()) / c(statFs5.getBlockCountLong() * statFs5.getBlockSizeLong())) * 100.0d);
                }
                if ("esfp".equalsIgnoreCase(str) && g(d.getContext(), "android.permission.READ_EXTERNAL_STORAGE")) {
                    StatFs statFs6 = new StatFs(AppNextFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()));
                    return Math.round((((statFs6.getFreeBlocksLong() * statFs6.getBlockSizeLong()) / 1048576) / c((statFs6.getBlockCountLong() * statFs6.getBlockSizeLong()) / 1048576)) * 100.0d);
                }
                return -1L;
            } catch (Throwable th) {
                l.n(TAG, th.toString());
                return -1L;
            }
        }
        return -1L;
    }

    private static double c(long j) {
        int iLog = (int) (Math.log(j) / Math.log(2.0d));
        return Math.pow(2.0d, (double) iLog) == ((double) j) ? j : Math.pow(2.0d, iLog + 1);
    }

    public static int f(Context context, String str) {
        int streamVolume;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if ("dvolr".equalsIgnoreCase(str)) {
            streamVolume = audioManager.getStreamVolume(2);
        } else if ("dvolm".equalsIgnoreCase(str)) {
            streamVolume = audioManager.getStreamVolume(3);
        } else if ("dvola".equalsIgnoreCase(str)) {
            streamVolume = audioManager.getStreamVolume(4);
        } else if ("dvoln".equalsIgnoreCase(str)) {
            streamVolume = audioManager.getStreamVolume(5);
        } else {
            streamVolume = "dvolc".equalsIgnoreCase(str) ? audioManager.getStreamVolume(0) : 0;
        }
        return streamVolume;
    }

    public static boolean i(Context context) throws Settings.SettingNotFoundException {
        return Settings.Secure.getInt(context.getContentResolver(), "install_non_market_apps") == 1;
    }

    public static NetworkInfo j(Context context) {
        return AppNextNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
    }

    public static boolean k(Context context) {
        if (context == null) {
            return false;
        }
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (!jS && intentRegisterReceiver == null) {
            throw new AssertionError();
        }
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "plugged", -1);
        return iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 1 || iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 2 || iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 3;
    }

    public static boolean g(Context context, String str) {
        return (context == null || TextUtils.isEmpty(str) || context.checkPermission(str, Process.myPid(), Process.myUid()) != 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    public static String l(Context context) {
        String ssid;
        WifiInfo connectionInfo;
        if (!g(context, "android.permission.ACCESS_NETWORK_STATE") || !g(context, "android.permission.ACCESS_WIFI_STATE")) {
            ssid = "not connected";
        } else {
            try {
                connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
            } catch (Throwable th) {
                l.k(TAG, th.toString());
                connectionInfo = null;
            }
            if (connectionInfo == null || connectionInfo.getSupplicantState() != SupplicantState.COMPLETED) {
                ssid = "not connected";
            } else {
                ssid = connectionInfo.getSSID();
                if (TextUtils.isEmpty(ssid) || ssid.equalsIgnoreCase("<unknown ssid>")) {
                    ssid = "not connected";
                }
            }
        }
        return ssid.replace("\"", "");
    }
}
