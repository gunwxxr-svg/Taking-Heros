package okhttp3.internal.http2;

import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import mf.javax.xml.transform.OutputKeys;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.http.HttpCodec;
import okhttp3.internal.http.RealResponseBody;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes4.dex */
public final class Http2Codec implements HttpCodec {
    private static final ByteString CONNECTION = null;
    private static final ByteString ENCODING = null;
    private static final ByteString HOST = null;
    private static final List<ByteString> HTTP_2_SKIPPED_REQUEST_HEADERS = null;
    private static final List<ByteString> HTTP_2_SKIPPED_RESPONSE_HEADERS = null;
    private static final ByteString KEEP_ALIVE = null;
    private static final ByteString PROXY_CONNECTION = null;
    private static final ByteString TE = null;
    private static final ByteString TRANSFER_ENCODING = null;
    private static final ByteString UPGRADE = null;
    private final OkHttpClient client;
    private final Http2Connection connection;
    private Http2Stream stream;
    final StreamAllocation streamAllocation;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/http2/Http2Codec;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/http2/Http2Codec;-><clinit>()V");
            safedk_Http2Codec_clinit_4557866409ccb59f8069810e79e1d593();
            startTimeStats.stopMeasure("Lokhttp3/internal/http2/Http2Codec;-><clinit>()V");
        }
    }

    public static ByteString safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(String p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;");
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(p0);
        startTimeStats.stopMeasure("Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;");
        return byteStringEncodeUtf8;
    }

    public static boolean safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(ByteString p0, Object p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("okio")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        return zEquals;
    }

    public static String safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->utf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->utf8()Ljava/lang/String;");
        String strUtf8 = p0.utf8();
        startTimeStats.stopMeasure("Lokio/ByteString;->utf8()Ljava/lang/String;");
        return strUtf8;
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

    public static void safedk_Sink_close_bba41721abf056cb45794797aa969cef(Sink p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/Sink;->close()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Sink;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lokio/Sink;->close()V");
        }
    }

    public static Timeout safedk_Timeout_timeout_621320a29b9a7bb8be971d2f4732f87d(Timeout p0, long p1, TimeUnit p2) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;");
        Timeout timeout = p0.timeout(p1, p2);
        startTimeStats.stopMeasure("Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;");
        return timeout;
    }

    static void safedk_Http2Codec_clinit_4557866409ccb59f8069810e79e1d593() {
        CONNECTION = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(i.E);
        HOST = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(NetworkStatsEvent.a);
        KEEP_ALIVE = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93("keep-alive");
        PROXY_CONNECTION = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93("proxy-connection");
        TRANSFER_ENCODING = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93("transfer-encoding");
        TE = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93("te");
        ENCODING = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(OutputKeys.ENCODING);
        UPGRADE = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93("upgrade");
        HTTP_2_SKIPPED_REQUEST_HEADERS = Util.immutableList(CONNECTION, HOST, KEEP_ALIVE, PROXY_CONNECTION, TE, TRANSFER_ENCODING, ENCODING, UPGRADE, Header.TARGET_METHOD, Header.TARGET_PATH, Header.TARGET_SCHEME, Header.TARGET_AUTHORITY);
        HTTP_2_SKIPPED_RESPONSE_HEADERS = Util.immutableList(CONNECTION, HOST, KEEP_ALIVE, PROXY_CONNECTION, TE, TRANSFER_ENCODING, ENCODING, UPGRADE);
    }

    public Http2Codec(OkHttpClient client, StreamAllocation streamAllocation, Http2Connection connection) {
        this.client = client;
        this.streamAllocation = streamAllocation;
        this.connection = connection;
    }

    @Override // okhttp3.internal.http.HttpCodec
    public Sink createRequestBody(Request request, long contentLength) {
        return this.stream.getSink();
    }

    @Override // okhttp3.internal.http.HttpCodec
    public void writeRequestHeaders(Request request) throws IOException {
        if (this.stream == null) {
            boolean hasRequestBody = request.body() != null;
            List<Header> requestHeaders = http2HeadersList(request);
            this.stream = this.connection.newStream(requestHeaders, hasRequestBody);
            safedk_Timeout_timeout_621320a29b9a7bb8be971d2f4732f87d(this.stream.readTimeout(), this.client.readTimeoutMillis(), TimeUnit.MILLISECONDS);
            safedk_Timeout_timeout_621320a29b9a7bb8be971d2f4732f87d(this.stream.writeTimeout(), this.client.writeTimeoutMillis(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // okhttp3.internal.http.HttpCodec
    public void flushRequest() throws IOException {
        this.connection.flush();
    }

    @Override // okhttp3.internal.http.HttpCodec
    public void finishRequest() throws IOException {
        safedk_Sink_close_bba41721abf056cb45794797aa969cef(this.stream.getSink());
    }

    @Override // okhttp3.internal.http.HttpCodec
    public Response.Builder readResponseHeaders(boolean expectContinue) throws IOException {
        List<Header> headers = this.stream.takeResponseHeaders();
        Response.Builder responseBuilder = readHttp2HeadersList(headers);
        if (expectContinue && Internal.instance.code(responseBuilder) == 100) {
            return null;
        }
        return responseBuilder;
    }

    public static List<Header> http2HeadersList(Request request) {
        Headers headers = request.headers();
        List<Header> result = new ArrayList<>(headers.size() + 4);
        result.add(new Header(Header.TARGET_METHOD, request.method()));
        result.add(new Header(Header.TARGET_PATH, RequestLine.requestPath(request.url())));
        String host = request.header("Host");
        if (host != null) {
            result.add(new Header(Header.TARGET_AUTHORITY, host));
        }
        result.add(new Header(Header.TARGET_SCHEME, request.url().scheme()));
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            ByteString name = safedk_ByteString_encodeUtf8_13ec90f8ef0c4ad09e9701cd64e65d93(headers.name(i).toLowerCase(Locale.US));
            if (!HTTP_2_SKIPPED_REQUEST_HEADERS.contains(name)) {
                result.add(new Header(name, headers.value(i)));
            }
        }
        return result;
    }

    public static Response.Builder readHttp2HeadersList(List<Header> headerBlock) throws IOException {
        StatusLine statusLine = null;
        Headers.Builder headersBuilder = new Headers.Builder();
        int size = headerBlock.size();
        for (int i = 0; i < size; i++) {
            Header header = headerBlock.get(i);
            if (header == null) {
                if (statusLine != null && statusLine.code == 100) {
                    statusLine = null;
                    headersBuilder = new Headers.Builder();
                }
            } else {
                ByteString name = header.name;
                String value = safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(header.value);
                if (safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(name, Header.RESPONSE_STATUS)) {
                    statusLine = StatusLine.parse("HTTP/1.1 " + value);
                } else if (!HTTP_2_SKIPPED_RESPONSE_HEADERS.contains(name)) {
                    Internal.instance.addLenient(headersBuilder, safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(name), value);
                }
            }
        }
        if (statusLine == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        return new Response.Builder().protocol(Protocol.HTTP_2).code(statusLine.code).message(statusLine.message).headers(headersBuilder.build());
    }

    @Override // okhttp3.internal.http.HttpCodec
    public ResponseBody openResponseBody(Response response) throws IOException {
        Source source = new StreamFinishingSource(this.stream.getSource());
        return new RealResponseBody(response.headers(), safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(source));
    }

    @Override // okhttp3.internal.http.HttpCodec
    public void cancel() {
        if (this.stream != null) {
            this.stream.closeLater(ErrorCode.CANCEL);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class StreamFinishingSource extends ForwardingSource {
        public static void safedk_ForwardingSource_close_e98eeaeffdf9a2f0d18084389a26f2e7(ForwardingSource p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/ForwardingSource;->close()V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/ForwardingSource;->close()V");
                super.close();
                startTimeStats.stopMeasure("Lokio/ForwardingSource;->close()V");
            }
        }

        public StreamFinishingSource(Source delegate) {
            super(delegate);
        }

        @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Http2Codec.this.streamAllocation.streamFinished(false, Http2Codec.this);
            safedk_ForwardingSource_close_e98eeaeffdf9a2f0d18084389a26f2e7(this);
        }
    }
}
