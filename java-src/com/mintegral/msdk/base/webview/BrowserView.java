package com.mintegral.msdk.base.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.c;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.k;
import com.mintegral.msdk.base.utils.l;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class BrowserView extends LinearLayout {
    private String a;
    private ProgressBar b;
    private WebView c;
    private ToolBar d;
    private a e;
    private CampaignEx f;

    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a();

        void a(String str);

        boolean b(String str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BrowserView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BrowserView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BrowserView(Context context, CampaignEx campaignEx) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, campaignEx, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
    }

    static /* synthetic */ WebView a(BrowserView browserView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->a(Lcom/mintegral/msdk/base/webview/BrowserView;)Landroid/webkit/WebView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new WebView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->a(Lcom/mintegral/msdk/base/webview/BrowserView;)Landroid/webkit/WebView;");
        WebView webViewSafedk_BrowserView_a_f82c6cddc42b50b5e926480fad6571c5 = safedk_BrowserView_a_f82c6cddc42b50b5e926480fad6571c5(browserView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->a(Lcom/mintegral/msdk/base/webview/BrowserView;)Landroid/webkit/WebView;");
        return webViewSafedk_BrowserView_a_f82c6cddc42b50b5e926480fad6571c5;
    }

    static /* synthetic */ String a(BrowserView browserView, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->a(Lcom/mintegral/msdk/base/webview/BrowserView;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->a(Lcom/mintegral/msdk/base/webview/BrowserView;Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_BrowserView_a_c9ca0eb6c6de0a84cde9da1df0f9efe4 = safedk_BrowserView_a_c9ca0eb6c6de0a84cde9da1df0f9efe4(browserView, str);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->a(Lcom/mintegral/msdk/base/webview/BrowserView;Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_BrowserView_a_c9ca0eb6c6de0a84cde9da1df0f9efe4;
    }

    static /* synthetic */ ToolBar b(BrowserView browserView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->b(Lcom/mintegral/msdk/base/webview/BrowserView;)Lcom/mintegral/msdk/base/webview/ToolBar;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (ToolBar) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/base/webview/ToolBar;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->b(Lcom/mintegral/msdk/base/webview/BrowserView;)Lcom/mintegral/msdk/base/webview/ToolBar;");
        ToolBar toolBarSafedk_BrowserView_b_db893f1e8469e7f96bc4bb2127944600 = safedk_BrowserView_b_db893f1e8469e7f96bc4bb2127944600(browserView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->b(Lcom/mintegral/msdk/base/webview/BrowserView;)Lcom/mintegral/msdk/base/webview/ToolBar;");
        return toolBarSafedk_BrowserView_b_db893f1e8469e7f96bc4bb2127944600;
    }

    static /* synthetic */ String c(BrowserView browserView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->c(Lcom/mintegral/msdk/base/webview/BrowserView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->c(Lcom/mintegral/msdk/base/webview/BrowserView;)Ljava/lang/String;");
        String strSafedk_BrowserView_c_de2f43229b90057a08cb0c3ab1acb9a4 = safedk_BrowserView_c_de2f43229b90057a08cb0c3ab1acb9a4(browserView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->c(Lcom/mintegral/msdk/base/webview/BrowserView;)Ljava/lang/String;");
        return strSafedk_BrowserView_c_de2f43229b90057a08cb0c3ab1acb9a4;
    }

    static /* synthetic */ a d(BrowserView browserView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->d(Lcom/mintegral/msdk/base/webview/BrowserView;)Lcom/mintegral/msdk/base/webview/BrowserView$a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->d(Lcom/mintegral/msdk/base/webview/BrowserView;)Lcom/mintegral/msdk/base/webview/BrowserView$a;");
        a aVarSafedk_BrowserView_d_82dcaa306604290a89f08f8374856acc = safedk_BrowserView_d_82dcaa306604290a89f08f8374856acc(browserView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->d(Lcom/mintegral/msdk/base/webview/BrowserView;)Lcom/mintegral/msdk/base/webview/BrowserView$a;");
        return aVarSafedk_BrowserView_d_82dcaa306604290a89f08f8374856acc;
    }

    static /* synthetic */ ProgressBar e(BrowserView browserView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->e(Lcom/mintegral/msdk/base/webview/BrowserView;)Lcom/mintegral/msdk/base/webview/ProgressBar;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (ProgressBar) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/base/webview/ProgressBar;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->e(Lcom/mintegral/msdk/base/webview/BrowserView;)Lcom/mintegral/msdk/base/webview/ProgressBar;");
        ProgressBar progressBarSafedk_BrowserView_e_f7e988701babd992aa87ba6a527136e8 = safedk_BrowserView_e_f7e988701babd992aa87ba6a527136e8(browserView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->e(Lcom/mintegral/msdk/base/webview/BrowserView;)Lcom/mintegral/msdk/base/webview/ProgressBar;");
        return progressBarSafedk_BrowserView_e_f7e988701babd992aa87ba6a527136e8;
    }

    public void init() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->init()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->init()V");
            safedk_BrowserView_init_43f866bdb600e46e5aceb1a497b091e2();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->init()V");
        }
    }

    public void loadUrl(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->loadUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->loadUrl(Ljava/lang/String;)V");
            safedk_BrowserView_loadUrl_f8cd7ad430d68c2671a2c33e9324353f(str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->loadUrl(Ljava/lang/String;)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setListener(a aVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->setListener(Lcom/mintegral/msdk/base/webview/BrowserView$a;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->setListener(Lcom/mintegral/msdk/base/webview/BrowserView$a;)V");
            safedk_BrowserView_setListener_9d84c5e5f471f6ed08d512f92fe46d81(aVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->setListener(Lcom/mintegral/msdk/base/webview/BrowserView$a;)V");
        }
    }

    public void setWebView(WebView webView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;->setWebView(Landroid/webkit/WebView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/BrowserView;->setWebView(Landroid/webkit/WebView;)V");
            safedk_BrowserView_setWebView_c16f42a2663de02c4b50ce02899a2333(webView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/BrowserView;->setWebView(Landroid/webkit/WebView;)V");
        }
    }

    static String safedk_BrowserView_a_c9ca0eb6c6de0a84cde9da1df0f9efe4(BrowserView p0, String p1) {
        p0.a = p1;
        return p1;
    }

    static WebView safedk_BrowserView_a_f82c6cddc42b50b5e926480fad6571c5(BrowserView p0) {
        return p0.c;
    }

    static ToolBar safedk_BrowserView_b_db893f1e8469e7f96bc4bb2127944600(BrowserView p0) {
        return p0.d;
    }

    static String safedk_BrowserView_c_de2f43229b90057a08cb0c3ab1acb9a4(BrowserView p0) {
        return p0.a;
    }

    static a safedk_BrowserView_d_82dcaa306604290a89f08f8374856acc(BrowserView p0) {
        return p0.e;
    }

    static ProgressBar safedk_BrowserView_e_f7e988701babd992aa87ba6a527136e8(BrowserView p0) {
        return p0.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BrowserView(Context p1, CampaignEx p2, StartTimeStats p3) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;Lcom/mintegral/msdk/base/entity/CampaignEx;)V")) {
            return;
        }
        super(p1);
        this.f = p2;
        init();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BrowserView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            init();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BrowserView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/base/webview/BrowserView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            init();
        }
    }

    public void safedk_BrowserView_setListener_9d84c5e5f471f6ed08d512f92fe46d81(a p0) {
        this.e = p0;
    }

    public void safedk_BrowserView_loadUrl_f8cd7ad430d68c2671a2c33e9324353f(String p0) {
        MintegralNetworkBridge.webviewLoadUrl(this.c, p0);
    }

    public void safedk_BrowserView_setWebView_c16f42a2663de02c4b50ce02899a2333(WebView p0) {
        this.c = p0;
    }

    public void safedk_BrowserView_init_43f866bdb600e46e5aceb1a497b091e2() {
        WebChromeClient webChromeClient;
        setOrientation(1);
        setGravity(17);
        this.b = new ProgressBar(getContext());
        this.b.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        try {
            if (this.c == null) {
                WebView webView = new WebView(getContext());
                webView.getSettings().setJavaScriptEnabled(true);
                webView.getSettings().setCacheMode(-1);
                webView.setDownloadListener(new MTGDownloadListener(this.f));
                webView.setWebViewClient(new WebViewClient() { // from class: com.mintegral.msdk.base.webview.BrowserView.2
                    @Override // android.webkit.WebViewClient
                    public void onLoadResource(WebView view, String url) {
                        super.onLoadResource(view, url);
                        CreativeInfoManager.onResourceLoaded("com.mintegral.msdk", view, url);
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                        return CreativeInfoManager.onWebViewResponse("com.mintegral.msdk", url, super.shouldInterceptRequest(view, url));
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                        h.b("BrowserView", "开始! = " + str);
                        BrowserView.a(BrowserView.this, str);
                        if (BrowserView.d(BrowserView.this) != null) {
                            BrowserView.d(BrowserView.this).a(str);
                        }
                        BrowserView.e(BrowserView.this).setVisible(true);
                        BrowserView.e(BrowserView.this).setProgressState(5);
                    }

                    @Override // android.webkit.WebViewClient
                    public final boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                        h.b("BrowserView", "js大跳! = " + str);
                        BrowserView.b(BrowserView.this).getItem("backward").setEnabled(true);
                        BrowserView.b(BrowserView.this).getItem("forward").setEnabled(false);
                        if (BrowserView.d(BrowserView.this) != null) {
                            BrowserView.d(BrowserView.this).b(str);
                        }
                        WebView.HitTestResult hitTestResult = webView2.getHitTestResult();
                        if (hitTestResult != null && hitTestResult.getType() == 7) {
                            h.b("BrowserView", "hint");
                        }
                        return false;
                    }
                });
                if (c.j() <= 10) {
                    webChromeClient = new WebChromeClient() { // from class: com.mintegral.msdk.base.webview.BrowserView.3
                        @Override // android.webkit.WebChromeClient
                        public final void onProgressChanged(WebView webView2, int i) {
                            if (i == 100) {
                                BrowserView.e(BrowserView.this).setProgressState(7);
                                new Handler().postDelayed(new Runnable() { // from class: com.mintegral.msdk.base.webview.BrowserView.3.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        BrowserView.e(BrowserView.this).setVisible(false);
                                    }
                                }, 200L);
                            }
                        }

                        @Override // android.webkit.WebChromeClient
                        public final boolean onJsAlert(WebView webView2, String str, String str2, JsResult jsResult) {
                            return true;
                        }

                        @Override // android.webkit.WebChromeClient
                        public final boolean onJsConfirm(WebView webView2, String str, String str2, JsResult jsResult) {
                            return true;
                        }

                        @Override // android.webkit.WebChromeClient
                        public final boolean onJsPrompt(WebView webView2, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                            return true;
                        }
                    };
                } else {
                    webChromeClient = new WebChromeClient() { // from class: com.mintegral.msdk.base.webview.BrowserView.4
                        @Override // android.webkit.WebChromeClient
                        public final void onProgressChanged(WebView webView2, int i) {
                            if (i == 100) {
                                BrowserView.e(BrowserView.this).setProgressState(7);
                                new Handler().postDelayed(new Runnable() { // from class: com.mintegral.msdk.base.webview.BrowserView.4.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        BrowserView.e(BrowserView.this).setVisible(false);
                                    }
                                }, 200L);
                            }
                        }
                    };
                }
                webView.setWebChromeClient(webChromeClient);
                this.c = webView;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            this.c.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            h.c("BrowserView", "webview is error", th);
        }
        this.d = new ToolBar(getContext());
        this.d.setLayoutParams(new LinearLayout.LayoutParams(-1, l.a(getContext(), 40.0f)));
        this.d.setBackgroundColor(-1);
        this.b.initResource(true);
        ProgressBar progressBar = this.b;
        if (progressBar != null) {
            addView(progressBar);
        }
        WebView webView2 = this.c;
        if (webView2 != null) {
            addView(webView2);
        }
        ToolBar toolBar = this.d;
        if (toolBar != null) {
            addView(toolBar);
        }
        this.d.getItem("backward").setEnabled(false);
        this.d.getItem("forward").setEnabled(false);
        this.d.setOnItemClickListener(new View.OnClickListener() { // from class: com.mintegral.msdk.base.webview.BrowserView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowserView.a(BrowserView.this).stopLoading();
                String str = (String) view.getTag();
                if (TextUtils.equals(str, "backward")) {
                    BrowserView.b(BrowserView.this).getItem("forward").setEnabled(true);
                    if (BrowserView.a(BrowserView.this).canGoBack()) {
                        BrowserView.a(BrowserView.this).goBack();
                    }
                    BrowserView.b(BrowserView.this).getItem("backward").setEnabled(BrowserView.a(BrowserView.this).canGoBack());
                    return;
                }
                if (TextUtils.equals(str, "forward")) {
                    BrowserView.b(BrowserView.this).getItem("backward").setEnabled(true);
                    if (BrowserView.a(BrowserView.this).canGoForward()) {
                        BrowserView.a(BrowserView.this).goForward();
                    }
                    BrowserView.b(BrowserView.this).getItem("forward").setEnabled(BrowserView.a(BrowserView.this).canGoForward());
                    return;
                }
                if (TextUtils.equals(str, "refresh")) {
                    BrowserView.b(BrowserView.this).getItem("backward").setEnabled(BrowserView.a(BrowserView.this).canGoBack());
                    BrowserView.b(BrowserView.this).getItem("forward").setEnabled(BrowserView.a(BrowserView.this).canGoForward());
                    MintegralNetworkBridge.webviewLoadUrl(BrowserView.a(BrowserView.this), BrowserView.c(BrowserView.this));
                } else if (TextUtils.equals(str, "exits") && BrowserView.d(BrowserView.this) != null) {
                    BrowserView.d(BrowserView.this).a();
                }
            }
        });
    }

    public static final class MTGDownloadListener implements DownloadListener {
        private CampaignEx campaignEx;
        private String title;

        public MTGDownloadListener(CampaignEx campaignEx) {
            this.campaignEx = campaignEx;
        }

        public MTGDownloadListener() {
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            k.a(this.title, str, this.campaignEx);
        }
    }
}
