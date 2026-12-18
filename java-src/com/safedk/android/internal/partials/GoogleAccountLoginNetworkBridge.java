package com.safedk.android.internal.partials;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: GoogleAccountLoginSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GoogleAccountLoginNetworkBridge {
    public static URLConnection urlOpenConnection(URL targetInstance) throws IOException {
        Logger.d("GoogleAccountLoginNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/GoogleAccountLoginNetworkBridge;->urlOpenConnection(Ljava/net/URL;)Ljava/net/URLConnection;");
        if (NetworkBridge.isNetworkEnabled("com.google.android.gms.auth")) {
            return targetInstance.openConnection();
        }
        throw new IOException("Network access denied.");
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        Logger.d("GoogleAccountLoginNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/GoogleAccountLoginNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        if (NetworkBridge.isNetworkEnabled("com.google.android.gms.auth")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int responseCode = targetInstance.getResponseCode();
            String string = targetInstance.getURL().toString();
            NetworkBridge.monitorRequest("com.google.android.gms.auth", jCurrentTimeMillis, string);
            CreativeInfoManager.a("com.google.android.gms.auth", string);
            return responseCode;
        }
        throw new IOException("Network access denied.");
    }
}
