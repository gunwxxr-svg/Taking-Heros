package retrofit2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
final class DefaultCallAdapterFactory extends CallAdapter.Factory {
    static final CallAdapter.Factory INSTANCE = null;

    static {
        Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/DefaultCallAdapterFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("retrofit2")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("retrofit2", "Lretrofit2/DefaultCallAdapterFactory;-><clinit>()V");
            safedk_DefaultCallAdapterFactory_clinit_fcc6ec8a43678a6723c0b939acefa25c();
            startTimeStats.stopMeasure("Lretrofit2/DefaultCallAdapterFactory;-><clinit>()V");
        }
    }

    DefaultCallAdapterFactory() {
    }

    static void safedk_DefaultCallAdapterFactory_clinit_fcc6ec8a43678a6723c0b939acefa25c() {
        INSTANCE = new DefaultCallAdapterFactory();
    }

    @Override // retrofit2.CallAdapter.Factory
    public CallAdapter<?, ?> get(Type returnType, Annotation[] annotations, Retrofit retrofit) {
        if (getRawType(returnType) != Call.class) {
            return null;
        }
        final Type responseType = Utils.getCallResponseType(returnType);
        return new CallAdapter<Object, Call<?>>() { // from class: retrofit2.DefaultCallAdapterFactory.1
            @Override // retrofit2.CallAdapter
            public Type responseType() {
                return responseType;
            }

            @Override // retrofit2.CallAdapter
            public Call<?> adapt(Call<Object> call) {
                return call;
            }
        };
    }
}
