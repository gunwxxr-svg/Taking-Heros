package retrofit2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes3.dex */
final class RequestBuilder {
    private static final char[] HEX_DIGITS = null;
    private static final String PATH_SEGMENT_ALWAYS_ENCODE_SET = " \"<>^`{}|\\?#";
    private final HttpUrl baseUrl;
    private RequestBody body;
    private MediaType contentType;
    private FormBody.Builder formBuilder;
    private final boolean hasBody;
    private final String method;
    private MultipartBody.Builder multipartBuilder;
    private String relativeUrl;
    private final Request.Builder requestBuilder = safedk_Request$Builder_init_abf816e13d97595fc9a2d34c47d482f8();
    private HttpUrl.Builder urlBuilder;

    static {
        Logger.d("Retrofit|SafeDK: Execution> Lretrofit2/RequestBuilder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("retrofit2")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("retrofit2", "Lretrofit2/RequestBuilder;-><clinit>()V");
            safedk_RequestBuilder_clinit_6db646376e771d18024c70dd51ec9e9b();
            startTimeStats.stopMeasure("Lretrofit2/RequestBuilder;-><clinit>()V");
        }
    }

    public static boolean safedk_Buffer_exhausted_89690b53712fc3cee8a869cb4e3bff39(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->exhausted()Z");
        if (!DexBridge.isSDKEnabled("okio")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->exhausted()Z");
        boolean zExhausted = p0.exhausted();
        startTimeStats.stopMeasure("Lokio/Buffer;->exhausted()Z");
        return zExhausted;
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

    public static byte safedk_Buffer_readByte_9a598c237e54f50fe2c6a68a126305c2(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readByte()B");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (byte) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readByte()B");
        byte b = p0.readByte();
        startTimeStats.stopMeasure("Lokio/Buffer;->readByte()B");
        return b;
    }

    public static String safedk_Buffer_readUtf8_2e00d7b42ceb6a69503235f3c8eb0f8c(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readUtf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readUtf8()Ljava/lang/String;");
        String utf8 = p0.readUtf8();
        startTimeStats.stopMeasure("Lokio/Buffer;->readUtf8()Ljava/lang/String;");
        return utf8;
    }

    public static Buffer safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(Buffer p0, int p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeByte(I)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeByte(I)Lokio/Buffer;");
        Buffer bufferWriteByte = p0.writeByte(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeByte(I)Lokio/Buffer;");
        return bufferWriteByte;
    }

    public static Buffer safedk_Buffer_writeUtf8CodePoint_a6fbcefdcd795817e55f048e805c1572(Buffer p0, int p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeUtf8CodePoint(I)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeUtf8CodePoint(I)Lokio/Buffer;");
        Buffer bufferWriteUtf8CodePoint = p0.writeUtf8CodePoint(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeUtf8CodePoint(I)Lokio/Buffer;");
        return bufferWriteUtf8CodePoint;
    }

    public static Buffer safedk_Buffer_writeUtf8_158d501b719c5ab8a0b9f5969af10475(Buffer p0, String p1, int p2, int p3) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/Buffer;");
        Buffer bufferWriteUtf8 = p0.writeUtf8(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/Buffer;");
        return bufferWriteUtf8;
    }

    public static FormBody.Builder safedk_FormBody$Builder_addEncoded_afd7116a856672de443e1a00c6d939b1(FormBody.Builder p0, String p1, String p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/FormBody$Builder;->addEncoded(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/FormBody$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/FormBody$Builder;->addEncoded(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/FormBody$Builder;");
        FormBody.Builder builderAddEncoded = p0.addEncoded(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/FormBody$Builder;->addEncoded(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/FormBody$Builder;");
        return builderAddEncoded;
    }

    public static FormBody.Builder safedk_FormBody$Builder_add_cea7aa676723c900d57c075cd8d72062(FormBody.Builder p0, String p1, String p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/FormBody$Builder;->add(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/FormBody$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/FormBody$Builder;->add(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/FormBody$Builder;");
        FormBody.Builder builderAdd = p0.add(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/FormBody$Builder;->add(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/FormBody$Builder;");
        return builderAdd;
    }

    public static FormBody safedk_FormBody$Builder_build_0d44afd3f14e4e235ca9e91309f8dbff(FormBody.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/FormBody$Builder;->build()Lokhttp3/FormBody;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (FormBody) DexBridge.generateEmptyObject("Lokhttp3/FormBody;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/FormBody$Builder;->build()Lokhttp3/FormBody;");
        FormBody formBodyBuild = p0.build();
        startTimeStats.stopMeasure("Lokhttp3/FormBody$Builder;->build()Lokhttp3/FormBody;");
        return formBodyBuild;
    }

    public static FormBody.Builder safedk_FormBody$Builder_init_4001e88a50fe42a8636d98dd1d8a1230() {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/FormBody$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/FormBody$Builder;-><init>()V");
        FormBody.Builder builder = new FormBody.Builder();
        startTimeStats.stopMeasure("Lokhttp3/FormBody$Builder;-><init>()V");
        return builder;
    }

    public static HttpUrl.Builder safedk_HttpUrl$Builder_addEncodedQueryParameter_50ec5275b8805dd702881d71b707a76b(HttpUrl.Builder p0, String p1, String p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/HttpUrl$Builder;->addEncodedQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/HttpUrl$Builder;->addEncodedQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;");
        HttpUrl.Builder builderAddEncodedQueryParameter = p0.addEncodedQueryParameter(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/HttpUrl$Builder;->addEncodedQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;");
        return builderAddEncodedQueryParameter;
    }

    public static HttpUrl.Builder safedk_HttpUrl$Builder_addQueryParameter_54329af8780e800b30aabdb397d7c2dd(HttpUrl.Builder p0, String p1, String p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/HttpUrl$Builder;->addQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/HttpUrl$Builder;->addQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;");
        HttpUrl.Builder builderAddQueryParameter = p0.addQueryParameter(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/HttpUrl$Builder;->addQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;");
        return builderAddQueryParameter;
    }

    public static HttpUrl safedk_HttpUrl$Builder_build_5ffc488223a0735950c0ce2cbfd30dd2(HttpUrl.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/HttpUrl$Builder;->build()Lokhttp3/HttpUrl;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/HttpUrl$Builder;->build()Lokhttp3/HttpUrl;");
        HttpUrl httpUrlBuild = p0.build();
        startTimeStats.stopMeasure("Lokhttp3/HttpUrl$Builder;->build()Lokhttp3/HttpUrl;");
        return httpUrlBuild;
    }

    public static HttpUrl.Builder safedk_HttpUrl_newBuilder_a93e4dfb917855db97ca3dfc55467be5(HttpUrl p0, String p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/HttpUrl;->newBuilder(Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/HttpUrl;->newBuilder(Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;");
        HttpUrl.Builder builderNewBuilder = p0.newBuilder(p1);
        startTimeStats.stopMeasure("Lokhttp3/HttpUrl;->newBuilder(Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;");
        return builderNewBuilder;
    }

    public static HttpUrl safedk_HttpUrl_resolve_48200d2a8265ade4e062fa7cc0f422e8(HttpUrl p0, String p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/HttpUrl;->resolve(Ljava/lang/String;)Lokhttp3/HttpUrl;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/HttpUrl;->resolve(Ljava/lang/String;)Lokhttp3/HttpUrl;");
        HttpUrl httpUrlResolve = p0.resolve(p1);
        startTimeStats.stopMeasure("Lokhttp3/HttpUrl;->resolve(Ljava/lang/String;)Lokhttp3/HttpUrl;");
        return httpUrlResolve;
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

    public static String safedk_MediaType_toString_db5ed44602ac475a4e48d8e3cd3645d4(MediaType p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/MediaType;->toString()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/MediaType;->toString()Ljava/lang/String;");
        String string = p0.toString();
        startTimeStats.stopMeasure("Lokhttp3/MediaType;->toString()Ljava/lang/String;");
        return string;
    }

    public static MultipartBody.Builder safedk_MultipartBody$Builder_addPart_17adacc3216aa945cff04a192588c352(MultipartBody.Builder p0, Headers p1, RequestBody p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/MultipartBody$Builder;->addPart(Lokhttp3/Headers;Lokhttp3/RequestBody;)Lokhttp3/MultipartBody$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/MultipartBody$Builder;->addPart(Lokhttp3/Headers;Lokhttp3/RequestBody;)Lokhttp3/MultipartBody$Builder;");
        MultipartBody.Builder builderAddPart = p0.addPart(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/MultipartBody$Builder;->addPart(Lokhttp3/Headers;Lokhttp3/RequestBody;)Lokhttp3/MultipartBody$Builder;");
        return builderAddPart;
    }

    public static MultipartBody.Builder safedk_MultipartBody$Builder_addPart_fdd502b2a24145b7abce574e141749c0(MultipartBody.Builder p0, MultipartBody.Part p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/MultipartBody$Builder;->addPart(Lokhttp3/MultipartBody$Part;)Lokhttp3/MultipartBody$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/MultipartBody$Builder;->addPart(Lokhttp3/MultipartBody$Part;)Lokhttp3/MultipartBody$Builder;");
        MultipartBody.Builder builderAddPart = p0.addPart(p1);
        startTimeStats.stopMeasure("Lokhttp3/MultipartBody$Builder;->addPart(Lokhttp3/MultipartBody$Part;)Lokhttp3/MultipartBody$Builder;");
        return builderAddPart;
    }

    public static MultipartBody safedk_MultipartBody$Builder_build_6908731bf6360b1f6e8d9ed1a5f55307(MultipartBody.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/MultipartBody$Builder;->build()Lokhttp3/MultipartBody;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (MultipartBody) DexBridge.generateEmptyObject("Lokhttp3/MultipartBody;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/MultipartBody$Builder;->build()Lokhttp3/MultipartBody;");
        MultipartBody multipartBodyBuild = p0.build();
        startTimeStats.stopMeasure("Lokhttp3/MultipartBody$Builder;->build()Lokhttp3/MultipartBody;");
        return multipartBodyBuild;
    }

    public static MultipartBody.Builder safedk_MultipartBody$Builder_init_94866c6fea9bc307c28a79504ee35206() {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/MultipartBody$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/MultipartBody$Builder;-><init>()V");
        MultipartBody.Builder builder = new MultipartBody.Builder();
        startTimeStats.stopMeasure("Lokhttp3/MultipartBody$Builder;-><init>()V");
        return builder;
    }

    public static MultipartBody.Builder safedk_MultipartBody$Builder_setType_3ffccc11302a93829ec4e6a0adae7f39(MultipartBody.Builder p0, MediaType p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/MultipartBody$Builder;->setType(Lokhttp3/MediaType;)Lokhttp3/MultipartBody$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/MultipartBody$Builder;->setType(Lokhttp3/MediaType;)Lokhttp3/MultipartBody$Builder;");
        MultipartBody.Builder type = p0.setType(p1);
        startTimeStats.stopMeasure("Lokhttp3/MultipartBody$Builder;->setType(Lokhttp3/MediaType;)Lokhttp3/MultipartBody$Builder;");
        return type;
    }

    public static Request.Builder safedk_Request$Builder_addHeader_36c78498aee092d41f3b13b21e116328(Request.Builder p0, String p1, String p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;");
        Request.Builder builderAddHeader = p0.addHeader(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;");
        return builderAddHeader;
    }

    public static Request safedk_Request$Builder_build_5022332062847c34cd7c7d26b73649ed(Request.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Request$Builder;->build()Lokhttp3/Request;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Request$Builder;->build()Lokhttp3/Request;");
        Request requestBuild = p0.build();
        startTimeStats.stopMeasure("Lokhttp3/Request$Builder;->build()Lokhttp3/Request;");
        return requestBuild;
    }

    public static Request.Builder safedk_Request$Builder_headers_d6106c4a888e0324411066f61e2c3acd(Request.Builder p0, Headers p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Request$Builder;->headers(Lokhttp3/Headers;)Lokhttp3/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Request$Builder;->headers(Lokhttp3/Headers;)Lokhttp3/Request$Builder;");
        Request.Builder builderHeaders = p0.headers(p1);
        startTimeStats.stopMeasure("Lokhttp3/Request$Builder;->headers(Lokhttp3/Headers;)Lokhttp3/Request$Builder;");
        return builderHeaders;
    }

    public static Request.Builder safedk_Request$Builder_init_abf816e13d97595fc9a2d34c47d482f8() {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Request$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Request$Builder;-><init>()V");
        Request.Builder builder = new Request.Builder();
        startTimeStats.stopMeasure("Lokhttp3/Request$Builder;-><init>()V");
        return builder;
    }

    public static Request.Builder safedk_Request$Builder_method_e05e90f2f234a90402ad760d7397ab87(Request.Builder p0, String p1, RequestBody p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Request$Builder;->method(Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Request$Builder;->method(Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;");
        Request.Builder builderMethod = p0.method(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/Request$Builder;->method(Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;");
        return builderMethod;
    }

    public static Request.Builder safedk_Request$Builder_url_ae4c1b4dd6ad0f31adcad13f6c0b7250(Request.Builder p0, HttpUrl p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;");
        Request.Builder builderUrl = p0.url(p1);
        startTimeStats.stopMeasure("Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;");
        return builderUrl;
    }

    public static RequestBody safedk_RequestBody_create_bc9d6c65cf680c8d7caab3d8a91683fd(MediaType p0, byte[] p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;[B)Lokhttp3/RequestBody;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;[B)Lokhttp3/RequestBody;");
        RequestBody requestBodyCreate = RequestBody.create(p0, p1);
        startTimeStats.stopMeasure("Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;[B)Lokhttp3/RequestBody;");
        return requestBodyCreate;
    }

    public static MediaType safedk_getSField_MediaType_FORM_be64ab5756089d51ec668c9db5a0ae42() {
        Logger.d("OkHttp|SafeDK: SField> Lokhttp3/MultipartBody;->FORM:Lokhttp3/MediaType;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/MultipartBody;->FORM:Lokhttp3/MediaType;");
        MediaType mediaType = MultipartBody.FORM;
        startTimeStats.stopMeasure("Lokhttp3/MultipartBody;->FORM:Lokhttp3/MediaType;");
        return mediaType;
    }

    static void safedk_RequestBuilder_clinit_6db646376e771d18024c70dd51ec9e9b() {
        HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    RequestBuilder(String method, HttpUrl baseUrl, String relativeUrl, Headers headers, MediaType contentType, boolean hasBody, boolean isFormEncoded, boolean isMultipart) {
        this.method = method;
        this.baseUrl = baseUrl;
        this.relativeUrl = relativeUrl;
        this.contentType = contentType;
        this.hasBody = hasBody;
        if (headers != null) {
            safedk_Request$Builder_headers_d6106c4a888e0324411066f61e2c3acd(this.requestBuilder, headers);
        }
        if (isFormEncoded) {
            this.formBuilder = safedk_FormBody$Builder_init_4001e88a50fe42a8636d98dd1d8a1230();
        } else if (isMultipart) {
            this.multipartBuilder = safedk_MultipartBody$Builder_init_94866c6fea9bc307c28a79504ee35206();
            safedk_MultipartBody$Builder_setType_3ffccc11302a93829ec4e6a0adae7f39(this.multipartBuilder, safedk_getSField_MediaType_FORM_be64ab5756089d51ec668c9db5a0ae42());
        }
    }

    void setRelativeUrl(Object relativeUrl) {
        if (relativeUrl == null) {
            throw new NullPointerException("@Url parameter is null.");
        }
        this.relativeUrl = relativeUrl.toString();
    }

    void addHeader(String name, String value) {
        if ("Content-Type".equalsIgnoreCase(name)) {
            MediaType type = safedk_MediaType_parse_d9cf9a65018b524001df33bd0882f854(value);
            if (type == null) {
                throw new IllegalArgumentException("Malformed content type: " + value);
            }
            this.contentType = type;
            return;
        }
        safedk_Request$Builder_addHeader_36c78498aee092d41f3b13b21e116328(this.requestBuilder, name, value);
    }

    void addPathParam(String name, String value, boolean encoded) {
        if (this.relativeUrl == null) {
            throw new AssertionError();
        }
        this.relativeUrl = this.relativeUrl.replace("{" + name + "}", canonicalizeForPath(value, encoded));
    }

    private static String canonicalizeForPath(String input, boolean alreadyEncoded) {
        int i = 0;
        int limit = input.length();
        while (i < limit) {
            int codePoint = input.codePointAt(i);
            if (codePoint >= 32 && codePoint < 127 && PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(codePoint) == -1 && (alreadyEncoded || (codePoint != 47 && codePoint != 37))) {
                i += Character.charCount(codePoint);
            } else {
                Buffer out = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
                safedk_Buffer_writeUtf8_158d501b719c5ab8a0b9f5969af10475(out, input, 0, i);
                canonicalizeForPath(out, input, i, limit, alreadyEncoded);
                return safedk_Buffer_readUtf8_2e00d7b42ceb6a69503235f3c8eb0f8c(out);
            }
        }
        return input;
    }

    private static void canonicalizeForPath(Buffer out, String input, int pos, int limit, boolean alreadyEncoded) {
        Buffer utf8Buffer = null;
        int i = pos;
        while (i < limit) {
            int codePoint = input.codePointAt(i);
            if (!alreadyEncoded || (codePoint != 9 && codePoint != 10 && codePoint != 12 && codePoint != 13)) {
                if (codePoint < 32 || codePoint >= 127 || PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(codePoint) != -1 || (!alreadyEncoded && (codePoint == 47 || codePoint == 37))) {
                    if (utf8Buffer == null) {
                        utf8Buffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
                    }
                    safedk_Buffer_writeUtf8CodePoint_a6fbcefdcd795817e55f048e805c1572(utf8Buffer, codePoint);
                    while (!safedk_Buffer_exhausted_89690b53712fc3cee8a869cb4e3bff39(utf8Buffer)) {
                        int b = safedk_Buffer_readByte_9a598c237e54f50fe2c6a68a126305c2(utf8Buffer) & 255;
                        safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(out, 37);
                        safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(out, HEX_DIGITS[(b >> 4) & 15]);
                        safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(out, HEX_DIGITS[b & 15]);
                    }
                } else {
                    safedk_Buffer_writeUtf8CodePoint_a6fbcefdcd795817e55f048e805c1572(out, codePoint);
                }
            }
            i += Character.charCount(codePoint);
        }
    }

    void addQueryParam(String name, String value, boolean encoded) {
        if (this.relativeUrl != null) {
            this.urlBuilder = safedk_HttpUrl_newBuilder_a93e4dfb917855db97ca3dfc55467be5(this.baseUrl, this.relativeUrl);
            if (this.urlBuilder == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
            this.relativeUrl = null;
        }
        if (encoded) {
            safedk_HttpUrl$Builder_addEncodedQueryParameter_50ec5275b8805dd702881d71b707a76b(this.urlBuilder, name, value);
        } else {
            safedk_HttpUrl$Builder_addQueryParameter_54329af8780e800b30aabdb397d7c2dd(this.urlBuilder, name, value);
        }
    }

    void addFormField(String name, String value, boolean encoded) {
        if (encoded) {
            safedk_FormBody$Builder_addEncoded_afd7116a856672de443e1a00c6d939b1(this.formBuilder, name, value);
        } else {
            safedk_FormBody$Builder_add_cea7aa676723c900d57c075cd8d72062(this.formBuilder, name, value);
        }
    }

    void addPart(Headers headers, RequestBody body) {
        safedk_MultipartBody$Builder_addPart_17adacc3216aa945cff04a192588c352(this.multipartBuilder, headers, body);
    }

    void addPart(MultipartBody.Part part) {
        safedk_MultipartBody$Builder_addPart_fdd502b2a24145b7abce574e141749c0(this.multipartBuilder, part);
    }

    void setBody(RequestBody body) {
        this.body = body;
    }

    Request build() {
        HttpUrl url;
        HttpUrl.Builder urlBuilder = this.urlBuilder;
        if (urlBuilder != null) {
            url = safedk_HttpUrl$Builder_build_5ffc488223a0735950c0ce2cbfd30dd2(urlBuilder);
        } else {
            url = safedk_HttpUrl_resolve_48200d2a8265ade4e062fa7cc0f422e8(this.baseUrl, this.relativeUrl);
            if (url == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
        }
        RequestBody body = this.body;
        if (body == null) {
            if (this.formBuilder != null) {
                body = safedk_FormBody$Builder_build_0d44afd3f14e4e235ca9e91309f8dbff(this.formBuilder);
            } else if (this.multipartBuilder != null) {
                body = safedk_MultipartBody$Builder_build_6908731bf6360b1f6e8d9ed1a5f55307(this.multipartBuilder);
            } else if (this.hasBody) {
                body = safedk_RequestBody_create_bc9d6c65cf680c8d7caab3d8a91683fd(null, new byte[0]);
            }
        }
        MediaType contentType = this.contentType;
        if (contentType != null) {
            if (body != null) {
                body = new ContentTypeOverridingRequestBody(body, contentType);
            } else {
                safedk_Request$Builder_addHeader_36c78498aee092d41f3b13b21e116328(this.requestBuilder, "Content-Type", safedk_MediaType_toString_db5ed44602ac475a4e48d8e3cd3645d4(contentType));
            }
        }
        return safedk_Request$Builder_build_5022332062847c34cd7c7d26b73649ed(safedk_Request$Builder_method_e05e90f2f234a90402ad760d7397ab87(safedk_Request$Builder_url_ae4c1b4dd6ad0f31adcad13f6c0b7250(this.requestBuilder, url), this.method, body));
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class ContentTypeOverridingRequestBody extends RequestBody {
        private final MediaType contentType;
        private final RequestBody delegate;

        public static long safedk_RequestBody_contentLength_62212fcb0d80c5c4423699f88323d376(RequestBody p0) throws IOException {
            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/RequestBody;->contentLength()J");
            if (!DexBridge.isSDKEnabled("okhttp3")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/RequestBody;->contentLength()J");
            long jContentLength = p0.contentLength();
            startTimeStats.stopMeasure("Lokhttp3/RequestBody;->contentLength()J");
            return jContentLength;
        }

        public static void safedk_RequestBody_writeTo_93cf9add89fb996e477b95755aab699b(RequestBody p0, BufferedSink p1) throws IOException {
            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/RequestBody;->writeTo(Lokio/BufferedSink;)V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/RequestBody;->writeTo(Lokio/BufferedSink;)V");
                p0.writeTo(p1);
                startTimeStats.stopMeasure("Lokhttp3/RequestBody;->writeTo(Lokio/BufferedSink;)V");
            }
        }

        ContentTypeOverridingRequestBody(RequestBody delegate, MediaType contentType) {
            this.delegate = delegate;
            this.contentType = contentType;
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.contentType;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() throws IOException {
            return safedk_RequestBody_contentLength_62212fcb0d80c5c4423699f88323d376(this.delegate);
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink sink) throws IOException {
            safedk_RequestBody_writeTo_93cf9add89fb996e477b95755aab699b(this.delegate, sink);
        }
    }
}
