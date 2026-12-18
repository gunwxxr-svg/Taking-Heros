package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.ByteString;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes4.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
    private static final MediaType MEDIA_TYPE = null;
    private static final Charset UTF_8 = null;
    private final TypeAdapter<T> adapter;
    private final Gson gson;

    static {
        Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/converter/gson/GsonRequestBodyConverter;-><clinit>()V");
        if (DexBridge.isSDKEnabled("retrofit2")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("retrofit2", "Lretrofit2/converter/gson/GsonRequestBodyConverter;-><clinit>()V");
            safedk_GsonRequestBodyConverter_clinit_2275b18804678909966abb66ce9cfa2f();
            startTimeStats.stopMeasure("Lretrofit2/converter/gson/GsonRequestBodyConverter;-><clinit>()V");
        }
    }

    public static Buffer safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465() {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/Buffer;-><init>()V");
        return buffer;
    }

    public static OutputStream safedk_Buffer_outputStream_9708082df505286620409febd6a241f6(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->outputStream()Ljava/io/OutputStream;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (OutputStream) DexBridge.generateEmptyObject("Ljava/io/OutputStream;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->outputStream()Ljava/io/OutputStream;");
        OutputStream outputStream = p0.outputStream();
        startTimeStats.stopMeasure("Lokio/Buffer;->outputStream()Ljava/io/OutputStream;");
        return outputStream;
    }

    public static ByteString safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readByteString()Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readByteString()Lokio/ByteString;");
        ByteString byteString = p0.readByteString();
        startTimeStats.stopMeasure("Lokio/Buffer;->readByteString()Lokio/ByteString;");
        return byteString;
    }

    public static MediaType safedk_MediaType_parse_d9cf9a65018b524001df33bd0882f854(String p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;");
        MediaType mediaType = MediaType.parse(p0);
        startTimeStats.stopMeasure("Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;");
        return mediaType;
    }

    public static RequestBody safedk_RequestBody_create_f18ba3e067eb2d1d9e1399cdc698686f(MediaType p0, ByteString p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Lokio/ByteString;)Lokhttp3/RequestBody;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Lokio/ByteString;)Lokhttp3/RequestBody;");
        RequestBody requestBodyCreate = RequestBody.create(p0, p1);
        startTimeStats.stopMeasure("Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Lokio/ByteString;)Lokhttp3/RequestBody;");
        return requestBodyCreate;
    }

    static void safedk_GsonRequestBodyConverter_clinit_2275b18804678909966abb66ce9cfa2f() {
        MEDIA_TYPE = safedk_MediaType_parse_d9cf9a65018b524001df33bd0882f854("application/json; charset=UTF-8");
        UTF_8 = Charset.forName("UTF-8");
    }

    GsonRequestBodyConverter(Gson gson, TypeAdapter<T> adapter) {
        this.gson = gson;
        this.adapter = adapter;
    }

    @Override // retrofit2.Converter
    public RequestBody convert(T value) throws IOException {
        Buffer buffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        Writer writer = new OutputStreamWriter(safedk_Buffer_outputStream_9708082df505286620409febd6a241f6(buffer), UTF_8);
        JsonWriter jsonWriter = this.gson.newJsonWriter(writer);
        this.adapter.write(jsonWriter, value);
        jsonWriter.close();
        return safedk_RequestBody_create_f18ba3e067eb2d1d9e1399cdc698686f(MEDIA_TYPE, safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(buffer));
    }
}
