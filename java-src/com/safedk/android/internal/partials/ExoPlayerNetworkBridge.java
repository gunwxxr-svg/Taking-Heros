package com.safedk.android.internal.partials;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.d;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.DatagramSocket;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: ExoPlayerSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ExoPlayerNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsConnected(NetworkInfo targetInstance) {
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->networkInfoIsConnected(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
            return targetInstance.isConnected();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest("com.google.android.exoplayer", jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a("com.google.android.exoplayer", string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest("com.google.android.exoplayer", jCurrentTimeMillis, string);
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
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            OutputStream outputStream = targetInstance.getOutputStream();
            String string = targetInstance.getURL().toString();
            OutputStream outputStreamA = CreativeInfoManager.a("com.google.android.exoplayer", string, outputStream);
            NetworkBridge.monitorRequest("com.google.android.exoplayer", jCurrentTimeMillis, string);
            return outputStreamA;
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.google.android.exoplayer", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.google.android.exoplayer", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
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
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
            return InetAddress.getByName(host);
        }
        throw new UnknownHostException();
    }

    public static DatagramSocket datagramSocketCtor(SocketAddress localAddr) throws SocketException {
        Logger.d("ExoPlayerNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/ExoPlayerNetworkBridge;->datagramSocketCtor(Ljava/net/SocketAddress;)Ljava/net/DatagramSocket;");
        if (NetworkBridge.isNetworkEnabled("com.google.android.exoplayer")) {
            return new DatagramSocket(localAddr);
        }
        throw new SocketException("Network access denied.");
    }
}
