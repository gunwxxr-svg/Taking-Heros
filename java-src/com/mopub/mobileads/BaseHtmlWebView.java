package com.mopub.mobileads;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.AudienceNetworkActivity;
import com.mopub.common.AdReport;
import com.mopub.common.Constants;
import com.mopub.common.logging.MoPubLog;
import com.mopub.network.Networking;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class BaseHtmlWebView extends BaseWebView implements ViewGestureDetector.UserClickListener {
    private boolean mClicked;
    private final ViewGestureDetector mViewGestureDetector;

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseHtmlWebView(Context context, AdReport adReport) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, adReport, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V");
    }

    static /* synthetic */ ViewGestureDetector access$000(BaseHtmlWebView x0) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;->access$000(Lcom/mopub/mobileads/BaseHtmlWebView;)Lcom/mopub/mobileads/ViewGestureDetector;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (ViewGestureDetector) DexBridge.generateEmptyObject("Lcom/mopub/mobileads/ViewGestureDetector;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->access$000(Lcom/mopub/mobileads/BaseHtmlWebView;)Lcom/mopub/mobileads/ViewGestureDetector;");
        ViewGestureDetector viewGestureDetector = x0.mViewGestureDetector;
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->access$000(Lcom/mopub/mobileads/BaseHtmlWebView;)Lcom/mopub/mobileads/ViewGestureDetector;");
        return viewGestureDetector;
    }

    private void disableScrollingAndZoom() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;->disableScrollingAndZoom()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->disableScrollingAndZoom()V");
            safedk_BaseHtmlWebView_disableScrollingAndZoom_2258de47ed7c1482a356e1082fb504c2();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->disableScrollingAndZoom()V");
        }
    }

    private void safedk_webview_BaseHtmlWebView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(String p1) {
        Logger.d("MoPubNetwork|SafeDK: Partial-Network> Lcom/mopub/mobileads/BaseHtmlWebView;->safedk_webview_BaseHtmlWebView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled("com.mopub")) {
            NetworkBridge.logWebviewLoadURLRequest(this, p1);
            super.loadUrl(p1);
        }
    }

    @Override // com.mopub.mobileads.BaseWebView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mopub");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public void init(boolean isScrollable) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;->init(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->init(Z)V");
            safedk_BaseHtmlWebView_init_613ac209a8861bb1576718257a4507c2(isScrollable);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->init(Z)V");
        }
    }

    void initializeOnTouchListener(boolean isScrollable) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;->initializeOnTouchListener(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->initializeOnTouchListener(Z)V");
            safedk_BaseHtmlWebView_initializeOnTouchListener_c164fed90503d2cc7f5554749cb3f6c1(isScrollable);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->initializeOnTouchListener(Z)V");
        }
    }

    void loadHtmlResponse(String htmlResponse) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;->loadHtmlResponse(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->loadHtmlResponse(Ljava/lang/String;)V");
            safedk_BaseHtmlWebView_loadHtmlResponse_8bc9ffc57ffa986aef5f5cd7bdcf35b5(htmlResponse);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->loadHtmlResponse(Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;->loadUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->loadUrl(Ljava/lang/String;)V");
            safedk_BaseHtmlWebView_loadUrl_18d1f131d798b1141d618d8f774b7244(url);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->loadUrl(Ljava/lang/String;)V");
        }
    }

    @Override // com.mopub.mobileads.BaseWebView, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.mopub.mobileads.ViewGestureDetector.UserClickListener
    public void onResetUserClick() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;->onResetUserClick()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->onResetUserClick()V");
            safedk_BaseHtmlWebView_onResetUserClick_7fe4a6755205b31e5e11ec73014ea419();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->onResetUserClick()V");
        }
    }

    @Override // com.mopub.mobileads.ViewGestureDetector.UserClickListener
    public void onUserClick() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;->onUserClick()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->onUserClick()V");
            safedk_BaseHtmlWebView_onUserClick_abcf77f6b45b4a6856fe9364d199a944();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->onUserClick()V");
        }
    }

    @Override // com.mopub.mobileads.ViewGestureDetector.UserClickListener
    public boolean wasClicked() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;->wasClicked()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->wasClicked()Z");
        boolean zSafedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a = safedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->wasClicked()Z");
        return zSafedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BaseHtmlWebView(Context p1, AdReport p2, StartTimeStats p3) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/BaseHtmlWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/BaseHtmlWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V")) {
            return;
        }
        super(p1);
        disableScrollingAndZoom();
        getSettings().setJavaScriptEnabled(true);
        this.mViewGestureDetector = new ViewGestureDetector(p1, this, p2);
        this.mViewGestureDetector.setUserClickListener(this);
        enablePlugins(true);
        setBackgroundColor(0);
    }

    public void safedk_BaseHtmlWebView_init_613ac209a8861bb1576718257a4507c2(boolean p0) {
        initializeOnTouchListener(p0);
    }

    public void safedk_BaseHtmlWebView_loadUrl_18d1f131d798b1141d618d8f774b7244(String p0) {
        if (p0 != null) {
            MoPubLog.d("Loading url: " + p0);
            if (p0.startsWith("javascript:")) {
                safedk_webview_BaseHtmlWebView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(p0);
            }
        }
    }

    private void safedk_BaseHtmlWebView_disableScrollingAndZoom_2258de47ed7c1482a356e1082fb504c2() {
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        getSettings().setSupportZoom(false);
    }

    void safedk_BaseHtmlWebView_loadHtmlResponse_8bc9ffc57ffa986aef5f5cd7bdcf35b5(String p0) {
        MoPubNetworkBridge.webviewLoadDataWithBaseURL(this, Networking.getBaseUrlScheme() + "://" + Constants.HOST + "/", p0, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
    }

    void safedk_BaseHtmlWebView_initializeOnTouchListener_c164fed90503d2cc7f5554749cb3f6c1(final boolean p0) {
        setOnTouchListener(new View.OnTouchListener() { // from class: com.mopub.mobileads.BaseHtmlWebView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                BaseHtmlWebView.access$000(BaseHtmlWebView.this).sendTouchEvent(event);
                return event.getAction() == 2 && !p0;
            }
        });
    }

    public void safedk_BaseHtmlWebView_onUserClick_abcf77f6b45b4a6856fe9364d199a944() {
        this.mClicked = true;
    }

    public void safedk_BaseHtmlWebView_onResetUserClick_7fe4a6755205b31e5e11ec73014ea419() {
        this.mClicked = false;
    }

    public boolean safedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a() {
        return this.mClicked;
    }
}
