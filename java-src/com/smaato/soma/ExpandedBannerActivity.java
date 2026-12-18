package com.smaato.soma;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.AbstractBannerPackage;
import com.smaato.soma.bannerutilities.RedirectingWebViewClient;
import com.smaato.soma.bannerutilities.RichMediaBanner;
import com.smaato.soma.bannerutilities.VideoChromeDelegate;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.views.CustomWebView;
import com.smaato.soma.interstitial.InterstitialBannerView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class ExpandedBannerActivity extends Activity implements VideoChromeDelegate {
    public static final String EXTRA_URL = "string_url";
    private static final String TAG = "ExpandedBannerActivity";
    public static WeakReference<AbstractBannerPackage> currentPackageRef;
    View.OnTouchListener WebViewTouchListener;
    private BaseView bannerView;
    private ImageButton goBackwardButton;
    private ImageButton goForwardButton;
    private boolean isClosing;
    private boolean isFirstTimeLoading;
    private boolean isRedirectedInFirstTimeLoading;
    private ImageButton openButton;
    private String pageTitle;
    private ImageButton reloadButton;
    private RelativeLayout root;
    private TextView titleView;
    private WebView webView;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ExpandedBannerActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ExpandedBannerActivity;-><clinit>()V");
            safedk_ExpandedBannerActivity_clinit_d5fe6024267ce5f3961f92adf4f2955d();
            startTimeStats.stopMeasure("Lcom/smaato/soma/ExpandedBannerActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExpandedBannerActivity() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ExpandedBannerActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/ExpandedBannerActivity;-><init>()V");
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.smaato");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ExpandedBannerActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ExpandedBannerActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_ExpandedBannerActivity_onCreate_244eaf19ef264ff23481151497875dea(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/smaato/soma/ExpandedBannerActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ExpandedBannerActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ExpandedBannerActivity;->onDestroy()V");
        safedk_ExpandedBannerActivity_onDestroy_02cc3bbf06928fe4db76fb2e62711ff7();
        startTimeStats.stopMeasure("Lcom/smaato/soma/ExpandedBannerActivity;->onDestroy()V");
    }

    private ExpandedBannerActivity(StartTimeStats p1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ExpandedBannerActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/ExpandedBannerActivity;-><init>()V")) {
            this.WebViewTouchListener = new View.OnTouchListener() { // from class: com.smaato.soma.ExpandedBannerActivity.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(final View v, final MotionEvent event) {
                    return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.ExpandedBannerActivity.1.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Boolean process() throws Exception {
                            switch (event.getAction()) {
                                case 0:
                                case 1:
                                    if (!v.hasFocus()) {
                                        v.requestFocus();
                                    }
                                    break;
                            }
                            return false;
                        }
                    }.execute().booleanValue();
                }
            };
            this.openButton = null;
            this.titleView = null;
            this.pageTitle = null;
            this.bannerView = null;
            this.reloadButton = null;
            this.goForwardButton = null;
            this.goBackwardButton = null;
            this.webView = null;
            this.isClosing = false;
            this.isFirstTimeLoading = true;
            this.isRedirectedInFirstTimeLoading = false;
            this.root = null;
        }
    }

    static void safedk_ExpandedBannerActivity_clinit_d5fe6024267ce5f3961f92adf4f2955d() {
        currentPackageRef = null;
    }

    public AbstractBannerPackage getCurrentPackage() {
        if (currentPackageRef == null) {
            AbstractBannerPackage dummyPackage = new AbstractBannerPackage() { // from class: com.smaato.soma.ExpandedBannerActivity.2
                @Override // com.smaato.soma.bannerutilities.AbstractBannerPackage
                protected String createPage(ReceivedBannerInterface receivedBanner, int width, int height, boolean isFullScreen) {
                    return null;
                }
            };
            WebView webView = new WebView(this);
            RedirectingWebViewClient webViewClient = new RedirectingWebViewClient(this, dummyPackage);
            webView.setWebViewClient(webViewClient);
            dummyPackage.initWebChromeClient();
            dummyPackage.setView(webView);
            webView.setWebChromeClient(dummyPackage.getWebChromeClient());
            webView.getSettings().setJavaScriptEnabled(true);
            Bundle extras = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
            if (extras != null) {
                String url = extras.getString(EXTRA_URL, "");
                if (!webViewClient.redirectURL(url)) {
                    SmaatoSOMASDKNetworkBridge.webviewLoadUrl(webView, url);
                } else {
                    finish();
                }
            }
            currentPackageRef = new WeakReference<>(dummyPackage);
        }
        return currentPackageRef.get();
    }

    public boolean isClosing() {
        return this.isClosing;
    }

    public void setIsClosing(boolean isClosing) {
        this.isClosing = isClosing;
    }

    protected void safedk_ExpandedBannerActivity_onCreate_244eaf19ef264ff23481151497875dea(Bundle p0) {
        super.onCreate(p0);
        Bundle extras = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
        if (currentPackageRef != null && extras != null && extras.containsKey(EXTRA_URL)) {
            currentPackageRef.clear();
            currentPackageRef = null;
        }
        AbstractBannerPackage currentPackage = getCurrentPackage();
        if (currentPackage == null || currentPackage.hasBeenRedirected()) {
            finish();
            return;
        }
        boolean isOrmma = currentPackage.isOrmma() && currentPackage.getOrmmaConnector() != null && (currentPackage instanceof RichMediaBanner);
        setIsClosing(false);
        if (getActionBar() != null) {
            getActionBar().hide();
        }
        this.bannerView = currentPackage.getBannerView();
        this.webView = currentPackage.getView();
        if (this.webView != null && this.webView.getParent() != null) {
            ((ViewGroup) this.webView.getParent()).removeView(this.webView);
        }
        setContentView(isOrmma ? R.layout.expanded_banner_activity_mraid : R.layout.expanded_banner_activity);
        ViewGroup webViewContainer = (ViewGroup) findViewById(R.id.webViewContainer);
        WebView webView = this.webView;
        if (webView != null) {
            webViewContainer.addView(webView);
        }
        if (isOrmma) {
            currentPackage.getOrmmaConnector().setWebView(this.webView);
            currentPackage.getOrmmaConnector().notifySizeChanged("expanded");
        } else {
            initTopBar();
            initBottomBar();
            currentPackage.setChromeClientDelegate(this);
            this.webView.setOnTouchListener(this.WebViewTouchListener);
        }
        this.webView.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        currentPackage.setBrowserContext(new WeakReference<>(this));
        if (this.bannerView != null) {
            this.bannerView.mAttachedToWindow = true;
        }
    }

    private void initTopBar() {
        findViewById(R.id.closeButton).setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.ExpandedBannerActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Debugger.showLog(new LogMessage(ExpandedBannerActivity.TAG, "ExpandedBannerActivity being finish invoked from manageCloseButton", 1, DebugCategory.DEBUG));
                ExpandedBannerActivity.this.exitCurrentActivity();
            }
        });
        this.openButton = (ImageButton) findViewById(R.id.openButton);
        this.openButton.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.ExpandedBannerActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (ExpandedBannerActivity.this.bannerView == null) {
                    ActivityIntentHandler.openBrowserApp(ExpandedBannerActivity.this.webView.getUrl(), ExpandedBannerActivity.this);
                    return;
                }
                AbstractBannerPackage currentPackage = ExpandedBannerActivity.this.getCurrentPackage();
                if (currentPackage != null) {
                    currentPackage.setIsOrmmaCloseMsgSent(true);
                }
                Message msg = ExpandedBannerActivity.this.bannerView.getBannerAnimatorHandler().obtainMessage(108);
                ExpandedBannerActivity.this.bannerView.getBannerAnimatorHandler().sendMessage(msg);
            }
        });
        this.openButton.setEnabled(false);
        this.titleView = (TextView) findViewById(R.id.titleView);
        this.titleView.setText(R.string.loading);
    }

    private void initBottomBar() {
        this.goForwardButton = (ImageButton) findViewById(R.id.goForwardButton);
        this.goForwardButton.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.ExpandedBannerActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (ExpandedBannerActivity.this.webView.canGoForward()) {
                    ExpandedBannerActivity.this.webView.goForward();
                }
            }
        });
        this.goBackwardButton = (ImageButton) findViewById(R.id.goBackwardButton);
        this.goBackwardButton.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.ExpandedBannerActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (ExpandedBannerActivity.this.webView.canGoBack()) {
                    ExpandedBannerActivity.this.webView.goBack();
                }
            }
        });
        this.reloadButton = (ImageButton) findViewById(R.id.reloadButton);
        this.reloadButton.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.ExpandedBannerActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ExpandedBannerActivity.this.webView.reload();
            }
        });
    }

    public void exitCurrentActivity() {
        try {
            clearViews();
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "ExpandedBannerActivity cleanup failed", 1, DebugCategory.DEBUG));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.webView != null) {
            this.webView.onResume();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        if (this.webView != null) {
            this.webView.onPause();
        }
        super.onPause();
    }

    public void safedk_ExpandedBannerActivity_onDestroy_02cc3bbf06928fe4db76fb2e62711ff7() {
        try {
            closeView();
            getCurrentPackage().setBrowserContext(null);
            if (this.webView != null) {
                if (this.root != null) {
                    this.root.removeView(this.webView);
                }
                this.webView.setFocusable(true);
                this.webView.removeAllViews();
                this.webView.clearHistory();
            }
            System.gc();
        } catch (Exception e) {
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Debugger.showLog(new LogMessage(TAG, "ExpandedBannerActivity onBackPressed() invoked", 1, DebugCategory.DEBUG));
        exitCurrentActivity();
    }

    public void closeView() {
        if (!this.isClosing) {
            setIsClosing(true);
            final AbstractBannerPackage currentPackage = getCurrentPackage();
            if (currentPackage != null) {
                if (!currentPackage.isOrmmaCloseMsgSent() && this.bannerView != null) {
                    Message msg = this.bannerView.getBannerAnimatorHandler().obtainMessage(102);
                    this.bannerView.getBannerAnimatorHandler().sendMessage(msg);
                }
                if (currentPackage.isOrmma() && this.bannerView != null) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ExpandedBannerActivity.8
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            CustomWebView temp = (CustomWebView) currentPackage.getView();
                            ((ViewGroup) temp.getParent()).removeView(temp);
                            BaseView baseView = ExpandedBannerActivity.this.bannerView;
                            if (temp != null) {
                                baseView.addView(temp);
                            }
                            temp.onResume();
                            temp.setOnKeyListener(null);
                            if (!(ExpandedBannerActivity.this.bannerView instanceof InterstitialBannerView)) {
                                currentPackage.getOrmmaConnector().notifySizeChanged("default");
                            }
                            return null;
                        }
                    }.execute();
                }
            }
        }
    }

    public final void clearViews() {
        final WebView tempViewToClear;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.ExpandedBannerActivity.9
        });
        AbstractBannerPackage currentPackage = getCurrentPackage();
        if (currentPackage != null && (tempViewToClear = currentPackage.getView()) != null) {
            synchronized (tempViewToClear) {
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.ExpandedBannerActivity.10
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Void process() throws Exception {
                        if (Build.VERSION.SDK_INT < 18) {
                            tempViewToClear.clearView();
                        } else {
                            SmaatoSOMASDKNetworkBridge.webviewLoadUrl(tempViewToClear, "about:blank");
                        }
                        tempViewToClear.setWebChromeClient(null);
                        return null;
                    }
                }.execute();
            }
        }
    }

    @Override // com.smaato.soma.bannerutilities.VideoChromeDelegate
    public void onTitleReceived(String pageTitle) {
        this.pageTitle = pageTitle;
    }

    @Override // com.smaato.soma.bannerutilities.VideoChromeDelegate
    public void onProgressChanged(WebView view, int newProgress) {
        boolean canGoBackRedirected = true;
        if (newProgress == 100) {
            if (this.isFirstTimeLoading) {
                this.isFirstTimeLoading = false;
                if (view.canGoBack()) {
                    this.isRedirectedInFirstTimeLoading = true;
                }
            }
            this.openButton.setEnabled(true);
            this.reloadButton.setEnabled(true);
            if (!view.canGoBack() || (this.isRedirectedInFirstTimeLoading && !view.canGoBackOrForward(-2))) {
                canGoBackRedirected = false;
            }
            this.goBackwardButton.setVisibility(canGoBackRedirected ? 0 : 8);
            this.goForwardButton.setVisibility(view.canGoForward() ? 0 : 8);
            if (this.pageTitle != null) {
                this.titleView.setText(this.pageTitle);
                return;
            } else {
                this.titleView.setText(view.getUrl());
                return;
            }
        }
        this.openButton.setEnabled(false);
        this.reloadButton.setEnabled(false);
        this.goBackwardButton.setVisibility(8);
        this.goForwardButton.setVisibility(8);
    }

    @Override // com.smaato.soma.bannerutilities.VideoChromeDelegate
    public void onRedirection(boolean success) {
        AbstractBannerPackage currentPackage = getCurrentPackage();
        if (currentPackage != null) {
            if (currentPackage.pageLoadFailed && !success) {
                currentPackage.showPageFailed();
                currentPackage.setChromeClientDelegate(null);
            } else if (success) {
                if (this.titleView != null) {
                    this.titleView.setText(R.string.loading);
                }
                currentPackage.setChromeClientDelegate(null);
                exitCurrentActivity();
            }
            currentPackage.pageLoadFailed = false;
        }
    }
}
