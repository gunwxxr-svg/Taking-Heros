package okhttp3.internal.http1;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import mf.org.apache.xml.serialize.LineSeparator;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.http.HttpCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealResponseBody;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes4.dex */
public final class Http1Codec implements HttpCodec {
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;
    final OkHttpClient client;
    final BufferedSink sink;
    final BufferedSource source;
    int state = 0;
    final StreamAllocation streamAllocation;

    public static void safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(BufferedSink p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->flush()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->flush()V");
            p0.flush();
            startTimeStats.stopMeasure("Lokio/BufferedSink;->flush()V");
        }
    }

    public static BufferedSink safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(BufferedSink p0, String p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/BufferedSink;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/BufferedSink;");
        BufferedSink bufferedSinkWriteUtf8 = p0.writeUtf8(p1);
        startTimeStats.stopMeasure("Lokio/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/BufferedSink;");
        return bufferedSinkWriteUtf8;
    }

    public static String safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(BufferedSource p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        String utf8LineStrict = p0.readUtf8LineStrict();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
        return utf8LineStrict;
    }

    public static Timeout safedk_ForwardingTimeout_delegate_fcc54e15a3f6521401f97a97bfa00ded(ForwardingTimeout p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ForwardingTimeout;->delegate()Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ForwardingTimeout;->delegate()Lokio/Timeout;");
        Timeout timeoutDelegate = p0.delegate();
        startTimeStats.stopMeasure("Lokio/ForwardingTimeout;->delegate()Lokio/Timeout;");
        return timeoutDelegate;
    }

    public static ForwardingTimeout safedk_ForwardingTimeout_setDelegate_1f145044bca6ce733f2b97ef913b652b(ForwardingTimeout p0, Timeout p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/ForwardingTimeout;->setDelegate(Lokio/Timeout;)Lokio/ForwardingTimeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (ForwardingTimeout) DexBridge.generateEmptyObject("Lokio/ForwardingTimeout;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ForwardingTimeout;->setDelegate(Lokio/Timeout;)Lokio/ForwardingTimeout;");
        ForwardingTimeout delegate = p0.setDelegate(p1);
        startTimeStats.stopMeasure("Lokio/ForwardingTimeout;->setDelegate(Lokio/Timeout;)Lokio/ForwardingTimeout;");
        return delegate;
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

    public static Timeout safedk_Timeout_clearDeadline_12cabcbdd0e589fc8064c9dee102113b(Timeout p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->clearDeadline()Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->clearDeadline()Lokio/Timeout;");
        Timeout timeoutClearDeadline = p0.clearDeadline();
        startTimeStats.stopMeasure("Lokio/Timeout;->clearDeadline()Lokio/Timeout;");
        return timeoutClearDeadline;
    }

    public static Timeout safedk_Timeout_clearTimeout_eb609da35ecd56b81d3fa59f568dfda6(Timeout p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->clearTimeout()Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->clearTimeout()Lokio/Timeout;");
        Timeout timeoutClearTimeout = p0.clearTimeout();
        startTimeStats.stopMeasure("Lokio/Timeout;->clearTimeout()Lokio/Timeout;");
        return timeoutClearTimeout;
    }

    public static Timeout safedk_getSField_Timeout_NONE_965accc0a3ebceed44a2d3d0e27a487e() {
        Logger.d("Okio|SafeDK: SField> Lokio/Timeout;->NONE:Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->NONE:Lokio/Timeout;");
        Timeout timeout = Timeout.NONE;
        startTimeStats.stopMeasure("Lokio/Timeout;->NONE:Lokio/Timeout;");
        return timeout;
    }

    public Http1Codec(OkHttpClient client, StreamAllocation streamAllocation, BufferedSource source, BufferedSink sink) {
        this.client = client;
        this.streamAllocation = streamAllocation;
        this.source = source;
        this.sink = sink;
    }

    @Override // okhttp3.internal.http.HttpCodec
    public Sink createRequestBody(Request request, long contentLength) {
        if ("chunked".equalsIgnoreCase(request.header("Transfer-Encoding"))) {
            return newChunkedSink();
        }
        if (contentLength != -1) {
            return newFixedLengthSink(contentLength);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.http.HttpCodec
    public void cancel() {
        RealConnection connection = this.streamAllocation.connection();
        if (connection != null) {
            connection.cancel();
        }
    }

    @Override // okhttp3.internal.http.HttpCodec
    public void writeRequestHeaders(Request request) throws IOException {
        String requestLine = RequestLine.get(request, this.streamAllocation.connection().route().proxy().type());
        writeRequest(request.headers(), requestLine);
    }

    @Override // okhttp3.internal.http.HttpCodec
    public ResponseBody openResponseBody(Response response) throws IOException {
        Source source = getTransferStream(response);
        return new RealResponseBody(response.headers(), safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(source));
    }

    private Source getTransferStream(Response response) throws IOException {
        if (!HttpHeaders.hasBody(response)) {
            return newFixedLengthSource(0L);
        }
        if ("chunked".equalsIgnoreCase(response.header("Transfer-Encoding"))) {
            return newChunkedSource(response.request().url());
        }
        long contentLength = HttpHeaders.contentLength(response);
        if (contentLength != -1) {
            return newFixedLengthSource(contentLength);
        }
        return newUnknownLengthSource();
    }

    public boolean isClosed() {
        return this.state == 6;
    }

    @Override // okhttp3.internal.http.HttpCodec
    public void flushRequest() throws IOException {
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    @Override // okhttp3.internal.http.HttpCodec
    public void finishRequest() throws IOException {
        safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(this.sink);
    }

    public void writeRequest(Headers headers, String requestLine) throws IOException {
        if (this.state != 0) {
            throw new IllegalStateException("state: " + this.state);
        }
        safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.sink, requestLine), LineSeparator.Windows);
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.sink, headers.name(i)), ": "), headers.value(i)), LineSeparator.Windows);
        }
        safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(this.sink, LineSeparator.Windows);
        this.state = 1;
    }

    @Override // okhttp3.internal.http.HttpCodec
    public Response.Builder readResponseHeaders(boolean expectContinue) throws IOException {
        if (this.state != 1 && this.state != 3) {
            throw new IllegalStateException("state: " + this.state);
        }
        try {
            StatusLine statusLine = StatusLine.parse(safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(this.source));
            Response.Builder responseBuilder = new Response.Builder().protocol(statusLine.protocol).code(statusLine.code).message(statusLine.message).headers(readHeaders());
            if (expectContinue && statusLine.code == 100) {
                return null;
            }
            this.state = 4;
            return responseBuilder;
        } catch (EOFException e) {
            IOException exception = new IOException("unexpected end of stream on " + this.streamAllocation);
            exception.initCause(e);
            throw exception;
        }
    }

    public Headers readHeaders() throws IOException {
        Headers.Builder headers = new Headers.Builder();
        while (true) {
            String line = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(this.source);
            if (line.length() != 0) {
                Internal.instance.addLenient(headers, line);
            } else {
                return headers.build();
            }
        }
    }

    public Sink newChunkedSink() {
        if (this.state != 1) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.state = 2;
        return new ChunkedSink();
    }

    public Sink newFixedLengthSink(long contentLength) {
        if (this.state != 1) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.state = 2;
        return new FixedLengthSink(contentLength);
    }

    public Source newFixedLengthSource(long length) throws IOException {
        if (this.state != 4) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.state = 5;
        return new FixedLengthSource(length);
    }

    public Source newChunkedSource(HttpUrl url) throws IOException {
        if (this.state != 4) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.state = 5;
        return new ChunkedSource(url);
    }

    public Source newUnknownLengthSource() throws IOException {
        if (this.state != 4) {
            throw new IllegalStateException("state: " + this.state);
        }
        if (this.streamAllocation == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.state = 5;
        this.streamAllocation.noNewStreams();
        return new UnknownLengthSource();
    }

    void detachTimeout(ForwardingTimeout timeout) {
        Timeout oldDelegate = safedk_ForwardingTimeout_delegate_fcc54e15a3f6521401f97a97bfa00ded(timeout);
        safedk_ForwardingTimeout_setDelegate_1f145044bca6ce733f2b97ef913b652b(timeout, safedk_getSField_Timeout_NONE_965accc0a3ebceed44a2d3d0e27a487e());
        safedk_Timeout_clearDeadline_12cabcbdd0e589fc8064c9dee102113b(oldDelegate);
        safedk_Timeout_clearTimeout_eb609da35ecd56b81d3fa59f568dfda6(oldDelegate);
    }

    /* JADX INFO: loaded from: classes.dex */
    private final class FixedLengthSink implements Sink {
        private long bytesRemaining;
        private boolean closed;
        private final ForwardingTimeout timeout;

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

        public static void safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(BufferedSink p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->flush()V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->flush()V");
                p0.flush();
                startTimeStats.stopMeasure("Lokio/BufferedSink;->flush()V");
            }
        }

        public static Timeout safedk_BufferedSink_timeout_6ed9375b24a13dca16596ebebc115d9b(BufferedSink p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->timeout()Lokio/Timeout;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->timeout()Lokio/Timeout;");
            Timeout timeout = p0.timeout();
            startTimeStats.stopMeasure("Lokio/BufferedSink;->timeout()Lokio/Timeout;");
            return timeout;
        }

        public static void safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(BufferedSink p0, Buffer p1, long p2) {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
                p0.write(p1, p2);
                startTimeStats.stopMeasure("Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
            }
        }

        public static ForwardingTimeout safedk_ForwardingTimeout_init_048e9615cf746887325a84317a37b7f2(Timeout p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ForwardingTimeout;-><init>(Lokio/Timeout;)V");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ForwardingTimeout;-><init>(Lokio/Timeout;)V");
            ForwardingTimeout forwardingTimeout = new ForwardingTimeout(p0);
            startTimeStats.stopMeasure("Lokio/ForwardingTimeout;-><init>(Lokio/Timeout;)V");
            return forwardingTimeout;
        }

        FixedLengthSink(long bytesRemaining) {
            this.timeout = safedk_ForwardingTimeout_init_048e9615cf746887325a84317a37b7f2(safedk_BufferedSink_timeout_6ed9375b24a13dca16596ebebc115d9b(Http1Codec.this.sink));
            this.bytesRemaining = bytesRemaining;
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return this.timeout;
        }

        @Override // okio.Sink
        public void write(Buffer source, long byteCount) throws IOException {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            Util.checkOffsetAndCount(safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(source), 0L, byteCount);
            if (byteCount > this.bytesRemaining) {
                throw new ProtocolException("expected " + this.bytesRemaining + " bytes but received " + byteCount);
            }
            safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(Http1Codec.this.sink, source, byteCount);
            this.bytesRemaining -= byteCount;
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!this.closed) {
                safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(Http1Codec.this.sink);
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.closed) {
                this.closed = true;
                if (this.bytesRemaining > 0) {
                    throw new ProtocolException("unexpected end of stream");
                }
                Http1Codec.this.detachTimeout(this.timeout);
                Http1Codec.this.state = 3;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class ChunkedSink implements Sink {
        private boolean closed;
        private final ForwardingTimeout timeout;

        public static void safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(BufferedSink p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->flush()V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->flush()V");
                p0.flush();
                startTimeStats.stopMeasure("Lokio/BufferedSink;->flush()V");
            }
        }

        public static Timeout safedk_BufferedSink_timeout_6ed9375b24a13dca16596ebebc115d9b(BufferedSink p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->timeout()Lokio/Timeout;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->timeout()Lokio/Timeout;");
            Timeout timeout = p0.timeout();
            startTimeStats.stopMeasure("Lokio/BufferedSink;->timeout()Lokio/Timeout;");
            return timeout;
        }

        public static BufferedSink safedk_BufferedSink_writeHexadecimalUnsignedLong_36ae197f6ecaf398413983ea2491c705(BufferedSink p0, long p1) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeHexadecimalUnsignedLong(J)Lokio/BufferedSink;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeHexadecimalUnsignedLong(J)Lokio/BufferedSink;");
            BufferedSink bufferedSinkWriteHexadecimalUnsignedLong = p0.writeHexadecimalUnsignedLong(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSink;->writeHexadecimalUnsignedLong(J)Lokio/BufferedSink;");
            return bufferedSinkWriteHexadecimalUnsignedLong;
        }

        public static BufferedSink safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(BufferedSink p0, String p1) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/BufferedSink;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/BufferedSink;");
            BufferedSink bufferedSinkWriteUtf8 = p0.writeUtf8(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSink;->writeUtf8(Ljava/lang/String;)Lokio/BufferedSink;");
            return bufferedSinkWriteUtf8;
        }

        public static void safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(BufferedSink p0, Buffer p1, long p2) {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
                p0.write(p1, p2);
                startTimeStats.stopMeasure("Lokio/BufferedSink;->write(Lokio/Buffer;J)V");
            }
        }

        public static ForwardingTimeout safedk_ForwardingTimeout_init_048e9615cf746887325a84317a37b7f2(Timeout p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ForwardingTimeout;-><init>(Lokio/Timeout;)V");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ForwardingTimeout;-><init>(Lokio/Timeout;)V");
            ForwardingTimeout forwardingTimeout = new ForwardingTimeout(p0);
            startTimeStats.stopMeasure("Lokio/ForwardingTimeout;-><init>(Lokio/Timeout;)V");
            return forwardingTimeout;
        }

        ChunkedSink() {
            this.timeout = safedk_ForwardingTimeout_init_048e9615cf746887325a84317a37b7f2(safedk_BufferedSink_timeout_6ed9375b24a13dca16596ebebc115d9b(Http1Codec.this.sink));
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return this.timeout;
        }

        @Override // okio.Sink
        public void write(Buffer source, long byteCount) throws IOException {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (byteCount != 0) {
                safedk_BufferedSink_writeHexadecimalUnsignedLong_36ae197f6ecaf398413983ea2491c705(Http1Codec.this.sink, byteCount);
                safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(Http1Codec.this.sink, LineSeparator.Windows);
                safedk_BufferedSink_write_f499ee2040dd4ec910fba782e09b2a91(Http1Codec.this.sink, source, byteCount);
                safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(Http1Codec.this.sink, LineSeparator.Windows);
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.closed) {
                safedk_BufferedSink_flush_be6a28755209e2057f27055534238e59(Http1Codec.this.sink);
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.closed) {
                this.closed = true;
                safedk_BufferedSink_writeUtf8_2c7a79d111406090ca1bd3e7c7bbcf57(Http1Codec.this.sink, "0\r\n\r\n");
                Http1Codec.this.detachTimeout(this.timeout);
                Http1Codec.this.state = 3;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private abstract class AbstractSource implements Source {
        protected boolean closed;
        protected final ForwardingTimeout timeout;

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

        public static ForwardingTimeout safedk_ForwardingTimeout_init_048e9615cf746887325a84317a37b7f2(Timeout p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ForwardingTimeout;-><init>(Lokio/Timeout;)V");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ForwardingTimeout;-><init>(Lokio/Timeout;)V");
            ForwardingTimeout forwardingTimeout = new ForwardingTimeout(p0);
            startTimeStats.stopMeasure("Lokio/ForwardingTimeout;-><init>(Lokio/Timeout;)V");
            return forwardingTimeout;
        }

        private AbstractSource() {
            this.timeout = safedk_ForwardingTimeout_init_048e9615cf746887325a84317a37b7f2(safedk_BufferedSource_timeout_3c70b89d0cbf12f44b1fa878d90bb8c4(Http1Codec.this.source));
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.timeout;
        }

        protected final void endOfInput(boolean reuseConnection) throws IOException {
            if (Http1Codec.this.state != 6) {
                if (Http1Codec.this.state != 5) {
                    throw new IllegalStateException("state: " + Http1Codec.this.state);
                }
                Http1Codec.this.detachTimeout(this.timeout);
                Http1Codec.this.state = 6;
                if (Http1Codec.this.streamAllocation != null) {
                    Http1Codec.this.streamAllocation.streamFinished(!reuseConnection, Http1Codec.this);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;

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

        public FixedLengthSource(long length) throws IOException {
            super();
            this.bytesRemaining = length;
            if (this.bytesRemaining == 0) {
                endOfInput(true);
            }
        }

        @Override // okio.Source
        public long read(Buffer sink, long byteCount) throws IOException {
            if (byteCount < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + byteCount);
            }
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (this.bytesRemaining == 0) {
                return -1L;
            }
            long read = safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(Http1Codec.this.source, sink, Math.min(this.bytesRemaining, byteCount));
            if (read == -1) {
                endOfInput(false);
                throw new ProtocolException("unexpected end of stream");
            }
            this.bytesRemaining -= read;
            if (this.bytesRemaining == 0) {
                endOfInput(true);
                return read;
            }
            return read;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.closed) {
                if (this.bytesRemaining != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    endOfInput(false);
                }
                this.closed = true;
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class ChunkedSource extends AbstractSource {
        private static final long NO_CHUNK_YET = -1;
        private long bytesRemainingInChunk;
        private boolean hasMoreChunks;
        private final HttpUrl url;

        public static long safedk_BufferedSource_readHexadecimalUnsignedLong_ac09d83593bb4043e80676b62b7e85ea(BufferedSource p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readHexadecimalUnsignedLong()J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readHexadecimalUnsignedLong()J");
            long hexadecimalUnsignedLong = p0.readHexadecimalUnsignedLong();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readHexadecimalUnsignedLong()J");
            return hexadecimalUnsignedLong;
        }

        public static String safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(BufferedSource p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            String utf8LineStrict = p0.readUtf8LineStrict();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readUtf8LineStrict()Ljava/lang/String;");
            return utf8LineStrict;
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

        ChunkedSource(HttpUrl url) {
            super();
            this.bytesRemainingInChunk = -1L;
            this.hasMoreChunks = true;
            this.url = url;
        }

        @Override // okio.Source
        public long read(Buffer sink, long byteCount) throws IOException {
            if (byteCount < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + byteCount);
            }
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (!this.hasMoreChunks) {
                return -1L;
            }
            if (this.bytesRemainingInChunk == 0 || this.bytesRemainingInChunk == -1) {
                readChunkSize();
                if (!this.hasMoreChunks) {
                    return -1L;
                }
            }
            long read = safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(Http1Codec.this.source, sink, Math.min(byteCount, this.bytesRemainingInChunk));
            if (read == -1) {
                endOfInput(false);
                throw new ProtocolException("unexpected end of stream");
            }
            this.bytesRemainingInChunk -= read;
            return read;
        }

        private void readChunkSize() throws IOException {
            if (this.bytesRemainingInChunk != -1) {
                safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(Http1Codec.this.source);
            }
            try {
                this.bytesRemainingInChunk = safedk_BufferedSource_readHexadecimalUnsignedLong_ac09d83593bb4043e80676b62b7e85ea(Http1Codec.this.source);
                String extensions = safedk_BufferedSource_readUtf8LineStrict_c8bd5fa0ce4fd17febde1106b83ef03b(Http1Codec.this.source).trim();
                if (this.bytesRemainingInChunk < 0 || !(extensions.isEmpty() || extensions.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + extensions + "\"");
                }
                if (this.bytesRemainingInChunk == 0) {
                    this.hasMoreChunks = false;
                    HttpHeaders.receiveHeaders(Http1Codec.this.client.cookieJar(), this.url, Http1Codec.this.readHeaders());
                    endOfInput(true);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.closed) {
                if (this.hasMoreChunks && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    endOfInput(false);
                }
                this.closed = true;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;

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

        UnknownLengthSource() {
            super();
        }

        @Override // okio.Source
        public long read(Buffer sink, long byteCount) throws IOException {
            if (byteCount < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + byteCount);
            }
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (this.inputExhausted) {
                return -1L;
            }
            long read = safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(Http1Codec.this.source, sink, byteCount);
            if (read == -1) {
                this.inputExhausted = true;
                endOfInput(true);
                return -1L;
            }
            return read;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.closed) {
                if (!this.inputExhausted) {
                    endOfInput(false);
                }
                this.closed = true;
            }
        }
    }
}
