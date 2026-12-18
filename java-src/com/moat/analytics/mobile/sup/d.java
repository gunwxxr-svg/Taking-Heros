package com.moat.analytics.mobile.sup;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoatAnalyticsNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class d implements ValueCallback<String>, Runnable {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Handler f481;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final int f482;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    WebView f484;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    g f486;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private Runnable f487;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f483 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final String f485 = String.format(Locale.ROOT, "_moatTracker%d", Integer.valueOf((int) (Math.random() * 1.0E8d)));

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m421(d dVar) {
        dVar.f483 = true;
        return true;
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes5.dex */
    static final class c {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public static final int f490 = 0;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public static final int f491 = 0;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static final /* synthetic */ int[] f492 = null;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/d$c;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/d$c;-><clinit>()V");
                safedk_d$c_clinit_41b4f9ee23964cc881a41be18411bf5e();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/d$c;-><clinit>()V");
            }
        }

        public static int[] values$774e2824() {
            return (int[]) f492.clone();
        }

        static void safedk_d$c_clinit_41b4f9ee23964cc881a41be18411bf5e() {
            f490 = 1;
            f491 = 2;
            f492 = new int[]{1, 2};
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    d(Context context, int i) {
        this.f482 = i;
        this.f484 = new WebView(context);
        WebSettings settings = this.f484.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccess(false);
        settings.setDatabaseEnabled(false);
        settings.setDomStorageEnabled(false);
        settings.setGeolocationEnabled(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSaveFormData(false);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(1);
        }
        try {
            this.f486 = new g(this.f484, i == c.f491 ? g.d.f535 : g.d.f536);
        } catch (l e) {
            l.m495(e);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m423(String str) {
        if (this.f482 == c.f490) {
            this.f484.setWebViewClient(new WebViewClient() { // from class: com.moat.analytics.mobile.sup.d.1
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.moat.analytics", view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str2) {
                    Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/d$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    MoatAnalyticsNetworkBridge.webViewOnPageFinished(webView, str2);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/d$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_d$1_onPageFinished_f67046c383293defc8a8c2d998305b5b(webView, str2);
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/d$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.moat.analytics", url, super.shouldInterceptRequest(view, url));
                }

                public void safedk_d$1_onPageFinished_f67046c383293defc8a8c2d998305b5b(WebView p0, String p1) {
                    if (!d.this.f483) {
                        try {
                            d.m421(d.this);
                            d.this.f486.m464();
                        } catch (Exception e) {
                            l.m495(e);
                        }
                    }
                }
            });
            MoatAnalyticsNetworkBridge.webviewLoadData(this.f484, new StringBuilder("<!DOCTYPE html>\n<html>\n<head lang=\"en\">\n   <meta charset=\"UTF-8\">\n   <title></title>\n</head>\n<body style=\"margin:0;padding:0;\">\n    <script src=\"https://z.moatads.com/").append(str).append("/moatad.js\" type=\"text/javascript\"></script>\n</body>\n</html>").toString(), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m422(String str, Map<String, String> map, Integer num, Integer num2, Integer num3) {
        if (this.f482 == c.f491) {
            if (Build.VERSION.SDK_INT >= 19) {
                a.AnonymousClass5.m408(3, "GlobalWebView", this, "Starting off polling interval to check for Video API instance presence");
                this.f481 = new Handler();
                this.f487 = this;
                this.f481.post(this.f487);
            } else {
                a.AnonymousClass5.m408(3, "GlobalWebView", this, new StringBuilder("Android API version is less than KitKat: ").append(Build.VERSION.SDK_INT).toString());
                this.f484.setWebViewClient(new WebViewClient() { // from class: com.moat.analytics.mobile.sup.d.2
                    @Override // android.webkit.WebViewClient
                    public void onLoadResource(WebView view, String url) {
                        super.onLoadResource(view, url);
                        CreativeInfoManager.onResourceLoaded("com.moat.analytics", view, url);
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onPageFinished(WebView webView, String str2) {
                        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/d$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                        MoatAnalyticsNetworkBridge.webViewOnPageFinished(webView, str2);
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/d$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                        safedk_d$2_onPageFinished_c2f76ed5e3cd9e4f04bad6b63160a4ab(webView, str2);
                        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/d$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                        return CreativeInfoManager.onWebViewResponse("com.moat.analytics", url, super.shouldInterceptRequest(view, url));
                    }

                    public void safedk_d$2_onPageFinished_c2f76ed5e3cd9e4f04bad6b63160a4ab(WebView p0, String p1) {
                        if (!d.this.f483) {
                            a.AnonymousClass5.m408(3, "GlobalWebView", this, "onPageFinished is called for the first time. Flushing event queue");
                            try {
                                d.m421(d.this);
                                d.this.f486.m464();
                                d.this.f486.m463(d.this.f485);
                            } catch (Exception e) {
                                l.m495(e);
                            }
                        }
                    }
                });
            }
            JSONObject jSONObject = new JSONObject(map);
            MoatAnalyticsNetworkBridge.webviewLoadData(this.f484, String.format(Locale.ROOT, "<html><head></head><body><div id=\"%s\" style=\"width: %dpx; height: %dpx;\"></div><script>(function initMoatTracking(apiname, pcode, ids, duration) {var events = [];window[pcode + '_moatElToTrack'] = document.getElementById('%s');var moatapi = {'dropTime':%d,'adData': {'ids': ids, 'duration': duration, 'url': 'n/a'},'dispatchEvent': function(ev) {if (this.sendEvent) {if (events) { events.push(ev); ev = events; events = false; }this.sendEvent(ev);} else {events.push(ev);}},'dispatchMany': function(evs){for (var i=0, l=evs.length; i<l; i++) {this.dispatchEvent(evs[i]);}}};Object.defineProperty(window, apiname, {'value': moatapi});var s = document.createElement('script');s.src = 'https://z.moatads.com/' + pcode + '/moatvideo.js?' + apiname + '#' + apiname;document.body.appendChild(s);})('%s', '%s', %s, %s);</script></body></html>", "mianahwvc", num, num2, "mianahwvc", Long.valueOf(System.currentTimeMillis()), this.f485, str, jSONObject.toString(), num3), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f484 != null && Build.VERSION.SDK_INT >= 19) {
                this.f484.evaluateJavascript(new StringBuilder("typeof ").append(this.f485).append(" !== 'undefined'").toString(), this);
            }
        } catch (Exception e) {
            l.m495(e);
        }
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(String str) {
        if ("true".equals(str)) {
            a.AnonymousClass5.m408(3, "GlobalWebView", this, String.format("Video API instance %s detected. Flushing event queue", this.f485));
            try {
                this.f483 = true;
                this.f486.m464();
                this.f486.m463(this.f485);
                return;
            } catch (Exception e) {
                l.m495(e);
                return;
            }
        }
        this.f481.postDelayed(this.f487, 200L);
    }
}
