package com.safedk.android.internal.partials;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.d;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.safedk.android.utils.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: AdColonySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AdColonyNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled(b.f)) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled(b.f)) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled(b.f)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest(b.f, jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled(b.f)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a(b.f, string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest(b.f, jCurrentTimeMillis, string);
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
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled(b.f)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            OutputStream outputStream = targetInstance.getOutputStream();
            String string = targetInstance.getURL().toString();
            OutputStream outputStreamA = CreativeInfoManager.a(b.f, string, outputStream);
            NetworkBridge.monitorRequest(b.f, jCurrentTimeMillis, string);
            return outputStreamA;
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled(b.f)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest(b.f, jCurrentTimeMillis, string);
            CreativeInfoManager.a(b.f, string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled(b.f)) {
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
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(b.f)) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webviewLoadDataWithBaseURL(WebView targetInstance, String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->webviewLoadDataWithBaseURL(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(b.f)) {
            CreativeInfoManager.a(data, targetInstance.toString(), b.f);
            targetInstance.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("AdColonyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AdColonyNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, b.f);
    }
}
