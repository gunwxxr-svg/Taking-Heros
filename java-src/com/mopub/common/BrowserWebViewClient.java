package com.mopub.common;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Drawables;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
class BrowserWebViewClient extends WebViewClient {
    private static final EnumSet<UrlAction> SUPPORTED_URL_ACTIONS = null;

    @NonNull
    private MoPubBrowser mMoPubBrowser;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/BrowserWebViewClient;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/BrowserWebViewClient;-><clinit>()V");
            safedk_BrowserWebViewClient_clinit_cde94d4cd16474eba4a08fa680f6ddb7();
            startTimeStats.stopMeasure("Lcom/mopub/common/BrowserWebViewClient;-><clinit>()V");
        }
    }

    public static EnumSet safedk_EnumSet_of_af3da1cde0f66f0b56b06ae4a5fc69a2(Enum p0, Enum[] p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Ljava/util/EnumSet;->of(Ljava/lang/Enum;[Ljava/lang/Enum;)Ljava/util/EnumSet;");
        return p0 == null ? (EnumSet) DexBridge.generateEmptyObject("Ljava/util/EnumSet;") : EnumSet.of(p0, p1);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.mopub", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/BrowserWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        MoPubNetworkBridge.webViewOnPageFinished(view, url);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/BrowserWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_BrowserWebViewClient_onPageFinished_cbd5fc88a4bb8659a9e867663d028624(view, url);
        startTimeStats.stopMeasure("Lcom/mopub/common/BrowserWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.mopub", url, super.shouldInterceptRequest(view, url));
    }

    static void safedk_BrowserWebViewClient_clinit_cde94d4cd16474eba4a08fa680f6ddb7() {
        SUPPORTED_URL_ACTIONS = safedk_EnumSet_of_af3da1cde0f66f0b56b06ae4a5fc69a2(UrlAction.HANDLE_PHONE_SCHEME, new UrlAction[]{UrlAction.OPEN_APP_MARKET, UrlAction.OPEN_IN_APP_BROWSER, UrlAction.HANDLE_SHARE_TWEET, UrlAction.FOLLOW_DEEP_LINK_WITH_FALLBACK, UrlAction.FOLLOW_DEEP_LINK});
    }

    public BrowserWebViewClient(@NonNull MoPubBrowser moPubBrowser) {
        this.mMoPubBrowser = moPubBrowser;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        MoPubLog.d("MoPubBrowser error: " + description);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        if (TextUtils.isEmpty(url)) {
            return false;
        }
        UrlHandler urlHandler = new UrlHandler.Builder().withSupportedUrlActions(SUPPORTED_URL_ACTIONS).withoutMoPubBrowser().withResultActions(new UrlHandler.ResultActions() { // from class: com.mopub.common.BrowserWebViewClient.1
            @Override // com.mopub.common.UrlHandler.ResultActions
            public void urlHandlingSucceeded(@NonNull String url2, @NonNull UrlAction urlAction) {
                if (urlAction.equals(UrlAction.OPEN_IN_APP_BROWSER)) {
                    MoPubNetworkBridge.webviewLoadUrl(BrowserWebViewClient.this.mMoPubBrowser.getWebView(), url2);
                } else {
                    BrowserWebViewClient.this.mMoPubBrowser.finish();
                }
            }

            @Override // com.mopub.common.UrlHandler.ResultActions
            public void urlHandlingFailed(@NonNull String url2, @NonNull UrlAction lastFailedUrlAction) {
            }
        }).build();
        return urlHandler.handleResolvedUrl(this.mMoPubBrowser.getApplicationContext(), url, true, null);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        this.mMoPubBrowser.getForwardButton().setImageDrawable(Drawables.UNRIGHT_ARROW.createDrawable(this.mMoPubBrowser));
    }

    public void safedk_BrowserWebViewClient_onPageFinished_cbd5fc88a4bb8659a9e867663d028624(WebView p0, String p1) {
        Drawable backImageDrawable;
        Drawable forwardImageDrawable;
        super.onPageFinished(p0, p1);
        if (p0.canGoBack()) {
            backImageDrawable = Drawables.LEFT_ARROW.createDrawable(this.mMoPubBrowser);
        } else {
            backImageDrawable = Drawables.UNLEFT_ARROW.createDrawable(this.mMoPubBrowser);
        }
        this.mMoPubBrowser.getBackButton().setImageDrawable(backImageDrawable);
        if (p0.canGoForward()) {
            forwardImageDrawable = Drawables.RIGHT_ARROW.createDrawable(this.mMoPubBrowser);
        } else {
            forwardImageDrawable = Drawables.UNRIGHT_ARROW.createDrawable(this.mMoPubBrowser);
        }
        this.mMoPubBrowser.getForwardButton().setImageDrawable(forwardImageDrawable);
    }
}
