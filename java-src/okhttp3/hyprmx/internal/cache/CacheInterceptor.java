package okhttp3.hyprmx.internal.cache;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.hyprmx.Headers;
import okhttp3.hyprmx.Interceptor;
import okhttp3.hyprmx.Protocol;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.internal.Internal;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.http.HttpHeaders;
import okhttp3.hyprmx.internal.http.HttpMethod;
import okhttp3.hyprmx.internal.http.RealResponseBody;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.Okio;
import okio.hyprmx.Sink;
import okio.hyprmx.Source;
import okio.hyprmx.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class CacheInterceptor implements Interceptor {
    final InternalCache a;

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

    public static BufferedSink safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(Sink p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Sink;)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Sink;)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkBuffer = Okio.buffer(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Sink;)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkBuffer;
    }

    public CacheInterceptor(InternalCache cache) {
        this.a = cache;
    }

    @Override // okhttp3.hyprmx.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Response response;
        Sink sinkBody;
        if (this.a != null) {
            response = this.a.get(chain.request());
        } else {
            response = null;
        }
        CacheStrategy cacheStrategy = new CacheStrategy.Factory(System.currentTimeMillis(), chain.request(), response).get();
        Request request = cacheStrategy.networkRequest;
        Response response2 = cacheStrategy.cacheResponse;
        if (this.a != null) {
            this.a.trackResponse(cacheStrategy);
        }
        if (response != null && response2 == null) {
            Util.closeQuietly(response.body());
        }
        if (request == null && response2 == null) {
            return new Response.Builder().request(chain.request()).protocol(Protocol.HTTP_1_1).code(504).message("Unsatisfiable Request (only-if-cached)").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1L).receivedResponseAtMillis(System.currentTimeMillis()).build();
        }
        if (request == null) {
            return response2.newBuilder().cacheResponse(a(response2)).build();
        }
        try {
            Response responseProceed = chain.proceed(request);
            if (responseProceed == null && response != null) {
                Util.closeQuietly(response.body());
            }
            if (response2 != null) {
                if (responseProceed.code() == 304) {
                    Response.Builder builderNewBuilder = response2.newBuilder();
                    Headers headers = response2.headers();
                    Headers headers2 = responseProceed.headers();
                    Headers.Builder builder = new Headers.Builder();
                    int size = headers.size();
                    for (int i = 0; i < size; i++) {
                        String strName = headers.name(i);
                        String strValue = headers.value(i);
                        if ((!"Warning".equalsIgnoreCase(strName) || !strValue.startsWith("1")) && (!a(strName) || headers2.get(strName) == null)) {
                            Internal.instance.addLenient(builder, strName, strValue);
                        }
                    }
                    int size2 = headers2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        String strName2 = headers2.name(i2);
                        if (!"Content-Length".equalsIgnoreCase(strName2) && a(strName2)) {
                            Internal.instance.addLenient(builder, strName2, headers2.value(i2));
                        }
                    }
                    Response responseBuild = builderNewBuilder.headers(builder.build()).sentRequestAtMillis(responseProceed.sentRequestAtMillis()).receivedResponseAtMillis(responseProceed.receivedResponseAtMillis()).cacheResponse(a(response2)).networkResponse(a(responseProceed)).build();
                    responseProceed.body().close();
                    this.a.trackConditionalCacheHit();
                    this.a.update(response2, responseBuild);
                    return responseBuild;
                }
                Util.closeQuietly(response2.body());
            }
            Response responseBuild2 = responseProceed.newBuilder().cacheResponse(a(response2)).networkResponse(a(responseProceed)).build();
            if (this.a != null) {
                if (HttpHeaders.hasBody(responseBuild2) && CacheStrategy.isCacheable(responseBuild2, request)) {
                    final CacheRequest cacheRequestPut = this.a.put(responseBuild2);
                    if (cacheRequestPut == null || (sinkBody = cacheRequestPut.body()) == null) {
                        return responseBuild2;
                    }
                    final BufferedSource bufferedSourceSource = responseBuild2.body().source();
                    final BufferedSink bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e = safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(sinkBody);
                    return responseBuild2.newBuilder().body(new RealResponseBody(responseBuild2.header("Content-Type"), responseBuild2.body().contentLength(), safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(new Source() { // from class: okhttp3.hyprmx.internal.cache.CacheInterceptor.1
                        boolean a;

                        public static Buffer safedk_Buffer_copyTo_bfb57771452b7485e4a635a451e18715(Buffer p0, Buffer p1, long p2, long p3) {
                            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->copyTo(Lokio/hyprmx/Buffer;JJ)Lokio/hyprmx/Buffer;");
                            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                                return null;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->copyTo(Lokio/hyprmx/Buffer;JJ)Lokio/hyprmx/Buffer;");
                            Buffer bufferCopyTo = p0.copyTo(p1, p2, p3);
                            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->copyTo(Lokio/hyprmx/Buffer;JJ)Lokio/hyprmx/Buffer;");
                            return bufferCopyTo;
                        }

                        public static long safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(Buffer p0) {
                            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->size()J");
                            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                                return 0L;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->size()J");
                            long size3 = p0.size();
                            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->size()J");
                            return size3;
                        }

                        public static Buffer safedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e(BufferedSink p0) {
                            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->buffer()Lokio/hyprmx/Buffer;");
                            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                                return null;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->buffer()Lokio/hyprmx/Buffer;");
                            Buffer buffer = p0.buffer();
                            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->buffer()Lokio/hyprmx/Buffer;");
                            return buffer;
                        }

                        public static void safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(BufferedSink p0) {
                            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->close()V");
                            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->close()V");
                                p0.close();
                                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->close()V");
                            }
                        }

                        public static BufferedSink safedk_BufferedSink_emitCompleteSegments_f671f3c6f1185c93fd14f0afdd160b2c(BufferedSink p0) throws IOException {
                            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->emitCompleteSegments()Lokio/hyprmx/BufferedSink;");
                            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                                return null;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->emitCompleteSegments()Lokio/hyprmx/BufferedSink;");
                            BufferedSink bufferedSinkEmitCompleteSegments = p0.emitCompleteSegments();
                            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->emitCompleteSegments()Lokio/hyprmx/BufferedSink;");
                            return bufferedSinkEmitCompleteSegments;
                        }

                        public static void safedk_BufferedSource_close_b9480e4d38fb1221a73cd0ad0a7b4c12(BufferedSource p0) {
                            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->close()V");
                            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->close()V");
                                p0.close();
                                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->close()V");
                            }
                        }

                        public static long safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(BufferedSource p0, Buffer p1, long p2) {
                            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
                            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                                return 0L;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
                            long j = p0.read(p1, p2);
                            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
                            return j;
                        }

                        public static Timeout safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(BufferedSource p0) {
                            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->timeout()Lokio/hyprmx/Timeout;");
                            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                                return null;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->timeout()Lokio/hyprmx/Timeout;");
                            Timeout timeout = p0.timeout();
                            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->timeout()Lokio/hyprmx/Timeout;");
                            return timeout;
                        }

                        @Override // okio.hyprmx.Source
                        public final long read(Buffer sink, long byteCount) throws IOException {
                            try {
                                long jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 = safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(bufferedSourceSource, sink, byteCount);
                                if (jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 == -1) {
                                    if (!this.a) {
                                        this.a = true;
                                        safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e);
                                    }
                                    return -1L;
                                }
                                safedk_Buffer_copyTo_bfb57771452b7485e4a635a451e18715(sink, safedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e), safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(sink) - jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21, jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21);
                                safedk_BufferedSink_emitCompleteSegments_f671f3c6f1185c93fd14f0afdd160b2c(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e);
                                return jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21;
                            } catch (IOException e) {
                                if (!this.a) {
                                    this.a = true;
                                    cacheRequestPut.abort();
                                }
                                throw e;
                            }
                        }

                        @Override // okio.hyprmx.Source
                        public final Timeout timeout() {
                            return safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(bufferedSourceSource);
                        }

                        @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
                        public final void close() throws IOException {
                            if (!this.a && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                                this.a = true;
                                cacheRequestPut.abort();
                            }
                            safedk_BufferedSource_close_b9480e4d38fb1221a73cd0ad0a7b4c12(bufferedSourceSource);
                        }
                    }))).build();
                }
                if (HttpMethod.invalidatesCache(request.method())) {
                    try {
                        this.a.remove(request);
                        return responseBuild2;
                    } catch (IOException e) {
                        return responseBuild2;
                    }
                }
                return responseBuild2;
            }
            return responseBuild2;
        } catch (Throwable th) {
            if (response != null) {
                Util.closeQuietly(response.body());
            }
            throw th;
        }
    }

    private static Response a(Response response) {
        return (response == null || response.body() == null) ? response : response.newBuilder().body(null).build();
    }

    private static boolean a(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
