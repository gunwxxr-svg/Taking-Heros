package com.safedk.android.internal.partials;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import javax.net.SocketFactory;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: OkHttpSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class OkHttpNetworkBridge {
    public static Socket socketFactoryCreateSocket(SocketFactory targetInstance) throws IOException {
        Logger.d("OkHttpNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/OkHttpNetworkBridge;->socketFactoryCreateSocket(Ljavax/net/SocketFactory;)Ljava/net/Socket;");
        if (NetworkBridge.isNetworkEnabled("okhttp3")) {
            return targetInstance.createSocket();
        }
        throw new IOException("Network access denied");
    }

    public static InetAddress[] getAllByName(String host) throws UnknownHostException {
        Logger.d("OkHttpNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/OkHttpNetworkBridge;->getAllByName(Ljava/lang/String;)[Ljava/net/InetAddress;");
        if (NetworkBridge.isNetworkEnabled("okhttp3")) {
            return InetAddress.getAllByName(host);
        }
        throw new UnknownHostException();
    }

    public static Socket socketCtor(Proxy proxy) throws IllegalArgumentException {
        Logger.d("OkHttpNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/OkHttpNetworkBridge;->socketCtor(Ljava/net/Proxy;)Ljava/net/Socket;");
        return new Socket(proxy);
    }

    public static void socketConnect(Socket targetInstance, SocketAddress remoteAddr, int timeout) throws IOException {
        Logger.d("OkHttpNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/OkHttpNetworkBridge;->socketConnect(Ljava/net/Socket;Ljava/net/SocketAddress;I)V");
        if (NetworkBridge.isNetworkEnabled("okhttp3")) {
            targetInstance.connect(remoteAddr, timeout);
            return;
        }
        throw new IOException("Network access denied.");
    }

    public static BufferedSource retrofitExceptionCatchingRequestBody_source(ResponseBody targetInstance) {
        Logger.d("OkHttpNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/OkHttpNetworkBridge;->retrofitExceptionCatchingRequestBody_source(Lokhttp3/ResponseBody;)Lokio/BufferedSource;");
        BufferedSource bufferedSourceSource = targetInstance.source();
        try {
            int iIdentityHashCode = System.identityHashCode(targetInstance);
            NetworkBridge.RequestInfo requestInfo = NetworkBridge.c.get(Integer.valueOf(iIdentityHashCode));
            if (requestInfo != null) {
                bufferedSourceSource = CreativeInfoManager.a(requestInfo.a(), requestInfo.b(), bufferedSourceSource, iIdentityHashCode);
                Logger.d("SafeDKNetwork", "retrofit|retrofitExceptionCatchingRequestBody_source found responseBodyId:" + iIdentityHashCode + ", RequestInfo:" + requestInfo + ", returning Source: " + bufferedSourceSource);
            }
            return bufferedSourceSource;
        } catch (Throwable th) {
            return bufferedSourceSource;
        }
    }
}
