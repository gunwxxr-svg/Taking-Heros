package okhttp3.hyprmx.internal.http2;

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
import okhttp3.hyprmx.Headers;
import okhttp3.hyprmx.Interceptor;
import okhttp3.hyprmx.OkHttpClient;
import okhttp3.hyprmx.Protocol;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.ResponseBody;
import okhttp3.hyprmx.internal.Internal;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.connection.StreamAllocation;
import okhttp3.hyprmx.internal.http.HttpCodec;
import okhttp3.hyprmx.internal.http.HttpHeaders;
import okhttp3.hyprmx.internal.http.RealResponseBody;
import okhttp3.hyprmx.internal.http.RequestLine;
import okhttp3.hyprmx.internal.http.StatusLine;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.ByteString;
import okio.hyprmx.ForwardingSource;
import okio.hyprmx.Okio;
import okio.hyprmx.Sink;
import okio.hyprmx.Source;
import okio.hyprmx.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class Http2Codec implements HttpCodec {
    private static final ByteString b = null;
    private static final ByteString c = null;
    private static final ByteString d = null;
    private static final ByteString e = null;
    private static final ByteString f = null;
    private static final ByteString g = null;
    private static final ByteString h = null;
    private static final ByteString i = null;
    private static final List<ByteString> j = null;
    private static final List<ByteString> k = null;
    final StreamAllocation a;
    private final OkHttpClient l;
    private final Interceptor.Chain m;
    private final Http2Connection n;
    private Http2Stream o;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/Http2Codec;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/Http2Codec;-><clinit>()V");
            safedk_Http2Codec_clinit_6c724bd456d7fb69f6dc534b50aa856a();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/Http2Codec;-><clinit>()V");
        }
    }

    public static ByteString safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(String p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
        return byteStringEncodeUtf8;
    }

    public static boolean safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(ByteString p0, Object p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
        return zEquals;
    }

    public static String safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        String strUtf8 = p0.utf8();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        return strUtf8;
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

    public static void safedk_Sink_close_951ccf1bb1653acf8bb6ee8fcdfc1726(Sink p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Sink;->close()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Sink;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lokio/hyprmx/Sink;->close()V");
        }
    }

    public static Timeout safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(Timeout p0, long p1, TimeUnit p2) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/hyprmx/Timeout;");
        Timeout timeout = p0.timeout(p1, p2);
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/hyprmx/Timeout;");
        return timeout;
    }

    static void safedk_Http2Codec_clinit_6c724bd456d7fb69f6dc534b50aa856a() {
        b = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(i.E);
        c = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(NetworkStatsEvent.a);
        d = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f("keep-alive");
        e = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f("proxy-connection");
        f = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f("transfer-encoding");
        g = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f("te");
        h = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(OutputKeys.ENCODING);
        i = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f("upgrade");
        j = Util.immutableList(b, c, d, e, g, f, h, i, Header.TARGET_METHOD, Header.TARGET_PATH, Header.TARGET_SCHEME, Header.TARGET_AUTHORITY);
        k = Util.immutableList(b, c, d, e, g, f, h, i);
    }

    public Http2Codec(OkHttpClient client, Interceptor.Chain chain, StreamAllocation streamAllocation, Http2Connection connection) {
        this.l = client;
        this.m = chain;
        this.a = streamAllocation;
        this.n = connection;
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final Sink createRequestBody(Request request, long contentLength) {
        return this.o.getSink();
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final void writeRequestHeaders(Request request) throws IOException {
        if (this.o == null) {
            this.o = this.n.newStream(http2HeadersList(request), request.body() != null);
            safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(this.o.readTimeout(), this.m.readTimeoutMillis(), TimeUnit.MILLISECONDS);
            safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(this.o.writeTimeout(), this.m.writeTimeoutMillis(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final void flushRequest() throws IOException {
        this.n.flush();
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final void finishRequest() throws IOException {
        safedk_Sink_close_951ccf1bb1653acf8bb6ee8fcdfc1726(this.o.getSink());
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final Response.Builder readResponseHeaders(boolean expectContinue) throws IOException {
        Response.Builder http2HeadersList = readHttp2HeadersList(this.o.takeResponseHeaders());
        if (expectContinue && Internal.instance.code(http2HeadersList) == 100) {
            return null;
        }
        return http2HeadersList;
    }

    public static List<Header> http2HeadersList(Request request) {
        Headers headers = request.headers();
        ArrayList arrayList = new ArrayList(headers.size() + 4);
        arrayList.add(new Header(Header.TARGET_METHOD, request.method()));
        arrayList.add(new Header(Header.TARGET_PATH, RequestLine.requestPath(request.url())));
        String strHeader = request.header("Host");
        if (strHeader != null) {
            arrayList.add(new Header(Header.TARGET_AUTHORITY, strHeader));
        }
        arrayList.add(new Header(Header.TARGET_SCHEME, request.url().scheme()));
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            ByteString byteStringSafedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(headers.name(i2).toLowerCase(Locale.US));
            if (!j.contains(byteStringSafedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f)) {
                arrayList.add(new Header(byteStringSafedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f, headers.value(i2)));
            }
        }
        return arrayList;
    }

    public static Response.Builder readHttp2HeadersList(List<Header> headerBlock) throws IOException {
        Headers.Builder builder;
        Headers.Builder builder2 = new Headers.Builder();
        int size = headerBlock.size();
        int i2 = 0;
        StatusLine statusLine = null;
        while (i2 < size) {
            Header header = headerBlock.get(i2);
            if (header == null) {
                if (statusLine == null || statusLine.code != 100) {
                    builder = builder2;
                } else {
                    builder = new Headers.Builder();
                    statusLine = null;
                }
            } else {
                ByteString byteString = header.name;
                String strSafedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701 = safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(header.value);
                if (safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(byteString, Header.RESPONSE_STATUS)) {
                    statusLine = StatusLine.parse("HTTP/1.1 " + strSafedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701);
                    builder = builder2;
                } else {
                    if (!k.contains(byteString)) {
                        Internal.instance.addLenient(builder2, safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(byteString), strSafedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701);
                    }
                    builder = builder2;
                }
            }
            i2++;
            builder2 = builder;
        }
        if (statusLine == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        return new Response.Builder().protocol(Protocol.HTTP_2).code(statusLine.code).message(statusLine.message).headers(builder2.build());
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final ResponseBody openResponseBody(Response response) throws IOException {
        this.a.eventListener.responseBodyStart(this.a.call);
        return new RealResponseBody(response.header("Content-Type"), HttpHeaders.contentLength(response), safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(new a(this.o.getSource())));
    }

    @Override // okhttp3.hyprmx.internal.http.HttpCodec
    public final void cancel() {
        if (this.o != null) {
            this.o.closeLater(ErrorCode.CANCEL);
        }
    }

    class a extends ForwardingSource {
        boolean a;
        long b;

        public static void safedk_ForwardingSource_close_bdffebc9962391deaa2838b529b22377(ForwardingSource p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingSource;->close()V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingSource;->close()V");
                super.close();
                startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingSource;->close()V");
            }
        }

        public static long safedk_Source_read_38d840ddefa370fd4b1e307742abda26(Source p0, Buffer p1, long p2) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Source;->read(Lokio/hyprmx/Buffer;J)J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Source;->read(Lokio/hyprmx/Buffer;J)J");
            long j = p0.read(p1, p2);
            startTimeStats.stopMeasure("Lokio/hyprmx/Source;->read(Lokio/hyprmx/Buffer;J)J");
            return j;
        }

        a(Source source) {
            super(source);
            this.a = false;
            this.b = 0L;
        }

        @Override // okio.hyprmx.ForwardingSource, okio.hyprmx.Source
        public final long read(Buffer sink, long byteCount) throws IOException {
            try {
                long jSafedk_Source_read_38d840ddefa370fd4b1e307742abda26 = safedk_Source_read_38d840ddefa370fd4b1e307742abda26(delegate(), sink, byteCount);
                if (jSafedk_Source_read_38d840ddefa370fd4b1e307742abda26 > 0) {
                    this.b += jSafedk_Source_read_38d840ddefa370fd4b1e307742abda26;
                }
                return jSafedk_Source_read_38d840ddefa370fd4b1e307742abda26;
            } catch (IOException e) {
                a(e);
                throw e;
            }
        }

        @Override // okio.hyprmx.ForwardingSource, okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            safedk_ForwardingSource_close_bdffebc9962391deaa2838b529b22377(this);
            a(null);
        }

        private void a(IOException iOException) {
            if (!this.a) {
                this.a = true;
                Http2Codec.this.a.streamFinished(false, Http2Codec.this, this.b, iOException);
            }
        }
    }
}
