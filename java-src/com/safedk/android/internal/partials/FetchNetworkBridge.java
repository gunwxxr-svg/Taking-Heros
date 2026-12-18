package com.safedk.android.internal.partials;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.d;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: FetchSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FetchNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("FetchNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FetchNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled(BuildConfig.APPLICATION_ID)) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsConnected(NetworkInfo targetInstance) {
        Logger.d("FetchNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FetchNetworkBridge;->networkInfoIsConnected(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled(BuildConfig.APPLICATION_ID)) {
            return targetInstance.isConnected();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("FetchNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FetchNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled(BuildConfig.APPLICATION_ID)) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("FetchNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FetchNetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled(BuildConfig.APPLICATION_ID)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest(BuildConfig.APPLICATION_ID, jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("FetchNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FetchNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled(BuildConfig.APPLICATION_ID)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a(BuildConfig.APPLICATION_ID, string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest(BuildConfig.APPLICATION_ID, jCurrentTimeMillis, string);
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
        Logger.d("FetchNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FetchNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled(BuildConfig.APPLICATION_ID)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest(BuildConfig.APPLICATION_ID, jCurrentTimeMillis, string);
            CreativeInfoManager.a(BuildConfig.APPLICATION_ID, string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("FetchNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FetchNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled(BuildConfig.APPLICATION_ID)) {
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
}
