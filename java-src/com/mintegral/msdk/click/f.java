package com.mintegral.msdk.click;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AudienceNetworkActivity;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: WebViewSpider.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {
    public static long a;
    private static final String d = null;
    boolean b;
    boolean c;
    private int e;
    private int f;
    private com.mintegral.msdk.b.a h;
    private a i;
    private String j;
    private String k;
    private WebView l;
    private boolean m;
    private String n;
    private int o;
    private boolean q;
    private boolean p = false;
    private final Runnable r = new Runnable() { // from class: com.mintegral.msdk.click.f.4
        @Override // java.lang.Runnable
        public final void run() {
            f.n(f.this);
            f.this.o = 1;
            h.d(f.d, "js超时！超时上限：" + f.this.f + "ms");
            f.p(f.this);
        }
    };
    private final Runnable s = new Runnable() { // from class: com.mintegral.msdk.click.f.5
        @Override // java.lang.Runnable
        public final void run() {
            f.n(f.this);
            f.this.o = 2;
            h.d(f.d, "http超时！超时上限：" + f.this.e + "ms");
            f.p(f.this);
        }
    };
    private Handler g = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: WebViewSpider.java */
    interface a {
        void a(String str, String str2);

        void a(String str, String str2, String str3);

        boolean a(String str);

        boolean b(String str);

        boolean c(String str);
    }

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/click/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/f;-><clinit>()V");
            safedk_f_clinit_5e02716ebc72dd36bbda4873a20ba394();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/f;-><clinit>()V");
        }
    }

    static /* synthetic */ boolean e(f fVar) {
        fVar.q = true;
        return true;
    }

    static /* synthetic */ boolean n(f fVar) {
        fVar.p = true;
        return true;
    }

    static void safedk_f_clinit_5e02716ebc72dd36bbda4873a20ba394() {
        d = f.class.getSimpleName();
        a = 0L;
    }

    public f(boolean z) {
        this.e = 15000;
        this.f = 3000;
        com.mintegral.msdk.b.b.a();
        this.h = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (this.h == null) {
            com.mintegral.msdk.b.b.a();
            this.h = com.mintegral.msdk.b.b.b();
        }
        this.m = this.h.ax();
        if (z) {
            this.e = (int) this.h.aq();
            this.f = (int) this.h.aq();
        } else {
            this.e = (int) this.h.as();
            this.f = (int) this.h.as();
        }
    }

    public final void a(String str, String str2, String str3, Context context, String str4, String str5, a aVar) {
        if (aVar == null) {
            throw new NullPointerException("OverrideUrlLoadingListener can not be null");
        }
        this.k = str5;
        this.j = str4;
        this.i = aVar;
        a(str, str2, str3, context);
    }

    public final void a(String str, String str2, String str3, Context context, String str4, a aVar) {
        if (aVar == null) {
            throw new NullPointerException("OverrideUrlLoadingListener can not be null");
        }
        this.j = str4;
        this.i = aVar;
        a(str, str2, str3, context);
    }

    private void a(final String str, final String str2, final String str3, final Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            a(str, str2, str3, context, this.j);
        } else {
            this.g.post(new Runnable() { // from class: com.mintegral.msdk.click.f.1
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.a(str, str2, str3, context, f.this.j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        d();
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.g.removeCallbacks(this.s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.g.removeCallbacks(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final String str2, final String str3, final Context context, String str4) {
        try {
            this.l = new WebView(context);
            this.l.getSettings().setJavaScriptEnabled(true);
            this.l.getSettings().setCacheMode(2);
            this.l.getSettings().setLoadsImagesAutomatically(false);
            this.l.setWebViewClient(new WebViewClient() { // from class: com.mintegral.msdk.click.f.2
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.mintegral.msdk", view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str5) {
                    Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/click/f$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    MintegralNetworkBridge.webViewOnPageFinished(webView, str5);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/f$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_f$2_onPageFinished_229c02403833d34939d3f5b9deb44daf(webView, str5);
                    startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/f$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.mintegral.msdk", url, super.shouldInterceptRequest(view, url));
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView, String str5, Bitmap bitmap) {
                    try {
                        MintegralNetworkBridge.webviewLoadUrl(webView, "javascript:window.navigator.vibrate([]);");
                        if (f.this.q) {
                            f.this.o = 0;
                            f.c(f.this);
                            return;
                        }
                        f.this.c = false;
                        if (webView.getTag() == null) {
                            webView.setTag("has_first_started");
                        } else {
                            f.this.b = true;
                        }
                        synchronized (f.d) {
                            String str6 = f.this.b || f.this.c ? "加载页面-开始：（重定向）" : "加载页面-开始：";
                            if (URLUtil.isHttpsUrl(str5)) {
                                h.d(f.d, str6 + str5);
                            } else {
                                h.b(f.d, str6 + str5);
                            }
                            f.this.j = str5;
                            if (f.this.i != null && f.this.i.a(str5)) {
                                f.e(f.this);
                                f.c(f.this);
                            } else {
                                f.f(f.this);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str5) {
                    synchronized (f.d) {
                        h.a(f.d, "override js跳转：" + str5);
                        f.this.c = true;
                        f.this.d();
                        if (f.this.q) {
                            f.this.c();
                            f.c(f.this);
                        } else {
                            f.this.j = str5;
                            if (f.this.i == null || !f.this.i.b(str5)) {
                                if (!f.this.m) {
                                    MintegralNetworkBridge.webviewLoadUrl(f.this.l, str5);
                                } else {
                                    HashMap map = new HashMap();
                                    if (f.this.l.getUrl() != null) {
                                        map.put("Referer", f.this.l.getUrl());
                                    }
                                    MintegralNetworkBridge.webviewLoadUrl(f.this.l, str5, map);
                                }
                            } else {
                                f.e(f.this);
                                f.this.c();
                                f.c(f.this);
                            }
                        }
                    }
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, int i, String str5, String str6) {
                    h.b(f.d, "onReceivedError: errno = " + i + ", url: " + webView.getUrl() + ",\n onReceivedError：, description: " + str5 + ", failingUrl: " + str6);
                    synchronized (f.d) {
                        f.e(f.this);
                        f.this.b();
                        f.c(f.this);
                    }
                    if (f.this.i != null) {
                        f.this.i.a(webView.getUrl(), str5, f.this.n);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    try {
                        h.a(f.d, "onReceivedSslError IS_SP_CBT_CF:" + MIntegralConstans.IS_SP_CBT_CF);
                        if (MIntegralConstans.IS_SP_CBT_CF && sslErrorHandler != null) {
                            sslErrorHandler.cancel();
                        }
                        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
                            new com.mintegral.msdk.base.common.d.a(context).a(str, str2, str3, webView.getUrl());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public void safedk_f$2_onPageFinished_229c02403833d34939d3f5b9deb44daf(WebView p0, String p1) {
                    super.onPageFinished(p0, p1);
                    try {
                        MintegralNetworkBridge.webviewLoadUrl(p0, "javascript:window.navigator.vibrate([]);");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            this.l.setWebChromeClient(new WebChromeClient() { // from class: com.mintegral.msdk.click.f.3
                @Override // android.webkit.WebChromeClient
                public final void onProgressChanged(WebView webView, int i) {
                    if (i == 100) {
                        try {
                            h.b(f.d, "加载页面-进度完成：" + webView.getUrl());
                            MintegralNetworkBridge.webviewLoadUrl(webView, "javascript:window.navigator.vibrate([]);");
                            if (!f.this.q && !f.this.c) {
                                f.m(f.this);
                            }
                            if (f.this.i != null) {
                                f.this.i.c(webView.getUrl());
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }

                @Override // android.webkit.WebChromeClient
                public final boolean onJsAlert(WebView webView, String str5, String str6, JsResult jsResult) {
                    return true;
                }

                @Override // android.webkit.WebChromeClient
                public final boolean onJsConfirm(WebView webView, String str5, String str6, JsResult jsResult) {
                    return true;
                }

                @Override // android.webkit.WebChromeClient
                public final boolean onJsPrompt(WebView webView, String str5, String str6, String str7, JsPromptResult jsPromptResult) {
                    return true;
                }
            });
            if (!TextUtils.isEmpty(this.k)) {
                this.l.getSettings().setDefaultTextEncodingName(AudienceNetworkActivity.WEBVIEW_ENCODING);
                this.f = 2000;
                this.e = 2000;
                h.b(d, this.k);
                MintegralNetworkBridge.webviewLoadDataWithBaseURL(this.l, str4, this.k, "*/*", AudienceNetworkActivity.WEBVIEW_ENCODING, str4);
                return;
            }
            if (this.m) {
                HashMap map = new HashMap();
                if (this.l.getUrl() != null) {
                    map.put("Referer", this.l.getUrl());
                }
                MintegralNetworkBridge.webviewLoadUrl(this.l, str4, map);
                return;
            }
            MintegralNetworkBridge.webviewLoadUrl(this.l, str4);
        } catch (Throwable th) {
            try {
                if (this.i != null) {
                    this.i.a(this.j, th.getMessage(), this.n);
                }
            } catch (Exception e) {
            }
        }
    }

    static /* synthetic */ void c(f fVar) {
        synchronized (d) {
            try {
                fVar.b();
                if (fVar.i != null) {
                    fVar.i.a(fVar.j, fVar.n);
                }
            } catch (Exception e) {
                h.d(d, "webview colse to failed");
            } catch (Throwable th) {
                h.d(d, "webview colse to failed");
            }
        }
    }

    static /* synthetic */ void f(f fVar) {
        fVar.c();
        fVar.g.postDelayed(fVar.s, fVar.e);
    }

    static /* synthetic */ void m(f fVar) {
        fVar.d();
        fVar.g.postDelayed(fVar.r, fVar.f);
    }

    static /* synthetic */ void p(f fVar) {
        synchronized (d) {
            try {
                try {
                    fVar.b();
                    fVar.l.destroy();
                    if (fVar.i != null) {
                        fVar.i.a(fVar.j, fVar.n);
                    }
                } catch (Exception e) {
                    h.d(d, "webview colse to failed");
                }
            } catch (Throwable th) {
                h.d(d, "webview colse to failed");
            }
        }
    }
}
