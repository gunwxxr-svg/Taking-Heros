package com.safedk.android.internal.partials;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.d;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: IntegralAdScienceSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class IntegralAdScienceNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("IntegralAdScienceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IntegralAdScienceNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.integralads")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsConnectedOrConnecting(NetworkInfo targetInstance) {
        Logger.d("IntegralAdScienceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IntegralAdScienceNetworkBridge;->networkInfoIsConnectedOrConnecting(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.integralads")) {
            return targetInstance.isConnectedOrConnecting();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("IntegralAdScienceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IntegralAdScienceNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.integralads")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("IntegralAdScienceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IntegralAdScienceNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.integralads")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest("com.integralads", jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("IntegralAdScienceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IntegralAdScienceNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.integralads")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a("com.integralads", string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest("com.integralads", jCurrentTimeMillis, string);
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

    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.d("IntegralAdScienceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IntegralAdScienceNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.integralads")) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webviewLoadData(WebView targetInstance, String data, String mimeType, String encoding) {
        Logger.d("IntegralAdScienceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IntegralAdScienceNetworkBridge;->webviewLoadData(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.integralads")) {
            targetInstance.loadData(data, mimeType, encoding);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("IntegralAdScienceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IntegralAdScienceNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, "com.integralads");
    }
}
