package okhttp3.internal.cache;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
public final class CacheInterceptor implements Interceptor {
    final InternalCache cache;

    public static BufferedSink safedk_Okio_buffer_13738f62e70692ca47aa5372158a32ea(Sink p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;");
        BufferedSink bufferedSinkBuffer = Okio.buffer(p0);
        startTimeStats.stopMeasure("Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;");
        return bufferedSinkBuffer;
    }

    public static BufferedSource safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(Source p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
        BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
        startTimeStats.stopMeasure("Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
        return bufferedSourceBuffer;
    }

    public CacheInterceptor(InternalCache cache) {
        this.cache = cache;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Response cacheCandidate;
        if (this.cache != null) {
            cacheCandidate = this.cache.get(chain.request());
        } else {
            cacheCandidate = null;
        }
        long now = System.currentTimeMillis();
        CacheStrategy strategy = new CacheStrategy.Factory(now, chain.request(), cacheCandidate).get();
        Request networkRequest = strategy.networkRequest;
        Response cacheResponse = strategy.cacheResponse;
        if (this.cache != null) {
            this.cache.trackResponse(strategy);
        }
        if (cacheCandidate != null && cacheResponse == null) {
            Util.closeQuietly(cacheCandidate.body());
        }
        if (networkRequest == null && cacheResponse == null) {
            return new Response.Builder().request(chain.request()).protocol(Protocol.HTTP_1_1).code(504).message("Unsatisfiable Request (only-if-cached)").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1L).receivedResponseAtMillis(System.currentTimeMillis()).build();
        }
        if (networkRequest == null) {
            return cacheResponse.newBuilder().cacheResponse(stripBody(cacheResponse)).build();
        }
        try {
            Response networkResponse = chain.proceed(networkRequest);
            if (networkResponse == null && cacheCandidate != null) {
                Util.closeQuietly(cacheCandidate.body());
            }
            if (cacheResponse != null) {
                if (networkResponse.code() == 304) {
                    Response response = cacheResponse.newBuilder().headers(combine(cacheResponse.headers(), networkResponse.headers())).sentRequestAtMillis(networkResponse.sentRequestAtMillis()).receivedResponseAtMillis(networkResponse.receivedResponseAtMillis()).cacheResponse(stripBody(cacheResponse)).networkResponse(stripBody(networkResponse)).build();
                    networkResponse.body().close();
                    this.cache.trackConditionalCacheHit();
                    this.cache.update(cacheResponse, response);
                    return response;
                }
                Util.closeQuietly(cacheResponse.body());
            }
            Response response2 = networkResponse.newBuilder().cacheResponse(stripBody(cacheResponse)).networkResponse(stripBody(networkResponse)).build();
            if (this.cache != null) {
                if (HttpHeaders.hasBody(response2) && CacheStrategy.isCacheable(response2, networkRequest)) {
                    CacheRequest cacheRequest = this.cache.put(response2);
                    return cacheWritingResponse(cacheRequest, response2);
                }
                if (HttpMethod.invalidatesCache(networkRequest.method())) {
                    try {
                        this.cache.remove(networkRequest);
                        return response2;
                    } catch (IOException e) {
                        return response2;
                    }
                }
                return response2;
            }
            return response2;
        } catch (Throwable th) {
            if (0 == 0 && cacheCandidate != null) {
                Util.closeQuietly(cacheCandidate.body());
            }
            throw th;
        }
    }

    private static Response stripBody(Response response) {
        if (response == null || response.body() == null) {
            return response;
        }
        return response.newBuilder().body(null).build();
    }

    private Response cacheWritingResponse(final CacheRequest cacheRequest, Response response) throws IOException {
        Sink cacheBodyUnbuffered;
        if (cacheRequest != null && (cacheBodyUnbuffered = cacheRequest.body()) != null) {
            final BufferedSource source = OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(response.body());
            final BufferedSink cacheBody = safedk_Okio_buffer_13738f62e70692ca47aa5372158a32ea(cacheBodyUnbuffered);
            Source cacheWritingSource = new Source() { // from class: okhttp3.internal.cache.CacheInterceptor.1
                boolean cacheRequestClosed;

                public static Buffer safedk_Buffer_copyTo_53c4aa796e22e1093b8a092f36e7316c(Buffer p0, Buffer p1, long p2, long p3) {
                    Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->copyTo(Lokio/Buffer;JJ)Lokio/Buffer;");
                    if (!DexBridge.isSDKEnabled("okio")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okio", "Lokio/Buffer;->copyTo(Lokio/Buffer;JJ)Lokio/Buffer;");
                    Buffer bufferCopyTo = p0.copyTo(p1, p2, p3);
                    startTimeStats.stopMeasure("Lokio/Buffer;->copyTo(Lokio/Buffer;JJ)Lokio/Buffer;");
                    return bufferCopyTo;
                }

                public static long safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Buffer p0) {
                    Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->size()J");
                    if (!DexBridge.isSDKEnabled("okio")) {
                        return 0L;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okio", "Lokio/Buffer;->size()J");
                    long size = p0.size();
                    startTimeStats.stopMeasure("Lokio/Buffer;->size()J");
                    return size;
                }

                public static Buffer safedk_BufferedSink_buffer_57624714f89e885af1276ea397632a5f(BufferedSink p0) {
                    Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->buffer()Lokio/Buffer;");
                    if (!DexBridge.isSDKEnabled("okio")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->buffer()Lokio/Buffer;");
                    Buffer buffer = p0.buffer();
                    startTimeStats.stopMeasure("Lokio/BufferedSink;->buffer()Lokio/Buffer;");
                    return buffer;
                }

                public static void safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(BufferedSink p0) {
                    Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->close()V");
                    if (DexBridge.isSDKEnabled("okio")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->close()V");
                        p0.close();
                        startTimeStats.stopMeasure("Lokio/BufferedSink;->close()V");
                    }
                }

                public static BufferedSink safedk_BufferedSink_emitCompleteSegments_cc02eda1ed941b19d1930c09394ca4f8(BufferedSink p0) throws IOException {
                    Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->emitCompleteSegments()Lokio/BufferedSink;");
                    if (!DexBridge.isSDKEnabled("okio")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->emitCompleteSegments()Lokio/BufferedSink;");
                    BufferedSink bufferedSinkEmitCompleteSegments = p0.emitCompleteSegments();
                    startTimeStats.stopMeasure("Lokio/BufferedSink;->emitCompleteSegments()Lokio/BufferedSink;");
                    return bufferedSinkEmitCompleteSegments;
                }

                public static void safedk_BufferedSource_close_2af71e1c935a5260ea889570f9938b31(BufferedSource p0) {
                    Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->close()V");
                    if (DexBridge.isSDKEnabled("okio")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->close()V");
                        p0.close();
                        startTimeStats.stopMeasure("Lokio/BufferedSource;->close()V");
                    }
                }

                public static long safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(BufferedSource p0, Buffer p1, long p2) {
                    Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
                    if (!DexBridge.isSDKEnabled("okio")) {
                        return 0L;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
                    long j = p0.read(p1, p2);
                    startTimeStats.stopMeasure("Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
                    return j;
                }

                public static Timeout safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(BufferedSource p0) {
                    Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->timeout()Lokio/Timeout;");
                    if (!DexBridge.isSDKEnabled("okio")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->timeout()Lokio/Timeout;");
                    Timeout timeout = p0.timeout();
                    startTimeStats.stopMeasure("Lokio/BufferedSource;->timeout()Lokio/Timeout;");
                    return timeout;
                }

                @Override // okio.Source
                public long read(Buffer sink, long byteCount) throws IOException {
                    try {
                        long bytesRead = safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(source, sink, byteCount);
                        if (bytesRead == -1) {
                            if (!this.cacheRequestClosed) {
                                this.cacheRequestClosed = true;
                                safedk_BufferedSink_close_a917bdb642aa3633fcca2de6139b9a00(cacheBody);
                            }
                            return -1L;
                        }
                        safedk_Buffer_copyTo_53c4aa796e22e1093b8a092f36e7316c(sink, safedk_BufferedSink_buffer_57624714f89e885af1276ea397632a5f(cacheBody), safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(sink) - bytesRead, bytesRead);
                        safedk_BufferedSink_emitCompleteSegments_cc02eda1ed941b19d1930c09394ca4f8(cacheBody);
                        return bytesRead;
                    } catch (IOException e) {
                        if (!this.cacheRequestClosed) {
                            this.cacheRequestClosed = true;
                            cacheRequest.abort();
                        }
                        throw e;
                    }
                }

                @Override // okio.Source
                public Timeout timeout() {
                    return safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(source);
                }

                @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    if (!this.cacheRequestClosed && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                        this.cacheRequestClosed = true;
                        cacheRequest.abort();
                    }
                    safedk_BufferedSource_close_2af71e1c935a5260ea889570f9938b31(source);
                }
            };
            return response.newBuilder().body(new RealResponseBody(response.headers(), safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(cacheWritingSource))).build();
        }
        return response;
    }

    private static Headers combine(Headers cachedHeaders, Headers networkHeaders) {
        Headers.Builder result = new Headers.Builder();
        int size = cachedHeaders.size();
        for (int i = 0; i < size; i++) {
            String fieldName = cachedHeaders.name(i);
            String value = cachedHeaders.value(i);
            if ((!"Warning".equalsIgnoreCase(fieldName) || !value.startsWith("1")) && (!isEndToEnd(fieldName) || networkHeaders.get(fieldName) == null)) {
                Internal.instance.addLenient(result, fieldName, value);
            }
        }
        int size2 = networkHeaders.size();
        for (int i2 = 0; i2 < size2; i2++) {
            String fieldName2 = networkHeaders.name(i2);
            if (!"Content-Length".equalsIgnoreCase(fieldName2) && isEndToEnd(fieldName2)) {
                Internal.instance.addLenient(result, fieldName2, networkHeaders.value(i2));
            }
        }
        return result.build();
    }

    static boolean isEndToEnd(String fieldName) {
        return ("Connection".equalsIgnoreCase(fieldName) || "Keep-Alive".equalsIgnoreCase(fieldName) || "Proxy-Authenticate".equalsIgnoreCase(fieldName) || "Proxy-Authorization".equalsIgnoreCase(fieldName) || "TE".equalsIgnoreCase(fieldName) || "Trailers".equalsIgnoreCase(fieldName) || "Transfer-Encoding".equalsIgnoreCase(fieldName) || "Upgrade".equalsIgnoreCase(fieldName)) ? false : true;
    }
}
