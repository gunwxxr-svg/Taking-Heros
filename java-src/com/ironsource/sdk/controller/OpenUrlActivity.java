package com.ironsource.sdk.controller;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.ironsource.sdk.agent.IronSourceAdsPublisherAgent;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.utils.IronSourceAsyncHttpRequestTask;
import com.ironsource.sdk.utils.IronSourceSharedPrefHelper;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ironSourceCameraBridge;
import com.safedk.android.internal.partials.ironSourceNetworkBridge;
import com.safedk.android.internal.partials.ironSourceThreadBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class OpenUrlActivity extends Activity {
    private static final int PROGRESS_BAR_VIEW_ID = 0;
    private static final String TAG = "OpenUrlActivity";
    private static final int WEB_VIEW_VIEW_ID = 0;
    private final Runnable decorViewSettings;
    boolean isSecondaryWebview;
    private boolean mIsImmersive;
    private ProgressBar mProgressBar;
    private Handler mUiThreadHandler;
    private String mUrl;
    private IronSourceWebView mWebViewController;
    private RelativeLayout mainLayout;
    private WebView webView;

    static {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/OpenUrlActivity;-><clinit>()V");
            safedk_OpenUrlActivity_clinit_f522e07ba0f2b8daab67caa6fd172fa0();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/OpenUrlActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OpenUrlActivity() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/OpenUrlActivity;-><init>()V");
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.e);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/OpenUrlActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_OpenUrlActivity_onCreate_ee9ba4efd269900bcfed8bc4d5849eff(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/OpenUrlActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/OpenUrlActivity;->onDestroy()V");
        safedk_OpenUrlActivity_onDestroy_e1f1961972b8696fef92407bfca2e8cb();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/OpenUrlActivity;->onDestroy()V");
    }

    private OpenUrlActivity(StartTimeStats p1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/sdk/controller/OpenUrlActivity;-><init>()V")) {
            this.webView = null;
            this.mUiThreadHandler = new Handler();
            this.mIsImmersive = false;
            this.decorViewSettings = new Runnable() { // from class: com.ironsource.sdk.controller.OpenUrlActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    OpenUrlActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(OpenUrlActivity.this.mIsImmersive));
                }
            };
        }
    }

    static void safedk_OpenUrlActivity_clinit_f522e07ba0f2b8daab67caa6fd172fa0() {
        WEB_VIEW_VIEW_ID = SDKUtils.generateViewId();
        PROGRESS_BAR_VIEW_ID = SDKUtils.generateViewId();
    }

    protected void safedk_OpenUrlActivity_onCreate_ee9ba4efd269900bcfed8bc4d5849eff(Bundle p0) {
        super.onCreate(p0);
        com.ironsource.sdk.utils.Logger.i(TAG, "onCreate()");
        try {
            IronSourceAdsPublisherAgent ssaPubAgt = IronSourceAdsPublisherAgent.getInstance(this);
            this.mWebViewController = ssaPubAgt.getWebViewController();
            hideActivityTitle();
            hideActivtiyStatusBar();
            Bundle bundle = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
            this.mUrl = bundle.getString(IronSourceWebView.EXTERNAL_URL);
            this.isSecondaryWebview = bundle.getBoolean(IronSourceWebView.SECONDARY_WEB_VIEW);
            Intent intent = getIntent();
            this.mIsImmersive = safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(intent, Constants.ParametersKeys.IMMERSIVE, false);
            if (this.mIsImmersive) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.ironsource.sdk.controller.OpenUrlActivity.1
                    @Override // android.view.View.OnSystemUiVisibilityChangeListener
                    public void onSystemUiVisibilityChange(int visibility) {
                        if ((visibility & 4098) == 0) {
                            OpenUrlActivity.this.mUiThreadHandler.removeCallbacks(OpenUrlActivity.this.decorViewSettings);
                            OpenUrlActivity.this.mUiThreadHandler.postDelayed(OpenUrlActivity.this.decorViewSettings, 500L);
                        }
                    }
                });
                runOnUiThread(this.decorViewSettings);
            }
            this.mainLayout = new RelativeLayout(this);
            setContentView(this.mainLayout, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        createWebView();
    }

    private void createWebView() {
        if (this.webView == null) {
            this.webView = new WebView(getApplicationContext());
            this.webView.setId(WEB_VIEW_VIEW_ID);
            this.webView.getSettings().setJavaScriptEnabled(true);
            this.webView.setWebViewClient(new Client());
            loadUrl(this.mUrl);
        }
        if (findViewById(WEB_VIEW_VIEW_ID) == null) {
            RelativeLayout.LayoutParams webViewLayoutParams = new RelativeLayout.LayoutParams(-1, -1);
            RelativeLayout relativeLayout = this.mainLayout;
            WebView webView = this.webView;
            if (webView != null) {
                relativeLayout.addView(webView, webViewLayoutParams);
            }
        }
        createProgressBarForWebView();
        if (this.mWebViewController != null) {
            this.mWebViewController.viewableChange(true, Constants.ParametersKeys.SECONDARY);
        }
    }

    private void createProgressBarForWebView() {
        if (this.mProgressBar == null) {
            if (Build.VERSION.SDK_INT >= 11) {
                this.mProgressBar = new ProgressBar(new ContextThemeWrapper(this, R.style.Theme.Holo.Light.Dialog));
            } else {
                this.mProgressBar = new ProgressBar(this);
            }
            this.mProgressBar.setId(PROGRESS_BAR_VIEW_ID);
        }
        if (findViewById(PROGRESS_BAR_VIEW_ID) == null) {
            RelativeLayout.LayoutParams progressBarLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
            progressBarLayoutParams.addRule(13);
            this.mProgressBar.setLayoutParams(progressBarLayoutParams);
            this.mProgressBar.setVisibility(4);
            RelativeLayout relativeLayout = this.mainLayout;
            ProgressBar progressBar = this.mProgressBar;
            if (progressBar != null) {
                relativeLayout.addView(progressBar);
            }
        }
    }

    private void removeWebViewFromLayout() {
        ViewGroup parent;
        if (this.mWebViewController != null) {
            this.mWebViewController.viewableChange(false, Constants.ParametersKeys.SECONDARY);
            if (this.mainLayout != null && (parent = (ViewGroup) this.webView.getParent()) != null) {
                if (parent.findViewById(WEB_VIEW_VIEW_ID) != null) {
                    parent.removeView(this.webView);
                }
                if (parent.findViewById(PROGRESS_BAR_VIEW_ID) != null) {
                    parent.removeView(this.mProgressBar);
                }
            }
        }
    }

    private void destroyWebView() {
        if (this.webView != null) {
            this.webView.destroy();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        removeWebViewFromLayout();
    }

    public void loadUrl(String url) {
        this.webView.stopLoading();
        this.webView.clearHistory();
        try {
            ironSourceNetworkBridge.webviewLoadUrl(this.webView, url);
        } catch (Throwable e) {
            com.ironsource.sdk.utils.Logger.e(TAG, "OpenUrlActivity:: loadUrl: " + e.toString());
            ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), Constants.NATIVE_EXCEPTION_BASE_URL + e.getStackTrace()[0].getMethodName());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class Client extends WebViewClient {
        public static void safedk_OpenUrlActivity_startActivity_f3fab2e4f438d2ae99dda7510c7f3df1(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Lcom/ironsource/sdk/controller/OpenUrlActivity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, b.e);
            ironSourceCameraBridge.activityStartActivity(p0, p1);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(b.e, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity$Client;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            ironSourceNetworkBridge.webViewOnPageFinished(view, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/OpenUrlActivity$Client;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_OpenUrlActivity$Client_onPageFinished_70be1a33e4190aa7fc1ad62b86d29909(view, url);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/OpenUrlActivity$Client;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse(b.e, url, super.shouldInterceptRequest(view, url));
        }

        private Client() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            OpenUrlActivity.this.mProgressBar.setVisibility(0);
        }

        public void safedk_OpenUrlActivity$Client_onPageFinished_70be1a33e4190aa7fc1ad62b86d29909(WebView p0, String p1) {
            super.onPageFinished(p0, p1);
            OpenUrlActivity.this.mProgressBar.setVisibility(4);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            List<String> searchKeys = IronSourceSharedPrefHelper.getSupersonicPrefHelper().getSearchKeys();
            if (searchKeys != null && !searchKeys.isEmpty()) {
                for (String key : searchKeys) {
                    if (url.contains(key)) {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
                        safedk_OpenUrlActivity_startActivity_f3fab2e4f438d2ae99dda7510c7f3df1(OpenUrlActivity.this, intent);
                        OpenUrlActivity.this.mWebViewController.interceptedUrlToStore();
                        OpenUrlActivity.this.finish();
                        return true;
                    }
                }
            }
            return super.shouldOverrideUrlLoading(view, url);
        }
    }

    private void hideActivityTitle() {
        requestWindowFeature(1);
    }

    private void hideActivtiyStatusBar() {
        getWindow().setFlags(1024, 1024);
    }

    private void disableTouch() {
        getWindow().addFlags(16);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.webView.canGoBack()) {
            this.webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    protected void safedk_OpenUrlActivity_onDestroy_e1f1961972b8696fef92407bfca2e8cb() {
        super.onDestroy();
        destroyWebView();
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.isSecondaryWebview) {
            this.mWebViewController.engageEnd(Constants.ParametersKeys.SECONDARY_CLOSE);
        }
        super.finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (this.mIsImmersive && hasFocus) {
            runOnUiThread(this.decorViewSettings);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (this.mIsImmersive && (keyCode == 25 || keyCode == 24)) {
            this.mUiThreadHandler.postDelayed(this.decorViewSettings, 500L);
        }
        return super.onKeyDown(keyCode, event);
    }
}
