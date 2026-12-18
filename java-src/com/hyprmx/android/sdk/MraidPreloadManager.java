package com.hyprmx.android.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.hyprmx.android.sdk.activity.HyprMXMraidViewController;
import com.hyprmx.android.sdk.activity.HyprMXWebView;
import com.hyprmx.android.sdk.activity.OfferViewerHandler;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.utility.HyprMXErrorType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.MraidJSInterface;
import com.hyprmx.android.sdk.utility.OfferJSInterface;
import com.hyprmx.android.sdk.utility.OnJSEventListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class MraidPreloadManager implements OfferViewerHandler.OfferViewerHandlerListener {
    private boolean a = true;
    private int b;
    private String c;
    private Runnable d;
    private OfferViewerHandler e;
    private HyprMXWebView f;
    private MraidPreloadManagerListener g;
    private String h;
    private String i;
    public boolean pageReadyCalled;

    /* JADX INFO: loaded from: classes3.dex */
    public interface MraidPreloadManagerListener {
        void onHandleMraidPreloadErrorInActivity();
    }

    static /* synthetic */ int d(MraidPreloadManager mraidPreloadManager) {
        int i = mraidPreloadManager.b;
        mraidPreloadManager.b = i - 1;
        return i;
    }

    @Override // com.hyprmx.android.sdk.activity.OfferViewerHandler.OfferViewerHandlerListener
    public void onHandleMessageTimeOut() {
        if (HyprMXMraidViewController.MraidDisplayType.NOT_DISPLAYED.equals(HyprMXMraidViewController.mraidDisplayType)) {
            DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeUnspecified, "Page load timeout. pageReady was not called for preloaded mraid offer.", 3);
            a("page ready was not called for preloaded mraid offer.");
        }
    }

    public void setMraidPreloadManagerListener(MraidPreloadManagerListener mraidPreloadManagerListener) {
        this.g = mraidPreloadManagerListener;
    }

    MraidPreloadManager(OfferViewerHandler handler) {
        this.e = handler;
    }

    public void preloadMraidOffer(final Offer offer, Context context, HyprMXWebView webview) {
        HyprMXMraidViewController.mraidDisplayType = HyprMXMraidViewController.MraidDisplayType.NOT_DISPLAYED;
        if (canReusePreloadedWebView(offer)) {
            HyprMXLog.d("Mraid offer is already preloaded or is being preloaded");
            this.e.removeCallbacksAndMessages(null);
            if (!this.pageReadyCalled) {
                this.e.startPageReadyTimer(offer.preloadMraidPageReadyTimeout * 1000);
            }
        } else {
            HyprMXLog.d("preloadMraidOffer for offer id " + offer.id);
            if (this.f != null) {
                this.f.stopLoading();
                HyprMXNetworkBridge.webviewLoadUrl(this.f, "about:blank");
            }
            this.e.setOfferViewerHandlerListener(this);
            this.b++;
            this.c = offer.getRewardToken();
            this.a = false;
            this.pageReadyCalled = false;
            this.e.removeCallbacksAndMessages(null);
            this.f = webview;
            this.f.initializeWebViewSettings(context);
            this.f.setWebViewClient(new WebViewClient() { // from class: com.hyprmx.android.sdk.MraidPreloadManager.1
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.hyprmx", view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView view, String url) {
                    Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/MraidPreloadManager$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    HyprMXNetworkBridge.webViewOnPageFinished(view, url);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/MraidPreloadManager$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_MraidPreloadManager$1_onPageFinished_510157228a27d64bc653e8967451add4(view, url);
                    startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/MraidPreloadManager$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.hyprmx", url, super.shouldInterceptRequest(view, url));
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView view, String url, Bitmap favicon) {
                    HyprMXLog.d("WebView onPageStarted for url - " + url);
                    MraidPreloadManager.this.i = url;
                    MraidPreloadManager.this.e.startPageReadyTimer(offer.preloadMraidPageReadyTimeout * 1000);
                }

                public void safedk_MraidPreloadManager$1_onPageFinished_510157228a27d64bc653e8967451add4(WebView p0, String p1) {
                    HyprMXLog.d("WebView onPageFinished for url - " + p1);
                    MraidPreloadManager.this.h = p1;
                    if (MraidPreloadManager.this.a) {
                        HyprMXLog.i("Mraid offer was cleared before WebView was finished loading.");
                        return;
                    }
                    if (!"about:blank".equals(p1)) {
                        if (MraidPreloadManager.this.b > 0) {
                            MraidPreloadManager.d(MraidPreloadManager.this);
                            HyprMXLog.d("Mraid Preloading finished. Firing mraid ready events.");
                            HyprMXNetworkBridge.webviewLoadUrl(p0, "javascript:if (typeof hyprmx !== 'undefined') { hyprmx.fireStateChangeEvent('default');hyprmx.fireReadyEvent();} else {AndroidOfferViewerJavascriptInterface.hyprmxFailedToLoadError();}");
                            return;
                        }
                        return;
                    }
                    HyprMXLog.i("about:blank finished loading so ignoring firing MRAID events.");
                }

                @Override // android.webkit.WebViewClient
                @TargetApi(23)
                public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                    if (error != null) {
                        MraidPreloadManager.this.a("onReceivedError called while loading in MRAID offer: " + ((Object) error.getDescription()));
                    } else {
                        MraidPreloadManager.this.a("onReceivedError called while loading in MRAID offer");
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                    if (request.getUrl() != null && request.getUrl().toString().equals(MraidPreloadManager.this.i)) {
                        MraidPreloadManager.this.a("onReceivedHttpError called while loading in MRAID offer");
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                    MraidPreloadManager.this.a("deprecated onReceivedError called while loading in MRAID offer: " + description);
                }
            });
            com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().getOfferJSInterface().setOnJSEventListener(new OnJSEventListener() { // from class: com.hyprmx.android.sdk.MraidPreloadManager.2
                @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
                public final void pageReady() {
                    MraidPreloadManager.this.e.post(new Runnable() { // from class: com.hyprmx.android.sdk.MraidPreloadManager.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            HyprMXLog.d("PAGE READY for Preloaded Mraid");
                            MraidPreloadManager.this.pageReadyCalled = true;
                            MraidPreloadManager.this.e.finishPageReadyTimeout();
                        }
                    });
                }

                @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
                public final void onError() {
                    MraidPreloadManager.this.e.post(new Runnable() { // from class: com.hyprmx.android.sdk.MraidPreloadManager.2.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            MraidPreloadManager.this.a("onError called from js for preloaded mraid");
                        }
                    });
                }

                @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
                public final void onHyprMXFailedToLoadError() {
                    if (Build.VERSION.SDK_INT <= 22 && !"about:blank".equals(MraidPreloadManager.this.h)) {
                        MraidPreloadManager.this.e.post(new Runnable() { // from class: com.hyprmx.android.sdk.MraidPreloadManager.2.3
                            @Override // java.lang.Runnable
                            public final void run() {
                                MraidPreloadManager.this.a("hyprmx is undefined error for preloading MRAID offer.");
                            }
                        });
                    }
                }
            });
            String playerRequestBodyString = DependencyHolder.a().b.getPlayerRequestBodyString(offer.id, offer.getTransactionId(), offer.getRewardToken());
            String str = offer.preloadPlayerUrl;
            this.f.addJavascriptInterface(com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().getOfferJSInterface(), OfferJSInterface.JS_INTERFACE);
            this.f.addJavascriptInterface(com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().getMraidJSInterface(), MraidJSInterface.MRAID_JS_INTERFACE);
            HyprMXNetworkBridge.webviewPostUrl(this.f, str, playerRequestBodyString.getBytes());
        }
        this.d = new Runnable() { // from class: com.hyprmx.android.sdk.MraidPreloadManager.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MraidPreloadManager.this.f != null && HyprMXMraidViewController.MraidDisplayType.NOT_DISPLAYED.equals(HyprMXMraidViewController.mraidDisplayType)) {
                    HyprMXLog.d("WebView cache timeout reached so clearing preloaded WebView.");
                    MraidPreloadManager.this.clearPreloadedMraidOffer(false);
                }
            }
        };
        this.e.postDelayed(this.d, offer.webviewTimeout * 1000);
    }

    public boolean canReusePreloadedWebView(Offer offer) {
        return (offer.getRewardToken() == null || !offer.getRewardToken().equals(this.c) || this.f == null) ? false : true;
    }

    public void clearPreloadedMraidOffer(boolean offerBeingViewed) {
        this.e.removeCallbacksAndMessages(null);
        if (!this.a) {
            if (this.d != null) {
                this.d = null;
            }
            if (this.f != null) {
                if (!offerBeingViewed) {
                    HyprMXNetworkBridge.webviewLoadUrl(this.f, "about:blank");
                    HyprMXLog.d("preloaded mraid offer is cleared");
                } else {
                    HyprMXLog.d("invalidating cache after offer is displayed");
                }
                this.f = null;
                com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().resetInstanceFields();
            }
            this.g = null;
            this.pageReadyCalled = false;
            this.a = true;
            this.c = null;
            this.b = 0;
        }
    }

    public HyprMXWebView getWebView() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        HyprMXLog.e(str);
        this.e.finishPageReadyTimeout();
        if (this.g != null) {
            this.g.onHandleMraidPreloadErrorInActivity();
        } else {
            clearPreloadedMraidOffer(false);
        }
    }
}
