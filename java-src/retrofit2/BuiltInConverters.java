package retrofit2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Streaming;

/* JADX INFO: loaded from: classes3.dex */
final class BuiltInConverters extends Converter.Factory {
    BuiltInConverters() {
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        if (type == ResponseBody.class) {
            if (Utils.isAnnotationPresent(annotations, Streaming.class)) {
                return StreamingResponseBodyConverter.INSTANCE;
            }
            return BufferingResponseBodyConverter.INSTANCE;
        }
        if (type == Void.class) {
            return VoidResponseBodyConverter.INSTANCE;
        }
        return null;
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] parameterAnnotations, Annotation[] methodAnnotations, Retrofit retrofit) {
        if (RequestBody.class.isAssignableFrom(Utils.getRawType(type))) {
            return RequestBodyConverter.INSTANCE;
        }
        return null;
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class VoidResponseBodyConverter implements Converter<ResponseBody, Void> {
        static final VoidResponseBodyConverter INSTANCE = null;

        static {
            Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/BuiltInConverters$VoidResponseBodyConverter;-><clinit>()V");
            if (DexBridge.isSDKEnabled("retrofit2")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("retrofit2", "Lretrofit2/BuiltInConverters$VoidResponseBodyConverter;-><clinit>()V");
                safedk_BuiltInConverters$VoidResponseBodyConverter_clinit_ac37147dc0c11645269e7b0d60e98200();
                startTimeStats.stopMeasure("Lretrofit2/BuiltInConverters$VoidResponseBodyConverter;-><clinit>()V");
            }
        }

        public static void safedk_ResponseBody_close_15d767a19590c892b8a189e27819bc4a(ResponseBody p0) {
            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->close()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->close()V");
                p0.close();
                startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->close()V");
            }
        }

        VoidResponseBodyConverter() {
        }

        static void safedk_BuiltInConverters$VoidResponseBodyConverter_clinit_ac37147dc0c11645269e7b0d60e98200() {
            INSTANCE = new VoidResponseBodyConverter();
        }

        @Override // retrofit2.Converter
        public Void convert(ResponseBody value) throws IOException {
            safedk_ResponseBody_close_15d767a19590c892b8a189e27819bc4a(value);
            return null;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class RequestBodyConverter implements Converter<RequestBody, RequestBody> {
        static final RequestBodyConverter INSTANCE = null;

        static {
            Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/BuiltInConverters$RequestBodyConverter;-><clinit>()V");
            if (DexBridge.isSDKEnabled("retrofit2")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("retrofit2", "Lretrofit2/BuiltInConverters$RequestBodyConverter;-><clinit>()V");
                safedk_BuiltInConverters$RequestBodyConverter_clinit_ad15224518379748dd74e78d58e2e890();
                startTimeStats.stopMeasure("Lretrofit2/BuiltInConverters$RequestBodyConverter;-><clinit>()V");
            }
        }

        RequestBodyConverter() {
        }

        static void safedk_BuiltInConverters$RequestBodyConverter_clinit_ad15224518379748dd74e78d58e2e890() {
            INSTANCE = new RequestBodyConverter();
        }

        @Override // retrofit2.Converter
        public RequestBody convert(RequestBody value) throws IOException {
            return value;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class StreamingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
        static final StreamingResponseBodyConverter INSTANCE = null;

        static {
            Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/BuiltInConverters$StreamingResponseBodyConverter;-><clinit>()V");
            if (DexBridge.isSDKEnabled("retrofit2")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("retrofit2", "Lretrofit2/BuiltInConverters$StreamingResponseBodyConverter;-><clinit>()V");
                safedk_BuiltInConverters$StreamingResponseBodyConverter_clinit_86c321aefcb94c82e7c88cdd2e0165e1();
                startTimeStats.stopMeasure("Lretrofit2/BuiltInConverters$StreamingResponseBodyConverter;-><clinit>()V");
            }
        }

        StreamingResponseBodyConverter() {
        }

        static void safedk_BuiltInConverters$StreamingResponseBodyConverter_clinit_86c321aefcb94c82e7c88cdd2e0165e1() {
            INSTANCE = new StreamingResponseBodyConverter();
        }

        @Override // retrofit2.Converter
        public ResponseBody convert(ResponseBody value) throws IOException {
            return value;
        }
    }

    static final class BufferingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
        static final BufferingResponseBodyConverter INSTANCE = null;

        static {
            Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/BuiltInConverters$BufferingResponseBodyConverter;-><clinit>()V");
            if (DexBridge.isSDKEnabled("retrofit2")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("retrofit2", "Lretrofit2/BuiltInConverters$BufferingResponseBodyConverter;-><clinit>()V");
                safedk_BuiltInConverters$BufferingResponseBodyConverter_clinit_9acfa7b015bd2f791aa20e95ed9d0e56();
                startTimeStats.stopMeasure("Lretrofit2/BuiltInConverters$BufferingResponseBodyConverter;-><clinit>()V");
            }
        }

        public static void safedk_ResponseBody_close_15d767a19590c892b8a189e27819bc4a(ResponseBody p0) {
            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->close()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->close()V");
                p0.close();
                startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->close()V");
            }
        }

        BufferingResponseBodyConverter() {
        }

        static void safedk_BuiltInConverters$BufferingResponseBodyConverter_clinit_9acfa7b015bd2f791aa20e95ed9d0e56() {
            INSTANCE = new BufferingResponseBodyConverter();
        }

        @Override // retrofit2.Converter
        public ResponseBody convert(ResponseBody value) throws IOException {
            try {
                return Utils.buffer(value);
            } finally {
                safedk_ResponseBody_close_15d767a19590c892b8a189e27819bc4a(value);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class ToStringConverter implements Converter<Object, String> {
        static final ToStringConverter INSTANCE = null;

        static {
            Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/BuiltInConverters$ToStringConverter;-><clinit>()V");
            if (DexBridge.isSDKEnabled("retrofit2")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("retrofit2", "Lretrofit2/BuiltInConverters$ToStringConverter;-><clinit>()V");
                safedk_BuiltInConverters$ToStringConverter_clinit_8c587a9713db367d1cd568b15efa6030();
                startTimeStats.stopMeasure("Lretrofit2/BuiltInConverters$ToStringConverter;-><clinit>()V");
            }
        }

        ToStringConverter() {
        }

        static void safedk_BuiltInConverters$ToStringConverter_clinit_8c587a9713db367d1cd568b15efa6030() {
            INSTANCE = new ToStringConverter();
        }

        @Override // retrofit2.Converter
        public String convert(Object value) {
            return value.toString();
        }
    }
}
