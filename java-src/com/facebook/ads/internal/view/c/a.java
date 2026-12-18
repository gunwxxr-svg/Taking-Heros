package com.facebook.ads.internal.view.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.util.Log;
import android.view.MotionEvent;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.w.b.k;
import com.facebook.ads.internal.w.b.w;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.facebook.ads.internal.w.e.a {
    private static final String a = null;
    private final WeakReference<b> b;
    private final AtomicBoolean c;
    private final AtomicBoolean d;
    private final Path e;
    private final RectF f;
    private final AtomicInteger g;
    private final AtomicReference<String> h;

    @Nullable
    private WeakReference<d> i;

    @Nullable
    private com.facebook.ads.internal.x.a j;
    private w k;
    private com.facebook.ads.internal.x.a.AbstractC0070a l;
    private boolean m;
    private boolean n;
    private float o;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes.dex */
    static class C0058a {
        private final String a = C0058a.class.getSimpleName();
        private final WeakReference<a> b;
        private final WeakReference<b> c;
        private final WeakReference<com.facebook.ads.internal.x.a> d;
        private final WeakReference<AtomicBoolean> e;
        private final WeakReference<AtomicBoolean> f;
        private final boolean g;

        C0058a(a aVar, b bVar, com.facebook.ads.internal.x.a aVar2, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, boolean z) {
            this.b = new WeakReference<>(aVar);
            this.c = new WeakReference<>(bVar);
            this.d = new WeakReference<>(aVar2);
            this.e = new WeakReference<>(atomicBoolean);
            this.f = new WeakReference<>(atomicBoolean2);
            this.g = z;
        }

        @JavascriptInterface
        public void alert(String str) {
            Log.e(this.a, str);
        }

        @JavascriptInterface
        public String getAnalogInfo() {
            return k.a(com.facebook.ads.internal.l.a.a());
        }

        @JavascriptInterface
        public void onMainAssetLoaded() {
            if (this.b.get() == null || this.e.get() == null || this.f.get() == null || !this.g || !this.f.get().get()) {
                return;
            }
            this.e.get().set(true);
            if (this.b.get().isShown()) {
                new Handler(Looper.getMainLooper()).post(new e(this.d));
            }
        }

        @JavascriptInterface
        public void onPageInitialized() {
            a aVar = this.b.get();
            if (aVar == null || aVar.c()) {
                return;
            }
            b bVar = this.c.get();
            if (bVar != null) {
                bVar.a();
            }
            if (this.g || !this.b.get().isShown()) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new e(this.d));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        void a();

        void a(int i);

        void a(int i, @Nullable String str);

        void a(String str, Map<String, String> map);

        void b();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class c implements b {
        @Override // com.facebook.ads.internal.view.c.a.b
        public void a() {
        }

        @Override // com.facebook.ads.internal.view.c.a.b
        public void a(int i) {
        }

        @Override // com.facebook.ads.internal.view.c.a.b
        public void a(int i, @Nullable String str) {
        }

        @Override // com.facebook.ads.internal.view.c.a.b
        public void a(String str, Map<String, String> map) {
        }

        @Override // com.facebook.ads.internal.view.c.a.b
        public void b() {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface d {
        void b();
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class e implements Runnable {
        private final WeakReference<com.facebook.ads.internal.x.a> a;

        e(com.facebook.ads.internal.x.a aVar) {
            this.a = new WeakReference<>(aVar);
        }

        e(WeakReference<com.facebook.ads.internal.x.a> weakReference) {
            this.a = weakReference;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.facebook.ads.internal.x.a aVar = this.a.get();
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class f extends WebChromeClient {
        f() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class g extends WebViewClient {
        private final Context a;
        private final WeakReference<b> b;
        private final WeakReference<com.facebook.ads.internal.x.a> c;
        private final WeakReference<w> d;
        private final WeakReference<AtomicBoolean> e;
        private final WeakReference<a> f;
        private final AtomicInteger g;
        private final AtomicReference<String> h;
        private boolean i = false;
        private Date j;

        g(Context context, WeakReference<b> weakReference, WeakReference<com.facebook.ads.internal.x.a> weakReference2, WeakReference<w> weakReference3, WeakReference<AtomicBoolean> weakReference4, WeakReference<a> weakReference5, AtomicInteger atomicInteger, AtomicReference<String> atomicReference) {
            this.a = context.getApplicationContext();
            this.b = weakReference;
            this.c = weakReference2;
            this.d = weakReference3;
            this.e = weakReference4;
            this.f = weakReference5;
            this.g = atomicInteger;
            this.h = atomicReference;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, @Nullable String str) {
            if ("net::ERR_EMPTY_RESPONSE".equals(str)) {
                return;
            }
            long time = new Date().getTime() - this.j.getTime();
            JSONObject jSONObject = new JSONObject();
            boolean z = str != null;
            try {
                jSONObject.put("error_code", i);
                jSONObject.put("error_description", str);
                jSONObject.put("is_web_resource_error", z);
                jSONObject.put("loading_time_in_millis", time);
                jSONObject.put("request_id", this.h.get());
            } catch (JSONException e) {
            }
            com.facebook.ads.internal.w.h.a.b(this.a, "web_view", com.facebook.ads.internal.w.h.b.E, new com.facebook.ads.internal.protocol.b(AdErrorType.WEB_VIEW_FAILED_TO_LOAD, jSONObject.toString()));
            if (this.b.get() != null) {
                this.b.get().a(i, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.facebook.ads", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a$g;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            FacebookAudienceNetworkNetworkBridge.webViewOnPageFinished(webView, str);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a$g;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_a$g_onPageFinished_3e2d62c936701253f68c01638131557f(webView, str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a$g;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            this.j = new Date();
            new Handler().postDelayed(new Runnable() { // from class: com.facebook.ads.internal.view.c.a.g.1
                @Override // java.lang.Runnable
                public void run() {
                    if (g.this.i) {
                        return;
                    }
                    g.this.a(-1, null);
                }
            }, this.g.get());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            this.i = true;
            a(i, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.i = true;
            if (Build.VERSION.SDK_INT >= 23) {
                a(webResourceError.getErrorCode(), webResourceError.getDescription().toString());
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
        }

        public void safedk_a$g_onPageFinished_3e2d62c936701253f68c01638131557f(WebView p0, String p1) {
            if (this.f.get() != null && this.e.get() != null && !this.e.get().get()) {
                a.d(this.f.get());
            }
            this.i = true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.facebook.ads", url, super.shouldInterceptRequest(view, url));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            HashMap map = new HashMap();
            if (this.c.get() != null) {
                this.c.get().a(map);
            }
            if (this.d.get() != null) {
                map.put("touch", k.a(this.d.get().e()));
            }
            if (this.b.get() == null) {
                return true;
            }
            this.b.get().a(str, map);
            return true;
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;-><clinit>()V");
            safedk_a_clinit_c666ec622e96501ed66a0b6ec5195922();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, WeakReference<b> weakReference, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;-><init>(Landroid/content/Context;Ljava/lang/ref/WeakReference;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, weakReference, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;-><init>(Landroid/content/Context;Ljava/lang/ref/WeakReference;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, WeakReference p2, int p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;-><init>(Landroid/content/Context;Ljava/lang/ref/WeakReference;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/c/a;-><init>(Landroid/content/Context;Ljava/lang/ref/WeakReference;I)V")) {
            return;
        }
        super(p1);
        this.c = new AtomicBoolean();
        this.d = new AtomicBoolean(true);
        this.e = new Path();
        this.f = new RectF();
        this.g = new AtomicInteger(5000);
        this.h = new AtomicReference<>();
        this.k = new w();
        this.m = true;
        this.n = com.facebook.ads.internal.r.a.N(p1);
        this.b = p2;
        this.l = new com.facebook.ads.internal.x.a.AbstractC0070a() { // from class: com.facebook.ads.internal.view.c.a.1
            @Override // com.facebook.ads.internal.x.a.AbstractC0070a
            public void a() {
                if (a.a(a.this) || !a.b(a.this).b()) {
                    a.b(a.this).a();
                }
                if (a.c(a.this).get() != null) {
                    ((b) a.c(a.this).get()).b();
                }
            }
        };
        this.j = new com.facebook.ads.internal.x.a(this, p3, this.l);
        setWebChromeClient(a());
        setWebViewClient(b());
        getSettings().setSupportZoom(false);
        getSettings().setCacheMode(1);
        addJavascriptInterface(new C0058a(this, (b) p2.get(), this.j, this.c, this.d, this.n), "AdControl");
    }

    static /* synthetic */ boolean a(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->a(Lcom/facebook/ads/internal/view/c/a;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->a(Lcom/facebook/ads/internal/view/c/a;)Z");
        boolean zSafedk_a_a_a61fb5aa37cb8c3d771d2cbca61cf8f6 = safedk_a_a_a61fb5aa37cb8c3d771d2cbca61cf8f6(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->a(Lcom/facebook/ads/internal/view/c/a;)Z");
        return zSafedk_a_a_a61fb5aa37cb8c3d771d2cbca61cf8f6;
    }

    static /* synthetic */ w b(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->b(Lcom/facebook/ads/internal/view/c/a;)Lcom/facebook/ads/internal/w/b/w;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->b(Lcom/facebook/ads/internal/view/c/a;)Lcom/facebook/ads/internal/w/b/w;");
        w wVarSafedk_a_b_9e789d94cf8c87e2faddba87a9874eda = safedk_a_b_9e789d94cf8c87e2faddba87a9874eda(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->b(Lcom/facebook/ads/internal/view/c/a;)Lcom/facebook/ads/internal/w/b/w;");
        return wVarSafedk_a_b_9e789d94cf8c87e2faddba87a9874eda;
    }

    static /* synthetic */ WeakReference c(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->c(Lcom/facebook/ads/internal/view/c/a;)Ljava/lang/ref/WeakReference;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (WeakReference) DexBridge.generateEmptyObject("Ljava/lang/ref/WeakReference;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->c(Lcom/facebook/ads/internal/view/c/a;)Ljava/lang/ref/WeakReference;");
        WeakReference weakReferenceSafedk_a_c_aa8c5f296f0585ccf08345819f3d13c1 = safedk_a_c_aa8c5f296f0585ccf08345819f3d13c1(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->c(Lcom/facebook/ads/internal/view/c/a;)Ljava/lang/ref/WeakReference;");
        return weakReferenceSafedk_a_c_aa8c5f296f0585ccf08345819f3d13c1;
    }

    static /* synthetic */ void d(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->d(Lcom/facebook/ads/internal/view/c/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->d(Lcom/facebook/ads/internal/view/c/a;)V");
            safedk_a_d_0716da6d7e2c0651ced7c22a36158056(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->d(Lcom/facebook/ads/internal/view/c/a;)V");
        }
    }

    static boolean safedk_a_a_a61fb5aa37cb8c3d771d2cbca61cf8f6(a p0) {
        return p0.m;
    }

    static w safedk_a_b_9e789d94cf8c87e2faddba87a9874eda(a p0) {
        return p0.k;
    }

    static WeakReference safedk_a_c_aa8c5f296f0585ccf08345819f3d13c1(a p0) {
        return p0.b;
    }

    static void safedk_a_clinit_c666ec622e96501ed66a0b6ec5195922() {
        a = a.class.getSimpleName();
    }

    static void safedk_a_d_0716da6d7e2c0651ced7c22a36158056(a p0) {
        p0.c.set(true);
        new Handler(Looper.getMainLooper()).post(new e(p0.j));
        if (p0.i == null || p0.i.get() == null) {
            return;
        }
        p0.i.get().b();
    }

    @Override // com.facebook.ads.internal.w.e.a
    protected WebChromeClient a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->a()Landroid/webkit/WebChromeClient;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return (WebChromeClient) DexBridge.generateEmptyObject("Landroid/webkit/WebChromeClient;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->a()Landroid/webkit/WebChromeClient;");
        WebChromeClient webChromeClientSafedk_a_a_901e24ff31e95faa57626746ef55ee55 = safedk_a_a_901e24ff31e95faa57626746ef55ee55();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->a()Landroid/webkit/WebChromeClient;");
        return webChromeClientSafedk_a_a_901e24ff31e95faa57626746ef55ee55;
    }

    public void a(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->a(II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->a(II)V");
            safedk_a_a_6616f12e4c09df2dbac5b7cd7e0cd22c(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->a(II)V");
        }
    }

    @Override // com.facebook.ads.internal.w.e.a
    protected WebViewClient b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->b()Landroid/webkit/WebViewClient;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.b();
            return (WebViewClient) DexBridge.generateEmptyObject("Landroid/webkit/WebViewClient;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->b()Landroid/webkit/WebViewClient;");
        WebViewClient webViewClientSafedk_a_b_7ba575e534b842ac1737731eccea0f0c = safedk_a_b_7ba575e534b842ac1737731eccea0f0c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->b()Landroid/webkit/WebViewClient;");
        return webViewClientSafedk_a_b_7ba575e534b842ac1737731eccea0f0c;
    }

    @Override // com.facebook.ads.internal.w.e.a, android.webkit.WebView
    public void destroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->destroy()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->destroy()V");
        safedk_a_destroy_04f93b5bad546b771e727fd6f91946d2();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->destroy()V");
    }

    @Override // com.facebook.ads.internal.w.e.a, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.facebook.ads");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public Map<String, String> getTouchData() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->getTouchData()Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->getTouchData()Ljava/util/Map;");
        Map<String, String> mapSafedk_a_getTouchData_779f451122c5c66d62e12463de00b6f9 = safedk_a_getTouchData_779f451122c5c66d62e12463de00b6f9();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->getTouchData()Ljava/util/Map;");
        return mapSafedk_a_getTouchData_779f451122c5c66d62e12463de00b6f9;
    }

    public w getTouchDataRecorder() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->getTouchDataRecorder()Lcom/facebook/ads/internal/w/b/w;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->getTouchDataRecorder()Lcom/facebook/ads/internal/w/b/w;");
        w wVarSafedk_a_getTouchDataRecorder_656a43167c64317ef56f4ae70dd5afa0 = safedk_a_getTouchDataRecorder_656a43167c64317ef56f4ae70dd5afa0();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->getTouchDataRecorder()Lcom/facebook/ads/internal/w/b/w;");
        return wVarSafedk_a_getTouchDataRecorder_656a43167c64317ef56f4ae70dd5afa0;
    }

    public com.facebook.ads.internal.x.a getViewabilityChecker() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->getViewabilityChecker()Lcom/facebook/ads/internal/x/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->getViewabilityChecker()Lcom/facebook/ads/internal/x/a;");
        com.facebook.ads.internal.x.a aVarSafedk_a_getViewabilityChecker_2d9b81cafef9bafc37c900e37ae2850e = safedk_a_getViewabilityChecker_2d9b81cafef9bafc37c900e37ae2850e();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->getViewabilityChecker()Lcom/facebook/ads/internal/x/a;");
        return aVarSafedk_a_getViewabilityChecker_2d9b81cafef9bafc37c900e37ae2850e;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_a_onDraw_d5cbd975046311f31b4c96901293f67e(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // com.facebook.ads.internal.w.e.a, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_a_onTouchEvent_0b4006432a993ed052f03d27c59d9b94 = safedk_a_onTouchEvent_0b4006432a993ed052f03d27c59d9b94(motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_a_onTouchEvent_0b4006432a993ed052f03d27c59d9b94;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->onWindowVisibilityChanged(I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onWindowVisibilityChanged(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->onWindowVisibilityChanged(I)V");
        safedk_a_onWindowVisibilityChanged_7f717fab663d064e2fce95e859755769(i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->onWindowVisibilityChanged(I)V");
    }

    public void safedk_a_a_6616f12e4c09df2dbac5b7cd7e0cd22c(int p0, int p1) {
        if (this.j != null) {
            this.j.a(p0);
            this.j.b(p1);
        }
    }

    protected WebChromeClient safedk_a_a_901e24ff31e95faa57626746ef55ee55() {
        return new f();
    }

    protected WebViewClient safedk_a_b_7ba575e534b842ac1737731eccea0f0c() {
        return new g(getContext(), this.b, new WeakReference(this.j), new WeakReference(this.k), new WeakReference(this.d), new WeakReference(this), this.g, this.h);
    }

    public void safedk_a_destroy_04f93b5bad546b771e727fd6f91946d2() {
        if (this.j != null) {
            this.j.c();
            this.j = null;
        }
        x.b(this);
        this.l = null;
        this.k = null;
        com.facebook.ads.internal.w.e.b.a(this);
        super.destroy();
    }

    public w safedk_a_getTouchDataRecorder_656a43167c64317ef56f4ae70dd5afa0() {
        return this.k;
    }

    public Map<String, String> safedk_a_getTouchData_779f451122c5c66d62e12463de00b6f9() {
        return this.k.e();
    }

    public com.facebook.ads.internal.x.a safedk_a_getViewabilityChecker_2d9b81cafef9bafc37c900e37ae2850e() {
        return this.j;
    }

    protected void safedk_a_onDraw_d5cbd975046311f31b4c96901293f67e(Canvas p0) {
        if (this.o > 0.0f) {
            this.f.set(0.0f, 0.0f, getWidth(), getHeight());
            this.e.reset();
            this.e.addRoundRect(this.f, this.o, this.o, Path.Direction.CW);
            p0.clipPath(this.e);
        }
        super.onDraw(p0);
    }

    public boolean safedk_a_onTouchEvent_0b4006432a993ed052f03d27c59d9b94(MotionEvent p0) {
        this.k.a(p0, this, this);
        return super.onTouchEvent(p0);
    }

    protected void safedk_a_onWindowVisibilityChanged_7f717fab663d064e2fce95e859755769(int p0) {
        super.onWindowVisibilityChanged(p0);
        if (this.b.get() != null) {
            this.b.get().a(p0);
        }
        if (this.j == null) {
            return;
        }
        if (p0 == 0) {
            if (!this.n || this.c.get()) {
                this.j.a();
                return;
            }
        }
        if (p0 == 8) {
            this.j.c();
        }
    }

    public void safedk_a_setCheckAssetsByJavascriptBridge_1710d85700051abf751279b26fbac2a3(boolean p0) {
        this.d.set(p0);
    }

    public void safedk_a_setCornerRadius_6ac968dd6639d648ae7049effb762deb(float p0) {
        this.o = p0;
        invalidate();
    }

    public void safedk_a_setLogMultipleImpressions_16cecd61a4a55e20dfd8edddd8be7540(boolean p0) {
        this.m = p0;
    }

    public void safedk_a_setOnAssetsLoadedListener_24804da118294600f7369ae2524297f2(d p0) {
        this.i = new WeakReference<>(p0);
    }

    public void safedk_a_setRequestId_cc75d1e9fa3f4bfd438bf821cb0129e8(String p0) {
        this.h.set(p0);
    }

    public void safedk_a_setWaitForAssetsToLoad_d948238d6b933294f0c5ed5a109bc3bc(boolean p0) {
        this.n = p0;
    }

    public void safedk_a_setWebViewTimeoutInMillis_edc7e50baff6d4b50398c6c72cf4ca9d(int p0) {
        if (p0 >= 0) {
            this.g.set(p0);
        }
    }

    public void setCheckAssetsByJavascriptBridge(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->setCheckAssetsByJavascriptBridge(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->setCheckAssetsByJavascriptBridge(Z)V");
            safedk_a_setCheckAssetsByJavascriptBridge_1710d85700051abf751279b26fbac2a3(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->setCheckAssetsByJavascriptBridge(Z)V");
        }
    }

    public void setCornerRadius(float f2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->setCornerRadius(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->setCornerRadius(F)V");
            safedk_a_setCornerRadius_6ac968dd6639d648ae7049effb762deb(f2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->setCornerRadius(F)V");
        }
    }

    public void setLogMultipleImpressions(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->setLogMultipleImpressions(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->setLogMultipleImpressions(Z)V");
            safedk_a_setLogMultipleImpressions_16cecd61a4a55e20dfd8edddd8be7540(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->setLogMultipleImpressions(Z)V");
        }
    }

    public void setOnAssetsLoadedListener(d dVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->setOnAssetsLoadedListener(Lcom/facebook/ads/internal/view/c/a$d;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->setOnAssetsLoadedListener(Lcom/facebook/ads/internal/view/c/a$d;)V");
            safedk_a_setOnAssetsLoadedListener_24804da118294600f7369ae2524297f2(dVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->setOnAssetsLoadedListener(Lcom/facebook/ads/internal/view/c/a$d;)V");
        }
    }

    public void setRequestId(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->setRequestId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->setRequestId(Ljava/lang/String;)V");
            safedk_a_setRequestId_cc75d1e9fa3f4bfd438bf821cb0129e8(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->setRequestId(Ljava/lang/String;)V");
        }
    }

    public void setWaitForAssetsToLoad(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->setWaitForAssetsToLoad(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->setWaitForAssetsToLoad(Z)V");
            safedk_a_setWaitForAssetsToLoad_d948238d6b933294f0c5ed5a109bc3bc(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->setWaitForAssetsToLoad(Z)V");
        }
    }

    public void setWebViewTimeoutInMillis(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/a;->setWebViewTimeoutInMillis(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/a;->setWebViewTimeoutInMillis(I)V");
            safedk_a_setWebViewTimeoutInMillis_edc7e50baff6d4b50398c6c72cf4ca9d(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/a;->setWebViewTimeoutInMillis(I)V");
        }
    }
}
