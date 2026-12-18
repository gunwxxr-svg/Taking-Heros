package com.mopub.mraid;

import android.net.Uri;
import android.support.annotation.NonNull;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mopub.mobileads.resource.MraidJavascript;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class MraidWebViewClient extends WebViewClient {
    private static final String MRAID_INJECTION_JAVASCRIPT = null;
    private static final String MRAID_JS = "mraid.js";

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidWebViewClient;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidWebViewClient;-><clinit>()V");
            safedk_MraidWebViewClient_clinit_6703e41fc4e5c77f22e1fe94a765b0e6();
            startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidWebViewClient;-><clinit>()V");
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.mopub", view, url);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(@NonNull WebView view, @NonNull String url) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidWebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidWebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        WebResourceResponse webResourceResponseSafedk_MraidWebViewClient_shouldInterceptRequest_ecd588484739dd7a467b50ee18b1aa9f = safedk_MraidWebViewClient_shouldInterceptRequest_ecd588484739dd7a467b50ee18b1aa9f(view, url);
        startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidWebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse("com.mopub", url, webResourceResponseSafedk_MraidWebViewClient_shouldInterceptRequest_ecd588484739dd7a467b50ee18b1aa9f);
    }

    static void safedk_MraidWebViewClient_clinit_6703e41fc4e5c77f22e1fe94a765b0e6() {
        MRAID_INJECTION_JAVASCRIPT = "javascript:" + MraidJavascript.JAVASCRIPT_SOURCE;
    }

    public WebResourceResponse safedk_MraidWebViewClient_shouldInterceptRequest_ecd588484739dd7a467b50ee18b1aa9f(WebView p0, String p1) {
        return matchesInjectionUrl(p1) ? createMraidInjectionResponse() : super.shouldInterceptRequest(p0, p1);
    }

    boolean matchesInjectionUrl(@NonNull String url) {
        Uri uri = Uri.parse(url.toLowerCase(Locale.US));
        return MRAID_JS.equals(uri.getLastPathSegment());
    }

    private WebResourceResponse createMraidInjectionResponse() {
        InputStream data = new ByteArrayInputStream(MRAID_INJECTION_JAVASCRIPT.getBytes());
        return new WebResourceResponse("text/javascript", "UTF-8", data);
    }
}
