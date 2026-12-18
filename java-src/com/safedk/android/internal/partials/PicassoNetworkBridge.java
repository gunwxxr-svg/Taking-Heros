package com.safedk.android.internal.partials;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.d;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.g;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: PicassoSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class PicassoNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("PicassoNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/PicassoNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.squareup.picasso")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsConnected(NetworkInfo targetInstance) {
        Logger.d("PicassoNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/PicassoNetworkBridge;->networkInfoIsConnected(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.squareup.picasso")) {
            return targetInstance.isConnected();
        }
        return false;
    }

    public static boolean networkInfoIsConnectedOrConnecting(NetworkInfo targetInstance) {
        Logger.d("PicassoNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/PicassoNetworkBridge;->networkInfoIsConnectedOrConnecting(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.squareup.picasso")) {
            return targetInstance.isConnectedOrConnecting();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("PicassoNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/PicassoNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.squareup.picasso")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.d("PicassoNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/PicassoNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.squareup.picasso")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = targetInstance.getURL().toString();
            InputStream inputStreamA = CreativeInfoManager.a("com.squareup.picasso", string, targetInstance.getInputStream(), targetInstance.getHeaderFields());
            NetworkBridge.monitorRequest("com.squareup.picasso", jCurrentTimeMillis, string);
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
        Logger.d("PicassoNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/PicassoNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.squareup.picasso")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.squareup.picasso", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.squareup.picasso", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static String httpUrlConnectionGetResponseMessage(HttpURLConnection targetInstance) throws IOException {
        Logger.d("PicassoNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/PicassoNetworkBridge;->httpUrlConnectionGetResponseMessage(Ljava/net/HttpURLConnection;)Ljava/lang/String;");
        if (NetworkBridge.isNetworkEnabled("com.squareup.picasso")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zBooleanValue = ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            String responseMessage = targetInstance.getResponseMessage();
            if (!zBooleanValue) {
                NetworkBridge.monitorRequest("com.squareup.picasso", jCurrentTimeMillis, targetInstance.getURL().toString());
            }
            return responseMessage;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("PicassoNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/PicassoNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.squareup.picasso")) {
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

    public static Object okhttpCallExecute(Object targetInstance) throws IOException {
        Logger.d("PicassoNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/PicassoNetworkBridge;->okhttpCallExecute(Ljava/lang/Object;)Ljava/lang/Object;");
        if (NetworkBridge.isNetworkEnabled("com.squareup.picasso")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object objInvokeMethod = NetworkBridge.invokeMethod("com.squareup.okhttp.Call", "execute", targetInstance, new Class[0], new Object[0]);
            NetworkBridge.monitorRequest("com.squareup.picasso", jCurrentTimeMillis, "com.squareup.picasso");
            return objInvokeMethod;
        }
        throw new IOException("Network access denied");
    }
}
