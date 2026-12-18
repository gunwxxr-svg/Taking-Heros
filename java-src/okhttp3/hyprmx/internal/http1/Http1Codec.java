package okhttp3.hyprmx.internal.http1;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import mf.org.apache.xml.serialize.LineSeparator;
import okhttp3.hyprmx.Headers;
import okhttp3.hyprmx.HttpUrl;
import okhttp3.hyprmx.OkHttpClient;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.ResponseBody;
import okhttp3.hyprmx.internal.Internal;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.connection.RealConnection;
import okhttp3.hyprmx.internal.connection.StreamAllocation;
import okhttp3.hyprmx.internal.http.HttpCodec;
import okhttp3.hyprmx.internal.http.HttpHeaders;
import okhttp3.hyprmx.internal.http.RealResponseBody;
import okhttp3.hyprmx.internal.http.RequestLine;
import okhttp3.hyprmx.internal.http.StatusLine;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.ForwardingTimeout;
import okio.hyprmx.Okio;
import okio.hyprmx.Sink;
import okio.hyprmx.Source;
import okio.hyprmx.Timeout;

/* JADX INFO: loaded from: classes4.dex */
public final class Http1Codec implements HttpCodec {
    final OkHttpClient a;
    final StreamAllocation b;
    final BufferedSource c;
    final BufferedSink d;
    int e = 0;

    public static void safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(BufferedSink p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->flush()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->flush()V");
            p0.flush();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->flush()V");
        }
    }

    public static BufferedSink safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(BufferedSink p0, String p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWriteUtf8 = p0.writeUtf8(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWriteUtf8;
    }

    public static String safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(BufferedSource p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        String utf8LineStrict = p0.readUtf8LineStrict();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        return utf8LineStrict;
    }

    public static Timeout safedk_ForwardingTimeout_delegate_cccd5735de6fd214bcffbcd04dd149b2(ForwardingTimeout p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingTimeout;->delegate()Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingTimeout;->delegate()Lokio/hyprmx/Timeout;");
        Timeout timeoutDelegate = p0.delegate();
        startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingTimeout;->delegate()Lokio/hyprmx/Timeout;");
        return timeoutDelegate;
    }

    public static ForwardingTimeout safedk_ForwardingTimeout_setDelegate_58af4e318cb0945a20a46910e6a5bfe1(ForwardingTimeout p0, Timeout p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingTimeout;->setDelegate(Lokio/hyprmx/Timeout;)Lokio/hyprmx/ForwardingTimeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (ForwardingTimeout) DexBridge.generateEmptyObject("Lokio/hyprmx/ForwardingTimeout;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingTimeout;->setDelegate(Lokio/hyprmx/Timeout;)Lokio/hyprmx/ForwardingTimeout;");
        ForwardingTimeout delegate = p0.setDelegate(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingTimeout;->setDelegate(Lokio/hyprmx/Timeout;)Lokio/hyprmx/ForwardingTimeout;");
        return delegate;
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

    public static Timeout safedk_Timeout_clearDeadline_559f766478e6496643f7638668eee21a(Timeout p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->clearDeadline()Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->clearDeadline()Lokio/hyprmx/Timeout;");
        Timeout timeoutClearDeadline = p0.clearDeadline();
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->clearDeadline()Lokio/hyprmx/Timeout;");
        return timeoutClearDeadline;
    }

    public static Timeout safedk_Timeout_clearTimeout_edb5e90688212ed535ae1a62ce89fb5d(Timeout p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->clearTimeout()Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->clearTimeout()Lokio/hyprmx/Timeout;");
        Timeout timeoutClearTimeout = p0.clearTimeout();
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->clearTimeout()Lokio/hyprmx/Timeout;");
        return timeoutClearTimeout;
    }

    public static Timeout safedk_getSField_Timeout_NONE_742d12dbb50925581d76d5e2deeab2b5() {
        Logger.d("HyprMX|SafeDK: SField> Lokio/hyprmx/Timeout;->NONE:Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->NONE:Lokio/hyprmx/Timeout;");
        Timeout timeout = Timeout.NONE;
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->NONE:Lokio/hyprmx/Timeout;");
        return timeout;
    }

    public Http1Codec(OkHttpClient client, StreamAllocation streamAllocation, BufferedSource source, BufferedSink sink) {
        this.a = client;
        this.b = streamAllocation;
        this.c = source;
        this.d = sink;
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final Sink createRequestBody(Request request, long contentLength) {
        if ("chunked".equalsIgnoreCase(request.header("Transfer-Encoding"))) {
            return newChunkedSink();
        }
        if (contentLength != -1) {
            return newFixedLengthSink(contentLength);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final void cancel() {
        RealConnection realConnectionConnection = this.b.connection();
        if (realConnectionConnection != null) {
            realConnectionConnection.cancel();
        }
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final void writeRequestHeaders(Request request) throws IOException {
        writeRequest(request.headers(), RequestLine.get(request, this.b.connection().route().proxy().type()));
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final ResponseBody openResponseBody(Response response) throws IOException {
        this.b.eventListener.responseBodyStart(this.b.call);
        String strHeader = response.header("Content-Type");
        if (!HttpHeaders.hasBody(response)) {
            return new RealResponseBody(strHeader, 0L, safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(newFixedLengthSource(0L)));
        }
        if ("chunked".equalsIgnoreCase(response.header("Transfer-Encoding"))) {
            return new RealResponseBody(strHeader, -1L, safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(newChunkedSource(response.request().url())));
        }
        long jContentLength = HttpHeaders.contentLength(response);
        if (jContentLength != -1) {
            return new RealResponseBody(strHeader, jContentLength, safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(newFixedLengthSource(jContentLength)));
        }
        return new RealResponseBody(strHeader, -1L, safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(newUnknownLengthSource()));
    }

    public final boolean isClosed() {
        return this.e == 6;
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final void flushRequest() throws IOException {
        safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final void finishRequest() throws IOException {
        safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(this.d);
    }

    public final void writeRequest(Headers headers, String requestLine) throws IOException {
        if (this.e != 0) {
            throw new IllegalStateException("state: " + this.e);
        }
        safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.d, requestLine), LineSeparator.Windows);
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.d, headers.name(i)), ": "), headers.value(i)), LineSeparator.Windows);
        }
        safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(this.d, LineSeparator.Windows);
        this.e = 1;
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final Response.Builder readResponseHeaders(boolean expectContinue) throws IOException {
        if (this.e != 1 && this.e != 3) {
            throw new IllegalStateException("state: " + this.e);
        }
        try {
            StatusLine statusLine = StatusLine.parse(safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(this.c));
            Response.Builder builderHeaders = new Response.Builder().protocol(statusLine.protocol).code(statusLine.code).message(statusLine.message).headers(readHeaders());
            if (expectContinue && statusLine.code == 100) {
                return null;
            }
            this.e = 4;
            return builderHeaders;
        } catch (EOFException e2) {
            IOException iOException = new IOException("unexpected end of stream on " + this.b);
            iOException.initCause(e2);
            throw iOException;
        }
    }

    public final Headers readHeaders() throws IOException {
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(this.c);
            if (strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c.length() != 0) {
                Internal.instance.addLenient(builder, strSafedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c);
            } else {
                return builder.build();
            }
        }
    }

    public final Sink newChunkedSink() {
        if (this.e != 1) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.e = 2;
        return new b();
    }

    public final Sink newFixedLengthSink(long contentLength) {
        if (this.e != 1) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.e = 2;
        return new d(contentLength);
    }

    public final Source newFixedLengthSource(long length) throws IOException {
        if (this.e != 4) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.e = 5;
        return new e(length);
    }

    public final Source newChunkedSource(HttpUrl url) throws IOException {
        if (this.e != 4) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.e = 5;
        return new c(url);
    }

    public final Source newUnknownLengthSource() throws IOException {
        if (this.e != 4) {
            throw new IllegalStateException("state: " + this.e);
        }
        if (this.b == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.e = 5;
        this.b.noNewStreams();
        return new f();
    }

    static void a(ForwardingTimeout forwardingTimeout) {
        Timeout timeoutSafedk_ForwardingTimeout_delegate_cccd5735de6fd214bcffbcd04dd149b2 = safedk_ForwardingTimeout_delegate_cccd5735de6fd214bcffbcd04dd149b2(forwardingTimeout);
        safedk_ForwardingTimeout_setDelegate_58af4e318cb0945a20a46910e6a5bfe1(forwardingTimeout, safedk_getSField_Timeout_NONE_742d12dbb50925581d76d5e2deeab2b5());
        safedk_Timeout_clearDeadline_559f766478e6496643f7638668eee21a(timeoutSafedk_ForwardingTimeout_delegate_cccd5735de6fd214bcffbcd04dd149b2);
        safedk_Timeout_clearTimeout_edb5e90688212ed535ae1a62ce89fb5d(timeoutSafedk_ForwardingTimeout_delegate_cccd5735de6fd214bcffbcd04dd149b2);
    }

    private final class d implements Sink {
        private final ForwardingTimeout b;
        private boolean c;
        private long d;

        public static long safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(Buffer p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->size()J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->size()J");
            long size = p0.size();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->size()J");
            return size;
        }

        public static void safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(BufferedSink p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->flush()V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->flush()V");
                p0.flush();
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->flush()V");
            }
        }

        public static Timeout safedk_BufferedSink_timeout_5814e980f985ffbdec9c8110a4a049f9(BufferedSink p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->timeout()Lokio/hyprmx/Timeout;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->timeout()Lokio/hyprmx/Timeout;");
            Timeout timeout = p0.timeout();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->timeout()Lokio/hyprmx/Timeout;");
            return timeout;
        }

        public static void safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(BufferedSink p0, Buffer p1, long p2) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
                p0.write(p1, p2);
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
            }
        }

        public static ForwardingTimeout safedk_ForwardingTimeout_init_b4a97eb851c1ce90b92ed953ba1680e1(Timeout p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingTimeout;-><init>(Lokio/hyprmx/Timeout;)V");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingTimeout;-><init>(Lokio/hyprmx/Timeout;)V");
            ForwardingTimeout forwardingTimeout = new ForwardingTimeout(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingTimeout;-><init>(Lokio/hyprmx/Timeout;)V");
            return forwardingTimeout;
        }

        d(long j) {
            this.b = safedk_ForwardingTimeout_init_b4a97eb851c1ce90b92ed953ba1680e1(safedk_BufferedSink_timeout_5814e980f985ffbdec9c8110a4a049f9(Http1Codec.this.d));
            this.d = j;
        }

        @Override // okio.hyprmx.Sink
        public final Timeout timeout() {
            return this.b;
        }

        @Override // okio.hyprmx.Sink
        public final void write(Buffer source, long byteCount) throws IOException {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            Util.checkOffsetAndCount(safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(source), 0L, byteCount);
            if (byteCount > this.d) {
                throw new ProtocolException("expected " + this.d + " bytes but received " + byteCount);
            }
            safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(Http1Codec.this.d, source, byteCount);
            this.d -= byteCount;
        }

        @Override // okio.hyprmx.Sink, java.io.Flushable
        public final void flush() throws IOException {
            if (!this.c) {
                safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(Http1Codec.this.d);
            }
        }

        @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (!this.c) {
                this.c = true;
                if (this.d > 0) {
                    throw new ProtocolException("unexpected end of stream");
                }
                Http1Codec.a(this.b);
                Http1Codec.this.e = 3;
            }
        }
    }

    private final class b implements Sink {
        private final ForwardingTimeout b;
        private boolean c;

        public static void safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(BufferedSink p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->flush()V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->flush()V");
                p0.flush();
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->flush()V");
            }
        }

        public static Timeout safedk_BufferedSink_timeout_5814e980f985ffbdec9c8110a4a049f9(BufferedSink p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->timeout()Lokio/hyprmx/Timeout;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->timeout()Lokio/hyprmx/Timeout;");
            Timeout timeout = p0.timeout();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->timeout()Lokio/hyprmx/Timeout;");
            return timeout;
        }

        public static BufferedSink safedk_BufferedSink_writeHexadecimalUnsignedLong_e9cfc84b4c12a11e3a0f96b7fc23e215(BufferedSink p0, long p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeHexadecimalUnsignedLong(J)Lokio/hyprmx/BufferedSink;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeHexadecimalUnsignedLong(J)Lokio/hyprmx/BufferedSink;");
            BufferedSink bufferedSinkWriteHexadecimalUnsignedLong = p0.writeHexadecimalUnsignedLong(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeHexadecimalUnsignedLong(J)Lokio/hyprmx/BufferedSink;");
            return bufferedSinkWriteHexadecimalUnsignedLong;
        }

        public static BufferedSink safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(BufferedSink p0, String p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/BufferedSink;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/BufferedSink;");
            BufferedSink bufferedSinkWriteUtf8 = p0.writeUtf8(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/BufferedSink;");
            return bufferedSinkWriteUtf8;
        }

        public static void safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(BufferedSink p0, Buffer p1, long p2) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
                p0.write(p1, p2);
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/Buffer;J)V");
            }
        }

        public static ForwardingTimeout safedk_ForwardingTimeout_init_b4a97eb851c1ce90b92ed953ba1680e1(Timeout p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingTimeout;-><init>(Lokio/hyprmx/Timeout;)V");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingTimeout;-><init>(Lokio/hyprmx/Timeout;)V");
            ForwardingTimeout forwardingTimeout = new ForwardingTimeout(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingTimeout;-><init>(Lokio/hyprmx/Timeout;)V");
            return forwardingTimeout;
        }

        b() {
            this.b = safedk_ForwardingTimeout_init_b4a97eb851c1ce90b92ed953ba1680e1(safedk_BufferedSink_timeout_5814e980f985ffbdec9c8110a4a049f9(Http1Codec.this.d));
        }

        @Override // okio.hyprmx.Sink
        public final Timeout timeout() {
            return this.b;
        }

        @Override // okio.hyprmx.Sink
        public final void write(Buffer source, long byteCount) throws IOException {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            if (byteCount != 0) {
                safedk_BufferedSink_writeHexadecimalUnsignedLong_e9cfc84b4c12a11e3a0f96b7fc23e215(Http1Codec.this.d, byteCount);
                safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(Http1Codec.this.d, LineSeparator.Windows);
                safedk_BufferedSink_write_65912193e2d8890de75a03b1d8388c9f(Http1Codec.this.d, source, byteCount);
                safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(Http1Codec.this.d, LineSeparator.Windows);
            }
        }

        @Override // okio.hyprmx.Sink, java.io.Flushable
        public final synchronized void flush() throws IOException {
            if (!this.c) {
                safedk_BufferedSink_flush_317c21a893c732107ce837791c4a3616(Http1Codec.this.d);
            }
        }

        @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() throws IOException {
            if (!this.c) {
                this.c = true;
                safedk_BufferedSink_writeUtf8_99fc8c3d7d9a242e52f6976a7e15e767(Http1Codec.this.d, "0\r\n\r\n");
                Http1Codec.a(this.b);
                Http1Codec.this.e = 3;
            }
        }
    }

    private abstract class a implements Source {
        protected final ForwardingTimeout a;
        protected boolean b;
        protected long c;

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

        public static ForwardingTimeout safedk_ForwardingTimeout_init_b4a97eb851c1ce90b92ed953ba1680e1(Timeout p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingTimeout;-><init>(Lokio/hyprmx/Timeout;)V");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingTimeout;-><init>(Lokio/hyprmx/Timeout;)V");
            ForwardingTimeout forwardingTimeout = new ForwardingTimeout(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingTimeout;-><init>(Lokio/hyprmx/Timeout;)V");
            return forwardingTimeout;
        }

        private a() {
            this.a = safedk_ForwardingTimeout_init_b4a97eb851c1ce90b92ed953ba1680e1(safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(Http1Codec.this.c));
            this.c = 0L;
        }

        /* synthetic */ a(Http1Codec http1Codec, byte b) {
            this();
        }

        @Override // okio.hyprmx.Source
        public Timeout timeout() {
            return this.a;
        }

        @Override // okio.hyprmx.Source
        public long read(Buffer sink, long byteCount) throws IOException {
            try {
                long jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 = safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(Http1Codec.this.c, sink, byteCount);
                if (jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 > 0) {
                    this.c += jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21;
                }
                return jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21;
            } catch (IOException e) {
                a(false, e);
                throw e;
            }
        }

        protected final void a(boolean z, IOException iOException) throws IOException {
            if (Http1Codec.this.e != 6) {
                if (Http1Codec.this.e != 5) {
                    throw new IllegalStateException("state: " + Http1Codec.this.e);
                }
                Http1Codec.a(this.a);
                Http1Codec.this.e = 6;
                if (Http1Codec.this.b != null) {
                    Http1Codec.this.b.streamFinished(!z, Http1Codec.this, this.c, iOException);
                }
            }
        }
    }

    private class e extends a {
        private long f;

        e(long j) throws IOException {
            super(Http1Codec.this, (byte) 0);
            this.f = j;
            if (this.f == 0) {
                a(true, null);
            }
        }

        @Override // okhttp3.hyprmx.internal.http1.Http1Codec.a, okio.hyprmx.Source
        public final long read(Buffer sink, long byteCount) throws IOException {
            if (byteCount < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + byteCount);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (this.f == 0) {
                return -1L;
            }
            long j = super.read(sink, Math.min(this.f, byteCount));
            if (j == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            this.f -= j;
            if (this.f == 0) {
                a(true, null);
            }
            return j;
        }

        @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (!this.b) {
                if (this.f != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, null);
                }
                this.b = true;
            }
        }
    }

    private class c extends a {
        private final HttpUrl f;
        private long g;
        private boolean h;

        public static long safedk_BufferedSource_readHexadecimalUnsignedLong_f8e24513e6d05e89993bc4a3cf2cf27f(BufferedSource p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readHexadecimalUnsignedLong()J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readHexadecimalUnsignedLong()J");
            long hexadecimalUnsignedLong = p0.readHexadecimalUnsignedLong();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readHexadecimalUnsignedLong()J");
            return hexadecimalUnsignedLong;
        }

        public static String safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(BufferedSource p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            String utf8LineStrict = p0.readUtf8LineStrict();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            return utf8LineStrict;
        }

        c(HttpUrl httpUrl) {
            super(Http1Codec.this, (byte) 0);
            this.g = -1L;
            this.h = true;
            this.f = httpUrl;
        }

        @Override // okhttp3.hyprmx.internal.http1.Http1Codec.a, okio.hyprmx.Source
        public final long read(Buffer sink, long byteCount) throws IOException {
            if (byteCount < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + byteCount);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (!this.h) {
                return -1L;
            }
            if (this.g == 0 || this.g == -1) {
                if (this.g != -1) {
                    safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(Http1Codec.this.c);
                }
                try {
                    this.g = safedk_BufferedSource_readHexadecimalUnsignedLong_f8e24513e6d05e89993bc4a3cf2cf27f(Http1Codec.this.c);
                    String strTrim = safedk_BufferedSource_readUtf8LineStrict_29aa5c16fc9c340144592fa22b4f1f3c(Http1Codec.this.c).trim();
                    if (this.g >= 0 && (strTrim.isEmpty() || strTrim.startsWith(";"))) {
                        if (this.g == 0) {
                            this.h = false;
                            HttpHeaders.receiveHeaders(Http1Codec.this.a.cookieJar(), this.f, Http1Codec.this.readHeaders());
                            a(true, null);
                        }
                        if (!this.h) {
                            return -1L;
                        }
                    } else {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.g + strTrim + "\"");
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long j = super.read(sink, Math.min(byteCount, this.g));
            if (j == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            this.g -= j;
            return j;
        }

        @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (!this.b) {
                if (this.h && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, null);
                }
                this.b = true;
            }
        }
    }

    private class f extends a {
        private boolean f;

        f() {
            super(Http1Codec.this, (byte) 0);
        }

        @Override // okhttp3.hyprmx.internal.http1.Http1Codec.a, okio.hyprmx.Source
        public final long read(Buffer sink, long byteCount) throws IOException {
            if (byteCount < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + byteCount);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (this.f) {
                return -1L;
            }
            long j = super.read(sink, byteCount);
            if (j != -1) {
                return j;
            }
            this.f = true;
            a(true, null);
            return -1L;
        }

        @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (!this.b) {
                if (!this.f) {
                    a(false, null);
                }
                this.b = true;
            }
        }
    }
}
