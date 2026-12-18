package com.mopub.mobileads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.AudienceNetworkActivity;
import com.mopub.common.Constants;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.util.Utils;
import com.mopub.network.Networking;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
class VastWebView extends BaseWebView {

    @Nullable
    VastWebViewClickListener mVastWebViewClickListener;

    /* JADX INFO: loaded from: classes4.dex */
    interface VastWebViewClickListener {
        void onVastWebViewClick();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    VastWebView(Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastWebView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastWebView;-><init>(Landroid/content/Context;)V");
    }

    @NonNull
    static VastWebView createView(@NonNull Context context, @NonNull VastResource vastResource) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastWebView;->createView(Landroid/content/Context;Lcom/mopub/mobileads/VastResource;)Lcom/mopub/mobileads/VastWebView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (VastWebView) DexBridge.generateEmptyObject("Lcom/mopub/mobileads/VastWebView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastWebView;->createView(Landroid/content/Context;Lcom/mopub/mobileads/VastResource;)Lcom/mopub/mobileads/VastWebView;");
        VastWebView vastWebViewSafedk_VastWebView_createView_6242081ef897cd1a4612b785e4970938 = safedk_VastWebView_createView_6242081ef897cd1a4612b785e4970938(context, vastResource);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastWebView;->createView(Landroid/content/Context;Lcom/mopub/mobileads/VastResource;)Lcom/mopub/mobileads/VastWebView;");
        return vastWebViewSafedk_VastWebView_createView_6242081ef897cd1a4612b785e4970938;
    }

    private void disableScrollingAndZoom() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastWebView;->disableScrollingAndZoom()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastWebView;->disableScrollingAndZoom()V");
            safedk_VastWebView_disableScrollingAndZoom_b8ee5405f1ae50f87f9f1fe4204ff7ac();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastWebView;->disableScrollingAndZoom()V");
        }
    }

    @Override // com.mopub.mobileads.BaseWebView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mopub");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @NonNull
    @VisibleForTesting
    @Deprecated
    VastWebViewClickListener getVastWebViewClickListener() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastWebView;->getVastWebViewClickListener()Lcom/mopub/mobileads/VastWebView$VastWebViewClickListener;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastWebView;->getVastWebViewClickListener()Lcom/mopub/mobileads/VastWebView$VastWebViewClickListener;");
        VastWebViewClickListener vastWebViewClickListenerSafedk_VastWebView_getVastWebViewClickListener_33a2182e48bb10c3225cf42d6bbc8e13 = safedk_VastWebView_getVastWebViewClickListener_33a2182e48bb10c3225cf42d6bbc8e13();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastWebView;->getVastWebViewClickListener()Lcom/mopub/mobileads/VastWebView$VastWebViewClickListener;");
        return vastWebViewClickListenerSafedk_VastWebView_getVastWebViewClickListener_33a2182e48bb10c3225cf42d6bbc8e13;
    }

    void loadData(String data) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastWebView;->loadData(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastWebView;->loadData(Ljava/lang/String;)V");
            safedk_VastWebView_loadData_0fca547982e757b3ec1e840dd1189b14(data);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastWebView;->loadData(Ljava/lang/String;)V");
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

    void setVastWebViewClickListener(@NonNull VastWebViewClickListener vastWebViewClickListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastWebView;->setVastWebViewClickListener(Lcom/mopub/mobileads/VastWebView$VastWebViewClickListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastWebView;->setVastWebViewClickListener(Lcom/mopub/mobileads/VastWebView$VastWebViewClickListener;)V");
            safedk_VastWebView_setVastWebViewClickListener_f5bba5b08b5838d29e65579bc2fbc04e(vastWebViewClickListener);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastWebView;->setVastWebViewClickListener(Lcom/mopub/mobileads/VastWebView$VastWebViewClickListener;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VastWebView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastWebView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/VastWebView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        disableScrollingAndZoom();
        getSettings().setJavaScriptEnabled(true);
        enablePlugins(true);
        setBackgroundColor(0);
        setOnTouchListener(new VastWebViewOnTouchListener());
        setId((int) Utils.generateUniqueId());
    }

    void safedk_VastWebView_loadData_0fca547982e757b3ec1e840dd1189b14(String p0) {
        MoPubNetworkBridge.webviewLoadDataWithBaseURL(this, Networking.getBaseUrlScheme() + "://" + Constants.HOST + "/", p0, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
    }

    void safedk_VastWebView_setVastWebViewClickListener_f5bba5b08b5838d29e65579bc2fbc04e(VastWebViewClickListener p0) {
        this.mVastWebViewClickListener = p0;
    }

    private void safedk_VastWebView_disableScrollingAndZoom_b8ee5405f1ae50f87f9f1fe4204ff7ac() {
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        getSettings().setSupportZoom(false);
        setScrollBarStyle(0);
    }

    @NonNull
    static VastWebView safedk_VastWebView_createView_6242081ef897cd1a4612b785e4970938(Context p0, VastResource p1) {
        Preconditions.checkNotNull(p0);
        Preconditions.checkNotNull(p1);
        VastWebView webView = new VastWebView(p0);
        p1.initializeWebView(webView);
        return webView;
    }

    /* JADX INFO: loaded from: classes4.dex */
    class VastWebViewOnTouchListener implements View.OnTouchListener {
        private boolean mClickStarted;

        VastWebViewOnTouchListener() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            switch (event.getAction()) {
                case 0:
                    this.mClickStarted = true;
                    return false;
                case 1:
                    if (this.mClickStarted) {
                        this.mClickStarted = false;
                        if (VastWebView.this.mVastWebViewClickListener != null) {
                            VastWebView.this.mVastWebViewClickListener.onVastWebViewClick();
                        }
                    }
                    return false;
                default:
                    return false;
            }
        }
    }

    @NonNull
    @VisibleForTesting
    @Deprecated
    VastWebViewClickListener safedk_VastWebView_getVastWebViewClickListener_33a2182e48bb10c3225cf42d6bbc8e13() {
        return this.mVastWebViewClickListener;
    }
}
