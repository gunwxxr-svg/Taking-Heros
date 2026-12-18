package com.bee7.sdk.common.util;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.provider.Settings;
import android.support.v4.app.NotificationCompat;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7CameraBridge;
import com.safedk.android.internal.partials.Bee7FilesBridge;
import com.safedk.android.internal.partials.Bee7NetworkBridge;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Utils implements NonObfuscatable {
    public static final String PREF_STORE_ID = "bee7StoreId";
    public static final String PREF_STORE_ID_KEY = "storeId";
    private static final String SHARED_PREFS_DEBUG_TOOLS_KEY = "SharedPreferencesDebugTools";
    private static String cachedCarrier;
    private static int cachedDPI;
    private static int cachedDisplayH;
    private static int cachedDisplayW;
    private static String cachedIMSI;
    private static String cachedManufacturer;
    private static int cachedPrefMode;
    private static int cachedUG;

    static {
        com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/util/Utils;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/util/Utils;-><clinit>()V");
            safedk_Utils_clinit_9f5e572ded620e7c7f8d0a9ecb2a8941();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/util/Utils;-><clinit>()V");
        }
    }

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.bee7");
        Bee7CameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    static void safedk_Utils_clinit_9f5e572ded620e7c7f8d0a9ecb2a8941() {
        cachedManufacturer = null;
        cachedDPI = 0;
        cachedDisplayH = 0;
        cachedDisplayW = 0;
        cachedPrefMode = -1;
        cachedUG = 0;
        cachedIMSI = null;
        cachedCarrier = null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    public static final class EncodingAlgorithm {
        private static final /* synthetic */ EncodingAlgorithm[] $VALUES = null;
        public static final EncodingAlgorithm MD5 = null;
        public static final EncodingAlgorithm SHA1 = null;

        static {
            com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/util/Utils$EncodingAlgorithm;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/util/Utils$EncodingAlgorithm;-><clinit>()V");
            safedk_Utils$EncodingAlgorithm_clinit_1ce1c88a76e588dd1cd6fb0b73d5f53a();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/util/Utils$EncodingAlgorithm;-><clinit>()V");
        }

        private EncodingAlgorithm(String str, int i) {
            super(str, i);
        }

        public static EncodingAlgorithm valueOf(String name) {
            return (EncodingAlgorithm) Enum.valueOf(EncodingAlgorithm.class, name);
        }

        public static EncodingAlgorithm[] values() {
            return (EncodingAlgorithm[]) $VALUES.clone();
        }

        static void safedk_Utils$EncodingAlgorithm_clinit_1ce1c88a76e588dd1cd6fb0b73d5f53a() {
            MD5 = new EncodingAlgorithm(CommonMD5.TAG, 0);
            SHA1 = new EncodingAlgorithm(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1, 1);
            $VALUES = new EncodingAlgorithm[]{MD5, SHA1};
        }
    }

    public static void ensureMainThread() {
        if (Looper.myLooper() == null || Looper.myLooper() != Looper.getMainLooper()) {
            throw new RuntimeException("Must be run on main thread");
        }
    }

    public static String encodeWithAlgorithm(EncodingAlgorithm algorithm, String data) {
        String strConvertBytesToHex;
        synchronized (Utils.class) {
            try {
                String algS = CommonMD5.TAG;
                if (algorithm == EncodingAlgorithm.SHA1) {
                    algS = "SHA-1";
                }
                MessageDigest digest = null;
                for (int cnt = 5; digest == null && cnt > 0; cnt--) {
                    try {
                        digest = MessageDigest.getInstance(algS);
                    } catch (Exception e) {
                        Thread.sleep(5L);
                    }
                }
                if (digest != null) {
                    digest.reset();
                    digest.update(data.getBytes("UTF-8"));
                    byte[] messageDigest = digest.digest();
                    strConvertBytesToHex = convertBytesToHex(messageDigest);
                } else {
                    throw new RuntimeException("Failed to get algorithm instance");
                }
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
        return strConvertBytesToHex;
    }

    private static String convertBytesToHex(byte[] b) {
        StringBuffer sigHex = new StringBuffer();
        for (byte b2 : b) {
            String hex = Integer.toHexString(b2 & 255);
            if (hex.length() == 1) {
                sigHex.append('0');
            }
            sigHex.append(hex);
        }
        return sigHex.toString();
    }

    public static String encodeToBase64(String data) {
        try {
            return Base64.encodeToString(data.getBytes("UTF-8"), 11);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static String decodeFromBase64(String data) {
        try {
            byte[] bytes = Base64.decode(data.getBytes("UTF-8"), 11);
            return new String(bytes, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<String> convertToStrings(JSONObject dataJ, String arrayKey) {
        JSONArray stringsJ = dataJ.optJSONArray(arrayKey);
        if (stringsJ == null) {
            return null;
        }
        return convertToStrings(stringsJ);
    }

    public static List<String> convertToStrings(JSONArray stringsJ) {
        List<String> strings = new ArrayList<>(stringsJ.length());
        for (int i = 0; i < stringsJ.length(); i++) {
            String group = stringsJ.optString(i);
            if (hasText(group)) {
                strings.add(group);
            }
        }
        return strings;
    }

    public static Map<String, String> convertToStringMap(JSONObject j) throws JSONException {
        if (j == null) {
            return null;
        }
        Iterator<String> i = j.keys();
        HashMap<String, String> map = new HashMap<>(j.length());
        while (i.hasNext()) {
            String key = i.next();
            map.put(key, j.getString(key));
        }
        return map;
    }

    public static Map<String, URL> convertToUrlMap(JSONObject j) throws JSONException, MalformedURLException {
        if (j == null) {
            return null;
        }
        Iterator<String> i = j.keys();
        HashMap<String, URL> map = new HashMap<>(j.length());
        while (i.hasNext()) {
            String key = i.next();
            URL url = new URL(j.getString(key));
            map.put(key, url);
        }
        return map;
    }

    public static boolean isRooted() {
        return Bee7FilesBridge.fileExists(new File("/system/bin/su")) || Bee7FilesBridge.fileExists(new File("/system/xbin/su"));
    }

    public static boolean isBroadbandNetwork(Context c) {
        ConnectivityManager cm = (ConnectivityManager) c.getSystemService("connectivity");
        NetworkInfo netInfo = Bee7NetworkBridge.connectivityManagerGetActiveNetworkInfo(cm);
        if (netInfo == null) {
            return false;
        }
        int type = netInfo.getType();
        switch (type) {
            case 1:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public static boolean isOnline(Context c) {
        try {
            ConnectivityManager cm = (ConnectivityManager) c.getSystemService("connectivity");
            NetworkInfo netInfo = Bee7NetworkBridge.connectivityManagerGetActiveNetworkInfo(cm);
            return netInfo != null && Bee7NetworkBridge.networkInfoIsConnectedOrConnecting(netInfo);
        } catch (Exception ex) {
            Logger.debug("Bee7Utils", ex, "Failed to get connectivity service", new Object[0]);
            return false;
        }
    }

    public static int networkState(Context c) {
        if (isOnline(c)) {
            return isBroadbandNetwork(c) ? 2 : 1;
        }
        return 0;
    }

    public static String getLanguageCode() {
        return Locale.getDefault().getLanguage();
    }

    public static String getCountryCode() {
        return Locale.getDefault().getCountry();
    }

    public static boolean isAppInstalled(Context context, String appId) {
        try {
            context.getPackageManager().getPackageInfo(appId, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        } catch (Exception e2) {
            Logger.debug("Bee7Utils", e2, "Package manager package info failed", new Object[0]);
            return false;
        }
    }

    public static boolean isDevBackendEnabled(Context c) {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), "Android/" + c.getPackageName() + ".devel");
            File file2 = new File(c.getExternalFilesDir(null), c.getPackageName() + ".devel");
            return Bee7FilesBridge.fileExists(file) || Bee7FilesBridge.fileExists(file2);
        } catch (Exception e) {
            Logger.debug("Bee7Utils", e, "isDevBackendEnabled failed", new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class BackendUrlID {
        private static final /* synthetic */ BackendUrlID[] $VALUES = null;
        public static final BackendUrlID SHARED_PREFS_ADVERTISER = null;
        public static final BackendUrlID SHARED_PREFS_EVENT = null;
        public static final BackendUrlID SHARED_PREFS_PUBLISHER = null;
        private final int id;
        private final String value;

        static {
            com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/util/Utils$BackendUrlID;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/util/Utils$BackendUrlID;-><clinit>()V");
            safedk_Utils$BackendUrlID_clinit_e76c899e3001c6cf0ba0822036339d47();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/util/Utils$BackendUrlID;-><clinit>()V");
        }

        public static BackendUrlID valueOf(String name) {
            return (BackendUrlID) Enum.valueOf(BackendUrlID.class, name);
        }

        public static BackendUrlID[] values() {
            return (BackendUrlID[]) $VALUES.clone();
        }

        static void safedk_Utils$BackendUrlID_clinit_e76c899e3001c6cf0ba0822036339d47() {
            SHARED_PREFS_PUBLISHER = new BackendUrlID("SHARED_PREFS_PUBLISHER", 0, "pub", 0);
            SHARED_PREFS_ADVERTISER = new BackendUrlID("SHARED_PREFS_ADVERTISER", 1, "adv", 1);
            SHARED_PREFS_EVENT = new BackendUrlID("SHARED_PREFS_EVENT", 2, "eve", 2);
            $VALUES = new BackendUrlID[]{SHARED_PREFS_PUBLISHER, SHARED_PREFS_ADVERTISER, SHARED_PREFS_EVENT};
        }

        private BackendUrlID(String str, int i, String value, int id) {
            super(str, i);
            this.value = value;
            this.id = id;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }

        public static BackendUrlID getBackendUrlID(int idx) {
            if (idx == 0) {
                return SHARED_PREFS_PUBLISHER;
            }
            if (idx == 1) {
                return SHARED_PREFS_ADVERTISER;
            }
            if (idx == 2) {
                return SHARED_PREFS_EVENT;
            }
            return null;
        }
    }

    public static String getBackendUrl(Context c, String devUrl, String prodUrl, int idx) {
        if (!isDevBackendEnabled(c)) {
            return prodUrl;
        }
        try {
            Logger.debug("Utils", "Checking SharedPreferences for url: " + idx, new Object[0]);
            SharedPreferences sharedPreferences = c.getSharedPreferences(SHARED_PREFS_DEBUG_TOOLS_KEY, getMultiProcessPrefMode());
            BackendUrlID backendUrlID = BackendUrlID.getBackendUrlID(idx);
            if (backendUrlID != null && sharedPreferences.contains(backendUrlID.toString())) {
                return sharedPreferences.getString(backendUrlID.toString(), devUrl);
            }
            Logger.debug("Utils", "Url in SharedPreferences not found", new Object[0]);
            File file = new File(Environment.getExternalStorageDirectory(), "Android/" + c.getPackageName() + ".devel");
            if (Bee7FilesBridge.fileExists(file) && Bee7FilesBridge.fileCanRead(file)) {
                Logger.debug("Utils", "Checking file 1 for url: " + idx, new Object[0]);
                try {
                    BufferedReader br = new BufferedReader(Bee7FilesBridge.fileReaderCtor(file));
                    int cnt = 0;
                    do {
                        String line = br.readLine();
                        if (line == null) {
                            break;
                        }
                        if (cnt == idx && line != null && line.trim().length() > 0) {
                            return line.trim();
                        }
                        cnt++;
                    } while (cnt <= idx);
                } catch (IOException e) {
                    Logger.debug("Utils", e, "Failed to read devel file", new Object[0]);
                }
                Logger.debug("Utils", "Url in file 1 not found", new Object[0]);
            }
            File file2 = new File(c.getExternalFilesDir(null), c.getPackageName() + ".devel");
            if (Bee7FilesBridge.fileExists(file2) && Bee7FilesBridge.fileCanRead(file2)) {
                Logger.debug("Utils", "Checking file 2 for url: " + idx, new Object[0]);
                try {
                    BufferedReader br2 = new BufferedReader(Bee7FilesBridge.fileReaderCtor(file2));
                    int cnt2 = 0;
                    do {
                        String line2 = br2.readLine();
                        if (line2 == null) {
                            break;
                        }
                        if (cnt2 == idx && line2 != null && line2.trim().length() > 0) {
                            return line2.trim();
                        }
                        cnt2++;
                    } while (cnt2 <= idx);
                } catch (IOException e2) {
                    Logger.debug("Utils", e2, "Failed to read devel file2", new Object[0]);
                }
                Logger.debug("Utils", "Url in file 2 not found", new Object[0]);
                return devUrl;
            }
            return devUrl;
        } catch (Exception e3) {
            Logger.debug("Utils", e3, "Failed to read preferences.", new Object[0]);
        }
    }

    public static void openUrl(Context context, String url) throws Exception {
        Uri uri = Uri.parse(url);
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268959744);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    public static void openApp(Context context, String appId, String data) {
        try {
            PackageManager pm = context.getPackageManager();
            Intent intent = pm.getLaunchIntentForPackage(appId);
            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(data));
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268959744);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        } catch (Exception e) {
            Logger.debug("Utils.openApp", e, "Failed to open app: {0}", appId);
        }
    }

    public static void sendRewardBroadcast(Context context, String url, String appId) {
        Intent intent = new Intent();
        safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, appId);
        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "com.bee7.action.REWARD");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "claimData", url);
        safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(context, intent);
    }

    public static boolean hasText(String text) {
        return (text == null || text.trim().isEmpty()) ? false : true;
    }

    public static <T> boolean areCollectionsEqual(Collection<T> a, Collection<T> b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.size() != b.size()) {
            return false;
        }
        return a.containsAll(b) && b.containsAll(a);
    }

    public static String collectionToCommaDelimitedString(Collection<String> strings) {
        if (strings == null) {
            return null;
        }
        if (strings.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int c = 0;
        for (String s : strings) {
            if (c > 0) {
                sb.append(",");
            }
            sb.append(s);
            c++;
        }
        return sb.toString();
    }

    public static List<String> commaDelimitedStringToCollection(String string) {
        if (string == null) {
            return null;
        }
        if (string.trim().isEmpty()) {
            return new ArrayList(0);
        }
        String[] split = string.split(",");
        return Arrays.asList(split);
    }

    public static String getPlatform() {
        return "ANDROID";
    }

    public static String getAndroidId(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    public static boolean isHardwareVideoCapable() {
        Logger.debug("Utils", "Number of cores: " + getNumCores(), new Object[0]);
        return getNumCores() >= 2 && Build.VERSION.SDK_INT >= 16;
    }

    private static int getNumCores() {
        try {
            File dir = new File("/sys/devices/system/cpu/");
            File[] files = Bee7FilesBridge.fileListFiles(dir, new FileFilter() { // from class: com.bee7.sdk.common.util.Utils.1
                @Override // java.io.FileFilter
                public boolean accept(File pathname) {
                    return Pattern.matches("cpu[0-9]+", Bee7FilesBridge.fileGetName(pathname));
                }
            });
            return files.length;
        } catch (Exception e) {
            Logger.debug("Utils", e, "Failed to read system cpu", new Object[0]);
            return 1;
        }
    }

    public static boolean canVideoBePlayed(Context context, AppOffer appOffer, AppOffersModel.VideoPrequalType videoPrequaificationlType) {
        return Build.VERSION.SDK_INT >= 16 && appOffer != null && appOffer.showVideoButton() && videoPrequaificationlType != AppOffersModel.VideoPrequalType.NO_VIDEO && (appOffer.getState() == AppOffer.State.NOT_CONNECTED || appOffer.getState() == AppOffer.State.NOT_CONNECTED_PENDING_INSTALL) && appOffer.getVideoUrl() != null && isHardwareVideoCapable() && !SharedPreferencesHelper.isVideoDisabled(context);
    }

    public static void clearApplicationData(Context context) {
        File cache = context.getCacheDir();
        File appDir = new File(cache.getParent());
        if (Bee7FilesBridge.fileExists(appDir)) {
            String[] children = Bee7FilesBridge.fileList(appDir);
            for (String s : children) {
                if (!s.equals("lib")) {
                    deleteDir(new File(appDir, s));
                    Log.i("TAG", "**************** File " + appDir + "/" + s + " DELETED *******************");
                }
            }
        }
    }

    public static boolean deleteDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            String[] children = Bee7FilesBridge.fileList(dir);
            for (String str : children) {
                boolean success = deleteDir(new File(dir, str));
                if (!success) {
                    return false;
                }
            }
        }
        return Bee7FilesBridge.fileDelete(dir);
    }

    public static void restartApp(Context context, Class<?> clazz) {
        Intent mStartActivity = new Intent(context, clazz);
        PendingIntent mPendingIntent = PendingIntent.getActivity(context, 123456, mStartActivity, 268435456);
        AlarmManager mgr = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        mgr.set(1, System.currentTimeMillis() + 100, mPendingIntent);
        System.exit(0);
    }

    public static String getManufacturer() {
        if (cachedManufacturer == null) {
            String manufacturer = Build.MANUFACTURER;
            if (hasText(manufacturer)) {
                String manufacturer2 = manufacturer.trim();
                int spaceIdx = manufacturer2.indexOf(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                if (spaceIdx > 0 && spaceIdx <= 20) {
                    cachedManufacturer = manufacturer2.substring(0, spaceIdx);
                } else if (manufacturer2.length() > 20) {
                    cachedManufacturer = manufacturer2.substring(0, 20);
                } else {
                    cachedManufacturer = manufacturer2;
                }
            } else {
                cachedManufacturer = "";
            }
        }
        return cachedManufacturer;
    }

    public static int getDeviceDPI(Context ctx) {
        if (cachedDPI == 0) {
            cachedDPI = ctx.getResources().getDisplayMetrics().densityDpi;
        }
        return cachedDPI;
    }

    public static int getDeviceDisplayH(Context ctx) {
        if (cachedDisplayH == 0) {
            setDeviceDisplaySize(ctx);
        }
        return cachedDisplayH;
    }

    public static int getDeviceDisplayW(Context ctx) {
        if (cachedDisplayW == 0) {
            setDeviceDisplaySize(ctx);
        }
        return cachedDisplayW;
    }

    private static void setDeviceDisplaySize(Context ctx) {
        try {
            WindowManager windowManager = (WindowManager) ctx.getSystemService("window");
            Display display = windowManager.getDefaultDisplay();
            Point size = new Point();
            if (Build.VERSION.SDK_INT >= 17) {
                display.getRealSize(size);
                cachedDisplayW = size.x;
                cachedDisplayH = size.y;
            } else if (Build.VERSION.SDK_INT >= 13) {
                display.getSize(size);
                cachedDisplayW = size.x;
                cachedDisplayH = size.y;
            } else {
                cachedDisplayH = display.getHeight();
                cachedDisplayW = display.getWidth();
            }
        } catch (Exception e) {
            cachedDisplayH = ctx.getResources().getDisplayMetrics().heightPixels;
            cachedDisplayW = ctx.getResources().getDisplayMetrics().widthPixels;
        }
    }

    public static String getStoreId(Context context) {
        return context.getSharedPreferences(PREF_STORE_ID, 0).getString(PREF_STORE_ID_KEY, null);
    }

    public static void setStoreId(Context context, String storeId) {
        context.getSharedPreferences(PREF_STORE_ID, 0).edit().putString(PREF_STORE_ID_KEY, storeId).commit();
    }

    public static void setImmersiveModeFlags(View decorView) {
        if (decorView != null) {
            if (Build.VERSION.SDK_INT >= 19) {
                decorView.setSystemUiVisibility(5894);
            } else if (Build.VERSION.SDK_INT >= 14) {
                decorView.setSystemUiVisibility(1);
            }
        }
    }

    public static void overrideBackendUrl(Context context, String bePrefix) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFS_DEBUG_TOOLS_KEY, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(BackendUrlID.SHARED_PREFS_PUBLISHER.toString(), "https://" + bePrefix + "-dot-publisher-dot-appetite-v1.appspot.com");
        editor.putString(BackendUrlID.SHARED_PREFS_ADVERTISER.toString(), "https://" + bePrefix + "-dot-advertiser-dot-appetite-v1.appspot.com");
        editor.putString(BackendUrlID.SHARED_PREFS_EVENT.toString(), "https://" + bePrefix + "-dot-event-dot-appetite-v1.appspot.com");
        editor.commit();
    }

    public static void clearBackendUrl(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFS_DEBUG_TOOLS_KEY, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.commit();
    }

    public static int getMultiProcessPrefMode() {
        if (cachedPrefMode == -1) {
            cachedPrefMode = 0;
            if (Build.VERSION.SDK_INT >= 11) {
                cachedPrefMode = 4;
            }
        }
        return cachedPrefMode;
    }

    public static boolean isAppUpgraded(Context ctx) {
        try {
            if (cachedUG == 0) {
                if (ctx.getSharedPreferences("bee7PackageInfo", getMultiProcessPrefMode()).contains("bee7UGFlag")) {
                    cachedUG = ctx.getSharedPreferences("bee7PackageInfo", getMultiProcessPrefMode()).getInt("bee7UGFlag", 1);
                    return cachedUG == 2;
                }
                PackageManager pm = ctx.getPackageManager();
                PackageInfo info = pm.getPackageInfo(ctx.getPackageName(), 0);
                long diff = Math.abs(info.firstInstallTime - info.lastUpdateTime);
                if (diff > 3600) {
                    cachedUG = 2;
                } else {
                    cachedUG = 1;
                }
                ctx.getSharedPreferences("bee7PackageInfo", getMultiProcessPrefMode()).edit().putInt("bee7UGFlag", cachedUG).commit();
            }
        } catch (Exception e) {
            cachedUG = 1;
        }
        return cachedUG == 2;
    }

    public static String getIMSI(Context context) {
        if (cachedIMSI == null) {
            int res = context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE");
            if (res == 0) {
                try {
                    TelephonyManager telephonyMgr = (TelephonyManager) context.getSystemService("phone");
                    cachedIMSI = telephonyMgr.getSubscriberId();
                    cachedCarrier = telephonyMgr.getNetworkOperatorName();
                } catch (Exception e) {
                    Logger.debug("Bee7Utils", e, "Failed to get IMSI", new Object[0]);
                }
            }
            if (cachedIMSI == null) {
                cachedIMSI = "";
            }
        }
        return cachedIMSI;
    }

    public static String getCarrier() {
        return cachedCarrier;
    }

    public static String getMPT(Context context) {
        try {
            TelephonyManager telephonyMgr = (TelephonyManager) context.getSystemService("phone");
            int nt = telephonyMgr.getNetworkType();
            switch (nt) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return "3G";
                case 13:
                case 18:
                    return "4G";
                default:
                    return "";
            }
        } catch (Exception e) {
            Logger.debug("Bee7Utils", e, "Failed to get NT", new Object[0]);
            return "";
        }
    }

    public static boolean isZhCn() {
        try {
            String tmp = getLanguageCode() + "_" + getCountryCode();
            return "zh_CN".equalsIgnoreCase(tmp);
        } catch (Exception e) {
            return false;
        }
    }
}
