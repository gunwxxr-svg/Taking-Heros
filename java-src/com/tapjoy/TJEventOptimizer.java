package com.tapjoy;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public class TJEventOptimizer extends WebView {
    private static String a;
    private static TJEventOptimizer b;
    private static CountDownLatch c;
    private Context d;
    private TJAdUnitJSBridge e;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJEventOptimizer;-><clinit>()V");
            safedk_TJEventOptimizer_clinit_0c5d6f12def5a46b158b605b8777cecb();
            startTimeStats.stopMeasure("Lcom/tapjoy/TJEventOptimizer;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private TJEventOptimizer(Context context) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJEventOptimizer;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ TJEventOptimizer(Context x0, byte b2) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;-><init>(Landroid/content/Context;B)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(x0, b2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJEventOptimizer;-><init>(Landroid/content/Context;B)V");
    }

    static /* synthetic */ TJEventOptimizer a(TJEventOptimizer tJEventOptimizer) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;->a(Lcom/tapjoy/TJEventOptimizer;)Lcom/tapjoy/TJEventOptimizer;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (TJEventOptimizer) DexBridge.generateEmptyObject("Lcom/tapjoy/TJEventOptimizer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJEventOptimizer;->a(Lcom/tapjoy/TJEventOptimizer;)Lcom/tapjoy/TJEventOptimizer;");
        TJEventOptimizer tJEventOptimizerSafedk_TJEventOptimizer_a_54e0a510006980158c469c929358c58c = safedk_TJEventOptimizer_a_54e0a510006980158c469c929358c58c(tJEventOptimizer);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJEventOptimizer;->a(Lcom/tapjoy/TJEventOptimizer;)Lcom/tapjoy/TJEventOptimizer;");
        return tJEventOptimizerSafedk_TJEventOptimizer_a_54e0a510006980158c469c929358c58c;
    }

    static /* synthetic */ String a() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;->a()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJEventOptimizer;->a()Ljava/lang/String;");
        String strSafedk_TJEventOptimizer_a_eaf0429158189030633e6f6c35eec4be = safedk_TJEventOptimizer_a_eaf0429158189030633e6f6c35eec4be();
        startTimeStats.stopMeasure("Lcom/tapjoy/TJEventOptimizer;->a()Ljava/lang/String;");
        return strSafedk_TJEventOptimizer_a_eaf0429158189030633e6f6c35eec4be;
    }

    static /* synthetic */ CountDownLatch b() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;->b()Ljava/util/concurrent/CountDownLatch;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (CountDownLatch) DexBridge.generateEmptyObject("Ljava/util/concurrent/CountDownLatch;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJEventOptimizer;->b()Ljava/util/concurrent/CountDownLatch;");
        CountDownLatch countDownLatchSafedk_TJEventOptimizer_b_c9d818da53928c5e238ca8420ddf4fc8 = safedk_TJEventOptimizer_b_c9d818da53928c5e238ca8420ddf4fc8();
        startTimeStats.stopMeasure("Lcom/tapjoy/TJEventOptimizer;->b()Ljava/util/concurrent/CountDownLatch;");
        return countDownLatchSafedk_TJEventOptimizer_b_c9d818da53928c5e238ca8420ddf4fc8;
    }

    public static TJEventOptimizer getInstance() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;->getInstance()Lcom/tapjoy/TJEventOptimizer;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (TJEventOptimizer) DexBridge.generateEmptyObject("Lcom/tapjoy/TJEventOptimizer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJEventOptimizer;->getInstance()Lcom/tapjoy/TJEventOptimizer;");
        TJEventOptimizer tJEventOptimizerSafedk_TJEventOptimizer_getInstance_8fde895da1ae05c6a9d1508b7267bbc4 = safedk_TJEventOptimizer_getInstance_8fde895da1ae05c6a9d1508b7267bbc4();
        startTimeStats.stopMeasure("Lcom/tapjoy/TJEventOptimizer;->getInstance()Lcom/tapjoy/TJEventOptimizer;");
        return tJEventOptimizerSafedk_TJEventOptimizer_getInstance_8fde895da1ae05c6a9d1508b7267bbc4;
    }

    public static void init(Context context) throws InterruptedException {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;->init(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJEventOptimizer;->init(Landroid/content/Context;)V");
            safedk_TJEventOptimizer_init_30ec7bc89a21d417a3be04de4fbe24fe(context);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJEventOptimizer;->init(Landroid/content/Context;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.m);
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private TJEventOptimizer(Context p1, byte p2, StartTimeStats p3) {
        this(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;-><init>(Landroid/content/Context;B)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/TJEventOptimizer;-><init>(Landroid/content/Context;B)V")) {
            this(p1);
        }
    }

    static TJEventOptimizer safedk_TJEventOptimizer_a_54e0a510006980158c469c929358c58c(TJEventOptimizer p0) {
        b = p0;
        return p0;
    }

    static String safedk_TJEventOptimizer_a_eaf0429158189030633e6f6c35eec4be() {
        return a;
    }

    static CountDownLatch safedk_TJEventOptimizer_b_c9d818da53928c5e238ca8420ddf4fc8() {
        return c;
    }

    static void safedk_TJEventOptimizer_clinit_0c5d6f12def5a46b158b605b8777cecb() {
        a = "TJEventOptimizer";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TJEventOptimizer(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/TJEventOptimizer;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        byte b2 = 0;
        super(p1);
        this.d = p1;
        this.e = new TJAdUnitJSBridge(this.d, this);
        getSettings().setJavaScriptEnabled(true);
        setWebViewClient(new b(this, b2));
        setWebChromeClient(new a(this, b2));
        TapJoyNetworkBridge.webviewLoadUrl(this, TapjoyConnectCore.getHostURL() + TJAdUnitConstants.EVENTS_PROXY_PATH + TapjoyUtil.convertURLParams(TapjoyConnectCore.getGenericURLParams(), true));
    }

    public static void safedk_TJEventOptimizer_init_30ec7bc89a21d417a3be04de4fbe24fe(final Context p0) throws InterruptedException {
        TapjoyLog.d(a, "Initializing event optimizer");
        c = new CountDownLatch(1);
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJEventOptimizer.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    TJEventOptimizer.a(new TJEventOptimizer(p0, (byte) 0));
                } catch (Exception e) {
                    TapjoyLog.w(TJEventOptimizer.a(), e.getMessage());
                }
                TJEventOptimizer.b().countDown();
            }
        });
        c.await();
        if (b == null) {
            throw new RuntimeException("Failed to init TJEventOptimizer");
        }
    }

    public static TJEventOptimizer safedk_TJEventOptimizer_getInstance_8fde895da1ae05c6a9d1508b7267bbc4() {
        return b;
    }

    /* JADX INFO: loaded from: classes2.dex */
    class b extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.m, view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView view, String url) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJEventOptimizer$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            TapJoyNetworkBridge.webViewOnPageFinished(view, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJEventOptimizer$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_TJEventOptimizer$b_onPageFinished_ab1d8e009d964a2d4d7ead2e00dd973d(view, url);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJEventOptimizer$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.m, url, super.shouldInterceptRequest(view, url));
        }

        private b() {
        }

        /* synthetic */ b(TJEventOptimizer tJEventOptimizer, byte b) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            TapjoyLog.e(TJEventOptimizer.a(), new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error encountered when instantiating a WebViewClient"));
        }

        public void safedk_TJEventOptimizer$b_onPageFinished_ab1d8e009d964a2d4d7ead2e00dd973d(WebView p0, String p1) {
            TapjoyLog.d(TJEventOptimizer.a(), "boostrap html loaded successfully");
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class a extends WebChromeClient {
        private a() {
        }

        /* synthetic */ a(TJEventOptimizer tJEventOptimizer, byte b) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        @TargetApi(8)
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            TapjoyLog.d(TJEventOptimizer.a(), "JS CONSOLE: " + consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }
    }
}
