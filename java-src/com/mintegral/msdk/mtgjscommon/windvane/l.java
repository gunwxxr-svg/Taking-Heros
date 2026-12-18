package com.mintegral.msdk.mtgjscommon.windvane;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: WindVaneWebViewClient.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends com.mintegral.msdk.mtgjscommon.base.b {
    public static boolean b;
    protected String a = null;
    private int c = 0;
    private c d;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/l;-><clinit>()V");
            safedk_l_clinit_8e10a1e58c5f758907176e8ab3ceb568();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/l;-><clinit>()V");
        }
    }

    @Override // com.mintegral.msdk.mtgjscommon.base.b, android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.mintegral.msdk", view, url);
    }

    @Override // com.mintegral.msdk.mtgjscommon.base.b, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/l;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/l;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        WebResourceResponse webResourceResponseSafedk_l_shouldInterceptRequest_80f4a0b41da90bc7b52c3109f55dba1a = safedk_l_shouldInterceptRequest_80f4a0b41da90bc7b52c3109f55dba1a(webView, str);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/l;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse("com.mintegral.msdk", str, webResourceResponseSafedk_l_shouldInterceptRequest_80f4a0b41da90bc7b52c3109f55dba1a);
    }

    static void safedk_l_clinit_8e10a1e58c5f758907176e8ab3ceb568() {
        b = true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.a = str;
        if (this.d != null) {
            this.d.e();
        }
    }

    public WebResourceResponse safedk_l_shouldInterceptRequest_80f4a0b41da90bc7b52c3109f55dba1a(WebView p0, String p1) {
        WebResourceResponse webResourceResponseA = a(p1);
        if (webResourceResponseA == null) {
            return super.shouldInterceptRequest(p0, p1);
        }
        com.mintegral.msdk.base.utils.h.b("WindVaneWebViewClient", "find WebResourceResponse url is " + p1);
        return webResourceResponseA;
    }

    private static WebResourceResponse a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && j.d(str)) {
                com.mintegral.msdk.base.utils.h.b("WindVaneWebViewClient", "is image " + str);
                Bitmap bitmapA = com.mintegral.msdk.base.common.c.b.a(com.mintegral.msdk.base.controller.a.d().i()).a(str);
                com.mintegral.msdk.base.utils.h.b("WindVaneWebViewClient", "find image from cache " + str);
                if (bitmapA != null && !bitmapA.isRecycled()) {
                    return new WebResourceResponse(j.e(str), AudienceNetworkActivity.WEBVIEW_ENCODING, com.mintegral.msdk.base.common.c.a.a(bitmapA));
                }
            }
        } catch (Throwable th) {
        }
        return null;
    }
}
