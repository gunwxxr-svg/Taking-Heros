package com.smaato.soma.bannerutilities;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Patterns;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ActivityIntentHandler;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.views.CustomWebView;
import com.smaato.soma.measurements.FraudesType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RedirectingWebViewClient extends WebViewClient {
    private AbstractBannerPackage banner;
    private Context context;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.smaato");
        SmaatoSOMASDKCameraBridge.activityStartActivity(p0, p1);
    }

    public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
        return p0 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p0.getData();
    }

    public static String safedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getPackage()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getPackage();
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.smaato", view, url);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.smaato", url, super.shouldInterceptRequest(view, url));
    }

    public RedirectingWebViewClient(Context context, AbstractBannerPackage banner) {
        this.context = context;
        this.banner = banner;
    }

    public boolean redirectURL(String url) {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.RedirectingWebViewClient.1
        });
        if (url == null) {
            return false;
        }
        if (shouldRedirectURLToGooglePlay(url)) {
            String[] spl = url.split("details\\?");
            if (spl.length <= 1) {
                return false;
            }
            try {
                ActivityIntentHandler.openPlayStoreApp("market://details?" + spl[1], this.context);
            } catch (Exception e) {
                ActivityIntentHandler.openPlayStoreApp("https://play.google.com/store/apps/details?" + spl[1], this.context);
            }
            if (this.banner != null) {
                this.banner.notifyRedirect();
            }
            return true;
        }
        if (shouldRedirectURLToSystemApp(url)) {
            ActivityIntentHandler.openBrowserApp(url, this.context);
            return true;
        }
        if (url.startsWith("intent:")) {
            if (!handleIntentURL(url)) {
                return false;
            }
            if (this.banner != null) {
                this.banner.notifyRedirect();
            }
            return true;
        }
        if (isWebURL(url)) {
            return false;
        }
        try {
            if (BannerAnimator.getInstance().isGooglePlayBanner() || url.equalsIgnoreCase("about:blank")) {
                return true;
            }
            BannerAnimator.getInstance().setGooglePlayBanner(true);
            if (!ActivityIntentHandler.openBrowserApp(url, this.context)) {
                return false;
            }
            if (this.banner != null) {
                this.banner.notifyRedirect();
            }
            return true;
        } catch (Exception e2) {
            return false;
        }
    }

    private boolean shouldRedirectURLToGooglePlay(String url) {
        return (url.contains("play.google.com") || (url.contains("market://") && url.contains("details?"))) && !BannerAnimator.getInstance().isGooglePlayBanner();
    }

    private boolean shouldRedirectURLToSystemApp(String url) {
        return url.contains("tel:") || url.contains("mailto:") || url.contains("maps:") || url.contains("sms:");
    }

    private boolean isWebURL(String url) {
        return Patterns.WEB_URL.matcher(url).matches();
    }

    private boolean handleIntentURL(String url) {
        boolean z = false;
        try {
            Intent intent = safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent.parseUri(url, 1), 335544320);
            if (intent != null) {
                if (safedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4(intent) != null && this.context.getPackageManager().getLaunchIntentForPackage(safedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4(intent)) != null) {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
                    z = true;
                } else if (safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "browser_fallback_url") != null) {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(new Intent("android.intent.action.VIEW", Uri.parse(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "browser_fallback_url"))), 335544320));
                    z = true;
                } else if (safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(intent) != null) {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(new Intent("android.intent.action.VIEW", safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(intent)), 335544320));
                    z = true;
                }
            }
            return z;
        } catch (Exception e) {
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(new Intent("android.intent.action.VIEW", Uri.parse(url)), 335544320));
                return true;
            } catch (Exception e2) {
                return z;
            }
        }
    }

    private List<String> getURLTraces(WebView view) {
        if (view != null) {
            try {
                WebBackForwardList mWebBackForwardList = view.copyBackForwardList();
                if (mWebBackForwardList == null || mWebBackForwardList.getSize() <= 0) {
                    return null;
                }
                List<String> urltraces = new ArrayList<>();
                for (int i = 0; i < mWebBackForwardList.getSize(); i++) {
                    String originalUrl = mWebBackForwardList.getItemAtIndex(i).getOriginalUrl();
                    String finalUrl = mWebBackForwardList.getItemAtIndex(i).getUrl();
                    if (originalUrl != null) {
                        urltraces.add(originalUrl);
                    }
                    if (finalUrl != null && !finalUrl.equals(originalUrl)) {
                        urltraces.add(finalUrl);
                    }
                }
                return urltraces;
            } catch (Exception e) {
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        boolean redirectSucceeded = false;
        if (!(view instanceof CustomWebView) || ((CustomWebView) view).isUserClicked()) {
            redirectSucceeded = redirectURL(url);
            if (this.banner != null) {
                this.banner.setHasBeenRedirected(redirectSucceeded);
                if (this.banner.getWebChromeClient() != null && this.banner.getWebChromeClient().getDelegate() != null) {
                    this.banner.getWebChromeClient().getDelegate().onRedirection(redirectSucceeded);
                }
            }
        } else if (url != null && !url.equals("about:blank") && (shouldRedirectURLToGooglePlay(url) || shouldRedirectURLToSystemApp(url) || url.startsWith("intent:") || !isWebURL(url))) {
            ((CustomWebView) view).reportViolation(FraudesType.AUTO_REDIRECT, url, getURLTraces(view));
        }
        return redirectSucceeded || !isWebURL(url);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        super.onReceivedError(view, errorCode, description, failingUrl);
        SmaatoSOMASDKNetworkBridge.webviewLoadUrl(view, "about:blank");
    }
}
