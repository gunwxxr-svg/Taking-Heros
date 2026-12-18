package com.mopub.mobileads;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import com.mopub.common.AdReport;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class HtmlInterstitialWebView extends BaseHtmlWebView {
    private Handler mHandler;

    /* JADX WARN: Illegal instructions before constructor call */
    public HtmlInterstitialWebView(Context context, AdReport adReport) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/HtmlInterstitialWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, adReport, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/HtmlInterstitialWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V");
    }

    private void postHandlerRunnable(Runnable r) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/HtmlInterstitialWebView;->postHandlerRunnable(Ljava/lang/Runnable;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/HtmlInterstitialWebView;->postHandlerRunnable(Ljava/lang/Runnable;)V");
            safedk_HtmlInterstitialWebView_postHandlerRunnable_ed7b91abaf80b132e9451194117e3fb7(r);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/HtmlInterstitialWebView;->postHandlerRunnable(Ljava/lang/Runnable;)V");
        }
    }

    @Override // com.mopub.mobileads.BaseHtmlWebView, com.mopub.mobileads.BaseWebView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mopub");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public void init(CustomEventInterstitial.CustomEventInterstitialListener customEventInterstitialListener, boolean isScrollable, String redirectUrl, String clickthroughUrl, String dspCreativeId) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/HtmlInterstitialWebView;->init(Lcom/mopub/mobileads/CustomEventInterstitial$CustomEventInterstitialListener;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/HtmlInterstitialWebView;->init(Lcom/mopub/mobileads/CustomEventInterstitial$CustomEventInterstitialListener;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_HtmlInterstitialWebView_init_fc261f0b0e43b509b069689295dfe92a(customEventInterstitialListener, isScrollable, redirectUrl, clickthroughUrl, dspCreativeId);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/HtmlInterstitialWebView;->init(Lcom/mopub/mobileads/CustomEventInterstitial$CustomEventInterstitialListener;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // com.mopub.mobileads.BaseHtmlWebView, com.mopub.mobileads.BaseWebView, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private HtmlInterstitialWebView(Context p1, AdReport p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/HtmlInterstitialWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/HtmlInterstitialWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V")) {
        } else {
            super(p1, p2);
            this.mHandler = new Handler();
        }
    }

    public void safedk_HtmlInterstitialWebView_init_fc261f0b0e43b509b069689295dfe92a(CustomEventInterstitial.CustomEventInterstitialListener p0, boolean p1, String p2, String p3, String p4) {
        super.init(p1);
        HtmlInterstitialWebViewListener htmlInterstitialWebViewListener = new HtmlInterstitialWebViewListener(p0);
        HtmlWebViewClient htmlWebViewClient = new HtmlWebViewClient(htmlInterstitialWebViewListener, this, p3, p2, p4);
        setWebViewClient(htmlWebViewClient);
    }

    private void safedk_HtmlInterstitialWebView_postHandlerRunnable_ed7b91abaf80b132e9451194117e3fb7(Runnable p0) {
        this.mHandler.post(p0);
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class HtmlInterstitialWebViewListener implements HtmlWebViewListener {
        private final CustomEventInterstitial.CustomEventInterstitialListener mCustomEventInterstitialListener;

        public HtmlInterstitialWebViewListener(CustomEventInterstitial.CustomEventInterstitialListener customEventInterstitialListener) {
            this.mCustomEventInterstitialListener = customEventInterstitialListener;
        }

        @Override // com.mopub.mobileads.HtmlWebViewListener
        public void onLoaded(BaseHtmlWebView mHtmlWebView) {
            this.mCustomEventInterstitialListener.onInterstitialLoaded();
        }

        @Override // com.mopub.mobileads.HtmlWebViewListener
        public void onFailed(MoPubErrorCode errorCode) {
            this.mCustomEventInterstitialListener.onInterstitialFailed(errorCode);
        }

        @Override // com.mopub.mobileads.HtmlWebViewListener
        public void onClicked() {
            this.mCustomEventInterstitialListener.onInterstitialClicked();
        }

        @Override // com.mopub.mobileads.HtmlWebViewListener
        public void onCollapsed() {
        }
    }
}
