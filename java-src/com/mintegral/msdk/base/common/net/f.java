package com.mintegral.msdk.base.common.net;

import android.content.Context;
import android.text.TextUtils;
import com.mopub.common.Constants;
import com.outfit7.funnetworks.util.RESTClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.ConnectException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.protocol.HttpContext;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonHttpRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends com.mintegral.msdk.base.common.e.a {
    private int a;
    private HttpRequestBase b;
    private g c;
    private k d;
    private Object e = new Object();
    private Thread f;
    private boolean g;
    private h k;
    private WeakReference<Context> l;

    f(Context context, HttpRequestBase httpRequestBase, g gVar, int i, int i2, int i3, boolean z) {
        this.l = new WeakReference<>(context);
        this.k = h.a(context.getApplicationContext());
        this.k.a();
        this.b = httpRequestBase;
        this.c = gVar;
        this.a = i;
        this.d = new k(i2, i3);
        this.g = z;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:140:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:142:0x0308  */
    /* JADX WARN: Code duplicated, block: B:145:0x0317  */
    /* JADX WARN: Code duplicated, block: B:146:0x031d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0327  */
    /* JADX WARN: Code duplicated, block: B:166:0x035b  */
    /* JADX WARN: Code duplicated, block: B:203:0x02a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0044 A[SYNTHETIC] */
    private d e() throws Throwable {
        i iVar;
        boolean z;
        int i;
        HttpResponse httpResponseExecute;
        Header[] headers;
        a aVar = new a();
        long jNanoTime = System.nanoTime();
        this.f = Thread.currentThread();
        d dVar = new d();
        if (!f()) {
            dVar.a = -2;
            return dVar;
        }
        if (this.l.get() != null) {
            this.c.b();
        }
        com.mintegral.msdk.base.utils.h.a("CommonHttpRequest", "request is started");
        this.d.a();
        int i2 = 0;
        Object objB = null;
        boolean z2 = true;
        long jNanoTime2 = jNanoTime;
        while (z2) {
            i2 = 1;
            try {
                iVar = new i(this.b.getURI().toString(), this.a, this.k.c());
                try {
                    try {
                        try {
                            aVar.a = this.b.getURI().toString();
                            iVar.addRequestInterceptor(new b(this, (byte) 0));
                            iVar.addResponseInterceptor(new c(this, (byte) 0));
                            try {
                                httpResponseExecute = iVar.execute(this.b);
                            } catch (Throwable th) {
                                httpResponseExecute = null;
                            }
                            if (!this.k.b() || httpResponseExecute == null) {
                                i2 = 7;
                                z2 = false;
                                iVar.a();
                                if (!z2 && objB != null) {
                                    break;
                                }
                                if (z2 && f() && this.l.get() != null) {
                                    this.c.b(i2);
                                } else if (this.l.get() == null) {
                                    this.c.b(5);
                                }
                            } else {
                                if (!f()) {
                                    dVar.a = -2;
                                    iVar.a();
                                    if (z2 && objB != null) {
                                        break;
                                    }
                                    if (!z2 && f() && this.l.get() != null) {
                                        this.c.b(1);
                                    } else if (this.l.get() == null) {
                                        this.c.b(5);
                                    }
                                    return dVar;
                                }
                                int statusCode = httpResponseExecute.getStatusLine().getStatusCode();
                                aVar.b = (System.nanoTime() - jNanoTime2) / 1000000;
                                jNanoTime2 = System.nanoTime();
                                com.mintegral.msdk.base.utils.h.a("CommonHttpRequest", "request status code " + statusCode);
                                if (statusCode == 200 || statusCode == 206) {
                                    Header[] allHeaders = httpResponseExecute.getAllHeaders();
                                    HttpEntity entity = httpResponseExecute.getEntity();
                                    if (entity != null) {
                                        dVar.b = allHeaders;
                                        try {
                                            objB = this.c.b(entity);
                                        } catch (Exception e) {
                                        }
                                        aVar.c = entity.getContentLength();
                                        if (aVar.c < 0 && (headers = httpResponseExecute.getHeaders("Content-Length")) != null && headers.length > 0) {
                                            Header header = headers[0];
                                            String value = header.getValue();
                                            if (!TextUtils.isEmpty(value) && value.matches("[0-9]+")) {
                                                try {
                                                    aVar.c = Integer.parseInt(header.getValue());
                                                } catch (Exception e2) {
                                                }
                                            }
                                        }
                                    } else {
                                        objB = null;
                                    }
                                    aVar.d = (System.nanoTime() - jNanoTime2) / 1000000;
                                    aVar.e = (System.nanoTime() - jNanoTime) / 1000000;
                                    if (objB == null) {
                                        i2 = 8;
                                        z2 = false;
                                    } else if (this.l.get() != null) {
                                        this.c.a(allHeaders, objB);
                                    } else {
                                        this.c.b(5);
                                    }
                                    iVar.a();
                                    if (!z2) {
                                    }
                                    if (z2) {
                                    }
                                    if (this.l.get() == null) {
                                        this.c.b(5);
                                    }
                                } else {
                                    try {
                                        throw new ConnectException();
                                    } catch (Exception e3) {
                                        e = e3;
                                        i = 8;
                                        try {
                                            k.a aVarA = this.d.a(e);
                                            i2 = aVarA.a;
                                            boolean z3 = aVarA.b;
                                            if (z3) {
                                                z2 = z3;
                                            } else {
                                                try {
                                                    if (this.g && i.a(this.b.getURI().toString()) == i.a.b && i2 == 6) {
                                                        this.b.setURI(URI.create(Constants.HTTP + this.b.getURI().toString().substring(5)));
                                                        z2 = true;
                                                    } else {
                                                        z2 = z3;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    z = z3;
                                                    if (iVar != null) {
                                                        iVar.a();
                                                    }
                                                    if (z || objB == null) {
                                                        if (z && f() && this.l.get() != null) {
                                                            this.c.b(i2);
                                                        } else if (this.l.get() == null) {
                                                            this.c.b(5);
                                                        }
                                                        throw th;
                                                    }
                                                }
                                            }
                                            if (z2 && f() && this.l.get() != null) {
                                                this.c.a(aVarA.c, e);
                                            }
                                            if (iVar != null) {
                                                iVar.a();
                                            }
                                            if (z2 && objB != null) {
                                                if (!f()) {
                                                    dVar.a = -2;
                                                    return dVar;
                                                }
                                                if (this.l.get() != null) {
                                                    this.c.c();
                                                }
                                                com.mintegral.msdk.base.utils.h.a("CommonHttpRequest", "request is finished");
                                                dVar.a = i2;
                                                dVar.c = objB;
                                                return dVar;
                                            }
                                            if (!z2 && f() && this.l.get() != null) {
                                                this.c.b(i2);
                                            } else if (this.l.get() == null) {
                                                this.c.b(5);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z = z2;
                                            i2 = i;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        z = z2;
                                        i2 = 8;
                                        if (iVar != null) {
                                            iVar.a();
                                        }
                                        if (z) {
                                        }
                                        if (z) {
                                            if (this.l.get() == null) {
                                                this.c.b(5);
                                            }
                                        } else if (this.l.get() == null) {
                                            this.c.b(5);
                                        }
                                        throw th;
                                    }
                                }
                            }
                        } catch (OutOfMemoryError e4) {
                            i2 = 5;
                            z2 = false;
                            if (iVar != null) {
                                iVar.a();
                            }
                            if (f() && this.l.get() != null) {
                                this.c.b(5);
                            } else if (this.l.get() == null) {
                                this.c.b(5);
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        z = z2;
                    }
                } catch (Exception e5) {
                    e = e5;
                    i = 1;
                }
            } catch (Exception e6) {
                e = e6;
                iVar = null;
                i = 1;
            } catch (OutOfMemoryError e7) {
                iVar = null;
            } catch (Throwable th6) {
                th = th6;
                iVar = null;
                z = z2;
            }
        }
        if (!f()) {
            dVar.a = -2;
            return dVar;
        }
        if (this.l.get() != null) {
            this.c.c();
        }
        com.mintegral.msdk.base.utils.h.a("CommonHttpRequest", "request is finished");
        dVar.a = i2;
        dVar.c = objB;
        return dVar;
    }

    private boolean f() {
        synchronized (this.e) {
            while (this.i == com.mintegral.msdk.base.common.e.a.EnumC0110a.c) {
                try {
                    this.e.wait();
                } catch (InterruptedException e) {
                }
            }
        }
        return this.i == com.mintegral.msdk.base.common.e.a.EnumC0110a.b;
    }

    /* JADX INFO: compiled from: CommonHttpRequest.java */
    /* JADX INFO: loaded from: classes3.dex */
    private class b implements HttpRequestInterceptor {
        private b() {
        }

        /* synthetic */ b(f fVar, byte b) {
            this();
        }

        @Override // org.apache.http.HttpRequestInterceptor
        public final void process(HttpRequest httpRequest, HttpContext httpContext) {
            if (!httpRequest.containsHeader("Accept-Encoding")) {
                httpRequest.addHeader("Accept-Encoding", RESTClient.GZIP);
            }
        }
    }

    /* JADX INFO: compiled from: CommonHttpRequest.java */
    /* JADX INFO: loaded from: classes3.dex */
    private class c implements HttpResponseInterceptor {
        private c() {
        }

        /* synthetic */ c(f fVar, byte b) {
            this();
        }

        @Override // org.apache.http.HttpResponseInterceptor
        public final void process(HttpResponse httpResponse, HttpContext httpContext) {
            Header contentEncoding;
            HttpEntity entity = httpResponse.getEntity();
            if (entity != null && (contentEncoding = entity.getContentEncoding()) != null) {
                HeaderElement[] elements = contentEncoding.getElements();
                for (HeaderElement headerElement : elements) {
                    if (headerElement.getName().equalsIgnoreCase(RESTClient.GZIP)) {
                        httpResponse.setEntity(new a(entity));
                        return;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: CommonHttpRequest.java */
        private class a extends HttpEntityWrapper {
            public a(HttpEntity httpEntity) {
                super(httpEntity);
            }

            @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
            public final InputStream getContent() throws IOException {
                return new GZIPInputStream(this.wrappedEntity.getContent());
            }

            @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
            public final long getContentLength() {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: CommonHttpRequest.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class d {
        int a;
        Header[] b;
        Object c;

        d() {
        }
    }

    @Override // com.mintegral.msdk.base.common.e.a
    public final void a() throws Throwable {
        try {
            e();
        } catch (Exception e) {
            com.mintegral.msdk.base.utils.h.c("CommonHttpRequest", "unknow exception", e);
        }
    }

    @Override // com.mintegral.msdk.base.common.e.a
    public final void b() {
        com.mintegral.msdk.base.utils.h.a("CommonHttpRequest", "request is canceled");
        if (this.l.get() != null) {
            this.c.d();
        }
        if (this.f != null) {
            this.f.interrupt();
        }
        synchronized (this.e) {
            this.e.notifyAll();
        }
    }

    /* JADX INFO: compiled from: CommonHttpRequest.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        private static final SimpleDateFormat f = null;
        String a = "";
        long b = 0;
        long c = 0;
        long d = 0;
        long e = 0;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/net/f$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/f$a;-><clinit>()V");
                safedk_f$a_clinit_e64827bcda66b1c3664187e1cd65e5f7();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/f$a;-><clinit>()V");
            }
        }

        static void safedk_f$a_clinit_e64827bcda66b1c3664187e1cd65e5f7() {
            f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        }

        public final String toString() {
            try {
                if (!TextUtils.isEmpty(this.a)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", this.a);
                    jSONObject.put("first_data_cost", this.b);
                    jSONObject.put("total_data", this.c);
                    jSONObject.put("read_cost", this.d);
                    jSONObject.put("total_cost", this.e);
                    jSONObject.put("record_time", f.format(Calendar.getInstance().getTime()));
                    return jSONObject.toString();
                }
            } catch (Exception e) {
            }
            return super.toString();
        }
    }
}
