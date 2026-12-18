package okhttp3.hyprmx;

import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.OkHttpThreadBridge;
import com.safedk.android.utils.Logger;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.hyprmx.internal.Internal;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.cache.InternalCache;
import okhttp3.hyprmx.internal.connection.RealConnection;
import okhttp3.hyprmx.internal.connection.RouteDatabase;
import okhttp3.hyprmx.internal.connection.StreamAllocation;
import okhttp3.hyprmx.internal.platform.Platform;
import okhttp3.hyprmx.internal.tls.CertificateChainCleaner;
import okhttp3.hyprmx.internal.tls.OkHostnameVerifier;
import okhttp3.hyprmx.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes.dex */
public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory {
    static final List<Protocol> a = null;
    static final List<ConnectionSpec> b = null;
    final int A;
    final int B;
    final int C;
    final Dispatcher c;

    @Nullable
    final Proxy d;
    final List<Protocol> e;
    final List<ConnectionSpec> f;
    final List<Interceptor> g;
    final List<Interceptor> h;
    final EventListener.Factory i;
    final ProxySelector j;
    final CookieJar k;

    @Nullable
    final Cache l;

    @Nullable
    final InternalCache m;
    final SocketFactory n;

    @Nullable
    final SSLSocketFactory o;

    @Nullable
    final CertificateChainCleaner p;
    final HostnameVerifier q;
    final CertificatePinner r;
    final Authenticator s;
    final Authenticator t;
    final ConnectionPool u;
    final Dns v;
    final boolean w;
    final boolean x;
    final boolean y;
    final int z;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/OkHttpClient;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/OkHttpClient;-><clinit>()V");
            safedk_OkHttpClient_clinit_85cfbaf09a0b6877a388598fe2426f10();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/OkHttpClient;-><clinit>()V");
        }
    }

    static void safedk_OkHttpClient_clinit_85cfbaf09a0b6877a388598fe2426f10() {
        a = Util.immutableList(Protocol.HTTP_2, Protocol.HTTP_1_1);
        b = Util.immutableList(ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT);
        Internal.instance = new Internal() { // from class: okhttp3.hyprmx.OkHttpClient.1
            @Override // okhttp3.hyprmx.internal.Internal
            public final void addLenient(Headers.Builder builder, String line) {
                builder.a(line);
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final void addLenient(Headers.Builder builder, String name, String value) {
                builder.a(name, value);
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final boolean equalsNonHost(Address a2, Address b2) {
                return a2.a(b2);
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final RouteDatabase routeDatabase(ConnectionPool connectionPool) {
                return connectionPool.e;
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final int code(Response.Builder responseBuilder) {
                return responseBuilder.c;
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final HttpUrl getHttpUrlChecked(String url) throws MalformedURLException, UnknownHostException {
                return HttpUrl.b(url);
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final StreamAllocation streamAllocation(Call call) {
                return ((a) call).b.streamAllocation();
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final Call newWebSocketCall(OkHttpClient client, Request originalRequest) {
                return a.a(client, originalRequest, true);
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final void setCache(Builder builder, InternalCache internalCache) {
                builder.k = internalCache;
                builder.j = null;
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final boolean connectionBecameIdle(ConnectionPool pool, RealConnection connection) {
                if (!ConnectionPool.g && !Thread.holdsLock(pool)) {
                    throw new AssertionError();
                }
                if (connection.noNewStreams || pool.b == 0) {
                    pool.d.remove(connection);
                    return true;
                }
                pool.notifyAll();
                return false;
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final RealConnection get(ConnectionPool pool, Address address, StreamAllocation streamAllocation, Route route) {
                if (!ConnectionPool.g && !Thread.holdsLock(pool)) {
                    throw new AssertionError();
                }
                for (RealConnection realConnection : pool.d) {
                    if (realConnection.isEligible(address, route)) {
                        streamAllocation.acquire(realConnection, true);
                        return realConnection;
                    }
                }
                return null;
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final Socket deduplicate(ConnectionPool pool, Address address, StreamAllocation streamAllocation) {
                if (!ConnectionPool.g && !Thread.holdsLock(pool)) {
                    throw new AssertionError();
                }
                for (RealConnection realConnection : pool.d) {
                    if (realConnection.isEligible(address, null) && realConnection.isMultiplexed() && realConnection != streamAllocation.connection()) {
                        return streamAllocation.releaseAndAcquire(realConnection);
                    }
                }
                return null;
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final void put(ConnectionPool pool, RealConnection connection) {
                if (!ConnectionPool.g && !Thread.holdsLock(pool)) {
                    throw new AssertionError();
                }
                if (!pool.f) {
                    pool.f = true;
                    OkHttpThreadBridge.executorExecute(ConnectionPool.a, pool.c);
                }
                pool.d.add(connection);
            }

            @Override // okhttp3.hyprmx.internal.Internal
            public final void apply(ConnectionSpec tlsConfiguration, SSLSocket sslSocket, boolean isFallback) {
                String[] enabledCipherSuites;
                String[] enabledProtocols;
                if (tlsConfiguration.c != null) {
                    enabledCipherSuites = Util.intersect(CipherSuite.a, sslSocket.getEnabledCipherSuites(), tlsConfiguration.c);
                } else {
                    enabledCipherSuites = sslSocket.getEnabledCipherSuites();
                }
                if (tlsConfiguration.d != null) {
                    enabledProtocols = Util.intersect(Util.NATURAL_ORDER, sslSocket.getEnabledProtocols(), tlsConfiguration.d);
                } else {
                    enabledProtocols = sslSocket.getEnabledProtocols();
                }
                String[] supportedCipherSuites = sslSocket.getSupportedCipherSuites();
                int iIndexOf = Util.indexOf(CipherSuite.a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
                if (isFallback && iIndexOf != -1) {
                    enabledCipherSuites = Util.concat(enabledCipherSuites, supportedCipherSuites[iIndexOf]);
                }
                ConnectionSpec connectionSpecBuild = new ConnectionSpec.Builder(tlsConfiguration).cipherSuites(enabledCipherSuites).tlsVersions(enabledProtocols).build();
                if (connectionSpecBuild.d != null) {
                    sslSocket.setEnabledProtocols(connectionSpecBuild.d);
                }
                if (connectionSpecBuild.c == null) {
                    return;
                }
                sslSocket.setEnabledCipherSuites(connectionSpecBuild.c);
            }
        };
    }

    public OkHttpClient() {
        this(new Builder());
    }

    OkHttpClient(Builder builder) {
        this.c = builder.a;
        this.d = builder.b;
        this.e = builder.c;
        this.f = builder.d;
        this.g = Util.immutableList(builder.e);
        this.h = Util.immutableList(builder.f);
        this.i = builder.g;
        this.j = builder.h;
        this.k = builder.i;
        this.l = builder.j;
        this.m = builder.k;
        this.n = builder.l;
        Iterator<ConnectionSpec> it = this.f.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z = z || it.next().isTls();
        }
        if (builder.m != null || !z) {
            this.o = builder.m;
            this.p = builder.n;
        } else {
            X509TrustManager x509TrustManagerA = a();
            this.o = a(x509TrustManagerA);
            this.p = CertificateChainCleaner.get(x509TrustManagerA);
        }
        this.q = builder.o;
        CertificatePinner certificatePinner = builder.p;
        CertificateChainCleaner certificateChainCleaner = this.p;
        this.r = Util.equal(certificatePinner.b, certificateChainCleaner) ? certificatePinner : new CertificatePinner(certificatePinner.a, certificateChainCleaner);
        this.s = builder.q;
        this.t = builder.r;
        this.u = builder.s;
        this.v = builder.t;
        this.w = builder.u;
        this.x = builder.v;
        this.y = builder.w;
        this.z = builder.x;
        this.A = builder.y;
        this.B = builder.z;
        this.C = builder.A;
        if (this.g.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.g);
        }
        if (this.h.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.h);
        }
    }

    private static X509TrustManager a() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            }
            return (X509TrustManager) trustManagers[0];
        } catch (GeneralSecurityException e) {
            throw Util.assertionError("No System TLS", e);
        }
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw Util.assertionError("No System TLS", e);
        }
    }

    public int connectTimeoutMillis() {
        return this.z;
    }

    public int readTimeoutMillis() {
        return this.A;
    }

    public int writeTimeoutMillis() {
        return this.B;
    }

    public int pingIntervalMillis() {
        return this.C;
    }

    public Proxy proxy() {
        return this.d;
    }

    public ProxySelector proxySelector() {
        return this.j;
    }

    public CookieJar cookieJar() {
        return this.k;
    }

    public Cache cache() {
        return this.l;
    }

    public Dns dns() {
        return this.v;
    }

    public SocketFactory socketFactory() {
        return this.n;
    }

    public SSLSocketFactory sslSocketFactory() {
        return this.o;
    }

    public HostnameVerifier hostnameVerifier() {
        return this.q;
    }

    public CertificatePinner certificatePinner() {
        return this.r;
    }

    public Authenticator authenticator() {
        return this.t;
    }

    public Authenticator proxyAuthenticator() {
        return this.s;
    }

    public ConnectionPool connectionPool() {
        return this.u;
    }

    public boolean followSslRedirects() {
        return this.w;
    }

    public boolean followRedirects() {
        return this.x;
    }

    public boolean retryOnConnectionFailure() {
        return this.y;
    }

    public Dispatcher dispatcher() {
        return this.c;
    }

    public List<Protocol> protocols() {
        return this.e;
    }

    public List<ConnectionSpec> connectionSpecs() {
        return this.f;
    }

    public List<Interceptor> interceptors() {
        return this.g;
    }

    public List<Interceptor> networkInterceptors() {
        return this.h;
    }

    public EventListener.Factory eventListenerFactory() {
        return this.i;
    }

    @Override // okhttp3.hyprmx.Call.Factory
    public Call newCall(Request request) {
        return a.a(this, request, false);
    }

    @Override // okhttp3.hyprmx.WebSocket.Factory
    public WebSocket newWebSocket(Request request, WebSocketListener listener) {
        RealWebSocket realWebSocket = new RealWebSocket(request, listener, new Random());
        realWebSocket.connect(this);
        return realWebSocket;
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public static final class Builder {
        int A;
        Dispatcher a;

        @Nullable
        Proxy b;
        List<Protocol> c;
        List<ConnectionSpec> d;
        final List<Interceptor> e;
        final List<Interceptor> f;
        EventListener.Factory g;
        ProxySelector h;
        CookieJar i;

        @Nullable
        Cache j;

        @Nullable
        InternalCache k;
        SocketFactory l;

        @Nullable
        SSLSocketFactory m;

        @Nullable
        CertificateChainCleaner n;
        HostnameVerifier o;
        CertificatePinner p;
        Authenticator q;
        Authenticator r;
        ConnectionPool s;
        Dns t;
        boolean u;
        boolean v;
        boolean w;
        int x;
        int y;
        int z;

        public Builder() {
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.a = new Dispatcher();
            this.c = OkHttpClient.a;
            this.d = OkHttpClient.b;
            this.g = EventListener.a(EventListener.NONE);
            this.h = ProxySelector.getDefault();
            this.i = CookieJar.NO_COOKIES;
            this.l = SocketFactory.getDefault();
            this.o = OkHostnameVerifier.INSTANCE;
            this.p = CertificatePinner.DEFAULT;
            this.q = Authenticator.NONE;
            this.r = Authenticator.NONE;
            this.s = new ConnectionPool();
            this.t = Dns.SYSTEM;
            this.u = true;
            this.v = true;
            this.w = true;
            this.x = 10000;
            this.y = 10000;
            this.z = 10000;
            this.A = 0;
        }

        Builder(OkHttpClient okHttpClient) {
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.a = okHttpClient.c;
            this.b = okHttpClient.d;
            this.c = okHttpClient.e;
            this.d = okHttpClient.f;
            this.e.addAll(okHttpClient.g);
            this.f.addAll(okHttpClient.h);
            this.g = okHttpClient.i;
            this.h = okHttpClient.j;
            this.i = okHttpClient.k;
            this.k = okHttpClient.m;
            this.j = okHttpClient.l;
            this.l = okHttpClient.n;
            this.m = okHttpClient.o;
            this.n = okHttpClient.p;
            this.o = okHttpClient.q;
            this.p = okHttpClient.r;
            this.q = okHttpClient.s;
            this.r = okHttpClient.t;
            this.s = okHttpClient.u;
            this.t = okHttpClient.v;
            this.u = okHttpClient.w;
            this.v = okHttpClient.x;
            this.w = okHttpClient.y;
            this.x = okHttpClient.z;
            this.y = okHttpClient.A;
            this.z = okHttpClient.B;
            this.A = okHttpClient.C;
        }

        public final Builder connectTimeout(long timeout, TimeUnit unit) {
            this.x = Util.checkDuration(be.a.eD, timeout, unit);
            return this;
        }

        public final Builder readTimeout(long timeout, TimeUnit unit) {
            this.y = Util.checkDuration(be.a.eD, timeout, unit);
            return this;
        }

        public final Builder writeTimeout(long timeout, TimeUnit unit) {
            this.z = Util.checkDuration(be.a.eD, timeout, unit);
            return this;
        }

        public final Builder pingInterval(long interval, TimeUnit unit) {
            this.A = Util.checkDuration("interval", interval, unit);
            return this;
        }

        public final Builder proxy(@Nullable Proxy proxy) {
            this.b = proxy;
            return this;
        }

        public final Builder proxySelector(ProxySelector proxySelector) {
            this.h = proxySelector;
            return this;
        }

        public final Builder cookieJar(CookieJar cookieJar) {
            if (cookieJar == null) {
                throw new NullPointerException("cookieJar == null");
            }
            this.i = cookieJar;
            return this;
        }

        public final Builder cache(@Nullable Cache cache) {
            this.j = cache;
            this.k = null;
            return this;
        }

        public final Builder dns(Dns dns) {
            if (dns == null) {
                throw new NullPointerException("dns == null");
            }
            this.t = dns;
            return this;
        }

        public final Builder socketFactory(SocketFactory socketFactory) {
            if (socketFactory == null) {
                throw new NullPointerException("socketFactory == null");
            }
            this.l = socketFactory;
            return this;
        }

        public final Builder sslSocketFactory(SSLSocketFactory sslSocketFactory) {
            if (sslSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            X509TrustManager x509TrustManagerTrustManager = Platform.get().trustManager(sslSocketFactory);
            if (x509TrustManagerTrustManager == null) {
                throw new IllegalStateException("Unable to extract the trust manager on " + Platform.get() + ", sslSocketFactory is " + sslSocketFactory.getClass());
            }
            this.m = sslSocketFactory;
            this.n = CertificateChainCleaner.get(x509TrustManagerTrustManager);
            return this;
        }

        public final Builder sslSocketFactory(SSLSocketFactory sslSocketFactory, X509TrustManager trustManager) {
            if (sslSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            if (trustManager == null) {
                throw new NullPointerException("trustManager == null");
            }
            this.m = sslSocketFactory;
            this.n = CertificateChainCleaner.get(trustManager);
            return this;
        }

        public final Builder hostnameVerifier(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier == null) {
                throw new NullPointerException("hostnameVerifier == null");
            }
            this.o = hostnameVerifier;
            return this;
        }

        public final Builder certificatePinner(CertificatePinner certificatePinner) {
            if (certificatePinner == null) {
                throw new NullPointerException("certificatePinner == null");
            }
            this.p = certificatePinner;
            return this;
        }

        public final Builder authenticator(Authenticator authenticator) {
            if (authenticator == null) {
                throw new NullPointerException("authenticator == null");
            }
            this.r = authenticator;
            return this;
        }

        public final Builder proxyAuthenticator(Authenticator proxyAuthenticator) {
            if (proxyAuthenticator == null) {
                throw new NullPointerException("proxyAuthenticator == null");
            }
            this.q = proxyAuthenticator;
            return this;
        }

        public final Builder connectionPool(ConnectionPool connectionPool) {
            if (connectionPool == null) {
                throw new NullPointerException("connectionPool == null");
            }
            this.s = connectionPool;
            return this;
        }

        public final Builder followSslRedirects(boolean followProtocolRedirects) {
            this.u = followProtocolRedirects;
            return this;
        }

        public final Builder followRedirects(boolean followRedirects) {
            this.v = followRedirects;
            return this;
        }

        public final Builder retryOnConnectionFailure(boolean retryOnConnectionFailure) {
            this.w = retryOnConnectionFailure;
            return this;
        }

        public final Builder dispatcher(Dispatcher dispatcher) {
            if (dispatcher == null) {
                throw new IllegalArgumentException("dispatcher == null");
            }
            this.a = dispatcher;
            return this;
        }

        public final Builder protocols(List<Protocol> protocols) {
            List<Protocol> protocols2 = new ArrayList<>(protocols);
            if (!protocols2.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols doesn't contain http/1.1: " + protocols2);
            }
            if (protocols2.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + protocols2);
            }
            if (protocols2.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            protocols2.remove(Protocol.SPDY_3);
            this.c = Collections.unmodifiableList(protocols2);
            return this;
        }

        public final Builder connectionSpecs(List<ConnectionSpec> connectionSpecs) {
            this.d = Util.immutableList(connectionSpecs);
            return this;
        }

        public final List<Interceptor> interceptors() {
            return this.e;
        }

        public final Builder addInterceptor(Interceptor interceptor) {
            if (interceptor == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.e.add(interceptor);
            return this;
        }

        public final List<Interceptor> networkInterceptors() {
            return this.f;
        }

        public final Builder addNetworkInterceptor(Interceptor interceptor) {
            if (interceptor == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f.add(interceptor);
            return this;
        }

        public final Builder eventListener(EventListener eventListener) {
            if (eventListener == null) {
                throw new NullPointerException("eventListener == null");
            }
            this.g = EventListener.a(eventListener);
            return this;
        }

        public final Builder eventListenerFactory(EventListener.Factory eventListenerFactory) {
            if (eventListenerFactory == null) {
                throw new NullPointerException("eventListenerFactory == null");
            }
            this.g = eventListenerFactory;
            return this;
        }

        public final OkHttpClient build() {
            return new OkHttpClient(this);
        }
    }
}
