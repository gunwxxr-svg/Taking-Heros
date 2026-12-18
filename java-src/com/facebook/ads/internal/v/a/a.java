package com.facebook.ads.internal.v.a;

import android.os.Build;
import android.support.annotation.AnyThread;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
@WorkerThread
public class a {
    private static int[] f;
    private static final String g = null;
    private static InterfaceC0054a j;
    private boolean k;
    private Set<String> l;
    private Set<String> m;
    protected final d b = new e();
    protected r c = new g();
    protected int d = 2000;
    protected int e = 8000;
    private int h = 3;
    private Map<String, String> i = new TreeMap();
    protected final q a = new f() { // from class: com.facebook.ads.internal.v.a.a.1
    };

    /* JADX INFO: renamed from: com.facebook.ads.internal.v.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    public interface InterfaceC0054a {
        @WorkerThread
        Map<String, String> a();
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/v/a/a;-><clinit>()V");
            safedk_a_clinit_2bee518a4061f3094e435a00120e3924();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/v/a/a;-><clinit>()V");
        }
    }

    @AnyThread
    public a() {
    }

    public static synchronized void a(InterfaceC0054a interfaceC0054a) {
        j = interfaceC0054a;
    }

    static void safedk_a_clinit_2bee518a4061f3094e435a00120e3924() {
        f = new int[20];
        g = a.class.getSimpleName();
        if (Build.VERSION.SDK_INT < 8) {
            System.setProperty("http.keepAlive", "false");
        }
        if (Build.VERSION.SDK_INT <= 8 || CookieHandler.getDefault() != null) {
            return;
        }
        CookieHandler.setDefault(new CookieManager());
    }

    protected int a(int i) {
        return f[i + 2] * 1000;
    }

    protected int a(HttpURLConnection httpURLConnection, byte[] bArr) {
        OutputStream outputStreamA = null;
        try {
            outputStreamA = this.a.a(httpURLConnection);
            if (outputStreamA != null) {
                this.a.a(outputStreamA, bArr);
            }
            return FacebookAudienceNetworkNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
        } finally {
            if (outputStreamA != null) {
                try {
                    outputStreamA.close();
                } catch (Exception e) {
                }
            }
        }
    }

    @AnyThread
    public a a(String str, String str2) {
        this.i.put(str, str2);
        return this;
    }

    public n a(l lVar) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (int i = 0; i < this.h; i++) {
            try {
                c(a(i));
                if (this.c.a()) {
                    this.c.a((i + 1) + "of" + this.h + ", trying " + lVar.a());
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                n nVarA = a(lVar.a(), lVar.b(), lVar.c(), lVar.d());
                if (nVarA != null) {
                    return nVarA;
                }
            } catch (m e) {
                if (a(e, jCurrentTimeMillis) && i < this.h - 1) {
                    continue;
                } else {
                    if (!this.a.a(e) || i >= this.h - 1) {
                        throw e;
                    }
                    try {
                        Thread.sleep(this.d);
                    } catch (InterruptedException e2) {
                        throw e;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:129:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    protected n a(String str, j jVar, String str2, byte[] bArr) throws Throwable {
        Throwable th;
        n nVar;
        HttpURLConnection httpURLConnectionA;
        Exception exc;
        n nVar2 = null;
        try {
            try {
                this.k = false;
                httpURLConnectionA = a(str);
                try {
                    a(httpURLConnectionA, jVar, str2);
                    for (String str3 : this.i.keySet()) {
                        httpURLConnectionA.setRequestProperty(str3, this.i.get(str3));
                    }
                    synchronized (a.class) {
                        if (j != null) {
                            Map<String, String> mapA = j.a();
                            for (String str4 : mapA.keySet()) {
                                httpURLConnectionA.setRequestProperty(str4, mapA.get(str4));
                            }
                        }
                    }
                    if (this.c.a()) {
                        this.c.a(httpURLConnectionA, bArr);
                    }
                    FacebookAudienceNetworkNetworkBridge.urlConnectionConnect(httpURLConnectionA);
                    this.k = true;
                    boolean z = (this.m == null || this.m.isEmpty()) ? false : true;
                    boolean z2 = (this.l == null || this.l.isEmpty()) ? false : true;
                    if ((httpURLConnectionA instanceof HttpsURLConnection) && (z || z2)) {
                        try {
                            o.a((HttpsURLConnection) httpURLConnectionA, this.m, this.l);
                        } catch (Exception e) {
                            Log.e(g, "Unable to validate SSL certificates.", e);
                        }
                    }
                    if (httpURLConnectionA.getDoOutput() && bArr != null) {
                        a(httpURLConnectionA, bArr);
                    }
                    n nVarA = httpURLConnectionA.getDoInput() ? a(httpURLConnectionA) : new n(httpURLConnectionA, null);
                    if (this.c.a()) {
                        this.c.a(nVarA);
                    }
                    if (httpURLConnectionA == null) {
                        return nVarA;
                    }
                    FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                    return nVarA;
                } catch (Exception e2) {
                    exc = e2;
                    try {
                        try {
                            n nVarB = b(httpURLConnectionA);
                            if (nVarB != null) {
                                try {
                                    if (nVarB.a() > 0) {
                                        if (this.c.a()) {
                                            this.c.a(nVarB);
                                        }
                                        if (httpURLConnectionA == null) {
                                            return nVarB;
                                        }
                                        FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                                        return nVarB;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    nVar = nVarB;
                                    if (this.c.a()) {
                                        this.c.a(nVar);
                                    }
                                    if (httpURLConnectionA != null) {
                                        throw th;
                                    }
                                    FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                                    throw th;
                                }
                            }
                            throw new m(exc, nVarB);
                        } catch (Exception e3) {
                            exc.printStackTrace();
                            if (0 == 0 || nVar2.a() <= 0) {
                                throw new m(exc, null);
                            }
                            if (this.c.a()) {
                                this.c.a((n) null);
                            }
                            if (httpURLConnectionA != null) {
                                FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                            }
                            return null;
                        }
                    } catch (Throwable th3) {
                        if (0 == 0 || nVar2.a() <= 0) {
                            throw new m(exc, null);
                        }
                        if (this.c.a()) {
                            this.c.a((n) null);
                        }
                        if (httpURLConnectionA != null) {
                            FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                        }
                        return null;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                nVar = null;
            }
        } catch (Exception e4) {
            exc = e4;
            httpURLConnectionA = null;
        } catch (Throwable th5) {
            th = th5;
            nVar = null;
            httpURLConnectionA = null;
            if (this.c.a()) {
                this.c.a(nVar);
            }
            if (httpURLConnectionA != null) {
                throw th;
            }
            FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
            throw th;
        }
    }

    public n a(String str, p pVar) {
        return b(new i(str, pVar));
    }

    public n a(String str, String str2, byte[] bArr) {
        return b(new k(str, null, str2, bArr));
    }

    protected n a(HttpURLConnection httpURLConnection) throws Throwable {
        InputStream inputStreamB;
        byte[] bArrA = null;
        try {
            inputStreamB = this.a.b(httpURLConnection);
            if (inputStreamB != null) {
                try {
                    bArrA = this.a.a(inputStreamB);
                } catch (Throwable th) {
                    th = th;
                    if (inputStreamB != null) {
                        try {
                            inputStreamB.close();
                        } catch (Exception e) {
                        }
                    }
                    throw th;
                }
            }
            n nVar = new n(httpURLConnection, bArrA);
            if (inputStreamB != null) {
                try {
                    inputStreamB.close();
                } catch (Exception e2) {
                }
            }
            return nVar;
        } catch (Throwable th2) {
            th = th2;
            inputStreamB = null;
        }
    }

    public p a() {
        return new p();
    }

    protected HttpURLConnection a(String str) {
        try {
            new URL(str);
            return this.a.a(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(str + " is not a valid URL", e);
        }
    }

    protected void a(l lVar, b bVar) {
        this.b.a(this, bVar).a(lVar);
    }

    public void a(String str, p pVar, b bVar) {
        a(new i(str, pVar), bVar);
    }

    protected void a(HttpURLConnection httpURLConnection, j jVar, String str) {
        httpURLConnection.setConnectTimeout(this.d);
        httpURLConnection.setReadTimeout(this.e);
        this.a.a(httpURLConnection, jVar, str);
    }

    @AnyThread
    public void a(Set<String> set) {
        this.m = set;
    }

    protected boolean a(Throwable th, long j2) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - j2) + 10;
        if (this.c.a()) {
            this.c.a("ELAPSED TIME = " + jCurrentTimeMillis + ", CT = " + this.d + ", RT = " + this.e);
        }
        if (this.k) {
            return jCurrentTimeMillis >= ((long) this.e);
        }
        return jCurrentTimeMillis >= ((long) this.d);
    }

    public n b(l lVar) {
        try {
            return a(lVar.a(), lVar.b(), lVar.c(), lVar.d());
        } catch (m e) {
            this.a.a(e);
            return null;
        } catch (Exception e2) {
            this.a.a(new m(e2, null));
            return null;
        }
    }

    public n b(String str, p pVar) {
        return b(new k(str, pVar));
    }

    protected n b(HttpURLConnection httpURLConnection) throws Throwable {
        InputStream errorStream;
        byte[] bArrA = null;
        try {
            errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                try {
                    bArrA = this.a.a(errorStream);
                } catch (Throwable th) {
                    th = th;
                    if (errorStream != null) {
                        try {
                            errorStream.close();
                        } catch (Exception e) {
                        }
                    }
                    throw th;
                }
            }
            n nVar = new n(httpURLConnection, bArrA);
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (Exception e2) {
                }
            }
            return nVar;
        } catch (Throwable th2) {
            th = th2;
            errorStream = null;
        }
    }

    public void b() {
        this.i.clear();
    }

    @AnyThread
    public void b(int i) {
        if (i < 1 || i > 18) {
            throw new IllegalArgumentException("Maximum retries must be between 1 and 18");
        }
        this.h = i;
    }

    public void b(String str, p pVar, b bVar) {
        a(new k(str, pVar), bVar);
    }

    @AnyThread
    public void b(Set<String> set) {
        this.l = set;
    }

    @AnyThread
    public void c(int i) {
        this.d = i;
    }

    @AnyThread
    public void d(int i) {
        this.e = i;
    }
}
