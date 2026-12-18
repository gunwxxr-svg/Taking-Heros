package com.facebook.ads.internal.s;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.UiThread;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.v.a.n;
import com.facebook.ads.internal.v.a.p;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    private static final String a = null;
    private final a b;
    private final ConnectivityManager d;
    private final com.facebook.ads.internal.v.a.a e;
    private final long g;
    private final long h;
    private final Context i;
    private volatile boolean l;
    private int m;
    private long n;
    private final Runnable j = new Runnable() { // from class: com.facebook.ads.internal.s.b.1
        @Override // java.lang.Runnable
        public void run() {
            b.a(b.this);
            if (b.this.n > 0) {
                try {
                    Thread.sleep(b.this.n);
                } catch (InterruptedException e) {
                }
            }
            b.this.c();
        }
    };
    private final Runnable k = new Runnable() { // from class: com.facebook.ads.internal.s.b.2
        @Override // java.lang.Runnable
        public void run() {
            b.this.l = false;
            if (b.this.c.getQueue().isEmpty()) {
                FacebookAudienceNetworkThreadBridge.executorExecute(b.this.c, b.this.j);
            }
        }
    };
    private final ThreadPoolExecutor c = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    private final Handler f = new Handler(Looper.getMainLooper());

    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        JSONObject a();

        boolean a(JSONArray jSONArray);

        void b();

        void b(JSONArray jSONArray);

        void c();

        boolean d();
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/s/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/s/b;-><clinit>()V");
            safedk_b_clinit_ae61fe5d3fd6a2ad3b3eb94158c2349b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/s/b;-><clinit>()V");
        }
    }

    @UiThread
    b(Context context, a aVar) {
        this.b = aVar;
        this.i = context;
        this.d = (ConnectivityManager) context.getSystemService("connectivity");
        this.e = com.facebook.ads.internal.w.e.d.b(context);
        this.g = com.facebook.ads.internal.r.a.v(context);
        this.h = com.facebook.ads.internal.r.a.w(context);
    }

    static /* synthetic */ int a(b bVar) {
        int i = bVar.m + 1;
        bVar.m = i;
        return i;
    }

    private void a(long j) {
        this.f.postDelayed(this.k, j);
    }

    private void d() {
        if (this.m >= 5) {
            e();
            b();
        } else {
            if (this.m == 1) {
                this.n = 2000L;
            } else {
                this.n *= 2;
            }
            a();
        }
    }

    private void e() {
        this.m = 0;
        this.n = 0L;
        if (this.c.getQueue().size() == 0) {
            this.b.b();
        }
    }

    static void safedk_b_clinit_ae61fe5d3fd6a2ad3b3eb94158c2349b() {
        a = b.class.getSimpleName();
    }

    void a() {
        this.l = true;
        this.f.removeCallbacks(this.k);
        a(this.g);
    }

    void b() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.f.removeCallbacks(this.k);
        a(this.h);
    }

    @WorkerThread
    void c() {
        try {
            NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = FacebookAudienceNetworkNetworkBridge.connectivityManagerGetActiveNetworkInfo(this.d);
            if (networkInfoConnectivityManagerGetActiveNetworkInfo == null || !FacebookAudienceNetworkNetworkBridge.networkInfoIsConnectedOrConnecting(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
                a(this.h);
                return;
            }
            JSONObject jSONObjectA = this.b.a();
            if (jSONObjectA == null) {
                e();
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("attempt", String.valueOf(this.m));
            jSONObjectA.put("data", jSONObject);
            p pVar = new p();
            pVar.put("payload", jSONObjectA.toString());
            com.facebook.ads.internal.v.a.a aVar = this.e;
            Context context = this.i;
            String urlPrefix = AdInternalSettings.getUrlPrefix();
            String strReplace = TextUtils.isEmpty(urlPrefix) ? "https://www.facebook.com/adnw_logging/" : String.format(Locale.US, "https://www.%s.facebook.com/adnw_logging/", urlPrefix);
            String strM = com.facebook.ads.internal.r.a.M(context);
            if (!TextUtils.isEmpty(strM)) {
                strReplace = strReplace.replace("www", strM);
            }
            n nVarB = aVar.b(strReplace, pVar);
            String strE = nVarB != null ? nVarB.e() : null;
            if (TextUtils.isEmpty(strE)) {
                if (jSONObjectA.has("events")) {
                    this.b.b(jSONObjectA.getJSONArray("events"));
                }
                d();
                return;
            }
            if (nVarB.a() == 200) {
                if (!this.b.a(new JSONArray(strE))) {
                    d();
                    return;
                } else if (this.b.d()) {
                    d();
                    return;
                } else {
                    e();
                    return;
                }
            }
            if (nVarB.a() == 413 && com.facebook.ads.internal.r.a.J(this.i)) {
                this.b.c();
                e();
            } else {
                if (jSONObjectA.has("events")) {
                    this.b.b(jSONObjectA.getJSONArray("events"));
                }
                d();
            }
        } catch (Exception e) {
            d();
        }
    }
}
