package okhttp3.hyprmx.internal.http2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import okhttp3.hyprmx.Protocol;
import okhttp3.hyprmx.internal.NamedRunnable;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.platform.Platform;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.ByteString;
import okio.hyprmx.Okio;
import okio.hyprmx.Sink;
import okio.hyprmx.Source;

/* JADX INFO: loaded from: classes4.dex */
public final class Http2Connection implements Closeable {
    static final ExecutorService a = null;
    static final /* synthetic */ boolean t = false;
    final boolean b;
    final Listener c;
    final String e;
    int f;
    int g;
    boolean h;
    final ExecutorService i;
    final PushObserver j;
    long l;
    final Socket p;
    final c q;
    final a r;
    private Map<Integer, e> u;
    private int v;
    final Map<Integer, Http2Stream> d = new LinkedHashMap();
    long k = 0;
    Settings m = new Settings();
    final Settings n = new Settings();
    boolean o = false;
    final Set<Integer> s = new LinkedHashSet();

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/Http2Connection;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/Http2Connection;-><clinit>()V");
            safedk_Http2Connection_clinit_a948076cf161a22a78d47ee606c3400d();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/Http2Connection;-><clinit>()V");
        }
    }

    static void safedk_Http2Connection_clinit_a948076cf161a22a78d47ee606c3400d() {
        t = !Http2Connection.class.desiredAssertionStatus();
        a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp Http2Connection", true));
    }

    Http2Connection(Builder builder) {
        this.j = builder.f;
        this.b = builder.g;
        this.c = builder.e;
        this.g = builder.g ? 1 : 2;
        if (builder.g) {
            this.g += 2;
        }
        this.v = builder.g ? 1 : 2;
        if (builder.g) {
            this.m.a(7, 16777216);
        }
        this.e = builder.b;
        this.i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory(Util.format("OkHttp %s Push Observer", this.e), true));
        this.n.a(7, 65535);
        this.n.a(5, 16384);
        this.l = this.n.b();
        this.p = builder.a;
        this.q = new c(builder.d, this.b);
        this.r = new a(new b(builder.c, this.b));
    }

    public final Protocol getProtocol() {
        return Protocol.HTTP_2;
    }

    public final synchronized int openStreamCount() {
        return this.d.size();
    }

    final synchronized Http2Stream a(int i) {
        return this.d.get(Integer.valueOf(i));
    }

    final synchronized Http2Stream b(int i) {
        Http2Stream http2StreamRemove;
        http2StreamRemove = this.d.remove(Integer.valueOf(i));
        notifyAll();
        return http2StreamRemove;
    }

    public final synchronized int maxConcurrentStreams() {
        Settings settings;
        settings = this.n;
        return (settings.a & 16) != 0 ? settings.b[4] : Integer.MAX_VALUE;
    }

    public final Http2Stream pushStream(int associatedStreamId, List<Header> requestHeaders, boolean out) throws IOException {
        if (this.b) {
            throw new IllegalStateException("Client cannot push requests.");
        }
        return a(associatedStreamId, requestHeaders, out);
    }

    public final Http2Stream newStream(List<Header> requestHeaders, boolean out) throws IOException {
        return a(0, requestHeaders, out);
    }

    private Http2Stream a(int i, List<Header> list, boolean z) throws IOException {
        int i2;
        Http2Stream http2Stream;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.q) {
            synchronized (this) {
                if (this.h) {
                    throw new ConnectionShutdownException();
                }
                i2 = this.g;
                this.g += 2;
                http2Stream = new Http2Stream(i2, this, z3, false, list);
                z2 = !z || this.l == 0 || http2Stream.b == 0;
                if (http2Stream.isOpen()) {
                    this.d.put(Integer.valueOf(i2), http2Stream);
                }
            }
            if (i == 0) {
                this.q.a(z3, i2, list);
            } else {
                if (this.b) {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                }
                this.q.a(i, i2, list);
            }
        }
        if (z2) {
            this.q.b();
        }
        return http2Stream;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0058 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void writeData(int r11, boolean r12, okio.hyprmx.Buffer r13, long r14) throws java.io.IOException {
        /*
            r10 = this;
            r1 = 0
            r8 = 0
            int r0 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r0 != 0) goto L31
            okhttp3.hyprmx.internal.http2.c r0 = r10.q
            r0.a(r12, r11, r13, r1)
        Lc:
            return
        Ld:
            long r2 = r10.l     // Catch: java.lang.Throwable -> L58
            long r2 = java.lang.Math.min(r14, r2)     // Catch: java.lang.Throwable -> L58
            int r0 = (int) r2     // Catch: java.lang.Throwable -> L58
            okhttp3.hyprmx.internal.http2.c r2 = r10.q     // Catch: java.lang.Throwable -> L58
            int r2 = r2.a     // Catch: java.lang.Throwable -> L58
            int r2 = java.lang.Math.min(r0, r2)     // Catch: java.lang.Throwable -> L58
            long r4 = r10.l     // Catch: java.lang.Throwable -> L58
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L58
            long r4 = r4 - r6
            r10.l = r4     // Catch: java.lang.Throwable -> L58
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L58
            long r4 = (long) r2
            long r14 = r14 - r4
            okhttp3.hyprmx.internal.http2.c r3 = r10.q
            if (r12 == 0) goto L5f
            int r0 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r0 != 0) goto L5f
            r0 = 1
        L2e:
            r3.a(r0, r11, r13, r2)
        L31:
            int r0 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r0 <= 0) goto Lc
            monitor-enter(r10)
        L36:
            long r2 = r10.l     // Catch: java.lang.InterruptedException -> L51 java.lang.Throwable -> L58
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 > 0) goto Ld
            java.util.Map<java.lang.Integer, okhttp3.hyprmx.internal.http2.Http2Stream> r0 = r10.d     // Catch: java.lang.InterruptedException -> L51 java.lang.Throwable -> L58
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.InterruptedException -> L51 java.lang.Throwable -> L58
            boolean r0 = r0.containsKey(r2)     // Catch: java.lang.InterruptedException -> L51 java.lang.Throwable -> L58
            if (r0 != 0) goto L5b
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.InterruptedException -> L51 java.lang.Throwable -> L58
            java.lang.String r1 = "stream closed"
            r0.<init>(r1)     // Catch: java.lang.InterruptedException -> L51 java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.InterruptedException -> L51 java.lang.Throwable -> L58
        L51:
            r0 = move-exception
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L58
            r0.<init>()     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L58:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L58
            throw r0
        L5b:
            r10.wait()     // Catch: java.lang.InterruptedException -> L51 java.lang.Throwable -> L58
            goto L36
        L5f:
            r0 = r1
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.hyprmx.internal.http2.Http2Connection.writeData(int, boolean, okio.hyprmx.Buffer, long):void");
    }

    final void a(final int i, final ErrorCode errorCode) {
        OkHttpThreadBridge.executorExecute(a, new NamedRunnable("OkHttp %s stream %d", new Object[]{this.e, Integer.valueOf(i)}) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.1
            @Override // okhttp3.hyprmx.internal.NamedRunnable
            public final void execute() {
                try {
                    Http2Connection.this.b(i, errorCode);
                } catch (IOException e) {
                }
            }
        });
    }

    final void b(int i, ErrorCode errorCode) throws IOException {
        this.q.a(i, errorCode);
    }

    final void a(final int i, final long j) {
        OkHttpThreadBridge.executorExecute(a, new NamedRunnable("OkHttp Window Update %s stream %d", new Object[]{this.e, Integer.valueOf(i)}) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.2
            @Override // okhttp3.hyprmx.internal.NamedRunnable
            public final void execute() {
                try {
                    Http2Connection.this.q.a(i, j);
                } catch (IOException e) {
                }
            }
        });
    }

    public final e ping() throws IOException {
        int i;
        e eVar = new e();
        synchronized (this) {
            if (this.h) {
                throw new ConnectionShutdownException();
            }
            i = this.v;
            this.v += 2;
            if (this.u == null) {
                this.u = new LinkedHashMap();
            }
            this.u.put(Integer.valueOf(i), eVar);
        }
        a(false, i, 1330343787, eVar);
        return eVar;
    }

    final void a(boolean z, int i, int i2, e eVar) throws IOException {
        synchronized (this.q) {
            if (eVar != null) {
                if (eVar.b != -1) {
                    throw new IllegalStateException();
                }
                eVar.b = System.nanoTime();
            }
            this.q.a(z, i, i2);
        }
    }

    final synchronized e c(int i) {
        return this.u != null ? this.u.remove(Integer.valueOf(i)) : null;
    }

    public final void flush() throws IOException {
        this.q.b();
    }

    public final void shutdown(ErrorCode statusCode) throws IOException {
        synchronized (this.q) {
            synchronized (this) {
                if (!this.h) {
                    this.h = true;
                    this.q.a(this.f, statusCode, Util.EMPTY_BYTE_ARRAY);
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        a(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    final void a(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        IOException iOException;
        Http2Stream[] http2StreamArr;
        e[] eVarArr;
        if (!t && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        try {
            shutdown(errorCode);
            iOException = null;
        } catch (IOException e) {
            iOException = e;
        }
        synchronized (this) {
            if (this.d.isEmpty()) {
                http2StreamArr = null;
            } else {
                Http2Stream[] http2StreamArr2 = (Http2Stream[]) this.d.values().toArray(new Http2Stream[this.d.size()]);
                this.d.clear();
                http2StreamArr = http2StreamArr2;
            }
            if (this.u != null) {
                e[] eVarArr2 = (e[]) this.u.values().toArray(new e[this.u.size()]);
                this.u = null;
                eVarArr = eVarArr2;
            } else {
                eVarArr = null;
            }
        }
        if (http2StreamArr != null) {
            IOException iOException2 = iOException;
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.close(errorCode2);
                } catch (IOException e2) {
                    if (iOException2 != null) {
                        iOException2 = e2;
                    }
                }
            }
            iOException = iOException2;
        }
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                if (eVar.c != -1 || eVar.b == -1) {
                    throw new IllegalStateException();
                }
                eVar.c = eVar.b - 1;
                eVar.a.countDown();
            }
        }
        try {
            this.q.close();
            e = iOException;
        } catch (IOException e3) {
            e = e3;
            if (iOException != null) {
                e = iOException;
            }
        }
        try {
            this.p.close();
        } catch (IOException e4) {
            e = e4;
        }
        if (e != null) {
            throw e;
        }
    }

    public final void setSettings(Settings settings) throws IOException {
        synchronized (this.q) {
            synchronized (this) {
                if (this.h) {
                    throw new ConnectionShutdownException();
                }
                this.m.a(settings);
                this.q.b(settings);
            }
        }
    }

    public final synchronized boolean isShutdown() {
        return this.h;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {
        Socket a;
        String b;
        BufferedSource c;
        BufferedSink d;
        Listener e = Listener.REFUSE_INCOMING_STREAMS;
        PushObserver f = PushObserver.CANCEL;
        boolean g;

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

        public static Sink safedk_Okio_sink_55bcc64b804643e2bfbd34a94b8731c9(Socket p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->sink(Ljava/net/Socket;)Lokio/hyprmx/Sink;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->sink(Ljava/net/Socket;)Lokio/hyprmx/Sink;");
            Sink sink = Okio.sink(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->sink(Ljava/net/Socket;)Lokio/hyprmx/Sink;");
            return sink;
        }

        public static Source safedk_Okio_source_207eba52fcb72e086c75a56ee0bdfb20(Socket p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->source(Ljava/net/Socket;)Lokio/hyprmx/Source;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->source(Ljava/net/Socket;)Lokio/hyprmx/Source;");
            Source source = Okio.source(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->source(Ljava/net/Socket;)Lokio/hyprmx/Source;");
            return source;
        }

        public Builder(boolean client) {
            this.g = client;
        }

        public Builder socket(Socket socket) throws IOException {
            return socket(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(safedk_Okio_source_207eba52fcb72e086c75a56ee0bdfb20(socket)), safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(safedk_Okio_sink_55bcc64b804643e2bfbd34a94b8731c9(socket)));
        }

        public Builder socket(Socket socket, String hostname, BufferedSource source, BufferedSink sink) {
            this.a = socket;
            this.b = hostname;
            this.c = source;
            this.d = sink;
            return this;
        }

        public Builder listener(Listener listener) {
            this.e = listener;
            return this;
        }

        public Builder pushObserver(PushObserver pushObserver) {
            this.f = pushObserver;
            return this;
        }

        public Http2Connection build() {
            return new Http2Connection(this);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class a extends NamedRunnable implements b.InterfaceC0326b {
        final b a;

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

        public static ByteString safedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b(BufferedSource p0, long p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readByteString(J)Lokio/hyprmx/ByteString;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readByteString(J)Lokio/hyprmx/ByteString;");
            ByteString byteString = p0.readByteString(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readByteString(J)Lokio/hyprmx/ByteString;");
            return byteString;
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

        public static void safedk_BufferedSource_require_919e5ee4f0832a8f8ba1c64662517ee5(BufferedSource p0, long p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->require(J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->require(J)V");
                p0.require(p1);
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->require(J)V");
            }
        }

        public static void safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(BufferedSource p0, long p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->skip(J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->skip(J)V");
                p0.skip(p1);
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->skip(J)V");
            }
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

        public static String safedk_ByteString_hex_3f9480348bb5be902c1e04df8bf47d2a(ByteString p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->hex()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->hex()Ljava/lang/String;");
            String strHex = p0.hex();
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->hex()Ljava/lang/String;");
            return strHex;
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

        a(b bVar) {
            super("OkHttp %s", Http2Connection.this.e);
            this.a = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // okhttp3.hyprmx.internal.NamedRunnable
        public final void execute() throws Throwable {
            ErrorCode errorCode;
            Throwable th;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            ErrorCode errorCode3 = ErrorCode.INTERNAL_ERROR;
            try {
                try {
                    b bVar = this.a;
                    if (bVar.c) {
                        if (!bVar.a(true, this)) {
                            throw Http2.b("Required SETTINGS preface not received", new Object[0]);
                        }
                    } else {
                        ByteString byteStringSafedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b = safedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b(bVar.b, safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(Http2.a));
                        if (b.a.isLoggable(Level.FINE)) {
                            b.a.fine(Util.format("<< CONNECTION %s", safedk_ByteString_hex_3f9480348bb5be902c1e04df8bf47d2a(byteStringSafedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b)));
                        }
                        if (!safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(Http2.a, byteStringSafedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b)) {
                            throw Http2.b("Expected a connection header but was %s", safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(byteStringSafedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b));
                        }
                    }
                    while (this.a.a(false, this)) {
                    }
                    try {
                        Http2Connection.this.a(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
                    } catch (IOException e) {
                    }
                    Util.closeQuietly(this.a);
                } catch (Throwable th2) {
                    th = th2;
                    errorCode = errorCode2;
                    try {
                        Http2Connection.this.a(errorCode, errorCode3);
                    } catch (IOException e2) {
                    }
                    Util.closeQuietly(this.a);
                    throw th;
                }
            } catch (IOException e3) {
                errorCode = ErrorCode.PROTOCOL_ERROR;
                try {
                    try {
                        Http2Connection.this.a(errorCode, ErrorCode.PROTOCOL_ERROR);
                    } catch (IOException e4) {
                    }
                    Util.closeQuietly(this.a);
                } catch (Throwable th3) {
                    th = th3;
                    Http2Connection.this.a(errorCode, errorCode3);
                    Util.closeQuietly(this.a);
                    throw th;
                }
            }
        }

        @Override // okhttp3.hyprmx.internal.http2.b.InterfaceC0326b
        public final void a(final boolean z, final int i, BufferedSource bufferedSource, final int i2) throws IOException {
            if (Http2Connection.d(i)) {
                final Http2Connection http2Connection = Http2Connection.this;
                final Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
                safedk_BufferedSource_require_919e5ee4f0832a8f8ba1c64662517ee5(bufferedSource, i2);
                safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(bufferedSource, bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, i2);
                if (safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740) != i2) {
                    throw new IOException(safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740) + " != " + i2);
                }
                OkHttpThreadBridge.executorExecute(http2Connection.i, new NamedRunnable("OkHttp %s Push Data[%s]", new Object[]{http2Connection.e, Integer.valueOf(i)}) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.6
                    @Override // okhttp3.hyprmx.internal.NamedRunnable
                    public final void execute() {
                        try {
                            boolean zOnData = Http2Connection.this.j.onData(i, bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, i2, z);
                            if (zOnData) {
                                Http2Connection.this.q.a(i, ErrorCode.CANCEL);
                            }
                            if (zOnData || z) {
                                synchronized (Http2Connection.this) {
                                    Http2Connection.this.s.remove(Integer.valueOf(i));
                                }
                            }
                        } catch (IOException e) {
                        }
                    }
                });
                return;
            }
            Http2Stream http2StreamA = Http2Connection.this.a(i);
            if (http2StreamA == null) {
                Http2Connection.this.a(i, ErrorCode.PROTOCOL_ERROR);
                safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(bufferedSource, i2);
            } else {
                if (!Http2Stream.l && Thread.holdsLock(http2StreamA)) {
                    throw new AssertionError();
                }
                http2StreamA.g.a(bufferedSource, i2);
                if (z) {
                    http2StreamA.a();
                }
            }
        }

        @Override // okhttp3.hyprmx.internal.http2.b.InterfaceC0326b
        public final void a(final boolean z, final int i, final List<Header> list) {
            boolean zIsOpen;
            if (Http2Connection.d(i)) {
                final Http2Connection http2Connection = Http2Connection.this;
                OkHttpThreadBridge.executorExecute(http2Connection.i, new NamedRunnable("OkHttp %s Push Headers[%s]", new Object[]{http2Connection.e, Integer.valueOf(i)}) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.5
                    @Override // okhttp3.hyprmx.internal.NamedRunnable
                    public final void execute() {
                        boolean zOnHeaders = Http2Connection.this.j.onHeaders(i, list, z);
                        if (zOnHeaders) {
                            try {
                                Http2Connection.this.q.a(i, ErrorCode.CANCEL);
                            } catch (IOException e) {
                                return;
                            }
                        }
                        if (zOnHeaders || z) {
                            synchronized (Http2Connection.this) {
                                try {
                                    Http2Connection.this.s.remove(Integer.valueOf(i));
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                });
                return;
            }
            synchronized (Http2Connection.this) {
                Http2Stream http2StreamA = Http2Connection.this.a(i);
                if (http2StreamA == null) {
                    if (!Http2Connection.this.h) {
                        if (i > Http2Connection.this.f) {
                            if (i % 2 != Http2Connection.this.g % 2) {
                                final Http2Stream http2Stream = new Http2Stream(i, Http2Connection.this, false, z, list);
                                Http2Connection.this.f = i;
                                Http2Connection.this.d.put(Integer.valueOf(i), http2Stream);
                                OkHttpThreadBridge.executorExecute(Http2Connection.a, new NamedRunnable("OkHttp %s stream %d", new Object[]{Http2Connection.this.e, Integer.valueOf(i)}) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.a.1
                                    @Override // okhttp3.hyprmx.internal.NamedRunnable
                                    public final void execute() {
                                        try {
                                            Http2Connection.this.c.onStream(http2Stream);
                                        } catch (IOException e) {
                                            Platform.get().log(4, "Http2Connection.Listener failure for " + Http2Connection.this.e, e);
                                            try {
                                                http2Stream.close(ErrorCode.PROTOCOL_ERROR);
                                            } catch (IOException e2) {
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    }
                } else {
                    if (!Http2Stream.l && Thread.holdsLock(http2StreamA)) {
                        throw new AssertionError();
                    }
                    synchronized (http2StreamA) {
                        http2StreamA.f = true;
                        if (http2StreamA.e == null) {
                            http2StreamA.e = list;
                            zIsOpen = http2StreamA.isOpen();
                            http2StreamA.notifyAll();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(http2StreamA.e);
                            arrayList.add(null);
                            arrayList.addAll(list);
                            http2StreamA.e = arrayList;
                            zIsOpen = true;
                        }
                    }
                    if (!zIsOpen) {
                        http2StreamA.d.b(http2StreamA.c);
                    }
                    if (z) {
                        http2StreamA.a();
                    }
                }
            }
        }

        @Override // okhttp3.hyprmx.internal.http2.b.InterfaceC0326b
        public final void a(final int i, final ErrorCode errorCode) {
            if (Http2Connection.d(i)) {
                final Http2Connection http2Connection = Http2Connection.this;
                OkHttpThreadBridge.executorExecute(http2Connection.i, new NamedRunnable("OkHttp %s Push Reset[%s]", new Object[]{http2Connection.e, Integer.valueOf(i)}) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.7
                    @Override // okhttp3.hyprmx.internal.NamedRunnable
                    public final void execute() {
                        Http2Connection.this.j.onReset(i, errorCode);
                        synchronized (Http2Connection.this) {
                            Http2Connection.this.s.remove(Integer.valueOf(i));
                        }
                    }
                });
            } else {
                Http2Stream http2StreamB = Http2Connection.this.b(i);
                if (http2StreamB != null) {
                    http2StreamB.a(errorCode);
                }
            }
        }

        @Override // okhttp3.hyprmx.internal.http2.b.InterfaceC0326b
        public final void a(final Settings settings) {
            Http2Stream[] http2StreamArr;
            long j;
            synchronized (Http2Connection.this) {
                int iB = Http2Connection.this.n.b();
                Http2Connection.this.n.a(settings);
                OkHttpThreadBridge.executorExecute(Http2Connection.a, new NamedRunnable("OkHttp %s ACK Settings", new Object[]{Http2Connection.this.e}) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.a.3
                    @Override // okhttp3.hyprmx.internal.NamedRunnable
                    public final void execute() {
                        try {
                            Http2Connection.this.q.a(settings);
                        } catch (IOException e) {
                        }
                    }
                });
                int iB2 = Http2Connection.this.n.b();
                if (iB2 == -1 || iB2 == iB) {
                    http2StreamArr = null;
                    j = 0;
                } else {
                    j = iB2 - iB;
                    if (!Http2Connection.this.o) {
                        Http2Connection http2Connection = Http2Connection.this;
                        http2Connection.l += j;
                        if (j > 0) {
                            http2Connection.notifyAll();
                        }
                        Http2Connection.this.o = true;
                    }
                    http2StreamArr = !Http2Connection.this.d.isEmpty() ? (Http2Stream[]) Http2Connection.this.d.values().toArray(new Http2Stream[Http2Connection.this.d.size()]) : null;
                }
                OkHttpThreadBridge.executorExecute(Http2Connection.a, new NamedRunnable("OkHttp %s settings", Http2Connection.this.e) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.a.2
                    @Override // okhttp3.hyprmx.internal.NamedRunnable
                    public final void execute() {
                        Http2Connection.this.c.onSettings(Http2Connection.this);
                    }
                });
            }
            if (http2StreamArr != null && j != 0) {
                for (Http2Stream http2Stream : http2StreamArr) {
                    synchronized (http2Stream) {
                        http2Stream.a(j);
                    }
                }
            }
        }

        @Override // okhttp3.hyprmx.internal.http2.b.InterfaceC0326b
        public final void a(boolean z, final int i, final int i2) {
            if (z) {
                e eVarC = Http2Connection.this.c(i);
                if (eVarC != null) {
                    if (eVarC.c != -1 || eVarC.b == -1) {
                        throw new IllegalStateException();
                    }
                    eVarC.c = System.nanoTime();
                    eVarC.a.countDown();
                    return;
                }
                return;
            }
            final Http2Connection http2Connection = Http2Connection.this;
            OkHttpThreadBridge.executorExecute(Http2Connection.a, new NamedRunnable("OkHttp %s ping %08x%08x", new Object[]{http2Connection.e, Integer.valueOf(i), Integer.valueOf(i2)}) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.3
                final /* synthetic */ boolean a = true;
                final /* synthetic */ e e = null;

                @Override // okhttp3.hyprmx.internal.NamedRunnable
                public final void execute() {
                    try {
                        Http2Connection.this.a(this.a, i, i2, this.e);
                    } catch (IOException e) {
                    }
                }
            });
        }

        @Override // okhttp3.hyprmx.internal.http2.b.InterfaceC0326b
        public final void a(int i, ByteString byteString) {
            Http2Stream[] http2StreamArr;
            safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString);
            synchronized (Http2Connection.this) {
                http2StreamArr = (Http2Stream[]) Http2Connection.this.d.values().toArray(new Http2Stream[Http2Connection.this.d.size()]);
                Http2Connection.this.h = true;
            }
            for (Http2Stream http2Stream : http2StreamArr) {
                if (http2Stream.getId() > i && http2Stream.isLocallyInitiated()) {
                    http2Stream.a(ErrorCode.REFUSED_STREAM);
                    Http2Connection.this.b(http2Stream.getId());
                }
            }
        }

        @Override // okhttp3.hyprmx.internal.http2.b.InterfaceC0326b
        public final void a(int i, long j) {
            if (i == 0) {
                synchronized (Http2Connection.this) {
                    Http2Connection.this.l += j;
                    Http2Connection.this.notifyAll();
                }
                return;
            }
            Http2Stream http2StreamA = Http2Connection.this.a(i);
            if (http2StreamA != null) {
                synchronized (http2StreamA) {
                    http2StreamA.a(j);
                }
            }
        }

        @Override // okhttp3.hyprmx.internal.http2.b.InterfaceC0326b
        public final void a(final int i, final List<Header> list) {
            final Http2Connection http2Connection = Http2Connection.this;
            synchronized (http2Connection) {
                if (http2Connection.s.contains(Integer.valueOf(i))) {
                    http2Connection.a(i, ErrorCode.PROTOCOL_ERROR);
                } else {
                    http2Connection.s.add(Integer.valueOf(i));
                    OkHttpThreadBridge.executorExecute(http2Connection.i, new NamedRunnable("OkHttp %s Push Request[%s]", new Object[]{http2Connection.e, Integer.valueOf(i)}) { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.4
                        @Override // okhttp3.hyprmx.internal.NamedRunnable
                        public final void execute() {
                            if (Http2Connection.this.j.onRequest(i, list)) {
                                try {
                                    Http2Connection.this.q.a(i, ErrorCode.CANCEL);
                                    synchronized (Http2Connection.this) {
                                        try {
                                            Http2Connection.this.s.remove(Integer.valueOf(i));
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                } catch (IOException e) {
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    static boolean d(int i) {
        return i != 0 && (i & 1) == 0;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class Listener {
        public static final Listener REFUSE_INCOMING_STREAMS = null;

        static {
            Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/Http2Connection$Listener;-><clinit>()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/Http2Connection$Listener;-><clinit>()V");
                safedk_Http2Connection$Listener_clinit_bb804a82c401545e8387c742839c1df4();
                startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/Http2Connection$Listener;-><clinit>()V");
            }
        }

        public abstract void onStream(Http2Stream http2Stream) throws IOException;

        static void safedk_Http2Connection$Listener_clinit_bb804a82c401545e8387c742839c1df4() {
            REFUSE_INCOMING_STREAMS = new Listener() { // from class: okhttp3.hyprmx.internal.http2.Http2Connection.Listener.1
                @Override // okhttp3.hyprmx.internal.http2.Http2Connection.Listener
                public final void onStream(Http2Stream stream) throws IOException {
                    stream.close(ErrorCode.REFUSED_STREAM);
                }
            };
        }

        public void onSettings(Http2Connection connection) {
        }
    }

    public final void start() throws IOException {
        this.q.a();
        this.q.b(this.m);
        int iB = this.m.b();
        if (iB != 65535) {
            this.q.a(0, iB - 65535);
        }
        OkHttpThreadBridge.threadStart(new Thread(this.r));
    }
}
