package com.my.target;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.view.GravityCompat;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetCameraBridge;
import com.safedk.android.internal.partials.myTargetNetworkBridge;
import com.safedk.android.utils.Logger;
import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: compiled from: WebViewBrowser.java */
/* JADX INFO: loaded from: classes4.dex */
public class cb extends LinearLayout {
    public static final int iX = 0;
    public static final int iY = 0;

    @NonNull
    public static final String iZ = "Open outside";

    @NonNull
    public static final String ja = "Close";

    @NonNull
    private final cm iG;

    @NonNull
    private final ImageButton jb;

    @NonNull
    private final LinearLayout jc;

    @NonNull
    private final TextView jd;

    @NonNull
    private final TextView je;

    @NonNull
    private final FrameLayout jf;

    @NonNull
    private final View jg;

    @NonNull
    private final FrameLayout jh;

    @NonNull
    private final ImageButton ji;

    @NonNull
    private final RelativeLayout jj;

    @NonNull
    private final WebView jk;

    @NonNull
    private final ProgressBar jl;

    @Nullable
    private b jm;

    /* JADX INFO: compiled from: WebViewBrowser.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        void bh();
    }

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;-><clinit>()V");
            safedk_cb_clinit_91caa064741d9e74d10f91db07a7b67b();
            startTimeStats.stopMeasure("Lcom/my/target/cb;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public cb(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/cb;-><init>(Landroid/content/Context;)V");
    }

    private String K(String str) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->K(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->K(Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_cb_K_1a565a112b2bf978040fa3ef2854f68a = safedk_cb_K_1a565a112b2bf978040fa3ef2854f68a(str);
        startTimeStats.stopMeasure("Lcom/my/target/cb;->K(Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_cb_K_1a565a112b2bf978040fa3ef2854f68a;
    }

    static /* synthetic */ TextView a(cb cbVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->a(Lcom/my/target/cb;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->a(Lcom/my/target/cb;)Landroid/widget/TextView;");
        TextView textViewSafedk_cb_a_1284457bd4e0ad07a26a93bc7b35921a = safedk_cb_a_1284457bd4e0ad07a26a93bc7b35921a(cbVar);
        startTimeStats.stopMeasure("Lcom/my/target/cb;->a(Lcom/my/target/cb;)Landroid/widget/TextView;");
        return textViewSafedk_cb_a_1284457bd4e0ad07a26a93bc7b35921a;
    }

    static /* synthetic */ String a(cb cbVar, String str) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->a(Lcom/my/target/cb;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->a(Lcom/my/target/cb;Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_cb_a_3138ebd82378a196058af79f5ba8718c = safedk_cb_a_3138ebd82378a196058af79f5ba8718c(cbVar, str);
        startTimeStats.stopMeasure("Lcom/my/target/cb;->a(Lcom/my/target/cb;Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_cb_a_3138ebd82378a196058af79f5ba8718c;
    }

    static /* synthetic */ TextView b(cb cbVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->b(Lcom/my/target/cb;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->b(Lcom/my/target/cb;)Landroid/widget/TextView;");
        TextView textViewSafedk_cb_b_7eedf38fd9b76db6326619869c857d24 = safedk_cb_b_7eedf38fd9b76db6326619869c857d24(cbVar);
        startTimeStats.stopMeasure("Lcom/my/target/cb;->b(Lcom/my/target/cb;)Landroid/widget/TextView;");
        return textViewSafedk_cb_b_7eedf38fd9b76db6326619869c857d24;
    }

    private void bf() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->bf()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->bf()V");
            safedk_cb_bf_36aba49e1095211586038d2ae312b503();
            startTimeStats.stopMeasure("Lcom/my/target/cb;->bf()V");
        }
    }

    private void bg() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->bg()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->bg()V");
            safedk_cb_bg_4b6db75f941f523da9dd1190ef72a978();
            startTimeStats.stopMeasure("Lcom/my/target/cb;->bg()V");
        }
    }

    static /* synthetic */ ProgressBar c(cb cbVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->c(Lcom/my/target/cb;)Landroid/widget/ProgressBar;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ProgressBar(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->c(Lcom/my/target/cb;)Landroid/widget/ProgressBar;");
        ProgressBar progressBarSafedk_cb_c_5bdae9aff8437bf6026cfec4746d5c07 = safedk_cb_c_5bdae9aff8437bf6026cfec4746d5c07(cbVar);
        startTimeStats.stopMeasure("Lcom/my/target/cb;->c(Lcom/my/target/cb;)Landroid/widget/ProgressBar;");
        return progressBarSafedk_cb_c_5bdae9aff8437bf6026cfec4746d5c07;
    }

    static /* synthetic */ View d(cb cbVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->d(Lcom/my/target/cb;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->d(Lcom/my/target/cb;)Landroid/view/View;");
        View viewSafedk_cb_d_6a6bf8b8303c389d629bab1182bbdbcf = safedk_cb_d_6a6bf8b8303c389d629bab1182bbdbcf(cbVar);
        startTimeStats.stopMeasure("Lcom/my/target/cb;->d(Lcom/my/target/cb;)Landroid/view/View;");
        return viewSafedk_cb_d_6a6bf8b8303c389d629bab1182bbdbcf;
    }

    static /* synthetic */ ImageButton e(cb cbVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->e(Lcom/my/target/cb;)Landroid/widget/ImageButton;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ImageButton(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->e(Lcom/my/target/cb;)Landroid/widget/ImageButton;");
        ImageButton imageButtonSafedk_cb_e_f1526e40f097a2cb783aa75acdae6b47 = safedk_cb_e_f1526e40f097a2cb783aa75acdae6b47(cbVar);
        startTimeStats.stopMeasure("Lcom/my/target/cb;->e(Lcom/my/target/cb;)Landroid/widget/ImageButton;");
        return imageButtonSafedk_cb_e_f1526e40f097a2cb783aa75acdae6b47;
    }

    static /* synthetic */ b f(cb cbVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->f(Lcom/my/target/cb;)Lcom/my/target/cb$b;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->f(Lcom/my/target/cb;)Lcom/my/target/cb$b;");
        b bVarSafedk_cb_f_8d8cb4ecc50a0c915f79e0801fe0c709 = safedk_cb_f_8d8cb4ecc50a0c915f79e0801fe0c709(cbVar);
        startTimeStats.stopMeasure("Lcom/my/target/cb;->f(Lcom/my/target/cb;)Lcom/my/target/cb$b;");
        return bVarSafedk_cb_f_8d8cb4ecc50a0c915f79e0801fe0c709;
    }

    static /* synthetic */ ImageButton g(cb cbVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->g(Lcom/my/target/cb;)Landroid/widget/ImageButton;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ImageButton(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->g(Lcom/my/target/cb;)Landroid/widget/ImageButton;");
        ImageButton imageButtonSafedk_cb_g_39e3009c6fb7fef1ca590ecb26827df5 = safedk_cb_g_39e3009c6fb7fef1ca590ecb26827df5(cbVar);
        startTimeStats.stopMeasure("Lcom/my/target/cb;->g(Lcom/my/target/cb;)Landroid/widget/ImageButton;");
        return imageButtonSafedk_cb_g_39e3009c6fb7fef1ca590ecb26827df5;
    }

    static /* synthetic */ void h(cb cbVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->h(Lcom/my/target/cb;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->h(Lcom/my/target/cb;)V");
            safedk_cb_h_5ba3e7e3388d494d4d05031e0bb599f2(cbVar);
            startTimeStats.stopMeasure("Lcom/my/target/cb;->h(Lcom/my/target/cb;)V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.my.target");
        myTargetCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void be() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->be()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->be()V");
            safedk_cb_be_e6678416a573743f07eed4920395b813();
            startTimeStats.stopMeasure("Lcom/my/target/cb;->be()V");
        }
    }

    public boolean canGoBack() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->canGoBack()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->canGoBack()Z");
        boolean zSafedk_cb_canGoBack_acb448b4be00ec9fa70defe0d2a9f0ca = safedk_cb_canGoBack_acb448b4be00ec9fa70defe0d2a9f0ca();
        startTimeStats.stopMeasure("Lcom/my/target/cb;->canGoBack()Z");
        return zSafedk_cb_canGoBack_acb448b4be00ec9fa70defe0d2a9f0ca;
    }

    public void destroy() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->destroy()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->destroy()V");
            safedk_cb_destroy_54819fdf8b7af97ba7b628682763a9ee();
            startTimeStats.stopMeasure("Lcom/my/target/cb;->destroy()V");
        }
    }

    @Nullable
    public b getListener() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->getListener()Lcom/my/target/cb$b;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->getListener()Lcom/my/target/cb$b;");
        b bVarSafedk_cb_getListener_e9e14eb529e230ebbd781a40ee609411 = safedk_cb_getListener_e9e14eb529e230ebbd781a40ee609411();
        startTimeStats.stopMeasure("Lcom/my/target/cb;->getListener()Lcom/my/target/cb$b;");
        return bVarSafedk_cb_getListener_e9e14eb529e230ebbd781a40ee609411;
    }

    public void goBack() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->goBack()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->goBack()V");
            safedk_cb_goBack_63a0868e24aafa30ae8d15a8effd9b8e();
            startTimeStats.stopMeasure("Lcom/my/target/cb;->goBack()V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setListener(@Nullable b listener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->setListener(Lcom/my/target/cb$b;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->setListener(Lcom/my/target/cb$b;)V");
            safedk_cb_setListener_fbba5ab9cb781000d44a711ee8042377(listener);
            startTimeStats.stopMeasure("Lcom/my/target/cb;->setListener(Lcom/my/target/cb$b;)V");
        }
    }

    public void setUrl(@NonNull String url) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;->setUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cb;->setUrl(Ljava/lang/String;)V");
            safedk_cb_setUrl_7efccaec60eaba2f095433eb59517cc9(url);
            startTimeStats.stopMeasure("Lcom/my/target/cb;->setUrl(Ljava/lang/String;)V");
        }
    }

    static TextView safedk_cb_a_1284457bd4e0ad07a26a93bc7b35921a(cb p0) {
        return p0.jd;
    }

    static String safedk_cb_a_3138ebd82378a196058af79f5ba8718c(cb p0, String p1) {
        return p0.K(p1);
    }

    static TextView safedk_cb_b_7eedf38fd9b76db6326619869c857d24(cb p0) {
        return p0.je;
    }

    static ProgressBar safedk_cb_c_5bdae9aff8437bf6026cfec4746d5c07(cb p0) {
        return p0.jl;
    }

    static View safedk_cb_d_6a6bf8b8303c389d629bab1182bbdbcf(cb p0) {
        return p0.jg;
    }

    static ImageButton safedk_cb_e_f1526e40f097a2cb783aa75acdae6b47(cb p0) {
        return p0.jb;
    }

    static b safedk_cb_f_8d8cb4ecc50a0c915f79e0801fe0c709(cb p0) {
        return p0.jm;
    }

    static ImageButton safedk_cb_g_39e3009c6fb7fef1ca590ecb26827df5(cb p0) {
        return p0.ji;
    }

    static void safedk_cb_h_5ba3e7e3388d494d4d05031e0bb599f2(cb p0) {
        p0.bg();
    }

    static void safedk_cb_clinit_91caa064741d9e74d10f91db07a7b67b() {
        iX = cm.bE();
        iY = cm.bE();
    }

    @Nullable
    public b safedk_cb_getListener_e9e14eb529e230ebbd781a40ee609411() {
        return this.jm;
    }

    public void safedk_cb_setListener_fbba5ab9cb781000d44a711ee8042377(b p0) {
        this.jm = p0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cb(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cb;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cb;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.jj = new RelativeLayout(p1);
        this.jk = new WebView(p1);
        this.jb = new ImageButton(p1);
        this.jc = new LinearLayout(p1);
        this.jd = new TextView(p1);
        this.je = new TextView(p1);
        this.jf = new FrameLayout(p1);
        this.jh = new FrameLayout(p1);
        this.ji = new ImageButton(p1);
        this.jl = new ProgressBar(p1, null, android.R.attr.progressBarStyleHorizontal);
        this.jg = new View(p1);
        this.iG = cm.x(p1);
    }

    public boolean safedk_cb_canGoBack_acb448b4be00ec9fa70defe0d2a9f0ca() {
        return this.jk.canGoBack();
    }

    public void safedk_cb_goBack_63a0868e24aafa30ae8d15a8effd9b8e() {
        this.jk.goBack();
    }

    public void safedk_cb_destroy_54819fdf8b7af97ba7b628682763a9ee() {
        this.jk.setWebChromeClient(null);
        this.jk.setWebViewClient(null);
        this.jk.destroy();
    }

    public void safedk_cb_setUrl_7efccaec60eaba2f095433eb59517cc9(String p0) {
        myTargetNetworkBridge.webviewLoadUrl(this.jk, p0);
        this.jd.setText(K(p0));
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void safedk_cb_be_e6678416a573743f07eed4920395b813() {
        WebSettings settings = this.jk.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        settings.setDomStorageEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setAppCachePath(getContext().getCacheDir().getAbsolutePath());
        this.jk.setWebViewClient(new WebViewClient() { // from class: com.my.target.cb.1
            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded("com.my.target", view, url);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.my.target", url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                myTargetNetworkBridge.webviewLoadUrl(view, url);
                cb.a(cb.this).setText(cb.a(cb.this, url));
                return true;
            }
        });
        this.jk.setWebChromeClient(new WebChromeClient() { // from class: com.my.target.cb.2
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
                cb.b(cb.this).setText(view.getTitle());
                cb.b(cb.this).setVisibility(0);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int progress) {
                if (progress < 100 && cb.c(cb.this).getVisibility() == 8) {
                    cb.c(cb.this).setVisibility(0);
                    cb.d(cb.this).setVisibility(8);
                }
                cb.c(cb.this).setProgress(progress);
                if (progress >= 100) {
                    cb.c(cb.this).setVisibility(8);
                    cb.d(cb.this).setVisibility(0);
                }
            }
        });
        bf();
    }

    private void safedk_cb_bf_36aba49e1095211586038d2ae312b503() {
        setOrientation(1);
        setGravity(16);
        a aVar = new a();
        this.jk.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        TypedValue typedValue = new TypedValue();
        int iN = this.iG.n(50);
        if (getContext().getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true)) {
            iN = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        }
        this.jj.setLayoutParams(new LinearLayout.LayoutParams(-1, iN));
        this.jf.setLayoutParams(new LinearLayout.LayoutParams(iN, iN));
        this.jf.setId(iX);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.jb.setLayoutParams(layoutParams);
        this.jb.setImageBitmap(bq.b(iN / 4, this.iG.n(2)));
        this.jb.setContentDescription("Close");
        this.jb.setOnClickListener(aVar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iN, iN);
        if (Build.VERSION.SDK_INT >= 18) {
            layoutParams2.addRule(21);
        } else {
            layoutParams2.addRule(11);
        }
        this.jh.setLayoutParams(layoutParams2);
        this.jh.setId(iY);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        this.ji.setLayoutParams(layoutParams3);
        this.ji.setImageBitmap(bq.q(getContext()));
        this.ji.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.ji.setContentDescription(iZ);
        this.ji.setOnClickListener(aVar);
        cm.a(this.jb, 0, -3355444);
        cm.a(this.ji, 0, -3355444);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15, -1);
        layoutParams4.addRule(1, iX);
        layoutParams4.addRule(0, iY);
        this.jc.setLayoutParams(layoutParams4);
        this.jc.setOrientation(1);
        this.jc.setPadding(this.iG.n(4), this.iG.n(4), this.iG.n(4), this.iG.n(4));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        this.je.setVisibility(8);
        this.je.setLayoutParams(layoutParams5);
        this.je.setTextColor(-16777216);
        this.je.setTextSize(2, 18.0f);
        this.je.setSingleLine();
        this.je.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        this.jd.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.jd.setSingleLine();
        this.jd.setTextSize(2, 12.0f);
        this.jd.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        ClipDrawable clipDrawable = new ClipDrawable(new ColorDrawable(-16537100), GravityCompat.START, 1);
        ColorDrawable colorDrawable = new ColorDrawable(-1968642);
        LayerDrawable layerDrawable = (LayerDrawable) this.jl.getProgressDrawable();
        layerDrawable.setDrawableByLayerId(android.R.id.background, colorDrawable);
        layerDrawable.setDrawableByLayerId(android.R.id.progress, clipDrawable);
        this.jl.setProgressDrawable(layerDrawable);
        this.jl.setLayoutParams(new LinearLayout.LayoutParams(-1, this.iG.n(2)));
        this.jl.setProgress(0);
        LinearLayout linearLayout = this.jc;
        TextView textView = this.je;
        if (textView != null) {
            linearLayout.addView(textView);
        }
        LinearLayout linearLayout2 = this.jc;
        TextView textView2 = this.jd;
        if (textView2 != null) {
            linearLayout2.addView(textView2);
        }
        FrameLayout frameLayout = this.jf;
        ImageButton imageButton = this.jb;
        if (imageButton != null) {
            frameLayout.addView(imageButton);
        }
        FrameLayout frameLayout2 = this.jh;
        ImageButton imageButton2 = this.ji;
        if (imageButton2 != null) {
            frameLayout2.addView(imageButton2);
        }
        RelativeLayout relativeLayout = this.jj;
        FrameLayout frameLayout3 = this.jf;
        if (frameLayout3 != null) {
            relativeLayout.addView(frameLayout3);
        }
        RelativeLayout relativeLayout2 = this.jj;
        LinearLayout linearLayout3 = this.jc;
        if (linearLayout3 != null) {
            relativeLayout2.addView(linearLayout3);
        }
        RelativeLayout relativeLayout3 = this.jj;
        FrameLayout frameLayout4 = this.jh;
        if (frameLayout4 != null) {
            relativeLayout3.addView(frameLayout4);
        }
        RelativeLayout relativeLayout4 = this.jj;
        if (relativeLayout4 != null) {
            addView(relativeLayout4);
        }
        this.jg.setBackgroundColor(-5592406);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, 1);
        this.jg.setVisibility(8);
        this.jg.setLayoutParams(layoutParams6);
        ProgressBar progressBar = this.jl;
        if (progressBar != null) {
            addView(progressBar);
        }
        View view = this.jg;
        if (view != null) {
            addView(view);
        }
        WebView webView = this.jk;
        if (webView != null) {
            addView(webView);
        }
    }

    private String safedk_cb_K_1a565a112b2bf978040fa3ef2854f68a(String p0) {
        try {
            URI uri = new URI(p0);
            return uri.getScheme() + "://" + uri.getHost();
        } catch (URISyntaxException e) {
            e.printStackTrace();
            return p0;
        }
    }

    private void safedk_cb_bg_4b6db75f941f523da9dd1190ef72a978() {
        String url = this.jk.getUrl();
        if (!TextUtils.isEmpty(url)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
                if (!(getContext() instanceof Activity)) {
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), intent);
            } catch (Exception e) {
                g.a("unable to open url " + url);
            }
        }
    }

    /* JADX INFO: compiled from: WebViewBrowser.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class a implements View.OnClickListener {
        private a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == cb.e(cb.this)) {
                if (cb.f(cb.this) != null) {
                    cb.f(cb.this).bh();
                }
            } else if (view == cb.g(cb.this)) {
                cb.h(cb.this);
            }
        }
    }
}
