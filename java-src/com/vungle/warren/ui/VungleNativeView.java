package com.vungle.warren.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleCameraBridge;
import com.safedk.android.internal.partials.VungleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.AdvertisementPresenterFactory;
import com.vungle.warren.DirectDownloadAdapter;
import com.vungle.warren.VungleNativeAd;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.presenter.AdvertisementPresenter;

/* JADX INFO: loaded from: classes3.dex */
public class VungleNativeView extends WebView implements AdView, VungleNativeAd {
    private static final String TAG = null;
    private Handler handler;
    private AdvertisementPresenter presenter;
    private final AdvertisementPresenterFactory presenterFactory;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;-><clinit>()V");
            safedk_VungleNativeView_clinit_36c6acc88117b4c9bc737e07397e971a();
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VungleNativeView(Context context, String placementID, DirectDownloadAdapter directDownloadAdapter, AdvertisementPresenter.EventListener listener) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/warren/DirectDownloadAdapter;Lcom/vungle/warren/presenter/AdvertisementPresenter$EventListener;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, placementID, directDownloadAdapter, listener, startTimeStats);
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/warren/DirectDownloadAdapter;Lcom/vungle/warren/presenter/AdvertisementPresenter$EventListener;)V");
    }

    @SuppressLint({"AddJavascriptInterface", "SetJavaScriptEnabled"})
    private void prepare(Bundle savedInstanceState) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->prepare(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->prepare(Landroid/os/Bundle;)V");
            safedk_VungleNativeView_prepare_9b45cea421f33e116990df75116d6384(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->prepare(Landroid/os/Bundle;)V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.b);
        VungleCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    @Override // com.vungle.warren.ui.AdView
    public void close() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->close()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->close()V");
            safedk_VungleNativeView_close_3be2bfe5c15c476aef16eacec1db6128();
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->close()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.b);
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.vungle.warren.VungleNativeAd
    public void finishDisplayingAd() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->finishDisplayingAd()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->finishDisplayingAd()V");
            safedk_VungleNativeView_finishDisplayingAd_4445a85c83b87994a6eafeb7edeb21ce();
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->finishDisplayingAd()V");
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public String getWebsiteUrl() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->getWebsiteUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.b)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->getWebsiteUrl()Ljava/lang/String;");
        String strSafedk_VungleNativeView_getWebsiteUrl_c18b529e85f3328ffcc2d0e896cd6f6c = safedk_VungleNativeView_getWebsiteUrl_c18b529e85f3328ffcc2d0e896cd6f6c();
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->getWebsiteUrl()Ljava/lang/String;");
        return strSafedk_VungleNativeView_getWebsiteUrl_c18b529e85f3328ffcc2d0e896cd6f6c;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.b)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->onPause()V");
        if (!DexBridge.isSDKEnabled(b.b)) {
            super.onPause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->onPause()V");
        safedk_VungleNativeView_onPause_bf642d43d2093d11baf597d2530c1498();
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->onPause()V");
    }

    @Override // android.webkit.WebView
    public void onResume() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->onResume()V");
        if (!DexBridge.isSDKEnabled(b.b)) {
            super.onResume();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->onResume()V");
        safedk_VungleNativeView_onResume_8f89bf7037466995ced2bc17895fe24b();
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->onResume()V");
    }

    @Override // com.vungle.warren.ui.AdView
    public void open(String url) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->open(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->open(Ljava/lang/String;)V");
            safedk_VungleNativeView_open_6787ff1c15bfd4d6d37679feabefce12(url);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->open(Ljava/lang/String;)V");
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void playVideo(Uri uri, boolean startMuted) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->playVideo(Landroid/net/Uri;Z)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->playVideo(Landroid/net/Uri;Z)V");
            safedk_VungleNativeView_playVideo_77dd208a2c0f37a4aec7e71f35576163(uri, startMuted);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->playVideo(Landroid/net/Uri;Z)V");
        }
    }

    @Override // com.vungle.warren.VungleNativeAd
    public View renderNativeView() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->renderNativeView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.b)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->renderNativeView()Landroid/view/View;");
        View viewSafedk_VungleNativeView_renderNativeView_2c77b04b4dc80f9483b2e1a992986bfd = safedk_VungleNativeView_renderNativeView_2c77b04b4dc80f9483b2e1a992986bfd();
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->renderNativeView()Landroid/view/View;");
        return viewSafedk_VungleNativeView_renderNativeView_2c77b04b4dc80f9483b2e1a992986bfd;
    }

    @Override // com.vungle.warren.VungleNativeAd
    public void setAdVisibility(boolean isVisible) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->setAdVisibility(Z)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->setAdVisibility(Z)V");
            safedk_VungleNativeView_setAdVisibility_763f7cf404e8f758051a84bda8caa578(isVisible);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->setAdVisibility(Z)V");
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void setOrientation(int orientation) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->setOrientation(I)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->setOrientation(I)V");
            safedk_VungleNativeView_setOrientation_84545e235aca14ac508bfbf431561d51(orientation);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->setOrientation(I)V");
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void setVisibility(boolean isVisible) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->setVisibility(Z)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->setVisibility(Z)V");
            safedk_VungleNativeView_setVisibility_a5dfa5a1c99cd9005dbb9a12cd32d9cc(isVisible);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->setVisibility(Z)V");
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void showCTAOverlay(boolean clickEnabled, boolean enabled, int size) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->showCTAOverlay(ZZI)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->showCTAOverlay(ZZI)V");
            safedk_VungleNativeView_showCTAOverlay_95e96eb9495811c627ebdf5aaebca2d1(clickEnabled, enabled, size);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->showCTAOverlay(ZZI)V");
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void showCloseButton() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->showCloseButton()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->showCloseButton()V");
            safedk_VungleNativeView_showCloseButton_90d4f03187d1f9906ad734ad793a8ec7();
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->showCloseButton()V");
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void showDialog(String title, String body, String resume, String close, DialogInterface.OnClickListener responseListener) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->showDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->showDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V");
            safedk_VungleNativeView_showDialog_cc55e485ae1068cdebb1b9d99a763afc(title, body, resume, close, responseListener);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->showDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V");
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void showWebsite(String url) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->showWebsite(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->showWebsite(Ljava/lang/String;)V");
            safedk_VungleNativeView_showWebsite_3ec942f1bb9fb07197c4af7231b5de47(url);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->showWebsite(Ljava/lang/String;)V");
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void updateWindow(boolean isFlexView) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;->updateWindow(Z)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleNativeView;->updateWindow(Z)V");
            safedk_VungleNativeView_updateWindow_682d2421f0df4fa7f493c3ec609feace(isFlexView);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleNativeView;->updateWindow(Z)V");
        }
    }

    static void safedk_VungleNativeView_clinit_36c6acc88117b4c9bc737e07397e971a() {
        TAG = VungleNativeView.class.getName();
    }

    public void safedk_VungleNativeView_onResume_8f89bf7037466995ced2bc17895fe24b() {
        super.onResume();
        Log.d(TAG, "Resuming Flex");
        this.presenter.play();
    }

    public void safedk_VungleNativeView_onPause_bf642d43d2093d11baf597d2530c1498() {
        super.onPause();
        this.presenter.stop(false, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VungleNativeView(Context p1, String p2, DirectDownloadAdapter p3, AdvertisementPresenter.EventListener p4, StartTimeStats p5) {
        super(p1);
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleNativeView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/warren/DirectDownloadAdapter;Lcom/vungle/warren/presenter/AdvertisementPresenter$EventListener;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.vungle|Lcom/vungle/warren/ui/VungleNativeView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/warren/DirectDownloadAdapter;Lcom/vungle/warren/presenter/AdvertisementPresenter$EventListener;)V")) {
            return;
        }
        super(p1);
        this.presenterFactory = new AdvertisementPresenterFactory();
        setLayerType(2, null);
        this.presenter = this.presenterFactory.getAdPresenter(p2, null, null);
        if (this.presenter == null) {
            if (p4 != null) {
                p4.onError(new VungleException(10));
                return;
            }
            return;
        }
        this.presenter.attach(this);
        if (p3 != null) {
            p3.getSdkDownloadClient().setAdWebView(this);
            this.presenter.setDirectDownloadAdapter(p3);
        }
        this.presenter.setEventListener(p4);
        this.presenter.prepare(null);
        this.handler = new Handler();
        prepare(null);
    }

    @SuppressLint({"AddJavascriptInterface", "SetJavaScriptEnabled"})
    private void safedk_VungleNativeView_prepare_9b45cea421f33e116990df75116d6384(Bundle p0) {
        WebViewClient webViewClient = this.presenter.getWebViewClient();
        setWebViewClient(webViewClient);
        WebSettings webSettings = getSettings();
        webSettings.setBuiltInZoomControls(false);
        webSettings.setJavaScriptEnabled(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setSaveFormData(true);
        webSettings.setUseWideViewPort(false);
        addJavascriptInterface(new JavascriptBridge(this.presenter), Constants.JAVASCRIPT_INTERFACE_NAME);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
        if (Build.VERSION.SDK_INT < 17) {
            setAdVisibility(true);
        } else if (Build.VERSION.SDK_INT <= 19) {
            getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        if (Build.VERSION.SDK_INT > 19) {
            setVisibility(4);
        }
    }

    public void safedk_VungleNativeView_finishDisplayingAd_4445a85c83b87994a6eafeb7edeb21ce() {
        VungleNetworkBridge.webviewLoadUrl(this, "about:blank");
        this.presenter.stop(false, true);
    }

    public View safedk_VungleNativeView_renderNativeView_2c77b04b4dc80f9483b2e1a992986bfd() {
        return this;
    }

    public void safedk_VungleNativeView_setAdVisibility_763f7cf404e8f758051a84bda8caa578(boolean p0) {
        this.presenter.setAdVisibility(p0);
    }

    public void safedk_VungleNativeView_setOrientation_84545e235aca14ac508bfbf431561d51(int p0) {
    }

    public void safedk_VungleNativeView_playVideo_77dd208a2c0f37a4aec7e71f35576163(Uri p0, boolean p1) {
        throw new UnsupportedOperationException("VungleNativeView does not implement a video player.");
    }

    public void safedk_VungleNativeView_showWebsite_3ec942f1bb9fb07197c4af7231b5de47(String p0) {
        VungleNetworkBridge.webviewLoadUrl(this, p0);
    }

    public String safedk_VungleNativeView_getWebsiteUrl_c18b529e85f3328ffcc2d0e896cd6f6c() {
        return getUrl();
    }

    public void safedk_VungleNativeView_close_3be2bfe5c15c476aef16eacec1db6128() {
        if (this.presenter.handleExit(null)) {
            finishDisplayingAd();
        }
    }

    public void safedk_VungleNativeView_showCloseButton_90d4f03187d1f9906ad734ad793a8ec7() {
        throw new UnsupportedOperationException("VungleNativeView does not implement a close button");
    }

    public void safedk_VungleNativeView_showCTAOverlay_95e96eb9495811c627ebdf5aaebca2d1(boolean p0, boolean p1, int p2) {
    }

    public void safedk_VungleNativeView_open_6787ff1c15bfd4d6d37679feabefce12(String p0) {
        Log.v(TAG, "Opening " + p0);
        try {
            Intent i = Intent.parseUri(p0, 0);
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(i, 268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), i);
        } catch (Exception ex) {
            Log.e(TAG, "Cannot open url " + ex.getLocalizedMessage());
        }
    }

    public void safedk_VungleNativeView_showDialog_cc55e485ae1068cdebb1b9d99a763afc(String p0, String p1, String p2, String p3, DialogInterface.OnClickListener p4) {
        throw new UnsupportedOperationException("VungleNativeView does not implement a dialog.");
    }

    public void safedk_VungleNativeView_updateWindow_682d2421f0df4fa7f493c3ec609feace(boolean p0) {
    }

    public void safedk_VungleNativeView_setVisibility_a5dfa5a1c99cd9005dbb9a12cd32d9cc(boolean p0) {
        int setVisibilityState = p0 ? 0 : 4;
        setVisibility(setVisibilityState);
    }
}
