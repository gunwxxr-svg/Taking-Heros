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
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: FacebookAudienceNetworkSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FacebookAudienceNetworkNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsConnected(NetworkInfo targetInstance) {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->networkInfoIsConnected(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            return targetInstance.isConnected();
        }
        return false;
    }

    public static boolean networkInfoIsConnectedOrConnecting(NetworkInfo targetInstance) {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->networkInfoIsConnectedOrConnecting(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            return targetInstance.isConnectedOrConnecting();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest("com.facebook.ads", jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a("com.facebook.ads", string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest("com.facebook.ads", jCurrentTimeMillis, string);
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
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            OutputStream outputStream = targetInstance.getOutputStream();
            String string = targetInstance.getURL().toString();
            OutputStream outputStreamA = CreativeInfoManager.a("com.facebook.ads", string, outputStream);
            NetworkBridge.monitorRequest("com.facebook.ads", jCurrentTimeMillis, string);
            return outputStreamA;
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.facebook.ads", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.facebook.ads", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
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

    public static InetAddress getByName(String host) throws UnknownHostException {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            return InetAddress.getByName(host);
        }
        throw new UnknownHostException();
    }

    public static InputStream socketGetInputStream(Socket targetInstance) throws IOException {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->socketGetInputStream(Ljava/net/Socket;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            return targetInstance.getInputStream();
        }
        throw new IOException("Network access denied.");
    }

    public static OutputStream socketGetOutputStream(Socket targetInstance) throws IOException {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->socketGetOutputStream(Ljava/net/Socket;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            return targetInstance.getOutputStream();
        }
        throw new IOException("Network access denied.");
    }

    public static ServerSocket serverSocketCtor(int port, int backlog, InetAddress localAddress) throws IOException {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->serverSocketCtor(IILjava/net/InetAddress;)Ljava/net/ServerSocket;");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            return new ServerSocket(port, backlog, localAddress);
        }
        throw new IOException("Network access denied.");
    }

    public static Socket serverSocketAccept(ServerSocket targetInstance) throws IOException {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->serverSocketAccept(Ljava/net/ServerSocket;)Ljava/net/Socket;");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            return targetInstance.accept();
        }
        throw new IOException("Network access denied.");
    }

    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webviewLoadDataWithBaseURL(WebView targetInstance, String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->webviewLoadDataWithBaseURL(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.facebook.ads")) {
            CreativeInfoManager.a(data, targetInstance.toString(), "com.facebook.ads");
            targetInstance.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("FacebookAudienceNetworkNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, "com.facebook.ads");
    }
}
