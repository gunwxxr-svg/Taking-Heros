package okhttp3.hyprmx.internal.connection;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import okhttp3.hyprmx.Address;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.CertificatePinner;
import okhttp3.hyprmx.Connection;
import okhttp3.hyprmx.ConnectionPool;
import okhttp3.hyprmx.ConnectionSpec;
import okhttp3.hyprmx.EventListener;
import okhttp3.hyprmx.Handshake;
import okhttp3.hyprmx.HttpUrl;
import okhttp3.hyprmx.Interceptor;
import okhttp3.hyprmx.OkHttpClient;
import okhttp3.hyprmx.Protocol;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.Route;
import okhttp3.hyprmx.internal.Internal;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.Version;
import okhttp3.hyprmx.internal.http.HttpCodec;
import okhttp3.hyprmx.internal.http.HttpHeaders;
import okhttp3.hyprmx.internal.http1.Http1Codec;
import okhttp3.hyprmx.internal.http2.ErrorCode;
import okhttp3.hyprmx.internal.http2.Http2Codec;
import okhttp3.hyprmx.internal.http2.Http2Connection;
import okhttp3.hyprmx.internal.http2.Http2Stream;
import okhttp3.hyprmx.internal.platform.Platform;
import okhttp3.hyprmx.internal.tls.OkHostnameVerifier;
import okhttp3.hyprmx.internal.ws.RealWebSocket;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.Okio;
import okio.hyprmx.Sink;
import okio.hyprmx.Source;
import okio.hyprmx.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class RealConnection extends Http2Connection.Listener implements Connection {
    private final ConnectionPool a;
    private final Route b;
    private Socket c;
    private Socket d;
    private Handshake e;
    private Protocol f;
    private Http2Connection g;
    private BufferedSource h;
    private BufferedSink i;
    public boolean noNewStreams;
    public int successCount;
    public int allocationLimit = 1;
    public final List<Reference<StreamAllocation>> allocations = new ArrayList();
    public long idleAtNanos = Long.MAX_VALUE;

    public static boolean safedk_Buffer_exhausted_f180324c33f79c7faaee9217c3eca567(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->exhausted()Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->exhausted()Z");
        boolean zExhausted = p0.exhausted();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->exhausted()Z");
        return zExhausted;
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

    public static Buffer safedk_BufferedSource_buffer_6c29597801b23c0bac97f94debf4678c(BufferedSource p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->buffer()Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->buffer()Lokio/hyprmx/Buffer;");
        Buffer buffer = p0.buffer();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->buffer()Lokio/hyprmx/Buffer;");
        return buffer;
    }

    public static boolean safedk_BufferedSource_exhausted_33ebfa0f110bd4a9ad5e97fcb7bc6025(BufferedSource p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->exhausted()Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->exhausted()Z");
        boolean zExhausted = p0.exhausted();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->exhausted()Z");
        return zExhausted;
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

    public static void safedk_Source_close_caef1b495d0cc55b4aa22e3f6c31d3cd(Source p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Source;->close()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Source;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lokio/hyprmx/Source;->close()V");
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

    public RealConnection(ConnectionPool connectionPool, Route route) {
        this.a = connectionPool;
        this.b = route;
    }

    public static RealConnection testConnection(ConnectionPool connectionPool, Route route, Socket socket, long idleAtNanos) {
        RealConnection realConnection = new RealConnection(connectionPool, route);
        realConnection.d = socket;
        realConnection.idleAtNanos = idleAtNanos;
        return realConnection;
    }

    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0285  */
    /* JADX WARN: Code duplicated, block: B:96:0x0288 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00ff: IF  (r6 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) != (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:80:0x027b (LINE:176), block:B:35:0x00ff */
    public final void connect(int connectTimeout, int readTimeout, int writeTimeout, boolean connectionRetryEnabled, Call call, EventListener eventListener) throws Throwable {
        RouteException routeException;
        Throwable th;
        AssertionError e;
        String selectedProtocol;
        Protocol protocol;
        if (this.f != null) {
            throw new IllegalStateException("already connected");
        }
        RouteException routeException2 = null;
        List<ConnectionSpec> listConnectionSpecs = this.b.address().connectionSpecs();
        ConnectionSpecSelector connectionSpecSelector = new ConnectionSpecSelector(listConnectionSpecs);
        if (this.b.address().sslSocketFactory() == null) {
            if (!listConnectionSpecs.contains(ConnectionSpec.CLEARTEXT)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strHost = this.b.address().url().host();
            if (!Platform.get().isCleartextTrafficPermitted(strHost)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + strHost + " not permitted by network security policy"));
            }
        }
        do {
            try {
                if (this.b.requiresTunnel()) {
                    a(connectTimeout, readTimeout, writeTimeout, call, eventListener);
                    if (this.c != null) {
                    }
                    if (!this.b.requiresTunnel() && this.c == null) {
                        throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
                    }
                    if (this.g != null) {
                        synchronized (this.a) {
                            this.allocationLimit = this.g.maxConcurrentStreams();
                        }
                        return;
                    }
                    return;
                }
                a(connectTimeout, readTimeout, call, eventListener);
                if (this.b.address().sslSocketFactory() == null) {
                    this.f = Protocol.HTTP_1_1;
                    this.d = this.c;
                } else {
                    eventListener.secureConnectStart(call);
                    Address address = this.b.address();
                    SSLSocket sSLSocket = null;
                    try {
                        try {
                            SSLSocket sSLSocket2 = (SSLSocket) address.sslSocketFactory().createSocket(this.c, address.url().host(), address.url().port(), true);
                            try {
                                ConnectionSpec connectionSpecConfigureSecureSocket = connectionSpecSelector.configureSecureSocket(sSLSocket2);
                                if (connectionSpecConfigureSecureSocket.supportsTlsExtensions()) {
                                    Platform.get().configureTlsExtensions(sSLSocket2, address.url().host(), address.protocols());
                                }
                                sSLSocket2.startHandshake();
                                Handshake handshake = Handshake.get(sSLSocket2.getSession());
                                if (!address.hostnameVerifier().verify(address.url().host(), sSLSocket2.getSession())) {
                                    X509Certificate x509Certificate = (X509Certificate) handshake.peerCertificates().get(0);
                                    throw new SSLPeerUnverifiedException("Hostname " + address.url().host() + " not verified:\n    certificate: " + CertificatePinner.pin(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + OkHostnameVerifier.allSubjectAltNames(x509Certificate));
                                }
                                address.certificatePinner().check(address.url().host(), handshake.peerCertificates());
                                if (connectionSpecConfigureSecureSocket.supportsTlsExtensions()) {
                                    selectedProtocol = Platform.get().getSelectedProtocol(sSLSocket2);
                                } else {
                                    selectedProtocol = null;
                                }
                                this.d = sSLSocket2;
                                this.h = safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(safedk_Okio_source_207eba52fcb72e086c75a56ee0bdfb20(this.d));
                                this.i = safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(safedk_Okio_sink_55bcc64b804643e2bfbd34a94b8731c9(this.d));
                                this.e = handshake;
                                if (selectedProtocol != null) {
                                    protocol = Protocol.get(selectedProtocol);
                                } else {
                                    protocol = Protocol.HTTP_1_1;
                                }
                                this.f = protocol;
                                if (sSLSocket2 != null) {
                                    Platform.get().afterHandshake(sSLSocket2);
                                }
                                eventListener.secureConnectEnd(call, this.e);
                                if (this.f == Protocol.HTTP_2) {
                                    this.d.setSoTimeout(0);
                                    this.g = new Http2Connection.Builder(true).socket(this.d, this.b.address().url().host(), this.h, this.i).listener(this).build();
                                    this.g.start();
                                }
                            } catch (AssertionError e2) {
                                e = e2;
                                if (!Util.isAndroidGetsocknameError(e)) {
                                    throw e;
                                }
                                throw new IOException(e);
                            } catch (Throwable th2) {
                                th = th2;
                                sSLSocket = sSLSocket2;
                                if (sSLSocket != null) {
                                    Platform.get().afterHandshake(sSLSocket);
                                }
                                Util.closeQuietly((Socket) sSLSocket);
                                throw th;
                            }
                        } catch (AssertionError e3) {
                            e = e3;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                eventListener.connectEnd(call, this.b.socketAddress(), this.b.proxy(), this.f);
                if (!this.b.requiresTunnel()) {
                }
                if (this.g != null) {
                    synchronized (this.a) {
                        this.allocationLimit = this.g.maxConcurrentStreams();
                        return;
                    }
                }
                return;
            } catch (IOException e4) {
                Util.closeQuietly(this.d);
                Util.closeQuietly(this.c);
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                eventListener.connectFailed(call, this.b.socketAddress(), this.b.proxy(), null, e4);
                if (routeException == null) {
                    routeException2 = new RouteException(e4);
                } else {
                    routeException.addConnectException(e4);
                    routeException2 = routeException;
                }
                if (!connectionRetryEnabled) {
                    throw routeException2;
                }
            }
        } while (connectionSpecSelector.connectionFailed(e4));
        throw routeException2;
    }

    private void a(int i, int i2, Call call, EventListener eventListener) throws IOException {
        Socket socketSocketFactoryCreateSocket;
        Proxy proxy = this.b.proxy();
        Address address = this.b.address();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) {
            socketSocketFactoryCreateSocket = OkHttpNetworkBridge.socketFactoryCreateSocket(address.socketFactory());
        } else {
            socketSocketFactoryCreateSocket = OkHttpNetworkBridge.socketCtor(proxy);
        }
        this.c = socketSocketFactoryCreateSocket;
        eventListener.connectStart(call, this.b.socketAddress(), proxy);
        this.c.setSoTimeout(i2);
        try {
            Platform.get().connectSocket(this.c, this.b.socketAddress(), i);
            try {
                this.h = safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(safedk_Okio_source_207eba52fcb72e086c75a56ee0bdfb20(this.c));
                this.i = safedk_Okio_buffer_841ef3520e875ab5420879bc7a959e7e(safedk_Okio_sink_55bcc64b804643e2bfbd34a94b8731c9(this.c));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.socketAddress());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final boolean isEligible(Address address, @Nullable Route route) {
        if (this.allocations.size() >= this.allocationLimit || this.noNewStreams || !Internal.instance.equalsNonHost(this.b.address(), address)) {
            return false;
        }
        if (address.url().host().equals(route().address().url().host())) {
            return true;
        }
        if (this.g == null || route == null || route.proxy().type() != Proxy.Type.DIRECT || this.b.proxy().type() != Proxy.Type.DIRECT || !this.b.socketAddress().equals(route.socketAddress()) || route.address().hostnameVerifier() != OkHostnameVerifier.INSTANCE || !supportsUrl(address.url())) {
            return false;
        }
        try {
            address.certificatePinner().check(address.url().host(), handshake().peerCertificates());
            return true;
        } catch (SSLPeerUnverifiedException e) {
            return false;
        }
    }

    public final boolean supportsUrl(HttpUrl url) {
        if (url.port() != this.b.address().url().port()) {
            return false;
        }
        if (url.host().equals(this.b.address().url().host())) {
            return true;
        }
        return this.e != null && OkHostnameVerifier.INSTANCE.verify(url.host(), (X509Certificate) this.e.peerCertificates().get(0));
    }

    public final HttpCodec newCodec(OkHttpClient client, Interceptor.Chain chain, StreamAllocation streamAllocation) throws SocketException {
        if (this.g != null) {
            return new Http2Codec(client, chain, streamAllocation, this.g);
        }
        this.d.setSoTimeout(chain.readTimeoutMillis());
        safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(this.h), chain.readTimeoutMillis(), TimeUnit.MILLISECONDS);
        safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(safedk_BufferedSink_timeout_5814e980f985ffbdec9c8110a4a049f9(this.i), chain.writeTimeoutMillis(), TimeUnit.MILLISECONDS);
        return new Http1Codec(client, streamAllocation, this.h, this.i);
    }

    public final RealWebSocket.Streams newWebSocketStreams(final StreamAllocation streamAllocation) {
        return new RealWebSocket.Streams(this.h, this.i) { // from class: okhttp3.hyprmx.internal.connection.RealConnection.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                streamAllocation.streamFinished(true, streamAllocation.codec(), -1L, null);
            }
        };
    }

    @Override // okhttp3.hyprmx.Connection
    public final Route route() {
        return this.b;
    }

    public final void cancel() {
        Util.closeQuietly(this.c);
    }

    @Override // okhttp3.hyprmx.Connection
    public final Socket socket() {
        return this.d;
    }

    public final boolean isHealthy(boolean doExtensiveChecks) {
        if (this.d.isClosed() || this.d.isInputShutdown() || this.d.isOutputShutdown()) {
            return false;
        }
        if (this.g != null) {
            return !this.g.isShutdown();
        }
        if (!doExtensiveChecks) {
            return true;
        }
        try {
            int soTimeout = this.d.getSoTimeout();
            try {
                this.d.setSoTimeout(1);
                if (safedk_BufferedSource_exhausted_33ebfa0f110bd4a9ad5e97fcb7bc6025(this.h)) {
                    this.d.setSoTimeout(soTimeout);
                    return false;
                }
                this.d.setSoTimeout(soTimeout);
                return true;
            } catch (Throwable th) {
                this.d.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException e) {
            return true;
        } catch (IOException e2) {
            return false;
        }
    }

    @Override // okhttp3.hyprmx.internal.http2.Http2Connection.Listener
    public final void onStream(Http2Stream stream) throws IOException {
        stream.close(ErrorCode.REFUSED_STREAM);
    }

    @Override // okhttp3.hyprmx.internal.http2.Http2Connection.Listener
    public final void onSettings(Http2Connection connection) {
        synchronized (this.a) {
            this.allocationLimit = connection.maxConcurrentStreams();
        }
    }

    @Override // okhttp3.hyprmx.Connection
    public final Handshake handshake() {
        return this.e;
    }

    public final boolean isMultiplexed() {
        return this.g != null;
    }

    @Override // okhttp3.hyprmx.Connection
    public final Protocol protocol() {
        return this.f;
    }

    public final String toString() {
        return "Connection{" + this.b.address().url().host() + ":" + this.b.address().url().port() + ", proxy=" + this.b.proxy() + " hostAddress=" + this.b.socketAddress() + " cipherSuite=" + (this.e != null ? this.e.cipherSuite() : "none") + " protocol=" + this.f + '}';
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00fd A[LOOP:0: B:3:0x0044->B:21:0x00fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0149 A[SYNTHETIC] */
    private void a(int i, int i2, int i3, Call call, EventListener eventListener) throws IOException {
        Response responseBuild;
        Request requestBuild = new Request.Builder().url(this.b.address().url()).header("Host", Util.hostHeader(this.b.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header(Values.USER_AGENT, Version.userAgent()).build();
        HttpUrl httpUrlUrl = requestBuild.url();
        int i4 = 0;
        while (true) {
            int i5 = i4;
            if (i5 < 21) {
                a(i, i2, call, eventListener);
                String str = "CONNECT " + Util.hostHeader(httpUrlUrl, true) + " HTTP/1.1";
                do {
                    Http1Codec http1Codec = new Http1Codec(null, null, this.h, this.i);
                    safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(safedk_BufferedSource_timeout_e617977c1ba998ec5cf6fc8eaf8071d8(this.h), i2, TimeUnit.MILLISECONDS);
                    safedk_Timeout_timeout_a557c6802fc6d5dfbf44c219e9ca8a76(safedk_BufferedSink_timeout_5814e980f985ffbdec9c8110a4a049f9(this.i), i3, TimeUnit.MILLISECONDS);
                    http1Codec.writeRequest(requestBuild.headers(), str);
                    http1Codec.finishRequest();
                    responseBuild = http1Codec.readResponseHeaders(false).request(requestBuild).build();
                    long jContentLength = HttpHeaders.contentLength(responseBuild);
                    if (jContentLength == -1) {
                        jContentLength = 0;
                    }
                    Source sourceNewFixedLengthSource = http1Codec.newFixedLengthSource(jContentLength);
                    Util.skipAll(sourceNewFixedLengthSource, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
                    safedk_Source_close_caef1b495d0cc55b4aa22e3f6c31d3cd(sourceNewFixedLengthSource);
                    switch (responseBuild.code()) {
                        case 200:
                            if (!safedk_Buffer_exhausted_f180324c33f79c7faaee9217c3eca567(safedk_BufferedSource_buffer_6c29597801b23c0bac97f94debf4678c(this.h)) || !safedk_Buffer_exhausted_f180324c33f79c7faaee9217c3eca567(safedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e(this.i))) {
                                throw new IOException("TLS tunnel buffered too many bytes!");
                            }
                            requestBuild = null;
                            if (requestBuild != null) {
                                Util.closeQuietly(this.c);
                                this.c = null;
                                this.i = null;
                                this.h = null;
                                eventListener.connectEnd(call, this.b.socketAddress(), this.b.proxy(), null);
                                i4 = i5 + 1;
                            } else {
                                return;
                            }
                            break;
                            break;
                        case IronSourceConstants.BANNER_AD_READY_RESULT /* 407 */:
                            requestBuild = this.b.address().proxyAuthenticator().authenticate(this.b, responseBuild);
                            if (requestBuild == null) {
                                throw new IOException("Failed to authenticate with proxy");
                            }
                            break;
                        default:
                            throw new IOException("Unexpected response code for CONNECT: " + responseBuild.code());
                    }
                } while (!"close".equalsIgnoreCase(responseBuild.header("Connection")));
                if (requestBuild != null) {
                    Util.closeQuietly(this.c);
                    this.c = null;
                    this.i = null;
                    this.h = null;
                    eventListener.connectEnd(call, this.b.socketAddress(), this.b.proxy(), null);
                    i4 = i5 + 1;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
