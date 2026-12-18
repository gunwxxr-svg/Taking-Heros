package com.my.target;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.myTargetNetworkBridge;
import com.safedk.android.utils.Logger;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MraidBridge.java */
/* JADX INFO: loaded from: classes.dex */
public class aa {

    @NonNull
    private final String aW;

    @NonNull
    private final WebViewClient aX = new b();

    @Nullable
    private a aY;

    @Nullable
    private bz aZ;
    private boolean ba;

    /* JADX INFO: compiled from: MraidBridge.java */
    public interface a {
        boolean a(float f, float f2);

        boolean a(@NonNull String str, @NonNull JsResult jsResult);

        boolean a(boolean z, ac acVar);

        void b(@NonNull Uri uri);

        void b(boolean z);

        boolean k(@NonNull String str);

        void onClose();

        boolean onConsoleMessage(@NonNull ConsoleMessage consoleMessage);

        void onVisibilityChanged(boolean z);

        void p();

        void q();

        void r();
    }

    /* JADX INFO: compiled from: MraidBridge.java */
    interface c {
        public static final String DURATION = "duration";
        public static final String HEIGHT = "height";
        public static final String URL = "url";
        public static final String WIDTH = "width";
        public static final String bc = "allowOrientationChange";
        public static final String bd = "forceOrientation";
        public static final String be = "event";
        public static final String bf = "remain";
    }

    /* JADX INFO: compiled from: MraidBridge.java */
    public static class d {
        public static final String bg = "inline";
        public static final String bh = "interstitial";

        /* JADX INFO: compiled from: MraidBridge.java */
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }
    }

    /* JADX INFO: compiled from: MraidBridge.java */
    public static class e {
        public static final String bi = "loading";
        public static final String bj = "default";
        public static final String bk = "hidden";

        /* JADX INFO: compiled from: MraidBridge.java */
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }
    }

    /* JADX INFO: compiled from: MraidBridge.java */
    interface g {
        public static final String bl = "onloadmraidjs";
    }

    /* JADX INFO: compiled from: MraidBridge.java */
    interface i {
        public static final String bm = "mytarget";
        public static final String bn = "mraid";
    }

    public static aa e(@NonNull String str) {
        return new aa(str);
    }

    private aa(@NonNull String str) {
        this.aW = str;
    }

    public void f(@NonNull String str) {
        if (this.aZ == null) {
            com.my.target.g.a("MRAID bridge called setContentHtml before WebView was attached");
        } else {
            this.ba = false;
            myTargetNetworkBridge.webviewLoadDataWithBaseURL(this.aZ, "https://ad.mail.ru/", str, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
        }
    }

    public void a(@NonNull ad adVar) {
        j("mraidbridge.setScreenSize(" + b(adVar.x()) + ");window.mraidbridge.setMaxSize(" + b(adVar.u()) + ");window.mraidbridge.setCurrentPosition(" + a(adVar.v()) + ");window.mraidbridge.setDefaultPosition(" + a(adVar.w()) + ")");
        j("mraidbridge.fireSizeChangeEvent(" + b(adVar.v()) + ")");
    }

    public void a(@NonNull ArrayList<String> arrayList) {
        j("mraidbridge.setSupports(" + TextUtils.join(",", arrayList) + ")");
    }

    public void a(@Nullable a aVar) {
        this.aY = aVar;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void a(@NonNull bz bzVar) {
        this.aZ = bzVar;
        this.aZ.getSettings().setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 17 && "interstitial".equals(this.aW)) {
            bzVar.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        this.aZ.setScrollContainer(false);
        this.aZ.setVerticalScrollBarEnabled(false);
        this.aZ.setHorizontalScrollBarEnabled(false);
        this.aZ.setBackgroundColor(-16777216);
        this.aZ.setWebViewClient(this.aX);
        this.aZ.setWebChromeClient(new f());
        this.aZ.setVisibilityChangedListener(new h());
    }

    public void detach() {
        this.aZ = null;
    }

    public void g(String str) {
        j("mraidbridge.setPlacementType(" + JSONObject.quote(str) + ")");
    }

    public void a(boolean z) {
        j("mraidbridge.setIsViewable(" + z + ")");
    }

    public void h(String str) {
        j("mraidbridge.setState(" + JSONObject.quote(str) + ")");
    }

    public void m() {
        j("mraidbridge.fireReadyEvent()");
    }

    public boolean isVisible() {
        return this.aZ != null && this.aZ.isVisible();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    @VisibleForTesting
    void a(@NonNull Uri uri) {
        JSONObject jSONObject;
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (i.bm.equals(scheme)) {
            if (g.bl.equals(host)) {
                com.my.target.g.a("MraidBridge: JS call onLoad");
            }
            com.my.target.g.a("MraidBridge: got mytarget scheme " + uri);
            return;
        }
        if ("mraid".equals(scheme)) {
            if (host.contains(",")) {
                host = host.substring(0, host.indexOf(",")).trim();
            }
            com.my.target.g.a("Got mraid command " + uri);
            String string = uri.toString();
            ab abVar = new ab(host, this.aW);
            i(abVar.toString());
            int iIndexOf = string.indexOf("{");
            int iLastIndexOf = string.lastIndexOf("}") + 1;
            if (iIndexOf < 0 || iLastIndexOf <= 0 || iIndexOf >= iLastIndexOf) {
                jSONObject = null;
            } else {
                try {
                    if (iLastIndexOf > string.length()) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(string.substring(iIndexOf, iLastIndexOf));
                    }
                } catch (JSONException e2) {
                    a(abVar.toString(), e2.getMessage());
                    return;
                }
            }
            a(abVar, jSONObject);
            return;
        }
        try {
            new URI(uri.toString());
            if (this.aZ != null && this.aZ.bd() && this.aY != null) {
                this.aY.b(uri);
            }
        } catch (URISyntaxException e3) {
            com.my.target.g.a("Invalid MRAID URL: " + uri);
            a("", "Mraid command sent an invalid URL");
        }
    }

    public void a(@NonNull String str, @NonNull String str2) {
        j("mraidbridge.fireErrorEvent(" + JSONObject.quote(str2) + ", " + JSONObject.quote(str) + ")");
    }

    @VisibleForTesting
    @Nullable
    bz n() {
        return this.aZ;
    }

    @VisibleForTesting
    boolean a(@NonNull ab abVar, @Nullable JSONObject jSONObject) throws JSONException {
        String string = abVar.toString();
        if (abVar.bC && this.aZ != null && !this.aZ.bd()) {
            a(string, "Cannot execute this command unless the user clicks");
            return false;
        }
        if (this.aY == null) {
            a(string, "Invalid state to execute this command");
            return false;
        }
        if (this.aZ == null) {
            a(string, "The current WebView is being destroyed");
            return false;
        }
        switch (string) {
            case "close":
                this.aY.onClose();
                break;
            case "setResizeProperties":
                com.my.target.g.a("resize is currently unsupported");
                break;
            case "resize":
                com.my.target.g.a("resize is currently unsupported");
                break;
            case "expand":
                com.my.target.g.a("expand is currently unsupported");
                break;
            case "useCustomClose":
            case "setExpandProperties":
                if (jSONObject == null) {
                    a(string, "useCustomClose params cannot be null");
                    return false;
                }
                this.aY.b(jSONObject.getBoolean(ab.bp));
                break;
                break;
            case "open":
                if (jSONObject == null) {
                    a(string, "open params cannot be null");
                    return false;
                }
                this.aY.b(Uri.parse(jSONObject.getString("url")));
                break;
                break;
            case "setOrientationProperties":
                if (jSONObject == null) {
                    a(string, "setOrientationProperties params cannot be null");
                    return false;
                }
                boolean z = jSONObject.getBoolean(c.bc);
                String string2 = jSONObject.getString(c.bd);
                ac acVarL = ac.l(string2);
                if (acVarL == null) {
                    a(string, "wrong orientation " + string2);
                    return false;
                }
                return this.aY.a(z, acVarL);
            case "vpaidInit":
                this.aY.r();
                break;
            case "vpaidEvent":
                if (jSONObject == null) {
                    a(string, "vpaidEvent params cannot be null");
                    return false;
                }
                return this.aY.k(jSONObject.getString("event"));
            case "playheadEvent":
                if (jSONObject == null) {
                    a(string, "playheadEvent params cannot be null");
                    return false;
                }
                return this.aY.a((float) jSONObject.getDouble(c.bf), (float) jSONObject.getDouble("duration"));
            case "playVideo":
                com.my.target.g.a("playVideo is currently unsupported");
                return false;
            case "storePicture":
                com.my.target.g.a("storePicture is currently unsupported");
                return false;
            case "createCalendarEvent":
                com.my.target.g.a("createCalendarEvent is currently unsupported");
                return false;
            case "":
                a(string, "Unspecified MRAID Javascript command");
                return false;
        }
        return true;
    }

    private void i(@NonNull String str) {
        j("mraidbridge.nativeComplete(" + JSONObject.quote(str) + ")");
    }

    private void j(@NonNull String str) {
        if (this.aZ == null) {
            com.my.target.g.a("Attempted to inject Javascript into MRAID WebView while was not attached:\n\t" + str);
            return;
        }
        String str2 = "javascript:window." + str + ";";
        com.my.target.g.a("Injecting Javascript into MRAID WebView:\n\t" + str2);
        myTargetNetworkBridge.webviewLoadUrl(this.aZ, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!this.ba) {
            this.ba = true;
            if (this.aY != null) {
                this.aY.p();
            }
        }
    }

    @NonNull
    private String a(Rect rect) {
        return rect.left + "," + rect.top + "," + rect.width() + "," + rect.height();
    }

    @NonNull
    private String b(Rect rect) {
        return rect.width() + "," + rect.height();
    }

    /* JADX INFO: compiled from: MraidBridge.java */
    private class b extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.my.target", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/aa$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            myTargetNetworkBridge.webViewOnPageFinished(view, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/aa$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_aa$b_onPageFinished_a0abe04a93dc29d4fa308d78cd46c1d4(view, url);
            startTimeStats.stopMeasure("Lcom/my/target/aa$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.my.target", url, super.shouldInterceptRequest(view, url));
        }

        private b() {
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            aa.this.a(request.getUrl());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            aa.this.a(Uri.parse(url));
            return true;
        }

        public void safedk_aa$b_onPageFinished_a0abe04a93dc29d4fa308d78cd46c1d4(WebView p0, String p1) {
            aa.this.o();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            com.my.target.g.a("Error: " + description);
            super.onReceivedError(view, errorCode, description, failingUrl);
        }
    }

    /* JADX INFO: compiled from: MraidBridge.java */
    private class f extends WebChromeClient {
        private f() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
            return aa.this.aY != null ? aa.this.aY.a(message, result) : super.onJsAlert(view, url, message, result);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return aa.this.aY != null ? aa.this.aY.onConsoleMessage(consoleMessage) : super.onConsoleMessage(consoleMessage);
        }
    }

    /* JADX INFO: compiled from: MraidBridge.java */
    private class h implements bz.a {
        private h() {
        }

        @Override // com.my.target.bz.a
        public void onVisibilityChanged(boolean isVisible) {
            if (aa.this.aY != null) {
                aa.this.aY.onVisibilityChanged(isVisible);
            }
        }

        @Override // com.my.target.bz.a
        public void q() {
            if (aa.this.aY != null) {
                aa.this.aY.q();
            }
        }
    }
}
