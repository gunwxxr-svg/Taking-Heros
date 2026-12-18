package iqzone;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import java.io.ByteArrayInputStream;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: URLWebViewRenderEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public class dz extends gp {
    private static final Logger b = null;
    final a a;
    private final Context c;
    private final gr d;
    private final String e;
    private final fj f;
    private gz g;
    private boolean h;
    private final Executor i;
    private WebView j;
    private String k;
    private final RelativeLayout l;
    private final ae m;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dz;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dz;-><clinit>()V");
            safedk_dz_clinit_af8a59a035a78a94eb84cb0ea605cc01();
            startTimeStats.stopMeasure("Liqzone/dz;-><clinit>()V");
        }
    }

    static void safedk_dz_clinit_af8a59a035a78a94eb84cb0ea605cc01() {
        b = LoggerFactory.getLogger(dz.class);
    }

    public dz(Context context, fj iQzoneContext, Map<String, String> properties, gr listener, ExecutorService bulkThreads) throws gv {
        super(properties);
        this.h = false;
        this.a = new a();
        this.a.b();
        this.m = new ae(bulkThreads);
        this.f = iQzoneContext;
        this.i = bulkThreads;
        this.d = listener;
        this.c = context;
        this.g = new gz(properties);
        if ("true".equals(d().get("DONT_ESCAPE_RAW"))) {
            this.e = d().get("WEBVIEW_CONTENT");
        } else {
            this.e = d().get("WEBVIEW_CONTENT").replaceAll("\\\\", "");
        }
        this.l = (RelativeLayout) new ez(context).a();
        this.l.setBackgroundColor(-16777216);
        b.debug("webview content = " + this.e);
        if (this.e.trim().length() == 0) {
            throw new gv("Nothing to render");
        }
        if ("".equals("dev")) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.dz.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Build.VERSION.SDK_INT >= 19) {
                        WebView.setWebContentsDebuggingEnabled(true);
                    }
                }
            });
        }
        if ("true".equals(d().get("ENABLE_COOKIES_GLOBAL"))) {
            CookieManager cookieManager = CookieManager.getInstance();
            CookieManager.setAcceptFileSchemeCookies(true);
            cookieManager.setAcceptCookie(true);
            cookieManager.acceptCookie();
        }
        if ("true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD"))) {
            ha.a(new dq(context), this.g.a());
        }
    }

    @Override // iqzone.gj
    public void a(final gd onComplete) {
        String preFix;
        String postFix;
        String stripping;
        String htmlBase;
        String myPreFix;
        String myPostFix;
        int paramSize;
        final mw<RelativeLayout> relativeLayoutPushProvider = new mw<>();
        this.j = new WebView(this.c);
        this.m.a(new Runnable() { // from class: iqzone.dz.2
            @Override // java.lang.Runnable
            public void run() {
                dz.b.debug("shown runner running");
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.dz.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        dz.b.debug("shown runner running main");
                        dz.this.c();
                    }
                });
            }
        });
        if ("true".equals(d().get("ENABLE_COOKIES"))) {
            CookieManager.getInstance().acceptThirdPartyCookies(this.j);
        }
        if (!"true".equals(d().get("PRE_RENDER"))) {
            this.j.clearCache(true);
            this.j.getSettings().setCacheMode(-1);
        } else {
            this.j.getSettings().setCacheMode(1);
        }
        this.j.setFocusable(true);
        this.j.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
        this.j.setScrollContainer(false);
        if ("true".equals(d().get("MIXED_CONTENT"))) {
            this.j.getSettings().setMixedContentMode(0);
        }
        this.j.setOnTouchListener(new View.OnTouchListener() { // from class: iqzone.dz.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return event.getAction() == 2;
            }
        });
        WebSettings settings = this.j.getSettings();
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptEnabled(true);
        try {
            settings.setMediaPlaybackRequiresUserGesture(false);
        } catch (NoSuchMethodError e) {
        }
        if (Integer.valueOf(Build.VERSION.SDK).intValue() <= 7) {
            settings.setPluginState(WebSettings.PluginState.ON);
        }
        settings.setUseWideViewPort(false);
        if (d().get("WEBVIEW_SCROLL_ENABLE") != null) {
            this.j.setVerticalScrollBarEnabled(true);
            this.j.setHorizontalScrollBarEnabled(true);
        } else {
            this.j.setVerticalScrollBarEnabled(false);
            this.j.setHorizontalScrollBarEnabled(false);
        }
        this.j.setWebViewClient(new WebViewClient() { // from class: iqzone.dz.4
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
                com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dz$4;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                IQzoneNetworkBridge.webViewOnPageFinished(view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/dz$4;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_dz$4_onPageFinished_390ba7dff7e52d774ddd50d4038364aa(view, url);
                startTimeStats.stopMeasure("Liqzone/dz$4;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.IQzone", url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                try {
                    String ignoreRedirect = dz.this.d().get("IGNORE_REDIRECT");
                    if (ignoreRedirect != null && url.contains(ignoreRedirect)) {
                        return true;
                    }
                    String closeURL = dz.this.d().get("CLOSE_URL");
                    dz.b.debug("close URL " + closeURL);
                    dz.b.debug("URL " + url);
                    dz.b.debug("close URL equals " + url.equals(closeURL));
                    if (closeURL == null || !url.equals(closeURL)) {
                        dz.b.debug("should override4 " + url);
                        if (!this.d && !dz.this.h) {
                            dz.this.h = true;
                            this.d = true;
                            dz.this.d.a();
                            if (dz.this.d().get("DONT_FIRE_CLICK_TRACKERS") == null) {
                                ha.a(new dq(dz.this.c), dz.this.g.b());
                            }
                            if ("true".equals(dz.this.d().get("CLICK_FREELY"))) {
                                RelativeLayout.LayoutParams wrapParams = new RelativeLayout.LayoutParams(-1, -1);
                                wrapParams.addRule(13);
                                ((RelativeLayout) relativeLayoutPushProvider.b()).updateViewLayout(dz.this.j, wrapParams);
                            }
                        }
                        dz.b.debug("should overriding url: " + url);
                        Pattern frontPattern = Pattern.compile(".*?:\\/\\/");
                        Matcher matcher = frontPattern.matcher(url);
                        boolean isDeepLink = matcher.find() && !url.startsWith(Constants.HTTP);
                        dz.b.debug("isDeepLink " + isDeepLink);
                        if (url.contains("intent://")) {
                            String[] split = url.split(";");
                            for (String splitElem : split) {
                                if (splitElem.startsWith("package=")) {
                                    String packageName = splitElem.replace("package=", "");
                                    String marketURL = "market://details?id=" + packageName;
                                    try {
                                        dz.b.debug("marketURL url: " + marketURL);
                                        Intent googlePlay = new Intent("android.intent.action.VIEW", Uri.parse(marketURL));
                                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(googlePlay, 268435456);
                                        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
                                        params.addRule(13);
                                        RelativeLayout relativeLayout = (RelativeLayout) relativeLayoutPushProvider.b();
                                        ProgressBar progressBar = new ProgressBar(dz.this.c);
                                        if (progressBar != null) {
                                            relativeLayout.addView(progressBar, params);
                                        }
                                        if ("true".equals(dz.this.d().get("VIDEO_CALLBACKS_SPECIAL"))) {
                                            onComplete.a(false);
                                        }
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dz.this.c, googlePlay);
                                        break;
                                    } catch (ActivityNotFoundException anfe) {
                                        dz.b.error(HttpFunctions.ERROR_PREFIX, (Throwable) anfe);
                                        break;
                                    }
                                }
                            }
                            return true;
                        }
                        if (url.contains("play.google") || url.contains("market://") || isDeepLink) {
                            try {
                                dz.b.debug("overriding url: " + url);
                                if ("true".equals(dz.this.d().get("FIRE_CLICKS_FOR_PLAYSTORE"))) {
                                    ha.a(new dq(dz.this.c), dz.this.g.b());
                                }
                                Intent googlePlay2 = new Intent("android.intent.action.VIEW", Uri.parse(url));
                                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(googlePlay2, 268435456);
                                RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                                params2.addRule(13);
                                RelativeLayout relativeLayout2 = (RelativeLayout) relativeLayoutPushProvider.b();
                                ProgressBar progressBar2 = new ProgressBar(dz.this.c);
                                if (progressBar2 != null) {
                                    relativeLayout2.addView(progressBar2, params2);
                                }
                                if ("true".equals(dz.this.d().get("VIDEO_CALLBACKS_SPECIAL"))) {
                                    onComplete.a(false);
                                }
                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dz.this.c, googlePlay2);
                            } catch (ActivityNotFoundException anfe2) {
                                dz.b.error(HttpFunctions.ERROR_PREFIX, (Throwable) anfe2);
                            }
                            return true;
                        }
                        if (url.contains("mailto:")) {
                            String[] mailSplit = url.split(":");
                            Intent emailIntent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", mailSplit[1], null));
                            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(emailIntent, "android.intent.extra.SUBJECT", "");
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(emailIntent, 268435456);
                            if ("true".equals(dz.this.d().get("VIDEO_CALLBACKS_SPECIAL"))) {
                                onComplete.a(false);
                            }
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dz.this.c, safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(emailIntent, "Send email..."));
                            return false;
                        }
                        if ("true".equals(dz.this.d().get("CLICK_LAUNCHES"))) {
                            if (!this.e) {
                                this.e = true;
                                Intent googlePlay3 = new Intent("android.intent.action.VIEW", Uri.parse(url));
                                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(googlePlay3, 268435456);
                                RelativeLayout.LayoutParams params3 = new RelativeLayout.LayoutParams(-2, -2);
                                params3.addRule(13);
                                RelativeLayout relativeLayout3 = (RelativeLayout) relativeLayoutPushProvider.b();
                                ProgressBar progressBar3 = new ProgressBar(dz.this.c);
                                if (progressBar3 != null) {
                                    relativeLayout3.addView(progressBar3, params3);
                                }
                                if ("true".equals(dz.this.d().get("VIDEO_CALLBACKS_SPECIAL"))) {
                                    onComplete.a(false);
                                }
                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dz.this.c, googlePlay3);
                                return false;
                            }
                            return true;
                        }
                        return super.shouldOverrideUrlLoading(view, url);
                        dz.b.error("ERROR", t);
                        return false;
                    }
                    if ("true".equals(dz.this.d().get("VIDEO_CALLBACKS_SPECIAL"))) {
                        onComplete.a(false);
                    }
                    onComplete.a();
                    return true;
                } catch (Throwable t) {
                    dz.b.error("ERROR", t);
                    return false;
                }
            }

            public void safedk_dz$4_onPageFinished_390ba7dff7e52d774ddd50d4038364aa(WebView p0, String p1) {
                super.onPageFinished(p0, p1);
                try {
                    if ("true".equals(dz.this.d().get("VIDEO_CALLBACKS_SPECIAL"))) {
                        onComplete.b();
                    }
                    dz.b.debug("onpagefinished");
                    if ("true".equals(dz.this.d().get("CONSTRUCT_ON_SHOW")) && dz.this.j != null) {
                        dz.this.j.removeView(dz.this.l);
                    }
                    new Handler().postDelayed(new Runnable() { // from class: iqzone.dz.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String onPageFinishedJS = dz.this.d().get("ON_PAGE_FINISHED_JS");
                            if (onPageFinishedJS != null) {
                                dw.a(onPageFinishedJS, dz.this.j);
                            }
                        }
                    }, 10L);
                } catch (Throwable t) {
                    dz.b.error("ERROR", t);
                }
            }
        });
        this.j.setWebChromeClient(new WebChromeClient() { // from class: iqzone.dz.5
        });
        String prefixRaw = d().get("AD_UNIT_HTML_PREFIX");
        String postFixRaw = d().get("AD_UNIT_HTML_POSTFIX");
        String strippingRaw = d().get("AD_UNIT_HTML_POSTFIX");
        if (prefixRaw != null && postFixRaw != null) {
            postFix = postFixRaw.replaceAll("\\\\", "");
            preFix = prefixRaw.replaceAll("\\\\", "");
        } else {
            preFix = null;
            postFix = null;
        }
        if (strippingRaw != null) {
            stripping = strippingRaw;
        } else {
            stripping = null;
        }
        boolean hasBody = this.e.contains("<body>");
        if (preFix != null && postFix != null) {
            b.debug("htmlBase uses our prefix/postfix html");
            htmlBase = preFix + this.e + postFix;
            b.debug("added together " + htmlBase);
        } else if (this.e.contains("<html>") && stripping != null && stripping.equals("true")) {
            b.debug("htmlBase uses its own html");
            if (hasBody) {
                if (preFix == null) {
                    myPreFix = "<!DOCTYPE HTML><html><head><style type='text/css'>body{background: black}img{position:absolute; left:0; top:0; height: 100%; width: 100%;}div{max-width: 100%; max-height: 100%;}</style></head><body>";
                } else {
                    myPreFix = preFix;
                }
                if (postFix == null) {
                    myPostFix = "</body></html>";
                } else {
                    myPostFix = postFix;
                }
                int whereToSplit = this.e.indexOf("<body>") + 6;
                int whereToSplitSecond = this.e.indexOf("</body>", whereToSplit);
                String contentModified = this.e.substring(whereToSplit, whereToSplitSecond);
                htmlBase = myPreFix + contentModified + myPostFix;
            } else {
                b.debug("htmlbase untouched");
                htmlBase = this.e;
            }
        } else {
            b.debug("htmlBase uses our html");
            htmlBase = "<!DOCTYPE HTML><html><head><style type='text/css'>body{background: black}img{position:absolute; left:0; top:0; height: 100%; width: 100%;}div{max-width: 100%; max-height: 100%;}</style></head>" + (hasBody ? "" : "<body>") + this.e + (hasBody ? "" : "</body>") + "</html>";
        }
        if (d().containsKey("USE_HTMLBASE")) {
            b.debug("use htmlbase");
            this.k = this.e;
        } else if (d().containsKey("UNESCAPE_SPECIAL")) {
            String base = htmlBase.replaceAll("u003d", com.ironsource.sdk.constants.Constants.RequestParameters.EQUAL).replaceAll("u0026", com.ironsource.sdk.constants.Constants.RequestParameters.AMPERSAND);
            if (base.startsWith("CDATA[")) {
                base = base.substring("CDATA[".length(), base.length());
                if (base.endsWith("]]>")) {
                    base = base.substring(0, base.length() - "]]>".length());
                }
            }
            this.k = base;
        } else {
            this.k = htmlBase;
        }
        b.debug("finalBase is: " + this.k);
        kw<Void, Void> runWhenReady = new kw<Void, Void>() { // from class: iqzone.dz.6
            @Override // iqzone.kw
            public Void a(Void value) {
                String baseURL;
                String baseURL2;
                if (!"true".equals(dz.this.d().get("CONSTRUCT_ON_SHOW"))) {
                    dz.b.debug("CONSTRUCT_ON_SHOW IS FALSE");
                    String baseProperty = dz.this.d().get("BASE_URL");
                    if (baseProperty != null && !baseProperty.trim().equals("")) {
                        baseURL2 = baseProperty;
                    } else {
                        baseURL2 = null;
                    }
                    dz.b.debug("finalBase " + dz.this.k);
                    IQzoneNetworkBridge.webviewLoadDataWithBaseURL(dz.this.j, baseURL2, dz.this.k, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                } else if ("true".equals(dz.this.d().get("PRE_RENDER"))) {
                    dz.b.debug("pre rendering");
                    WebView renderWebView = new WebView(dz.this.c);
                    renderWebView.getSettings().setJavaScriptEnabled(true);
                    renderWebView.setWebViewClient(new WebViewClient() { // from class: iqzone.dz.6.1
                        @Override // android.webkit.WebViewClient
                        public void onLoadResource(WebView view, String url) {
                            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dz$6$1;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                            if (!DexBridge.isSDKEnabled("com.IQzone")) {
                                super.onLoadResource(view, url);
                                return;
                            }
                            CreativeInfoManager.onResourceLoaded("com.IQzone", view, url);
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.IQzone", "Liqzone/dz$6$1;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                            safedk_dz$6$1_onLoadResource_22958b88f8871e1eb57a81aa9a54701c(view, url);
                            startTimeStats.stopMeasure("Liqzone/dz$6$1;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                        }

                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView view, String url) {
                            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dz$6$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                            IQzoneNetworkBridge.webViewOnPageFinished(view, url);
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.IQzone", "Liqzone/dz$6$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                            safedk_dz$6$1_onPageFinished_4704d77dfcb2f992d56d52cc110aee6f(view, url);
                            startTimeStats.stopMeasure("Liqzone/dz$6$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                        }

                        @Override // android.webkit.WebViewClient
                        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dz$6$1;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                            if (!DexBridge.isSDKEnabled("com.IQzone")) {
                                return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.IQzone", "Liqzone/dz$6$1;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                            WebResourceResponse webResourceResponseSafedk_dz$6$1_shouldInterceptRequest_07cc67c435e121508fa9d1da5195299e = safedk_dz$6$1_shouldInterceptRequest_07cc67c435e121508fa9d1da5195299e(view, url);
                            startTimeStats.stopMeasure("Liqzone/dz$6$1;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                            return CreativeInfoManager.onWebViewResponse("com.IQzone", url, webResourceResponseSafedk_dz$6$1_shouldInterceptRequest_07cc67c435e121508fa9d1da5195299e);
                        }

                        public void safedk_dz$6$1_onPageFinished_4704d77dfcb2f992d56d52cc110aee6f(WebView p0, String p1) {
                            super.onPageFinished(p0, p1);
                            dz.b.debug("pre render done ");
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                            super.onReceivedError(view, errorCode, description, failingUrl);
                            dz.b.debug("error:" + failingUrl);
                        }

                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView view, String url) {
                            dz.b.debug("swallowing " + url);
                            return true;
                        }

                        public void safedk_dz$6$1_onLoadResource_22958b88f8871e1eb57a81aa9a54701c(WebView p0, String p1) {
                            super.onLoadResource(p0, p1);
                            dz.b.debug("resource " + p1);
                        }

                        public WebResourceResponse safedk_dz$6$1_shouldInterceptRequest_07cc67c435e121508fa9d1da5195299e(WebView p0, String p1) {
                            dz.b.debug("shouldInterceptRequest " + p1);
                            String rawBlacklist = dz.this.d().get("PRE_RENDER_BLACKLIST");
                            if (rawBlacklist != null && !rawBlacklist.equals("")) {
                                String[] blacklistSplit = rawBlacklist.split("!!!");
                                for (String blacklistItem : blacklistSplit) {
                                    Pattern pattern = Pattern.compile(blacklistItem);
                                    Matcher matcher = pattern.matcher(p1);
                                    if (matcher.find()) {
                                        dz.b.debug("overriding " + p1);
                                        ByteArrayInputStream input = new ByteArrayInputStream("{}".getBytes());
                                        return new WebResourceResponse("application/json", "UTF-8", input);
                                    }
                                }
                            }
                            return super.shouldInterceptRequest(p0, p1);
                        }
                    });
                    String baseProperty2 = dz.this.d().get("BASE_URL");
                    if (baseProperty2 != null && !baseProperty2.trim().equals("")) {
                        baseURL = baseProperty2;
                    } else {
                        baseURL = null;
                    }
                    dz.b.debug("finalBase " + dz.this.k);
                    IQzoneNetworkBridge.webviewLoadDataWithBaseURL(renderWebView, baseURL, dz.this.k, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                }
                return null;
            }
        };
        this.j.bringToFront();
        this.j.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        this.j.getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        this.j.setOnTouchListener(new View.OnTouchListener() { // from class: iqzone.dz.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case 0:
                    case 1:
                        if (!v.hasFocus()) {
                            v.requestFocus();
                        }
                        dz.this.d.a();
                        break;
                }
                return false;
            }
        });
        this.j.setBackgroundColor(-16777216);
        if (d().get("WEBVIEW_SIZE_MEASURED") != null) {
            int height = -2;
            int width = -2;
            String widthProp = d().get("AD_UNIT_SIZE_WIDTH");
            String heightProp = d().get("AD_UNIT_SIZE_HEIGHT");
            if (widthProp == null) {
                widthProp = d().get("AD_SPACE_WIDTH");
            }
            if (heightProp == null) {
                heightProp = d().get("AD_SPACE_HEIGHT");
            }
            b.info(" ad content width " + widthProp);
            b.info("ad content height " + heightProp);
            if (widthProp != null) {
                try {
                    width = nd.a(this.c.getResources(), Integer.parseInt(widthProp.trim()));
                } catch (NumberFormatException e2) {
                    b.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                }
            }
            if (heightProp != null) {
                try {
                    height = nd.a(this.c.getResources(), Integer.parseInt(heightProp.trim()));
                } catch (NumberFormatException e3) {
                    b.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
                }
            }
            if ("true".equals(d().get("DYNAMIC_FILL_SIZE"))) {
                b.debug("dynamic fill size");
                relativeLayoutPushProvider.a(new ds(this.c, width, height, this.j, runWhenReady));
            } else if ("true".equals(d().get("WEBVIEW_SIZE_MEASURED_SCALED")) && Build.VERSION.SDK_INT >= 11) {
                b.debug("webview size measured scaled");
                relativeLayoutPushProvider.a(new dt(this.c, width, height, this.j, runWhenReady));
            } else {
                RelativeLayout.LayoutParams wrapParams = new RelativeLayout.LayoutParams(width, height);
                if (!"true".equals(d().get("NOT_CENTERED"))) {
                    b.debug("centered in parent 1");
                    wrapParams.addRule(13);
                }
                RelativeLayout relative = new RelativeLayout(this.c);
                runWhenReady.a(null);
                relativeLayoutPushProvider.a(relative);
                WebView webView = this.j;
                if (webView != null) {
                    relative.addView(webView, wrapParams);
                }
            }
        } else {
            if (d().get("WEBVIEW_SIZE_WRAP_CONTENT") != null) {
                b.debug("wrapping content");
                paramSize = -2;
            } else {
                paramSize = -1;
            }
            RelativeLayout.LayoutParams wrapParams2 = new RelativeLayout.LayoutParams(paramSize, paramSize);
            if (!"true".equals(d().get("NOT_CENTERED"))) {
                b.debug("centered in parent 2");
                wrapParams2.addRule(13);
            }
            RelativeLayout relative2 = new RelativeLayout(this.c);
            relativeLayoutPushProvider.a(relative2);
            runWhenReady.a(null);
            WebView webView2 = this.j;
            if (webView2 != null) {
                relative2.addView(webView2, wrapParams2);
            }
        }
        if ("true".equals(d().get("MATCH_PARENT"))) {
            RelativeLayout.LayoutParams wrapParams3 = new RelativeLayout.LayoutParams(-1, -1);
            if (!"true".equals(d().get("NOT_CENTERED"))) {
                b.debug("centered in parent 3");
                wrapParams3.addRule(13);
            }
            relativeLayoutPushProvider.b().updateViewLayout(this.j, wrapParams3);
        }
        if ("true".equals(d().get("BACKGROUND_TRANSPARENT"))) {
            relativeLayoutPushProvider.b().setBackgroundColor(0);
        } else {
            relativeLayoutPushProvider.b().setBackgroundColor(-16777216);
        }
        onComplete.a(new ai(this.f, relativeLayoutPushProvider.b()), new go() { // from class: iqzone.dz.8
            @Override // iqzone.go
            public void a() {
                dz.a((View) relativeLayoutPushProvider.b());
                dz.a(dz.this.j);
            }

            @Override // iqzone.go
            public void b() {
                String onDismissedJS = dz.this.d().get("ON_DISMISSED_JS");
                if (onDismissedJS != null) {
                    dw.a(onDismissedJS, dz.this.j);
                }
                if (dz.this.j != null) {
                    IQzoneNetworkBridge.webviewLoadUrl(dz.this.j, "");
                }
            }
        });
    }

    public static void a(View holder) {
        ViewParent holderParent = holder.getParent();
        if (holderParent != null && (holderParent instanceof ViewGroup)) {
            RelativeLayout.LayoutParams holderParam = (RelativeLayout.LayoutParams) holder.getLayoutParams();
            holderParam.width = -1;
            holderParam.height = -1;
            ((ViewGroup) holderParent).updateViewLayout(holder, holderParam);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        String baseURL;
        b.debug("do shown shit");
        if ("true".equals(d().get("CONSTRUCT_ON_SHOW")) && this.j != null && this.k != null) {
            b.debug("CONSTRUCT_ON_SHOW HIT");
            WebView webView = this.j;
            RelativeLayout relativeLayout = this.l;
            if (relativeLayout != null) {
                webView.addView(relativeLayout);
            }
            String baseProperty = d().get("BASE_URL");
            if (baseProperty != null && !baseProperty.trim().equals("")) {
                baseURL = baseProperty;
            } else {
                baseURL = null;
            }
            b.debug("finalBase " + this.k);
            IQzoneNetworkBridge.webviewLoadDataWithBaseURL(this.j, baseURL, this.k, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
        }
        int onShownTimer = 200;
        if (d().get("ON_SHOWN_JS_TIMER") != null) {
            onShownTimer = Integer.parseInt(d().get("ON_SHOWN_JS_TIMER"));
        }
        new Handler().postDelayed(new Runnable() { // from class: iqzone.dz.9
            @Override // java.lang.Runnable
            public void run() {
                String onShownJS = dz.this.d().get("ON_SHOWN_JS");
                if (onShownJS != null) {
                    dw.a(onShownJS, dz.this.j);
                }
            }
        }, onShownTimer);
        if (d().get("DONT_FIRE_IMP_TRACKERS") == null && !"true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD"))) {
            ha.a(new dq(this.c), this.g.a());
        }
        hb.a(this.j, d());
    }

    @Override // iqzone.gj
    public void a() {
        b.debug("ad view shown");
        this.m.a();
    }
}
