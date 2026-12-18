package com.vungle.warren.network;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.provider.Settings;
import android.support.annotation.NonNull;
import android.support.v4.content.PermissionChecker;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.LocationConst;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.moat.analytics.mobile.vng.MoatAnalytics;
import com.moat.analytics.mobile.vng.MoatOptions;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.safedk.android.internal.partials.VungleNetworkBridge;
import com.safedk.android.internal.partials.VunglePackagemanagerBridge;
import com.safedk.android.internal.partials.VungleThreadBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.soomla.traceback.integrations.vungle.h;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.Storage;
import com.vungle.warren.error.VungleError;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.model.Cookie;
import com.vungle.warren.model.JsonUtil;
import com.vungle.warren.ui.VungleActivity;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import mf.org.apache.xerces.impl.Constants;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Converter;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes2.dex */
public class VungleApiClient {
    private static String BASE_URL = null;
    private static String HEADER_UA = null;
    public static final String MANUFACTURER_AMAZON = "Amazon";
    private static final String TAG = "VungleApiClient";
    private static VungleApiClient _instance;
    private static VungleApi api;
    private static OkHttpClient client;
    private JsonObject appBody;
    private String cacheDir;
    private WeakReference<Context> context;
    private JsonObject deviceBody;
    private boolean enableMoat;
    private boolean limitAdTracking;
    private JsonObject location;
    private String newEndpoint;
    private String reportAdEndpoint;
    private String requestAdEndpoint;
    private Map<String, Long> retryAfterDataMap = new ConcurrentHashMap();
    private String riEndpoint;
    private boolean shouldTransmitIMEI;
    private Storage storage;
    private VungleApi timeoutApi;
    private String uaString;
    private JsonObject userBody;
    private String userImei;
    private boolean willPlayAdEnabled;
    private String willPlayAdEndpoint;
    private int willPlayAdTimeout;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/network/VungleApiClient;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/network/VungleApiClient;-><clinit>()V");
            safedk_VungleApiClient_clinit_0d77459788cecbdfb5681adc42318435();
            startTimeStats.stopMeasure("Lcom/vungle/warren/network/VungleApiClient;-><clinit>()V");
        }
    }

    public static void safedk_Call_enqueue_e306c584720f847a912558313ac465e2(Call p0, Callback p1) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
        if (DexBridge.isSDKEnabled("retrofit2")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("retrofit2", "Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
            VungleNetworkBridge.retrofitCall_enqueue(p0, p1);
            startTimeStats.stopMeasure("Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V");
        }
    }

    public static void safedk_Callback_onFailure_40ed2c428fab7c09f93f6e569bb1b9c2(Callback p0, Call p1, Throwable p2) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Callback;->onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V");
        if (DexBridge.isSDKEnabled("retrofit2")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("retrofit2", "Lretrofit2/Callback;->onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V");
            p0.onFailure(p1, p2);
            startTimeStats.stopMeasure("Lretrofit2/Callback;->onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V");
        }
    }

    public static GsonConverterFactory safedk_GsonConverterFactory_create_10363af03e0bc8680717e3ab63c04b91() {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/converter/gson/GsonConverterFactory;->create()Lretrofit2/converter/gson/GsonConverterFactory;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return (GsonConverterFactory) DexBridge.generateEmptyObject("Lretrofit2/converter/gson/GsonConverterFactory;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/converter/gson/GsonConverterFactory;->create()Lretrofit2/converter/gson/GsonConverterFactory;");
        GsonConverterFactory gsonConverterFactoryCreate = GsonConverterFactory.create();
        startTimeStats.stopMeasure("Lretrofit2/converter/gson/GsonConverterFactory;->create()Lretrofit2/converter/gson/GsonConverterFactory;");
        return gsonConverterFactoryCreate;
    }

    public static String safedk_Headers_get_617aea4a523b218a22b87f9f898851c6(Headers p0, String p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;");
        String str = p0.get(p1);
        startTimeStats.stopMeasure("Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;");
        return str;
    }

    public static HttpUrl safedk_HttpUrl_parse_ee9219ed6bd98ed8d8d483bce2eb99b3(String p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/HttpUrl;->parse(Ljava/lang/String;)Lokhttp3/HttpUrl;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/HttpUrl;->parse(Ljava/lang/String;)Lokhttp3/HttpUrl;");
        HttpUrl httpUrl = HttpUrl.parse(p0);
        startTimeStats.stopMeasure("Lokhttp3/HttpUrl;->parse(Ljava/lang/String;)Lokhttp3/HttpUrl;");
        return httpUrl;
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static OkHttpClient.Builder safedk_OkHttpClient$Builder_addInterceptor_eed94c24f468590b4b08620843659847(OkHttpClient.Builder p0, Interceptor p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;");
        OkHttpClient.Builder builderAddInterceptor = p0.addInterceptor(p1);
        startTimeStats.stopMeasure("Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;");
        return builderAddInterceptor;
    }

    public static OkHttpClient safedk_OkHttpClient$Builder_build_cde847420cbd06303771fbdea51e5daa(OkHttpClient.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;");
        OkHttpClient okHttpClientBuild = p0.build();
        startTimeStats.stopMeasure("Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;");
        return okHttpClientBuild;
    }

    public static OkHttpClient.Builder safedk_OkHttpClient$Builder_init_ffb8020c117aff6c96255aebf92f6ab7() {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/OkHttpClient$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/OkHttpClient$Builder;-><init>()V");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        startTimeStats.stopMeasure("Lokhttp3/OkHttpClient$Builder;-><init>()V");
        return builder;
    }

    public static Headers safedk_Response_headers_84e0edbfbd6c1422632ad9f3c61bfe25(Response p0) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->headers()Lokhttp3/Headers;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->headers()Lokhttp3/Headers;");
        Headers headers = p0.headers();
        startTimeStats.stopMeasure("Lretrofit2/Response;->headers()Lokhttp3/Headers;");
        return headers;
    }

    public static Retrofit.Builder safedk_Retrofit$Builder_addConverterFactory_bc00b8366a1b29a5256479e2e44205a8(Retrofit.Builder p0, Converter.Factory p1) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;");
        Retrofit.Builder builderAddConverterFactory = p0.addConverterFactory(p1);
        startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;");
        return builderAddConverterFactory;
    }

    public static Retrofit.Builder safedk_Retrofit$Builder_baseUrl_2d39d725faefc38d1892cbc1bc8d3691(Retrofit.Builder p0, String p1) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;");
        Retrofit.Builder builderBaseUrl = p0.baseUrl(p1);
        startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;");
        return builderBaseUrl;
    }

    public static Retrofit safedk_Retrofit$Builder_build_817d04c173c633a7e42582462cd4858e(Retrofit.Builder p0) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;");
        Retrofit retrofitBuild = p0.build();
        startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;");
        return retrofitBuild;
    }

    public static Retrofit.Builder safedk_Retrofit$Builder_client_872c5e762d697eb1a576842779da6e76(Retrofit.Builder p0, OkHttpClient p1) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;");
        Retrofit.Builder builderClient = p0.client(p1);
        startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;");
        return builderClient;
    }

    public static Retrofit.Builder safedk_Retrofit$Builder_init_c59dbff3f9f8d257bcfec6c91dcd3ad7() {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;-><init>()V");
        Retrofit.Builder builder = new Retrofit.Builder();
        startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;-><init>()V");
        return builder;
    }

    public static Object safedk_Retrofit_create_e9ef8adbd128dd436be3f8c2c470280c(Retrofit p0, Class p1) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return (VungleApi) DexBridge.generateEmptyObject("Lcom/vungle/warren/network/VungleApi;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;");
        Object objCreate = p0.create(p1);
        startTimeStats.stopMeasure("Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;");
        return objCreate;
    }

    static void safedk_VungleApiClient_clinit_0d77459788cecbdfb5681adc42318435() {
        HEADER_UA = MANUFACTURER_AMAZON.equals(Build.MANUFACTURER) ? "VungleAmazon/6.3.17" : "VungleDroid/6.3.17";
        BASE_URL = "https://ads.api.vungle.com/";
    }

    private VungleApiClient() {
        Interceptor responseInterceptor = new Interceptor() { // from class: com.vungle.warren.network.VungleApiClient.1
            public static String safedk_Headers_get_617aea4a523b218a22b87f9f898851c6(Headers p0, String p1) {
                Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("okhttp3")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;");
                String str = p0.get(p1);
                startTimeStats.stopMeasure("Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;");
                return str;
            }

            public static String safedk_HttpUrl_encodedPath_b374d3037af016122eb59264b2503d2f(HttpUrl p0) {
                Logger.d("OkHttp|SafeDK: Call> Lokhttp3/HttpUrl;->encodedPath()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("okhttp3")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/HttpUrl;->encodedPath()Ljava/lang/String;");
                String strEncodedPath = p0.encodedPath();
                startTimeStats.stopMeasure("Lokhttp3/HttpUrl;->encodedPath()Ljava/lang/String;");
                return strEncodedPath;
            }

            public static okhttp3.Response safedk_Interceptor$Chain_proceed_4425feed88b0de2f967e54123db7596f(Interceptor.Chain p0, Request p1) throws IOException {
                Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Interceptor$Chain;->proceed(Lokhttp3/Request;)Lokhttp3/Response;");
                if (!DexBridge.isSDKEnabled("okhttp3")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/Interceptor$Chain;->proceed(Lokhttp3/Request;)Lokhttp3/Response;");
                okhttp3.Response responseProceed = p0.proceed(p1);
                startTimeStats.stopMeasure("Lokhttp3/Interceptor$Chain;->proceed(Lokhttp3/Request;)Lokhttp3/Response;");
                return responseProceed;
            }

            public static Request safedk_Interceptor$Chain_request_be210d32cef8a17f7d59752b3f9bd7df(Interceptor.Chain p0) {
                Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Interceptor$Chain;->request()Lokhttp3/Request;");
                if (!DexBridge.isSDKEnabled("okhttp3")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/Interceptor$Chain;->request()Lokhttp3/Request;");
                Request request = p0.request();
                startTimeStats.stopMeasure("Lokhttp3/Interceptor$Chain;->request()Lokhttp3/Request;");
                return request;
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

            public static HttpUrl safedk_Request_url_94edd31b6555809be16f474caa349cd8(Request p0) {
                Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Request;->url()Lokhttp3/HttpUrl;");
                if (!DexBridge.isSDKEnabled("okhttp3")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/Request;->url()Lokhttp3/HttpUrl;");
                HttpUrl httpUrlUrl = p0.url();
                startTimeStats.stopMeasure("Lokhttp3/Request;->url()Lokhttp3/HttpUrl;");
                return httpUrlUrl;
            }

            public static okhttp3.Response.Builder safedk_Response$Builder_addHeader_f2815c5ec89ea44e7d33f1439f117f9a(okhttp3.Response.Builder p0, String p1, String p2) {
                Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Response$Builder;");
                if (!DexBridge.isSDKEnabled("okhttp3")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Response$Builder;");
                okhttp3.Response.Builder builderAddHeader = p0.addHeader(p1, p2);
                startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Response$Builder;");
                return builderAddHeader;
            }

            public static okhttp3.Response.Builder safedk_Response$Builder_body_8d512eae496b0c9eb4714a57225fbc1f(okhttp3.Response.Builder p0, ResponseBody p1) {
                Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;");
                if (!DexBridge.isSDKEnabled("okhttp3")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;");
                okhttp3.Response.Builder builderBody = p0.body(p1);
                startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;");
                return builderBody;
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

            public static ResponseBody safedk_ResponseBody_create_52e59d72a55abf4ba4a47eaf93121599(MediaType p0, String p1) {
                Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/ResponseBody;");
                if (!DexBridge.isSDKEnabled("okhttp3")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/ResponseBody;");
                ResponseBody responseBodyCreate = ResponseBody.create(p0, p1);
                startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/ResponseBody;");
                return responseBodyCreate;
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

            @Override // okhttp3.Interceptor
            public okhttp3.Response intercept(Interceptor.Chain chain) throws IOException {
                Request request = safedk_Interceptor$Chain_request_be210d32cef8a17f7d59752b3f9bd7df(chain);
                String urlPath = safedk_HttpUrl_encodedPath_b374d3037af016122eb59264b2503d2f(safedk_Request_url_94edd31b6555809be16f474caa349cd8(request));
                Long retryExpireTime = (Long) VungleApiClient.this.retryAfterDataMap.get(urlPath);
                if (retryExpireTime != null) {
                    long currentTimeStamp = System.currentTimeMillis();
                    long newRetryAfter = TimeUnit.MILLISECONDS.toSeconds(retryExpireTime.longValue() - currentTimeStamp);
                    if (newRetryAfter <= 0) {
                        VungleApiClient.this.retryAfterDataMap.remove(urlPath);
                    } else {
                        return safedk_Response$Builder_build_7e8099ddb3ee1ddcdde46073cc285ce1(safedk_Response$Builder_body_8d512eae496b0c9eb4714a57225fbc1f(safedk_Response$Builder_message_d9fc2dc4ea495336237972c98874d422(safedk_Response$Builder_protocol_57358402209eb7182869391a983dd9ee(safedk_Response$Builder_code_dd43fd96f4eb4c369e6435d79527bbc1(safedk_Response$Builder_addHeader_f2815c5ec89ea44e7d33f1439f117f9a(safedk_Response$Builder_request_5ac3364d3441abecd32def83309ee40d(safedk_Response$Builder_init_a036af10f346578569ab7e01086b2438(), request), "Retry-After", "" + newRetryAfter), 500), safedk_getSField_Protocol_HTTP_1_1_879cc623d7755414a4b264680b83d7c2()), "Server is busy"), safedk_ResponseBody_create_52e59d72a55abf4ba4a47eaf93121599(safedk_MediaType_parse_d9cf9a65018b524001df33bd0882f854("application/json; charset=utf-8"), "{\"Error\":\"Retry-After\"}")));
                    }
                }
                okhttp3.Response response = safedk_Interceptor$Chain_proceed_4425feed88b0de2f967e54123db7596f(chain, request);
                if (response != null) {
                    int responseCode = safedk_Response_code_050bd6255e30b00116c358c8fc89f6ca(response);
                    if (responseCode == 429 || responseCode == 500 || responseCode == 502 || responseCode == 503) {
                        String retryAfterTimeStr = safedk_Headers_get_617aea4a523b218a22b87f9f898851c6(safedk_Response_headers_cb28d85cf589f81f79813e724e8ee8b6(response), "Retry-After");
                        if (!TextUtils.isEmpty(retryAfterTimeStr)) {
                            try {
                                long retryAfterTimeValue = Long.parseLong(retryAfterTimeStr);
                                if (retryAfterTimeValue > 0) {
                                    VungleApiClient.this.retryAfterDataMap.put(urlPath, Long.valueOf((1000 * retryAfterTimeValue) + System.currentTimeMillis()));
                                    return response;
                                }
                                return response;
                            } catch (NumberFormatException e) {
                                Log.d(VungleApiClient.TAG, "Retry-After value is not an valid value");
                                return response;
                            }
                        }
                        return response;
                    }
                    return response;
                }
                return response;
            }
        };
        OkHttpClient.Builder builder = safedk_OkHttpClient$Builder_addInterceptor_eed94c24f468590b4b08620843659847(safedk_OkHttpClient$Builder_init_ffb8020c117aff6c96255aebf92f6ab7(), responseInterceptor);
        client = safedk_OkHttpClient$Builder_build_cde847420cbd06303771fbdea51e5daa(builder);
        Retrofit retrofit = safedk_Retrofit$Builder_build_817d04c173c633a7e42582462cd4858e(safedk_Retrofit$Builder_client_872c5e762d697eb1a576842779da6e76(safedk_Retrofit$Builder_addConverterFactory_bc00b8366a1b29a5256479e2e44205a8(safedk_Retrofit$Builder_baseUrl_2d39d725faefc38d1892cbc1bc8d3691(safedk_Retrofit$Builder_init_c59dbff3f9f8d257bcfec6c91dcd3ad7(), BASE_URL), safedk_GsonConverterFactory_create_10363af03e0bc8680717e3ab63c04b91()), client));
        api = (VungleApi) safedk_Retrofit_create_e9ef8adbd128dd436be3f8c2c470280c(retrofit, VungleApi.class);
    }

    public static void updateIMEI(String imei, boolean shouldTransmit) {
        _instance.userImei = imei;
        _instance.shouldTransmitIMEI = shouldTransmit;
    }

    public static void addWrapperInfo(WrapperFramework wrapperFramework, String wrapperFrameworkVersion) {
        if (wrapperFramework != null && wrapperFramework != WrapperFramework.none) {
            HEADER_UA += ";" + wrapperFramework;
            if (wrapperFrameworkVersion != null && !wrapperFrameworkVersion.isEmpty()) {
                HEADER_UA += "/" + wrapperFrameworkVersion;
            }
        }
    }

    public static synchronized void init(final Context context, String appID, String cacheDir, Storage storage) {
        if (_instance == null) {
            _instance = new VungleApiClient();
            _instance.storage = storage;
            _instance.context = new WeakReference<>(context);
            _instance.shouldTransmitIMEI = false;
            _instance.cacheDir = cacheDir;
            JsonObject app = new JsonObject();
            app.addProperty("id", appID);
            app.addProperty(TJAdUnitConstants.String.BUNDLE, context.getPackageName());
            try {
                app.addProperty("ver", context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
            } catch (PackageManager.NameNotFoundException e) {
                app.addProperty("ver", "1.0");
            }
            JsonObject device = new JsonObject();
            device.addProperty("make", Build.MANUFACTURER);
            device.addProperty("model", Build.MODEL);
            device.addProperty("osv", Build.VERSION.RELEASE);
            device.addProperty("carrier", ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName());
            device.addProperty("os", MANUFACTURER_AMAZON.equals(Build.MANUFACTURER) ? "amazon" : "android");
            DisplayMetrics dm = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getDefaultDisplay().getMetrics(dm);
            device.addProperty(i.WIDTH, Integer.valueOf(dm.widthPixels));
            device.addProperty(i.HEIGHT, Integer.valueOf(dm.heightPixels));
            JsonObject ext = new JsonObject();
            JsonObject vungle = new JsonObject();
            ext.add(h.INTEGRATION_NAME, vungle);
            device.add("ext", ext);
            if (Build.VERSION.SDK_INT >= 17) {
                _instance.uaString = WebSettings.getDefaultUserAgent(context);
                device.addProperty("ua", _instance.uaString);
                _instance.deviceBody = device;
            } else if (Looper.getMainLooper() == Looper.myLooper()) {
                _instance.uaString = new WebView(context.getApplicationContext()).getSettings().getUserAgentString();
                device.addProperty("ua", _instance.uaString);
                _instance.deviceBody = device;
            } else {
                _instance.deviceBody = device;
                try {
                    _instance.uaString = System.getProperty("http.agent");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                final CountDownLatch latch = new CountDownLatch(1);
                Handler handler = new Handler(Looper.getMainLooper());
                handler.post(new Runnable() { // from class: com.vungle.warren.network.VungleApiClient.2
                    @Override // java.lang.Runnable
                    public void run() {
                        VungleApiClient._instance.deviceBody.addProperty("ua", new WebView(context.getApplicationContext()).getSettings().getUserAgentString());
                        latch.countDown();
                    }
                });
                try {
                    latch.await();
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
            }
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0 || context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                Location location = null;
                LocationManager locationManager = (LocationManager) context.getSystemService(i.LOCATION);
                List<String> providers = locationManager.getProviders(true);
                if (providers != null) {
                    for (String provider : providers) {
                        Location locationFromProvider = locationManager.getLastKnownLocation(provider);
                        if (locationFromProvider != null && (location == null || locationFromProvider.getAccuracy() < location.getAccuracy())) {
                            location = locationFromProvider;
                        }
                    }
                    if (location != null) {
                        JsonObject locationJsonObj = new JsonObject();
                        locationJsonObj.addProperty(LocationConst.ACCURACY, String.valueOf(location.getAccuracy()));
                        locationJsonObj.addProperty(LocationConst.LATITUDE, String.valueOf(location.getLatitude()));
                        locationJsonObj.addProperty(LocationConst.LONGITUDE, String.valueOf(location.getLongitude()));
                        locationJsonObj.addProperty("speed", String.valueOf(location.getSpeed()));
                        locationJsonObj.addProperty("timestamp", Long.valueOf(location.getTime()));
                        _instance.location = locationJsonObj;
                    }
                }
            } else {
                Log.d(TAG, "Location permission was not granted, location information will not be included");
            }
            VungleThreadBridge.asyncTaskExecute(new AdvertisingIDTask(), new Void[0]);
            _instance.appBody = app;
        }
    }

    public static void config(@NonNull final Callback<JsonObject> callback) {
        try {
            JsonObject body = new JsonObject();
            body.add("device", _instance.getDeviceBody());
            body.add("app", _instance.appBody);
            body.add("user", _instance.getUserBody());
            JsonObject request = new JsonObject();
            request.addProperty("is_auto_cached_enforced", (Boolean) false);
            body.add("request", request);
            VungleApiClient vungleApiClient = _instance;
            safedk_Call_enqueue_e306c584720f847a912558313ac465e2(api.config(HEADER_UA, body), new Callback<JsonObject>() { // from class: com.vungle.warren.network.VungleApiClient.3
                public static void safedk_Callback_onFailure_40ed2c428fab7c09f93f6e569bb1b9c2(Callback p0, Call p1, Throwable p2) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Callback;->onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V");
                    if (DexBridge.isSDKEnabled("retrofit2")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Callback;->onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V");
                        p0.onFailure(p1, p2);
                        startTimeStats.stopMeasure("Lretrofit2/Callback;->onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V");
                    }
                }

                public static void safedk_Callback_onResponse_73b68e8bf956b118b274c8cf42e9e247(Callback p0, Call p1, Response p2) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Callback;->onResponse(Lretrofit2/Call;Lretrofit2/Response;)V");
                    if (DexBridge.isSDKEnabled("retrofit2")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Callback;->onResponse(Lretrofit2/Call;Lretrofit2/Response;)V");
                        p0.onResponse(p1, p2);
                        startTimeStats.stopMeasure("Lretrofit2/Callback;->onResponse(Lretrofit2/Call;Lretrofit2/Response;)V");
                    }
                }

                public static GsonConverterFactory safedk_GsonConverterFactory_create_10363af03e0bc8680717e3ab63c04b91() {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/converter/gson/GsonConverterFactory;->create()Lretrofit2/converter/gson/GsonConverterFactory;");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return (GsonConverterFactory) DexBridge.generateEmptyObject("Lretrofit2/converter/gson/GsonConverterFactory;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/converter/gson/GsonConverterFactory;->create()Lretrofit2/converter/gson/GsonConverterFactory;");
                    GsonConverterFactory gsonConverterFactoryCreate = GsonConverterFactory.create();
                    startTimeStats.stopMeasure("Lretrofit2/converter/gson/GsonConverterFactory;->create()Lretrofit2/converter/gson/GsonConverterFactory;");
                    return gsonConverterFactoryCreate;
                }

                public static HttpUrl safedk_HttpUrl_parse_ee9219ed6bd98ed8d8d483bce2eb99b3(String p0) {
                    Logger.d("OkHttp|SafeDK: Call> Lokhttp3/HttpUrl;->parse(Ljava/lang/String;)Lokhttp3/HttpUrl;");
                    if (!DexBridge.isSDKEnabled("okhttp3")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/HttpUrl;->parse(Ljava/lang/String;)Lokhttp3/HttpUrl;");
                    HttpUrl httpUrl = HttpUrl.parse(p0);
                    startTimeStats.stopMeasure("Lokhttp3/HttpUrl;->parse(Ljava/lang/String;)Lokhttp3/HttpUrl;");
                    return httpUrl;
                }

                public static String safedk_HttpUrl_toString_018f95b9e7b15f08b8d95d0685d7c6cc(HttpUrl p0) {
                    Logger.d("OkHttp|SafeDK: Call> Lokhttp3/HttpUrl;->toString()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled("okhttp3")) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/HttpUrl;->toString()Ljava/lang/String;");
                    String string = p0.toString();
                    startTimeStats.stopMeasure("Lokhttp3/HttpUrl;->toString()Ljava/lang/String;");
                    return string;
                }

                public static MoatAnalytics safedk_MoatAnalytics_getInstance_3e8083b089e8560527679853773ca324() {
                    Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/vng/MoatAnalytics;");
                    if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/vng/MoatAnalytics;");
                    MoatAnalytics moatAnalytics = MoatAnalytics.getInstance();
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAnalytics;->getInstance()Lcom/moat/analytics/mobile/vng/MoatAnalytics;");
                    return moatAnalytics;
                }

                public static void safedk_MoatAnalytics_start_b3a3062b82e0d210ace664905e68b4bc(MoatAnalytics p0, MoatOptions p1, Application p2) {
                    Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/MoatAnalytics;->start(Lcom/moat/analytics/mobile/vng/MoatOptions;Landroid/app/Application;)V");
                    if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatAnalytics;->start(Lcom/moat/analytics/mobile/vng/MoatOptions;Landroid/app/Application;)V");
                        p0.start(p1, p2);
                        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatAnalytics;->start(Lcom/moat/analytics/mobile/vng/MoatOptions;Landroid/app/Application;)V");
                    }
                }

                public static MoatOptions safedk_MoatOptions_init_29e47b77b5e0b0570487f98bd40efac5() {
                    Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/vng/MoatOptions;-><init>()V");
                    if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatOptions;-><init>()V");
                    MoatOptions moatOptions = new MoatOptions();
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatOptions;-><init>()V");
                    return moatOptions;
                }

                public static OkHttpClient safedk_OkHttpClient$Builder_build_cde847420cbd06303771fbdea51e5daa(OkHttpClient.Builder p0) {
                    Logger.d("OkHttp|SafeDK: Call> Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;");
                    if (!DexBridge.isSDKEnabled("okhttp3")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;");
                    OkHttpClient okHttpClientBuild = p0.build();
                    startTimeStats.stopMeasure("Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;");
                    return okHttpClientBuild;
                }

                public static OkHttpClient.Builder safedk_OkHttpClient$Builder_readTimeout_bcd7f2148e1fe420db3878105c05368c(OkHttpClient.Builder p0, long p1, TimeUnit p2) {
                    Logger.d("OkHttp|SafeDK: Call> Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;");
                    if (!DexBridge.isSDKEnabled("okhttp3")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;");
                    OkHttpClient.Builder timeout = p0.readTimeout(p1, p2);
                    startTimeStats.stopMeasure("Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;");
                    return timeout;
                }

                public static OkHttpClient.Builder safedk_OkHttpClient_newBuilder_7affa6e71851ddfb19e6ca262d2a3ce9(OkHttpClient p0) {
                    Logger.d("OkHttp|SafeDK: Call> Lokhttp3/OkHttpClient;->newBuilder()Lokhttp3/OkHttpClient$Builder;");
                    if (!DexBridge.isSDKEnabled("okhttp3")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/OkHttpClient;->newBuilder()Lokhttp3/OkHttpClient$Builder;");
                    OkHttpClient.Builder builderNewBuilder = p0.newBuilder();
                    startTimeStats.stopMeasure("Lokhttp3/OkHttpClient;->newBuilder()Lokhttp3/OkHttpClient$Builder;");
                    return builderNewBuilder;
                }

                public static Object safedk_Response_body_cb963e9d0d653612c1acdb1b4b01b3bf(Response p0) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->body()Ljava/lang/Object;");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return (JsonObject) DexBridge.generateEmptyObject("Lcom/google/gson/JsonObject;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->body()Ljava/lang/Object;");
                    Object objBody = p0.body();
                    startTimeStats.stopMeasure("Lretrofit2/Response;->body()Ljava/lang/Object;");
                    return objBody;
                }

                public static boolean safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(Response p0) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->isSuccessful()Z");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->isSuccessful()Z");
                    boolean zIsSuccessful = p0.isSuccessful();
                    startTimeStats.stopMeasure("Lretrofit2/Response;->isSuccessful()Z");
                    return zIsSuccessful;
                }

                public static Retrofit.Builder safedk_Retrofit$Builder_addConverterFactory_bc00b8366a1b29a5256479e2e44205a8(Retrofit.Builder p0, Converter.Factory p1) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;");
                    Retrofit.Builder builderAddConverterFactory = p0.addConverterFactory(p1);
                    startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;");
                    return builderAddConverterFactory;
                }

                public static Retrofit.Builder safedk_Retrofit$Builder_baseUrl_2d39d725faefc38d1892cbc1bc8d3691(Retrofit.Builder p0, String p1) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;");
                    Retrofit.Builder builderBaseUrl = p0.baseUrl(p1);
                    startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;");
                    return builderBaseUrl;
                }

                public static Retrofit safedk_Retrofit$Builder_build_817d04c173c633a7e42582462cd4858e(Retrofit.Builder p0) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;");
                    Retrofit retrofitBuild = p0.build();
                    startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;");
                    return retrofitBuild;
                }

                public static Retrofit.Builder safedk_Retrofit$Builder_client_872c5e762d697eb1a576842779da6e76(Retrofit.Builder p0, OkHttpClient p1) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;");
                    Retrofit.Builder builderClient = p0.client(p1);
                    startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;");
                    return builderClient;
                }

                public static Retrofit.Builder safedk_Retrofit$Builder_init_c59dbff3f9f8d257bcfec6c91dcd3ad7() {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit$Builder;-><init>()V");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit$Builder;-><init>()V");
                    Retrofit.Builder builder = new Retrofit.Builder();
                    startTimeStats.stopMeasure("Lretrofit2/Retrofit$Builder;-><init>()V");
                    return builder;
                }

                public static Object safedk_Retrofit_create_e9ef8adbd128dd436be3f8c2c470280c(Retrofit p0, Class p1) {
                    Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;");
                    if (!DexBridge.isSDKEnabled("retrofit2")) {
                        return (VungleApi) DexBridge.generateEmptyObject("Lcom/vungle/warren/network/VungleApi;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("retrofit2", "Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;");
                    Object objCreate = p0.create(p1);
                    startTimeStats.stopMeasure("Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;");
                    return objCreate;
                }

                public static void safedk_putField_Z_disableAdIdCollection_b6cf6bcc532164c891ade045a5eb6af2(MoatOptions pObj, boolean pField) {
                    Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/vng/MoatOptions;->disableAdIdCollection:Z");
                    if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatOptions;->disableAdIdCollection:Z");
                        pObj.disableAdIdCollection = pField;
                        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatOptions;->disableAdIdCollection:Z");
                    }
                }

                public static void safedk_putField_Z_disableLocationServices_8ef5448a3478da0b094602c486815293(MoatOptions pObj, boolean pField) {
                    Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/vng/MoatOptions;->disableLocationServices:Z");
                    if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatOptions;->disableLocationServices:Z");
                        pObj.disableLocationServices = pField;
                        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatOptions;->disableLocationServices:Z");
                    }
                }

                public static void safedk_putField_Z_loggingEnabled_ca680613093a2679e67693aefc4349ad(MoatOptions pObj, boolean pField) {
                    Logger.d("MoatAnalytics|SafeDK: Field> Lcom/moat/analytics/mobile/vng/MoatOptions;->loggingEnabled:Z");
                    if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/MoatOptions;->loggingEnabled:Z");
                        pObj.loggingEnabled = pField;
                        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/MoatOptions;->loggingEnabled:Z");
                    }
                }

                @Override // retrofit2.Callback
                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                    if (!safedk_Response_isSuccessful_313315d32e3e888dd80d9624aa5e8511(response)) {
                        safedk_Callback_onResponse_73b68e8bf956b118b274c8cf42e9e247(callback, call, response);
                        return;
                    }
                    JsonObject jsonObject = (JsonObject) safedk_Response_body_cb963e9d0d653612c1acdb1b4b01b3bf(response);
                    Log.d(VungleApiClient.TAG, "Config Response: " + jsonObject);
                    if (JsonUtil.hasNonNull(jsonObject, "sleep")) {
                        String errorMessage = JsonUtil.hasNonNull(jsonObject, TJAdUnitConstants.String.VIDEO_INFO) ? jsonObject.get(TJAdUnitConstants.String.VIDEO_INFO).getAsString() : "";
                        Log.e(VungleApiClient.TAG, "Error Initializing Vungle. Please try again. " + errorMessage);
                        safedk_Callback_onFailure_40ed2c428fab7c09f93f6e569bb1b9c2(callback, call, new VungleException(3));
                        return;
                    }
                    if (!JsonUtil.hasNonNull(jsonObject, "endpoints")) {
                        Log.e(VungleApiClient.TAG, "Error Initializing Vungle. Please try again. ");
                        safedk_Callback_onFailure_40ed2c428fab7c09f93f6e569bb1b9c2(callback, call, new VungleException(3));
                        return;
                    }
                    JsonObject endpoints = jsonObject.getAsJsonObject("endpoints");
                    HttpUrl newUrl = safedk_HttpUrl_parse_ee9219ed6bd98ed8d8d483bce2eb99b3(endpoints.get("new").getAsString());
                    HttpUrl adsUrl = safedk_HttpUrl_parse_ee9219ed6bd98ed8d8d483bce2eb99b3(endpoints.get(CampaignUnit.JSON_KEY_ADS).getAsString());
                    HttpUrl willPlayAdUrl = safedk_HttpUrl_parse_ee9219ed6bd98ed8d8d483bce2eb99b3(endpoints.get("will_play_ad").getAsString());
                    HttpUrl reportAdUrl = safedk_HttpUrl_parse_ee9219ed6bd98ed8d8d483bce2eb99b3(endpoints.get("report_ad").getAsString());
                    HttpUrl reportIncentivized = safedk_HttpUrl_parse_ee9219ed6bd98ed8d8d483bce2eb99b3(endpoints.get("ri").getAsString());
                    VungleApiClient._instance.newEndpoint = safedk_HttpUrl_toString_018f95b9e7b15f08b8d95d0685d7c6cc(newUrl);
                    VungleApiClient._instance.requestAdEndpoint = safedk_HttpUrl_toString_018f95b9e7b15f08b8d95d0685d7c6cc(adsUrl);
                    VungleApiClient._instance.willPlayAdEndpoint = safedk_HttpUrl_toString_018f95b9e7b15f08b8d95d0685d7c6cc(willPlayAdUrl);
                    VungleApiClient._instance.reportAdEndpoint = safedk_HttpUrl_toString_018f95b9e7b15f08b8d95d0685d7c6cc(reportAdUrl);
                    VungleApiClient._instance.riEndpoint = safedk_HttpUrl_toString_018f95b9e7b15f08b8d95d0685d7c6cc(reportIncentivized);
                    JsonObject willPlayAd = jsonObject.getAsJsonObject("will_play_ad");
                    VungleApiClient._instance.willPlayAdTimeout = willPlayAd.get("request_timeout").getAsInt();
                    VungleApiClient._instance.willPlayAdEnabled = willPlayAd.get("enabled").getAsBoolean();
                    JsonObject moatViewability = jsonObject.getAsJsonObject("viewability");
                    VungleApiClient._instance.enableMoat = moatViewability.get("moat").getAsBoolean();
                    safedk_Callback_onResponse_73b68e8bf956b118b274c8cf42e9e247(callback, call, response);
                    if (VungleApiClient._instance.willPlayAdEnabled) {
                        Log.v(VungleApiClient.TAG, "willPlayAd is enabled, generating a timeout client.");
                        VungleApiClient unused = VungleApiClient._instance;
                        OkHttpClient timeoutClient = safedk_OkHttpClient$Builder_build_cde847420cbd06303771fbdea51e5daa(safedk_OkHttpClient$Builder_readTimeout_bcd7f2148e1fe420db3878105c05368c(safedk_OkHttpClient_newBuilder_7affa6e71851ddfb19e6ca262d2a3ce9(VungleApiClient.client), VungleApiClient._instance.willPlayAdTimeout, TimeUnit.MILLISECONDS));
                        Retrofit timeoutRetro = safedk_Retrofit$Builder_build_817d04c173c633a7e42582462cd4858e(safedk_Retrofit$Builder_baseUrl_2d39d725faefc38d1892cbc1bc8d3691(safedk_Retrofit$Builder_addConverterFactory_bc00b8366a1b29a5256479e2e44205a8(safedk_Retrofit$Builder_client_872c5e762d697eb1a576842779da6e76(safedk_Retrofit$Builder_init_c59dbff3f9f8d257bcfec6c91dcd3ad7(), timeoutClient), safedk_GsonConverterFactory_create_10363af03e0bc8680717e3ab63c04b91()), "https://api.vungle.com/"));
                        VungleApiClient._instance.timeoutApi = (VungleApi) safedk_Retrofit_create_e9ef8adbd128dd436be3f8c2c470280c(timeoutRetro, VungleApi.class);
                    }
                    if (VungleApiClient.getMoatEnabled()) {
                        MoatOptions options = safedk_MoatOptions_init_29e47b77b5e0b0570487f98bd40efac5();
                        safedk_putField_Z_disableAdIdCollection_b6cf6bcc532164c891ade045a5eb6af2(options, true);
                        safedk_putField_Z_disableLocationServices_8ef5448a3478da0b094602c486815293(options, true);
                        safedk_putField_Z_loggingEnabled_ca680613093a2679e67693aefc4349ad(options, true);
                        safedk_MoatAnalytics_start_b3a3062b82e0d210ace664905e68b4bc(safedk_MoatAnalytics_getInstance_3e8083b089e8560527679853773ca324(), options, (Application) ((Context) VungleApiClient._instance.context.get()).getApplicationContext());
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<JsonObject> call, Throwable throwable) {
                    Log.e(VungleApiClient.TAG, "Failed to configure.", throwable);
                    safedk_Callback_onFailure_40ed2c428fab7c09f93f6e569bb1b9c2(callback, call, throwable);
                }
            });
        } catch (IllegalStateException notInitialized) {
            safedk_Callback_onFailure_40ed2c428fab7c09f93f6e569bb1b9c2(callback, null, notInitialized);
        }
    }

    public static Call<JsonObject> reportNew() throws IllegalStateException {
        if (_instance.newEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        HashMap<String, String> query = new HashMap<>(2);
        query.put("app_id", _instance.appBody.get("id").getAsString());
        query.put("ifa", _instance.getAdvertIdFromCookie());
        VungleApiClient vungleApiClient = _instance;
        return api.reportNew(HEADER_UA, _instance.newEndpoint, query);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static Call<JsonObject> requestAd(String placement, boolean isHeaderBiddingEnable) throws IllegalStateException {
        if (_instance.requestAdEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("device", _instance.getDeviceBody());
        jsonObject.add("app", _instance.appBody);
        jsonObject.add("user", _instance.getUserBody());
        JsonObject request = new JsonObject();
        JsonArray placementsArray = new JsonArray();
        placementsArray.add(placement);
        request.add("placements", placementsArray);
        request.addProperty("header_bidding", Boolean.valueOf(isHeaderBiddingEnable));
        jsonObject.add("request", request);
        VungleApiClient vungleApiClient = _instance;
        return api.ads(HEADER_UA, _instance.requestAdEndpoint, jsonObject);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static Call<JsonObject> willPlayAd(String placementID, boolean autoCached, String adToken) throws IllegalStateException, VungleError {
        if (_instance.willPlayAdEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        if (!_instance.willPlayAdEnabled) {
            throw new VungleError(6);
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("device", _instance.getDeviceBody());
        jsonObject.add("app", _instance.appBody);
        jsonObject.add("user", _instance.getUserBody());
        JsonObject request = new JsonObject();
        JsonObject placement = new JsonObject();
        placement.addProperty("reference_id", placementID);
        placement.addProperty("is_auto_cached", Boolean.valueOf(autoCached));
        request.add(VungleActivity.PLACEMENT_EXTRA, placement);
        request.addProperty("ad_token", adToken);
        jsonObject.add("request", request);
        return _instance.timeoutApi.willPlayAd(HEADER_UA, _instance.willPlayAdEndpoint, jsonObject);
    }

    public static Call<JsonObject> reportAd(JsonObject request) {
        if (_instance.reportAdEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        JsonObject body = new JsonObject();
        body.add("device", _instance.getDeviceBody());
        body.add("app", _instance.appBody);
        body.add("request", request);
        body.add("user", _instance.getUserBody());
        VungleApiClient vungleApiClient = _instance;
        return api.reportAd(HEADER_UA, _instance.reportAdEndpoint, body);
    }

    public static Call<JsonObject> ri(JsonObject request) {
        if (_instance.riEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        JsonObject body = new JsonObject();
        body.add("device", _instance.getDeviceBody());
        body.add("app", _instance.appBody);
        body.add("request", request);
        VungleApiClient vungleApiClient = _instance;
        return api.ri(HEADER_UA, _instance.riEndpoint, body);
    }

    public static void pingTPAT(final String url) {
        String finalUrl;
        Callback<ResponseBody> callback = new Callback<ResponseBody>() { // from class: com.vungle.warren.network.VungleApiClient.4
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable throwable) {
                Log.e(VungleApiClient.TAG, "Failed to ping TPAT Url : " + url);
            }
        };
        if (!TextUtils.isEmpty(url) && safedk_HttpUrl_parse_ee9219ed6bd98ed8d8d483bce2eb99b3(url) != null) {
            if (!TextUtils.isEmpty(_instance.userImei) && _instance.shouldTransmitIMEI) {
                finalUrl = url.replace("%imei%", _instance.userImei);
            } else {
                finalUrl = url;
            }
            VungleApiClient vungleApiClient = _instance;
            safedk_Call_enqueue_e306c584720f847a912558313ac465e2(api.pingTPAT(_instance.uaString, finalUrl), callback);
            return;
        }
        safedk_Callback_onFailure_40ed2c428fab7c09f93f6e569bb1b9c2(callback, null, new IllegalArgumentException("Malformed Url"));
    }

    @SuppressLint({"HardwareIds"})
    private JsonObject getDeviceBody() throws IllegalStateException {
        String batteryState;
        boolean isTV;
        String dataSaverStatus;
        NetworkInfo info;
        if (this.context.get() == null) {
            throw new IllegalStateException("Context is null, SDK not initialized");
        }
        JsonObject android2 = new JsonObject();
        String advertisingID = _instance.getAdvertIdFromCookie();
        if (advertisingID != null) {
            android2.addProperty(MANUFACTURER_AMAZON.equals(Build.MANUFACTURER) ? "amazon_advertising_id" : ApiHelperImpl.PARAM_GAID, advertisingID);
            this.deviceBody.addProperty("ifa", advertisingID);
            this.deviceBody.addProperty("lmt", Integer.valueOf(this.limitAdTracking ? 1 : 0));
        } else {
            String androidID = Settings.Secure.getString(this.context.get().getContentResolver(), "android_id");
            this.deviceBody.addProperty("ifa", androidID);
            this.deviceBody.addProperty("lmt", (Number) 0);
        }
        VungleThreadBridge.asyncTaskExecute(new AdvertisingIDTask(), new Void[0]);
        boolean isGooglePlayServicesAvailable = false;
        PackageManager packageManager = _instance.context.get().getPackageManager();
        List<PackageInfo> packageInfoList = VunglePackagemanagerBridge.packageManagerGetInstalledPackages(packageManager, 128);
        for (PackageInfo packageInfo : packageInfoList) {
            String packageName = packageInfo.packageName;
            if (packageName.equalsIgnoreCase("com.google.android.gms")) {
                isGooglePlayServicesAvailable = true;
            }
        }
        this.deviceBody.addProperty("is_google_play_services_available", Boolean.valueOf(isGooglePlayServicesAvailable));
        Intent batteryStatus = this.context.get().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int level = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(batteryStatus, "level", -1);
        int scale = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(batteryStatus, "scale", -1);
        if (level > 0 && scale > 0) {
            android2.addProperty("battery_level", Float.valueOf(level / scale));
        }
        int status = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(batteryStatus, "status", -1);
        if (status == -1) {
            batteryState = "UNKNOWN";
        } else if (status == 2 || status == 5) {
            switch (safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(batteryStatus, "plugged", -1)) {
                case 1:
                    batteryState = "BATTERY_PLUGGED_AC";
                    break;
                case 2:
                    batteryState = "BATTERY_PLUGGED_USB";
                    break;
                case 3:
                default:
                    batteryState = "BATTERY_PLUGGED_OTHERS";
                    break;
                case 4:
                    batteryState = "BATTERY_PLUGGED_WIRELESS";
                    break;
            }
        } else {
            batteryState = "NOT_CHARGING";
        }
        android2.addProperty("battery_state", batteryState);
        if (Build.VERSION.SDK_INT >= 21) {
            PowerManager powerManager = (PowerManager) this.context.get().getSystemService("power");
            android2.addProperty("battery_saver_enabled", Integer.valueOf((powerManager == null || !powerManager.isPowerSaveMode()) ? 0 : 1));
        }
        if (PermissionChecker.checkCallingOrSelfPermission(_instance.context.get(), "android.permission.ACCESS_NETWORK_STATE") == 0) {
            String connectionType = HlsMediaPlaylist.ENCRYPTION_METHOD_NONE;
            String connectionTypeDetail = HlsMediaPlaylist.ENCRYPTION_METHOD_NONE;
            ConnectivityManager cm = (ConnectivityManager) this.context.get().getSystemService("connectivity");
            if (cm != null && (info = VungleNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm)) != null) {
                switch (info.getType()) {
                    case 0:
                        connectionType = "MOBILE";
                        connectionTypeDetail = getConnectionTypeDetail(info.getSubtype());
                        break;
                    case 1:
                    case 6:
                        connectionType = "WIFI";
                        connectionTypeDetail = "WIFI";
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 8:
                    default:
                        connectionType = "UNKNOWN";
                        connectionTypeDetail = "UNKNOWN";
                        break;
                    case 7:
                        connectionType = "BLUETOOTH";
                        connectionTypeDetail = "BLUETOOTH";
                        break;
                    case 9:
                        connectionType = "ETHERNET";
                        connectionTypeDetail = "ETHERNET";
                        break;
                }
            }
            android2.addProperty("connection_type", connectionType);
            android2.addProperty("connection_type_detail", connectionTypeDetail);
            if (Build.VERSION.SDK_INT >= 24) {
                if (cm.isActiveNetworkMetered()) {
                    switch (cm.getRestrictBackgroundStatus()) {
                        case 1:
                            dataSaverStatus = "DISABLED";
                            break;
                        case 2:
                            dataSaverStatus = "WHITELISTED";
                            break;
                        case 3:
                            dataSaverStatus = "ENABLED";
                            break;
                        default:
                            dataSaverStatus = "UNKNOWN";
                            break;
                    }
                    android2.addProperty("data_saver_status", dataSaverStatus);
                    android2.addProperty("network_metered", (Number) 1);
                } else {
                    android2.addProperty("data_saver_status", "NOT_APPLICABLE");
                    android2.addProperty("network_metered", (Number) 0);
                }
            }
        }
        android2.addProperty(Constants.LOCALE_PROPERTY, Locale.getDefault().toString());
        android2.addProperty(SchemaSymbols.ATTVAL_LANGUAGE, Locale.getDefault().getLanguage());
        android2.addProperty("time_zone", TimeZone.getDefault().getID());
        if (this.context.get() != null) {
            AudioManager audio = (AudioManager) this.context.get().getSystemService("audio");
            if (audio != null) {
                int max = audio.getStreamMaxVolume(3);
                int current = audio.getStreamVolume(3);
                float vol = current / max;
                android2.addProperty("volume_level", Float.valueOf(vol));
                android2.addProperty("sound_enabled", Integer.valueOf(current > 0 ? 1 : 0));
            }
            File cacheDirectory = new File(this.cacheDir);
            boolean cacheDirExists = VungleFilesBridge.fileExists(cacheDirectory) && cacheDirectory.isDirectory();
            if (!cacheDirExists) {
                if (!VungleFilesBridge.fileExists(cacheDirectory)) {
                    cacheDirExists = VungleFilesBridge.fileMkdir(cacheDirectory);
                } else if (!cacheDirectory.isDirectory() && VungleFilesBridge.fileDelete(cacheDirectory)) {
                    cacheDirExists = VungleFilesBridge.fileMkdir(cacheDirectory);
                }
            }
            if (cacheDirExists) {
                StatFs stats = new StatFs(this.cacheDir);
                long bytesAvailable = -1;
                if (Build.VERSION.SDK_INT >= 26) {
                    StorageManager storageManager = (StorageManager) this.context.get().getSystemService(StorageManager.class);
                    if (storageManager != null) {
                        try {
                            bytesAvailable = storageManager.getCacheQuotaBytes(storageManager.getUuidForPath(cacheDirectory));
                        } catch (IOException e) {
                            Log.e(TAG, "Unable to check available bytes");
                        }
                    }
                } else {
                    bytesAvailable = Build.VERSION.SDK_INT >= 18 ? stats.getBlockSizeLong() * stats.getAvailableBlocksLong() : stats.getBlockSize() * stats.getAvailableBlocks();
                }
                android2.addProperty("storage_bytes_available", Long.valueOf(bytesAvailable));
            }
            if (MANUFACTURER_AMAZON.equals(Build.MANUFACTURER)) {
                isTV = this.context.get().getApplicationContext().getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
            } else if (Build.VERSION.SDK_INT >= 23) {
                UiModeManager uiModeManager = (UiModeManager) this.context.get().getSystemService("uimode");
                isTV = uiModeManager.getCurrentModeType() == 4;
            } else {
                isTV = this.context.get().getApplicationContext().getPackageManager().hasSystemFeature(DeviceProperties.FEATURE_TV_1) || !this.context.get().getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen");
            }
            android2.addProperty("is_tv", Boolean.valueOf(isTV));
            android2.addProperty("os_api_level", Integer.valueOf(Build.VERSION.SDK_INT));
            boolean canInstallNonMarket = false;
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (this.context.get().checkCallingOrSelfPermission("android.permission.REQUEST_INSTALL_PACKAGES") == 0) {
                        canInstallNonMarket = this.context.get().getApplicationContext().getPackageManager().canRequestPackageInstalls();
                    }
                } else {
                    canInstallNonMarket = Settings.Secure.getInt(this.context.get().getContentResolver(), "install_non_market_apps") == 1;
                }
            } catch (Settings.SettingNotFoundException e2) {
                Log.e(TAG, "isInstallNonMarketAppsEnabled Settings not found", e2);
            }
            android2.addProperty("is_sideload_enabled", Boolean.valueOf(canInstallNonMarket));
        } else {
            android2.addProperty("volume_level", (Number) 0);
            android2.addProperty("sound_enabled", (Number) 0);
        }
        boolean isSDPresent = Environment.getExternalStorageState().equals("mounted");
        android2.addProperty("sd_card_available", Integer.valueOf(isSDPresent ? 1 : 0));
        android2.addProperty("os_name", Build.FINGERPRINT);
        android2.addProperty("vduid", "");
        if (_instance.location != null) {
            android2.add(i.LOCATION, _instance.location);
        }
        this.deviceBody.getAsJsonObject("ext").getAsJsonObject(h.INTEGRATION_NAME).add(MANUFACTURER_AMAZON.equals(Build.MANUFACTURER) ? "amazon" : "android", android2);
        return this.deviceBody;
    }

    private String getConnectionTypeDetail(int type) {
        switch (type) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "EVDO_0";
            case 6:
                return "EVDO_A";
            case 7:
                return "1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "IDEN";
            case 12:
                return "EVDO_B";
            case 13:
                return "LTE";
            case 14:
                return "EHPRD";
            case 15:
                return "HSPAP";
            case 16:
                return "GSM";
            case 17:
                return "TD_SCDMA";
            case 18:
                return "IWLAN";
            default:
                return "UNKNOWN";
        }
    }

    private JsonObject getUserBody() {
        String status;
        String source;
        long timestamp;
        String messageVersion;
        if (this.userBody == null) {
            this.userBody = new JsonObject();
        }
        Cookie consentCookie = (Cookie) this.storage.load(Cookie.CONSENT_COOKIE, Cookie.class);
        if (consentCookie != null) {
            status = consentCookie.getString("consent_status");
            source = consentCookie.getString("consent_source");
            timestamp = consentCookie.getLong("timestamp").longValue();
            messageVersion = consentCookie.getString("consent_message_version");
        } else {
            status = "unknown";
            source = "no_interaction";
            timestamp = 0;
            messageVersion = "";
        }
        JsonObject gdpr = new JsonObject();
        gdpr.addProperty("consent_status", status);
        gdpr.addProperty("consent_source", source);
        gdpr.addProperty("consent_timestamp", Long.valueOf(timestamp));
        if (TextUtils.isEmpty(messageVersion)) {
            messageVersion = "";
        }
        gdpr.addProperty("consent_message_version", messageVersion);
        this.userBody.add("gdpr", gdpr);
        return this.userBody;
    }

    public static boolean getMoatEnabled() {
        return _instance.enableMoat && Build.VERSION.SDK_INT >= 16;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class AdvertisingIDTask extends AsyncTask<Void, Void, String> {
        public static String safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(AdvertisingIdClient.Info p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled(b.j)) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
            String id = p0.getId();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
            return id;
        }

        public static boolean safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(AdvertisingIdClient.Info p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
            if (!DexBridge.isSDKEnabled(b.j)) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
            boolean zIsLimitAdTrackingEnabled = p0.isLimitAdTrackingEnabled();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
            return zIsLimitAdTrackingEnabled;
        }

        public static AdvertisingIdClient.Info safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(Context p0) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
            if (!DexBridge.isSDKEnabled(b.j)) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(p0);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
            return advertisingIdInfo;
        }

        private AdvertisingIDTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public String doInBackground(Void... voids) {
            String advertId = null;
            try {
                if (VungleApiClient.MANUFACTURER_AMAZON.equals(Build.MANUFACTURER)) {
                    try {
                        ContentResolver cr = ((Context) VungleApiClient._instance.context.get()).getContentResolver();
                        VungleApiClient._instance.limitAdTracking = Settings.Secure.getInt(cr, "limit_ad_tracking") == 1;
                        advertId = Settings.Secure.getString(cr, "advertising_id");
                        VungleApiClient._instance.addAdvertIdInCookie(advertId);
                    } catch (Settings.SettingNotFoundException ex) {
                        Log.w(VungleApiClient.TAG, "Error getting Amazon advertising info", ex);
                    }
                } else {
                    try {
                        AdvertisingIdClient.Info idInfo = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb((Context) VungleApiClient._instance.context.get());
                        if (idInfo != null) {
                            advertId = safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(idInfo);
                            VungleApiClient._instance.limitAdTracking = safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(idInfo);
                            VungleApiClient._instance.deviceBody.addProperty("ifa", advertId);
                            VungleApiClient._instance.addAdvertIdInCookie(advertId);
                        }
                    } catch (NoClassDefFoundError ex2) {
                        Log.e(VungleApiClient.TAG, "Play services Not available: " + ex2.getLocalizedMessage());
                        advertId = Settings.Secure.getString(((Context) VungleApiClient._instance.context.get()).getContentResolver(), "advertising_id");
                        VungleApiClient._instance.addAdvertIdInCookie(advertId);
                    }
                }
            } catch (Exception e) {
                Log.e(VungleApiClient.TAG, "Cannot load Advertising ID");
            }
            return advertId;
        }
    }

    private String getAdvertIdFromCookie() {
        Cookie cookie = (Cookie) this.storage.load(Cookie.GOOGLE_AD_ID_COOKIE, Cookie.class);
        if (cookie == null) {
            return null;
        }
        return cookie.getString("advertId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAdvertIdInCookie(String advertId) {
        Cookie advertIdCookie = new Cookie(Cookie.GOOGLE_AD_ID_COOKIE);
        advertIdCookie.putValue("advertId", advertId);
        this.storage.save(advertIdCookie);
    }

    public static long getRetryAfterHeaderValue(Response<JsonObject> response) {
        String header = safedk_Headers_get_617aea4a523b218a22b87f9f898851c6(safedk_Response_headers_84e0edbfbd6c1422632ad9f3c61bfe25(response), "Retry-After");
        try {
            return Long.parseLong(header) * 1000;
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class WrapperFramework {
        private static final /* synthetic */ WrapperFramework[] $VALUES = null;
        public static final WrapperFramework admob = null;
        public static final WrapperFramework adtoapp = null;
        public static final WrapperFramework aerserv = null;
        public static final WrapperFramework air = null;
        public static final WrapperFramework appodeal = null;
        public static final WrapperFramework cocos2dx = null;
        public static final WrapperFramework corona = null;
        public static final WrapperFramework dfp = null;
        public static final WrapperFramework fyber = null;
        public static final WrapperFramework heyzap = null;
        public static final WrapperFramework ironsource = null;
        public static final WrapperFramework marmalade = null;
        public static final WrapperFramework mopub = null;
        public static final WrapperFramework none = null;
        public static final WrapperFramework tapdaq = null;
        public static final WrapperFramework unity = null;
        public static final WrapperFramework upsight = null;

        static {
            Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/network/VungleApiClient$WrapperFramework;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/network/VungleApiClient$WrapperFramework;-><clinit>()V");
            safedk_VungleApiClient$WrapperFramework_clinit_79975be53158ee6b5919e644c398d09e();
            startTimeStats.stopMeasure("Lcom/vungle/warren/network/VungleApiClient$WrapperFramework;-><clinit>()V");
        }

        private WrapperFramework(String str, int i) {
            super(str, i);
        }

        public static WrapperFramework valueOf(String name) {
            return (WrapperFramework) Enum.valueOf(WrapperFramework.class, name);
        }

        public static WrapperFramework[] values() {
            return (WrapperFramework[]) $VALUES.clone();
        }

        static void safedk_VungleApiClient$WrapperFramework_clinit_79975be53158ee6b5919e644c398d09e() {
            admob = new WrapperFramework(AppLovinMediationProvider.ADMOB, 0);
            air = new WrapperFramework("air", 1);
            cocos2dx = new WrapperFramework("cocos2dx", 2);
            corona = new WrapperFramework("corona", 3);
            dfp = new WrapperFramework("dfp", 4);
            heyzap = new WrapperFramework(AppLovinMediationProvider.HEYZAP, 5);
            marmalade = new WrapperFramework("marmalade", 6);
            mopub = new WrapperFramework("mopub", 7);
            unity = new WrapperFramework(TapjoyConstants.TJC_PLUGIN_UNITY, 8);
            fyber = new WrapperFramework(AppLovinMediationProvider.FYBER, 9);
            ironsource = new WrapperFramework(AppLovinMediationProvider.IRONSOURCE, 10);
            upsight = new WrapperFramework("upsight", 11);
            appodeal = new WrapperFramework(AppLovinMediationProvider.APPODEAL, 12);
            aerserv = new WrapperFramework(AppLovinMediationProvider.AERSERV, 13);
            adtoapp = new WrapperFramework("adtoapp", 14);
            tapdaq = new WrapperFramework(AppLovinMediationProvider.TAPDAQ, 15);
            none = new WrapperFramework("none", 16);
            $VALUES = new WrapperFramework[]{admob, air, cocos2dx, corona, dfp, heyzap, marmalade, mopub, unity, fyber, ironsource, upsight, appodeal, aerserv, adtoapp, tapdaq, none};
        }
    }
}
