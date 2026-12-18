package okhttp3;

import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.PartialClassExtension;
import java.io.IOException;

/* JADX INFO: compiled from: OkHttpSourceFile */
/* JADX INFO: loaded from: classes.dex */
@PartialClassExtension(partialName = "Network")
public class OkHttpOkHttp3Extension {
    public static Response okhttp3RealCall_getResponseWithInterceptorChain(RealCall targetInstance) throws IOException {
        Logger.d("OkHttpNetwork|SafeDK: Partial-Network> Lokhttp3/OkHttpOkHttp3Extension;->okhttp3RealCall_getResponseWithInterceptorChain(Lokhttp3/RealCall;)Lokhttp3/Response;");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Response responseWithInterceptorChainP = targetInstance.getResponseWithInterceptorChainP();
        try {
            Request request = targetInstance.request();
            int iIdentityHashCode = System.identityHashCode(request);
            NetworkBridge.RequestInfo requestInfo = NetworkBridge.c.get(Integer.valueOf(iIdentityHashCode));
            if (requestInfo != null) {
                Logger.d("SafeDKNetwork", "retrofit|okhttp3 RealCall.getResponseWithInterceptorChain reqId:" + iIdentityHashCode + ", RequestInfo:" + requestInfo);
                if (requestInfo.a() != null) {
                    NetworkBridge.monitorRequest(requestInfo.a(), jCurrentTimeMillis, request.url().toString());
                }
            }
        } catch (Throwable th) {
        }
        return responseWithInterceptorChainP;
    }
}
