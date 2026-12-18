package retrofit2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes2.dex */
public final class Response<T> {
    private final T body;
    private final ResponseBody errorBody;
    private final okhttp3.Response rawResponse;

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

    public static Request.Builder safedk_Request$Builder_url_13237a11c6e80eb9902ec4d499544835(Request.Builder p0, String p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;");
        Request.Builder builderUrl = p0.url(p1);
        startTimeStats.stopMeasure("Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;");
        return builderUrl;
    }

    public static okhttp3.Response safedk_Response$Builder_build_7e8099ddb3ee1ddcdde46073cc285ce1(okhttp3.Response.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->build()Lokhttp3/Response;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->build()Lokhttp3/Response;");
        okhttp3.Response responseBuild = p0.build();
        startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->build()Lokhttp3/Response;");
        return responseBuild;
    }

    public static okhttp3.Response.Builder safedk_Response$Builder_code_dd43fd96f4eb4c369e6435d79527bbc1(okhttp3.Response.Builder p0, int p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->code(I)Lokhttp3/Response$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->code(I)Lokhttp3/Response$Builder;");
        okhttp3.Response.Builder builderCode = p0.code(p1);
        startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->code(I)Lokhttp3/Response$Builder;");
        return builderCode;
    }

    public static okhttp3.Response.Builder safedk_Response$Builder_headers_994797f8211a01d0f8e87250af5e79f8(okhttp3.Response.Builder p0, Headers p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->headers(Lokhttp3/Headers;)Lokhttp3/Response$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->headers(Lokhttp3/Headers;)Lokhttp3/Response$Builder;");
        okhttp3.Response.Builder builderHeaders = p0.headers(p1);
        startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->headers(Lokhttp3/Headers;)Lokhttp3/Response$Builder;");
        return builderHeaders;
    }

    public static okhttp3.Response.Builder safedk_Response$Builder_init_a036af10f346578569ab7e01086b2438() {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;-><init>()V");
        okhttp3.Response.Builder builder = new okhttp3.Response.Builder();
        startTimeStats.stopMeasure("Lokhttp3/Response$Builder;-><init>()V");
        return builder;
    }

    public static okhttp3.Response.Builder safedk_Response$Builder_message_d9fc2dc4ea495336237972c98874d422(okhttp3.Response.Builder p0, String p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->message(Ljava/lang/String;)Lokhttp3/Response$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->message(Ljava/lang/String;)Lokhttp3/Response$Builder;");
        okhttp3.Response.Builder builderMessage = p0.message(p1);
        startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->message(Ljava/lang/String;)Lokhttp3/Response$Builder;");
        return builderMessage;
    }

    public static okhttp3.Response.Builder safedk_Response$Builder_protocol_57358402209eb7182869391a983dd9ee(okhttp3.Response.Builder p0, Protocol p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->protocol(Lokhttp3/Protocol;)Lokhttp3/Response$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->protocol(Lokhttp3/Protocol;)Lokhttp3/Response$Builder;");
        okhttp3.Response.Builder builderProtocol = p0.protocol(p1);
        startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->protocol(Lokhttp3/Protocol;)Lokhttp3/Response$Builder;");
        return builderProtocol;
    }

    public static okhttp3.Response.Builder safedk_Response$Builder_request_5ac3364d3441abecd32def83309ee40d(okhttp3.Response.Builder p0, Request p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->request(Lokhttp3/Request;)Lokhttp3/Response$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->request(Lokhttp3/Request;)Lokhttp3/Response$Builder;");
        okhttp3.Response.Builder builderRequest = p0.request(p1);
        startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->request(Lokhttp3/Request;)Lokhttp3/Response$Builder;");
        return builderRequest;
    }

    public static int safedk_Response_code_050bd6255e30b00116c358c8fc89f6ca(okhttp3.Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response;->code()I");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response;->code()I");
        int iCode = p0.code();
        startTimeStats.stopMeasure("Lokhttp3/Response;->code()I");
        return iCode;
    }

    public static Headers safedk_Response_headers_cb28d85cf589f81f79813e724e8ee8b6(okhttp3.Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response;->headers()Lokhttp3/Headers;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response;->headers()Lokhttp3/Headers;");
        Headers headers = p0.headers();
        startTimeStats.stopMeasure("Lokhttp3/Response;->headers()Lokhttp3/Headers;");
        return headers;
    }

    public static boolean safedk_Response_isSuccessful_3868961cf60a38ec46af961ad9d943ba(okhttp3.Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response;->isSuccessful()Z");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response;->isSuccessful()Z");
        boolean zIsSuccessful = p0.isSuccessful();
        startTimeStats.stopMeasure("Lokhttp3/Response;->isSuccessful()Z");
        return zIsSuccessful;
    }

    public static String safedk_Response_message_bd5f5eadb50fba6270d9a4057f233bfe(okhttp3.Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response;->message()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response;->message()Ljava/lang/String;");
        String strMessage = p0.message();
        startTimeStats.stopMeasure("Lokhttp3/Response;->message()Ljava/lang/String;");
        return strMessage;
    }

    public static String safedk_Response_toString_ce573428cb3fcfd54679e94a1d74677f(okhttp3.Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response;->toString()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response;->toString()Ljava/lang/String;");
        String string = p0.toString();
        startTimeStats.stopMeasure("Lokhttp3/Response;->toString()Ljava/lang/String;");
        return string;
    }

    public static Protocol safedk_getSField_Protocol_HTTP_1_1_879cc623d7755414a4b264680b83d7c2() {
        Logger.d("OkHttp|SafeDK: SField> Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (Protocol) DexBridge.generateEmptyObject("Lokhttp3/Protocol;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;");
        Protocol protocol = Protocol.HTTP_1_1;
        startTimeStats.stopMeasure("Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;");
        return protocol;
    }

    public static <T> Response<T> success(T body) {
        return success(body, safedk_Response$Builder_build_7e8099ddb3ee1ddcdde46073cc285ce1(safedk_Response$Builder_request_5ac3364d3441abecd32def83309ee40d(safedk_Response$Builder_protocol_57358402209eb7182869391a983dd9ee(safedk_Response$Builder_message_d9fc2dc4ea495336237972c98874d422(safedk_Response$Builder_code_dd43fd96f4eb4c369e6435d79527bbc1(safedk_Response$Builder_init_a036af10f346578569ab7e01086b2438(), 200), "OK"), safedk_getSField_Protocol_HTTP_1_1_879cc623d7755414a4b264680b83d7c2()), safedk_Request$Builder_build_5022332062847c34cd7c7d26b73649ed(safedk_Request$Builder_url_13237a11c6e80eb9902ec4d499544835(safedk_Request$Builder_init_abf816e13d97595fc9a2d34c47d482f8(), "http://localhost/")))));
    }

    public static <T> Response<T> success(T body, Headers headers) {
        if (headers == null) {
            throw new NullPointerException("headers == null");
        }
        return success(body, safedk_Response$Builder_build_7e8099ddb3ee1ddcdde46073cc285ce1(safedk_Response$Builder_request_5ac3364d3441abecd32def83309ee40d(safedk_Response$Builder_headers_994797f8211a01d0f8e87250af5e79f8(safedk_Response$Builder_protocol_57358402209eb7182869391a983dd9ee(safedk_Response$Builder_message_d9fc2dc4ea495336237972c98874d422(safedk_Response$Builder_code_dd43fd96f4eb4c369e6435d79527bbc1(safedk_Response$Builder_init_a036af10f346578569ab7e01086b2438(), 200), "OK"), safedk_getSField_Protocol_HTTP_1_1_879cc623d7755414a4b264680b83d7c2()), headers), safedk_Request$Builder_build_5022332062847c34cd7c7d26b73649ed(safedk_Request$Builder_url_13237a11c6e80eb9902ec4d499544835(safedk_Request$Builder_init_abf816e13d97595fc9a2d34c47d482f8(), "http://localhost/")))));
    }

    public static <T> Response<T> success(T body, okhttp3.Response rawResponse) {
        if (rawResponse == null) {
            throw new NullPointerException("rawResponse == null");
        }
        if (!safedk_Response_isSuccessful_3868961cf60a38ec46af961ad9d943ba(rawResponse)) {
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        return new Response<>(rawResponse, body, null);
    }

    public static <T> Response<T> error(int code, ResponseBody body) {
        if (code < 400) {
            throw new IllegalArgumentException("code < 400: " + code);
        }
        return error(body, safedk_Response$Builder_build_7e8099ddb3ee1ddcdde46073cc285ce1(safedk_Response$Builder_request_5ac3364d3441abecd32def83309ee40d(safedk_Response$Builder_protocol_57358402209eb7182869391a983dd9ee(safedk_Response$Builder_code_dd43fd96f4eb4c369e6435d79527bbc1(safedk_Response$Builder_init_a036af10f346578569ab7e01086b2438(), code), safedk_getSField_Protocol_HTTP_1_1_879cc623d7755414a4b264680b83d7c2()), safedk_Request$Builder_build_5022332062847c34cd7c7d26b73649ed(safedk_Request$Builder_url_13237a11c6e80eb9902ec4d499544835(safedk_Request$Builder_init_abf816e13d97595fc9a2d34c47d482f8(), "http://localhost/")))));
    }

    public static <T> Response<T> error(ResponseBody body, okhttp3.Response rawResponse) {
        if (body == null) {
            throw new NullPointerException("body == null");
        }
        if (rawResponse == null) {
            throw new NullPointerException("rawResponse == null");
        }
        if (safedk_Response_isSuccessful_3868961cf60a38ec46af961ad9d943ba(rawResponse)) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new Response<>(rawResponse, null, body);
    }

    private Response(okhttp3.Response rawResponse, T body, ResponseBody errorBody) {
        this.rawResponse = rawResponse;
        this.body = body;
        this.errorBody = errorBody;
    }

    public okhttp3.Response raw() {
        return this.rawResponse;
    }

    public int code() {
        return safedk_Response_code_050bd6255e30b00116c358c8fc89f6ca(this.rawResponse);
    }

    public String message() {
        return safedk_Response_message_bd5f5eadb50fba6270d9a4057f233bfe(this.rawResponse);
    }

    public Headers headers() {
        return safedk_Response_headers_cb28d85cf589f81f79813e724e8ee8b6(this.rawResponse);
    }

    public boolean isSuccessful() {
        return safedk_Response_isSuccessful_3868961cf60a38ec46af961ad9d943ba(this.rawResponse);
    }

    public T body() {
        return this.body;
    }

    public ResponseBody errorBody() {
        return this.errorBody;
    }

    public String toString() {
        return safedk_Response_toString_ce573428cb3fcfd54679e94a1d74677f(this.rawResponse);
    }
}
