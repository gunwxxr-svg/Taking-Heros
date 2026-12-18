package com.hyprmx.android.sdk.utility;

import com.hyprmx.android.sdk.HyprMXHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import mf.org.apache.xerces.xinclude.XIncludeHandler;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.Callback;
import okhttp3.hyprmx.MediaType;
import okhttp3.hyprmx.OkHttpClient;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.RequestBody;
import okhttp3.hyprmx.Response;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HttpRequest {
    private static final String GET_METHOD = "GET";
    public static final MediaType MEDIA_TYPE_JSON = null;
    private static final String POST_METHOD = "POST";
    private static final String PUT_METHOD = "PUT";
    private static final String _userAgent = null;
    private static OkHttpClient okHttpClient;
    private final String _method;
    private final String _url;
    private final RequestBody requestBody;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/HttpRequest;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/HttpRequest;-><clinit>()V");
            safedk_HttpRequest_clinit_f4b918516b4856bba579dc2dbc331218();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/HttpRequest;-><clinit>()V");
        }
    }

    public static void safedk_Call_enqueue_2b48f70c157e7b31ea03616d668f59b5(Call p0, Callback p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Call;->enqueue(Lokhttp3/hyprmx/Callback;)V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Call;->enqueue(Lokhttp3/hyprmx/Callback;)V");
            p0.enqueue(p1);
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/Call;->enqueue(Lokhttp3/hyprmx/Callback;)V");
        }
    }

    public static Response safedk_Call_execute_4c31cd403bc7fe654326fa9b0e1fd77e(Call p0) throws IOException {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Call;->execute()Lokhttp3/hyprmx/Response;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Call;->execute()Lokhttp3/hyprmx/Response;");
        Response responseExecute = p0.execute();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Call;->execute()Lokhttp3/hyprmx/Response;");
        return responseExecute;
    }

    public static MediaType safedk_MediaType_parse_b859ffe6b1462bd32adebb432077e883(String p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/MediaType;->parse(Ljava/lang/String;)Lokhttp3/hyprmx/MediaType;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/MediaType;->parse(Ljava/lang/String;)Lokhttp3/hyprmx/MediaType;");
        MediaType mediaType = MediaType.parse(p0);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/MediaType;->parse(Ljava/lang/String;)Lokhttp3/hyprmx/MediaType;");
        return mediaType;
    }

    public static String safedk_MediaType_toString_4b0cb45fee0f469117b672e3e1faa9a5(MediaType p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/MediaType;->toString()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/MediaType;->toString()Ljava/lang/String;");
        String string = p0.toString();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/MediaType;->toString()Ljava/lang/String;");
        return string;
    }

    public static OkHttpClient safedk_OkHttpClient$Builder_build_7e0b4f35651d69ef083a0c0b06b27b18(OkHttpClient.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/OkHttpClient$Builder;->build()Lokhttp3/hyprmx/OkHttpClient;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/OkHttpClient$Builder;->build()Lokhttp3/hyprmx/OkHttpClient;");
        OkHttpClient okHttpClientBuild = p0.build();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/OkHttpClient$Builder;->build()Lokhttp3/hyprmx/OkHttpClient;");
        return okHttpClientBuild;
    }

    public static OkHttpClient.Builder safedk_OkHttpClient$Builder_connectTimeout_ea62aa6523969358cd2728320c12e7e6(OkHttpClient.Builder p0, long p1, TimeUnit p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        OkHttpClient.Builder builderConnectTimeout = p0.connectTimeout(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        return builderConnectTimeout;
    }

    public static OkHttpClient.Builder safedk_OkHttpClient$Builder_followRedirects_fe49f351ac4ff24932ab06611e8c8622(OkHttpClient.Builder p0, boolean p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/OkHttpClient$Builder;->followRedirects(Z)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/OkHttpClient$Builder;->followRedirects(Z)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        OkHttpClient.Builder builderFollowRedirects = p0.followRedirects(p1);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/OkHttpClient$Builder;->followRedirects(Z)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        return builderFollowRedirects;
    }

    public static OkHttpClient.Builder safedk_OkHttpClient$Builder_init_39f355a25f2a1464ac345352e446b683() {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/OkHttpClient$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/OkHttpClient$Builder;-><init>()V");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/OkHttpClient$Builder;-><init>()V");
        return builder;
    }

    public static OkHttpClient.Builder safedk_OkHttpClient$Builder_readTimeout_e0a7ca0901601c86c1a40b0172b83dba(OkHttpClient.Builder p0, long p1, TimeUnit p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        OkHttpClient.Builder timeout = p0.readTimeout(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        return timeout;
    }

    public static OkHttpClient.Builder safedk_OkHttpClient$Builder_writeTimeout_72985919aab71ba3ae8bd46884e2bda4(OkHttpClient.Builder p0, long p1, TimeUnit p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        OkHttpClient.Builder builderWriteTimeout = p0.writeTimeout(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/hyprmx/OkHttpClient$Builder;");
        return builderWriteTimeout;
    }

    public static OkHttpClient.Builder safedk_OkHttpClient_newBuilder_b9064589472e08f28f62cbd33a0beb39(OkHttpClient p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/OkHttpClient;->newBuilder()Lokhttp3/hyprmx/OkHttpClient$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/OkHttpClient;->newBuilder()Lokhttp3/hyprmx/OkHttpClient$Builder;");
        OkHttpClient.Builder builderNewBuilder = p0.newBuilder();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/OkHttpClient;->newBuilder()Lokhttp3/hyprmx/OkHttpClient$Builder;");
        return builderNewBuilder;
    }

    public static Call safedk_OkHttpClient_newCall_5dfc6222e123b2952f9f525ecc12f147(OkHttpClient p0, Request p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/OkHttpClient;->newCall(Lokhttp3/hyprmx/Request;)Lokhttp3/hyprmx/Call;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/OkHttpClient;->newCall(Lokhttp3/hyprmx/Request;)Lokhttp3/hyprmx/Call;");
        Call callNewCall = p0.newCall(p1);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/OkHttpClient;->newCall(Lokhttp3/hyprmx/Request;)Lokhttp3/hyprmx/Call;");
        return callNewCall;
    }

    public static Request.Builder safedk_Request$Builder_addHeader_642ee583b919121977f820ff881bba30(Request.Builder p0, String p1, String p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/hyprmx/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/hyprmx/Request$Builder;");
        Request.Builder builderAddHeader = p0.addHeader(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/hyprmx/Request$Builder;");
        return builderAddHeader;
    }

    public static Request safedk_Request$Builder_build_8f9a243e1d562684b3608d220c1a9372(Request.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Request$Builder;->build()Lokhttp3/hyprmx/Request;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Request$Builder;->build()Lokhttp3/hyprmx/Request;");
        Request requestBuild = p0.build();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Request$Builder;->build()Lokhttp3/hyprmx/Request;");
        return requestBuild;
    }

    public static Request.Builder safedk_Request$Builder_get_4ca87b0cd2c8fe1064b891f84562d31a(Request.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Request$Builder;->get()Lokhttp3/hyprmx/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Request$Builder;->get()Lokhttp3/hyprmx/Request$Builder;");
        Request.Builder builder = p0.get();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Request$Builder;->get()Lokhttp3/hyprmx/Request$Builder;");
        return builder;
    }

    public static Request.Builder safedk_Request$Builder_header_f3a4f6b4e812f2bda554edda645a6747(Request.Builder p0, String p1, String p2) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/hyprmx/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/hyprmx/Request$Builder;");
        Request.Builder builderHeader = p0.header(p1, p2);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/hyprmx/Request$Builder;");
        return builderHeader;
    }

    public static Request.Builder safedk_Request$Builder_init_3076185b286cf217e7c1096c38a28204() {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Request$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Request$Builder;-><init>()V");
        Request.Builder builder = new Request.Builder();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Request$Builder;-><init>()V");
        return builder;
    }

    public static Request.Builder safedk_Request$Builder_post_649ba11cf2db2adacd8e2f79826df737(Request.Builder p0, RequestBody p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Request$Builder;->post(Lokhttp3/hyprmx/RequestBody;)Lokhttp3/hyprmx/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Request$Builder;->post(Lokhttp3/hyprmx/RequestBody;)Lokhttp3/hyprmx/Request$Builder;");
        Request.Builder builderPost = p0.post(p1);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Request$Builder;->post(Lokhttp3/hyprmx/RequestBody;)Lokhttp3/hyprmx/Request$Builder;");
        return builderPost;
    }

    public static Request.Builder safedk_Request$Builder_put_5d265217b630db0cda67ee978d1601ed(Request.Builder p0, RequestBody p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Request$Builder;->put(Lokhttp3/hyprmx/RequestBody;)Lokhttp3/hyprmx/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Request$Builder;->put(Lokhttp3/hyprmx/RequestBody;)Lokhttp3/hyprmx/Request$Builder;");
        Request.Builder builderPut = p0.put(p1);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Request$Builder;->put(Lokhttp3/hyprmx/RequestBody;)Lokhttp3/hyprmx/Request$Builder;");
        return builderPut;
    }

    public static Request.Builder safedk_Request$Builder_url_91b403b9b4834c740cea216b2b490f87(Request.Builder p0, String p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/hyprmx/Request$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/hyprmx/Request$Builder;");
        Request.Builder builderUrl = p0.url(p1);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/hyprmx/Request$Builder;");
        return builderUrl;
    }

    public static RequestBody safedk_RequestBody_create_74be9c09616a997b57fe4516f33c8211(MediaType p0, String p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/RequestBody;->create(Lokhttp3/hyprmx/MediaType;Ljava/lang/String;)Lokhttp3/hyprmx/RequestBody;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/RequestBody;->create(Lokhttp3/hyprmx/MediaType;Ljava/lang/String;)Lokhttp3/hyprmx/RequestBody;");
        RequestBody requestBodyCreate = RequestBody.create(p0, p1);
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/RequestBody;->create(Lokhttp3/hyprmx/MediaType;Ljava/lang/String;)Lokhttp3/hyprmx/RequestBody;");
        return requestBodyCreate;
    }

    static void safedk_HttpRequest_clinit_f4b918516b4856bba579dc2dbc331218() {
        MEDIA_TYPE_JSON = safedk_MediaType_parse_b859ffe6b1462bd32adebb432077e883("application/json; charset=utf-8");
        _userAgent = HyprMXHelper.getInstance().getUserAgent();
        okHttpClient = getOkHttpClient();
    }

    public static HttpRequest createPost(String url, JSONObject json) {
        return new HttpRequest(url, safedk_RequestBody_create_74be9c09616a997b57fe4516f33c8211(MEDIA_TYPE_JSON, json.toString()), "POST");
    }

    public static HttpRequest createPut(String url, JSONObject json) {
        return new HttpRequest(url, safedk_RequestBody_create_74be9c09616a997b57fe4516f33c8211(MEDIA_TYPE_JSON, json.toString()), PUT_METHOD);
    }

    public static HttpRequest createGet(String url) {
        return new HttpRequest(url, null, "GET");
    }

    private HttpRequest(String url, RequestBody requestBody, String method) {
        this._url = url;
        this.requestBody = requestBody;
        this._method = method;
    }

    public Response execute() throws IOException {
        Utils.assertRunningOnBackgroundThread();
        return executeWithHeader(null, null);
    }

    public Response executeWithHeader(String name, String value) throws IOException {
        Utils.assertRunningOnBackgroundThread();
        Request.Builder builder = getBuilder();
        if (name != null && value != null) {
            safedk_Request$Builder_addHeader_642ee583b919121977f820ff881bba30(builder, name, value);
        }
        return safedk_Call_execute_4c31cd403bc7fe654326fa9b0e1fd77e(safedk_OkHttpClient_newCall_5dfc6222e123b2952f9f525ecc12f147(getOkHttpClient(), safedk_Request$Builder_build_8f9a243e1d562684b3608d220c1a9372(builder)));
    }

    public Response executeWithoutRedirect() throws IOException {
        Utils.assertRunningOnBackgroundThread();
        return safedk_Call_execute_4c31cd403bc7fe654326fa9b0e1fd77e(safedk_OkHttpClient_newCall_5dfc6222e123b2952f9f525ecc12f147(safedk_OkHttpClient$Builder_build_7e0b4f35651d69ef083a0c0b06b27b18(safedk_OkHttpClient$Builder_followRedirects_fe49f351ac4ff24932ab06611e8c8622(safedk_OkHttpClient_newBuilder_b9064589472e08f28f62cbd33a0beb39(getOkHttpClient()), false)), safedk_Request$Builder_build_8f9a243e1d562684b3608d220c1a9372(getBuilder())));
    }

    public void enqueue(Callback callback) {
        safedk_Call_enqueue_2b48f70c157e7b31ea03616d668f59b5(safedk_OkHttpClient_newCall_5dfc6222e123b2952f9f525ecc12f147(getOkHttpClient(), safedk_Request$Builder_build_8f9a243e1d562684b3608d220c1a9372(getBuilder())), callback);
    }

    private Request.Builder getBuilder() {
        Request.Builder baseRequestBuilder = getBaseRequestBuilder();
        if ("GET".equals(this._method)) {
            safedk_Request$Builder_get_4ca87b0cd2c8fe1064b891f84562d31a(baseRequestBuilder);
        } else if ("POST".equals(this._method)) {
            safedk_Request$Builder_post_649ba11cf2db2adacd8e2f79826df737(baseRequestBuilder, this.requestBody);
        } else if (PUT_METHOD.equals(this._method)) {
            safedk_Request$Builder_put_5d265217b630db0cda67ee978d1601ed(baseRequestBuilder, this.requestBody);
        }
        return baseRequestBuilder;
    }

    protected Request.Builder getBaseRequestBuilder() {
        Request.Builder builderSafedk_Request$Builder_init_3076185b286cf217e7c1096c38a28204 = safedk_Request$Builder_init_3076185b286cf217e7c1096c38a28204();
        safedk_Request$Builder_addHeader_642ee583b919121977f820ff881bba30(safedk_Request$Builder_addHeader_642ee583b919121977f820ff881bba30(safedk_Request$Builder_addHeader_642ee583b919121977f820ff881bba30(safedk_Request$Builder_header_f3a4f6b4e812f2bda554edda645a6747(safedk_Request$Builder_url_91b403b9b4834c740cea216b2b490f87(builderSafedk_Request$Builder_init_3076185b286cf217e7c1096c38a28204, this._url), Values.USER_AGENT, _userAgent), "content-type", safedk_MediaType_toString_4b0cb45fee0f469117b672e3e1faa9a5(safedk_MediaType_parse_b859ffe6b1462bd32adebb432077e883("application/json; charset=utf-8"))), XIncludeHandler.HTTP_ACCEPT, "application/json"), XIncludeHandler.HTTP_ACCEPT_LANGUAGE, "en-us");
        return builderSafedk_Request$Builder_init_3076185b286cf217e7c1096c38a28204;
    }

    public static OkHttpClient getOkHttpClient() {
        if (okHttpClient == null) {
            okHttpClient = safedk_OkHttpClient$Builder_build_7e0b4f35651d69ef083a0c0b06b27b18(safedk_OkHttpClient$Builder_readTimeout_e0a7ca0901601c86c1a40b0172b83dba(safedk_OkHttpClient$Builder_writeTimeout_72985919aab71ba3ae8bd46884e2bda4(safedk_OkHttpClient$Builder_connectTimeout_ea62aa6523969358cd2728320c12e7e6(safedk_OkHttpClient$Builder_init_39f355a25f2a1464ac345352e446b683(), 30L, TimeUnit.SECONDS), 30L, TimeUnit.SECONDS), 30L, TimeUnit.SECONDS));
        }
        return okHttpClient;
    }

    @Deprecated
    static void setOkHttpClient(OkHttpClient okHttpClient2) {
        okHttpClient = okHttpClient2;
    }
}
