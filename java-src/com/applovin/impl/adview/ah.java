package com.applovin.impl.adview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.ViewParent;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinSdkImpl;
import com.applovin.impl.sdk.ei;
import com.applovin.impl.sdk.gh;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinCameraBridge;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ah extends WebViewClient {
    private final AppLovinSdk a;
    private final AppLovinLogger b;
    private final AdViewControllerImpl c;

    public ah(AdViewControllerImpl adViewControllerImpl, AppLovinSdk appLovinSdk) {
        this.a = appLovinSdk;
        this.b = appLovinSdk.getLogger();
        this.c = adViewControllerImpl;
    }

    private void a(Uri uri, n nVar) {
        try {
            String queryParameter = uri.getQueryParameter("n");
            if (gh.isValidString(queryParameter)) {
                String queryParameter2 = uri.getQueryParameter("load_type");
                if ("external".equalsIgnoreCase(queryParameter2)) {
                    this.b.d("AdWebViewClient", "Loading new page externally: " + queryParameter);
                    gh.openUri(nVar.getContext(), Uri.parse(queryParameter), (AppLovinSdkImpl) this.a);
                    com.applovin.impl.sdk.bz.c(this.c.getAdViewEventListener(), this.c.getCurrentAd(), this.c.getParentView(), this.a);
                } else if (TapjoyConstants.LOG_LEVEL_INTERNAL.equalsIgnoreCase(queryParameter2)) {
                    this.b.d("AdWebViewClient", "Loading new page in WebView: " + queryParameter);
                    AppLovinNetworkBridge.webviewLoadUrl(nVar, queryParameter);
                    String queryParameter3 = uri.getQueryParameter("bg_color");
                    if (gh.isValidString(queryParameter3)) {
                        nVar.setBackgroundColor(Color.parseColor(queryParameter3));
                    }
                } else {
                    this.b.e("AdWebViewClient", "Could not find load type in original uri");
                }
            } else {
                this.b.e("AdWebViewClient", "Could not find url to load from query in original uri");
            }
        } catch (Throwable th) {
            this.b.e("AdWebViewClient", "Failed to load new page from query in original uri");
        }
    }

    private void a(com.applovin.impl.a.a aVar, n nVar) {
        com.applovin.impl.a.f fVarE = aVar.e();
        if (fVarE != null) {
            com.applovin.impl.a.n.a(fVarE.c(), (AppLovinSdkImpl) this.c.getSdk());
            a(nVar, fVarE.a());
        }
    }

    private void a(n nVar, Uri uri) {
        AppLovinAd appLovinAdA = nVar.a();
        String strB = nVar.b();
        AppLovinAdView parentView = this.c.getParentView();
        if (parentView == null || appLovinAdA == null) {
            this.b.e("AdWebViewClient", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + uri);
            return;
        }
        com.applovin.impl.sdk.f fVarC = nVar.c();
        if (fVarC != null) {
            fVarC.b();
        }
        this.c.a(appLovinAdA, strB, parentView, uri);
    }

    private void c(n nVar) {
        this.c.expandAd();
    }

    private void d(n nVar) {
        this.c.contractAd();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.g);
        AppLovinCameraBridge.activityStartActivity(p0, p1);
    }

    void a(n nVar) {
        ViewParent parent = nVar.getParent();
        if (parent instanceof AppLovinAdView) {
            ((AppLovinAdView) parent).loadNextAd();
        }
    }

    boolean a(WebView webView, String str, boolean z) {
        this.b.i("AdWebViewClient", "Processing click on ad URL \"" + str + "\"");
        if (str != null && (webView instanceof n)) {
            Uri uri = Uri.parse(str);
            n nVar = (n) webView;
            String scheme = uri.getScheme();
            String host = uri.getHost();
            String path = uri.getPath();
            AppLovinAd currentAd = this.c.getCurrentAd();
            if (AppLovinSdk.URI_SCHEME.equals(scheme) && AppLovinSdk.URI_HOST.equals(host)) {
                if (AppLovinAdService.URI_NEXT_AD.equals(path)) {
                    a(nVar);
                } else if (AppLovinAdService.URI_CLOSE_AD.equals(path)) {
                    b(nVar);
                } else if (AppLovinAdService.URI_EXPAND_AD.equals(path)) {
                    c(nVar);
                } else if (AppLovinAdService.URI_CONTRACT_AD.equals(path)) {
                    d(nVar);
                } else {
                    if (AppLovinAdServiceImpl.URI_NO_OP.equals(path)) {
                        return true;
                    }
                    if (AppLovinAdServiceImpl.URI_LOAD_URL.equals(path)) {
                        a(uri, nVar);
                    } else if (AppLovinAdServiceImpl.URI_TRACK_CLICK_IMMEDIATELY.equals(path)) {
                        if (currentAd instanceof com.applovin.impl.a.a) {
                            a((com.applovin.impl.a.a) currentAd, nVar);
                        } else {
                            a(nVar, Uri.parse(AppLovinAdServiceImpl.URI_TRACK_CLICK_IMMEDIATELY));
                        }
                    } else if (path == null || !path.startsWith("/launch/")) {
                        this.b.w("AdWebViewClient", "Unknown URL: " + str);
                        this.b.w("AdWebViewClient", "Path: " + path);
                    } else {
                        List<String> pathSegments = uri.getPathSegments();
                        if (pathSegments != null && pathSegments.size() > 1) {
                            String str2 = pathSegments.get(pathSegments.size() - 1);
                            try {
                                Context context = webView.getContext();
                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, context.getPackageManager().getLaunchIntentForPackage(str2));
                                a(nVar, (Uri) null);
                            } catch (Exception e) {
                                this.b.e("AdWebViewClient", "Threw Exception Trying to Launch App for Package: " + str2, e);
                            }
                        }
                    }
                }
            } else {
                if (!z) {
                    return false;
                }
                if (currentAd instanceof com.applovin.impl.sdk.ar) {
                    com.applovin.impl.sdk.ar arVar = (com.applovin.impl.sdk.ar) currentAd;
                    List<String> listAm = arVar.am();
                    List<String> listAn = arVar.an();
                    if ((!listAm.isEmpty() && !listAm.contains(scheme)) || (!listAn.isEmpty() && !listAn.contains(host))) {
                        this.b.e("AdWebViewClient", "URL is not whitelisted - bypassing click");
                    } else if ((currentAd instanceof com.applovin.impl.a.a) && ((com.applovin.impl.a.a) currentAd).i()) {
                        a((com.applovin.impl.a.a) currentAd, nVar);
                    } else {
                        a(nVar, uri);
                    }
                } else {
                    this.b.e("AdWebViewClient", "Bypassing click for ad of invalid type");
                }
            }
        }
        return true;
    }

    void b(n nVar) {
        this.c.a();
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.g, view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ah;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        AppLovinNetworkBridge.webViewOnPageFinished(webView, str);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ah;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_ah_onPageFinished_1fb82e1442f1daa5a99f1b97a5df266b(webView, str);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ah;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    public void safedk_ah_onPageFinished_1fb82e1442f1daa5a99f1b97a5df266b(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        this.c.onAdHtmlLoaded(p0);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.g, url, super.shouldInterceptRequest(view, url));
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(24)
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        boolean zHasGesture = new ei(this.a).aj() ? webResourceRequest.hasGesture() : true;
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            return a(webView, url.toString(), zHasGesture);
        }
        this.b.e("AdWebViewClient", "No url found for request");
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return a(webView, str, true);
    }
}
