package com.hyprmx.android.sdk.graphics;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXWebViewWithClosableNavBar extends LinearLayout {
    public static final int HYPRMX_NEW_WINDOW_LINEAR_LAYOUT = 0;
    public static final int HYPRMX_NEW_WINDOW_NAVBAR = 0;
    public static final int HYPRMX_NEW_WINDOW_NAVBAR_CLOSE_BUTTON = 0;
    public static final int HYPRMX_NEW_WINDOW_WEBVIEW = 0;
    private WebView a;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;-><clinit>()V");
            safedk_HyprMXWebViewWithClosableNavBar_clinit_a28fb8ad7997dbc9e89b806dfe7cf779();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXWebViewWithClosableNavBar(Activity activity, HyprMXBaseViewController baseViewController, WebView webview) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;-><init>(Landroid/app/Activity;Lcom/hyprmx/android/sdk/activity/HyprMXBaseViewController;Landroid/webkit/WebView;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(activity, baseViewController, webview, startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;-><init>(Landroid/app/Activity;Lcom/hyprmx/android/sdk/activity/HyprMXBaseViewController;Landroid/webkit/WebView;)V");
    }

    public WebView getWebView() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->getWebView()Landroid/webkit/WebView;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return new WebView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->getWebView()Landroid/webkit/WebView;");
        WebView webViewSafedk_HyprMXWebViewWithClosableNavBar_getWebView_3325dc32ce16a0e0187d17744367ed4b = safedk_HyprMXWebViewWithClosableNavBar_getWebView_3325dc32ce16a0e0187d17744367ed4b();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->getWebView()Landroid/webkit/WebView;");
        return webViewSafedk_HyprMXWebViewWithClosableNavBar_getWebView_3325dc32ce16a0e0187d17744367ed4b;
    }

    public void loadUrl(String clickThroughUrl) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->loadUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->loadUrl(Ljava/lang/String;)V");
            safedk_HyprMXWebViewWithClosableNavBar_loadUrl_4528630661572cf4096f7e0d04e0ec54(clickThroughUrl);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->loadUrl(Ljava/lang/String;)V");
        }
    }

    public void notifyTransportOfWebView(Message resultMsg) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->notifyTransportOfWebView(Landroid/os/Message;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->notifyTransportOfWebView(Landroid/os/Message;)V");
            safedk_HyprMXWebViewWithClosableNavBar_notifyTransportOfWebView_1dd92c650c63e07d5b0d31c1eca2727c(resultMsg);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->notifyTransportOfWebView(Landroid/os/Message;)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean popWebViewFromBackStack(HyprMXBaseViewController baseViewController) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->popWebViewFromBackStack(Lcom/hyprmx/android/sdk/activity/HyprMXBaseViewController;)Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->popWebViewFromBackStack(Lcom/hyprmx/android/sdk/activity/HyprMXBaseViewController;)Z");
        boolean zSafedk_HyprMXWebViewWithClosableNavBar_popWebViewFromBackStack_38d7f2a89d0e23c124c6ed4be479dd93 = safedk_HyprMXWebViewWithClosableNavBar_popWebViewFromBackStack_38d7f2a89d0e23c124c6ed4be479dd93(baseViewController);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->popWebViewFromBackStack(Lcom/hyprmx/android/sdk/activity/HyprMXBaseViewController;)Z");
        return zSafedk_HyprMXWebViewWithClosableNavBar_popWebViewFromBackStack_38d7f2a89d0e23c124c6ed4be479dd93;
    }

    public void removeWebView() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->removeWebView()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->removeWebView()V");
            safedk_HyprMXWebViewWithClosableNavBar_removeWebView_a8c6b20a3ec18de9fdfba57a7e3cb1b3();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;->removeWebView()V");
        }
    }

    static void safedk_HyprMXWebViewWithClosableNavBar_clinit_a28fb8ad7997dbc9e89b806dfe7cf779() {
        HYPRMX_NEW_WINDOW_LINEAR_LAYOUT = Utils.generateViewIdCompat();
        HYPRMX_NEW_WINDOW_NAVBAR = Utils.generateViewIdCompat();
        HYPRMX_NEW_WINDOW_NAVBAR_CLOSE_BUTTON = Utils.generateViewIdCompat();
        HYPRMX_NEW_WINDOW_WEBVIEW = Utils.generateViewIdCompat();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private HyprMXWebViewWithClosableNavBar(Activity p1, final HyprMXBaseViewController p2, WebView p3, StartTimeStats p4) {
        super(p1);
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;-><init>(Landroid/app/Activity;Lcom/hyprmx/android/sdk/activity/HyprMXBaseViewController;Landroid/webkit/WebView;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/graphics/HyprMXWebViewWithClosableNavBar;-><init>(Landroid/app/Activity;Lcom/hyprmx/android/sdk/activity/HyprMXBaseViewController;Landroid/webkit/WebView;)V")) {
            return;
        }
        super(p1);
        setId(HYPRMX_NEW_WINDOW_LINEAR_LAYOUT);
        setOrientation(1);
        setBackgroundColor(-16777216);
        RelativeLayout relativeLayout = new RelativeLayout(p1);
        relativeLayout.setId(HYPRMX_NEW_WINDOW_NAVBAR);
        relativeLayout.setBackgroundColor(-16777216);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.setMargins(HyprMXViewUtilities.convertDpToPixel(10, p1), 0, 0, 0);
        HyprMXCloseButton hyprMXCloseButton = new HyprMXCloseButton(p1);
        hyprMXCloseButton.setId(HYPRMX_NEW_WINDOW_NAVBAR_CLOSE_BUTTON);
        hyprMXCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HyprMXLog.d("Closing new window.");
                p2.removeNewClosableWebViewAndResumeOffer(true);
            }
        });
        if (hyprMXCloseButton != null) {
            relativeLayout.addView(hyprMXCloseButton, layoutParams);
        }
        this.a = p3;
        this.a.setId(HYPRMX_NEW_WINDOW_WEBVIEW);
        this.a.getSettings().setJavaScriptEnabled(true);
        this.a.getSettings().setDomStorageEnabled(true);
        this.a.setWebViewClient(new WebViewClient() { // from class: com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar.2
            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded("com.hyprmx", view, url);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.hyprmx", url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView view, String url, Bitmap favicon) {
                HyprMXLog.d("onPageStarted for url: " + url);
                p2.startNewActivityIfApplicable(view, url, true);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView view, String url) {
                HyprMXLog.d("shouldOverrideUrlLoading for url: " + url);
                return p2.startNewActivityIfApplicable(view, url, true);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                HyprMXLog.e("Error loading url, " + failingUrl + " with error message, " + description);
                HyprMXWebViewWithClosableNavBar.this.popWebViewFromBackStack(p2);
            }
        });
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, HyprMXViewUtilities.convertDpToPixel(45, p1));
        if (relativeLayout != null) {
            addView(relativeLayout, layoutParams2);
        }
        View view = this.a;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        if (view != null) {
            addView(view, layoutParams3);
        }
    }

    public boolean safedk_HyprMXWebViewWithClosableNavBar_popWebViewFromBackStack_38d7f2a89d0e23c124c6ed4be479dd93(HyprMXBaseViewController p0) {
        if (this.a.canGoBack()) {
            HyprMXLog.d("HyprMXWebViewWithClosableNavBar WebView going back. WebView going back.");
            this.a.goBack();
        } else {
            HyprMXLog.d("HyprMXWebViewWithClosableNavBar - hiding and showing primary.");
            p0.removeNewClosableWebViewAndResumeOffer(true);
        }
        return true;
    }

    public void safedk_HyprMXWebViewWithClosableNavBar_notifyTransportOfWebView_1dd92c650c63e07d5b0d31c1eca2727c(Message p0) {
        ((WebView.WebViewTransport) p0.obj).setWebView(this.a);
        p0.sendToTarget();
    }

    public void safedk_HyprMXWebViewWithClosableNavBar_loadUrl_4528630661572cf4096f7e0d04e0ec54(String p0) {
        HyprMXNetworkBridge.webviewLoadUrl(this.a, p0);
    }

    public WebView safedk_HyprMXWebViewWithClosableNavBar_getWebView_3325dc32ce16a0e0187d17744367ed4b() {
        return this.a;
    }

    public void safedk_HyprMXWebViewWithClosableNavBar_removeWebView_a8c6b20a3ec18de9fdfba57a7e3cb1b3() {
        if (this.a != null) {
            this.a.destroy();
        }
    }
}
