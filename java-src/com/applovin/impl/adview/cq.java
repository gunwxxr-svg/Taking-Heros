package com.applovin.impl.adview;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class cq extends WebView {
    /* JADX WARN: Illegal instructions before constructor call */
    public cq(cr crVar, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cq;-><init>(Lcom/applovin/impl/adview/cr;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(crVar, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cq;-><init>(Lcom/applovin/impl/adview/cr;Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cq(cr p1, Context p2, StartTimeStats p3) {
        super(p2);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cq;-><init>(Lcom/applovin/impl/adview/cr;Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/cq;-><init>(Lcom/applovin/impl/adview/cr;Landroid/content/Context;)V")) {
            return;
        }
        super(p2);
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        setWebViewClient(p1);
        setWebChromeClient(new WebChromeClient());
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
    }

    public void a(String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cq;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cq;->a(Ljava/lang/String;)V");
            safedk_cq_a_1c9019f71f027c30e50e46055a4d6be7(str);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cq;->a(Ljava/lang/String;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.g);
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_cq_a_1c9019f71f027c30e50e46055a4d6be7(String p0) {
        AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, "/", p0, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, "");
    }
}
