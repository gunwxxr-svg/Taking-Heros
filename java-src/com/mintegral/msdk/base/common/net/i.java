package com.mintegral.msdk.base.common.net;

import android.os.Build;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.security.KeyStore;
import java.util.Locale;
import org.apache.http.HttpHost;
import org.apache.http.HttpVersion;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;

/* JADX INFO: compiled from: CommonPPHttpClient.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends DefaultHttpClient {
    private j a;
    private RuntimeException b;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: CommonPPHttpClient.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {
        public static final int a = 0;
        public static final int b = 0;
        private static final /* synthetic */ int[] c = null;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/net/i$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/i$a;-><clinit>()V");
                safedk_i$a_clinit_c0ee9160dc6035855a800a4763e19bb0();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/i$a;-><clinit>()V");
            }
        }

        static void safedk_i$a_clinit_c0ee9160dc6035855a800a4763e19bb0() {
            a = 1;
            b = 2;
            c = new int[]{a, b};
        }
    }

    public i(String str, int i, j jVar) {
        this(a(str), i, jVar);
    }

    private i(int i, int i2, j jVar) {
        this.b = new IllegalStateException("QihooHttpClient created and never closed");
        HttpParams params = getParams();
        this.a = jVar;
        if (!TextUtils.isEmpty(this.a.b)) {
            params.setParameter("http.route.default-proxy", new HttpHost(this.a.b, Integer.parseInt(this.a.c)));
        }
        params.setParameter("http.connection.timeout", Integer.valueOf(i2));
        params.setParameter("http.socket.timeout", Integer.valueOf(i2));
        params.setParameter("http.socket.buffer-size", 8192);
        params.setParameter("http.protocol.allow-circular-redirects", false);
        try {
            HttpProtocolParams.setVersion(params, HttpVersion.HTTP_1_1);
            HttpProtocolParams.setContentCharset(params, "UTF-8");
            setHttpRequestRetryHandler(new DefaultHttpRequestRetryHandler(0, false));
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.d("PPHttpClient", "setversion deprecated");
        }
        if (!TextUtils.isEmpty(null)) {
            HttpProtocolParams.setUserAgent(params, null);
        }
        if (i != a.a && i == a.b) {
            try {
                KeyStore.getInstance(KeyStore.getDefaultType()).load(null, null);
                SchemeRegistry schemeRegistry = getConnectionManager().getSchemeRegistry();
                if (Build.VERSION.SDK_INT < 8) {
                    com.mintegral.msdk.base.utils.h.a("PPHttpClient", "system api level lower than API 8 FROYO");
                    schemeRegistry.register(new Scheme("https", SSLSocketFactory.getSocketFactory(), 443));
                } else {
                    schemeRegistry.register(new Scheme("https", SSLSocketFactory.getSocketFactory(), 443));
                }
            } catch (Exception e) {
                com.mintegral.msdk.base.utils.h.c("PPHttpClient", "Exception", e);
            }
        }
    }

    protected final void finalize() throws Throwable {
        super.finalize();
        if (this.b != null) {
            com.mintegral.msdk.base.utils.h.c("PPHttpClient", "Leak found", this.b);
        }
    }

    public final void a() {
        if (this.b != null) {
            try {
                getConnectionManager().shutdown();
            } catch (Throwable th) {
                th.getStackTrace();
            }
            this.b = null;
        }
    }

    @Override // org.apache.http.impl.client.DefaultHttpClient, org.apache.http.impl.client.AbstractHttpClient
    protected final HttpParams createHttpParams() {
        HttpParams httpParamsCreateHttpParams = null;
        try {
            httpParamsCreateHttpParams = super.createHttpParams();
            HttpProtocolParams.setUseExpectContinue(httpParamsCreateHttpParams, false);
            return httpParamsCreateHttpParams;
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.d("PPHttpClient", "createHttpParams  failed");
            return httpParamsCreateHttpParams;
        }
    }

    public static int a(String str) {
        return str.toLowerCase(Locale.US).startsWith("https") ? a.b : a.a;
    }
}
