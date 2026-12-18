package com.safedk.android.internal.partials;

import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.d;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: MoatAnalyticsSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MoatAnalyticsNetworkBridge {
    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("MoatAnalyticsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoatAnalyticsNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.moat.analytics")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("MoatAnalyticsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoatAnalyticsNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.moat.analytics")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest("com.moat.analytics", jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("MoatAnalyticsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoatAnalyticsNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.moat.analytics")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a("com.moat.analytics", string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest("com.moat.analytics", jCurrentTimeMillis, string);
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

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("MoatAnalyticsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoatAnalyticsNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.moat.analytics")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.moat.analytics", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.moat.analytics", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.d("MoatAnalyticsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoatAnalyticsNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.moat.analytics")) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webviewLoadData(WebView targetInstance, String data, String mimeType, String encoding) {
        Logger.d("MoatAnalyticsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoatAnalyticsNetworkBridge;->webviewLoadData(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.moat.analytics")) {
            targetInstance.loadData(data, mimeType, encoding);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("MoatAnalyticsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoatAnalyticsNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, "com.moat.analytics");
    }
}
