package com.moat.analytics.mobile.cha;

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

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final String f16;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    WebView f17;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f18;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    j f19;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private final int f20;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ boolean m31(a aVar) {
        aVar.f18 = true;
        return true;
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class d {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public static final int f23 = 0;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public static final int f24 = 0;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/a$d;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/a$d;-><clinit>()V");
                safedk_a$d_clinit_77444e55cb850e8bd8feb19f2f2b17c7();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/a$d;-><clinit>()V");
            }
        }

        static void safedk_a$d_clinit_77444e55cb850e8bd8feb19f2f2b17c7() {
            f24 = 1;
            f23 = 2;
            int[] iArr = {1, 2};
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    a(Application application, int i) {
        this.f20 = i;
        this.f18 = false;
        this.f16 = String.format(Locale.ROOT, "_moatTracker%d", Integer.valueOf((int) (Math.random() * 1.0E8d)));
        this.f17 = new WebView(application);
        WebSettings settings = this.f17.getSettings();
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
            this.f19 = new j(this.f17, i == d.f23 ? j.e.f121 : j.e.f122);
        } catch (o e) {
            o.m153(e);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m37(String str) {
        if (this.f20 == d.f24) {
            this.f17.setWebViewClient(new WebViewClient() { // from class: com.moat.analytics.mobile.cha.a.2
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.moat.analytics", view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str2) {
                    Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/a$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    MoatAnalyticsNetworkBridge.webViewOnPageFinished(webView, str2);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/a$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_a$2_onPageFinished_693077e202ca526c7d9f59416cb30c99(webView, str2);
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/a$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.moat.analytics", url, super.shouldInterceptRequest(view, url));
                }

                public void safedk_a$2_onPageFinished_693077e202ca526c7d9f59416cb30c99(WebView p0, String p1) {
                    if (!a.this.f18) {
                        try {
                            a.m31(a.this);
                            a.this.f19.m122();
                        } catch (Exception e) {
                            o.m153(e);
                        }
                    }
                }
            });
            MoatAnalyticsNetworkBridge.webviewLoadData(this.f17, "<!DOCTYPE html>\n<html>\n<head lang=\"en\">\n   <meta charset=\"UTF-8\">\n   <title></title>\n</head>\n<body style=\"margin:0;padding:0;\">\n    <script src=\"https://z.moatads.com/" + str + "/moatad.js\" type=\"text/javascript\"></script>\n</body>\n</html>", AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m38(String str, Map<String, String> map, Integer num, Integer num2, Integer num3) {
        if (this.f20 == d.f23) {
            this.f17.setWebViewClient(new WebViewClient() { // from class: com.moat.analytics.mobile.cha.a.5
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.moat.analytics", view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str2) {
                    Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/a$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    MoatAnalyticsNetworkBridge.webViewOnPageFinished(webView, str2);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/a$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_a$5_onPageFinished_b64532aa656b0c97fb6cf922730d0f26(webView, str2);
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/a$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.moat.analytics", url, super.shouldInterceptRequest(view, url));
                }

                public void safedk_a$5_onPageFinished_b64532aa656b0c97fb6cf922730d0f26(WebView p0, String p1) {
                    if (!a.this.f18) {
                        try {
                            a.m31(a.this);
                            a.this.f19.m122();
                            a.this.f19.m121(a.this.f16);
                        } catch (Exception e) {
                            o.m153(e);
                        }
                    }
                }
            });
            JSONObject jSONObject = new JSONObject(map);
            MoatAnalyticsNetworkBridge.webviewLoadData(this.f17, String.format(Locale.ROOT, "<html><head></head><body><div id=\"%s\" style=\"width: %dpx; height: %dpx;\"></div><script>(function initMoatTracking(apiname, pcode, ids, duration) {var events = [];window[pcode + '_moatElToTrack'] = document.getElementById('%s');var moatapi = {'dropTime':%d,'adData': {'ids': ids, 'duration': duration, 'url': 'n/a'},'dispatchEvent': function(ev) {if (this.sendEvent) {if (events) { events.push(ev); ev = events; events = false; }this.sendEvent(ev);} else {events.push(ev);}},'dispatchMany': function(evs){for (var i=0, l=evs.length; i<l; i++) {this.dispatchEvent(evs[i]);}}};Object.defineProperty(window, apiname, {'value': moatapi});var s = document.createElement('script');s.src = 'https://z.moatads.com/' + pcode + '/moatvideo.js?' + apiname + '#' + apiname;document.body.appendChild(s);})('%s', '%s', %s, %s);</script></body></html>", "mianahwvc", num, num2, "mianahwvc", Long.valueOf(System.currentTimeMillis()), this.f16, str, jSONObject.toString(), num3), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null);
        }
    }

    a() {
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static void m33(int i, String str, Object obj, String str2) {
        if (t.m187().f186) {
            if (obj == null) {
                Log.println(i, "Moat" + str, String.format("message = %s", str2));
            } else {
                Log.println(i, "Moat" + str, String.format("id = %s, message = %s", Integer.valueOf(obj.hashCode()), str2));
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static void m34(String str, Object obj, String str2) {
        if (!t.m187().f183) {
            return;
        }
        String str3 = "Moat" + str;
        Object[] objArr = new Object[2];
        objArr[0] = obj == null ? "null" : Integer.valueOf(obj.hashCode());
        objArr[1] = str2;
        Log.println(2, str3, String.format("id = %s, message = %s", objArr));
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static void m35(String str, Object obj, String str2, Exception exc) {
        if (t.m187().f186) {
            Log.e("Moat" + str, String.format("id = %s, message = %s", Integer.valueOf(obj.hashCode()), str2), exc);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static void m30(String str, String str2) {
        if (!t.m187().f186 && ((f) MoatAnalytics.getInstance()).f62) {
            int i = 2;
            if (str.equals("[ERROR] ")) {
                i = 6;
            }
            Log.println(i, "MoatAnalytics", str + str2);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static String m32(View view) {
        return view != null ? view.getClass().getSimpleName() + "@" + view.hashCode() : "null";
    }
}
