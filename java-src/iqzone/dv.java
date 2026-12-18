package iqzone;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: JSWebViewRenderEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public class dv extends gp {
    private static final Logger a = null;
    private final Context b;
    private final gr c;
    private final ae d;
    private gz e;
    private boolean f;
    private final fj g;
    private WebView h;
    private final RelativeLayout i;
    private gd j;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dv;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dv;-><clinit>()V");
            safedk_dv_clinit_5683da6dbdf7c98477c49dbdff9defce();
            startTimeStats.stopMeasure("Liqzone/dv;-><clinit>()V");
        }
    }

    static void safedk_dv_clinit_5683da6dbdf7c98477c49dbdff9defce() {
        a = LoggerFactory.getLogger(dv.class);
    }

    public dv(Context context, fj iQzoneContext, Map<String, String> properties, gr listener, Executor bulkThreads, WebView webView) throws gv {
        super(properties);
        this.f = false;
        this.d = new ae(bulkThreads);
        this.g = iQzoneContext;
        this.c = listener;
        this.b = context;
        this.h = webView;
        this.e = new gz(properties);
        this.i = (RelativeLayout) new ez(context).a();
        this.i.setBackgroundColor(-16777216);
        if ("true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD"))) {
            ha.a(new dq(context), this.e.a());
        }
    }

    public gd b() {
        return this.j;
    }

    @Override // iqzone.gj
    public void a(final gd onComplete) {
        this.j = onComplete;
        for (Map.Entry<String, String> entry : d().entrySet()) {
            a.debug("render prop " + entry.getKey() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + entry.getValue());
        }
        final mw<RelativeLayout> relativeLayoutPushProvider = new mw<>();
        a.debug("DERPDERP BEFORE WEBVIEWCLIENT");
        if (!"true".equals(d().get("EMPTY_WEBVIEWCLIENT"))) {
            this.h.setWebViewClient(new WebViewClient() { // from class: iqzone.dv.1
                private boolean d;
                private boolean e;

                public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                    if (p1 == null) {
                        return;
                    }
                    BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                    IQzoneCameraBridge.activityStartActivity(p0, p1);
                }

                public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                }

                public static Intent safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(Intent p0, CharSequence p1) {
                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;");
                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : Intent.createChooser(p0, p1);
                }

                public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                }

                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.IQzone", view, url);
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dv$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    IQzoneNetworkBridge.webViewOnPageFinished(view, url);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.IQzone", "Liqzone/dv$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_dv$1_onPageFinished_006c0b7a829229a8fe485fb19dcdc1ed(view, url);
                    startTimeStats.stopMeasure("Liqzone/dv$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.IQzone", url, super.shouldInterceptRequest(view, url));
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, String url) {
                    try {
                        dv.a.debug("should override " + url);
                        String closeURL = dv.this.d().get("CLOSE_URL");
                        if (closeURL != null && url.equals(closeURL)) {
                            if ("true".equals(dv.this.d().get("VIDEO_CALLBACKS_SPECIAL"))) {
                                onComplete.a(false);
                            }
                            onComplete.a();
                            return true;
                        }
                        if ("true".equals(dv.this.d().get("SHOULD_OVERRIDE_CLICK_TRACK"))) {
                            dv.this.c.a();
                        }
                        if (!this.d && !dv.this.f) {
                            dv.this.f = true;
                            this.d = true;
                            if ("true".equals(dv.this.d().get("CLICK_FREELY"))) {
                                RelativeLayout.LayoutParams wrapParams = new RelativeLayout.LayoutParams(-1, -1);
                                wrapParams.addRule(13);
                                ((RelativeLayout) relativeLayoutPushProvider.b()).updateViewLayout(dv.this.h, wrapParams);
                            }
                        }
                        ha.a(new dq(dv.this.b), dv.this.e.b());
                        dv.a.debug("should overriding url: " + url);
                        Pattern frontPattern = Pattern.compile(".*?:\\/\\/");
                        Matcher matcher = frontPattern.matcher(url);
                        boolean isDeepLink = matcher.find() && !url.startsWith(Constants.HTTP);
                        dv.a.debug("isDeepLink " + isDeepLink);
                        if (url.contains("intent://")) {
                            String[] split = url.split(";");
                            for (String splitElem : split) {
                                if (splitElem.startsWith("package=")) {
                                    String packageName = splitElem.replace("package=", "");
                                    String marketURL = "market://details?id=" + packageName;
                                    try {
                                        dv.a.debug("marketURL url: " + marketURL);
                                        Intent googlePlay = new Intent("android.intent.action.VIEW", Uri.parse(marketURL));
                                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(googlePlay, 268435456);
                                        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
                                        params.addRule(13);
                                        RelativeLayout relativeLayout = (RelativeLayout) relativeLayoutPushProvider.b();
                                        ProgressBar progressBar = new ProgressBar(dv.this.b);
                                        if (progressBar != null) {
                                            relativeLayout.addView(progressBar, params);
                                        }
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dv.this.b, googlePlay);
                                        break;
                                    } catch (ActivityNotFoundException anfe) {
                                        dv.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) anfe);
                                        break;
                                    }
                                }
                            }
                            return true;
                        }
                        if (url.contains("play.google") || url.contains("market://") || isDeepLink) {
                            try {
                                dv.a.debug("overriding url: " + url);
                                Intent googlePlay2 = new Intent("android.intent.action.VIEW", Uri.parse(url));
                                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(googlePlay2, 268435456);
                                RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                                params2.addRule(13);
                                RelativeLayout relativeLayout2 = (RelativeLayout) relativeLayoutPushProvider.b();
                                ProgressBar progressBar2 = new ProgressBar(dv.this.b);
                                if (progressBar2 != null) {
                                    relativeLayout2.addView(progressBar2, params2);
                                }
                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dv.this.b, googlePlay2);
                            } catch (ActivityNotFoundException anfe2) {
                                dv.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) anfe2);
                            }
                            return true;
                        }
                        if (url.contains("mailto:")) {
                            String[] mailSplit = url.split(":");
                            Intent emailIntent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", mailSplit[1], null));
                            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(emailIntent, "android.intent.extra.SUBJECT", "");
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(emailIntent, 268435456);
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dv.this.b, safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(emailIntent, "Send email..."));
                            return false;
                        }
                        if ("true".equals(dv.this.d().get("CLICK_LAUNCHES")) && !this.e) {
                            this.e = true;
                            Intent googlePlay3 = new Intent("android.intent.action.VIEW", Uri.parse(url));
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(googlePlay3, 268435456);
                            RelativeLayout.LayoutParams params3 = new RelativeLayout.LayoutParams(-2, -2);
                            params3.addRule(13);
                            RelativeLayout relativeLayout3 = (RelativeLayout) relativeLayoutPushProvider.b();
                            ProgressBar progressBar3 = new ProgressBar(dv.this.b);
                            if (progressBar3 != null) {
                                relativeLayout3.addView(progressBar3, params3);
                            }
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dv.this.b, googlePlay3);
                            return false;
                        }
                        return super.shouldOverrideUrlLoading(view, url);
                        dv.a.error("ERROR", t);
                        return false;
                    } catch (Throwable t) {
                        dv.a.error("ERROR", t);
                        return false;
                    }
                }

                public void safedk_dv$1_onPageFinished_006c0b7a829229a8fe485fb19dcdc1ed(WebView p0, String p1) {
                    super.onPageFinished(p0, p1);
                }
            });
        }
        a.debug("DERPDERP AFTER SET WEBCHROMECLIENT");
        RelativeLayout.LayoutParams wrapParams = new RelativeLayout.LayoutParams(-1, -1);
        if (!"true".equals(d().get("NOT_CENTERED"))) {
            a.debug("DERPDERP CENTERED IN PARENT");
            wrapParams.addRule(13);
        }
        if (d().get("WEBVIEW_SIZE_MEASURED") != null) {
            a.debug("DERPDERP IN WEBVIEW SIZE MEASURED");
            int width = -2;
            String widthProp = d().get("AD_UNIT_SIZE_WIDTH");
            String heightProp = d().get("AD_UNIT_SIZE_HEIGHT");
            if (widthProp == null) {
                widthProp = d().get("AD_SPACE_WIDTH");
            }
            if (heightProp == null) {
                heightProp = d().get("AD_SPACE_HEIGHT");
            }
            a.info(" ad content width " + widthProp);
            a.info("ad content height " + heightProp);
            if (widthProp != null) {
                try {
                    width = nd.a(this.b.getResources(), Integer.parseInt(widthProp.trim()));
                } catch (NumberFormatException e) {
                    a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                }
            }
            if (heightProp != null) {
                try {
                    nd.a(this.b.getResources(), Integer.parseInt(heightProp.trim()));
                } catch (NumberFormatException e2) {
                    a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                }
            } else {
                wrapParams = new RelativeLayout.LayoutParams(width, -2);
            }
            a.debug("DERPDERP BEFORE WEBVIEW SIZE WRAP");
        }
        if (d().get("WEBVIEW_SIZE_WRAP_CONTENT") != null) {
            a.debug("wrapping content");
            wrapParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        a.debug("DERPDERP AFTER SIZING SHIT");
        final RelativeLayout relative = new RelativeLayout(this.b);
        WebView webView = this.h;
        if (webView != null) {
            relative.addView(webView, wrapParams);
        }
        relativeLayoutPushProvider.a(relative);
        a.debug("DERPDERP BEFORE ONCOMPLETE");
        this.d.a(new Runnable() { // from class: iqzone.dv.2
            @Override // java.lang.Runnable
            public void run() {
                dv.a.debug("DERPDERP ADVIEWSHOWN");
                String startAdEvent = dv.this.d().get("START_AD_EVENT");
                if (startAdEvent == null || startAdEvent.trim().isEmpty()) {
                    dv.a.debug("Start Ad Event is empty, must start on visibility.");
                } else {
                    dv.a.debug("start ad event: " + startAdEvent);
                    dw.a(startAdEvent, dv.this.h);
                }
                String onShownJS = dv.this.d().get("ON_SHOWN_JS");
                if (onShownJS != null) {
                    dw.a(onShownJS, dv.this.h);
                }
                if (!"true".equalsIgnoreCase(dv.this.d().get("IMPRESSIONS_ON_LOAD"))) {
                    ha.a(new dq(dv.this.b), dv.this.e.a());
                }
            }
        });
        onComplete.a(new ai(this.g, relativeLayoutPushProvider.b()), new go() { // from class: iqzone.dv.3
            @Override // iqzone.go
            public void a() {
            }

            @Override // iqzone.go
            public void b() {
                String onDismissedJS = dv.this.d().get("ON_DISMISSED_JS");
                if (onDismissedJS != null) {
                    dw.a(onDismissedJS, dv.this.h);
                }
                if (dv.this.h != null) {
                    IQzoneNetworkBridge.webviewLoadUrl(dv.this.h, "");
                }
                if (relative.getChildCount() > 0) {
                    relative.removeAllViews();
                }
            }
        });
    }

    @Override // iqzone.gj
    public void a() {
        this.d.a();
        hb.a(this.h, d());
    }
}
