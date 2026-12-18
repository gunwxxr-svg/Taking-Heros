package okhttp3.hyprmx.internal.http;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.internal.c;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.hyprmx.Address;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.CertificatePinner;
import okhttp3.hyprmx.EventListener;
import okhttp3.hyprmx.HttpUrl;
import okhttp3.hyprmx.Interceptor;
import okhttp3.hyprmx.OkHttpClient;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.Route;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.connection.RealConnection;
import okhttp3.hyprmx.internal.connection.RouteException;
import okhttp3.hyprmx.internal.connection.StreamAllocation;
import okhttp3.hyprmx.internal.http2.ConnectionShutdownException;

/* JADX INFO: loaded from: classes2.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {
    private final OkHttpClient a;
    private final boolean b;
    private StreamAllocation c;
    private Object d;
    private volatile boolean e;

    public RetryAndFollowUpInterceptor(OkHttpClient client, boolean forWebSocket) {
        this.a = client;
        this.b = forWebSocket;
    }

    public final void cancel() {
        this.e = true;
        StreamAllocation streamAllocation = this.c;
        if (streamAllocation != null) {
            streamAllocation.cancel();
        }
    }

    public final boolean isCanceled() {
        return this.e;
    }

    public final void setCallStackTrace(Object callStackTrace) {
        this.d = callStackTrace;
    }

    public final StreamAllocation streamAllocation() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0224  */
    /* JADX WARN: Code duplicated, block: B:108:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:98:0x0203  */
    @Override // okhttp3.hyprmx.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Request request;
        String strHeader;
        HttpUrl httpUrlResolve;
        Proxy proxy;
        int i;
        Request request2 = chain.request();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Call call = realInterceptorChain.call();
        EventListener eventListener = realInterceptorChain.eventListener();
        this.c = new StreamAllocation(this.a.connectionPool(), a(request2.url()), call, eventListener, this.d);
        Response response = null;
        int i2 = 0;
        Request request3 = request2;
        while (!this.e) {
            try {
                try {
                    Response responseProceed = realInterceptorChain.proceed(request3, this.c, null, null);
                    if (response != null) {
                        responseProceed = responseProceed.newBuilder().priorResponse(response.newBuilder().body(null).build()).build();
                    }
                    if (responseProceed != null) {
                        RealConnection realConnectionConnection = this.c.connection();
                        Route route = realConnectionConnection != null ? realConnectionConnection.route() : null;
                        int iCode = responseProceed.code();
                        String strMethod = responseProceed.request().method();
                        switch (iCode) {
                            case 307:
                            case 308:
                                if (!strMethod.equals(Values.GET) && !strMethod.equals("HEAD")) {
                                    request = null;
                                }
                                if (request == null) {
                                    if (!this.b) {
                                        this.c.release();
                                    }
                                    return responseProceed;
                                }
                                Util.closeQuietly(responseProceed.body());
                                i = i2 + 1;
                                if (i > 20) {
                                    this.c.release();
                                    throw new ProtocolException("Too many follow-up requests: " + i);
                                }
                                if (request.body() instanceof UnrepeatableRequestBody) {
                                    this.c.release();
                                    throw new HttpRetryException("Cannot retry streamed HTTP body", responseProceed.code());
                                }
                                if (!a(responseProceed, request.url())) {
                                    this.c.release();
                                    this.c = new StreamAllocation(this.a.connectionPool(), a(request.url()), call, eventListener, this.d);
                                } else if (this.c.codec() != null) {
                                    throw new IllegalStateException("Closing the body of " + responseProceed + " didn't close its backing stream. Bad interceptor?");
                                }
                                response = responseProceed;
                                i2 = i;
                                request3 = request;
                                break;
                            case c.a /* 300 */:
                            case 301:
                            case IronSourceConstants.OFFERWALL_AVAILABLE /* 302 */:
                            case 303:
                                if (!this.a.followRedirects() || (strHeader = responseProceed.header("Location")) == null || (httpUrlResolve = responseProceed.request().url().resolve(strHeader)) == null) {
                                    request = null;
                                } else if (httpUrlResolve.scheme().equals(responseProceed.request().url().scheme()) || this.a.followSslRedirects()) {
                                    Request.Builder builderNewBuilder = responseProceed.request().newBuilder();
                                    if (HttpMethod.permitsRequestBody(strMethod)) {
                                        boolean zRedirectsWithBody = HttpMethod.redirectsWithBody(strMethod);
                                        if (HttpMethod.redirectsToGet(strMethod)) {
                                            builderNewBuilder.method(Values.GET, null);
                                        } else {
                                            builderNewBuilder.method(strMethod, zRedirectsWithBody ? responseProceed.request().body() : null);
                                        }
                                        if (!zRedirectsWithBody) {
                                            builderNewBuilder.removeHeader("Transfer-Encoding");
                                            builderNewBuilder.removeHeader("Content-Length");
                                            builderNewBuilder.removeHeader("Content-Type");
                                        }
                                    }
                                    if (!a(responseProceed, httpUrlResolve)) {
                                        builderNewBuilder.removeHeader("Authorization");
                                    }
                                    request = builderNewBuilder.url(httpUrlResolve).build();
                                } else {
                                    request = null;
                                }
                                if (request == null) {
                                    if (!this.b) {
                                        this.c.release();
                                    }
                                    return responseProceed;
                                }
                                Util.closeQuietly(responseProceed.body());
                                i = i2 + 1;
                                if (i > 20) {
                                    this.c.release();
                                    throw new ProtocolException("Too many follow-up requests: " + i);
                                }
                                if (request.body() instanceof UnrepeatableRequestBody) {
                                    this.c.release();
                                    throw new HttpRetryException("Cannot retry streamed HTTP body", responseProceed.code());
                                }
                                if (!a(responseProceed, request.url())) {
                                    this.c.release();
                                    this.c = new StreamAllocation(this.a.connectionPool(), a(request.url()), call, eventListener, this.d);
                                } else if (this.c.codec() != null) {
                                    throw new IllegalStateException("Closing the body of " + responseProceed + " didn't close its backing stream. Bad interceptor?");
                                }
                                response = responseProceed;
                                i2 = i;
                                request3 = request;
                                break;
                                break;
                            case 401:
                                request = this.a.authenticator().authenticate(route, responseProceed);
                                if (request == null) {
                                    if (!this.b) {
                                        this.c.release();
                                    }
                                    return responseProceed;
                                }
                                Util.closeQuietly(responseProceed.body());
                                i = i2 + 1;
                                if (i > 20) {
                                    this.c.release();
                                    throw new ProtocolException("Too many follow-up requests: " + i);
                                }
                                if (request.body() instanceof UnrepeatableRequestBody) {
                                    this.c.release();
                                    throw new HttpRetryException("Cannot retry streamed HTTP body", responseProceed.code());
                                }
                                if (!a(responseProceed, request.url())) {
                                    this.c.release();
                                    this.c = new StreamAllocation(this.a.connectionPool(), a(request.url()), call, eventListener, this.d);
                                } else if (this.c.codec() != null) {
                                    throw new IllegalStateException("Closing the body of " + responseProceed + " didn't close its backing stream. Bad interceptor?");
                                }
                                response = responseProceed;
                                i2 = i;
                                request3 = request;
                                break;
                                break;
                            case IronSourceConstants.BANNER_AD_READY_RESULT /* 407 */:
                                if (route != null) {
                                    proxy = route.proxy();
                                } else {
                                    proxy = this.a.proxy();
                                }
                                if (proxy.type() != Proxy.Type.HTTP) {
                                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                                }
                                request = this.a.proxyAuthenticator().authenticate(route, responseProceed);
                                if (request == null) {
                                    if (!this.b) {
                                        this.c.release();
                                    }
                                    return responseProceed;
                                }
                                Util.closeQuietly(responseProceed.body());
                                i = i2 + 1;
                                if (i > 20) {
                                    this.c.release();
                                    throw new ProtocolException("Too many follow-up requests: " + i);
                                }
                                if (request.body() instanceof UnrepeatableRequestBody) {
                                    this.c.release();
                                    throw new HttpRetryException("Cannot retry streamed HTTP body", responseProceed.code());
                                }
                                if (!a(responseProceed, request.url())) {
                                    this.c.release();
                                    this.c = new StreamAllocation(this.a.connectionPool(), a(request.url()), call, eventListener, this.d);
                                } else if (this.c.codec() != null) {
                                    throw new IllegalStateException("Closing the body of " + responseProceed + " didn't close its backing stream. Bad interceptor?");
                                }
                                response = responseProceed;
                                i2 = i;
                                request3 = request;
                                break;
                                break;
                            case IronSourceConstants.BANNER_AD_CLICKED /* 408 */:
                                if (!this.a.retryOnConnectionFailure() || (responseProceed.request().body() instanceof UnrepeatableRequestBody)) {
                                    request = null;
                                } else {
                                    request = (responseProceed.priorResponse() == null || responseProceed.priorResponse().code() != 408) ? responseProceed.request() : null;
                                }
                                if (request == null) {
                                    if (!this.b) {
                                        this.c.release();
                                    }
                                    return responseProceed;
                                }
                                Util.closeQuietly(responseProceed.body());
                                i = i2 + 1;
                                if (i > 20) {
                                    this.c.release();
                                    throw new ProtocolException("Too many follow-up requests: " + i);
                                }
                                if (request.body() instanceof UnrepeatableRequestBody) {
                                    this.c.release();
                                    throw new HttpRetryException("Cannot retry streamed HTTP body", responseProceed.code());
                                }
                                if (!a(responseProceed, request.url())) {
                                    this.c.release();
                                    this.c = new StreamAllocation(this.a.connectionPool(), a(request.url()), call, eventListener, this.d);
                                } else if (this.c.codec() != null) {
                                    throw new IllegalStateException("Closing the body of " + responseProceed + " didn't close its backing stream. Bad interceptor?");
                                }
                                response = responseProceed;
                                i2 = i;
                                request3 = request;
                                break;
                                break;
                            default:
                                request = null;
                                if (request == null) {
                                    if (!this.b) {
                                        this.c.release();
                                    }
                                    return responseProceed;
                                }
                                Util.closeQuietly(responseProceed.body());
                                i = i2 + 1;
                                if (i > 20) {
                                    this.c.release();
                                    throw new ProtocolException("Too many follow-up requests: " + i);
                                }
                                if (request.body() instanceof UnrepeatableRequestBody) {
                                    this.c.release();
                                    throw new HttpRetryException("Cannot retry streamed HTTP body", responseProceed.code());
                                }
                                if (!a(responseProceed, request.url())) {
                                    this.c.release();
                                    this.c = new StreamAllocation(this.a.connectionPool(), a(request.url()), call, eventListener, this.d);
                                } else if (this.c.codec() != null) {
                                    throw new IllegalStateException("Closing the body of " + responseProceed + " didn't close its backing stream. Bad interceptor?");
                                }
                                response = responseProceed;
                                i2 = i;
                                request3 = request;
                                break;
                                break;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } catch (IOException e) {
                    if (!a(e, !(e instanceof ConnectionShutdownException), request3)) {
                        throw e;
                    }
                } catch (RouteException e2) {
                    if (!a(e2.getLastConnectException(), false, request3)) {
                        throw e2.getLastConnectException();
                    }
                }
            } catch (Throwable th) {
                this.c.streamFailed(null);
                this.c.release();
                throw th;
            }
        }
        this.c.release();
        throw new IOException("Canceled");
    }

    private Address a(HttpUrl httpUrl) {
        CertificatePinner certificatePinner;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sslSocketFactory;
        if (httpUrl.isHttps()) {
            sslSocketFactory = this.a.sslSocketFactory();
            hostnameVerifier = this.a.hostnameVerifier();
            certificatePinner = this.a.certificatePinner();
        } else {
            certificatePinner = null;
            hostnameVerifier = null;
            sslSocketFactory = null;
        }
        return new Address(httpUrl.host(), httpUrl.port(), this.a.dns(), this.a.socketFactory(), sslSocketFactory, hostnameVerifier, certificatePinner, this.a.proxyAuthenticator(), this.a.proxy(), this.a.protocols(), this.a.connectionSpecs(), this.a.proxySelector());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004b  */
    private boolean a(IOException iOException, boolean z, Request request) {
        boolean z2;
        this.c.streamFailed(iOException);
        if (!this.a.retryOnConnectionFailure()) {
            return false;
        }
        if (z && (request.body() instanceof UnrepeatableRequestBody)) {
            return false;
        }
        if (iOException instanceof ProtocolException) {
            z2 = false;
        } else if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || z) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            z2 = false;
        } else {
            z2 = true;
        }
        return z2 && this.c.hasMoreRoutes();
    }

    private static boolean a(Response response, HttpUrl httpUrl) {
        HttpUrl httpUrlUrl = response.request().url();
        return httpUrlUrl.host().equals(httpUrl.host()) && httpUrlUrl.port() == httpUrl.port() && httpUrlUrl.scheme().equals(httpUrl.scheme());
    }
}
