package okhttp3.hyprmx.internal.ws;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.Callback;
import okhttp3.hyprmx.EventListener;
import okhttp3.hyprmx.OkHttpClient;
import okhttp3.hyprmx.Protocol;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.WebSocket;
import okhttp3.hyprmx.WebSocketListener;
import okhttp3.hyprmx.internal.Internal;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.connection.StreamAllocation;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.ByteString;
import okio.hyprmx.Okio;
import okio.hyprmx.Sink;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback {
    static final /* synthetic */ boolean g = false;
    private static final List<Protocol> h = null;
    final WebSocketListener a;
    final String b;
    okhttp3.hyprmx.internal.ws.a c;
    boolean d;
    int e;
    int f;
    private final Request i;
    private final Random j;
    private Call k;
    private final Runnable l;
    private WebSocketReader m;
    private ScheduledExecutorService n;
    private Streams o;
    private long r;
    private boolean s;
    private ScheduledFuture<?> t;
    private String v;
    private final ArrayDeque<ByteString> p = new ArrayDeque<>();
    private final ArrayDeque<Object> q = new ArrayDeque<>();
    private int u = -1;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/ws/RealWebSocket;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/ws/RealWebSocket;-><clinit>()V");
            safedk_RealWebSocket_clinit_72fe4cad710678f696d4e09fe055195b();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/ws/RealWebSocket;-><clinit>()V");
        }
    }

    public static Buffer safedk_Buffer_init_c9449b1820444d37ced900168b184740() {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;-><init>()V");
        return buffer;
    }

    public static ByteString safedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->readByteString()Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->readByteString()Lokio/hyprmx/ByteString;");
        ByteString byteString = p0.readByteString();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->readByteString()Lokio/hyprmx/ByteString;");
        return byteString;
    }

    public static String safedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->readUtf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->readUtf8()Ljava/lang/String;");
        String utf8 = p0.readUtf8();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->readUtf8()Ljava/lang/String;");
        return utf8;
    }

    public static Buffer safedk_Buffer_writeShort_8829ab29ec31c28666154757bbe1e51e(Buffer p0, int p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeShort(I)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeShort(I)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteShort = p0.writeShort(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeShort(I)Lokio/hyprmx/Buffer;");
        return bufferWriteShort;
    }

    public static Buffer safedk_Buffer_write_8078225e0bdcdcd93e71fa5a03d7e198(Buffer p0, ByteString p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/Buffer;");
        Buffer bufferWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/Buffer;");
        return bufferWrite;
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

    public static BufferedSink safedk_BufferedSink_write_4f13c89bcccd13b7572f619b3b9d7fe8(BufferedSink p0, ByteString p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/BufferedSink;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/BufferedSink;");
        BufferedSink bufferedSinkWrite = p0.write(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/BufferedSink;");
        return bufferedSinkWrite;
    }

    public static String safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
        String strBase64 = p0.base64();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
        return strBase64;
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

    public static ByteString safedk_ByteString_of_70df1b1975001f5c5611354fa69a4440(byte[] p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->of([B)Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->of([B)Lokio/hyprmx/ByteString;");
        ByteString byteStringOf = ByteString.of(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->of([B)Lokio/hyprmx/ByteString;");
        return byteStringOf;
    }

    public static int safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->size()I");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->size()I");
        int size = p0.size();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->size()I");
        return size;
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

    public static ByteString safedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319() {
        Logger.d("HyprMX|SafeDK: SField> Lokio/hyprmx/ByteString;->EMPTY:Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->EMPTY:Lokio/hyprmx/ByteString;");
        ByteString byteString = ByteString.EMPTY;
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->EMPTY:Lokio/hyprmx/ByteString;");
        return byteString;
    }

    static void safedk_RealWebSocket_clinit_72fe4cad710678f696d4e09fe055195b() {
        g = !RealWebSocket.class.desiredAssertionStatus();
        h = Collections.singletonList(Protocol.HTTP_1_1);
    }

    public RealWebSocket(Request request, WebSocketListener listener, Random random) {
        if (!Values.GET.equals(request.method())) {
            throw new IllegalArgumentException("Request must be GET: " + request.method());
        }
        this.i = request;
        this.a = listener;
        this.j = random;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.b = safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(safedk_ByteString_of_70df1b1975001f5c5611354fa69a4440(bArr));
        this.l = new Runnable() { // from class: okhttp3.hyprmx.internal.ws.RealWebSocket.1
            @Override // java.lang.Runnable
            public final void run() {
                do {
                    try {
                    } catch (IOException e) {
                        RealWebSocket.this.failWebSocket(e, null);
                        return;
                    }
                } while (RealWebSocket.this.a());
            }
        };
    }

    @Override // okhttp3.hyprmx.WebSocket
    public final Request request() {
        return this.i;
    }

    @Override // okhttp3.hyprmx.WebSocket
    public final synchronized long queueSize() {
        return this.r;
    }

    @Override // okhttp3.hyprmx.WebSocket
    public final void cancel() {
        this.k.cancel();
    }

    public final void connect(OkHttpClient client) {
        OkHttpClient client2 = client.newBuilder().eventListener(EventListener.NONE).protocols(h).build();
        final int iPingIntervalMillis = client2.pingIntervalMillis();
        final Request requestBuild = this.i.newBuilder().header("Upgrade", "websocket").header("Connection", "Upgrade").header("Sec-WebSocket-Key", this.b).header("Sec-WebSocket-Version", "13").build();
        this.k = Internal.instance.newWebSocketCall(client2, requestBuild);
        this.k.enqueue(new Callback() { // from class: okhttp3.hyprmx.internal.ws.RealWebSocket.2
            public static String safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(ByteString p0) {
                Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
                String strBase64 = p0.base64();
                startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
                return strBase64;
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

            public static ByteString safedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743(ByteString p0) {
                Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->sha1()Lokio/hyprmx/ByteString;");
                if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->sha1()Lokio/hyprmx/ByteString;");
                ByteString byteStringSha1 = p0.sha1();
                startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->sha1()Lokio/hyprmx/ByteString;");
                return byteStringSha1;
            }

            @Override // okhttp3.hyprmx.Callback
            public final void onResponse(Call call, Response response) {
                try {
                    RealWebSocket realWebSocket = RealWebSocket.this;
                    if (response.code() != 101) {
                        throw new ProtocolException("Expected HTTP 101 response but was '" + response.code() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + response.message() + "'");
                    }
                    String strHeader = response.header("Connection");
                    if (!"Upgrade".equalsIgnoreCase(strHeader)) {
                        throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strHeader + "'");
                    }
                    String strHeader2 = response.header("Upgrade");
                    if (!"websocket".equalsIgnoreCase(strHeader2)) {
                        throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strHeader2 + "'");
                    }
                    String strHeader3 = response.header("Sec-WebSocket-Accept");
                    String strSafedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e = safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(safedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743(safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(realWebSocket.b + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")));
                    if (strSafedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e.equals(strHeader3)) {
                        StreamAllocation streamAllocation = Internal.instance.streamAllocation(call);
                        streamAllocation.noNewStreams();
                        Streams streamsNewWebSocketStreams = streamAllocation.connection().newWebSocketStreams(streamAllocation);
                        try {
                            RealWebSocket.this.a.onOpen(RealWebSocket.this, response);
                            RealWebSocket.this.initReaderAndWriter("OkHttp WebSocket " + requestBuild.url().redact(), iPingIntervalMillis, streamsNewWebSocketStreams);
                            streamAllocation.connection().socket().setSoTimeout(0);
                            RealWebSocket.this.loopReader();
                            return;
                        } catch (Exception e) {
                            RealWebSocket.this.failWebSocket(e, null);
                            return;
                        }
                    }
                    throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strSafedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e + "' but was '" + strHeader3 + "'");
                } catch (ProtocolException e2) {
                    RealWebSocket.this.failWebSocket(e2, response);
                    Util.closeQuietly(response);
                }
            }

            @Override // okhttp3.hyprmx.Callback
            public final void onFailure(Call call, IOException e) {
                RealWebSocket.this.failWebSocket(e, null);
            }
        });
    }

    public final void initReaderAndWriter(String name, long pingIntervalMillis, Streams streams) throws IOException {
        synchronized (this) {
            this.o = streams;
            this.c = new okhttp3.hyprmx.internal.ws.a(streams.client, streams.sink, this.j);
            this.n = new ScheduledThreadPoolExecutor(1, Util.threadFactory(name, false));
            if (pingIntervalMillis != 0) {
                this.n.scheduleAtFixedRate(new d(), pingIntervalMillis, pingIntervalMillis, TimeUnit.MILLISECONDS);
            }
            if (!this.q.isEmpty()) {
                b();
            }
        }
        this.m = new WebSocketReader(streams.client, streams.source, this);
    }

    public final void loopReader() throws IOException {
        while (this.u == -1) {
            WebSocketReader webSocketReader = this.m;
            webSocketReader.a();
            if (webSocketReader.i) {
                webSocketReader.b();
            } else {
                int i = webSocketReader.e;
                if (i != 1 && i != 2) {
                    throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
                }
                Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
                webSocketReader.a(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
                if (i == 1) {
                    webSocketReader.c.onReadMessage(safedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740));
                } else {
                    webSocketReader.c.onReadMessage(safedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740));
                }
            }
        }
    }

    @Override // okhttp3.hyprmx.internal.ws.WebSocketReader.FrameCallback
    public final void onReadMessage(String text) throws IOException {
        this.a.onMessage(this, text);
    }

    @Override // okhttp3.hyprmx.internal.ws.WebSocketReader.FrameCallback
    public final void onReadMessage(ByteString bytes) throws IOException {
        this.a.onMessage(this, bytes);
    }

    @Override // okhttp3.hyprmx.internal.ws.WebSocketReader.FrameCallback
    public final synchronized void onReadPing(ByteString payload) {
        if (!this.d && (!this.s || !this.q.isEmpty())) {
            this.p.add(payload);
            b();
            this.e++;
        }
    }

    @Override // okhttp3.hyprmx.internal.ws.WebSocketReader.FrameCallback
    public final synchronized void onReadPong(ByteString buffer) {
        this.f++;
    }

    @Override // okhttp3.hyprmx.internal.ws.WebSocketReader.FrameCallback
    public final void onReadClose(int code, String reason) {
        Streams streams;
        if (code == -1) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            if (this.u != -1) {
                throw new IllegalStateException("already closed");
            }
            this.u = code;
            this.v = reason;
            if (this.s && this.q.isEmpty()) {
                Streams streams2 = this.o;
                this.o = null;
                if (this.t != null) {
                    this.t.cancel(false);
                }
                this.n.shutdown();
                streams = streams2;
            } else {
                streams = null;
            }
        }
        try {
            this.a.onClosing(this, code, reason);
            if (streams != null) {
                this.a.onClosed(this, code, reason);
            }
        } finally {
            Util.closeQuietly(streams);
        }
    }

    @Override // okhttp3.hyprmx.WebSocket
    public final boolean send(String text) {
        if (text == null) {
            throw new NullPointerException("text == null");
        }
        return a(safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(text), 1);
    }

    @Override // okhttp3.hyprmx.WebSocket
    public final boolean send(ByteString bytes) {
        if (bytes == null) {
            throw new NullPointerException("bytes == null");
        }
        return a(bytes, 2);
    }

    private synchronized boolean a(ByteString byteString, int i) {
        boolean z = false;
        synchronized (this) {
            if (!this.d && !this.s) {
                if (this.r + ((long) safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString)) > 16777216) {
                    close(1001, null);
                } else {
                    this.r += (long) safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString);
                    this.q.add(new c(i, byteString));
                    b();
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // okhttp3.hyprmx.WebSocket
    public final boolean close(int code, String reason) {
        return a(code, reason);
    }

    private synchronized boolean a(int i, String str) {
        boolean z = true;
        synchronized (this) {
            WebSocketProtocol.b(i);
            ByteString byteStringSafedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f = null;
            if (str != null) {
                byteStringSafedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f = safedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f(str);
                if (safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteStringSafedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f) > 123) {
                    throw new IllegalArgumentException("reason.size() > 123: " + str);
                }
            }
            if (this.d || this.s) {
                z = false;
            } else {
                this.s = true;
                this.q.add(new b(i, byteStringSafedk_ByteString_encodeUtf8_81120b34cf435453e4289862f224d55f));
                b();
            }
        }
        return z;
    }

    private void b() {
        if (!g && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (this.n != null) {
            OkHttpThreadBridge.executorExecute(this.n, this.l);
        }
    }

    final boolean a() throws IOException {
        Streams streams;
        String str;
        int i;
        Object obj;
        synchronized (this) {
            if (this.d) {
                return false;
            }
            okhttp3.hyprmx.internal.ws.a aVar = this.c;
            ByteString byteStringPoll = this.p.poll();
            if (byteStringPoll == null) {
                Object objPoll = this.q.poll();
                if (objPoll instanceof b) {
                    i = this.u;
                    str = this.v;
                    if (i != -1) {
                        Streams streams2 = this.o;
                        this.o = null;
                        this.n.shutdown();
                        streams = streams2;
                        obj = objPoll;
                    } else {
                        this.t = this.n.schedule(new a(), ((b) objPoll).c, TimeUnit.MILLISECONDS);
                        streams = null;
                        obj = objPoll;
                    }
                } else {
                    if (objPoll == null) {
                        return false;
                    }
                    streams = null;
                    str = null;
                    i = 0;
                    obj = objPoll;
                }
            } else {
                streams = null;
                str = null;
                i = 0;
                obj = null;
            }
            try {
                if (byteStringPoll == null) {
                    if (obj instanceof c) {
                        ByteString byteString = ((c) obj).b;
                        int i2 = ((c) obj).a;
                        long jSafedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3 = safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString);
                        if (aVar.g) {
                            throw new IllegalStateException("Another message writer is active. Did you call close()?");
                        }
                        aVar.g = true;
                        aVar.f.a = i2;
                        aVar.f.b = jSafedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3;
                        aVar.f.c = true;
                        aVar.f.d = false;
                        BufferedSink bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e = safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(aVar.f);
                        safedk_BufferedSink_write_4f13c89bcccd13b7572f619b3b9d7fe8(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e, byteString);
                        safedk_BufferedSink_close_c133893734875d09d4eba23e126cceca(bufferedSinkSafedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e);
                        synchronized (this) {
                            this.r -= (long) safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString);
                        }
                    } else if (obj instanceof b) {
                        b bVar = (b) obj;
                        int i3 = bVar.a;
                        ByteString byteString2 = bVar.b;
                        ByteString byteStringSafedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319 = safedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319();
                        if (i3 != 0 || byteString2 != null) {
                            if (i3 != 0) {
                                WebSocketProtocol.b(i3);
                            }
                            Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
                            safedk_Buffer_writeShort_8829ab29ec31c28666154757bbe1e51e(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, i3);
                            if (byteString2 != null) {
                                safedk_Buffer_write_8078225e0bdcdcd93e71fa5a03d7e198(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, byteString2);
                            }
                            byteStringSafedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319 = safedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
                        }
                        try {
                            aVar.a(8, byteStringSafedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319);
                            aVar.d = true;
                            if (streams != null) {
                                this.a.onClosed(this, i, str);
                            }
                        } catch (Throwable th) {
                            aVar.d = true;
                            throw th;
                        }
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    aVar.a(10, byteStringPoll);
                }
                Util.closeQuietly(streams);
                return true;
            } catch (Throwable th2) {
                Util.closeQuietly(streams);
                throw th2;
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class d implements Runnable {
        public static ByteString safedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319() {
            Logger.d("HyprMX|SafeDK: SField> Lokio/hyprmx/ByteString;->EMPTY:Lokio/hyprmx/ByteString;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->EMPTY:Lokio/hyprmx/ByteString;");
            ByteString byteString = ByteString.EMPTY;
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->EMPTY:Lokio/hyprmx/ByteString;");
            return byteString;
        }

        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RealWebSocket realWebSocket = RealWebSocket.this;
            synchronized (realWebSocket) {
                if (!realWebSocket.d) {
                    okhttp3.hyprmx.internal.ws.a aVar = realWebSocket.c;
                    try {
                        aVar.a(9, safedk_getSField_ByteString_EMPTY_a524265989b2c7843e5f7f4b91a10319());
                    } catch (IOException e) {
                        realWebSocket.failWebSocket(e, null);
                    }
                }
            }
        }
    }

    public final void failWebSocket(Exception e, @Nullable Response response) {
        synchronized (this) {
            if (!this.d) {
                this.d = true;
                Streams streams = this.o;
                this.o = null;
                if (this.t != null) {
                    this.t.cancel(false);
                }
                if (this.n != null) {
                    this.n.shutdown();
                }
                try {
                    this.a.onFailure(this, e, response);
                } finally {
                    Util.closeQuietly(streams);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class c {
        final int a;
        final ByteString b;

        c(int i, ByteString byteString) {
            this.a = i;
            this.b = byteString;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class b {
        final int a;
        final ByteString b;
        final long c = 60000;

        b(int i, ByteString byteString) {
            this.a = i;
            this.b = byteString;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class Streams implements Closeable {
        public final boolean client;
        public final BufferedSink sink;
        public final BufferedSource source;

        public Streams(boolean client, BufferedSource source, BufferedSink sink) {
            this.client = client;
            this.source = source;
            this.sink = sink;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RealWebSocket.this.cancel();
        }
    }
}
