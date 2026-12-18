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
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: SmaatoSOMASDKSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SmaatoSOMASDKNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static URLConnection urlOpenConnection(URL targetInstance, Proxy proxy) throws IOException {
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->urlOpenConnection(Ljava/net/URL;Ljava/net/Proxy;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
            return targetInstance.openConnection(proxy);
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest("com.smaato", jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a("com.smaato", string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest("com.smaato", jCurrentTimeMillis, string);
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
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            OutputStream outputStream = targetInstance.getOutputStream();
            String string = targetInstance.getURL().toString();
            OutputStream outputStreamA = CreativeInfoManager.a("com.smaato", string, outputStream);
            NetworkBridge.monitorRequest("com.smaato", jCurrentTimeMillis, string);
            return outputStreamA;
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.smaato", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.smaato", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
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
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webviewLoadDataWithBaseURL(WebView targetInstance, String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->webviewLoadDataWithBaseURL(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.smaato")) {
            CreativeInfoManager.a(data, targetInstance.toString(), "com.smaato");
            targetInstance.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("SmaatoSOMASDKNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SmaatoSOMASDKNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, "com.smaato");
    }
}
