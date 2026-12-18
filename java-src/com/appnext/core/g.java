package com.appnext.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebView;
import com.google.android.gms.games.GamesStatusCodes;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.outfit7.funnetworks.util.RESTClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextFilesBridge;
import com.safedk.android.internal.partials.AppNextNetworkBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PushbackInputStream;
import java.io.StringWriter;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpRetryException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final boolean DEBUG = false;
    public static final String VID = "2.3.0.469";
    static final int jm = 8000;
    private static final String lA = "expiredTimems";
    private static double lB = 0.0d;
    private static HashMap<String, Bitmap> lC = null;
    private static String lD = null;
    private static String lE = null;
    private static String lF = null;
    public static final Executor lG = null;
    private static final String lz = "encryptKeys";

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/g;-><clinit>()V");
            safedk_g_clinit_b1c2f89726d354bc66ce73478e1934bd();
            startTimeStats.stopMeasure("Lcom/appnext/core/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_b1c2f89726d354bc66ce73478e1934bd() {
        CookieHandler.setDefault(new CookieManager());
        dd();
        lB = -1.0d;
        lD = "";
        lE = "";
        lF = "";
        lG = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors() + 1, (Runtime.getRuntime().availableProcessors() * 2) + 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactory() { // from class: com.appnext.core.g.1
            private final AtomicInteger lH = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "AsyncTask #" + this.lH.getAndIncrement());
            }
        });
        lC = new HashMap<>();
    }

    public static String u(Context context) {
        return c(context, true);
    }

    public static String c(Context context, boolean z) {
        String strB;
        if (context == null || context.getApplicationContext() == null) {
            return "";
        }
        try {
            try {
                Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                strB = AdsIDHelper.a(context.getApplicationContext(), z);
            } catch (Throwable th) {
                if (!lE.equals("")) {
                    return lE;
                }
                return "";
            }
        } catch (ClassNotFoundException e) {
            strB = "";
        }
        if (strB == null || strB.equals("")) {
            strB = f.b(context.getApplicationContext(), z);
            if (strB.equals("")) {
                if (z) {
                    try {
                        if (d.r(context.getApplicationContext()).cW()) {
                            return "";
                        }
                    } catch (Throwable th2) {
                        strB = "";
                    }
                }
                return d.r(context.getApplicationContext()).getId();
            }
        }
        lE = strB;
        return strB;
    }

    static void v(Context context) {
        try {
            WebView webView = new WebView(context);
            aK(webView.getSettings().getUserAgentString());
            webView.destroy();
        } catch (Throwable th) {
        }
    }

    static String cZ() {
        return lD;
    }

    private static void aK(String str) {
        lD = str;
    }

    public static String da() {
        try {
            return URLEncoder.encode("android " + Build.VERSION.SDK_INT + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Build.MANUFACTURER + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Build.MODEL, "UTF-8");
        } catch (Throwable th) {
            c(th);
            return "android";
        }
    }

    public static int db() {
        Runtime runtime = Runtime.getRuntime();
        return (int) ((runtime.maxMemory() / 1048576) - ((runtime.totalMemory() - runtime.freeMemory()) / 1048576));
    }

    public static String a(String str, HashMap<String, String> map) throws IOException {
        return a(str, map, true, 8000);
    }

    public static String a(String str, HashMap<String, String> map, boolean z) throws IOException {
        return a(str, map, z, 8000);
    }

    public static String a(String str, HashMap<String, String> map, int i) throws IOException {
        return a(str, map, true, i);
    }

    public static String a(String str, HashMap<String, String> map, boolean z, int i) throws IOException {
        return new String(b(str, map, z, i, com.appnext.base.b.c.a.HashMap), "UTF-8");
    }

    public static String e(String str, ArrayList<Pair<String, String>> arrayList) throws IOException {
        return a(str, arrayList, 8000);
    }

    public static String a(String str, ArrayList<Pair<String, String>> arrayList, int i) throws IOException {
        return new String(b(str, arrayList, true, i, com.appnext.base.b.c.a.ArrayList), "UTF-8");
    }

    public static String b(String str, JSONObject jSONObject) throws IOException {
        return new String(b(str, jSONObject, true, 8000, com.appnext.base.b.c.a.JSONObject), "UTF-8");
    }

    public static byte[] a(String str, Object obj, boolean z, int i) throws IOException {
        return b(str, obj, z, i, com.appnext.base.b.c.a.HashMap);
    }

    private static boolean aL(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("aid")) {
                return false;
            }
            String string = jSONObject.getString("aid");
            return !TextUtils.isEmpty(string) && string.equals(u(com.appnext.base.b.d.getContext()));
        } catch (Throwable th) {
            return false;
        }
    }

    private static boolean aM(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(lA)) {
                return System.currentTimeMillis() >= jSONObject.getLong(lA);
            }
            return true;
        } catch (Throwable th) {
            return true;
        }
    }

    public static byte[] a(String str, Object obj, boolean z, int i, com.appnext.base.b.c.a aVar) throws Exception {
        Throwable th;
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        String string = com.appnext.base.b.i.cE().getString(lz, null);
        if (TextUtils.isEmpty(string) || !aL(string) || aM(string)) {
            com.appnext.base.b.l.k("encrypted", "go to server for secret");
            HashMap map = new HashMap();
            map.put("aid", com.appnext.base.b.h.cD().aD(u(com.appnext.base.b.d.getContext())));
            try {
                byte[] bArrB = b(com.appnext.base.b.c.cw() + "/api/token", map, false, 15000, com.appnext.base.b.c.a.HashMap);
                if (bArrB == null) {
                    return null;
                }
                string = new String(bArrB, "UTF-8");
                com.appnext.base.b.l.k("encrypted", string);
                JSONObject jSONObject = new JSONObject(string);
                jSONObject.put("aid", u(com.appnext.base.b.d.getContext()));
                jSONObject.put(lA, (System.currentTimeMillis() + (jSONObject.getLong("expire") * 1000)) - 10000);
                com.appnext.base.b.i.cE().putString(lz, jSONObject.toString());
            } catch (Throwable th2) {
                throw new Exception(th2.getMessage());
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject(string);
            if (!jSONObject2.has("secret") || !jSONObject2.has("rnd")) {
                return null;
            }
            String string2 = jSONObject2.getString("rnd");
            String string3 = jSONObject2.getString("secret");
            URL url = new URL(str);
            X("encryptedHttpRequest " + str);
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) AppNextNetworkBridge.urlOpenConnection(url);
                try {
                    httpURLConnection2.setReadTimeout(i);
                    httpURLConnection2.setConnectTimeout(i);
                    httpURLConnection2.setRequestProperty("Accept-Encoding", RESTClient.GZIP);
                    httpURLConnection2.setRequestProperty(Values.USER_AGENT, cZ());
                    httpURLConnection2.setRequestProperty("rnd", string2);
                    String strU = u(com.appnext.base.b.d.getContext());
                    if (TextUtils.isEmpty(strU)) {
                        Object objA = com.appnext.base.b.k.a(com.appnext.base.b.c.jP, com.appnext.base.b.c.a.String);
                        if (objA == null || !(objA instanceof String)) {
                            if (0 != 0) {
                                inputStream.close();
                            }
                            if (httpURLConnection2 != null) {
                                AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                            }
                            return null;
                        }
                        strU = (String) objA;
                    } else {
                        com.appnext.base.b.k.e(com.appnext.base.b.c.jP, strU, com.appnext.base.b.c.a.String);
                    }
                    if (TextUtils.isEmpty(strU)) {
                        if (0 != 0) {
                            inputStream.close();
                        }
                        if (httpURLConnection2 != null) {
                            AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                        }
                        return null;
                    }
                    httpURLConnection2.setRequestProperty("aid", com.appnext.base.b.h.cD().aD(strU));
                    if (obj != null) {
                        httpURLConnection2.setDoOutput(true);
                        httpURLConnection2.setRequestMethod(Values.POST);
                        if (aVar == com.appnext.base.b.c.a.JSONObject || aVar == com.appnext.base.b.c.a.JSONArray) {
                            httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                            X("report params " + obj.toString());
                        }
                        String strB = "";
                        if (aVar == com.appnext.base.b.c.a.JSONArray) {
                            strB = ((JSONArray) obj).toString();
                        } else if (aVar == com.appnext.base.b.c.a.JSONObject) {
                            strB = ((JSONObject) obj).toString();
                        } else if (aVar == com.appnext.base.b.c.a.HashMap) {
                            ArrayList arrayList = new ArrayList();
                            for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                                arrayList.add(new Pair(entry.getKey(), entry.getValue()));
                            }
                            strB = b(arrayList, z);
                        } else if (aVar == com.appnext.base.b.c.a.ArrayList) {
                            strB = b((ArrayList) obj, z);
                        }
                        byte[] bArrH = com.appnext.base.b.h.cD().h(strB, string3);
                        OutputStream outputStreamUrlConnectionGetOutputStream = AppNextNetworkBridge.urlConnectionGetOutputStream(httpURLConnection2);
                        if (bArrH != null) {
                            outputStreamUrlConnectionGetOutputStream.write(bArrH);
                        }
                        outputStreamUrlConnectionGetOutputStream.close();
                    }
                    int iHttpUrlConnectionGetResponseCode = AppNextNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection2);
                    try {
                        if (iHttpUrlConnectionGetResponseCode == 200) {
                            InputStream inputStreamUrlConnectionGetInputStream = AppNextNetworkBridge.urlConnectionGetInputStream(httpURLConnection2);
                            byte[] bArrC = c(b(inputStreamUrlConnectionGetInputStream));
                            if (inputStreamUrlConnectionGetInputStream != null) {
                                inputStreamUrlConnectionGetInputStream.close();
                            }
                            if (httpURLConnection2 != null) {
                                AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                            }
                            return bArrC;
                        }
                        if (iHttpUrlConnectionGetResponseCode != 301 && iHttpUrlConnectionGetResponseCode != 302 && iHttpUrlConnectionGetResponseCode != 303) {
                            throw new HttpRetryException(new String(c(httpURLConnection2.getErrorStream()), "UTF-8"), iHttpUrlConnectionGetResponseCode);
                        }
                        byte[] bArrB2 = b(httpURLConnection2.getHeaderField("Location"), obj, z, i, aVar);
                        if (0 != 0) {
                            inputStream.close();
                        }
                        if (httpURLConnection2 != null) {
                            AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                        }
                        return bArrB2;
                    } catch (Throwable th3) {
                        th = th3;
                        httpURLConnection = httpURLConnection2;
                        if (inputStream != 0) {
                            inputStream.close();
                        }
                        if (httpURLConnection != null) {
                            AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnection = httpURLConnection2;
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = null;
            }
        } catch (Throwable th6) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public static byte[] b(String str, Object obj, boolean z, int i, com.appnext.base.b.c.a aVar) throws Throwable {
        Throwable th;
        ?? r3;
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        URL url = new URL(str);
        X("performURLCall " + str);
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) AppNextNetworkBridge.urlOpenConnection(url);
            try {
                httpURLConnection2.setReadTimeout(i);
                httpURLConnection2.setConnectTimeout(i);
                httpURLConnection2.setRequestProperty("Accept-Encoding", RESTClient.GZIP);
                httpURLConnection2.setRequestProperty(Values.USER_AGENT, cZ());
                if (obj != null) {
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setRequestMethod(Values.POST);
                    if (aVar == com.appnext.base.b.c.a.JSONObject || aVar == com.appnext.base.b.c.a.JSONArray) {
                        httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                        X("report params " + obj.toString());
                    }
                    OutputStream outputStreamUrlConnectionGetOutputStream = AppNextNetworkBridge.urlConnectionGetOutputStream(httpURLConnection2);
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStreamUrlConnectionGetOutputStream, "UTF-8"));
                    if (aVar == com.appnext.base.b.c.a.JSONArray) {
                        bufferedWriter.write(((JSONArray) obj).toString());
                    } else if (aVar == com.appnext.base.b.c.a.JSONObject) {
                        bufferedWriter.write(((JSONObject) obj).toString());
                    } else if (aVar == com.appnext.base.b.c.a.HashMap) {
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
                        }
                        bufferedWriter.write(b(arrayList, z));
                    } else if (aVar == com.appnext.base.b.c.a.ArrayList) {
                        bufferedWriter.write(b((ArrayList) obj, z));
                    }
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStreamUrlConnectionGetOutputStream.close();
                }
                int iHttpUrlConnectionGetResponseCode = AppNextNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection2);
                r3 = 200;
                try {
                    if (iHttpUrlConnectionGetResponseCode == 200) {
                        InputStream inputStreamUrlConnectionGetInputStream = AppNextNetworkBridge.urlConnectionGetInputStream(httpURLConnection2);
                        byte[] bArrC = c(b(inputStreamUrlConnectionGetInputStream));
                        if (inputStreamUrlConnectionGetInputStream != null) {
                            inputStreamUrlConnectionGetInputStream.close();
                        }
                        if (httpURLConnection2 != null) {
                            AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                        }
                        return bArrC;
                    }
                    if (iHttpUrlConnectionGetResponseCode != 301 && iHttpUrlConnectionGetResponseCode != 302 && iHttpUrlConnectionGetResponseCode != 303) {
                        throw new HttpRetryException(new String(c(httpURLConnection2.getErrorStream()), "UTF-8"), iHttpUrlConnectionGetResponseCode);
                    }
                    byte[] bArrB = b(httpURLConnection2.getHeaderField("Location"), obj, z, i, aVar);
                    if (0 != 0) {
                        inputStream.close();
                    }
                    if (httpURLConnection2 != null) {
                        AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                    }
                    return bArrB;
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpURLConnection2;
                    if (r3 != 0) {
                        r3.close();
                    }
                    if (httpURLConnection != null) {
                        AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r3 = 0;
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th4) {
            th = th4;
            r3 = 0;
            httpURLConnection = null;
        }
    }

    public static InputStream b(InputStream inputStream) throws IOException {
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 2);
        byte[] bArr = new byte[2];
        try {
            pushbackInputStream.unread(bArr, 0, pushbackInputStream.read(bArr));
            return (bArr[0] == 31 && bArr[1] == -117) ? new GZIPInputStream(pushbackInputStream) : pushbackInputStream;
        } catch (Throwable th) {
            return inputStream;
        }
    }

    private static byte[] c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static Bitmap aN(String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        Throwable th;
        HttpURLConnection httpURLConnection2;
        Bitmap bitmap;
        try {
            if (lC.get(str) != null) {
                bitmap = lC.get(str);
                if (0 != 0) {
                    AppNextNetworkBridge.httpUrlConnectionDisconnect(null);
                }
            } else {
                URL url = new URL(str);
                X("performURLCall " + str);
                httpURLConnection = (HttpURLConnection) AppNextNetworkBridge.urlOpenConnection(url);
                try {
                    httpURLConnection.setDoInput(true);
                    AppNextNetworkBridge.urlConnectionConnect(httpURLConnection);
                    InputStream inputStreamUrlConnectionGetInputStream = AppNextNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamUrlConnectionGetInputStream);
                    inputStreamUrlConnectionGetInputStream.close();
                    if (bitmapDecodeStream == null) {
                        if (httpURLConnection != null) {
                            AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                        }
                        bitmap = null;
                    } else {
                        if (!lC.containsKey(str)) {
                            lC.put(str, bitmapDecodeStream);
                        }
                        if (httpURLConnection != null) {
                            AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                        }
                        bitmap = bitmapDecodeStream;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 == null) {
                        throw th;
                    }
                    AppNextNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                    throw th;
                }
            }
            return bitmap;
        } catch (Throwable th3) {
            httpURLConnection = null;
        }
    }

    private static String b(List<Pair<String, String>> list, boolean z) {
        boolean z2;
        boolean z3;
        StringBuilder sb = new StringBuilder();
        boolean z4 = true;
        for (Pair<String, String> pair : list) {
            try {
                if (pair.first != null && pair.second != null) {
                    StringBuilder sb2 = new StringBuilder();
                    if (z4) {
                        z3 = false;
                    } else {
                        sb2.append(Constants.RequestParameters.AMPERSAND);
                        z3 = z4;
                    }
                    if (z) {
                        try {
                            sb2.append(URLEncoder.encode(URLDecoder.decode((String) pair.first, "UTF-8"), "UTF-8"));
                            sb2.append(Constants.RequestParameters.EQUAL);
                            sb2.append(URLEncoder.encode(URLDecoder.decode((String) pair.second, "UTF-8"), "UTF-8"));
                        } catch (Throwable th) {
                            z2 = z3;
                        }
                    } else {
                        sb2.append(URLEncoder.encode((String) pair.first, "UTF-8"));
                        sb2.append(Constants.RequestParameters.EQUAL);
                        sb2.append(URLEncoder.encode((String) pair.second, "UTF-8"));
                    }
                    X("params: key: " + ((String) pair.first) + " value: " + ((String) pair.second));
                    sb.append((CharSequence) sb2);
                    z2 = z3;
                    z4 = z2;
                }
            } catch (Throwable th2) {
                z2 = z4;
            }
        }
        X("raw params: " + sb.toString());
        return sb.toString();
    }

    public static int a(Context context, float f) {
        return (int) ((context.getResources().getDisplayMetrics().densityDpi / 160.0f) * f);
    }

    public static void a(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9) {
        try {
            AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.g.2
                @Override // java.lang.Runnable
                public void run() {
                    String strEncode = "";
                    String strEncode2 = "";
                    try {
                        strEncode = URLEncoder.encode(str5.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "_"), "UTF-8");
                    } catch (Throwable th) {
                    }
                    try {
                        strEncode2 = URLEncoder.encode(str6.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "_"), "UTF-8");
                    } catch (Throwable th2) {
                    }
                    Object[] objArr = new Object[10];
                    objArr[0] = str;
                    objArr[1] = str2;
                    objArr[2] = Constants.ErrorCodes.GET_APPS_INSTALL_TIME;
                    objArr[3] = str3;
                    objArr[4] = strEncode;
                    objArr[5] = str4;
                    objArr[6] = strEncode2;
                    objArr[7] = str7;
                    objArr[8] = str8.equals("") ? "0" : str8;
                    objArr[9] = str9.equals("") ? "0" : str9;
                    String str10 = String.format("https://admin.appnext.com/tp12.aspx?tid=%s&vid=%s&osid=%s&auid=%s&session_id=%s&pid=%s&ref=%s&ads_type=%s&bid=%s&cid=%s", objArr);
                    try {
                        g.X("report: " + str10);
                        g.a(str10, (HashMap<String, String>) null);
                    } catch (Throwable th3) {
                        g.X("report error: " + th3.getMessage());
                    }
                }
            }));
        } catch (Throwable th) {
        }
    }

    private static void a(final Context context, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8) {
        try {
            AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.g.3
                @Override // java.lang.Runnable
                public void run() {
                    String strZ = "";
                    try {
                        strZ = g.z(context);
                    } catch (Throwable th) {
                    }
                    g.a(str, str2, str3, str4, strZ, str5, str6, str7, str8);
                }
            }));
        } catch (Throwable th) {
        }
    }

    public static boolean h(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 128);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public static String p(String str, String str2) {
        String str3 = null;
        String cookie = android.webkit.CookieManager.getInstance().getCookie(str);
        if (cookie == null) {
            return "";
        }
        String[] strArrSplit = cookie.split(";");
        for (String str4 : strArrSplit) {
            if (str4.contains(str2)) {
                str3 = str4.split(Constants.RequestParameters.EQUAL)[1];
            }
        }
        return str3;
    }

    public static String w(Context context) {
        if (context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) {
            return "Unknown";
        }
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = AppNextNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        if (networkInfoConnectivityManagerGetActiveNetworkInfo == null || !AppNextNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
            return "-";
        }
        if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() == 1) {
            return "wifi";
        }
        if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() == 0) {
            return "" + networkInfoConnectivityManagerGetActiveNetworkInfo.getSubtype();
        }
        return "Unknown";
    }

    public static String x(Context context) {
        if (context == null || context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) {
            return "Unknown";
        }
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = AppNextNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        if (networkInfoConnectivityManagerGetActiveNetworkInfo == null || !AppNextNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
            return "-";
        }
        if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() == 1) {
            return "wifi";
        }
        if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() == 0) {
            switch (networkInfoConnectivityManagerGetActiveNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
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
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return "Unknown";
            }
        }
        return "Unknown";
    }

    public static int aO(String str) {
        switch (str.toLowerCase(Locale.US)) {
            case "2g":
                return 0;
            case "3g":
                return 1;
            case "4g":
                return 2;
            case "wifi":
                return 3;
            default:
                return -1;
        }
    }

    public static String b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(AppNextFilesBridge.printWriterCtor(stringWriter));
        String string = stringWriter.toString();
        return string.length() > 512 ? string.substring(0, 512) : string;
    }

    public static boolean g(Context context, String str) {
        return (context == null || TextUtils.isEmpty(str) || context.checkPermission(str, Process.myPid(), Process.myUid()) != 0) ? false : true;
    }

    public static double dc() {
        return lB;
    }

    private static synchronized double dd() {
        double totalRxBytes = -1.0d;
        synchronized (g.class) {
            if (lB > -1.0d || lB > 0.0d) {
                totalRxBytes = lB;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long totalRxBytes2 = TrafficStats.getTotalRxBytes();
                try {
                    URLConnection uRLConnectionUrlOpenConnection = AppNextNetworkBridge.urlOpenConnection(new URL("https://cdn.appnext.com/banner/appnext.mp4"));
                    uRLConnectionUrlOpenConnection.setUseCaches(false);
                    uRLConnectionUrlOpenConnection.setReadTimeout(GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND);
                    uRLConnectionUrlOpenConnection.setConnectTimeout(GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND);
                    AppNextNetworkBridge.urlConnectionConnect(uRLConnectionUrlOpenConnection);
                    InputStream inputStreamUrlConnectionGetInputStream = AppNextNetworkBridge.urlConnectionGetInputStream(uRLConnectionUrlOpenConnection);
                    try {
                        do {
                        } while (inputStreamUrlConnectionGetInputStream.read(new byte[1024]) != -1);
                        inputStreamUrlConnectionGetInputStream.close();
                        totalRxBytes = ((TrafficStats.getTotalRxBytes() - totalRxBytes2) / ((System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0d)) / 1024.0d;
                        lB = totalRxBytes;
                    } catch (Throwable th) {
                        try {
                            inputStreamUrlConnectionGetInputStream.close();
                        } catch (Throwable th2) {
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                }
            }
        }
        return totalRxBytes;
    }

    public static String y(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager.getSimState() != 5) {
            return "";
        }
        String simOperator = telephonyManager.getSimOperator();
        return simOperator.substring(0, 3) + "_" + simOperator.substring(3);
    }

    public static String cB() {
        return Locale.getDefault().getLanguage();
    }

    public static String z(Context context) {
        if (lF.equals("")) {
            synchronized ("2.3.0.469") {
                if (lF.equals("")) {
                    lF = A(context);
                }
            }
        }
        return lF;
    }

    public static String A(Context context) {
        String strU = u(context);
        return strU.equals("") ? g(32) : aP(strU + "_" + (System.currentTimeMillis() / 1000));
    }

    private static String aP(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(CommonMD5.TAG);
            messageDigest.reset();
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            int length = bArrDigest.length;
            StringBuilder sb = new StringBuilder(length << 1);
            for (int i = 0; i < length; i++) {
                sb.append(Character.forDigit((bArrDigest[i] & 240) >> 4, 16));
                sb.append(Character.forDigit(bArrDigest[i] & 15, 16));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            return g(32);
        }
    }

    private static String g(int i) {
        char[] charArray = "0123456789abcdef".toCharArray();
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(charArray[random.nextInt(charArray.length)]);
        }
        return sb.toString();
    }

    public static String O(String str) {
        String strSubstring = str.substring(str.lastIndexOf("/") + 1);
        if (strSubstring.contains("?")) {
            strSubstring = strSubstring.substring(0, strSubstring.indexOf("?"));
        }
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("rnd");
            if (queryParameter != null && !queryParameter.equals("")) {
                return strSubstring.substring(0, strSubstring.lastIndexOf(46)) + "_" + queryParameter + strSubstring.substring(strSubstring.lastIndexOf(46));
            }
            return strSubstring;
        } catch (Throwable th) {
            return strSubstring;
        }
    }

    public static String f(AppnextAd appnextAd) {
        return "https://www.appnext.com/privacy_policy/index.html?z=" + new Random().nextInt(10) + appnextAd.getZoneID() + new Random().nextInt(10) + (appnextAd.isGdpr() ? "&edda=1&geo=" + appnextAd.getCountry() : "");
    }

    public static boolean B(Context context) {
        try {
            if (context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) {
                a("http://www.appnext.com/myid.html", (HashMap<String, String>) null);
            } else {
                NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = AppNextNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
                if (networkInfoConnectivityManagerGetActiveNetworkInfo == null || !AppNextNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
                    throw new IOException();
                }
            }
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public static void X(String str) {
    }

    public static void c(Throwable th) {
    }

    public static void b(File file) {
        if (file.isDirectory()) {
            for (File file2 : AppNextFilesBridge.fileListFiles(file)) {
                b(file2);
            }
        }
        AppNextFilesBridge.fileDelete(file);
    }
}
