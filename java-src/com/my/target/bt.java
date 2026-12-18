package com.my.target;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetNetworkBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BannerWebView.java */
/* JADX INFO: loaded from: classes4.dex */
public class bt extends WebView {

    @NonNull
    private static final String hW = "https://ad.mail.ru/";

    @NonNull
    private static final String hX = "javascript:AdmanJS.execute";

    @NonNull
    private final WebViewClient hY;

    @NonNull
    private final WebChromeClient hZ;

    @Nullable
    private JSONObject ia;

    @Nullable
    private a ib;
    private boolean ic;
    private boolean ie;

    /* JADX INFO: compiled from: BannerWebView.java */
    public interface a {
        void J(@NonNull String str);

        void a(@NonNull v vVar);

        void onError(@NonNull String str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bt(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bt;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bt(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @SuppressLint({"SetJavaScriptEnabled"})
    public bt(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    private void I(@NonNull String str) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->I(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->I(Ljava/lang/String;)V");
            safedk_bt_I_45913b71013654295b4cc46e5ccd8ce5(str);
            startTimeStats.stopMeasure("Lcom/my/target/bt;->I(Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ a a(bt btVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->a(Lcom/my/target/bt;)Lcom/my/target/bt$a;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->a(Lcom/my/target/bt;)Lcom/my/target/bt$a;");
        a aVarSafedk_bt_a_5c50382c9b39991216c816a298eac016 = safedk_bt_a_5c50382c9b39991216c816a298eac016(btVar);
        startTimeStats.stopMeasure("Lcom/my/target/bt;->a(Lcom/my/target/bt;)Lcom/my/target/bt$a;");
        return aVarSafedk_bt_a_5c50382c9b39991216c816a298eac016;
    }

    static /* synthetic */ void a(bt btVar, String str) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->a(Lcom/my/target/bt;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->a(Lcom/my/target/bt;Ljava/lang/String;)V");
            safedk_bt_a_ee504d53d99d0f0005f871b1285cd401(btVar, str);
            startTimeStats.stopMeasure("Lcom/my/target/bt;->a(Lcom/my/target/bt;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ boolean a(bt btVar, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->a(Lcom/my/target/bt;Z)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->a(Lcom/my/target/bt;Z)Z");
        boolean zSafedk_bt_a_bdb97d4102e0d5a71939d4d4af39d030 = safedk_bt_a_bdb97d4102e0d5a71939d4d4af39d030(btVar, z);
        startTimeStats.stopMeasure("Lcom/my/target/bt;->a(Lcom/my/target/bt;Z)Z");
        return zSafedk_bt_a_bdb97d4102e0d5a71939d4d4af39d030;
    }

    private void aZ() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->aZ()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->aZ()V");
            safedk_bt_aZ_44dc15cad010a38056bf0862d7d73a8b();
            startTimeStats.stopMeasure("Lcom/my/target/bt;->aZ()V");
        }
    }

    static /* synthetic */ boolean b(bt btVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->b(Lcom/my/target/bt;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->b(Lcom/my/target/bt;)Z");
        boolean zSafedk_bt_b_e08ae6f5bd0a38758f76b39795d3c808 = safedk_bt_b_e08ae6f5bd0a38758f76b39795d3c808(btVar);
        startTimeStats.stopMeasure("Lcom/my/target/bt;->b(Lcom/my/target/bt;)Z");
        return zSafedk_bt_b_e08ae6f5bd0a38758f76b39795d3c808;
    }

    static /* synthetic */ boolean b(bt btVar, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->b(Lcom/my/target/bt;Z)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->b(Lcom/my/target/bt;Z)Z");
        boolean zSafedk_bt_b_6a7a7e094f8390c7f9e77e6561cdf570 = safedk_bt_b_6a7a7e094f8390c7f9e77e6561cdf570(btVar, z);
        startTimeStats.stopMeasure("Lcom/my/target/bt;->b(Lcom/my/target/bt;Z)Z");
        return zSafedk_bt_b_6a7a7e094f8390c7f9e77e6561cdf570;
    }

    static /* synthetic */ void c(bt btVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->c(Lcom/my/target/bt;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->c(Lcom/my/target/bt;)V");
            safedk_bt_c_ee4a74d3cf3d7b7120d61624b9cde3b0(btVar);
            startTimeStats.stopMeasure("Lcom/my/target/bt;->c(Lcom/my/target/bt;)V");
        }
    }

    static /* synthetic */ boolean d(bt btVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->d(Lcom/my/target/bt;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->d(Lcom/my/target/bt;)Z");
        boolean zSafedk_bt_d_5f1735872655758fdc8be96ea9c40c07 = safedk_bt_d_5f1735872655758fdc8be96ea9c40c07(btVar);
        startTimeStats.stopMeasure("Lcom/my/target/bt;->d(Lcom/my/target/bt;)Z");
        return zSafedk_bt_d_5f1735872655758fdc8be96ea9c40c07;
    }

    static /* synthetic */ JSONObject e(bt btVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->e(Lcom/my/target/bt;)Lorg/json/JSONObject;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (JSONObject) DexBridge.generateEmptyObject("Lorg/json/JSONObject;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->e(Lcom/my/target/bt;)Lorg/json/JSONObject;");
        JSONObject jSONObjectSafedk_bt_e_b63c9fc082f456bcb29a94092745bd93 = safedk_bt_e_b63c9fc082f456bcb29a94092745bd93(btVar);
        startTimeStats.stopMeasure("Lcom/my/target/bt;->e(Lcom/my/target/bt;)Lorg/json/JSONObject;");
        return jSONObjectSafedk_bt_e_b63c9fc082f456bcb29a94092745bd93;
    }

    public void a(@NonNull m mVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->a(Lcom/my/target/m;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->a(Lcom/my/target/m;)V");
            safedk_bt_a_cc88931eb4f199b9884d22ea310a522c(mVar);
            startTimeStats.stopMeasure("Lcom/my/target/bt;->a(Lcom/my/target/m;)V");
        }
    }

    public void a(@Nullable JSONObject jSONObject, String str) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->a(Lorg/json/JSONObject;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->a(Lorg/json/JSONObject;Ljava/lang/String;)V");
            safedk_bt_a_b7d2cf55046106b83fd38a616cfb8ad1(jSONObject, str);
            startTimeStats.stopMeasure("Lcom/my/target/bt;->a(Lorg/json/JSONObject;Ljava/lang/String;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.my.target");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setBannerWebViewListener(@Nullable a bannerWebViewListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;->setBannerWebViewListener(Lcom/my/target/bt$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt;->setBannerWebViewListener(Lcom/my/target/bt$a;)V");
            safedk_bt_setBannerWebViewListener_3e50d9cca5d0a5a1fe11ec65dd5e1309(bannerWebViewListener);
            startTimeStats.stopMeasure("Lcom/my/target/bt;->setBannerWebViewListener(Lcom/my/target/bt$a;)V");
        }
    }

    static a safedk_bt_a_5c50382c9b39991216c816a298eac016(bt p0) {
        return p0.ib;
    }

    static boolean safedk_bt_a_bdb97d4102e0d5a71939d4d4af39d030(bt p0, boolean p1) {
        p0.ie = p1;
        return p1;
    }

    static void safedk_bt_a_ee504d53d99d0f0005f871b1285cd401(bt p0, String p1) {
        p0.I(p1);
    }

    static boolean safedk_bt_b_6a7a7e094f8390c7f9e77e6561cdf570(bt p0, boolean p1) {
        p0.ic = p1;
        return p1;
    }

    static boolean safedk_bt_b_e08ae6f5bd0a38758f76b39795d3c808(bt p0) {
        return p0.ie;
    }

    static void safedk_bt_c_ee4a74d3cf3d7b7120d61624b9cde3b0(bt p0) {
        p0.aZ();
    }

    static boolean safedk_bt_d_5f1735872655758fdc8be96ea9c40c07(bt p0) {
        return p0.ic;
    }

    static JSONObject safedk_bt_e_b63c9fc082f456bcb29a94092745bd93(bt p0) {
        return p0.ia;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private bt(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bt;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private bt(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bt(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.hZ = new b();
        this.hY = new c();
        final d dVar = new d(getContext(), this);
        dVar.a(new d.a() { // from class: com.my.target.bt.1
            @Override // com.my.target.bt.d.a
            public void ba() {
                bt.a(bt.this, true);
            }
        });
        setOnTouchListener(new View.OnTouchListener() { // from class: com.my.target.bt.2
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View v, MotionEvent event) {
                dVar.a(event);
                return event.getAction() == 2;
            }
        });
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setSupportZoom(false);
        settings.setAppCachePath(getContext().getCacheDir().getAbsolutePath());
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        setWebChromeClient(this.hZ);
        setWebViewClient(this.hY);
    }

    public void safedk_bt_setBannerWebViewListener_3e50d9cca5d0a5a1fe11ec65dd5e1309(a p0) {
        this.ib = p0;
    }

    public void safedk_bt_a_b7d2cf55046106b83fd38a616cfb8ad1(JSONObject p0, String p1) {
        myTargetNetworkBridge.webviewLoadDataWithBaseURL(this, hW, p1, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
        this.ia = p0;
    }

    public void safedk_bt_a_cc88931eb4f199b9884d22ea310a522c(m p0) {
        String str = "javascript:AdmanJS.execute(" + p0.g().toString() + ")";
        g.a(str);
        myTargetNetworkBridge.webviewLoadUrl(this, str);
    }

    private void safedk_bt_aZ_44dc15cad010a38056bf0862d7d73a8b() {
        this.ie = false;
    }

    private void safedk_bt_I_45913b71013654295b4cc46e5ccd8ce5(String p0) {
        if (this.ib != null) {
            this.ib.J(p0);
        }
    }

    /* JADX INFO: compiled from: BannerWebView.java */
    private class b extends WebChromeClient {
        private b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            g.a("js console message: " + consoleMessage.message() + " at line: " + consoleMessage.lineNumber());
            v vVarA = j.a(consoleMessage);
            if (vVarA == null) {
                return false;
            }
            if (bt.a(bt.this) != null) {
                bt.a(bt.this).a(vVarA);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: BannerWebView.java */
    private class c extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.my.target", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bt$c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            myTargetNetworkBridge.webViewOnPageFinished(view, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bt$c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_bt$c_onPageFinished_c5fbfb655e00a09ccb5a015677d9a1d3(view, url);
            startTimeStats.stopMeasure("Lcom/my/target/bt$c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.my.target", url, super.shouldInterceptRequest(view, url));
        }

        private c() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (bt.b(bt.this) && url != null && !url.startsWith(j.PREFIX)) {
                bt.a(bt.this, url);
                bt.c(bt.this);
                return true;
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Uri url;
            String string;
            if (bt.b(bt.this) && (url = request.getUrl()) != null && (string = url.toString()) != null && !string.startsWith(j.PREFIX)) {
                bt.a(bt.this, string);
                bt.c(bt.this);
                return true;
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            g.a("load page started");
            super.onPageStarted(view, url, favicon);
        }

        public void safedk_bt$c_onPageFinished_c5fbfb655e00a09ccb5a015677d9a1d3(WebView p0, String p1) {
            if (!bt.d(bt.this)) {
                bt.b(bt.this, true);
                g.a("page loaded");
                super.onPageFinished(p0, p1);
                if (bt.e(bt.this) != null) {
                    try {
                        bt.this.a(new n(bt.e(bt.this)));
                    } catch (JSONException e) {
                        g.a("js call executing error " + e.getMessage());
                    }
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            g.a("load failed. error: " + errorCode + " description: " + description + " url: " + failingUrl);
            super.onReceivedError(view, errorCode, description, failingUrl);
            if (bt.a(bt.this) != null) {
                a aVarA = bt.a(bt.this);
                if (description == null) {
                    description = "unknown JS error";
                }
                aVarA.onError(description);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            super.onReceivedError(view, request, error);
            CharSequence description = error.getDescription();
            String string = null;
            if (description != null) {
                string = description.toString();
            }
            g.a("load failed. error: " + error.getErrorCode() + " description: " + string + " url: " + request.getUrl().toString());
            if (bt.a(bt.this) != null) {
                a aVarA = bt.a(bt.this);
                if (string == null) {
                    string = "Unknown JS error";
                }
                aVarA.onError(string);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView view, float oldScale, float newScale) {
            super.onScaleChanged(view, oldScale, newScale);
            g.a("scale new: " + newScale + " old: " + oldScale);
        }
    }

    /* JADX INFO: compiled from: BannerWebView.java */
    private static class d extends GestureDetector {

        @NonNull
        private final View ih;

        @Nullable
        private a ii;

        /* JADX INFO: compiled from: BannerWebView.java */
        /* JADX INFO: loaded from: classes2.dex */
        public interface a {
            void ba();
        }

        public d(@NonNull Context context, @NonNull View view) {
            this(context, view, new GestureDetector.SimpleOnGestureListener());
        }

        private d(@NonNull Context context, @NonNull View view, @NonNull GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
            super(context, simpleOnGestureListener);
            this.ih = view;
            setIsLongpressEnabled(false);
        }

        public void a(@NonNull MotionEvent motionEvent) {
            switch (motionEvent.getAction()) {
                case 0:
                    onTouchEvent(motionEvent);
                    break;
                case 1:
                    if (this.ii != null) {
                        g.a("Gestures: user clicked");
                        this.ii.ba();
                    } else {
                        g.a("View's onUserClick() is not registered.");
                    }
                    break;
                case 2:
                    if (a(motionEvent, this.ih)) {
                        onTouchEvent(motionEvent);
                    }
                    break;
            }
        }

        public void a(@Nullable a aVar) {
            this.ii = aVar;
        }

        private boolean a(@Nullable MotionEvent motionEvent, @Nullable View view) {
            if (motionEvent == null || view == null) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            return x >= 0.0f && x <= ((float) view.getWidth()) && y >= 0.0f && y <= ((float) view.getHeight());
        }
    }
}
