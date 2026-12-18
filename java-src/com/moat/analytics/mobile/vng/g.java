package com.moat.analytics.mobile.vng;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.MoatAnalyticsNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class g {
    WebView a;
    j b;
    private final a d;
    private boolean e = false;
    final String c = String.format(Locale.ROOT, "_moatTracker%d", Integer.valueOf((int) (Math.random() * 1.0E8d)));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a {
        public static final a a = null;
        public static final a b = null;
        private static final /* synthetic */ a[] c = null;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/g$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/g$a;-><clinit>()V");
            safedk_g$a_clinit_12d4a7f27abf8bc827567b5705dc8df4();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/g$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_g$a_clinit_12d4a7f27abf8bc827567b5705dc8df4() {
            a = new a("DISPLAY", 0);
            b = new a("VIDEO", 1);
            c = new a[]{a, b};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) c.clone();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    g(Context context, a aVar) {
        this.d = aVar;
        this.a = new WebView(context);
        WebSettings settings = this.a.getSettings();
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
        this.b = new j(this.a, aVar == a.b ? j.a.c : j.a.b);
    }

    private static String a(String str, String str2, Integer num, Integer num2, JSONObject jSONObject, Integer num3) {
        return String.format(Locale.ROOT, "<html><head></head><body><div id=\"%s\" style=\"width: %dpx; height: %dpx;\"></div><script>(function initMoatTracking(apiname, pcode, ids, duration) {var events = [];window[pcode + '_moatElToTrack'] = document.getElementById('%s');var moatapi = {'dropTime':%d,'adData': {'ids': ids, 'duration': duration, 'url': 'n/a'},'dispatchEvent': function(ev) {if (this.sendEvent) {if (events) { events.push(ev); ev = events; events = false; }this.sendEvent(ev);} else {events.push(ev);}},'dispatchMany': function(evs){for (var i=0, l=evs.length; i<l; i++) {this.dispatchEvent(evs[i]);}}};Object.defineProperty(window, apiname, {'value': moatapi});var s = document.createElement('script');s.src = 'https://z.moatads.com/' + pcode + '/moatvideo.js?' + apiname + '#' + apiname;document.body.appendChild(s);})('%s', '%s', %s, %s);</script></body></html>", "mianahwvc", num, num2, "mianahwvc", Long.valueOf(System.currentTimeMillis()), str, str2, jSONObject.toString(), num3);
    }

    private static String b(String str) {
        return "<!DOCTYPE html>\n<html>\n<head lang=\"en\">\n   <meta charset=\"UTF-8\">\n   <title></title>\n</head>\n<body style=\"margin:0;padding:0;\">\n    <script src=\"https://z.moatads.com/" + str + "/moatad.js\" type=\"text/javascript\"></script>\n</body>\n</html>";
    }

    void a() {
        this.b = null;
        this.a.destroy();
        this.a = null;
    }

    void a(String str) {
        if (this.d == a.a) {
            this.a.setWebViewClient(new WebViewClient() { // from class: com.moat.analytics.mobile.vng.g.1
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.moat.analytics", view, url);
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/g$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    MoatAnalyticsNetworkBridge.webViewOnPageFinished(webView, str2);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/g$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_g$1_onPageFinished_c518c906ae41fa976b1495ab08214a5f(webView, str2);
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/g$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                public void safedk_g$1_onPageFinished_c518c906ae41fa976b1495ab08214a5f(WebView p0, String p1) {
                    if (g.this.e) {
                        return;
                    }
                    try {
                        g.this.e = true;
                        g.this.b.a();
                    } catch (Exception e) {
                        m.a(e);
                    }
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.moat.analytics", url, super.shouldInterceptRequest(view, url));
                }
            });
            MoatAnalyticsNetworkBridge.webviewLoadData(this.a, b(str), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING);
        }
    }

    void a(String str, Map<String, String> map, Integer num, Integer num2, Integer num3) {
        if (this.d == a.b) {
            this.a.setWebViewClient(new WebViewClient() { // from class: com.moat.analytics.mobile.vng.g.2
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.moat.analytics", view, url);
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/g$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    MoatAnalyticsNetworkBridge.webViewOnPageFinished(webView, str2);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/g$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_g$2_onPageFinished_6d867db5b706bb661ba88d5a07093765(webView, str2);
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/g$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                public void safedk_g$2_onPageFinished_6d867db5b706bb661ba88d5a07093765(WebView p0, String p1) {
                    if (g.this.e) {
                        return;
                    }
                    try {
                        g.this.e = true;
                        g.this.b.a();
                        g.this.b.c(g.this.c);
                    } catch (Exception e) {
                        m.a(e);
                    }
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.moat.analytics", url, super.shouldInterceptRequest(view, url));
                }
            });
            MoatAnalyticsNetworkBridge.webviewLoadData(this.a, a(this.c, str, num, num2, new JSONObject(map), num3), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null);
        }
    }
}
