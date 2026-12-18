package com.facebook.ads.internal.w.e;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends WebView {
    private static final String a = null;
    private boolean b;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/e/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/e/a;-><clinit>()V");
            safedk_a_clinit_d146392da6385f179787775701404570();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/e/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/e/a;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/e/a;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/e/a;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/w/e/a;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        setWebChromeClient(a());
        setWebViewClient(b());
        WebSettings settings = getSettings();
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        } else {
            try {
                WebSettings.class.getMethod("setMixedContentMode", new Class[0]).invoke(settings, 0);
            } catch (Exception e) {
            }
        }
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        if (Build.VERSION.SDK_INT >= 17) {
            getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
            } catch (Exception e2) {
                Log.w(a, "Failed to initialize CookieManager.");
            }
        }
    }

    static void safedk_a_clinit_d146392da6385f179787775701404570() {
        a = a.class.getSimpleName();
    }

    protected WebChromeClient a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/e/a;->a()Landroid/webkit/WebChromeClient;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (WebChromeClient) DexBridge.generateEmptyObject("Landroid/webkit/WebChromeClient;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/e/a;->a()Landroid/webkit/WebChromeClient;");
        WebChromeClient webChromeClientSafedk_a_a_f0ec14309d8a8aee719b737ef0161ee0 = safedk_a_a_f0ec14309d8a8aee719b737ef0161ee0();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/e/a;->a()Landroid/webkit/WebChromeClient;");
        return webChromeClientSafedk_a_a_f0ec14309d8a8aee719b737ef0161ee0;
    }

    protected WebViewClient b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/e/a;->b()Landroid/webkit/WebViewClient;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (WebViewClient) DexBridge.generateEmptyObject("Landroid/webkit/WebViewClient;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/e/a;->b()Landroid/webkit/WebViewClient;");
        WebViewClient webViewClientSafedk_a_b_e0251b77f3a9338a3706c61739161662 = safedk_a_b_e0251b77f3a9338a3706c61739161662();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/e/a;->b()Landroid/webkit/WebViewClient;");
        return webViewClientSafedk_a_b_e0251b77f3a9338a3706c61739161662;
    }

    public boolean c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/e/a;->c()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/e/a;->c()Z");
        boolean zSafedk_a_c_87bf10f20bd22d5aa7567e4d5ff382c9 = safedk_a_c_87bf10f20bd22d5aa7567e4d5ff382c9();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/e/a;->c()Z");
        return zSafedk_a_c_87bf10f20bd22d5aa7567e4d5ff382c9;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/e/a;->destroy()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/e/a;->destroy()V");
        safedk_a_destroy_34fcd723cb6dd62ead89619da47fb710();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/e/a;->destroy()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.facebook.ads");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected WebChromeClient safedk_a_a_f0ec14309d8a8aee719b737ef0161ee0() {
        return new WebChromeClient();
    }

    protected WebViewClient safedk_a_b_e0251b77f3a9338a3706c61739161662() {
        return new WebViewClient();
    }

    public boolean safedk_a_c_87bf10f20bd22d5aa7567e4d5ff382c9() {
        return this.b;
    }

    public void safedk_a_destroy_34fcd723cb6dd62ead89619da47fb710() {
        this.b = true;
        super.destroy();
    }
}
