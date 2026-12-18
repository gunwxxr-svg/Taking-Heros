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
import java.net.Socket;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import javax.net.SocketFactory;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpUriRequest;

/* JADX INFO: compiled from: MoPubSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MoPubNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsConnected(NetworkInfo targetInstance) {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->networkInfoIsConnected(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            return targetInstance.isConnected();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a("com.mopub", string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest("com.mopub", jCurrentTimeMillis, string);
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
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            OutputStream outputStream = targetInstance.getOutputStream();
            String string = targetInstance.getURL().toString();
            OutputStream outputStreamA = CreativeInfoManager.a("com.mopub", string, outputStream);
            NetworkBridge.monitorRequest("com.mopub", jCurrentTimeMillis, string);
            return outputStreamA;
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.mopub", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.mopub", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static String httpUrlConnectionGetResponseMessage(HttpURLConnection targetInstance) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->httpUrlConnectionGetResponseMessage(Ljava/net/HttpURLConnection;)Ljava/lang/String;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zBooleanValue = ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            String responseMessage = targetInstance.getResponseMessage();
            if (!zBooleanValue) {
                NetworkBridge.monitorRequest("com.mopub", jCurrentTimeMillis, targetInstance.getURL().toString());
            }
            return responseMessage;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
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

    public static Socket socketFactoryCreateSocket(SocketFactory targetInstance) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->socketFactoryCreateSocket(Ljavax/net/SocketFactory;)Ljava/net/Socket;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            return targetInstance.createSocket();
        }
        throw new IOException("Network access denied");
    }

    public static Socket socketFactoryCreateSocket(SocketFactory targetInstance, String host, int port) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->socketFactoryCreateSocket(Ljavax/net/SocketFactory;Ljava/lang/String;I)Ljava/net/Socket;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            return targetInstance.createSocket(host, port);
        }
        throw new IOException("Network access denied");
    }

    public static Socket socketFactoryCreateSocket(SocketFactory targetInstance, InetAddress host, int port) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->socketFactoryCreateSocket(Ljavax/net/SocketFactory;Ljava/net/InetAddress;I)Ljava/net/Socket;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            return targetInstance.createSocket(host, port);
        }
        throw new IOException("Network access denied");
    }

    public static Socket socketFactoryCreateSocket(SocketFactory targetInstance, InetAddress host, int port, InetAddress localAddress, int localPort) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->socketFactoryCreateSocket(Ljavax/net/SocketFactory;Ljava/net/InetAddress;ILjava/net/InetAddress;I)Ljava/net/Socket;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            return targetInstance.createSocket(host, port, localAddress, localPort);
        }
        throw new IOException("Network access denied");
    }

    public static Socket socketFactoryCreateSocket(SocketFactory targetInstance, String host, int port, InetAddress localAddress, int localPort) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->socketFactoryCreateSocket(Ljavax/net/SocketFactory;Ljava/lang/String;ILjava/net/InetAddress;I)Ljava/net/Socket;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            return targetInstance.createSocket(host, port, localAddress, localPort);
        }
        throw new IOException("Network access denied");
    }

    public static InetAddress getByName(String host) throws UnknownHostException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            return InetAddress.getByName(host);
        }
        throw new UnknownHostException();
    }

    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webviewLoadDataWithBaseURL(WebView targetInstance, String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->webviewLoadDataWithBaseURL(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            CreativeInfoManager.a(data, targetInstance.toString(), "com.mopub");
            targetInstance.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, "com.mopub");
    }

    public static HttpResponse httpClientExecute(HttpClient targetInstance, HttpUriRequest request) throws IOException {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/MoPubNetworkBridge;->httpClientExecute(Lorg/apache/http/client/HttpClient;Lorg/apache/http/client/methods/HttpUriRequest;)Lorg/apache/http/HttpResponse;");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            String string = request.getURI().toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            HttpResponse httpResponseExecute = targetInstance.execute(request);
            NetworkBridge.monitorRequest("com.mopub", jCurrentTimeMillis, string);
            return httpResponseExecute;
        }
        throw new IOException("Network access denied");
    }
}
