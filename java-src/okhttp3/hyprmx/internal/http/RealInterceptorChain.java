package okhttp3.hyprmx.internal.http;

import com.my.target.be;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.Connection;
import okhttp3.hyprmx.EventListener;
import okhttp3.hyprmx.Interceptor;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.connection.RealConnection;
import okhttp3.hyprmx.internal.connection.StreamAllocation;

/* JADX INFO: loaded from: classes2.dex */
public final class RealInterceptorChain implements Interceptor.Chain {
    private final List<Interceptor> a;
    private final StreamAllocation b;
    private final HttpCodec c;
    private final RealConnection d;
    private final int e;
    private final Request f;
    private final Call g;
    private final EventListener h;
    private final int i;
    private final int j;
    private final int k;
    private int l;

    public RealInterceptorChain(List<Interceptor> interceptors, StreamAllocation streamAllocation, HttpCodec httpCodec, RealConnection connection, int index, Request request, Call call, EventListener eventListener, int connectTimeout, int readTimeout, int writeTimeout) {
        this.a = interceptors;
        this.d = connection;
        this.b = streamAllocation;
        this.c = httpCodec;
        this.e = index;
        this.f = request;
        this.g = call;
        this.h = eventListener;
        this.i = connectTimeout;
        this.j = readTimeout;
        this.k = writeTimeout;
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final Connection connection() {
        return this.d;
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final int connectTimeoutMillis() {
        return this.i;
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final Interceptor.Chain withConnectTimeout(int timeout, TimeUnit unit) {
        return new RealInterceptorChain(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, Util.checkDuration(be.a.eD, timeout, unit), this.j, this.k);
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final int readTimeoutMillis() {
        return this.j;
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final Interceptor.Chain withReadTimeout(int timeout, TimeUnit unit) {
        return new RealInterceptorChain(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, Util.checkDuration(be.a.eD, timeout, unit), this.k);
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final int writeTimeoutMillis() {
        return this.k;
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final Interceptor.Chain withWriteTimeout(int timeout, TimeUnit unit) {
        return new RealInterceptorChain(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, Util.checkDuration(be.a.eD, timeout, unit));
    }

    public final StreamAllocation streamAllocation() {
        return this.b;
    }

    public final HttpCodec httpStream() {
        return this.c;
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final Call call() {
        return this.g;
    }

    public final EventListener eventListener() {
        return this.h;
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final Request request() {
        return this.f;
    }

    @Override // okhttp3.hyprmx.Interceptor.Chain
    public final Response proceed(Request request) throws IOException {
        return proceed(request, this.b, this.c, this.d);
    }

    public final Response proceed(Request request, StreamAllocation streamAllocation, HttpCodec httpCodec, RealConnection connection) throws IOException {
        if (this.e >= this.a.size()) {
            throw new AssertionError();
        }
        this.l++;
        if (this.c != null && !this.d.supportsUrl(request.url())) {
            throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must retain the same host and port");
        }
        if (this.c != null && this.l > 1) {
            throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must call proceed() exactly once");
        }
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.a, streamAllocation, httpCodec, connection, this.e + 1, request, this.g, this.h, this.i, this.j, this.k);
        Interceptor interceptor = this.a.get(this.e);
        Response responseIntercept = interceptor.intercept(realInterceptorChain);
        if (httpCodec != null && this.e + 1 < this.a.size() && realInterceptorChain.l != 1) {
            throw new IllegalStateException("network interceptor " + interceptor + " must call proceed() exactly once");
        }
        if (responseIntercept == null) {
            throw new NullPointerException("interceptor " + interceptor + " returned null");
        }
        if (responseIntercept.body() == null) {
            throw new IllegalStateException("interceptor " + interceptor + " returned a response with no body");
        }
        return responseIntercept;
    }
}
