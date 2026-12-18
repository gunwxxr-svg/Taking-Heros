package com.ironsource.environment;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ironSourceFilesBridge;
import com.safedk.android.internal.partials.ironSourcePackagemanagerBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceStatus {
    private static final String CACHED_UUID_KEY = "cachedUUID";
    private static final String DEVICE_OS = "android";
    private static final String GOOGLE_PLAY_SERVICES_CLASS_NAME = "com.google.android.gms.ads.identifier.AdvertisingIdClient";
    private static final String GOOGLE_PLAY_SERVICES_GET_AID_INFO_METHOD_NAME = "getAdvertisingIdInfo";
    private static final String GOOGLE_PLAY_SERVICES_GET_AID_METHOD_NAME = "getId";
    private static final String GOOGLE_PLAY_SERVICES_IS_LIMITED_AD_TRACKING_METHOD_NAME = "isLimitAdTrackingEnabled";
    private static final String MEDIATION_SHARED_PREFS = "Mediation_Shared_Preferences";
    public static final String UUID_ENABLED = "uuidEnabled";
    private static String uniqueId;

    static {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/environment/DeviceStatus;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/environment/DeviceStatus;-><clinit>()V");
            safedk_DeviceStatus_clinit_6f02e5deabcd7557631405a5d8da70ab();
            startTimeStats.stopMeasure("Lcom/ironsource/environment/DeviceStatus;-><clinit>()V");
        }
    }

    public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    static void safedk_DeviceStatus_clinit_6f02e5deabcd7557631405a5d8da70ab() {
        uniqueId = null;
    }

    public static long getDeviceLocalTime() {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        Date currentLocalTime = calendar.getTime();
        return currentLocalTime.getTime();
    }

    public static int getDeviceTimeZoneOffsetInMinutes() {
        return -(TimeZone.getDefault().getOffset(getDeviceLocalTime()) / 60000);
    }

    public static String[] getAdvertisingIdInfo(Context c) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Class<?> mAdvertisingIdClientClass = Class.forName(GOOGLE_PLAY_SERVICES_CLASS_NAME);
        Method getAdvertisingIdInfoMethod = mAdvertisingIdClientClass.getMethod(GOOGLE_PLAY_SERVICES_GET_AID_INFO_METHOD_NAME, Context.class);
        Object mInfoClass = getAdvertisingIdInfoMethod.invoke(mAdvertisingIdClientClass, c);
        Method getIdMethod = mInfoClass.getClass().getMethod(GOOGLE_PLAY_SERVICES_GET_AID_METHOD_NAME, new Class[0]);
        Method isLimitAdTrackingEnabledMethod = mInfoClass.getClass().getMethod("isLimitAdTrackingEnabled", new Class[0]);
        String advertisingId = getIdMethod.invoke(mInfoClass, new Object[0]).toString();
        boolean isLimitedTrackingEnabled = ((Boolean) isLimitAdTrackingEnabledMethod.invoke(mInfoClass, new Object[0])).booleanValue();
        return new String[]{advertisingId, "" + isLimitedTrackingEnabled};
    }

    public static String getDeviceLanguage(Context c) throws Exception {
        return c.getResources().getConfiguration().locale.getLanguage();
    }

    private static long getFreeStorageInBytes(File f) {
        long res;
        StatFs stat = new StatFs(ironSourceFilesBridge.fileGetPath(f));
        if (Build.VERSION.SDK_INT < 19) {
            res = ((long) stat.getAvailableBlocks()) * ((long) stat.getBlockSize());
        } else {
            res = stat.getAvailableBlocksLong() * stat.getBlockSizeLong();
        }
        return res / 1048576;
    }

    public static boolean isExternalMemoryAvailableWritable() {
        return "mounted".equals(Environment.getExternalStorageState()) && Environment.isExternalStorageRemovable();
    }

    public static String getMobileCarrier(Context c) {
        TelephonyManager tm = (TelephonyManager) c.getSystemService("phone");
        return tm.getNetworkOperatorName();
    }

    public static String getAndroidOsVersion() {
        return Build.VERSION.RELEASE;
    }

    public static int getAndroidAPIVersion() {
        return Build.VERSION.SDK_INT;
    }

    public static String getDeviceModel() {
        return Build.MODEL;
    }

    public static String getDeviceOEM() {
        return Build.MANUFACTURER;
    }

    public static String getDeviceOs() {
        return "android";
    }

    public static boolean isRootedDevice() {
        return findBinary("su");
    }

    private static boolean findBinary(String binaryName) {
        try {
            String[] paths = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
            for (String path : paths) {
                File file = new File(path + binaryName);
                if (ironSourceFilesBridge.fileExists(file)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isRTL(Context context) {
        Configuration config = context.getResources().getConfiguration();
        return Build.VERSION.SDK_INT >= 17 && config.getLayoutDirection() == 1;
    }

    public static int getApplicationRotation(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        return defaultDisplay.getRotation();
    }

    public static float getSystemVolumePercent(Context context) {
        AudioManager audio = (AudioManager) context.getSystemService("audio");
        return audio.getStreamVolume(3) / audio.getStreamMaxVolume(3);
    }

    public static int getDeviceWidth() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return displayMetrics.widthPixels;
    }

    public static int getDeviceHeight() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return displayMetrics.heightPixels;
    }

    public static int getActivityRequestedOrientation(Context activity) {
        if (activity instanceof Activity) {
            return ((Activity) activity).getRequestedOrientation();
        }
        return -1;
    }

    public static int getDeviceDefaultOrientation(Context context) {
        int rotation = getApplicationRotation(context);
        int orientation = getDeviceOrientation(context);
        if ((rotation == 0 || rotation == 2) && orientation == 2) {
            return 2;
        }
        return ((rotation == 1 || rotation == 3) && orientation == 1) ? 2 : 1;
    }

    public static int getDeviceOrientation(Context context) {
        return context.getResources().getConfiguration().orientation;
    }

    public static float getDeviceDensity() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return displayMetrics.density;
    }

    public static List<ApplicationInfo> getInstalledApplications(Context context) {
        PackageManager pm = context.getPackageManager();
        return ironSourcePackagemanagerBridge.packageManagerGetInstalledApplications(pm, 0);
    }

    public static boolean isDeviceOrientationLocked(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) != 1;
    }

    public static File getExternalCacheDir(Context context) {
        return context.getExternalCacheDir();
    }

    public static String getInternalCacheDirPath(Context context) {
        File internalFile = context.getCacheDir();
        if (internalFile == null) {
            return null;
        }
        String path = ironSourceFilesBridge.fileGetPath(internalFile);
        return path;
    }

    public static long getAvailableInternalMemorySizeInMegaBytes() {
        File path = Environment.getDataDirectory();
        long res = getFreeStorageInBytes(path);
        return res;
    }

    public static long getAvailableMemorySizeInMegaBytes(String path) {
        return getFreeStorageInBytes(new File(path));
    }

    public static long getAvailableExternalMemorySizeInMegaBytes() {
        if (!isExternalMemoryAvailableWritable()) {
            return 0L;
        }
        File path = Environment.getExternalStorageDirectory();
        long res = getFreeStorageInBytes(path);
        return res;
    }

    @TargetApi(19)
    public static boolean isImmersiveSupported(Activity activity) {
        int uiOptions = activity.getWindow().getDecorView().getSystemUiVisibility();
        return (uiOptions | 4096) == uiOptions || (uiOptions | 2048) == uiOptions;
    }

    public static int getBatteryLevel(Context context) {
        try {
            Intent batteryIntent = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int level = batteryIntent != null ? safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(batteryIntent, "level", -1) : 0;
            int scale = batteryIntent != null ? safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(batteryIntent, "scale", -1) : 0;
            if (level == -1 || scale == -1) {
                return -1;
            }
            int batteryLevel = (int) ((level / scale) * 100.0f);
            return batteryLevel;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static synchronized String getOrGenerateOnceUniqueIdentifier(Context context) {
        String str;
        if (!TextUtils.isEmpty(uniqueId)) {
            str = uniqueId;
        } else {
            try {
                SharedPreferences preferences = context.getSharedPreferences(MEDIATION_SHARED_PREFS, 0);
                boolean isEnabled = preferences.getBoolean(UUID_ENABLED, true);
                if (isEnabled) {
                    String id = preferences.getString(CACHED_UUID_KEY, "");
                    if (TextUtils.isEmpty(id)) {
                        uniqueId = UUID.randomUUID().toString();
                        SharedPreferences.Editor editor = preferences.edit();
                        editor.putString(CACHED_UUID_KEY, uniqueId);
                        editor.apply();
                    } else {
                        uniqueId = id;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            str = uniqueId;
        }
        return str;
    }

    private static boolean isSystemPackage(ResolveInfo resolveInfo) {
        return (resolveInfo.activityInfo.applicationInfo.flags & 1) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041 A[Catch: Exception -> 0x0061, TRY_LEAVE, TryCatch #0 {Exception -> 0x0061, blocks: (B:7:0x0038, B:9:0x003e, B:10:0x0041), top: B:15:0x0038 }] */
    public static JSONObject getAppsInstallTime(Context ctx, boolean includeSystemPackages) {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intent, "android.intent.category.LAUNCHER");
        List<ResolveInfo> pkgAppsList = ctx.getPackageManager().queryIntentActivities(intent, 0);
        JSONObject packagesInstalledPerDate = new JSONObject();
        PackageManager manager = ctx.getPackageManager();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        for (int i = 0; i < pkgAppsList.size(); i++) {
            ResolveInfo resolveInfo = pkgAppsList.get(i);
            if (includeSystemPackages) {
                PackageInfo packageInfo = manager.getPackageInfo(resolveInfo.activityInfo.packageName, 4096);
                String installTime = sdf.format(new Date(packageInfo.firstInstallTime));
                int numberOfInstalledApps = packagesInstalledPerDate.optInt(installTime, 0);
                packagesInstalledPerDate.put(installTime, numberOfInstalledApps + 1);
            } else {
                try {
                    if (!isSystemPackage(resolveInfo)) {
                        PackageInfo packageInfo2 = manager.getPackageInfo(resolveInfo.activityInfo.packageName, 4096);
                        String installTime2 = sdf.format(new Date(packageInfo2.firstInstallTime));
                        int numberOfInstalledApps2 = packagesInstalledPerDate.optInt(installTime2, 0);
                        packagesInstalledPerDate.put(installTime2, numberOfInstalledApps2 + 1);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return packagesInstalledPerDate;
    }
}
