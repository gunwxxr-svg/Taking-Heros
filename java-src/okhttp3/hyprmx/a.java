package okhttp3.hyprmx;

import android.support.v4.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.hyprmx.internal.NamedRunnable;
import okhttp3.hyprmx.internal.cache.CacheInterceptor;
import okhttp3.hyprmx.internal.connection.ConnectInterceptor;
import okhttp3.hyprmx.internal.http.BridgeInterceptor;
import okhttp3.hyprmx.internal.http.CallServerInterceptor;
import okhttp3.hyprmx.internal.http.RealInterceptorChain;
import okhttp3.hyprmx.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.hyprmx.internal.platform.Platform;

/* JADX INFO: loaded from: classes4.dex */
final class a implements Call {
    final OkHttpClient a;
    final RetryAndFollowUpInterceptor b;
    final Request c;
    final boolean d;
    private EventListener e;
    private boolean f;

    private a(OkHttpClient okHttpClient, Request request, boolean z) {
        this.a = okHttpClient;
        this.c = request;
        this.d = z;
        this.b = new RetryAndFollowUpInterceptor(okHttpClient, z);
    }

    static a a(OkHttpClient okHttpClient, Request request, boolean z) {
        a aVar = new a(okHttpClient, request, z);
        aVar.e = okHttpClient.eventListenerFactory().create(aVar);
        return aVar;
    }

    @Override // okhttp3.hyprmx.Call
    public final Request request() {
        return this.c;
    }

    @Override // okhttp3.hyprmx.Call
    public final Response execute() throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f = true;
        }
        c();
        this.e.callStart(this);
        try {
            try {
                this.a.dispatcher().a(this);
                Response responseB = b();
                if (responseB == null) {
                    throw new IOException("Canceled");
                }
                this.a.dispatcher().b(this);
                return responseB;
            } catch (IOException e) {
                this.e.callFailed(this, e);
                throw e;
            }
        } catch (Throwable th) {
            this.a.dispatcher().b(this);
            throw th;
        }
        this.a.dispatcher().b(this);
        throw th;
    }

    private void c() {
        this.b.setCallStackTrace(Platform.get().getStackTraceForCloseable("response.body().close()"));
    }

    @Override // okhttp3.hyprmx.Call
    public final void enqueue(Callback responseCallback) {
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f = true;
        }
        c();
        this.e.callStart(this);
        this.a.dispatcher().a(new C0324a(responseCallback));
    }

    @Override // okhttp3.hyprmx.Call
    public final void cancel() {
        this.b.cancel();
    }

    @Override // okhttp3.hyprmx.Call
    public final synchronized boolean isExecuted() {
        return this.f;
    }

    @Override // okhttp3.hyprmx.Call
    public final boolean isCanceled() {
        return this.b.isCanceled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // okhttp3.hyprmx.Call
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a mo2011clone() {
        return a(this.a, this.c, this.d);
    }

    /* JADX INFO: renamed from: okhttp3.hyprmx.a$a, reason: collision with other inner class name */
    final class C0324a extends NamedRunnable {
        private final Callback c;

        C0324a(Callback callback) {
            super("OkHttp %s", a.this.a());
            this.c = callback;
        }

        final String a() {
            return a.this.c.url().host();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // okhttp3.hyprmx.internal.NamedRunnable
        public final void execute() {
            boolean z = true;
            try {
                try {
                    Response responseB = a.this.b();
                    try {
                        if (a.this.b.isCanceled()) {
                            this.c.onFailure(a.this, new IOException("Canceled"));
                        } else {
                            this.c.onResponse(a.this, responseB);
                        }
                    } catch (IOException e) {
                        e = e;
                        if (!z) {
                            a.this.e.callFailed(a.this, e);
                            this.c.onFailure(a.this, e);
                        } else {
                            Platform platform = Platform.get();
                            StringBuilder sb = new StringBuilder("Callback failure for ");
                            a aVar = a.this;
                            platform.log(4, sb.append((aVar.isCanceled() ? "canceled " : "") + (aVar.d ? "web socket" : NotificationCompat.CATEGORY_CALL) + " to " + aVar.a()).toString(), e);
                        }
                    }
                } finally {
                    a.this.a.dispatcher().b(this);
                }
            } catch (IOException e2) {
                e = e2;
                z = false;
            }
        }
    }

    final String a() {
        return this.c.url().redact();
    }

    final Response b() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a.interceptors());
        arrayList.add(this.b);
        arrayList.add(new BridgeInterceptor(this.a.cookieJar()));
        OkHttpClient okHttpClient = this.a;
        arrayList.add(new CacheInterceptor(okHttpClient.l != null ? okHttpClient.l.a : okHttpClient.m));
        arrayList.add(new ConnectInterceptor(this.a));
        if (!this.d) {
            arrayList.addAll(this.a.networkInterceptors());
        }
        arrayList.add(new CallServerInterceptor(this.d));
        return new RealInterceptorChain(arrayList, null, null, null, 0, this.c, this, this.e, this.a.connectTimeoutMillis(), this.a.readTimeoutMillis(), this.a.writeTimeoutMillis()).proceed(this.c);
    }
}
