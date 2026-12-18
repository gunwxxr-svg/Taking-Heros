package retrofit2;

import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.PartialClassExtension;
import java.io.IOException;

/* JADX INFO: compiled from: RetrofitSourceFile */
/* JADX INFO: loaded from: classes.dex */
@PartialClassExtension(partialName = "Network")
public class RetrofitRetrofitExtension {
    public static <T> OkHttpCall<T> retrofitOkHttpCall_clone(Object originalObj, ServiceMethod<T, ?> serviceMethod, Object[] args) {
        Logger.d("RetrofitNetwork|SafeDK: Partial-Network> Lretrofit2/RetrofitRetrofitExtension;->retrofitOkHttpCall_clone(Ljava/lang/Object;Lretrofit2/ServiceMethod;[Ljava/lang/Object;)Lretrofit2/OkHttpCall;");
        OkHttpCall<T> okHttpCall = new OkHttpCall<>(serviceMethod, args);
        try {
            int iIdentityHashCode = System.identityHashCode(((OkHttpCall) originalObj).request());
            NetworkBridge.RequestInfo requestInfoRemove = NetworkBridge.c.remove(Integer.valueOf(iIdentityHashCode));
            if (requestInfoRemove != null) {
                int iIdentityHashCode2 = System.identityHashCode(okHttpCall.request());
                NetworkBridge.c.put(Integer.valueOf(iIdentityHashCode2), requestInfoRemove);
                Logger.d("SafeDKNetwork", "retrofitOkHttpCall_clone, replacing reqId:" + iIdentityHashCode + ", with cloned reqId:" + iIdentityHashCode2 + ", RequestInfo:" + requestInfoRemove);
            }
        } catch (Throwable th) {
        }
        return okHttpCall;
    }

    public static <T> Response<T> retrofitOkHttpCall_parseResponse(OkHttpCall<T> targetInstance, okhttp3.Response rawResponse) throws IOException {
        Logger.d("RetrofitNetwork|SafeDK: Partial-Network> Lretrofit2/RetrofitRetrofitExtension;->retrofitOkHttpCall_parseResponse(Lretrofit2/OkHttpCall;Lokhttp3/Response;)Lretrofit2/Response;");
        try {
            int iIdentityHashCode = System.identityHashCode(targetInstance.request());
            NetworkBridge.RequestInfo requestInfoRemove = NetworkBridge.c.remove(Integer.valueOf(iIdentityHashCode));
            if (requestInfoRemove != null) {
                int iIdentityHashCode2 = System.identityHashCode(rawResponse.body());
                NetworkBridge.c.put(Integer.valueOf(iIdentityHashCode2), requestInfoRemove);
                Logger.d("SafeDKNetwork", "retrofitOkHttpCall_parseResponse, removing reqId:" + iIdentityHashCode + ", adding  responseBodyId:" + iIdentityHashCode2 + ", RequestInfo:" + requestInfoRemove);
            }
        } catch (Throwable th) {
        }
        return targetInstance.parseResponse(rawResponse);
    }
}
