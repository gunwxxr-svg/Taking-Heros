package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: compiled from: GooglePlayMapsSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class GooglePlayMapsNetworkBridge {
    public static InputStream urlOpenStream(URL targetInstance) throws IOException {
        Logger.d("GooglePlayMapsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/GooglePlayMapsNetworkBridge;->urlOpenStream(Ljava/net/URL;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.google.android.gms.maps")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InputStream inputStreamOpenStream = targetInstance.openStream();
            NetworkBridge.monitorRequest("com.google.android.gms.maps", jCurrentTimeMillis, targetInstance.toString());
            return inputStreamOpenStream;
        }
        throw new IOException("Network access denied.");
    }
}
