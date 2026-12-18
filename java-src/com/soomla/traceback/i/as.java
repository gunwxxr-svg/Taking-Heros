package com.soomla.traceback.i;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaNetworkBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.WebViewClientWrapper;

/* JADX INFO: loaded from: classes4.dex */
public class as extends WebViewClient implements WebViewClientWrapper {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private WebViewClient f996;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String f997;

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/as;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.soomla")) {
            super.onLoadResource(webView, str);
            return;
        }
        CreativeInfoManager.onResourceLoaded("com.soomla", webView, str);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/as;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_as_onLoadResource_146965acdc8249e24d87cc28dbee06b0(webView, str);
        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/as;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/as;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        SoomlaNetworkBridge.webViewOnPageFinished(webView, str);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/as;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_as_onPageFinished_417984f7e5baa64c52dda0820852455b(webView, str);
        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/as;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/as;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        if (!DexBridge.isSDKEnabled("com.soomla")) {
            return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/as;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        WebResourceResponse webResourceResponseSafedk_as_shouldInterceptRequest_11e20133ae060f21bbd825dc15f7e7cc = safedk_as_shouldInterceptRequest_11e20133ae060f21bbd825dc15f7e7cc(webView, str);
        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/as;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse("com.soomla", str, webResourceResponseSafedk_as_shouldInterceptRequest_11e20133ae060f21bbd825dc15f7e7cc);
    }

    public as(WebViewClient webViewClient, String str) {
        this.f996 = webViewClient;
        this.f997 = str;
    }

    @Override // com.soomla.traceback.WebViewClientWrapper
    public WebViewClient getWrappedWebViewClient() {
        return this.f996;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final String m811() {
        return this.f997;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final boolean m812() {
        return (this.f996 == null || this.f996.getClass().equals(WebViewClient.class)) ? false : true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return this.f996 != null ? this.f996.shouldOverrideUrlLoading(webView, str) : super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return this.f996 != null ? this.f996.shouldOverrideUrlLoading(webView, webResourceRequest) : super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (this.f996 != null) {
            this.f996.onPageStarted(webView, str, bitmap);
        } else {
            super.onPageStarted(webView, str, bitmap);
        }
    }

    public void safedk_as_onPageFinished_417984f7e5baa64c52dda0820852455b(WebView p0, String p1) {
        if (this.f996 != null) {
            this.f996.onPageFinished(p0, p1);
        } else {
            super.onPageFinished(p0, p1);
        }
    }

    public void safedk_as_onLoadResource_146965acdc8249e24d87cc28dbee06b0(WebView p0, String p1) {
        if (this.f996 != null) {
            this.f996.onLoadResource(p0, p1);
        } else {
            super.onLoadResource(p0, p1);
        }
    }

    public WebResourceResponse safedk_as_shouldInterceptRequest_11e20133ae060f21bbd825dc15f7e7cc(WebView p0, String p1) {
        return this.f996 != null ? this.f996.shouldInterceptRequest(p0, p1) : super.shouldInterceptRequest(p0, p1);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return this.f996 != null ? this.f996.shouldInterceptRequest(webView, webResourceRequest) : super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        if (this.f996 != null) {
            this.f996.onTooManyRedirects(webView, message, message2);
        } else {
            super.onTooManyRedirects(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        if (this.f996 != null) {
            this.f996.onReceivedError(webView, i, str, str2);
        } else {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        if (this.f996 != null) {
            this.f996.onFormResubmission(webView, message, message2);
        } else {
            super.onFormResubmission(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        if (this.f996 != null) {
            this.f996.doUpdateVisitedHistory(webView, str, z);
        } else {
            super.doUpdateVisitedHistory(webView, str, z);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (this.f996 != null) {
            this.f996.onReceivedSslError(webView, sslErrorHandler, sslError);
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        if (this.f996 != null) {
            this.f996.onReceivedClientCertRequest(webView, clientCertRequest);
        } else {
            super.onReceivedClientCertRequest(webView, clientCertRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        if (this.f996 != null) {
            this.f996.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        return this.f996 != null ? this.f996.shouldOverrideKeyEvent(webView, keyEvent) : super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        if (this.f996 != null) {
            this.f996.onUnhandledKeyEvent(webView, keyEvent);
        } else {
            super.onUnhandledKeyEvent(webView, keyEvent);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        if (this.f996 != null) {
            this.f996.onScaleChanged(webView, f, f2);
        } else {
            super.onScaleChanged(webView, f, f2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        if (this.f996 != null) {
            this.f996.onReceivedLoginRequest(webView, str, str2, str3);
        } else {
            super.onReceivedLoginRequest(webView, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        if (this.f996 != null) {
            this.f996.onPageCommitVisible(webView, str);
        } else {
            super.onPageCommitVisible(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (this.f996 != null) {
            this.f996.onReceivedError(webView, webResourceRequest, webResourceError);
        } else {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (this.f996 != null) {
            this.f996.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        } else {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }
}
