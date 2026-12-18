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
import java.net.DatagramSocket;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: TapJoySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class TapJoyNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsAvailable(NetworkInfo targetInstance) {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->networkInfoIsAvailable(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            return targetInstance.isAvailable();
        }
        return false;
    }

    public static boolean networkInfoIsConnected(NetworkInfo targetInstance) {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->networkInfoIsConnected(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            return targetInstance.isConnected();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest(b.m, jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a(b.m, string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest(b.m, jCurrentTimeMillis, string);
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
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            OutputStream outputStream = targetInstance.getOutputStream();
            String string = targetInstance.getURL().toString();
            OutputStream outputStreamA = CreativeInfoManager.a(b.m, string, outputStream);
            NetworkBridge.monitorRequest(b.m, jCurrentTimeMillis, string);
            return outputStreamA;
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest(b.m, jCurrentTimeMillis, string);
            CreativeInfoManager.a(b.m, string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static InetAddress getByName(String host) throws UnknownHostException {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            return InetAddress.getByName(host);
        }
        throw new UnknownHostException();
    }

    public static DatagramSocket datagramSocketCtor() throws SocketException {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->datagramSocketCtor()Ljava/net/DatagramSocket;");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            return new DatagramSocket();
        }
        throw new SocketException("Network access denied.");
    }

    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webviewLoadDataWithBaseURL(WebView targetInstance, String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->webviewLoadDataWithBaseURL(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            CreativeInfoManager.a(data, targetInstance.toString(), b.m);
            targetInstance.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
        }
    }

    public static void webviewPostUrl(WebView targetInstance, String url, byte[] postData) {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->webviewPostUrl(Landroid/webkit/WebView;Ljava/lang/String;[B)V");
        if (NetworkBridge.isNetworkEnabled(b.m)) {
            targetInstance.postUrl(url, postData);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/TapJoyNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, b.m);
    }
}
