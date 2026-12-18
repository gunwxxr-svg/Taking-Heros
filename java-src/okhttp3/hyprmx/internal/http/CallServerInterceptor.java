package okhttp3.hyprmx.internal.http;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.hyprmx.Interceptor;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.connection.RealConnection;
import okhttp3.hyprmx.internal.connection.StreamAllocation;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.ForwardingSink;
import okio.hyprmx.Okio;
import okio.hyprmx.Sink;

/* JADX INFO: loaded from: classes5.dex */
public final class CallServerInterceptor implements Interceptor {
    private final boolean a;

    public static void safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(BufferedSink p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->close()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->close()V");
        }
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

    public CallServerInterceptor(boolean forWebSocket) {
        this.a = forWebSocket;
    }

    @Override // okhttp3.hyprmx.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Response.Builder responseHeaders;
        Response responseBuild;
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        HttpCodec httpCodecHttpStream = realInterceptorChain.httpStream();
        StreamAllocation streamAllocation = realInterceptorChain.streamAllocation();
        RealConnection realConnection = (RealConnection) realInterceptorChain.connection();
        Request request = realInterceptorChain.request();
        long jCurrentTimeMillis = System.currentTimeMillis();
        realInterceptorChain.eventListener().requestHeadersStart(realInterceptorChain.call());
        httpCodecHttpStream.writeRequestHeaders(request);
        realInterceptorChain.eventListener().requestHeadersEnd(realInterceptorChain.call(), request);
        Response.Builder responseHeaders2 = null;
        if (!HttpMethod.permitsRequestBody(request.method()) || request.body() == null) {
            responseHeaders = null;
        } else {
            if ("100-continue".equalsIgnoreCase(request.header("Expect"))) {
                httpCodecHttpStream.flushRequest();
                realInterceptorChain.eventListener().responseHeadersStart(realInterceptorChain.call());
                responseHeaders2 = httpCodecHttpStream.readResponseHeaders(true);
            }
            if (responseHeaders2 == null) {
                realInterceptorChain.eventListener().requestBodyStart(realInterceptorChain.call());
                a aVar = new a(httpCodecHttpStream.createRequestBody(request, request.body().contentLength()));
                BufferedSink bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e = safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(aVar);
                request.body().writeTo(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e);
                safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e);
                realInterceptorChain.eventListener().requestBodyEnd(realInterceptorChain.call(), aVar.a);
                responseHeaders = responseHeaders2;
            } else {
                if (!realConnection.isMultiplexed()) {
                    streamAllocation.noNewStreams();
                }
                responseHeaders = responseHeaders2;
            }
        }
        httpCodecHttpStream.finishRequest();
        if (responseHeaders == null) {
            realInterceptorChain.eventListener().responseHeadersStart(realInterceptorChain.call());
            responseHeaders = httpCodecHttpStream.readResponseHeaders(false);
        }
        Response responseBuild2 = responseHeaders.request(request).handshake(streamAllocation.connection().handshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
        realInterceptorChain.eventListener().responseHeadersEnd(realInterceptorChain.call(), responseBuild2);
        int iCode = responseBuild2.code();
        if (this.a && iCode == 101) {
            responseBuild = responseBuild2.newBuilder().body(Util.EMPTY_RESPONSE).build();
        } else {
            responseBuild = responseBuild2.newBuilder().body(httpCodecHttpStream.openResponseBody(responseBuild2)).build();
        }
        if ("close".equalsIgnoreCase(responseBuild.request().header("Connection")) || "close".equalsIgnoreCase(responseBuild.header("Connection"))) {
            streamAllocation.noNewStreams();
        }
        if ((iCode == 204 || iCode == 205) && responseBuild.body().contentLength() > 0) {
            throw new ProtocolException("HTTP " + iCode + " had non-zero Content-Length: " + responseBuild.body().contentLength());
        }
        return responseBuild;
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class a extends ForwardingSink {
        long a;

        public static void safedk_ForwardingSink_write_c2e7e3f3996933d3a2b41e07c90223af(ForwardingSink p0, Buffer p1, long p2) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingSink;->write(Lokio/hyprmx/Buffer;J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingSink;->write(Lokio/hyprmx/Buffer;J)V");
                super.write(p1, p2);
                startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingSink;->write(Lokio/hyprmx/Buffer;J)V");
            }
        }

        a(Sink sink) {
            super(sink);
        }

        @Override // okio.hyprmx.ForwardingSink, okio.hyprmx.Sink
        public final void write(Buffer source, long byteCount) throws IOException {
            safedk_ForwardingSink_write_c2e7e3f3996933d3a2b41e07c90223af(this, source, byteCount);
            this.a += byteCount;
        }
    }
}
