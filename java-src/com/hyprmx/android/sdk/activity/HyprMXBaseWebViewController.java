package com.hyprmx.android.sdk.activity;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.support.v4.app.ActivityCompat;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.hyprmx.android.sdk.ApiHelper;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.hyprmx.android.sdk.api.data.Image;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.api.data.OffersAvailableResponse;
import com.hyprmx.android.sdk.api.data.UiComponents;
import com.hyprmx.android.sdk.api.data.WebTrafficObject;
import com.hyprmx.android.sdk.utility.DetachableClickListener;
import com.hyprmx.android.sdk.utility.HyprMXErrorType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.ImageCacheManager;
import com.hyprmx.android.sdk.utility.OfferJSInterface;
import com.hyprmx.android.sdk.utility.OnJSEventListener;
import com.hyprmx.android.sdk.utility.SizeConstraint;
import com.hyprmx.android.sdk.utility.Utils;
import com.ironsource.sdk.constants.Constants;
import com.my.target.v;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXCameraBridge;
import com.safedk.android.internal.partials.HyprMXFilesBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import org.json.JSONException;
import org.springframework.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HyprMXBaseWebViewController extends HyprMXBaseViewController implements OfferViewerHandler.OfferViewerHandlerListener {
    private HyprMXWebChromeClient A;
    private ProgressBar B;
    private ImageView C;
    private RelativeLayout D;
    private String E;
    private ValueCallback<Uri[]> F;
    final int g;
    final OfferViewerHandler h;
    final ApiHelper i;
    final Offer j;
    final OfferJSInterface k;
    Bundle l;
    String m;
    RelativeLayout n;
    AlertDialog o;
    RelativeLayout p;
    AlertDialog q;
    boolean r;
    boolean s;
    boolean t;
    boolean u;
    HyprMXWebView v;
    a w;
    b x;
    private HyprMXWebViewClient y;
    private String z;

    interface a {
        void handleOnProgressChanged(WebView webView, int i);

        void loadWebTrafficOffer(WebTrafficObject webTrafficObject);
    }

    interface b {
        void handleOnPageFinished(String str, boolean z);
    }

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.hyprmx");
        HyprMXCameraBridge.activityStartActivityForResult(p0, p1, p2);
    }

    public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
    }

    public static String safedk_Intent_getDataString_f7811ea32686c657fbd734c9fe48590d(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getDataString()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getDataString();
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f363fb2f5ec9cce95f654cf558ee12c3(Intent p0, String p1, Parcelable[] p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;[Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static ComponentName safedk_Intent_resolveActivity_2157619a429f5eefe8a5cd3fee73da2a(Intent p0, PackageManager p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;");
        return p0 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.resolveActivity(p1);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    HyprMXBaseWebViewController(Activity activity, Bundle savedInstanceState, Offer offer, HyprMXBaseViewController.a hyprMXBaseViewControllerListener, ApiHelper apiHelper, HyprMXWebView webView, OfferViewerHandler handler, OfferJSInterface offerJSInterface, HyprMXWebViewClient webViewClient) {
        super(activity, hyprMXBaseViewControllerListener);
        this.g = offer.offerInitiationTimeout * 1000;
        this.h = handler;
        this.r = offer.showCloseButton;
        this.j = offer;
        this.i = apiHelper;
        this.v = webView;
        this.k = offerJSInterface;
        this.l = savedInstanceState;
        this.y = webViewClient;
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void a(Bundle bundle) {
        bundle.putBoolean("payout_complete", this.f);
        bundle.putString("recovery_url", this.m);
        bundle.putString("thank_you_url", this.z);
    }

    /* JADX WARN: switch over string: strings are not added: [[]] */
    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    void a() {
        super.a();
        if (HyprMXHelper.getInstance() == null) {
            HyprMXLog.w("HyprMXHelper instance is null when creating HyprMXOfferViewerActivity. Cancelling offer.");
            c();
            return;
        }
        if (DependencyHolder.getInstance().getHyprMXOfferHolder() == null) {
            HyprMXLog.w("HyprMXOfferHolder instance is null when creating HyprMXOfferViewerActivity. Cancelling offer.");
            c();
            return;
        }
        Utils.assertRunningOnMainThread();
        String str = this.j.allowedOrientation;
        if (str != null) {
            switch (str) {
                case "portrait":
                    this.d.onSetRequestedOrientation(1);
                    break;
                case "landscape":
                    this.d.onSetRequestedOrientation(0);
                    break;
            }
        }
        i();
        Utils.assertRunningOnMainThread();
        this.v.initializeWebViewSettings(this.a);
        RelativeLayout relativeLayout = this.D;
        RelativeLayout relativeLayout2 = this.p;
        Utils.assertRunningOnMainThread();
        RelativeLayout relativeLayout3 = new RelativeLayout(this.a);
        relativeLayout3.setBackgroundColor(-16777216);
        ProgressBar progressBar = new ProgressBar(this.a, null, R.attr.progressBarStyle);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        if (progressBar != null) {
            relativeLayout3.addView(progressBar, layoutParams);
        }
        this.A = new HyprMXWebChromeClient(relativeLayout, relativeLayout2, relativeLayout3, this.h, this.w, this);
        this.A.a = new HyprMXWebChromeClient.a() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.2
            @Override // com.hyprmx.android.sdk.activity.HyprMXWebChromeClient.a
            public final boolean a(ValueCallback<Uri[]> valueCallback) {
                return HyprMXBaseWebViewController.this.a(valueCallback);
            }
        };
        this.v.setWebChromeClient(this.A);
        this.y.setHyprMXWebViewClientListener(new HyprMXWebViewClient.HyprMXWebViewClientListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.3
            @Override // com.hyprmx.android.sdk.activity.HyprMXWebViewClient.HyprMXWebViewClientListener
            public final void onWebViewClientPageFinished(WebView view, String url) {
                Utils.assertRunningOnMainThread();
                HyprMXLog.d("setupWebView - onPageFinished for url - " + url);
                if (HyprMXBaseWebViewController.this.f) {
                    HyprMXBaseWebViewController.this.h.finishPageReadyTimeout();
                }
                if (HyprMXBaseWebViewController.this.q == null) {
                    if (HyprMXBaseWebViewController.this.n != null && HyprMXBaseWebViewController.this.n.getVisibility() == 0) {
                        HyprMXBaseWebViewController.this.n.setVisibility(8);
                    }
                    if (HyprMXBaseWebViewController.this.x != null) {
                        HyprMXBaseWebViewController.this.x.handleOnPageFinished(url, false);
                    }
                }
            }

            @Override // com.hyprmx.android.sdk.activity.HyprMXWebViewClient.HyprMXWebViewClientListener
            public final void onWebViewClientReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                HyprMXLog.e("onReceivedError called with description - " + description + " for url - " + failingUrl);
                HyprMXBaseWebViewController.this.a(HyprMXBaseWebViewController.this.a);
            }

            @Override // com.hyprmx.android.sdk.activity.HyprMXWebViewClient.HyprMXWebViewClientListener
            public final void onPageStarted(WebView view, String url, Bitmap favicon) {
                HyprMXLog.d("onPageStarted for url: " + url);
                HyprMXBaseWebViewController.this.startNewActivityIfApplicable(view, url, false);
            }

            @Override // com.hyprmx.android.sdk.activity.HyprMXWebViewClient.HyprMXWebViewClientListener
            public final boolean shouldOverrideUrlLoading(WebView view, String url) {
                return HyprMXBaseWebViewController.this.startNewActivityIfApplicable(view, url, false);
            }
        });
        this.v.setWebViewClient(this.y);
        this.v.removeJavascriptInterface(OfferJSInterface.JS_INTERFACE);
        this.v.addJavascriptInterface(this.k, OfferJSInterface.JS_INTERFACE);
        OfferJSInterface offerJSInterface = this.k;
        Utils.assertRunningOnMainThread();
        offerJSInterface.setOnJSEventListener(new OnJSEventListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.4
            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void pageReady() {
                HyprMXBaseWebViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.4.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Utils.assertRunningOnMainThread();
                        HyprMXLog.d("PAGE READY");
                        HyprMXBaseWebViewController.this.u = true;
                        HyprMXBaseWebViewController.this.h.finishPageReadyTimeout();
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void payoutComplete() {
                HyprMXLog.d("Payout completed notification.");
                HyprMXBaseWebViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.4.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXBaseWebViewController.this.f = true;
                        if (HyprMXBaseWebViewController.this.o != null && HyprMXBaseWebViewController.this.o.isShowing()) {
                            HyprMXBaseWebViewController.this.o.dismiss();
                        }
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void setRecoveryUrl(final String recoveryUrl) {
                HyprMXLog.d("Setting recovery URL: " + recoveryUrl);
                HyprMXBaseWebViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.4.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Utils.assertRunningOnMainThread();
                        HyprMXBaseWebViewController.this.m = recoveryUrl;
                        if (HyprMXBaseWebViewController.this.f && HyprMXBaseWebViewController.this.A.onHandleBackPressed()) {
                            HyprMXNetworkBridge.webviewLoadUrl(HyprMXBaseWebViewController.this.v, recoveryUrl);
                        }
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void notifyVideoEnd() {
                HyprMXBaseWebViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.4.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXBaseWebViewController.this.A.onHideCustomView();
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void closeOfferViewer() {
                HyprMXLog.d("closeOfferViewer()");
                HyprMXBaseWebViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.4.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        Utils.assertRunningOnMainThread();
                        if (HyprMXBaseWebViewController.this.f) {
                            HyprMXBaseWebViewController.this.c();
                        } else {
                            HyprMXBaseWebViewController.this.k();
                        }
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void throwBoomerang(final String webTrafficObjectString) {
                HyprMXBaseWebViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.4.6
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebTrafficObject webTrafficObjectFromJson;
                        HyprMXLog.d("throwBoomerang");
                        HyprMXBaseWebViewController.this.h.finishPageReadyTimeout();
                        if (HyprMXBaseWebViewController.this.v != null && !HyprMXBaseWebViewController.this.s) {
                            try {
                                webTrafficObjectFromJson = WebTrafficObject.fromJson(webTrafficObjectString);
                            } catch (JSONException e) {
                                HyprMXLog.e("Exception deserializing WebTrafficObject from JSON String", e);
                                webTrafficObjectFromJson = null;
                            }
                            if (webTrafficObjectFromJson == null) {
                                Toast.makeText(HyprMXBaseWebViewController.this.a, "Error with displaying offer.", 1).show();
                                HyprMXLog.e("Error with displaying offer.");
                                HyprMXBaseWebViewController.this.i.sendClientError(HyprMXErrorType.HYPRErrorTypeSDKInternalError, "Error with displaying offer because WebTrafficObject is null.", 4);
                                HyprMXBaseWebViewController.this.c();
                                return;
                            }
                            HyprMXNetworkBridge.webviewLoadUrl(HyprMXBaseWebViewController.this.v, "about:blank");
                            if (HyprMXBaseWebViewController.this.w != null) {
                                HyprMXBaseWebViewController.this.w.loadWebTrafficOffer(webTrafficObjectFromJson);
                            }
                            HyprMXBaseWebViewController.this.z = webTrafficObjectFromJson.completionUrl;
                        }
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void onError() {
                HyprMXBaseWebViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.4.7
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXLog.d(v.aG);
                        HyprMXBaseWebViewController.this.a(HyprMXBaseWebViewController.this.a);
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void offerDidComplete() {
                HyprMXLog.d("Offer completed notification.");
                HyprMXBaseWebViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.4.8
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXBaseWebViewController.this.t = true;
                    }
                });
            }
        });
        this.h.setOfferViewerHandlerListener(this);
        if (this.l != null) {
            this.f = this.l.getBoolean("payout_complete");
            this.m = this.l.getString("recovery_url");
            this.z = this.l.getString("thank_you_url");
            if (this.f) {
                if (this.m != null) {
                    if (this.m.contains("?")) {
                        HyprMXLog.d("loading recovery url");
                        HyprMXNetworkBridge.webviewLoadUrl(this.v, this.m);
                        return;
                    } else {
                        ArrayList arrayList = new ArrayList(Arrays.asList(this.m.split(Constants.RequestParameters.AMPERSAND)));
                        arrayList.remove(0);
                        a(arrayList);
                        return;
                    }
                }
                if (this.z != null) {
                    HyprMXLog.d("loading thank you url");
                    HyprMXNetworkBridge.webviewLoadUrl(this.v, this.z);
                    return;
                }
                this.i.sendClientError(HyprMXErrorType.HYPRErrorTypeSDKInternalError, "thank you url cannot be null, when payout is complete.", 4);
            }
            c();
            return;
        }
        Utils.assertRunningOnMainThread();
        OffersAvailableResponse currentOffers = DependencyHolder.getInstance().getHyprMXOfferHolder().getCurrentOffers();
        if (currentOffers != null && currentOffers.hasLoadingScreen) {
            UiComponents.WebLoadingScreen webLoadingScreen = currentOffers.uiComponents.webLoadingScreen;
            HyprMXViewUtilities.fetchAppropriateImageForSize(webLoadingScreen.webLoadingScreenImage, SizeConstraint.forWidth(HyprMXViewUtilities.displayWidth(this.a)), new ImageCacheManager.OnImageLoadedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.1
                @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                public final void onImageLoaded(String imageUrl, Object opaqueData) {
                    final Image image = (Image) opaqueData;
                    HyprMXBaseWebViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            HyprMXBaseWebViewController.this.B.setVisibility(8);
                            HyprMXBaseWebViewController.this.C.setBackground(HyprMXViewUtilities.createSpriteSheetDrawable(image, -1, ImageCacheManager.getInstance().getBitmapFromCache(image.url)));
                        }
                    });
                }

                @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                public final void onLoadFailure(String imageUrl, Object opaqueData) {
                    HyprMXLog.e("failed to download image. url: " + imageUrl);
                }
            });
            if (webLoadingScreen.webLoadingBackgroundColorString != null) {
                this.C.setBackgroundColor(HyprMXViewUtilities.getColor(1.0f, webLoadingScreen.webLoadingBackgroundColorString));
                this.n.setBackgroundColor(HyprMXViewUtilities.getColor(1.0f, webLoadingScreen.webLoadingBackgroundColorString));
            }
        } else {
            this.C.setVisibility(8);
        }
        j();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    void b() {
        super.b();
        if (this.v != null) {
            this.v.onResume();
            if (this.u && !this.f) {
                HyprMXNetworkBridge.webviewLoadUrl(this.v, "javascript: VASTPlayer.requestedNavigationDidClose()");
            }
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    void d() {
        if (this.v != null) {
            this.v.onPause();
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void e() {
        if (this.A != null) {
            this.A.onHideCustomView();
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    void g() {
        if (this.q != null && this.q.isShowing()) {
            this.q.dismiss();
        }
        if (this.o != null && this.o.isShowing()) {
            this.o.dismiss();
        }
        HyprMXNetworkBridge.webviewLoadUrl(this.v, "about:blank");
        if (this.v.getParent() != null) {
            ((ViewGroup) this.v.getParent()).removeView(this.v);
        }
        this.v.destroy();
        super.g();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    void onBackPressed() {
        if (!this.A.onHandleBackPressed()) {
            if (this.e != null && this.e.getVisibility() == 0) {
                this.e.popWebViewFromBackStack(this);
                return;
            }
            if (this.f || this.t) {
                c();
                return;
            }
            if (this.v.canGoBack() && !this.j.type.equals("web_traffic")) {
                this.v.goBack();
                return;
            }
            if (this.r) {
                if (this.o != null && this.o.isShowing()) {
                    this.o.dismiss();
                    return;
                } else {
                    k();
                    return;
                }
            }
            HyprMXLog.d("This offer is non-closable.");
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    public void removeNewClosableWebViewAndResumeOffer(boolean returnToOffer) {
        HyprMXLog.d("Hiding WebView with closable nav bar.");
        super.removeNewClosableWebViewAndResumeOffer(returnToOffer);
        if (returnToOffer) {
            HyprMXNetworkBridge.webviewLoadUrl(this.v, "javascript: VASTPlayer.requestedNavigationDidClose()");
        }
    }

    @Override // com.hyprmx.android.sdk.activity.OfferViewerHandler.OfferViewerHandlerListener
    public void onHandleMessageTimeOut() {
        this.i.sendClientError(HyprMXErrorType.HYPRErrorTypeUnspecified, "Page load timeout. pageReady was not called.", 3);
        this.n.setVisibility(8);
        this.r = true;
        if (this.a != null) {
            a(this.a);
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final ViewGroup f() {
        return this.p;
    }

    void i() {
        Utils.assertRunningOnMainThread();
        this.p = new RelativeLayout(this.a);
        this.p.setId(155);
        this.p.setBackgroundColor(-16777216);
        Utils.assertRunningOnMainThread();
        RelativeLayout relativeLayout = this.b;
        RelativeLayout relativeLayout2 = this.p;
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams = this.c;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2, layoutParams);
        }
        this.v.setId(150);
        RelativeLayout relativeLayout3 = this.p;
        HyprMXWebView hyprMXWebView = this.v;
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams2 = this.c;
        if (hyprMXWebView != null) {
            relativeLayout3.addView(hyprMXWebView, layoutParams2);
        }
        this.n = new RelativeLayout(this.a);
        this.n.setId(151);
        Utils.assertRunningOnMainThread();
        RelativeLayout relativeLayout4 = this.b;
        RelativeLayout relativeLayout5 = this.n;
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams3 = this.c;
        if (relativeLayout5 != null) {
            relativeLayout4.addView(relativeLayout5, layoutParams3);
        }
        this.C = new ImageView(this.a);
        this.C.setId(152);
        this.C.setContentDescription(null);
        RelativeLayout relativeLayout6 = this.n;
        ImageView imageView = this.C;
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams4 = this.c;
        if (imageView != null) {
            relativeLayout6.addView(imageView, layoutParams4);
        }
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(13);
        this.B = new ProgressBar(this.a, null, R.attr.progressBarStyleLarge);
        this.B.setId(153);
        this.B.setIndeterminate(true);
        RelativeLayout relativeLayout7 = this.n;
        ProgressBar progressBar = this.B;
        if (progressBar != null) {
            relativeLayout7.addView(progressBar, layoutParams5);
        }
        this.D = new RelativeLayout(this.a);
        this.D.setId(154);
        this.D.setVisibility(4);
        this.D.setBackgroundColor(-16777216);
        Utils.assertRunningOnMainThread();
        RelativeLayout relativeLayout8 = this.b;
        RelativeLayout relativeLayout9 = this.D;
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams6 = this.c;
        if (relativeLayout9 != null) {
            relativeLayout8.addView(relativeLayout9, layoutParams6);
        }
    }

    protected void j() {
        a((List<String>) null);
    }

    private void a(List<String> list) {
        String playerRequestBodyString = this.i.getPlayerRequestBodyString(this.j.id, this.j.getTransactionId(), this.j.getRewardToken());
        String strConcat = this.j.catalogFrameUrl;
        if (list != null) {
            strConcat = strConcat.concat("?" + TextUtils.join(Constants.RequestParameters.AMPERSAND, list));
        }
        this.h.startPageReadyTimer(this.g);
        HyprMXNetworkBridge.webviewPostUrl(this.v, strConcat, playerRequestBodyString.getBytes());
    }

    protected final void k() {
        Utils.assertRunningOnMainThread();
        if (this.j.cancellationDialog == null || this.j.cancellationDialog.messageText == null || this.j.cancellationDialog.exitText == null || this.j.cancellationDialog.continueText == null) {
            HyprMXNetworkBridge.webviewLoadUrl(this.v, "about:blank");
            this.s = true;
            c();
        } else if (this.o == null) {
            DetachableClickListener detachableClickListenerWrap = DetachableClickListener.wrap(new DialogInterface.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialog, int which) {
                    dialog.dismiss();
                    HyprMXNetworkBridge.webviewLoadUrl(HyprMXBaseWebViewController.this.v, "about:blank");
                    HyprMXBaseWebViewController.this.s = true;
                    HyprMXBaseWebViewController.this.c();
                }
            });
            this.o = new AlertDialog.Builder(this.a).setMessage(this.j.cancellationDialog.messageText).setNegativeButton(this.j.cancellationDialog.exitText, detachableClickListenerWrap).setPositiveButton(this.j.cancellationDialog.continueText, (DialogInterface.OnClickListener) null).setCancelable(true).create();
            this.o.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.6
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialog) {
                    HyprMXBaseWebViewController.this.o = null;
                }
            });
            this.o.setCanceledOnTouchOutside(true);
            if (!this.a.isFinishing()) {
                this.o.show();
            }
            detachableClickListenerWrap.clearOnDetach(this.o);
        }
    }

    protected final void a(Activity activity) {
        Utils.assertRunningOnMainThread();
        HyprMXLog.d("Show network error dialog.");
        this.h.finishPageReadyTimeout();
        HyprMXNetworkBridge.webviewLoadUrl(this.v, "about:blank");
        String activityNetworkErrorMsg = Utils.getActivityNetworkErrorMsg(activity);
        DetachableClickListener detachableClickListenerWrap = DetachableClickListener.wrap(new DialogInterface.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                HyprMXBaseWebViewController.this.c();
            }
        });
        this.q = new AlertDialog.Builder(activity).setMessage(activityNetworkErrorMsg).setNegativeButton("Ok", detachableClickListenerWrap).setCancelable(false).create();
        this.q.setCanceledOnTouchOutside(false);
        if (!activity.isFinishing()) {
            this.q.show();
        }
        detachableClickListenerWrap.clearOnDetach(this.q);
    }

    private void l() {
        File fileFileCreateTempFile;
        Intent[] intentArr;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (safedk_Intent_resolveActivity_2157619a429f5eefe8a5cd3fee73da2a(intent, this.a.getPackageManager()) != null) {
            try {
                fileFileCreateTempFile = HyprMXFilesBridge.fileCreateTempFile("JPEG_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + "_", DefaultSpeechAnimation.DOT_JPG, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
                try {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "PhotoPath", this.E);
                } catch (IOException e) {
                    e = e;
                    HyprMXLog.e("Unable to create Image File", e);
                }
            } catch (IOException e2) {
                e = e2;
                fileFileCreateTempFile = null;
            }
            if (fileFileCreateTempFile != null) {
                this.E = ResourceUtils.FILE_URL_PREFIX + fileFileCreateTempFile.getAbsolutePath();
                safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "output", Uri.fromFile(fileFileCreateTempFile));
            } else {
                intent = null;
            }
        }
        Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
        safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intent2, "android.intent.category.OPENABLE");
        safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent2, "image/*");
        if (intent != null) {
            intentArr = new Intent[]{intent};
        } else {
            intentArr = new Intent[0];
        }
        Intent intent3 = new Intent("android.intent.action.CHOOSER");
        safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent3, "android.intent.extra.INTENT", intent2);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent3, "android.intent.extra.TITLE", "Image Chooser");
        safedk_Intent_putExtra_f363fb2f5ec9cce95f654cf558ee12c3(intent3, "android.intent.extra.INITIAL_INTENTS", intentArr);
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.a, intent3, 1);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    void a(int i) {
        HyprMXLog.d("onPermissionGranted - " + i);
        if (i == 2) {
            l();
        }
        super.a(i);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    void b(int i) {
        HyprMXLog.d("onPermissionRejected - " + i);
        if (i == 2) {
            this.F = null;
            if (this.v != null) {
                HyprMXNetworkBridge.webviewLoadUrl(this.v, "javascript: if (typeof(window.hyprExternalStorageDenied) != 'undefined') { window.hyprExternalStorageDenied() };");
            }
        }
        super.b(i);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void a(int i, int i2, Intent intent) {
        Uri[] uriArr;
        if (Build.VERSION.SDK_INT >= 21) {
            if (i != 1 || this.F == null) {
                super.a(i, i2, intent);
                return;
            }
            if (i2 != -1) {
                uriArr = null;
            } else if (intent == null || safedk_Intent_getDataString_f7811ea32686c657fbd734c9fe48590d(intent) == null) {
                if (this.E != null) {
                    uriArr = new Uri[]{Uri.parse(this.E)};
                } else {
                    uriArr = null;
                }
            } else {
                String strSafedk_Intent_getDataString_f7811ea32686c657fbd734c9fe48590d = safedk_Intent_getDataString_f7811ea32686c657fbd734c9fe48590d(intent);
                if (strSafedk_Intent_getDataString_f7811ea32686c657fbd734c9fe48590d != null) {
                    uriArr = new Uri[]{Uri.parse(strSafedk_Intent_getDataString_f7811ea32686c657fbd734c9fe48590d)};
                } else {
                    uriArr = null;
                }
            }
            this.F.onReceiveValue(uriArr);
            this.F = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(ValueCallback<Uri[]> valueCallback) {
        try {
            if (!Utils.getPermissionsListedInAndroidManifest(this.a.getBaseContext()).contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                HyprMXLog.e("Unable to save picture. WRITE_EXTERNAL_STORAGE permission is not declared in AndroidManifest.xml");
            }
            if (this.F != null) {
                this.F.onReceiveValue(null);
            }
            this.F = valueCallback;
            if (Utils.canAddPhotoToGallery(this.a)) {
                l();
                return true;
            }
            ActivityCompat.requestPermissions(this.a, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 2);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            HyprMXLog.e(e);
            return false;
        }
    }
}
