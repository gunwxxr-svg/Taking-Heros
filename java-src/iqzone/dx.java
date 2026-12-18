package iqzone;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.sdk.constants.Constants;
import com.p002iqzone.imd.MraidInterface;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.UserDataEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: MraidRenderEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public class dx extends gp {
    private static final Logger a = null;
    private final Context b;
    private final gr c;
    private final fj d;
    private fc e;
    private WebView f;
    private String g;
    private gz h;
    private ExecutorService i;
    private RelativeLayout j;
    private gd k;
    private final RelativeLayout l;
    private final ae m;
    private final hc n;
    private b o;
    private go p;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dx;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dx;-><clinit>()V");
            safedk_dx_clinit_24b60201b44e211083c26a7cb4e08bef();
            startTimeStats.stopMeasure("Liqzone/dx;-><clinit>()V");
        }
    }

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

    static void safedk_dx_clinit_24b60201b44e211083c26a7cb4e08bef() {
        a = LoggerFactory.getLogger(dx.class);
    }

    public dx(Context context, fj iQzoneContext, Map<String, String> properties, gr listener, ExecutorService bulkThreadService) {
        super(properties);
        this.m = new ae(bulkThreadService);
        this.d = iQzoneContext;
        this.i = bulkThreadService;
        if ("".equals("dev")) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.dx.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Build.VERSION.SDK_INT >= 19) {
                        WebView.setWebContentsDebuggingEnabled(true);
                    }
                }
            });
        }
        this.c = listener;
        this.b = context;
        this.h = new gz(properties);
        this.l = (RelativeLayout) new ez(context).a();
        this.l.setBackgroundColor(-16777216);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.n = new hc(context, displayMetrics.density);
        if ("true".equals(d().get("ENABLE_COOKIES_GLOBAL"))) {
            CookieManager cookieManager = CookieManager.getInstance();
            CookieManager.setAcceptFileSchemeCookies(true);
            cookieManager.setAcceptCookie(true);
            cookieManager.acceptCookie();
        }
        if ("true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD"))) {
            ha.a(new dq(context), this.h.a());
        }
    }

    @Override // iqzone.gj
    public void a(final gd onComplete) throws gv {
        String content;
        String preFix;
        String postFix;
        String stripping;
        String myPreFix;
        String myPostFix;
        String finalBase;
        this.k = onComplete;
        this.m.a(new Runnable() { // from class: iqzone.dx.4
            @Override // java.lang.Runnable
            public void run() {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.dx.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        dx.this.e();
                    }
                });
            }
        });
        a.debug("creating mraid ad");
        this.j = new RelativeLayout(this.b);
        this.j.setBackgroundColor(-16777216);
        this.e = new AnonymousClass5(this, this.b, this.i);
        if ("true".equals(d().get("ENABLE_COOKIES"))) {
            CookieManager.getInstance().acceptThirdPartyCookies(this.e);
        }
        this.p = f();
        this.e.clearCache(true);
        this.e.setFocusable(true);
        this.e.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
        this.e.getSettings().setCacheMode(-1);
        this.e.setScrollContainer(true);
        if ("true".equals(d().get("MIXED_CONTENT"))) {
            this.e.getSettings().setMixedContentMode(0);
        }
        this.e.setLayerType(2, null);
        WebSettings settings = this.e.getSettings();
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptEnabled(true);
        try {
            settings.setMediaPlaybackRequiresUserGesture(false);
        } catch (NoSuchMethodError e) {
            a.info("NO SUCH METHOD SWALLOW", (Throwable) e);
        }
        if (Integer.valueOf(Build.VERSION.SDK).intValue() <= 7) {
            settings.setPluginState(WebSettings.PluginState.ON);
        }
        settings.setUseWideViewPort(false);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setHorizontalScrollBarEnabled(false);
        this.e.setWebViewClient(new WebViewClient() { // from class: iqzone.dx.6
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
                com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dx$6;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                IQzoneNetworkBridge.webViewOnPageFinished(view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/dx$6;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_dx$6_onPageFinished_43e234a175a1992bc5eea0f3e05d5101(view, url);
                startTimeStats.stopMeasure("Liqzone/dx$6;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.IQzone", url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                URI redirect;
                try {
                    dx.a.debug("should override2 " + url);
                    if (url == null) {
                        return false;
                    }
                    String closeURL = dx.this.d().get("CLOSE_URL");
                    dx.a.debug("close URL " + closeURL);
                    dx.a.debug("URL " + url);
                    dx.a.debug("close URL equals " + url.equals(closeURL));
                    if (closeURL != null && url.equals(closeURL)) {
                        if ("true".equals(dx.this.d().get("VIDEO_CALLBACKS_SPECIAL"))) {
                            onComplete.a(false);
                        }
                        onComplete.a();
                        return true;
                    }
                    if (dx.this.d().get("DONT_FIRE_CLICK_TRACKERS_MRAID") == null) {
                        ha.a(new dq(dx.this.b), dx.this.h.b());
                    }
                    try {
                        redirect = new URI(url);
                    } catch (URISyntaxException e2) {
                        dx.a.error("URIException:", (Throwable) e2);
                        redirect = null;
                    }
                    if (redirect != null) {
                        String protocol = redirect.getScheme();
                        String host = redirect.getHost();
                        redirect.getPath();
                        if ("mraid".equals(protocol)) {
                            Map<String, String> params = new HashMap<>();
                            try {
                                Map<String, String> paramsSplit = dx.a(redirect, dx.this.c);
                                if (paramsSplit != null) {
                                    params.putAll(paramsSplit);
                                }
                            } catch (UnsupportedEncodingException e3) {
                                dx.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
                            }
                            dx.this.a(host, dx.this.b, params);
                            return true;
                        }
                        dx.a.error(HttpFunctions.ERROR_PREFIX, t);
                        return false;
                    }
                    if (url.contains("play.google") || url.contains("market://")) {
                        try {
                            dx.a.debug("overriding url: " + url);
                            Intent googlePlay = new Intent("android.intent.action.VIEW", Uri.parse(url));
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(googlePlay, 268435456);
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dx.this.b, googlePlay);
                        } catch (ActivityNotFoundException anfe) {
                            dx.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) anfe);
                        }
                        return true;
                    }
                    if (url.contains("mailto:")) {
                        String[] mailSplit = url.split(":");
                        Intent emailIntent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", mailSplit[1], null));
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(emailIntent, "android.intent.extra.SUBJECT", "");
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(emailIntent, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dx.this.b, safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(emailIntent, "Send email..."));
                        return true;
                    }
                    return super.shouldOverrideUrlLoading(view, url);
                } catch (Throwable t) {
                    dx.a.error(HttpFunctions.ERROR_PREFIX, t);
                    return false;
                }
            }

            public void safedk_dx$6_onPageFinished_43e234a175a1992bc5eea0f3e05d5101(WebView p0, String p1) {
                super.onPageFinished(p0, p1);
                try {
                    dx.this.e.removeView(dx.this.l);
                    if ("true".equals(dx.this.d().get("CREATE_ON_LOADED"))) {
                        onComplete.a(new ai(dx.this.d, dx.this.j), dx.this.p);
                    }
                    if (dx.this.d().containsKey("JAVASCRIPT_INJECTION_ON_PAGE_FINISHED")) {
                        dw.a("(function () {var videos = document.getElementsByTagName('video');if (videos.length > 0) {window.MraidInterface.loadVideo(videos[0].src, click_url);videos[0].pause();} else {window.MraidInterface.noVideoFound();} var loadings = document.getElementsByClassName('LM_spinner');if (loadings.length > 0) {loadings[0].style.display = 'none';}})()", dx.this.e);
                    }
                    if (dx.this.d().containsKey("JAVASCRIPT_INJECTION_ON_PAGE_FINISHED_VALUE")) {
                        dw.a(dx.this.d().get("JAVASCRIPT_INJECTION_ON_PAGE_FINISHED_VALUE"), dx.this.e);
                    }
                } catch (Throwable t) {
                    dx.a.error(HttpFunctions.ERROR_PREFIX, t);
                }
            }
        });
        this.e.setWebChromeClient(new WebChromeClient() { // from class: iqzone.dx.7
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                try {
                    dx.a.debug("console message " + consoleMessage.message() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + consoleMessage.lineNumber());
                    if (consoleMessage.message().contains("MraidInterface") && consoleMessage.message().contains("not a function")) {
                        Log.e("POSTITIAL", "Error with finding the MraidInterface - check if proguard is configured properly");
                    }
                } catch (Throwable t) {
                    dx.a.error(HttpFunctions.ERROR_PREFIX, t);
                }
                return super.onConsoleMessage(consoleMessage);
            }
        });
        String initialContent = d().get("WEBVIEW_CONTENT");
        if (initialContent != null) {
            if ("true".equals(d().get("DONT_ESCAPE_RAW"))) {
                content = d().get("WEBVIEW_CONTENT");
            } else {
                content = d().get("WEBVIEW_CONTENT").replaceAll("\\\\", "");
            }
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
            boolean hasBody = content.contains("<body>");
            if (preFix != null && postFix != null) {
                a.debug("htmlBase uses our prefix/postfix html");
                this.g = preFix + content + postFix;
            } else if (content.contains("<html>") && stripping != null && stripping.equals("true")) {
                a.debug("htmlBase uses its own html");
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
                    int whereToSplit = content.indexOf("<body>") + 6;
                    int whereToSplitSecond = content.indexOf("</body>", whereToSplit);
                    String contentModified = content.substring(whereToSplit, whereToSplitSecond);
                    this.g = myPreFix + contentModified + myPostFix;
                } else {
                    a.debug("htmlbase untouched");
                    this.g = content;
                }
            } else {
                a.debug("htmlBase uses our html");
                this.g = "<!DOCTYPE HTML><html><head><style type='text/css'>body{background: black}img{position:absolute; left:0; top:0; height: 100%; width: 100%;}div{max-width: 100%; max-height: 100%;}</style></head>" + (hasBody ? "" : "<body>") + content + (hasBody ? "" : "</body>") + "</html>";
            }
            a.debug("before htmlbase");
            if ("true".equals(d().get("USE_HTMLBASE"))) {
                a.debug("use htmlbase");
                finalBase = content;
            } else if ("true".equals(d().get("UNESCAPE_SPECIAL"))) {
                String base = this.g.replaceAll("u003d", Constants.RequestParameters.EQUAL).replaceAll("u0026", Constants.RequestParameters.AMPERSAND);
                if (base.startsWith("CDATA[")) {
                    base = base.substring("CDATA[".length(), base.length());
                    if (base.endsWith("]]>")) {
                        base = base.substring(0, base.length() - "]]>".length());
                    }
                }
                finalBase = base;
            } else {
                finalBase = this.g;
            }
            a.debug("after htmlbase");
            this.g = finalBase;
            a.debug("htmlbase:" + this.g);
            this.e.bringToFront();
            this.e.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
            this.e.setOnTouchListener(new View.OnTouchListener() { // from class: iqzone.dx.8
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    try {
                        switch (event.getAction()) {
                            case 0:
                            case 1:
                                if (!v.hasFocus()) {
                                    v.requestFocus();
                                    return false;
                                }
                                return false;
                            default:
                                return false;
                        }
                    } catch (Throwable t) {
                        dx.a.error(HttpFunctions.ERROR_PREFIX, t);
                        return false;
                    }
                    dx.a.error(HttpFunctions.ERROR_PREFIX, t);
                    return false;
                }
            });
            this.e.setBackgroundColor(-16777216);
            if (!"true".equals(d().get("CONSTRUCT_ON_SHOW"))) {
                c();
                if (!d().containsKey("JAVASCRIPT_INJECTION_ON_PAGE_FINISHED") && !"true".equals(d().get("CREATE_ON_LOADED"))) {
                    onComplete.a(new ai(this.d, this.j), this.p);
                    return;
                }
                return;
            }
            onComplete.a(new ai(this.d, this.j), this.p);
            return;
        }
        throw new gv("HighlanderException<2>: mraid CONTENT_PROPERTY null");
    }

    /* JADX INFO: renamed from: iqzone.dx$5, reason: invalid class name */
    /* JADX INFO: compiled from: MraidRenderEngine.java */
    class AnonymousClass5 extends fc {
        final /* synthetic */ dx a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass5(dx this$0, Context context, Executor bulkThreads) {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dx$5;-><init>(Liqzone/dx;Landroid/content/Context;Ljava/util/concurrent/Executor;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, context, bulkThreads, startTimeStats);
            startTimeStats.stopMeasure("Liqzone/dx$5;-><init>(Liqzone/dx;Landroid/content/Context;Ljava/util/concurrent/Executor;)V");
        }

        @Override // iqzone.fc, android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent me) {
            DexBridge.isSDKEnabled("com.IQzone");
            DetectTouchUtils.webViewOnTouch(this, me);
            return super.dispatchTouchEvent(me);
        }

        @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dx$5;->onAttachedToWindow()V");
            if (!DexBridge.isSDKEnabled("com.IQzone")) {
                super.onAttachedToWindow();
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dx$5;->onAttachedToWindow()V");
            safedk_dx$5_onAttachedToWindow_dc23520ba8710c0a9bddb01a8658e74b();
            startTimeStats.stopMeasure("Liqzone/dx$5;->onAttachedToWindow()V");
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dx$5;->onDetachedFromWindow()V");
            if (!DexBridge.isSDKEnabled("com.IQzone")) {
                super.onDetachedFromWindow();
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dx$5;->onDetachedFromWindow()V");
            safedk_dx$5_onDetachedFromWindow_626208a8eb6dc10adbe9423e8d22a2db();
            startTimeStats.stopMeasure("Liqzone/dx$5;->onDetachedFromWindow()V");
        }

        @Override // iqzone.fc, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private AnonymousClass5(dx p1, Context p2, Executor p3, StartTimeStats p4) {
            super(p2, p3);
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dx$5;-><init>(Liqzone/dx;Landroid/content/Context;Ljava/util/concurrent/Executor;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/dx$5;-><init>(Liqzone/dx;Landroid/content/Context;Ljava/util/concurrent/Executor;)V")) {
                this.a = p1;
                super(p2, p3);
            } else {
                this.a = p1;
            }
        }

        protected void safedk_dx$5_onDetachedFromWindow_626208a8eb6dc10adbe9423e8d22a2db() {
            super.onDetachedFromWindow();
            dx.a.debug("detached, pausing webview");
            try {
                Method method = this.a.e.getClass().getMethod("onPause", (Class[]) null);
                method.invoke(this.a.e, (Object[]) null);
            } catch (IllegalAccessException e) {
                dx.a.error("Error in onPause mraid webview<3>: " + e.getMessage());
            } catch (IllegalArgumentException e2) {
                dx.a.error("Error in onPause mraid webview<4>: " + e2.getMessage());
            } catch (NoSuchMethodException e3) {
                dx.a.error("Error in onPause mraid webview<2>: " + e3.getMessage());
            } catch (InvocationTargetException e4) {
                dx.a.error("Error in onPause mraid webview<1>: " + e4.getMessage());
            } catch (Throwable e5) {
                dx.a.error("Error in onPause mraid webview<4>: " + e5.getMessage());
            }
        }

        protected void safedk_dx$5_onAttachedToWindow_dc23520ba8710c0a9bddb01a8658e74b() {
            super.onAttachedToWindow();
            dx.a.debug("attached, resuming webview");
            try {
                Method method = this.a.e.getClass().getMethod("onResume", (Class[]) null);
                method.invoke(this.a.e, (Object[]) null);
            } catch (IllegalAccessException e) {
                dx.a.error("Error in onResume mraid webview<3>: " + e.getMessage());
            } catch (IllegalArgumentException e2) {
                dx.a.error("Error in onResume mraid webview<4>: " + e2.getMessage());
            } catch (NoSuchMethodException e3) {
                dx.a.error("Error in onResume mraid webview<2>: " + e3.getMessage());
            } catch (InvocationTargetException e4) {
                dx.a.error("Error in onResume mraid webview<1>: " + e4.getMessage());
            } catch (Throwable e5) {
                dx.a.error("Error in onPause mraid webview<4>: " + e5.getMessage());
            }
        }
    }

    private void c() {
        String baseURL;
        kw<Void, fb> vidDoneCallback = new kw<Void, fb>() { // from class: iqzone.dx.9
            @Override // iqzone.kw
            public Void a(fb value) {
                if (dx.this.d().containsKey("JAVASCRIPT_INJECTION_ON_VIDEO_DONE")) {
                    dx.a.debug("calling vid done");
                    dw.a("L.first(\".LM_replay\").parentNode.removeChild(L.first(\".LM_replay\"));", dx.this.e);
                    dw.a("L.first(\".LM_close\").parentNode.removeChild(L.first(\".LM_close\"));", dx.this.e);
                }
                if (dx.this.d().containsKey("JAVASCRIPT_INJECTION_ON_VIDEO_DONE_VALUE")) {
                    dw.a(dx.this.d().get("JAVASCRIPT_INJECTION_ON_VIDEO_DONE_VALUE"), dx.this.e);
                    return null;
                }
                return null;
            }
        };
        String baseProperty = d().get("BASE_URL");
        if (baseProperty != null && !baseProperty.trim().equals("")) {
            baseURL = baseProperty;
        } else {
            baseURL = null;
        }
        IQzoneNetworkBridge.webviewLoadDataWithBaseURL(this.e, baseURL, this.g, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
        a.debug("htmlbase = ");
        a.debug(this.g);
        dw.a(gw.a, this.e);
        if (d().containsKey("JAVASCRIPT_INJECTION_BEFORE_INTERFACE_ADDED")) {
            dw.a(d().get("JAVASCRIPT_INJECTION_BEFORE_INTERFACE_ADDED"), this.e);
        }
        this.e.addJavascriptInterface(new MraidInterface(this.b, this.d, this.k, d(), this.c, vidDoneCallback, this.j, this.i), "MraidInterface");
        RelativeLayout.LayoutParams wrapParams = new RelativeLayout.LayoutParams(-1, -1);
        wrapParams.addRule(13);
        RelativeLayout relativeLayout = this.j;
        fc fcVar = this.e;
        if (fcVar != null) {
            relativeLayout.addView(fcVar, wrapParams);
        }
    }

    public static Map<String, String> a(URI uri, gr listener) throws UnsupportedEncodingException {
        Map<String, String> query_pairs = new LinkedHashMap<>();
        String query = uri.getQuery();
        a.debug("query " + query + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + uri.toString());
        if (uri.toString().equals("mraid://close")) {
            listener.b();
        } else if (query != null) {
            String[] pairs = query.split(Constants.RequestParameters.AMPERSAND);
            for (String pair : pairs) {
                int idx = pair.indexOf(Constants.RequestParameters.EQUAL);
                query_pairs.put(URLDecoder.decode(pair.substring(0, idx), "UTF-8"), URLDecoder.decode(pair.substring(idx + 1), "UTF-8"));
            }
        }
        return query_pairs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Context context, Map<String, String> params) throws gv {
        if (str != null) {
            String strLowerCase = str.toLowerCase(Locale.US);
            a.debug("mraid command: " + str);
            if (strLowerCase.contains("close") && !strLowerCase.contains("usecustom")) {
                this.c.b();
                return;
            }
            if (strLowerCase.contains("vibrate")) {
                try {
                    Vibrator v = (Vibrator) context.getSystemService("vibrator");
                    if (v != null) {
                        v.vibrate(500L);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    a.error("Missing permission for vibrate");
                    return;
                }
            }
            if (strLowerCase.contains("fail")) {
                throw new gv("HighlanderException<1>: mraid failed to load");
            }
            if (strLowerCase.contains(com.my.target.ab.br)) {
                int width = b(c(params.get("width")), 0, DefaultOggSeeker.MATCH_BYTE_RANGE);
                int height = b(c(params.get("height")), 0, DefaultOggSeeker.MATCH_BYTE_RANGE);
                int offsetX = b(c(params.get("offsetX")), -100000, DefaultOggSeeker.MATCH_BYTE_RANGE);
                int offsetY = b(c(params.get("offsetY")), -100000, DefaultOggSeeker.MATCH_BYTE_RANGE);
                a closePosition = a(params.get("customClosePosition"), a.c);
                boolean allowOffscreen = a(params.get("allowOffscreen"), true);
                a(width, height, offsetX, offsetY, closePosition, allowOffscreen);
                return;
            }
            if (strLowerCase.contains("expand")) {
                if (params.containsKey("url")) {
                    Uri uri = Uri.parse(params.get("url"));
                    a.debug("(unhandled)expand WITH uri = " + uri);
                    return;
                } else {
                    a.debug("expand just hit");
                    this.k.c();
                    a(b.d);
                    return;
                }
            }
            if (strLowerCase.contains("playvideo") && params.containsKey(UserDataEvent.a)) {
                a.debug("the playvideo url =" + params.get(UserDataEvent.a));
                a(params.get(UserDataEvent.a));
            } else if (strLowerCase.contains("open") && params.containsKey("url")) {
                a.debug("clicked mraid, opening url");
                this.c.a();
                if (d().get("FIRE_CLICK_TRACKERS_MRAID_ON_OPEN") != null) {
                    ha.a(new dq(context), this.h.b());
                }
                Intent clickURLIntent = new Intent("android.intent.action.VIEW", Uri.parse(params.get("url")));
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickURLIntent, 268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, clickURLIntent);
            }
        }
    }

    void a(int widthDips, int heightDips, int offsetXDips, int offsetYDips, a closePosition, boolean allowOffscreen) {
        if (this.e == null || this.o == b.a || this.o == b.e || this.o == b.d) {
            a.error("Unable to resize WebView");
            return;
        }
        hc hcVar = this.n;
        int width = hc.b(widthDips, this.b);
        hc hcVar2 = this.n;
        int height = hc.b(heightDips, this.b);
        hc hcVar3 = this.n;
        int offsetX = hc.b(offsetXDips, this.b);
        hc hcVar4 = this.n;
        int offsetY = hc.b(offsetYDips, this.b);
        int left = this.n.b().left + offsetX;
        int top = this.n.b().top + offsetY;
        Rect resizeRect = new Rect(left, top, left + width, top + height);
        if (!allowOffscreen) {
            Rect bounds = this.n.a();
            if (resizeRect.width() > bounds.width() || resizeRect.height() > bounds.height()) {
                a.error("resizeProperties specified a size that can't fit in the max size");
                return;
            } else {
                int newLeft = a(bounds.left, resizeRect.left, bounds.right - resizeRect.width());
                int newTop = a(bounds.top, resizeRect.top, bounds.bottom - resizeRect.height());
                resizeRect.offsetTo(newLeft, newTop);
            }
        }
        Rect closeRect = new Rect();
        if (!this.n.a().contains(closeRect)) {
            a.error("resizeProperties specified a size that can't fit in the max size 2");
            return;
        }
        if (!resizeRect.contains(closeRect)) {
            a.error("resizeProperties specified a size that can't fit in the max size 3");
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(resizeRect.width(), resizeRect.height());
        layoutParams.leftMargin = resizeRect.left - this.n.a().left;
        layoutParams.topMargin = resizeRect.top - this.n.a().top;
        if (this.o == b.b || this.o == b.c) {
            this.j.updateViewLayout(this.e, layoutParams);
        }
        a(b.c);
    }

    void a(b state) {
        this.o = state;
        dw.a("mraidbridge.setState(" + JSONObject.quote(state.a()) + ")", this.e);
    }

    int a(int min, int target, int max) {
        return Math.max(min, Math.min(target, max));
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MraidRenderEngine.java */
    public static final class b {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b e = null;
        private static final /* synthetic */ b[] f = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dx$b;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dx$b;-><clinit>()V");
            safedk_dx$b_clinit_a7feafbf9b35e15acbb553bc7d939c2b();
            startTimeStats.stopMeasure("Liqzone/dx$b;-><clinit>()V");
        }

        private b(String str, int i) {
            super(str, i);
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) f.clone();
        }

        static void safedk_dx$b_clinit_a7feafbf9b35e15acbb553bc7d939c2b() {
            a = new b("LOADING", 0);
            b = new b(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 1);
            c = new b("RESIZED", 2);
            d = new b("EXPANDED", 3);
            e = new b("HIDDEN", 4);
            f = new b[]{a, b, c, d, e};
        }

        public String a() {
            return toString().toLowerCase(Locale.US);
        }
    }

    private boolean a(String text, boolean defaultValue) {
        if (text == null) {
            return defaultValue;
        }
        boolean defaultValue2 = b(text);
        return defaultValue2;
    }

    private boolean b(String text) {
        if ("true".equals(text)) {
            return true;
        }
        if ("false".equals(text)) {
            return false;
        }
        a.error("Invalid boolean parameter: " + text);
        return true;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MraidRenderEngine.java */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        public static final a g = null;
        private static final /* synthetic */ a[] i = null;
        private final int h;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dx$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dx$a;-><clinit>()V");
            safedk_dx$a_clinit_1445ff9a5ab80269fd09dd8b6741ccb2();
            startTimeStats.stopMeasure("Liqzone/dx$a;-><clinit>()V");
        }

        public static a valueOf(String name) {
            return (a) Enum.valueOf(a.class, name);
        }

        public static a[] values() {
            return (a[]) i.clone();
        }

        static void safedk_dx$a_clinit_1445ff9a5ab80269fd09dd8b6741ccb2() {
            a = new a("TOP_LEFT", 0, 51);
            b = new a("TOP_CENTER", 1, 49);
            c = new a("TOP_RIGHT", 2, 53);
            d = new a("CENTER", 3, 17);
            e = new a("BOTTOM_LEFT", 4, 83);
            f = new a("BOTTOM_CENTER", 5, 81);
            g = new a("BOTTOM_RIGHT", 6, 85);
            i = new a[]{a, b, c, d, e, f, g};
        }

        private a(String str, int i2, int mGravity) {
            super(str, i2);
            this.h = mGravity;
        }
    }

    private a a(String text, a defaultValue) {
        if (!TextUtils.isEmpty(text)) {
            if (text.equals(Constants.ForceClosePosition.TOP_LEFT)) {
                a defaultValue2 = a.a;
                return defaultValue2;
            }
            if (text.equals(Constants.ForceClosePosition.TOP_RIGHT)) {
                a defaultValue3 = a.c;
                return defaultValue3;
            }
            if (text.equals(TtmlNode.CENTER)) {
                a defaultValue4 = a.d;
                return defaultValue4;
            }
            if (text.equals(Constants.ForceClosePosition.BOTTOM_LEFT)) {
                a defaultValue5 = a.e;
                return defaultValue5;
            }
            if (text.equals(Constants.ForceClosePosition.BOTTOM_RIGHT)) {
                a defaultValue6 = a.g;
                return defaultValue6;
            }
            if (text.equals("top-center")) {
                a defaultValue7 = a.b;
                return defaultValue7;
            }
            if (text.equals("bottom-center")) {
                a defaultValue8 = a.f;
                return defaultValue8;
            }
            a.error("parseClosePosition. Close position invalid: " + text);
            return null;
        }
        return defaultValue;
    }

    private int b(int value, int min, int max) {
        if (value < min || value > max) {
            a.error("checkRange. parameter out of range: " + value);
        }
        return value;
    }

    private int c(String text) {
        try {
            int result = Integer.parseInt(text, 10);
            return result;
        } catch (NumberFormatException e) {
            a.error("Invalid numeric parameter: " + text);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        a.debug("adViewShown mraid");
        if ("true".equals(d().get("CONSTRUCT_ON_SHOW"))) {
            fc fcVar = this.e;
            RelativeLayout relativeLayout = this.l;
            if (relativeLayout != null) {
                fcVar.addView(relativeLayout);
            }
            c();
        }
        String onShownJS = d().get("ON_SHOWN_JS");
        if (onShownJS != null) {
            dw.a(onShownJS, this.e);
        }
        if (!"true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD"))) {
            ha.a(new dq(this.b), this.h.a());
        }
        if (d().containsKey("JAVASCRIPT_INJECTION_ON_AD_VIEW_SHOWN")) {
            dw.a("(function () {var videos = document.getElementsByTagName('video');if (videos.length > 0) {window.MraidInterface.startVideo();}})()", this.e);
        }
        if (d().containsKey("JAVASCRIPT_INJECTION_ON_AD_VIEW_SHOWN_VALUE")) {
            dw.a(d().get("JAVASCRIPT_INJECTION_ON_AD_VIEW_SHOWN_VALUE"), this.e);
        }
        if (d().containsKey("JAVASCRIPT_INJECTION_AFTER_AD_VIEW_SHOWN_IMMEDIATE_VALUE")) {
            this.d.a().a(new Runnable() { // from class: iqzone.dx.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        dw.a(dx.this.d().get("JAVASCRIPT_INJECTION_AFTER_AD_VIEW_SHOWN_IMMEDIATE_VALUE"), dx.this.e);
                    } catch (Throwable t) {
                        dx.a.error("ERROR", t);
                    }
                }
            });
        }
        if (d().containsKey("JAVASCRIPT_INJECTION_AFTER_AD_VIEW_SHOWN_VALUE")) {
            this.d.a().a(new Runnable() { // from class: iqzone.dx.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        dw.a(dx.this.d().get("JAVASCRIPT_INJECTION_AFTER_AD_VIEW_SHOWN_VALUE"), dx.this.e);
                    } catch (Throwable t) {
                        dx.a.error("ERROR", t);
                    }
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        hb.a(this.e, d());
    }

    @Override // iqzone.gj
    public void a() {
        this.m.a();
    }

    public void a(final String url) {
        a.debug("mraidinterface.playVideo");
        Handler handler = new af(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: iqzone.dx.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    dx.this.f = new WebView(dx.this.b);
                    dx.this.f.setWebViewClient(new WebViewClient());
                    dx.this.f.getSettings().setJavaScriptEnabled(true);
                    dx.this.f.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
                    dx.this.f.getSettings().setPluginState(WebSettings.PluginState.ON);
                    dx.this.f.getSettings().setMediaPlaybackRequiresUserGesture(false);
                    dx.this.f.setWebChromeClient(new WebChromeClient());
                    IQzoneNetworkBridge.webviewLoadUrl(dx.this.f, url);
                    RelativeLayout.LayoutParams wrapParams = new RelativeLayout.LayoutParams(-1, -1);
                    wrapParams.addRule(13);
                    RelativeLayout relativeLayout = dx.this.j;
                    WebView webView = dx.this.f;
                    if (webView != null) {
                        relativeLayout.addView(webView);
                    }
                    dx.this.j.updateViewLayout(dx.this.f, wrapParams);
                    dx.this.f.bringToFront();
                } catch (Throwable t) {
                    dx.a.error(HttpFunctions.ERROR_PREFIX, t);
                }
            }
        });
    }

    private go f() {
        go adContainerEvents = new go() { // from class: iqzone.dx.3
            @Override // iqzone.go
            public void a() {
                dz.a(dx.this.j);
                dz.a(dx.this.e);
            }

            @Override // iqzone.go
            public void b() {
                String onDismissedJS = dx.this.d().get("ON_DISMISSED_JS");
                if (onDismissedJS != null) {
                    dw.a(onDismissedJS, dx.this.e);
                }
                if (dx.this.e != null) {
                    IQzoneNetworkBridge.webviewLoadUrl(dx.this.e, "");
                }
                if (dx.this.f != null) {
                    IQzoneNetworkBridge.webviewLoadUrl(dx.this.f, "");
                }
                if (dx.this.j.getChildCount() > 0) {
                    dx.this.j.removeAllViews();
                }
            }
        };
        return adContainerEvents;
    }
}
