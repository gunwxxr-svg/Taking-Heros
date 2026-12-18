package com.hyprmx.android.sdk.utility;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.widget.Toast;
import com.hyprmx.android.sdk.ApiHelper;
import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mopub.common.Constants;
import com.mopub.mraid.MraidNativeCommandHandler;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXCameraBridge;
import com.safedk.android.internal.partials.HyprMXFilesBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.hyprmx.RequestBody;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class Utils {
    private static final AtomicInteger a = null;
    private static float b;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/Utils;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/Utils;-><clinit>()V");
            safedk_Utils_clinit_6ede856c41cbd4e9071ebb4d1d5055eb();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/Utils;-><clinit>()V");
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.hyprmx");
        HyprMXCameraBridge.activityStartActivity(p0, p1);
    }

    public static Iterator safedk_IntentFilter_authoritiesIterator_3178e9e3bd0c116eed3efbc0b6d86076(IntentFilter p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->authoritiesIterator()Ljava/util/Iterator;");
        return p0 == null ? (Iterator) DexBridge.generateEmptyObject("Ljava/util/Iterator;") : p0.authoritiesIterator();
    }

    public static Iterator safedk_IntentFilter_schemesIterator_12389dfb9657b5117c5fe8af113066af(IntentFilter p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->schemesIterator()Ljava/util/Iterator;");
        return p0 == null ? (Iterator) DexBridge.generateEmptyObject("Ljava/util/Iterator;") : p0.schemesIterator();
    }

    public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
        return p0 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p0.getData();
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public static void safedk_RequestBody_writeTo_bc008c23abe0e27ecaf94cab92439f71(RequestBody p0, BufferedSink p1) throws IOException {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/RequestBody;->writeTo(Lokio/hyprmx/BufferedSink;)V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/RequestBody;->writeTo(Lokio/hyprmx/BufferedSink;)V");
            p0.writeTo(p1);
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/RequestBody;->writeTo(Lokio/hyprmx/BufferedSink;)V");
        }
    }

    static void safedk_Utils_clinit_6ede856c41cbd4e9071ebb4d1d5055eb() {
        a = new AtomicInteger(1);
        b = -1.0f;
    }

    private Utils() {
        throw new AssertionError("No instances.");
    }

    public static void copyInputStreamToFile(InputStream in, File file) throws IOException {
        FileOutputStream fileOutputStreamFileOutputStreamCtor = HyprMXFilesBridge.fileOutputStreamCtor(file);
        byte[] bArr = new byte[1024];
        while (true) {
            int i = in.read(bArr);
            if (i > 0) {
                fileOutputStreamFileOutputStreamCtor.write(bArr, 0, i);
            } else {
                fileOutputStreamFileOutputStreamCtor.close();
                in.close();
                return;
            }
        }
    }

    public static String convertToMD5(String data) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(CommonMD5.TAG).digest(data.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append('0');
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString().toLowerCase();
        } catch (Exception e) {
            HyprMXLog.e("convertToMD5", e);
            return null;
        }
    }

    public static void checkRunningOnMainThread() {
        if (!Looper.getMainLooper().equals(Looper.myLooper())) {
            final String strB = b("Main");
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.hyprmx.android.sdk.utility.Utils.1
                @Override // java.lang.Runnable
                public final void run() {
                    throw new IllegalStateException(strB);
                }
            });
        }
    }

    public static void assertRunningOnMainThread() {
        if (!Looper.getMainLooper().equals(Looper.myLooper())) {
            DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeSDKInternalError, b("Main"), 5);
        }
    }

    public static void assertThisShouldNeverBeCalled(String errorMessage) {
        DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeShouldNeverHappen, "THIS SHOULD NEVER BE CALLED! " + errorMessage, 5);
    }

    private static String b(String str) {
        String className;
        String str2;
        int lineNumber = -1;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length > 4) {
            StackTraceElement stackTraceElement = stackTrace[4];
            String methodName = stackTraceElement.getMethodName();
            className = stackTraceElement.getClassName();
            lineNumber = stackTraceElement.getLineNumber();
            str2 = methodName;
        } else {
            className = null;
            str2 = null;
        }
        return String.format("Method %s must called on the %s Thread. But was calling on the %s thread. Class: %s, line: %d", str2, str, Thread.currentThread().getName(), className, Integer.valueOf(lineNumber));
    }

    public static void assertRunningOnBackgroundThread() {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeSDKInternalError, b("Background Thread"), 5);
        }
    }

    public static void assertRunningOnThreadName(String threadName) {
        if (!threadName.equals(Thread.currentThread().getName())) {
            DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeSDKInternalError, b(threadName), 5);
        }
    }

    public static long getAvailableInternalMemorySpace() {
        StatFs statFs = new StatFs(HyprMXFilesBridge.fileGetPath(Environment.getDataDirectory()));
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static String getCurrentDateAsString() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date());
    }

    public static float getTrackingProbability() {
        return b;
    }

    public static void setTrackingProbability(int probabilityPercentage) {
        b = probabilityPercentage / 100.0f;
    }

    public static boolean isMediaSupported(String mediaFilePath) throws Throwable {
        Throwable th;
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        try {
            mediaPlayer2 = new MediaPlayer();
            try {
                mediaPlayer2.setDataSource(mediaFilePath);
                mediaPlayer2.prepare();
                mediaPlayer2.release();
                return true;
            } catch (Exception e) {
                if (mediaPlayer2 != null) {
                    mediaPlayer2.release();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                mediaPlayer = mediaPlayer2;
                if (mediaPlayer == null) {
                    throw th;
                }
                mediaPlayer.release();
                throw th;
            }
        } catch (Exception e2) {
            mediaPlayer2 = null;
        } catch (Throwable th3) {
            th = th3;
            mediaPlayer = null;
        }
    }

    public static String getActivityNetworkErrorMsg(Context context) {
        if (!isNetworkAvailable(context)) {
            return "Sorry! Without a live internet connection, you cannot view this offer.";
        }
        return "There was an error displaying the offer.";
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = HyprMXNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        return networkInfoConnectivityManagerGetActiveNetworkInfo != null && HyprMXNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo);
    }

    public static String bodyToString(RequestBody request) {
        try {
            Buffer buffer = new Buffer();
            safedk_RequestBody_writeTo_bc008c23abe0e27ecaf94cab92439f71(request, buffer);
            return buffer.readUtf8();
        } catch (IOException e) {
            return "bodyToString: Caught exception while reading the request body.";
        }
    }

    public static boolean isBuildVersionUnsupported() {
        return Build.VERSION.SDK_INT < 19;
    }

    public static int generateViewIdCompat() {
        int i;
        int i2;
        do {
            i = a.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!a.compareAndSet(i, i2));
        return i;
    }

    public static boolean openUrlInNewActivity(Activity activity, String url, HyprMXBaseViewController baseViewController) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
        if (!isAnAppRegisteredForThisIntent(activity, intent)) {
            return false;
        }
        try {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
            return true;
        } catch (ActivityNotFoundException e) {
            Toast.makeText(activity, "Could not find Activity to show.", 0).show();
            HyprMXLog.e("Could not start intent for: " + url);
            baseViewController.removeNewClosableWebViewAndResumeOffer(true);
            return false;
        }
    }

    public static boolean isSupportedUriForBrowserActivity(String scheme) {
        return Constants.HTTP.equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme) || "about".equalsIgnoreCase(scheme) || "javascript".equalsIgnoreCase(scheme);
    }

    public static boolean isAnAppRegisteredForThisIntent(Context context, Intent intent) {
        PackageManager packageManager = context.getPackageManager();
        int i = 64;
        if (Build.VERSION.SDK_INT >= 23) {
            i = 131136;
        }
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, i)) {
            Iterator itSafedk_IntentFilter_schemesIterator_12389dfb9657b5117c5fe8af113066af = safedk_IntentFilter_schemesIterator_12389dfb9657b5117c5fe8af113066af(resolveInfo.filter);
            while (itSafedk_IntentFilter_schemesIterator_12389dfb9657b5117c5fe8af113066af.hasNext()) {
                String str = (String) itSafedk_IntentFilter_schemesIterator_12389dfb9657b5117c5fe8af113066af.next();
                if (!isSupportedUriForBrowserActivity(str) && safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(intent).getScheme().equals(str)) {
                    return true;
                }
            }
            if (safedk_IntentFilter_authoritiesIterator_3178e9e3bd0c116eed3efbc0b6d86076(resolveInfo.filter) != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean bitMaskContainsFlag(int bitMask, int flag) {
        return (bitMask & flag) != 0;
    }

    public static int getCurrentScreenOrientation(Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (((rotation == 0 || rotation == 2) && i2 > i) || ((rotation == 1 || rotation == 3) && i > i2)) {
            switch (rotation) {
                case 0:
                    return 1;
                case 1:
                    return 0;
                case 2:
                    return 9;
                case 3:
                    return 8;
                default:
                    HyprMXLog.e("Unknown screen orientation. Defaulting to portrait.");
                    return 1;
            }
        }
        switch (rotation) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 8;
            case 3:
                return 9;
            default:
                HyprMXLog.e("Unknown screen orientation. Defaulting to landscape.");
                return 0;
        }
    }

    public static boolean isCalendarAvailable(Context context) {
        return a(context, safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(new Intent("android.intent.action.INSERT"), MraidNativeCommandHandler.ANDROID_CALENDAR_CONTENT_TYPE));
    }

    public static boolean canAddPhotoToGallery(Context context) {
        return isPermissionGranted(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static boolean isPermissionGranted(@NonNull Context context, @NonNull String permission) {
        return ContextCompat.checkSelfPermission(context, permission) == 0;
    }

    public static List<String> getPermissionsListedInAndroidManifest(Context context) throws PackageManager.NameNotFoundException {
        ArrayList arrayList = new ArrayList();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
        if (packageInfo.requestedPermissions != null) {
            String[] strArr = packageInfo.requestedPermissions;
            for (String str : strArr) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    private static boolean a(Context context, Intent intent) {
        try {
            return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
        } catch (NullPointerException e) {
            return false;
        }
    }

    static String a(String str) {
        if (str == null) {
            return null;
        }
        return str.replace('/', '_').replace(':', '_').replace('?', '_');
    }

    public static String optString(JSONObject json, String key) {
        if (json.isNull(key)) {
            return null;
        }
        return json.optString(key, null);
    }

    public static List<Integer> getIntList(JSONArray jsonArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jsonArray != null) {
            for (int i = 0; i < jsonArray.length(); i++) {
                arrayList.add(Integer.valueOf(jsonArray.getInt(i)));
            }
        }
        return arrayList;
    }

    public static List<Integer> optIntList(JSONArray jsonArray, List<Integer> failback) throws JSONException {
        if (jsonArray != null) {
            failback = new ArrayList<>();
            if (jsonArray != null) {
                for (int i = 0; i < jsonArray.length(); i++) {
                    failback.add(Integer.valueOf(jsonArray.getInt(i)));
                }
            }
        }
        return failback;
    }

    public static String getValidatedUrlString(JSONObject json, String key, String defaultUrl, ApiHelper apiHelper) {
        URL url;
        try {
            json.get(key);
            String defaultUrl2 = optString(json, key);
            if (TextUtils.isEmpty(defaultUrl2)) {
                HyprMXLog.d("URL for " + key + " is null or empty");
                return defaultUrl;
            }
            try {
                url = new URL(defaultUrl2);
            } catch (IOException e) {
                String str = "URL for " + key + " is invalid";
                HyprMXLog.e(str);
                apiHelper.sendClientError(HyprMXErrorType.HYPRErrorTypeJSONParsingFailure, str, 3);
                url = null;
                defaultUrl2 = defaultUrl;
            }
            if (url == null) {
                return defaultUrl2;
            }
            try {
                url.toURI();
                return defaultUrl2;
            } catch (URISyntaxException e2) {
                String str2 = "URL for " + key + " contains invalid characters";
                HyprMXLog.e(str2);
                apiHelper.sendClientError(HyprMXErrorType.HYPRErrorTypeJSONParsingFailure, str2, 3);
                return defaultUrl;
            }
        } catch (JSONException e3) {
            return defaultUrl;
        }
    }

    public static boolean doesAppSupportMultiWindow(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        try {
            ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities;
            if (activityInfoArr != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    Field field = Class.forName("android.content.pm.ActivityInfo").getField("resizeMode");
                    field.setAccessible(true);
                    int i = field.getInt(activityInfo);
                    if (i != 2 && i == 0) {
                        return false;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
        } catch (ClassNotFoundException e2) {
        } catch (IllegalAccessException e3) {
        } catch (NoSuchFieldException e4) {
        }
        return true;
    }

    public static boolean isValidUrl(String urlToValidate) {
        if (TextUtils.isEmpty(urlToValidate)) {
            HyprMXLog.e("URL is null or empty");
            return false;
        }
        try {
            new URL(urlToValidate).toURI();
            new URL(URLDecoder.decode(urlToValidate, "UTF-8")).toURI();
            return true;
        } catch (UnsupportedEncodingException e) {
            HyprMXLog.e("UnsupportedEncodingException for url " + urlToValidate);
            return false;
        } catch (MalformedURLException e2) {
            HyprMXLog.e(urlToValidate + " is an invalid url.");
            return false;
        } catch (URISyntaxException e3) {
            HyprMXLog.e(urlToValidate + " contains invalid characters");
            return false;
        }
    }
}
