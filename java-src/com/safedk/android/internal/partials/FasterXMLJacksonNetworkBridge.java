package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: FasterXMLJacksonSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FasterXMLJacksonNetworkBridge {
    public static InputStream urlOpenStream(URL targetInstance) throws IOException {
        Logger.d("FasterXMLJacksonNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FasterXMLJacksonNetworkBridge;->urlOpenStream(Ljava/net/URL;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.fasterxml.jackson")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InputStream inputStreamOpenStream = targetInstance.openStream();
            NetworkBridge.monitorRequest("com.fasterxml.jackson", jCurrentTimeMillis, targetInstance.toString());
            return inputStreamOpenStream;
        }
        throw new IOException("Network access denied.");
    }

    public static InetAddress getByName(String host) throws UnknownHostException {
        Logger.d("FasterXMLJacksonNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/FasterXMLJacksonNetworkBridge;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;");
        if (NetworkBridge.isNetworkEnabled("com.fasterxml.jackson")) {
            return InetAddress.getByName(host);
        }
        throw new UnknownHostException();
    }
}
