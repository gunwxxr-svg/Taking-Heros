package com.moat.analytics.mobile.iro;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Build;
import android.util.Log;
import android.view.View;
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

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final String f246;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    f f247;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final int f248;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    WebView f249;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean f250;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m222(b bVar) {
        bVar.f250 = true;
        return true;
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public static final int f253 = 0;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public static final int f254 = 0;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/b$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/b$a;-><clinit>()V");
                safedk_b$a_clinit_40e49bb300cd421fdb28d939d50b12fc();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/b$a;-><clinit>()V");
            }
        }

        static void safedk_b$a_clinit_40e49bb300cd421fdb28d939d50b12fc() {
            f254 = 1;
            f253 = 2;
            int[] iArr = {1, 2};
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    b(Application application, int i) {
        this.f248 = i;
        this.f250 = false;
        this.f246 = String.format(Locale.ROOT, "_moatTracker%d", Integer.valueOf((int) (Math.random() * 1.0E8d)));
        this.f249 = new WebView(application);
        WebSettings settings = this.f249.getSettings();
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
            this.f247 = new f(this.f249, i == a.f253 ? f.b.f305 : f.b.f306);
        } catch (o e) {
            o.m337(e);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m228(String str) {
        if (this.f248 == a.f254) {
            this.f249.setWebViewClient(new WebViewClient() { // from class: com.moat.analytics.mobile.iro.b.5
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.moat.analytics", view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str2) {
                    Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/b$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    MoatAnalyticsNetworkBridge.webViewOnPageFinished(webView, str2);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/b$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_b$5_onPageFinished_e2038bd3242a6ab7d077b90443782ddc(webView, str2);
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/b$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.moat.analytics", url, super.shouldInterceptRequest(view, url));
                }

                public void safedk_b$5_onPageFinished_e2038bd3242a6ab7d077b90443782ddc(WebView p0, String p1) {
                    if (!b.this.f250) {
                        try {
                            b.m222(b.this);
                            b.this.f247.m278();
                        } catch (Exception e) {
                            o.m337(e);
                        }
                    }
                }
            });
            MoatAnalyticsNetworkBridge.webviewLoadData(this.f249, "<!DOCTYPE html>\n<html>\n<head lang=\"en\">\n   <meta charset=\"UTF-8\">\n   <title></title>\n</head>\n<body style=\"margin:0;padding:0;\">\n    <script src=\"https://z.moatads.com/" + str + "/moatad.js\" type=\"text/javascript\"></script>\n</body>\n</html>", AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m229(String str, Map<String, String> map, Integer num, Integer num2, Integer num3) {
        if (this.f248 == a.f253) {
            this.f249.setWebViewClient(new WebViewClient() { // from class: com.moat.analytics.mobile.iro.b.1
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.moat.analytics", view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str2) {
                    Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/b$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    MoatAnalyticsNetworkBridge.webViewOnPageFinished(webView, str2);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/b$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_b$1_onPageFinished_db6c00ee0628130a98758a0620702421(webView, str2);
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/b$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.moat.analytics", url, super.shouldInterceptRequest(view, url));
                }

                public void safedk_b$1_onPageFinished_db6c00ee0628130a98758a0620702421(WebView p0, String p1) {
                    if (!b.this.f250) {
                        try {
                            b.m222(b.this);
                            b.this.f247.m278();
                            b.this.f247.m280(b.this.f246);
                        } catch (Exception e) {
                            o.m337(e);
                        }
                    }
                }
            });
            JSONObject jSONObject = new JSONObject(map);
            MoatAnalyticsNetworkBridge.webviewLoadData(this.f249, String.format(Locale.ROOT, "<html><head></head><body><div id=\"%s\" style=\"width: %dpx; height: %dpx;\"></div><script>(function initMoatTracking(apiname, pcode, ids, duration) {var events = [];window[pcode + '_moatElToTrack'] = document.getElementById('%s');var moatapi = {'dropTime':%d,'adData': {'ids': ids, 'duration': duration, 'url': 'n/a'},'dispatchEvent': function(ev) {if (this.sendEvent) {if (events) { events.push(ev); ev = events; events = false; }this.sendEvent(ev);} else {events.push(ev);}},'dispatchMany': function(evs){for (var i=0, l=evs.length; i<l; i++) {this.dispatchEvent(evs[i]);}}};Object.defineProperty(window, apiname, {'value': moatapi});var s = document.createElement('script');s.src = 'https://z.moatads.com/' + pcode + '/moatvideo.js?' + apiname + '#' + apiname;document.body.appendChild(s);})('%s', '%s', %s, %s);</script></body></html>", "mianahwvc", num, num2, "mianahwvc", Long.valueOf(System.currentTimeMillis()), this.f246, str, jSONObject.toString(), num3), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null);
        }
    }

    b() {
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static void m225(int i, String str, Object obj, String str2) {
        if (t.m366().f406) {
            if (obj == null) {
                Log.println(i, "Moat" + str, String.format("message = %s", str2));
            } else {
                Log.println(i, "Moat" + str, String.format("id = %s, message = %s", Integer.valueOf(obj.hashCode()), str2));
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static void m226(String str, Object obj, String str2) {
        if (!t.m366().f407) {
            return;
        }
        String str3 = "Moat" + str;
        Object[] objArr = new Object[2];
        objArr[0] = obj == null ? "null" : Integer.valueOf(obj.hashCode());
        objArr[1] = str2;
        Log.println(2, str3, String.format("id = %s, message = %s", objArr));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static void m221(String str, Object obj, String str2, Exception exc) {
        if (t.m366().f406) {
            Log.e("Moat" + str, String.format("id = %s, message = %s", Integer.valueOf(obj.hashCode()), str2), exc);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static void m223(String str, String str2) {
        if (!t.m366().f406 && ((j) MoatAnalytics.getInstance()).f345) {
            int i = 2;
            if (str.equals("[ERROR] ")) {
                i = 6;
            }
            Log.println(i, "MoatAnalytics", str + str2);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static String m227(View view) {
        return view != null ? view.getClass().getSimpleName() + "@" + view.hashCode() : "null";
    }
}
