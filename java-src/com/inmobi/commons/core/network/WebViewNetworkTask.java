package com.inmobi.commons.core.network;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class WebViewNetworkTask {
    private static final String d = null;
    public c a;
    public WebViewClient b;
    public NetworkTaskWebView c;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/network/WebViewNetworkTask;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/network/WebViewNetworkTask;-><clinit>()V");
            safedk_WebViewNetworkTask_clinit_d33421dee8346fc110d109aeede6a987();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/network/WebViewNetworkTask;-><clinit>()V");
        }
    }

    static void safedk_WebViewNetworkTask_clinit_d33421dee8346fc110d109aeede6a987() {
        d = WebViewNetworkTask.class.getSimpleName();
    }

    public WebViewNetworkTask(c cVar, WebViewClient webViewClient) {
        this.b = webViewClient;
        this.a = cVar;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class NetworkTaskWebView extends WebView {
        public boolean a;
        final /* synthetic */ WebViewNetworkTask b;

        /* JADX WARN: Illegal instructions before constructor call */
        public NetworkTaskWebView(WebViewNetworkTask webViewNetworkTask, Context context) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/network/WebViewNetworkTask$NetworkTaskWebView;-><init>(Lcom/inmobi/commons/core/network/WebViewNetworkTask;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(webViewNetworkTask, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/network/WebViewNetworkTask$NetworkTaskWebView;-><init>(Lcom/inmobi/commons/core/network/WebViewNetworkTask;Landroid/content/Context;)V");
        }

        @Override // android.webkit.WebView
        public void destroy() {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/network/WebViewNetworkTask$NetworkTaskWebView;->destroy()V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                super.destroy();
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/network/WebViewNetworkTask$NetworkTaskWebView;->destroy()V");
            safedk_WebViewNetworkTask$NetworkTaskWebView_destroy_0ada6782d4a7956deb2b963537797336();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/network/WebViewNetworkTask$NetworkTaskWebView;->destroy()V");
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent me) {
            DexBridge.isSDKEnabled(com.safedk.android.utils.b.l);
            DetectTouchUtils.webViewOnTouch(this, me);
            return super.dispatchTouchEvent(me);
        }

        @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private NetworkTaskWebView(WebViewNetworkTask p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/network/WebViewNetworkTask$NetworkTaskWebView;-><init>(Lcom/inmobi/commons/core/network/WebViewNetworkTask;Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/commons/core/network/WebViewNetworkTask$NetworkTaskWebView;-><init>(Lcom/inmobi/commons/core/network/WebViewNetworkTask;Landroid/content/Context;)V")) {
                this.b = p1;
                super(p2);
            } else {
                this.b = p1;
            }
        }

        public void safedk_WebViewNetworkTask$NetworkTaskWebView_destroy_0ada6782d4a7956deb2b963537797336() {
            this.a = true;
            super.destroy();
        }
    }
}
