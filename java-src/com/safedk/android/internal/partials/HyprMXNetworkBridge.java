package com.safedk.android.internal.partials;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.webkit.WebView;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: compiled from: HyprMXSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class HyprMXNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("HyprMXNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/HyprMXNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled("com.hyprmx")) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsConnected(NetworkInfo targetInstance) {
        Logger.d("HyprMXNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/HyprMXNetworkBridge;->networkInfoIsConnected(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.hyprmx")) {
            return targetInstance.isConnected();
        }
        return false;
    }

    public static boolean networkInfoIsConnectedOrConnecting(NetworkInfo targetInstance) {
        Logger.d("HyprMXNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/HyprMXNetworkBridge;->networkInfoIsConnectedOrConnecting(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled("com.hyprmx")) {
            return targetInstance.isConnectedOrConnecting();
        }
        return false;
    }

    public static InputStream socketGetInputStream(Socket targetInstance) throws IOException {
        Logger.d("HyprMXNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/HyprMXNetworkBridge;->socketGetInputStream(Ljava/net/Socket;)Ljava/io/InputStream;");
        if (NetworkBridge.isNetworkEnabled("com.hyprmx")) {
            return targetInstance.getInputStream();
        }
        throw new IOException("Network access denied.");
    }

    public static OutputStream socketGetOutputStream(Socket targetInstance) throws IOException {
        Logger.d("HyprMXNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/HyprMXNetworkBridge;->socketGetOutputStream(Ljava/net/Socket;)Ljava/io/OutputStream;");
        if (NetworkBridge.isNetworkEnabled("com.hyprmx")) {
            return targetInstance.getOutputStream();
        }
        throw new IOException("Network access denied.");
    }

    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.d("HyprMXNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/HyprMXNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.hyprmx")) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webviewPostUrl(WebView targetInstance, String url, byte[] postData) {
        Logger.d("HyprMXNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/HyprMXNetworkBridge;->webviewPostUrl(Landroid/webkit/WebView;Ljava/lang/String;[B)V");
        if (NetworkBridge.isNetworkEnabled("com.hyprmx")) {
            targetInstance.postUrl(url, postData);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("HyprMXNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/HyprMXNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, "com.hyprmx");
    }
}
