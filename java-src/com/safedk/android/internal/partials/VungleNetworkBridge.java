package com.safedk.android.internal.partials;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.webkit.WebView;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.IOException;
import okhttp3.Request;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: VungleSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class VungleNetworkBridge {
    public static NetworkInfo connectivityManagerGetActiveNetworkInfo(ConnectivityManager targetInstance) {
        Logger.d("VungleNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/VungleNetworkBridge;->connectivityManagerGetActiveNetworkInfo(Landroid/net/ConnectivityManager;)Landroid/net/NetworkInfo;");
        if (NetworkBridge.isNetworkEnabled(b.b)) {
            return targetInstance.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean networkInfoIsConnectedOrConnecting(NetworkInfo targetInstance) {
        Logger.d("VungleNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/VungleNetworkBridge;->networkInfoIsConnectedOrConnecting(Landroid/net/NetworkInfo;)Z");
        if (NetworkBridge.isNetworkEnabled(b.b)) {
            return targetInstance.isConnectedOrConnecting();
        }
        return false;
    }

    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.d("VungleNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/VungleNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(b.b)) {
            NetworkBridge.logWebviewLoadURLRequest(targetInstance, url);
            targetInstance.loadUrl(url);
        }
    }

    public static void webViewOnPageFinished(WebView webview, String url) {
        Logger.d("VungleNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/VungleNetworkBridge;->webViewOnPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        NetworkBridge.logWebviewPageFinished(webview, url, b.b);
    }

    public static <T> Response<T> retrofitCall_execute(Call<T> targetInstance) throws IOException {
        Logger.d("VungleNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/VungleNetworkBridge;->retrofitCall_execute(Lretrofit2/Call;)Lretrofit2/Response;");
        if (NetworkBridge.isNetworkEnabled(b.b)) {
            try {
                Request request = targetInstance.request();
                int iIdentityHashCode = System.identityHashCode(request);
                NetworkBridge.RequestInfo requestInfo = NetworkBridge.c.get(Integer.valueOf(iIdentityHashCode));
                String string = request.url().toString();
                if (requestInfo == null) {
                    requestInfo = new NetworkBridge.RequestInfo(b.b, string);
                } else {
                    requestInfo.b(string);
                }
                NetworkBridge.c.put(Integer.valueOf(iIdentityHashCode), requestInfo);
                Logger.d("SafeDKNetwork", "retrofitCall_execute request id:" + iIdentityHashCode + ", RequestInfo:" + requestInfo);
            } catch (Throwable th) {
            }
            return targetInstance.execute();
        }
        throw new IOException("Network access denied");
    }

    public static <T> void retrofitCall_enqueue(Call<T> targetInstance, Callback<T> callback) {
        Logger.d("VungleNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/VungleNetworkBridge;->retrofitCall_enqueue(Lretrofit2/Call;Lretrofit2/Callback;)V");
        if (NetworkBridge.isNetworkEnabled(b.b)) {
            try {
                Request request = targetInstance.request();
                int iIdentityHashCode = System.identityHashCode(request);
                NetworkBridge.RequestInfo requestInfo = NetworkBridge.c.get(Integer.valueOf(iIdentityHashCode));
                String string = request.url().toString();
                if (requestInfo == null) {
                    requestInfo = new NetworkBridge.RequestInfo(b.b, string);
                } else {
                    requestInfo.b(string);
                }
                NetworkBridge.c.put(Integer.valueOf(iIdentityHashCode), requestInfo);
                Logger.d("SafeDKNetwork", "retrofitCall_enqueue request id:" + iIdentityHashCode + ", RequestInfo:" + requestInfo);
            } catch (Throwable th) {
            }
            targetInstance.enqueue(callback);
        }
    }
}
