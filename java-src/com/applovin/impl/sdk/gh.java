package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class gh extends AppLovinSdkUtils {
    private static final char[] a = null;
    private static final char[] b = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/gh;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/gh;-><clinit>()V");
            safedk_gh_clinit_a302b937b989b9b212a8b7c25782a4c7();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/gh;-><clinit>()V");
        }
    }

    public static double a(long j) {
        return j / 1000.0d;
    }

    public static float a(float f) {
        return 1000.0f * f;
    }

    public static int a(Context context) {
        Resources resources;
        Configuration configuration;
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return 0;
        }
        return configuration.orientation;
    }

    public static int a(String str, int i) {
        return d(str) ? Integer.parseInt(str) : i;
    }

    public static int a(JSONObject jSONObject) {
        int iA = by.a(jSONObject, "video_completion_percent", -1, (AppLovinSdk) null);
        if (iA < 0 || iA > 100) {
            return 95;
        }
        return iA;
    }

    public static Activity a(View view, AppLovinSdk appLovinSdk) {
        if (view == null) {
            return null;
        }
        int i = 0;
        while (i < 1000) {
            i++;
            try {
                Context context = view.getContext();
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } catch (Throwable th) {
                appLovinSdk.getLogger().e("AppLovinUtils", "Encountered error while retrieving activity from view", th);
            }
        }
        return null;
    }

    public static Bitmap a(Context context, int i, int i2) {
        Bitmap bitmapDecodeResource = null;
        FileInputStream fileInputStream = null;
        FileInputStream fileInputStream2 = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(context.getResources(), i);
            new BitmapFactory.Options().inSampleSize = (options.outHeight > i2 || options.outWidth > i2) ? (int) Math.pow(2.0d, (int) Math.ceil(Math.log(((double) i2) / ((double) Math.max(options.outHeight, options.outWidth))) / Math.log(0.5d))) : 1;
            bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
        } catch (Exception e) {
        } finally {
            try {
                fileInputStream.close();
                fileInputStream2.close();
            } catch (Exception e2) {
            }
        }
        return bitmapDecodeResource;
    }

    public static Bitmap a(File file, int i) throws Throwable {
        FileInputStream fileInputStreamFileInputStreamCtor;
        FileInputStream fileInputStreamFileInputStreamCtor2;
        FileInputStream fileInputStream;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            fileInputStreamFileInputStreamCtor2 = AppLovinFilesBridge.fileInputStreamCtor(file);
            try {
                BitmapFactory.decodeStream(fileInputStreamFileInputStreamCtor2, null, options);
                fileInputStreamFileInputStreamCtor2.close();
                int iPow = (options.outHeight > i || options.outWidth > i) ? (int) Math.pow(2.0d, (int) Math.ceil(Math.log(((double) i) / ((double) Math.max(options.outHeight, options.outWidth))) / Math.log(0.5d))) : 1;
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = iPow;
                fileInputStreamFileInputStreamCtor = AppLovinFilesBridge.fileInputStreamCtor(file);
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStreamFileInputStreamCtor, null, options2);
                    fileInputStreamFileInputStreamCtor.close();
                    try {
                        fileInputStreamFileInputStreamCtor2.close();
                        fileInputStreamFileInputStreamCtor.close();
                        return bitmapDecodeStream;
                    } catch (Exception e) {
                        return bitmapDecodeStream;
                    }
                } catch (Exception e2) {
                    fileInputStream = fileInputStreamFileInputStreamCtor;
                    try {
                        fileInputStreamFileInputStreamCtor2.close();
                        fileInputStream.close();
                    } catch (Exception e3) {
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    try {
                        fileInputStreamFileInputStreamCtor2.close();
                        fileInputStreamFileInputStreamCtor.close();
                    } catch (Exception e4) {
                    }
                    throw th;
                }
            } catch (Exception e5) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStreamFileInputStreamCtor = null;
            }
        } catch (Exception e6) {
            fileInputStream = null;
            fileInputStreamFileInputStreamCtor2 = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStreamFileInputStreamCtor = null;
            fileInputStreamFileInputStreamCtor2 = null;
        }
    }

    public static p a(JSONObject jSONObject, AppLovinSdkImpl appLovinSdkImpl) {
        return p.a(AppLovinAdSize.fromString(by.a(jSONObject, "ad_size", (String) null, appLovinSdkImpl)), AppLovinAdType.fromString(by.a(jSONObject, "ad_type", (String) null, appLovinSdkImpl)), q.a(by.a(jSONObject, "type", q.b.toString(), appLovinSdkImpl)), by.a(jSONObject, "zone_id", (String) null, appLovinSdkImpl), appLovinSdkImpl);
    }

    public static AppLovinAd a(AppLovinAd appLovinAd, AppLovinSdk appLovinSdk) {
        if (!(appLovinAd instanceof au)) {
            return appLovinAd;
        }
        au auVar = (au) appLovinAd;
        AppLovinAd appLovinAdDequeueAd = ((AppLovinAdServiceImpl) appLovinSdk.getAdService()).dequeueAd(auVar.t());
        appLovinSdk.getLogger().d("AppLovinUtils", "Dequeued ad for dummy ad: " + appLovinAdDequeueAd);
        if (appLovinAdDequeueAd == null) {
            return appLovinAdDequeueAd;
        }
        auVar.a(appLovinAdDequeueAd);
        ((s) appLovinAdDequeueAd).a(auVar);
        return appLovinAdDequeueAd;
    }

    public static String a(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (i > str.length()) {
            i = str.length();
        }
        return str.substring(0, i);
    }

    public static String a(String str) {
        return (str == null || str.length() <= 4) ? "NOKEY" : str.substring(str.length() - 4);
    }

    public static String a(String str, AppLovinSdkImpl appLovinSdkImpl) {
        return a(str, (Integer) appLovinSdkImpl.get(ee.v), (String) appLovinSdkImpl.get(ee.u));
    }

    private static String a(String str, Integer num, String str2) {
        if (str2 == null) {
            throw new IllegalArgumentException("No algorithm specified");
        }
        if (str == null || str.length() < 1) {
            return "";
        }
        if (str2.length() < 1 || "none".equals(str2)) {
            return str;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(str.getBytes("UTF-8"));
            String strA = a(messageDigest.digest());
            return (strA == null || num.intValue() <= 0) ? strA : strA.substring(0, Math.min(num.intValue(), strA.length()));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Programming error: UTF-8 is not know encoding", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("Unknown algorithm \"" + str2 + "\"", e2);
        }
    }

    public static String a(String str, String str2) {
        if (str == null) {
            str = "";
        }
        return str2.replace("{PLACEMENT}", c(str));
    }

    static String a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(Constants.RequestParameters.AMPERSAND);
            }
            sb.append((Object) entry.getKey()).append('=').append((Object) entry.getValue());
        }
        return sb.toString();
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("No data specified");
        }
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            cArr[i * 2] = a[(bArr[i] & 240) >>> 4];
            cArr[(i * 2) + 1] = a[bArr[i] & 15];
        }
        return new String(cArr);
    }

    public static void a(AppLovinAdLoadListener appLovinAdLoadListener, p pVar, int i, AppLovinSdk appLovinSdk) {
        if (appLovinAdLoadListener != null) {
            try {
                if (appLovinAdLoadListener instanceof ax) {
                    ((ax) appLovinAdLoadListener).a(pVar, i);
                } else {
                    appLovinAdLoadListener.failedToReceiveAd(i);
                }
            } catch (Throwable th) {
                appLovinSdk.getLogger().e("AppLovinUtils", "Unable process a failure to receive an ad", th);
            }
        }
    }

    static void a(String str, Boolean bool, Map<String, String> map) {
        if (bool.booleanValue()) {
            map.put(str, Boolean.toString(true));
        }
    }

    static void a(String str, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    public static boolean a() {
        Bundle bundleD;
        Context staticApplicationContext = AppLovinSdkImpl.getStaticApplicationContext();
        return (staticApplicationContext == null || (bundleD = d(staticApplicationContext)) == null || !bundleD.containsKey("applovin.sdk.verbose_logging")) ? false : true;
    }

    public static boolean a(int i, int i2) {
        return (i & i2) != 0;
    }

    public static boolean a(ar arVar, Context context, AppLovinSdkImpl appLovinSdkImpl) {
        return arVar != null && (arVar.b() || arVar.d() == null || appLovinSdkImpl.getFileManager().a(arVar.d().getLastPathSegment(), context));
    }

    public static boolean a(AppLovinAd appLovinAd, AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinAd == null) {
            appLovinSdkImpl.getLogger().userError("AppLovinUtils", "Failing ad display - ad is null.");
            return false;
        }
        if (((s) appLovinAd).m() == q.b) {
            return true;
        }
        if (aj.a(appLovinSdkImpl.getApplicationContext(), appLovinSdkImpl) || ((Boolean) appLovinSdkImpl.get(ee.cG)).booleanValue()) {
            return true;
        }
        appLovinSdkImpl.getLogger().userError("AppLovinUtils", "Failing ad display due to no internet connection.");
        return false;
    }

    public static boolean a(String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static long b(float f) {
        return Math.round(f);
    }

    public static String b(String str) {
        return a(str, (Integer) (-1), "SHA-1");
    }

    public static boolean b(Context context) {
        Bundle bundleD;
        if (context == null) {
            context = AppLovinSdkImpl.getStaticApplicationContext();
        }
        return (context == null || (bundleD = d(context)) == null || !bundleD.getBoolean("applovin.sdk.test_ads", false)) ? false : true;
    }

    public static long c(float f) {
        return b(a(f));
    }

    public static String c(String str) {
        if (!isValidString(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException(e);
        }
    }

    public static boolean c(Context context) {
        Bundle bundleD;
        if (context == null) {
            context = AppLovinSdkImpl.getStaticApplicationContext();
        }
        return (context == null || (bundleD = d(context)) == null || !bundleD.getBoolean("applovin.sdk.verbose_logging", false)) ? false : true;
    }

    public static Bundle d(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(AppLovinLogger.SDK_TAG, "Unable to retrieve application metadata", e);
            return null;
        }
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char cCharAt = str.charAt(0);
        int i = (cCharAt == '-' || cCharAt == '+') ? 1 : 0;
        int length = str.length();
        if (i == 1 && length == 1) {
            return false;
        }
        while (i < length) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
            i++;
        }
        return true;
    }

    public static int e(String str) {
        return a(str, 0);
    }

    static void safedk_gh_clinit_a302b937b989b9b212a8b7c25782a4c7() {
        a = "0123456789abcdef".toCharArray();
        b = "-'".toCharArray();
    }
}
