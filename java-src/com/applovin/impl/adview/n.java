package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.sdk.ei;
import com.applovin.impl.sdk.gh;
import com.applovin.impl.sdk.gi;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
class n extends WebView {
    private final AppLovinLogger a;
    private final AppLovinSdk b;
    private com.applovin.impl.sdk.f c;
    private AppLovinAd d;
    private String e;
    private boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    n(ah ahVar, AppLovinSdk appLovinSdk, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;-><init>(Lcom/applovin/impl/adview/ah;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(ahVar, appLovinSdk, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;-><init>(Lcom/applovin/impl/adview/ah;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private n(ah p1, AppLovinSdk p2, Context p3, StartTimeStats p4) {
        super(p3);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;-><init>(Lcom/applovin/impl/adview/ah;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/n;-><init>(Lcom/applovin/impl/adview/ah;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V")) {
            return;
        }
        super(p3);
        this.d = null;
        this.e = null;
        this.f = false;
        if (p2 == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.b = p2;
        this.a = p2.getLogger();
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        setWebViewClient(p1);
        setWebChromeClient(new m(p2));
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        setOnTouchListener(new o(this));
        setOnLongClickListener(new z(this));
    }

    static /* synthetic */ AppLovinLogger a(n nVar) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a(Lcom/applovin/impl/adview/n;)Lcom/applovin/sdk/AppLovinLogger;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a(Lcom/applovin/impl/adview/n;)Lcom/applovin/sdk/AppLovinLogger;");
        AppLovinLogger appLovinLoggerSafedk_n_a_788e5547a69abc2cfc1ed1020be4fa5b = safedk_n_a_788e5547a69abc2cfc1ed1020be4fa5b(nVar);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a(Lcom/applovin/impl/adview/n;)Lcom/applovin/sdk/AppLovinLogger;");
        return appLovinLoggerSafedk_n_a_788e5547a69abc2cfc1ed1020be4fa5b;
    }

    private String a(String str, String str2, String str3) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_n_a_65962fd1829165ae50ed51c3fed161e9 = safedk_n_a_65962fd1829165ae50ed51c3fed161e9(str, str2, str3);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_n_a_65962fd1829165ae50ed51c3fed161e9;
    }

    private void a(com.applovin.impl.sdk.ar arVar) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a(Lcom/applovin/impl/sdk/ar;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a(Lcom/applovin/impl/sdk/ar;)V");
            safedk_n_a_f08f04714c963dd5e716648e76bde51d(arVar);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a(Lcom/applovin/impl/sdk/ar;)V");
        }
    }

    private void a(Runnable runnable) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a(Ljava/lang/Runnable;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a(Ljava/lang/Runnable;)V");
            safedk_n_a_b711f1093413d15e825712d3a3dfb26b(runnable);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a(Ljava/lang/Runnable;)V");
        }
    }

    private void a(String str, String str2, String str3, String str4, AppLovinSdk appLovinSdk) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;)V");
            safedk_n_a_8fcad4bc8cebe6e6a25efafc2c7f7c93(str, str2, str3, str4, appLovinSdk);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;)V");
        }
    }

    private String safedk_n_a_65962fd1829165ae50ed51c3fed161e9(String p0, String p1, String p2) {
        if (gh.isValidString(p0)) {
            return gh.a(p2, p0).replace("{SOURCE}", p1);
        }
        return null;
    }

    static AppLovinLogger safedk_n_a_788e5547a69abc2cfc1ed1020be4fa5b(n p0) {
        return p0.a;
    }

    private void safedk_n_a_8fcad4bc8cebe6e6a25efafc2c7f7c93(String p0, String p1, String p2, String p3, AppLovinSdk p4) {
        String strA = a(p2, p0, p3);
        if (gh.isValidString(strA)) {
            this.a.d("AdWebView", "Rendering webview for VAST ad with resourceContents : " + strA);
            AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, p1, strA, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, "");
            return;
        }
        String strA2 = a(new ei(p4).X(), p0, p3);
        if (gh.isValidString(strA2)) {
            this.a.d("AdWebView", "Rendering webview for VAST ad with resourceContents : " + strA2);
            AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, p1, strA2, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, "");
        } else {
            this.a.d("AdWebView", "Rendering webview for VAST ad with resourceURL : " + p0);
            AppLovinNetworkBridge.webviewLoadUrl(this, p0);
        }
    }

    private void safedk_n_a_b711f1093413d15e825712d3a3dfb26b(Runnable p0) {
        try {
            p0.run();
        } catch (Throwable th) {
            this.a.e("AdWebView", "Unable to apply WebView setting", th);
        }
    }

    private void safedk_n_a_f08f04714c963dd5e716648e76bde51d(com.applovin.impl.sdk.ar p0) {
        Boolean boolN;
        Integer numA;
        try {
            if (new ei(this.b).I() || p0.ai()) {
                a(new aa(this));
            }
            if (com.applovin.impl.sdk.ae.e()) {
                a(new ab(this, p0));
            }
            if (com.applovin.impl.sdk.ae.f() && p0.ak()) {
                a(new ac(this));
            }
            gi giVarAl = p0.al();
            if (giVarAl != null) {
                WebSettings settings = getSettings();
                WebSettings.PluginState pluginStateB = giVarAl.b();
                if (pluginStateB != null) {
                    a(new ad(this, settings, pluginStateB));
                }
                Boolean boolC = giVarAl.c();
                if (boolC != null) {
                    a(new ae(this, settings, boolC));
                }
                Boolean boolD = giVarAl.d();
                if (boolD != null) {
                    a(new af(this, settings, boolD));
                }
                Boolean boolE = giVarAl.e();
                if (boolE != null) {
                    a(new ag(this, settings, boolE));
                }
                Boolean boolF = giVarAl.f();
                if (boolF != null) {
                    a(new p(this, settings, boolF));
                }
                Boolean boolG = giVarAl.g();
                if (boolG != null) {
                    a(new q(this, settings, boolG));
                }
                Boolean boolH = giVarAl.h();
                if (boolH != null) {
                    a(new r(this, settings, boolH));
                }
                Boolean boolI = giVarAl.i();
                if (boolI != null) {
                    a(new s(this, settings, boolI));
                }
                Boolean boolJ = giVarAl.j();
                if (boolJ != null) {
                    a(new t(this, settings, boolJ));
                }
                Boolean boolK = giVarAl.k();
                if (boolK != null) {
                    a(new u(this, settings, boolK));
                }
                if (com.applovin.impl.sdk.ae.d()) {
                    Boolean boolL = giVarAl.l();
                    if (boolL != null) {
                        a(new v(this, settings, boolL));
                    }
                    Boolean boolM = giVarAl.m();
                    if (boolM != null) {
                        a(new w(this, settings, boolM));
                    }
                }
                if (com.applovin.impl.sdk.ae.g() && (numA = giVarAl.a()) != null) {
                    a(new x(this, settings, numA));
                }
                if (!com.applovin.impl.sdk.ae.h() || (boolN = giVarAl.n()) == null) {
                    return;
                }
                a(new y(this, settings, boolN));
            }
        } catch (Throwable th) {
            this.a.e("AdWebView", "Unable to apply WebView settings", th);
        }
    }

    AppLovinAd a() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a()Lcom/applovin/sdk/AppLovinAd;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a()Lcom/applovin/sdk/AppLovinAd;");
        AppLovinAd appLovinAdSafedk_n_a_51b01ebe1dddf45c3579912bcbfbfac5 = safedk_n_a_51b01ebe1dddf45c3579912bcbfbfac5();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a()Lcom/applovin/sdk/AppLovinAd;");
        return appLovinAdSafedk_n_a_51b01ebe1dddf45c3579912bcbfbfac5;
    }

    public void a(com.applovin.impl.sdk.f fVar) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a(Lcom/applovin/impl/sdk/f;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a(Lcom/applovin/impl/sdk/f;)V");
            safedk_n_a_4f35b7fc92965c915a4d9210ffa6ea53(fVar);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a(Lcom/applovin/impl/sdk/f;)V");
        }
    }

    public void a(AppLovinAd appLovinAd, String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a(Lcom/applovin/sdk/AppLovinAd;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a(Lcom/applovin/sdk/AppLovinAd;Ljava/lang/String;)V");
            safedk_n_a_d749f150334401e8e26be82f414214c0(appLovinAd, str);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a(Lcom/applovin/sdk/AppLovinAd;Ljava/lang/String;)V");
        }
    }

    public void a(String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;)V");
            safedk_n_a_709cbb398142119cfca4c0e3c3142767(str);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;)V");
        }
    }

    public void a(String str, Runnable runnable) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;Ljava/lang/Runnable;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;Ljava/lang/Runnable;)V");
            safedk_n_a_91cf9446241084a5b92f3887b7e10ead(str, runnable);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->a(Ljava/lang/String;Ljava/lang/Runnable;)V");
        }
    }

    String b() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->b()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->b()Ljava/lang/String;");
        String strSafedk_n_b_3574c173f1c48659b5d587a05816dfcf = safedk_n_b_3574c173f1c48659b5d587a05816dfcf();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->b()Ljava/lang/String;");
        return strSafedk_n_b_3574c173f1c48659b5d587a05816dfcf;
    }

    public com.applovin.impl.sdk.f c() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->c()Lcom/applovin/impl/sdk/f;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->c()Lcom/applovin/impl/sdk/f;");
        com.applovin.impl.sdk.f fVarSafedk_n_c_8ab78ea99843b4e3029f946f7de0ac4a = safedk_n_c_8ab78ea99843b4e3029f946f7de0ac4a();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->c()Lcom/applovin/impl/sdk/f;");
        return fVarSafedk_n_c_8ab78ea99843b4e3029f946f7de0ac4a;
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->computeScroll()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.computeScroll();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->computeScroll()V");
        safedk_n_computeScroll_2b9d1fbc6f56d46b123787b76e23d0c8();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->computeScroll()V");
    }

    @Override // android.webkit.WebView
    public void destroy() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->destroy()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->destroy()V");
        safedk_n_destroy_d86b4685a3ae62422e539c3ace173275();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->destroy()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.g);
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->onFocusChanged(ZILandroid/graphics/Rect;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onFocusChanged(z, i, rect);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->onFocusChanged(ZILandroid/graphics/Rect;)V");
        safedk_n_onFocusChanged_c05216639b1a9fbe3e16a0a054ee992a(z, i, rect);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->onFocusChanged(ZILandroid/graphics/Rect;)V");
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->onScrollChanged(IIII)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onScrollChanged(i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->onScrollChanged(IIII)V");
        safedk_n_onScrollChanged_50b85876149188236f870f2115baaef0(i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->onScrollChanged(IIII)V");
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onWindowFocusChanged(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->onWindowFocusChanged(Z)V");
        safedk_n_onWindowFocusChanged_a28f2125eee9cf9f9f41224ab54288cb(z);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->onWindowFocusChanged(Z)V");
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->onWindowVisibilityChanged(I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onWindowVisibilityChanged(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->onWindowVisibilityChanged(I)V");
        safedk_n_onWindowVisibilityChanged_8f51fdba6122992c75fef2a9258fdb15(i);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->onWindowVisibilityChanged(I)V");
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->requestFocus(ILandroid/graphics/Rect;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.requestFocus(i, rect);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->requestFocus(ILandroid/graphics/Rect;)Z");
        boolean zSafedk_n_requestFocus_dea92077c7f3a58a0aef615ce8ef3a5f = safedk_n_requestFocus_dea92077c7f3a58a0aef615ce8ef3a5f(i, rect);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->requestFocus(ILandroid/graphics/Rect;)Z");
        return zSafedk_n_requestFocus_dea92077c7f3a58a0aef615ce8ef3a5f;
    }

    public void safedk_n_a_4f35b7fc92965c915a4d9210ffa6ea53(com.applovin.impl.sdk.f p0) {
        this.c = p0;
    }

    AppLovinAd safedk_n_a_51b01ebe1dddf45c3579912bcbfbfac5() {
        return this.d;
    }

    public void safedk_n_a_709cbb398142119cfca4c0e3c3142767(String p0) {
        a(p0, (Runnable) null);
    }

    public void safedk_n_a_91cf9446241084a5b92f3887b7e10ead(String p0, Runnable p1) {
        try {
            this.a.d("AdWebView", "Forwarding \"" + p0 + "\" to ad template");
            AppLovinNetworkBridge.webviewLoadUrl(this, p0);
        } catch (Throwable th) {
            this.a.e("AdWebView", "Unable to forward to template", th);
            if (p1 != null) {
                p1.run();
            }
        }
    }

    public void safedk_n_a_d749f150334401e8e26be82f414214c0(AppLovinAd p0, String p1) {
        if (this.f) {
            this.a.userError("AdWebView", "Ad can not be loaded in a destroyed webview");
            return;
        }
        this.d = p0;
        this.e = p1;
        try {
            if (p0 instanceof com.applovin.impl.sdk.av) {
                AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, "/", ((com.applovin.impl.sdk.av) p0).a(), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, "");
                this.a.d("AdWebView", "Empty ad rendered");
                return;
            }
            com.applovin.impl.sdk.ar arVar = (com.applovin.impl.sdk.ar) p0;
            a(arVar);
            if (arVar.ab()) {
                setVisibility(0);
            }
            if (p0 instanceof com.applovin.impl.sdk.l) {
                AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, arVar.aj(), gh.a(p1, ((com.applovin.impl.sdk.l) p0).a()), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, "");
                this.a.d("AdWebView", "AppLovinAd rendered");
                return;
            }
            if (p0 instanceof com.applovin.impl.a.a) {
                com.applovin.impl.a.a aVar = (com.applovin.impl.a.a) p0;
                com.applovin.impl.a.f fVarE = aVar.e();
                if (fVarE == null) {
                    this.a.d("AdWebView", "No companion ad provided.");
                    return;
                }
                com.applovin.impl.a.i iVarB = fVarE.b();
                Uri uriB = iVarB.b();
                String string = uriB != null ? uriB.toString() : "";
                String strC = iVarB.c();
                String strJ = aVar.j();
                ei eiVar = new ei(this.b);
                if (!gh.isValidString(string) && !gh.isValidString(strC)) {
                    this.a.e("AdWebView", "Unable to load companion ad. No resources provided.");
                    return;
                }
                if (iVarB.a() == com.applovin.impl.a.j.b) {
                    this.a.d("AdWebView", "Rendering WebView for static VAST ad");
                    AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, arVar.aj(), a(eiVar.W(), string, p1), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, "");
                    return;
                }
                if (iVarB.a() == com.applovin.impl.a.j.d) {
                    if (!gh.isValidString(strC)) {
                        if (gh.isValidString(string)) {
                            this.a.d("AdWebView", "Preparing to load HTML VAST ad resourceUri");
                            a(string, arVar.aj(), strJ, p1, this.b);
                            return;
                        }
                        return;
                    }
                    String strA = a(strJ, strC, p1);
                    if (!gh.isValidString(strA)) {
                        strA = strC;
                    }
                    this.a.d("AdWebView", "Rendering WebView for HTML VAST ad with resourceContents: " + strA);
                    AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, arVar.aj(), strA, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, "");
                    return;
                }
                if (iVarB.a() != com.applovin.impl.a.j.c) {
                    this.a.e("AdWebView", "Failed to render VAST companion ad of invalid type");
                    return;
                }
                if (gh.isValidString(string)) {
                    this.a.d("AdWebView", "Preparing to load iFrame VAST ad resourceUri");
                    a(string, arVar.aj(), strJ, p1, this.b);
                } else if (gh.isValidString(strC)) {
                    String strA2 = a(strJ, strC, p1);
                    if (!gh.isValidString(strA2)) {
                        strA2 = strC;
                    }
                    this.a.d("AdWebView", "Rendering WebView for iFrame VAST ad with resourceContents: " + strA2);
                    AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, arVar.aj(), strA2, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, "");
                }
            }
        } catch (Throwable th) {
            this.a.e("AdWebView", "Unable to render AppLovinAd with placement = \"" + p1 + "\"", th);
        }
    }

    String safedk_n_b_3574c173f1c48659b5d587a05816dfcf() {
        return this.e;
    }

    public com.applovin.impl.sdk.f safedk_n_c_8ab78ea99843b4e3029f946f7de0ac4a() {
        return this.c;
    }

    public void safedk_n_computeScroll_2b9d1fbc6f56d46b123787b76e23d0c8() {
    }

    public void safedk_n_destroy_d86b4685a3ae62422e539c3ace173275() {
        this.f = true;
        try {
            super.destroy();
            this.a.d("AdWebView", "Web view destroyed");
        } catch (Throwable th) {
            if (this.a != null) {
                this.a.e("AdWebView", "destroy() threw exception", th);
            }
        }
    }

    protected void safedk_n_onFocusChanged_c05216639b1a9fbe3e16a0a054ee992a(boolean p0, int p1, Rect p2) {
        try {
            super.onFocusChanged(p0, p1, p2);
        } catch (Exception e) {
            this.a.e("AdWebView", "onFocusChanged() threw exception", e);
        }
    }

    protected void safedk_n_onScrollChanged_50b85876149188236f870f2115baaef0(int p0, int p1, int p2, int p3) {
    }

    public void safedk_n_onWindowFocusChanged_a28f2125eee9cf9f9f41224ab54288cb(boolean p0) {
        try {
            super.onWindowFocusChanged(p0);
        } catch (Exception e) {
            this.a.e("AdWebView", "onWindowFocusChanged() threw exception", e);
        }
    }

    protected void safedk_n_onWindowVisibilityChanged_8f51fdba6122992c75fef2a9258fdb15(int p0) {
        try {
            super.onWindowVisibilityChanged(p0);
        } catch (Exception e) {
            this.a.e("AdWebView", "onWindowVisibilityChanged() threw exception", e);
        }
    }

    public boolean safedk_n_requestFocus_dea92077c7f3a58a0aef615ce8ef3a5f(int p0, Rect p1) {
        try {
            return super.requestFocus(p0, p1);
        } catch (Exception e) {
            this.a.e("AdWebView", "requestFocus() threw exception", e);
            return false;
        }
    }

    public void safedk_n_scrollTo_1465d7054a1f2a4f71ecc77dbdf32f8a(int p0, int p1) {
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/n;->scrollTo(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.scrollTo(i, i2);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/n;->scrollTo(II)V");
        safedk_n_scrollTo_1465d7054a1f2a4f71ecc77dbdf32f8a(i, i2);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/n;->scrollTo(II)V");
    }
}
