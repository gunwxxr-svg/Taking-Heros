package com.unity3d.ads.device;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsFilesBridge;
import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.safedk.android.internal.partials.UnityAdsPackagemanagerBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.misc.Utilities;
import com.unity3d.ads.properties.ClientProperties;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class Device {
    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class MemoryInfoType {
        private static final /* synthetic */ MemoryInfoType[] $VALUES = null;
        public static final MemoryInfoType FREE_MEMORY = null;
        public static final MemoryInfoType TOTAL_MEMORY = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/device/Device$MemoryInfoType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/device/Device$MemoryInfoType;-><clinit>()V");
            safedk_Device$MemoryInfoType_clinit_68d558ec857750a0ee90ca24a6f45008();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/device/Device$MemoryInfoType;-><clinit>()V");
        }

        private MemoryInfoType(String str, int i) {
            super(str, i);
        }

        static void safedk_Device$MemoryInfoType_clinit_68d558ec857750a0ee90ca24a6f45008() {
            TOTAL_MEMORY = new MemoryInfoType("TOTAL_MEMORY", 0);
            FREE_MEMORY = new MemoryInfoType("FREE_MEMORY", 1);
            $VALUES = new MemoryInfoType[]{TOTAL_MEMORY, FREE_MEMORY};
        }

        public static MemoryInfoType valueOf(String name) {
            return (MemoryInfoType) Enum.valueOf(MemoryInfoType.class, name);
        }

        public static MemoryInfoType[] values() {
            return (MemoryInfoType[]) $VALUES.clone();
        }
    }

    public static int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    public static String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getManufacturer() {
        return Build.MANUFACTURER;
    }

    public static String getModel() {
        return Build.MODEL;
    }

    public static int getScreenLayout() {
        if (ClientProperties.getApplicationContext() != null) {
            return ClientProperties.getApplicationContext().getResources().getConfiguration().screenLayout;
        }
        return -1;
    }

    @SuppressLint({"DefaultLocale"})
    public static String getAndroidId() {
        try {
            String androidID = Settings.Secure.getString(ClientProperties.getApplicationContext().getContentResolver(), "android_id");
            return androidID;
        } catch (Exception e) {
            DeviceLog.exception("Problems fetching androidId", e);
            return null;
        }
    }

    public static String getAdvertisingTrackingId() {
        return AdvertisingId.getAdvertisingTrackingId();
    }

    public static boolean isLimitAdTrackingEnabled() {
        return AdvertisingId.getLimitedAdTracking();
    }

    public static boolean isUsingWifi() {
        ConnectivityManager mConnectivity;
        if (ClientProperties.getApplicationContext() == null || (mConnectivity = (ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity")) == null) {
            return false;
        }
        TelephonyManager mTelephony = (TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone");
        NetworkInfo info = UnityAdsNetworkBridge.connectivityManagerGetActiveNetworkInfo(mConnectivity);
        if (info == null || !mConnectivity.getBackgroundDataSetting() || !UnityAdsNetworkBridge.networkInfoIsConnected(UnityAdsNetworkBridge.connectivityManagerGetActiveNetworkInfo(mConnectivity)) || mTelephony == null) {
            return false;
        }
        int netType = info.getType();
        return netType == 1 && UnityAdsNetworkBridge.networkInfoIsConnected(info);
    }

    public static int getNetworkType() {
        if (ClientProperties.getApplicationContext() == null) {
            return -1;
        }
        TelephonyManager tm = (TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone");
        return tm.getNetworkType();
    }

    public static boolean getNetworkMetered() {
        ConnectivityManager mConnectivity;
        if (ClientProperties.getApplicationContext() == null || Build.VERSION.SDK_INT < 16 || (mConnectivity = (ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity")) == null) {
            return false;
        }
        return mConnectivity.isActiveNetworkMetered();
    }

    public static String getNetworkOperator() {
        if (ClientProperties.getApplicationContext() == null) {
            return "";
        }
        TelephonyManager tm = (TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone");
        return tm.getNetworkOperator();
    }

    public static String getNetworkOperatorName() {
        if (ClientProperties.getApplicationContext() == null) {
            return "";
        }
        TelephonyManager tm = (TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone");
        return tm.getNetworkOperatorName();
    }

    public static int getScreenDensity() {
        if (ClientProperties.getApplicationContext() != null) {
            return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().densityDpi;
        }
        return -1;
    }

    public static int getScreenWidth() {
        if (ClientProperties.getApplicationContext() != null) {
            return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
        }
        return -1;
    }

    public static int getScreenHeight() {
        if (ClientProperties.getApplicationContext() != null) {
            return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().heightPixels;
        }
        return -1;
    }

    public static boolean isActiveNetworkConnected() {
        ConnectivityManager cm;
        NetworkInfo activeNetwork;
        return (ClientProperties.getApplicationContext() == null || (cm = (ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity")) == null || (activeNetwork = UnityAdsNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm)) == null || !UnityAdsNetworkBridge.networkInfoIsConnected(activeNetwork)) ? false : true;
    }

    public static boolean isAppInstalled(String pkgname) {
        if (ClientProperties.getApplicationContext() == null) {
            return false;
        }
        PackageManager pm = ClientProperties.getApplicationContext().getPackageManager();
        try {
            PackageInfo pkgInfo = pm.getPackageInfo(pkgname, 0);
            return (pkgInfo == null || pkgInfo.packageName == null || !pkgname.equals(pkgInfo.packageName)) ? false : true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    public static List<Map<String, Object>> getInstalledPackages(boolean hash) {
        List<Map<String, Object>> returnList = new ArrayList<>();
        if (ClientProperties.getApplicationContext() != null) {
            PackageManager pm = ClientProperties.getApplicationContext().getPackageManager();
            for (PackageInfo pkg : UnityAdsPackagemanagerBridge.packageManagerGetInstalledPackages(pm, 0)) {
                HashMap<String, Object> packageEntry = new HashMap<>();
                if (hash) {
                    packageEntry.put("name", Utilities.Sha256(pkg.packageName));
                } else {
                    packageEntry.put("name", pkg.packageName);
                }
                if (pkg.firstInstallTime > 0) {
                    packageEntry.put("time", Long.valueOf(pkg.firstInstallTime));
                }
                String installer = pm.getInstallerPackageName(pkg.packageName);
                if (installer != null && !installer.isEmpty()) {
                    packageEntry.put(TapjoyConstants.TJC_INSTALLER, installer);
                }
                returnList.add(packageEntry);
            }
        }
        return returnList;
    }

    public static String getUniqueEventId() {
        return UUID.randomUUID().toString();
    }

    public static boolean isWiredHeadsetOn() {
        if (ClientProperties.getApplicationContext() == null) {
            return false;
        }
        AudioManager am = (AudioManager) ClientProperties.getApplicationContext().getSystemService("audio");
        return am.isWiredHeadsetOn();
    }

    public static String getSystemProperty(String propertyName, String defaultValue) {
        return defaultValue != null ? System.getProperty(propertyName, defaultValue) : System.getProperty(propertyName);
    }

    public static int getRingerMode() {
        if (ClientProperties.getApplicationContext() != null) {
            AudioManager am = (AudioManager) ClientProperties.getApplicationContext().getSystemService("audio");
            if (am != null) {
                return am.getRingerMode();
            }
            return -2;
        }
        return -1;
    }

    public static int getStreamVolume(int streamType) {
        if (ClientProperties.getApplicationContext() != null) {
            AudioManager am = (AudioManager) ClientProperties.getApplicationContext().getSystemService("audio");
            if (am != null) {
                return am.getStreamVolume(streamType);
            }
            return -2;
        }
        return -1;
    }

    public static int getStreamMaxVolume(int streamType) {
        if (ClientProperties.getApplicationContext() != null) {
            AudioManager am = (AudioManager) ClientProperties.getApplicationContext().getSystemService("audio");
            if (am != null) {
                return am.getStreamMaxVolume(streamType);
            }
            return -2;
        }
        return -1;
    }

    public static int getScreenBrightness() {
        if (ClientProperties.getApplicationContext() != null) {
            return Settings.System.getInt(ClientProperties.getApplicationContext().getContentResolver(), "screen_brightness", -1);
        }
        return -1;
    }

    public static long getFreeSpace(File file) {
        if (file == null || !UnityAdsFilesBridge.fileExists(file)) {
            return -1L;
        }
        return Math.round(file.getFreeSpace() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
    }

    public static long getTotalSpace(File file) {
        if (file == null || !UnityAdsFilesBridge.fileExists(file)) {
            return -1L;
        }
        return Math.round(file.getTotalSpace() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
    }

    public static float getBatteryLevel() {
        Intent i;
        if (ClientProperties.getApplicationContext() == null || (i = ClientProperties.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null) {
            return -1.0f;
        }
        int level = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(i, "level", -1);
        int scale = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(i, "scale", -1);
        return level / scale;
    }

    public static int getBatteryStatus() {
        Intent i;
        if (ClientProperties.getApplicationContext() == null || (i = ClientProperties.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null) {
            return -1;
        }
        return safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(i, "status", -1);
    }

    public static long getTotalMemory() {
        return getMemoryInfo(MemoryInfoType.TOTAL_MEMORY);
    }

    public static long getFreeMemory() {
        return getMemoryInfo(MemoryInfoType.FREE_MEMORY);
    }

    private static long getMemoryInfo(MemoryInfoType infoType) throws Throwable {
        int lineNumber = -1;
        switch (AnonymousClass1.$SwitchMap$com$unity3d$ads$device$Device$MemoryInfoType[infoType.ordinal()]) {
            case 1:
                lineNumber = 1;
                break;
            case 2:
                lineNumber = 2;
                break;
        }
        RandomAccessFile reader = null;
        String line = null;
        try {
            RandomAccessFile reader2 = UnityAdsFilesBridge.randomAccessFileCtor("/proc/meminfo", CampaignEx.JSON_KEY_AD_R);
            for (int i = 0; i < lineNumber; i++) {
                try {
                    line = reader2.readLine();
                } catch (IOException e) {
                    e = e;
                    reader = reader2;
                    DeviceLog.exception("Error while reading memory info: " + infoType, e);
                    try {
                        reader.close();
                    } catch (IOException e2) {
                        DeviceLog.exception("Error closing RandomAccessFile", e2);
                    }
                    return -1L;
                } catch (Throwable th) {
                    th = th;
                    reader = reader2;
                    try {
                        reader.close();
                    } catch (IOException e3) {
                        DeviceLog.exception("Error closing RandomAccessFile", e3);
                    }
                    throw th;
                }
            }
            long memoryValueFromString = getMemoryValueFromString(line);
            try {
                reader2.close();
            } catch (IOException e4) {
                DeviceLog.exception("Error closing RandomAccessFile", e4);
            }
            return memoryValueFromString;
        } catch (IOException e5) {
            e = e5;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.device.Device$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$ads$device$Device$MemoryInfoType = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/device/Device$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/device/Device$1;-><clinit>()V");
                safedk_Device$1_clinit_6c354a0f0d04f1025e7b41aef25ef6fb();
                startTimeStats.stopMeasure("Lcom/unity3d/ads/device/Device$1;-><clinit>()V");
            }
        }

        static void safedk_Device$1_clinit_6c354a0f0d04f1025e7b41aef25ef6fb() {
            $SwitchMap$com$unity3d$ads$device$Device$MemoryInfoType = new int[MemoryInfoType.values().length];
            try {
                $SwitchMap$com$unity3d$ads$device$Device$MemoryInfoType[MemoryInfoType.TOTAL_MEMORY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$unity3d$ads$device$Device$MemoryInfoType[MemoryInfoType.FREE_MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private static long getMemoryValueFromString(String memVal) {
        if (memVal == null) {
            return -1L;
        }
        Pattern p = Pattern.compile("(\\d+)");
        Matcher m = p.matcher(memVal);
        String value = "";
        while (m.find()) {
            value = m.group(1);
        }
        return Long.parseLong(value);
    }

    public static boolean isRooted() {
        try {
            return searchPathForBinary("su");
        } catch (Exception e) {
            DeviceLog.exception("Rooted check failed", e);
            return false;
        }
    }

    public static Boolean isAdbEnabled() {
        if (getApiLevel() < 17) {
            Boolean debugBridgeEnabled = oldAdbStatus();
            return debugBridgeEnabled;
        }
        Boolean debugBridgeEnabled2 = newAdbStatus();
        return debugBridgeEnabled2;
    }

    private static Boolean oldAdbStatus() {
        try {
            Boolean status = Boolean.valueOf(1 == Settings.Secure.getInt(ClientProperties.getApplicationContext().getContentResolver(), "adb_enabled", 0));
            return status;
        } catch (Exception e) {
            DeviceLog.exception("Problems fetching adb enabled status", e);
            return null;
        }
    }

    @TargetApi(17)
    private static Boolean newAdbStatus() {
        try {
            Boolean status = Boolean.valueOf(1 == Settings.Global.getInt(ClientProperties.getApplicationContext().getContentResolver(), "adb_enabled", 0));
            return status;
        } catch (Exception e) {
            DeviceLog.exception("Problems fetching adb enabled status", e);
            return null;
        }
    }

    private static boolean searchPathForBinary(String binary) {
        File[] pathDirFiles;
        String[] paths = System.getenv("PATH").split(":");
        for (String path : paths) {
            File pathDir = new File(path);
            if (UnityAdsFilesBridge.fileExists(pathDir) && pathDir.isDirectory() && (pathDirFiles = UnityAdsFilesBridge.fileListFiles(pathDir)) != null) {
                for (File fileInPath : pathDirFiles) {
                    if (UnityAdsFilesBridge.fileGetName(fileInPath).equals(binary)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String getGLVersion() {
        ActivityManager activityManager;
        ConfigurationInfo configurationInfo;
        if (ClientProperties.getApplicationContext() == null || (activityManager = (ActivityManager) ClientProperties.getApplicationContext().getSystemService("activity")) == null || (configurationInfo = activityManager.getDeviceConfigurationInfo()) == null) {
            return null;
        }
        return configurationInfo.getGlEsVersion();
    }

    public static String getApkDigest() throws Exception {
        String apkPath = ClientProperties.getApplicationContext().getPackageCodePath();
        InputStream inputStream = null;
        try {
            InputStream inputStream2 = UnityAdsFilesBridge.fileInputStreamCtor(new File(apkPath));
            try {
                String apkDigest = Utilities.Sha256(inputStream2);
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e) {
                    }
                }
                return apkDigest;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStream2;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String getCertificateFingerprint() {
        PackageManager pm = ClientProperties.getApplicationContext().getPackageManager();
        String pkgName = ClientProperties.getApplicationContext().getPackageName();
        try {
            PackageInfo pinfo = pm.getPackageInfo(pkgName, 64);
            Signature[] signatures = pinfo.signatures;
            if (signatures == null || signatures.length < 1) {
                return null;
            }
            CertificateFactory cf = CertificateFactory.getInstance("X.509");
            ByteArrayInputStream stream = new ByteArrayInputStream(signatures[0].toByteArray());
            X509Certificate cert = (X509Certificate) cf.generateCertificate(stream);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            byte[] publicKey = messageDigest.digest(cert.getEncoded());
            String fingerprint = Utilities.toHexString(publicKey);
            return fingerprint;
        } catch (Exception e) {
            DeviceLog.exception("Exception when signing certificate fingerprint", e);
            return null;
        }
    }

    public static String getBoard() {
        return Build.BOARD;
    }

    public static String getBootloader() {
        return Build.BOOTLOADER;
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    public static String getDevice() {
        return Build.DEVICE;
    }

    public static String getHardware() {
        return Build.HARDWARE;
    }

    public static String getHost() {
        return Build.HOST;
    }

    public static String getProduct() {
        return Build.PRODUCT;
    }

    public static String getFingerprint() {
        return Build.FINGERPRINT;
    }

    public static ArrayList<String> getSupportedAbis() {
        return getApiLevel() < 21 ? getOldAbiList() : getNewAbiList();
    }

    public static List<Sensor> getSensorList() {
        if (ClientProperties.getApplicationContext() == null) {
            return null;
        }
        SensorManager sensorManager = (SensorManager) ClientProperties.getApplicationContext().getSystemService("sensor");
        return sensorManager.getSensorList(-1);
    }

    public static boolean isUSBConnected() {
        Intent intent;
        if (ClientProperties.getApplicationContext() == null || (intent = ClientProperties.getApplicationContext().registerReceiver(null, new IntentFilter("android.hardware.usb.action.USB_STATE"))) == null) {
            return false;
        }
        return safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(intent, "connected", false);
    }

    public static long getCPUCount() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static long getUptime() {
        return SystemClock.uptimeMillis();
    }

    public static long getElapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    public static String getBuildId() {
        return Build.ID;
    }

    public static String getBuildVersionIncremental() {
        return Build.VERSION.INCREMENTAL;
    }

    private static ArrayList<String> getOldAbiList() {
        ArrayList<String> abiList = new ArrayList<>();
        abiList.add(Build.CPU_ABI);
        abiList.add(Build.CPU_ABI2);
        return abiList;
    }

    @TargetApi(21)
    private static ArrayList<String> getNewAbiList() {
        ArrayList<String> abiList = new ArrayList<>();
        abiList.addAll(Arrays.asList(Build.SUPPORTED_ABIS));
        return abiList;
    }

    public static Map<String, String> getProcessInfo() throws Throwable {
        RandomAccessFile reader;
        RandomAccessFile reader2;
        HashMap<String, String> retData = new HashMap<>();
        RandomAccessFile reader3 = null;
        try {
            reader = UnityAdsFilesBridge.randomAccessFileCtor("/proc/self/stat", CampaignEx.JSON_KEY_AD_R);
            try {
                String statContent = reader.readLine();
                retData.put("stat", statContent);
                try {
                    reader.close();
                } catch (IOException e) {
                    DeviceLog.exception("Error closing RandomAccessFile", e);
                }
            } catch (IOException e2) {
                e = e2;
                reader3 = reader;
                DeviceLog.exception("Error while reading processor info: ", e);
                try {
                    reader3.close();
                    reader = reader3;
                } catch (IOException e3) {
                    DeviceLog.exception("Error closing RandomAccessFile", e3);
                    reader = reader3;
                }
            } catch (Throwable th) {
                th = th;
                reader3 = reader;
                try {
                    reader3.close();
                } catch (IOException e4) {
                    DeviceLog.exception("Error closing RandomAccessFile", e4);
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
        }
        try {
            reader2 = UnityAdsFilesBridge.randomAccessFileCtor("/proc/uptime", CampaignEx.JSON_KEY_AD_R);
            try {
                try {
                    String uptimeContent = reader2.readLine();
                    retData.put("uptime", uptimeContent);
                    try {
                        reader2.close();
                    } catch (IOException e6) {
                        DeviceLog.exception("Error closing RandomAccessFile", e6);
                    }
                } catch (IOException e7) {
                    e = e7;
                    DeviceLog.exception("Error while reading processor info: ", e);
                    try {
                        reader2.close();
                    } catch (IOException e8) {
                        DeviceLog.exception("Error closing RandomAccessFile", e8);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    reader2.close();
                } catch (IOException e9) {
                    DeviceLog.exception("Error closing RandomAccessFile", e9);
                }
                throw th;
            }
        } catch (IOException e10) {
            e = e10;
            reader2 = reader;
        } catch (Throwable th3) {
            th = th3;
            reader2 = reader;
            reader2.close();
            throw th;
        }
        return retData;
    }
}
