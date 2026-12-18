package com.safedk.android.internal.partials;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.webkit.WebView;
import com.mopub.common.Constants;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.a.c;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.d;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.f;
import com.safedk.android.utils.g;
import io.fabric.sdk.android.services.network.HttpRequest;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
public class NetworkBridge {
    private static final String d = "SafeDKNetwork";
    private static final String e = "";
    private static Map<Integer, Pair<Long, String>> f = new HashMap();
    public static ConcurrentHashMap<String, Pair<Long, String>> a = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<HttpURLConnection, d> b = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<Integer, RequestInfo> c = new ConcurrentHashMap<>();

    public static class RequestInfo {
        private String a;
        private String b;
        private String c = null;
        private StringBuffer d = new StringBuffer();

        public RequestInfo(String sdkPackageName, String url) {
            this.a = null;
            this.b = null;
            this.a = sdkPackageName;
            this.b = url;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            if (this.c == null) {
                this.c = this.d.toString();
            }
            return this.c;
        }

        public void a(String str) {
            this.d.append(str);
        }

        public String toString() {
            return "Info{" + this.a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.b + "}";
        }

        public void b(String str) {
            this.b = str;
        }
    }

    public static boolean isNetworkEnabled(String sdkPackageName) {
        try {
            boolean zD = SafeDK.getInstance() != null ? SafeDK.getInstance().a(sdkPackageName).d() : true;
            Logger.d(SdksMapping.getSdkNameByPackage(sdkPackageName) + "Network", "Network enabled = " + zD);
            if (!zD && SafeDK.getInstance().h()) {
                new Handler(Looper.getMainLooper()).post(new f(sdkPackageName, "network"));
                return zD;
            }
            return zD;
        } catch (Throwable th) {
            try {
                Logger.e(d, "Failed to retrieve network toggle", th);
                new c().b(th);
            } catch (Throwable th2) {
            }
            return true;
        }
    }

    public static boolean shouldCollectSDKHosts(String sdkPackageName) {
        try {
            if (SafeDK.getInstance() != null) {
                return SafeDK.getInstance().a(sdkPackageName).s();
            }
            return false;
        } catch (Throwable th) {
            try {
                Logger.e(d, "Failed to retrieve collect url toggle", th);
                new c().b(th);
                return false;
            } catch (Throwable th2) {
                return false;
            }
        }
    }

    public static void monitorRequest(String sdkPackageName, long startTime, String url) {
        monitorRequest(sdkPackageName, startTime, url, Constants.HTTP);
    }

    public static void monitorRequest(String sdkPackageName, long startTime, String url, String requestType) {
        try {
            Logger.d("caught url", url);
            if (SafeDK.getInstance().a() && StatsReporter.b()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - startTime;
                if (jCurrentTimeMillis > 1 && !url.startsWith("file://")) {
                    Logger.d("report url", "requestTime = " + jCurrentTimeMillis + ", url = " + url + ", sdkPackageName = " + sdkPackageName);
                    StatsCollector.b().a(new NetworkStatsEvent(sdkPackageName, requestType, jCurrentTimeMillis, shouldCollectSDKHosts(sdkPackageName) ? url : null));
                }
            }
        } catch (Throwable th) {
            Logger.e(d, "Caught exception", th);
            new c().b(th);
        }
    }

    public static void disposeOfConnectionToStreamMapping(HttpURLConnection connection) {
        try {
            b.remove(connection);
        } catch (Throwable th) {
            Logger.e(d, "Caught exception", th);
            new c().b(th);
        }
    }

    public static void logWebviewLoadURLRequest(WebView webview, String url) {
        try {
            Logger.d(com.ironsource.sdk.constants.Constants.ParametersKeys.WEB_VIEW, "loadUrl " + webview.getId());
            Logger.d(com.ironsource.sdk.constants.Constants.ParametersKeys.WEB_VIEW, "url = " + url);
            if (url != null) {
                BrandSafetyUtils.a(url);
            }
            f.put(Integer.valueOf(webview.getId()), new Pair<>(Long.valueOf(System.currentTimeMillis()), url));
        } catch (Throwable th) {
            Logger.e(d, "caught exception", th);
            new c().b(th);
        }
    }

    public static void logWebviewPageFinished(WebView webview, String url, String sdkPackageName) {
        try {
            Logger.d(com.ironsource.sdk.constants.Constants.ParametersKeys.WEB_VIEW, "pageFinished " + webview.getId());
            if (f.containsKey(Integer.valueOf(webview.getId()))) {
                Pair<Long, String> pairRemove = f.remove(Integer.valueOf(webview.getId()));
                monitorRequest(sdkPackageName, ((Long) pairRemove.first).longValue(), (String) pairRemove.second, com.ironsource.sdk.constants.Constants.ParametersKeys.WEB_VIEW);
            }
        } catch (Throwable th) {
            Logger.e(d, "caught exception", th);
            new c().b(th);
        }
    }

    public static Object invokeMethod(String className, String methodName, Object targetInstance, Class[] parametersTypes, Object[] paramaterValues) throws IOException {
        try {
            Method declaredMethod = Class.forName(className).getDeclaredMethod(methodName, parametersTypes);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(targetInstance, paramaterValues);
        } catch (ClassNotFoundException e2) {
            throw new IOException("Network access denied", e2.getCause());
        } catch (IllegalAccessException e3) {
            throw new IOException("Network access denied", e3.getCause());
        } catch (NoSuchMethodException e4) {
            throw new IOException("Network access denied", e4.getCause());
        } catch (InvocationTargetException e5) {
            throw new IOException("Network access denied", e5.getCause());
        } catch (Throwable th) {
            new c().b(th);
            throw new IOException("error occurred while trying to access network");
        }
    }

    public static String getFabricUrl(HttpRequest request) {
        URL url = (URL) g.a(request, "url");
        return url == null ? "" : url.toString();
    }
}
