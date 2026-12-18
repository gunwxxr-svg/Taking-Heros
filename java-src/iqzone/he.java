package iqzone;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.ironsource.sdk.constants.LocationConst;
import com.p002iqzone.imd.JSWebViewInterface;
import com.p002iqzone.imd.MraidInterface;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: RequestingWebView.java */
/* JADX INFO: loaded from: classes4.dex */
public class he {
    private static final Logger a = null;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private boolean k = false;
    private boolean l = false;
    private WebView m;
    private final Context n;
    private final gr o;
    private final ExecutorService p;
    private final fj q;
    private final Map<String, String> r;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/he;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/he;-><clinit>()V");
            safedk_he_clinit_4be5f6c3f8eea0f58b4e50275795f916();
            startTimeStats.stopMeasure("Liqzone/he;-><clinit>()V");
        }
    }

    static void safedk_he_clinit_4be5f6c3f8eea0f58b4e50275795f916() {
        a = LoggerFactory.getLogger(MraidInterface.class);
    }

    public he(Context context, fj iQzoneContext, Map<String, String> properties, gr listener, ExecutorService threads, kw<Void, gk> callback) throws gv {
        this.q = iQzoneContext;
        this.p = threads;
        this.o = listener;
        this.n = context;
        this.r = properties;
        if ("true".equals(properties.get("DONT_ESCAPE_RAW"))) {
            this.b = properties.get("WEBVIEW_CONTENT");
        } else {
            this.b = properties.get("WEBVIEW_CONTENT").replaceAll("\\\\", "");
        }
        a.debug("content = " + this.b);
        this.c = properties.get("FRONT_JAVASCRIPT_FOR_WEBVIEW");
        this.d = properties.get("MIDDLE_JAVASCRIPT_FOR_WEBVIEW");
        this.e = properties.get("BACK_JAVASCRIPT_FOR_WEBVIEW");
        this.f = properties.get("BASEURL_FOR_WEBVIEW");
        this.g = properties.get("ALLOW_FORWARDING_TO_URLWEBVIEW_TOKEN");
        this.h = properties.get("FORWARD_TO_URLWEBVIEW");
        this.i = properties.get("URL_MIDDLE_JAVASCRIPT_FOR_WEBVIEW");
        this.j = properties.get("URL_BACK_JAVASCRIPT_FOR_WEBVIEW");
        if ("".equals("dev")) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.he.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Build.VERSION.SDK_INT >= 19) {
                        WebView.setWebContentsDebuggingEnabled(true);
                    }
                }
            });
        }
        if (this.g != null && !this.g.trim().isEmpty() && (this.b.contains(this.g) || (this.h != null && this.h.equalsIgnoreCase("html")))) {
            a(callback);
        } else {
            b(callback);
        }
    }

    public void a(kw<Void, gk> callback) throws gv {
        a.debug("DERPDERPDERP runURLWebView");
        callback.a(new gk(true, new dz(this.n, this.q, this.r, this.o, this.p)));
    }

    public void b(final kw<Void, gk> callback) throws gv {
        a.debug("DERPDERPDERP about to run webview");
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        handler.post(new Runnable() { // from class: iqzone.he.2
            @Override // java.lang.Runnable
            public void run() {
                String preFix;
                String postFix;
                he.this.m = new WebView(he.this.n);
                if ("true".equals(he.this.r.get("ENABLE_COOKIES_GLOBAL"))) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    CookieManager.setAcceptFileSchemeCookies(true);
                    cookieManager.setAcceptCookie(true);
                    cookieManager.acceptCookie();
                }
                if ("true".equals(he.this.r.get("ENABLE_COOKIES")) && Build.VERSION.SDK_INT > 19) {
                    CookieManager.getInstance().acceptThirdPartyCookies(he.this.m);
                }
                WebSettings settings = he.this.m.getSettings();
                settings.setSupportZoom(false);
                settings.setBuiltInZoomControls(false);
                settings.setJavaScriptEnabled(true);
                settings.setDomStorageEnabled(true);
                he.this.m.setFocusable(true);
                he.this.m.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
                RelativeLayout.LayoutParams paramz = new RelativeLayout.LayoutParams(-1, -1);
                he.this.m.setLayoutParams(paramz);
                try {
                    settings.setMediaPlaybackRequiresUserGesture(false);
                } catch (NoSuchMethodError e) {
                }
                JSWebViewInterface jsWebViewInterface = new JSWebViewInterface(he.this.n, he.this.q, he.this.r, he.this.o, he.this.p, he.this.m, callback);
                he.this.m.addJavascriptInterface(jsWebViewInterface, "JSInterface");
                if (Integer.valueOf(Build.VERSION.SDK).intValue() <= 7) {
                    settings.setPluginState(WebSettings.PluginState.ON);
                }
                settings.setUseWideViewPort(false);
                if ("true".equals(he.this.r.get("WEBVIEW_SCROLL_ENABLE"))) {
                    he.a.debug("SCROLL ENABLED");
                    he.this.m.setVerticalScrollBarEnabled(true);
                    he.this.m.setHorizontalScrollBarEnabled(true);
                    he.this.m.setScrollContainer(true);
                } else {
                    he.this.m.setVerticalScrollBarEnabled(false);
                    he.this.m.setHorizontalScrollBarEnabled(false);
                    he.this.m.setOnTouchListener(new View.OnTouchListener() { // from class: iqzone.he.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View v, MotionEvent event) {
                            return event.getAction() == 2;
                        }
                    });
                }
                he.this.m.setWebChromeClient(new WebChromeClient() { // from class: iqzone.he.2.2
                });
                he.this.m.bringToFront();
                he.this.m.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
                he.this.m.getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
                he.this.m.setBackgroundColor(-16777216);
                String prefixRaw = (String) he.this.r.get("AD_UNIT_HTML_PREFIX");
                String postFixRaw = (String) he.this.r.get("AD_UNIT_HTML_POSTFIX");
                if (prefixRaw != null && postFixRaw != null) {
                    postFix = postFixRaw.replaceAll("\\\\", "");
                    preFix = prefixRaw.replaceAll("\\\\", "");
                } else {
                    preFix = null;
                    postFix = null;
                }
                String htmlBase = he.this.b;
                if (he.this.c != null && !he.this.c.trim().isEmpty() && he.this.e != null && !he.this.e.trim().isEmpty()) {
                    htmlBase = he.this.c + he.this.b + he.this.e;
                }
                if (preFix != null && postFix != null) {
                    he.a.debug("htmlBase uses our prefix/postfix html");
                    htmlBase = preFix + htmlBase + postFix;
                }
                String timeout = (String) he.this.r.get("JS_REQUEST_TIMEOUT");
                if ("true".equals(he.this.r.get("IS_VPAID"))) {
                    String pid = (String) he.this.r.get("PID_VALUE");
                    String sid = (String) he.this.r.get("SID_VALUE");
                    String urlUrlForWebview = (String) he.this.r.get("URL_URL_FOR_WEBVIEW");
                    if (pid != null && sid != null && preFix != null && postFix != null) {
                        String htmlBase2 = preFix + he.this.c + he.this.b() + he.this.d + pid + "&sid=" + sid + he.this.e + postFix;
                        IQzoneNetworkBridge.webviewLoadDataWithBaseURL(he.this.m, he.this.f, htmlBase2, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                        if (timeout != null && !timeout.trim().isEmpty()) {
                            jsWebViewInterface.timeoutTimerStart(callback, Integer.parseInt(timeout));
                        }
                        int firstHalf = htmlBase2.length() / 2;
                        he.a.debug("htmlBase final content:\n\t " + htmlBase2.substring(0, firstHalf));
                        he.a.debug(htmlBase2.substring(firstHalf, htmlBase2.length()));
                        return;
                    }
                    if (urlUrlForWebview != null && !urlUrlForWebview.isEmpty() && preFix != null && postFix != null) {
                        String htmlBase3 = preFix + he.this.c + he.this.b() + he.this.i + urlUrlForWebview + he.this.j + postFix;
                        IQzoneNetworkBridge.webviewLoadDataWithBaseURL(he.this.m, he.this.f, htmlBase3, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                        if (timeout != null && !timeout.trim().isEmpty()) {
                            jsWebViewInterface.timeoutTimerStart(callback, Integer.parseInt(timeout));
                        }
                        int firstHalf2 = htmlBase3.length() / 2;
                        he.a.debug("htmlBase final content:\n\t " + htmlBase3.substring(0, firstHalf2));
                        he.a.debug(htmlBase3.substring(firstHalf2, htmlBase3.length()));
                        return;
                    }
                    callback.a(new gk(false, null));
                    return;
                }
                IQzoneNetworkBridge.webviewLoadDataWithBaseURL(he.this.m, he.this.f, htmlBase, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                if (timeout != null && !timeout.trim().isEmpty()) {
                    jsWebViewInterface.timeoutTimerStart(callback, Integer.parseInt(timeout));
                }
                int firstHalf3 = htmlBase.length() / 2;
                he.a.debug("htmlBase final content:\n\t " + htmlBase.substring(0, firstHalf3));
                he.a.debug(htmlBase.substring(firstHalf3, htmlBase.length()));
            }
        });
        a.debug("DERPDERPDERP ran webview");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() {
        StringBuilder vars = new StringBuilder();
        String tagqa = this.r.get("TAGQA_VARIABLE");
        String playerId = this.r.get("PLAYERID_VARIABLE");
        String playerContainerId = this.r.get("PLAYERCONTAINERID_VARIABLE");
        String playerWidth = this.r.get("PLAYERWIDTH_VARIABLE");
        String playerHeight = this.r.get("PLAYERHEIGHT_VARIABLE");
        String controls = this.r.get("CONTROLS_VARIABLE");
        String render = this.r.get("RENDER_VARIABLE");
        String appname = this.r.get("APPNAME_VARIABLE");
        String appversion = this.r.get("APPVERSION_VARIABLE");
        String bundleid = this.r.get("PACKAGE_NAME");
        String appstoreurl = "http%3A%2F%2Fplay.google.com%2Fstore%2Fapps%2Fdetails%3Fid%3D" + bundleid;
        String dnt = this.r.get("DNT_VARIABLE");
        String aid = this.r.get("AND_ID") != null ? this.r.get("AND_ID") : this.r.get("ANDROID_ID");
        String idfa = this.r.get("IDFA_VARIABLE");
        String latitude = this.r.get("LATITUDE_VARIABLE");
        String longitude = this.r.get("LONGITUDE_VARIABLE");
        String tracki = this.r.get("TRACKI_VARIABLE");
        String trackc = this.r.get("TRACKC_VARIABLE");
        String custom1 = this.r.get("CUSTOM1_VARIABLE");
        String custom2 = this.r.get("CUSTOM2_VARIABLE");
        String custom3 = this.r.get("CUSTOM3_VARIABLE");
        String videourl = this.r.get("VIDEOURL_VARIABLE");
        String viewMode = this.r.get("VIEWMODE_VARIABLE");
        String companionId = this.r.get("COMPANIONID_VARIABLE");
        String pubMacros = this.r.get("PUBMACROS_VARIABLE");
        Map<String, String> varNames = new HashMap<>();
        if (tagqa == null) {
            tagqa = "";
        }
        varNames.put("tagqa", tagqa);
        if (playerId == null) {
            playerId = "";
        }
        varNames.put("playerId", playerId);
        if (playerContainerId == null) {
            playerContainerId = "";
        }
        varNames.put("playerContainerId", playerContainerId);
        if (playerWidth == null) {
            playerWidth = "";
        }
        varNames.put("playerWidth", playerWidth);
        if (playerHeight == null) {
            playerHeight = "";
        }
        varNames.put("playerHeight", playerHeight);
        if (controls == null) {
            controls = "";
        }
        varNames.put("controls", controls);
        if (render == null) {
            render = "";
        }
        varNames.put("render", render);
        if (appname == null) {
            appname = "";
        }
        varNames.put("appname", appname);
        if (appversion == null) {
            appversion = "";
        }
        varNames.put("appversion", appversion);
        if (bundleid == null) {
            bundleid = "";
        }
        varNames.put(Values.BUNDLE_ID, bundleid);
        if (appstoreurl == null) {
            appstoreurl = "";
        }
        varNames.put("appstoreurl", appstoreurl);
        if (dnt == null) {
            dnt = "";
        }
        varNames.put("dnt", dnt);
        if (aid == null) {
            aid = "";
        }
        varNames.put("aid", aid);
        if (idfa == null) {
            idfa = "";
        }
        varNames.put("idfa", idfa);
        if (latitude == null) {
            latitude = "";
        }
        varNames.put(LocationConst.LATITUDE, latitude);
        if (longitude == null) {
            longitude = "";
        }
        varNames.put(LocationConst.LONGITUDE, longitude);
        if (tracki == null) {
            tracki = "";
        }
        varNames.put("tracki", tracki);
        if (trackc == null) {
            trackc = "";
        }
        varNames.put("trackc", trackc);
        if (custom1 == null) {
            custom1 = "";
        }
        varNames.put("custom1", custom1);
        if (custom2 == null) {
            custom2 = "";
        }
        varNames.put("custom2", custom2);
        if (custom3 == null) {
            custom3 = "";
        }
        varNames.put("custom3", custom3);
        if (videourl == null) {
            videourl = "";
        }
        varNames.put("videourl", videourl);
        if (viewMode == null) {
            viewMode = "";
        }
        varNames.put("viewMode", viewMode);
        if (companionId == null) {
            companionId = "";
        }
        varNames.put("companionId", companionId);
        if (pubMacros == null) {
            pubMacros = "";
        }
        varNames.put("pubMacros", pubMacros);
        for (Map.Entry<String, String> entry : varNames.entrySet()) {
            vars.append("var ").append((Object) entry.getKey()).append(" = '").append((Object) entry.getValue()).append("';");
        }
        return vars.toString();
    }
}
