package okhttp3.hyprmx.internal.http;

import com.outfit7.funnetworks.util.RESTClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.util.List;
import okhttp3.hyprmx.Cookie;
import okhttp3.hyprmx.CookieJar;
import okhttp3.hyprmx.Interceptor;
import okhttp3.hyprmx.MediaType;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.RequestBody;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.Version;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.GzipSource;
import okio.hyprmx.Okio;
import okio.hyprmx.Source;

/* JADX INFO: loaded from: classes3.dex */
public final class BridgeInterceptor implements Interceptor {
    private final CookieJar a;

    public static GzipSource safedk_GzipSource_init_0772496558a77031fdce21fb2e4ad530(Source p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/GzipSource;-><init>(Lokio/hyprmx/Source;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/GzipSource;-><init>(Lokio/hyprmx/Source;)V");
        GzipSource gzipSource = new GzipSource(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/GzipSource;-><init>(Lokio/hyprmx/Source;)V");
        return gzipSource;
    }

    public static BufferedSource safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(Source p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
        BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
        return bufferedSourceBuffer;
    }

    public BridgeInterceptor(CookieJar cookieJar) {
        this.a = cookieJar;
    }

    @Override // okhttp3.hyprmx.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        boolean z;
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        RequestBody requestBodyBody = request.body();
        if (requestBodyBody != null) {
            MediaType mediaTypeContentType = requestBodyBody.contentType();
            if (mediaTypeContentType != null) {
                builderNewBuilder.header("Content-Type", mediaTypeContentType.toString());
            }
            long jContentLength = requestBodyBody.contentLength();
            if (jContentLength != -1) {
                builderNewBuilder.header("Content-Length", Long.toString(jContentLength));
                builderNewBuilder.removeHeader("Transfer-Encoding");
            } else {
                builderNewBuilder.header("Transfer-Encoding", "chunked");
                builderNewBuilder.removeHeader("Content-Length");
            }
        }
        if (request.header("Host") == null) {
            builderNewBuilder.header("Host", Util.hostHeader(request.url(), false));
        }
        if (request.header("Connection") == null) {
            builderNewBuilder.header("Connection", "Keep-Alive");
        }
        if (request.header("Accept-Encoding") == null && request.header("Range") == null) {
            builderNewBuilder.header("Accept-Encoding", RESTClient.GZIP);
            z = true;
        } else {
            z = false;
        }
        List<Cookie> listLoadForRequest = this.a.loadForRequest(request.url());
        if (!listLoadForRequest.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = listLoadForRequest.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append("; ");
                }
                Cookie cookie = listLoadForRequest.get(i);
                sb.append(cookie.name()).append('=').append(cookie.value());
            }
            builderNewBuilder.header("Cookie", sb.toString());
        }
        if (request.header(Values.USER_AGENT) == null) {
            builderNewBuilder.header(Values.USER_AGENT, Version.userAgent());
        }
        Response responseProceed = chain.proceed(builderNewBuilder.build());
        HttpHeaders.receiveHeaders(this.a, request.url(), responseProceed.headers());
        Response.Builder builderRequest = responseProceed.newBuilder().request(request);
        if (z && RESTClient.GZIP.equalsIgnoreCase(responseProceed.header("Content-Encoding")) && HttpHeaders.hasBody(responseProceed)) {
            GzipSource gzipSourceSafedk_GzipSource_init_0772496558a77031fdce21fb2e4ad530 = safedk_GzipSource_init_0772496558a77031fdce21fb2e4ad530(responseProceed.body().source());
            builderRequest.headers(responseProceed.headers().newBuilder().removeAll("Content-Encoding").removeAll("Content-Length").build());
            builderRequest.body(new RealResponseBody(responseProceed.header("Content-Type"), -1L, safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(gzipSourceSafedk_GzipSource_init_0772496558a77031fdce21fb2e4ad530)));
        }
        return builderRequest.build();
    }
}
