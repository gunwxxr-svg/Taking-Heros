package com.mopub.mobileads;

import android.content.Context;
import android.view.MotionEvent;
import com.mopub.common.AdReport;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class HtmlBannerWebView extends BaseHtmlWebView {
    public static final String EXTRA_AD_CLICK_DATA = "com.mopub.intent.extra.AD_CLICK_DATA";

    /* JADX WARN: Illegal instructions before constructor call */
    public HtmlBannerWebView(Context context, AdReport adReport) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/HtmlBannerWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, adReport, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/HtmlBannerWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V");
    }

    @Override // com.mopub.mobileads.BaseHtmlWebView, com.mopub.mobileads.BaseWebView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mopub");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public void init(CustomEventBanner.CustomEventBannerListener customEventBannerListener, boolean isScrollable, String redirectUrl, String clickthroughUrl, String dspCreativeId) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/HtmlBannerWebView;->init(Lcom/mopub/mobileads/CustomEventBanner$CustomEventBannerListener;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/HtmlBannerWebView;->init(Lcom/mopub/mobileads/CustomEventBanner$CustomEventBannerListener;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_HtmlBannerWebView_init_b29136ad79a90d3a3950cbbe9dbb284f(customEventBannerListener, isScrollable, redirectUrl, clickthroughUrl, dspCreativeId);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/HtmlBannerWebView;->init(Lcom/mopub/mobileads/CustomEventBanner$CustomEventBannerListener;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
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
    private HtmlBannerWebView(Context p1, AdReport p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/HtmlBannerWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/HtmlBannerWebView;-><init>(Landroid/content/Context;Lcom/mopub/common/AdReport;)V")) {
            super(p1, p2);
        }
    }

    public void safedk_HtmlBannerWebView_init_b29136ad79a90d3a3950cbbe9dbb284f(CustomEventBanner.CustomEventBannerListener p0, boolean p1, String p2, String p3, String p4) {
        super.init(p1);
        setWebViewClient(new HtmlWebViewClient(new HtmlBannerWebViewListener(p0), this, p3, p2, p4));
    }

    static class HtmlBannerWebViewListener implements HtmlWebViewListener {
        private final CustomEventBanner.CustomEventBannerListener mCustomEventBannerListener;

        public HtmlBannerWebViewListener(CustomEventBanner.CustomEventBannerListener customEventBannerListener) {
            this.mCustomEventBannerListener = customEventBannerListener;
        }

        @Override // com.mopub.mobileads.HtmlWebViewListener
        public void onLoaded(BaseHtmlWebView htmlWebView) {
            this.mCustomEventBannerListener.onBannerLoaded(htmlWebView);
        }

        @Override // com.mopub.mobileads.HtmlWebViewListener
        public void onFailed(MoPubErrorCode errorCode) {
            this.mCustomEventBannerListener.onBannerFailed(errorCode);
        }

        @Override // com.mopub.mobileads.HtmlWebViewListener
        public void onClicked() {
            this.mCustomEventBannerListener.onBannerClicked();
        }

        @Override // com.mopub.mobileads.HtmlWebViewListener
        public void onCollapsed() {
            this.mCustomEventBannerListener.onBannerCollapsed();
        }
    }
}
