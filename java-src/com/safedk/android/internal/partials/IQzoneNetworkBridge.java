package com.safedk.android.internal.partials;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.d;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: IQzoneSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class IQzoneNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static NetworkInfo connectivityManagerGetNetworkInfo(ConnectivityManager targetInstance, int networkType) {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->connectivityManagerGetNetworkInfo(Landroid/net/ConnectivityManager;I)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            return targetInstance.getNetworkInfo(networkType);
        }
        return null;
    }

    public static boolean networkInfoIsConnected(NetworkInfo targetInstance) {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->networkInfoIsConnected(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            return targetInstance.isConnected();
        }
        return false;
    }

    public static boolean networkInfoIsConnectedOrConnecting(NetworkInfo targetInstance) {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->networkInfoIsConnectedOrConnecting(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            return targetInstance.isConnectedOrConnecting();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlOpenStream(URL targetInstance) throws IOException {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->urlOpenStream(Ljava/net/URL;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InputStream inputStreamOpenStream = targetInstance.openStream();
            NetworkBridge.monitorRequest("com.IQzone", jCurrentTimeMillis, targetInstance.toString());
            return inputStreamOpenStream;
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest("com.IQzone", jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a("com.IQzone", string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest("com.IQzone", jCurrentTimeMillis, string);
            if ((targetInstance instanceof HttpURLConnection) && (inputStreamA instanceof d)) {
                Logger.d("SafeDKNetwork", "following HttpURLConnection:" + targetInstance + " and stream: " + inputStreamA);
                d dVar = (d) inputStreamA;
                HttpURLConnection httpURLConnection = (HttpURLConnection) targetInstance;
                NetworkBridge.b.put(httpURLConnection, dVar);
                dVar.a(httpURLConnection);
            }
            return inputStreamA;
        }
        throw new IOException("Network access denied.");
    }

    public static OutputStream urlConnectionGetOutputStream(URLConnection targetInstance) throws IOException {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            OutputStream outputStream = targetInstance.getOutputStream();
            String string = targetInstance.getURL().toString();
            OutputStream outputStreamA = CreativeInfoManager.a("com.IQzone", string, outputStream);
            NetworkBridge.monitorRequest("com.IQzone", jCurrentTimeMillis, string);
            return outputStreamA;
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.IQzone", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.IQzone", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static String httpUrlConnectionGetResponseMessage(HttpURLConnection targetInstance) throws IOException {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->httpUrlConnectionGetResponseMessage(Ljava/net/HttpURLConnection;)Ljava/lang/String;");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zBooleanValue = ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            String responseMessage = targetInstance.getResponseMessage();
            if (!zBooleanValue) {
                NetworkBridge.monitorRequest("com.IQzone", jCurrentTimeMillis, targetInstance.getURL().toString());
            }
            return responseMessage;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            try {
                d dVarRemove = NetworkBridge.b.remove(targetInstance);
                if (dVarRemove != null) {
                    dVarRemove.a();
                }
            } catch (Throwable th) {
            }
            targetInstance.disconnect();
        }
    }

    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webviewLoadDataWithBaseURL(WebView targetInstance, String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->webviewLoadDataWithBaseURL(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            CreativeInfoManager.a(data, targetInstance.toString(), "com.IQzone");
            targetInstance.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, "com.IQzone");
    }

    public static Object okhttpCallExecute(Object targetInstance) throws IOException {
        Logger.d("IQzoneNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IQzoneNetworkBridge;->okhttpCallExecute(Ljava/lang/Object;)Ljava/lang/Object;");
        if (NetworkBridge.isNetworkEnabled("com.IQzone")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object objInvokeMethod = NetworkBridge.invokeMethod("com.squareup.okhttp.Call", "execute", targetInstance, new Class[0], new Object[0]);
            NetworkBridge.monitorRequest("com.IQzone", jCurrentTimeMillis, "com.IQzone");
            return objInvokeMethod;
        }
        throw new IOException("Network access denied");
    }
}
