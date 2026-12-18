package com.safedk.android.internal.partials;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.d;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.g;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: Bee7SourceFile */
/* JADX INFO: loaded from: classes.dex */
public class Bee7NetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("Bee7Network|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/Bee7NetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.bee7")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsConnectedOrConnecting(NetworkInfo targetInstance) {
        Logger.d("Bee7Network|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/Bee7NetworkBridge;->networkInfoIsConnectedOrConnecting(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.bee7")) {
            return targetInstance.isConnectedOrConnecting();
        }
        return false;
    }

    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("Bee7Network|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/Bee7NetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.bee7")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static void urlConnectionConnect(URLConnection targetInstance) throws IOException {
        Logger.d("Bee7Network|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/Bee7NetworkBridge;->urlConnectionConnect(Ljava/net/URLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.bee7")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            targetInstance.connect();
            NetworkBridge.monitorRequest("com.bee7", jCurrentTimeMillis, targetInstance.getURL().toString());
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("Bee7Network|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/Bee7NetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.bee7")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.bee7", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.bee7", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }

    public static String httpUrlConnectionGetResponseMessage(HttpURLConnection targetInstance) throws IOException {
        Logger.d("Bee7Network|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/Bee7NetworkBridge;->httpUrlConnectionGetResponseMessage(Ljava/net/HttpURLConnection;)Ljava/lang/String;");
        if (NetworkBridge.isNetworkEnabled("com.bee7")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zBooleanValue = ((Boolean) g.a(targetInstance, "connected")).booleanValue();
            String responseMessage = targetInstance.getResponseMessage();
            if (!zBooleanValue) {
                NetworkBridge.monitorRequest("com.bee7", jCurrentTimeMillis, targetInstance.getURL().toString());
            }
            return responseMessage;
        }
        throw new IOException("Network access denied.");
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.d("Bee7Network|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/Bee7NetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (NetworkBridge.isNetworkEnabled("com.bee7")) {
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
