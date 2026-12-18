package com.safedk.android.internal.partials;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: RetrofitSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class RetrofitNetworkBridge {
    public static Response okhttp3CallExecute(Call targetInstance) throws IOException {
        String str;
        NetworkBridge.RequestInfo requestInfo;
        Logger.d("RetrofitNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/RetrofitNetworkBridge;->okhttp3CallExecute(Lokhttp3/Call;)Lokhttp3/Response;");
        if (NetworkBridge.isNetworkEnabled("retrofit2")) {
            try {
                Request request = targetInstance.request();
                String string = request.url().toString();
                try {
                    int iIdentityHashCode = System.identityHashCode(request);
                    NetworkBridge.RequestInfo requestInfo2 = NetworkBridge.c.get(Integer.valueOf(iIdentityHashCode));
                    if (requestInfo2 != null) {
                        try {
                            Logger.d("SafeDKNetwork", "retrofit|okhttp3 okhttp3.Call execute reqId:" + iIdentityHashCode + ", RequestInfo:" + requestInfo2);
                        } catch (Throwable th) {
                            requestInfo = requestInfo2;
                            str = string;
                        }
                    }
                    requestInfo = requestInfo2;
                    str = string;
                } catch (Throwable th2) {
                    str = string;
                    requestInfo = null;
                }
            } catch (Throwable th3) {
                str = null;
                requestInfo = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Response responseExecute = targetInstance.execute();
            if (requestInfo == null) {
                NetworkBridge.monitorRequest("retrofit2", jCurrentTimeMillis, str);
            }
            return responseExecute;
        }
        throw new IOException("Network access denied");
    }

    public static Call retrofitOKHTTPCall_createRawCall(Object objTargetInstance) throws IOException {
        Logger.d("RetrofitNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/RetrofitNetworkBridge;->retrofitOKHTTPCall_createRawCall(Ljava/lang/Object;)Lokhttp3/Call;");
        Call call = (Call) NetworkBridge.invokeMethod("retrofit2.OkHttpCall", "createRawCall", objTargetInstance, null, null);
        try {
            Request request = call.request();
            int iIdentityHashCode = System.identityHashCode(request);
            NetworkBridge.RequestInfo requestInfo = NetworkBridge.c.get(Integer.valueOf(iIdentityHashCode));
            if (requestInfo != null) {
                NetworkBridge.RequestInfo requestInfo2 = new NetworkBridge.RequestInfo(requestInfo.a(), request.url().toString());
                NetworkBridge.c.put(Integer.valueOf(iIdentityHashCode), requestInfo2);
                Logger.d("SafeDKNetwork", "retrofitOKHTTPCall_createRawCall, updating reqId:" + iIdentityHashCode + ", RequestInfo:" + requestInfo2);
            }
        } catch (Throwable th) {
        }
        return call;
    }

    public static BufferedSource retrofitExceptionCatchingRequestBody_source(ResponseBody targetInstance) {
        Logger.d("RetrofitNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/RetrofitNetworkBridge;->retrofitExceptionCatchingRequestBody_source(Lokhttp3/ResponseBody;)Lokio/BufferedSource;");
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
