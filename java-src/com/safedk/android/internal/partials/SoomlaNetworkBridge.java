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

/* JADX INFO: compiled from: SoomlaSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SoomlaNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static NetworkInfo connectivityManagerGetNetworkInfo(ConnectivityManager targetInstance, int networkType) {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->connectivityManagerGetNetworkInfo(Landroid/net/ConnectivityManager;I)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            return targetInstance.getNetworkInfo(networkType);
        }
        return null;
    }

    public static boolean networkInfoIsConnected(NetworkInfo targetInstance) {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->networkInfoIsConnected(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            return targetInstance.isConnected();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest("com.soomla", jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a("com.soomla", string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest("com.soomla", jCurrentTimeMillis, string);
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
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            OutputStream outputStream = targetInstance.getOutputStream();
            String string = targetInstance.getURL().toString();
            OutputStream outputStreamA = CreativeInfoManager.a("com.soomla", string, outputStream);
            NetworkBridge.monitorRequest("com.soomla", jCurrentTimeMillis, string);
            return outputStreamA;
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.soomla", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.soomla", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static String httpUrlConnectionGetResponseMessage(HttpURLConnection targetInstance) throws IOException {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->httpUrlConnectionGetResponseMessage(Ljava/net/HttpURLConnection;)Ljava/lang/String;");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zBooleanValue = ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            String responseMessage = targetInstance.getResponseMessage();
            if (!zBooleanValue) {
                NetworkBridge.monitorRequest("com.soomla", jCurrentTimeMillis, targetInstance.getURL().toString());
            }
            return responseMessage;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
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
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.soomla")) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("SoomlaNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/SoomlaNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, "com.soomla");
    }
}
