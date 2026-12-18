package com.appnext.core.webview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.appnext.core.g;
import com.mopub.common.Constants;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppNextNetworkBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import java.io.IOException;
import java.net.HttpRetryException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class AppnextWebView {
    public static final int mE = 1;
    public static final int mF = 2;
    private static AppnextWebView mG;
    private WebAppInterface eS;
    private final HashMap<String, b> mH = new HashMap<>();
    private HashMap<String, WebView> mI;

    /* JADX INFO: loaded from: classes4.dex */
    public interface c {
        void c(String str);

        void error(String str);
    }

    public void a(WebAppInterface webAppInterface) {
        if (this.eS == webAppInterface) {
            this.eS = null;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class b {
        public String bW;
        public String mL;
        public ArrayList<c> mr;
        public int state;

        private b() {
            this.state = 0;
            this.mL = "";
            this.mr = new ArrayList<>();
        }
    }

    @SuppressLint({"NewApi"})
    public static AppnextWebView D(Context context) {
        if (mG == null) {
            mG = new AppnextWebView();
            mG.mI = new HashMap<>();
        }
        return mG;
    }

    private AppnextWebView() {
    }

    public synchronized void a(String str, c cVar) {
        b bVar;
        if (this.mH.containsKey(str)) {
            bVar = this.mH.get(str);
        } else {
            bVar = new b();
            bVar.bW = str;
        }
        if (bVar.state == 2) {
            if (cVar != null) {
                cVar.c(str);
            }
        } else {
            if (bVar.state == 0) {
                bVar.state = 1;
                g.X("start loading config");
                AppNextThreadBridge.asyncTaskExecuteOnExecutor(new a(bVar), AsyncTask.THREAD_POOL_EXECUTOR, str, null);
            }
            if (cVar != null) {
                bVar.mr.add(cVar);
            }
            this.mH.put(str, bVar);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class a extends AsyncTask<String, Void, String> {
        b mK;

        public a(b bVar) {
            this.mK = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... strArr) {
            try {
                b bVar = (b) AppnextWebView.this.mH.get(strArr[0]);
                bVar.mL = g.a(strArr[0], (HashMap<String, String>) null, 10000);
                AppnextWebView.this.mH.put(strArr[0], bVar);
                return strArr[0];
            } catch (HttpRetryException e) {
                return "error: " + e.getReason();
            } catch (IOException e2) {
                return "error: network problem";
            } catch (Throwable th) {
                return "error: unknown error";
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: aU, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            super.onPostExecute(str);
            if (str.startsWith("error:")) {
                this.mK.state = 0;
                AppnextWebView.this.mH.put(this.mK.bW, this.mK);
                AppnextWebView.this.a(this.mK, str.substring("error: ".length()));
            } else {
                this.mK.state = 2;
                AppnextWebView.this.mH.put(this.mK.bW, this.mK);
                AppnextWebView.this.b(this.mK, str);
            }
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "NewApi", "InlinedApi"})
    private WebView E(Context context) {
        WebView webView = new WebView(context.getApplicationContext());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setAppCacheEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        if (Build.VERSION.SDK_INT >= 21) {
            webView.getSettings().setMixedContentMode(0);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() { // from class: com.appnext.core.webview.AppnextWebView.1
            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded("com.appnext", view, url);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.appnext", url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (str == null) {
                    return false;
                }
                if (str.startsWith(Constants.HTTP)) {
                    AppNextNetworkBridge.webviewLoadUrl(webView2, str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView2, str);
            }
        });
        return webView;
    }

    @SuppressLint({"AddJavascriptInterface"})
    public WebView a(Context context, String str, WebAppInterface webAppInterface, com.appnext.core.webview.a aVar, String str2) {
        String str3;
        try {
            mG.eS = webAppInterface;
            WebView webView = this.mI.get(str2);
            if (webView != null && webView.getParent() != null) {
                ((ViewGroup) webView.getParent()).removeView(webView);
            }
            URL url = new URL(str);
            String str4 = url.getProtocol() + "://" + url.getHost();
            WebView webViewE = E(context);
            if (this.mH.containsKey(str) && this.mH.get(str).state == 2 && !this.mH.get(str).mL.equals("")) {
                str3 = "<script>" + this.mH.get(str).mL + "</script>";
            } else if (aVar != null) {
                str3 = "<script>" + aVar.g() + "</script>";
            } else {
                str3 = "<script src='" + str + "'></script>";
            }
            AppNextNetworkBridge.webviewLoadDataWithBaseURL(webViewE, str4, "<html><body>" + str3 + "</body></html>", null, "UTF-8", null);
            this.mI.put(str2, webViewE);
            webViewE.addJavascriptInterface(new WebInterface(), "Appnext");
            return webViewE;
        } catch (Throwable th) {
            return null;
        }
    }

    public boolean aV(String str) {
        return this.mI.get(str) != null;
    }

    public WebView aW(String str) {
        WebView webView = this.mI.get(str);
        if (webView != null && webView.getParent() != null) {
            ((ViewGroup) webView.getParent()).removeView(webView);
        }
        return webView;
    }

    public String aX(String str) {
        b bVar = this.mH.get(str);
        if (bVar == null || bVar.state != 2) {
            return null;
        }
        return bVar.mL;
    }

    public void b(WebAppInterface webAppInterface) {
        mG.eS = webAppInterface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar, String str) {
        g.X("webview error: " + str);
        synchronized (this.mH) {
            Iterator<c> it = bVar.mr.iterator();
            while (it.hasNext()) {
                it.next().error(str);
            }
            bVar.mr.clear();
            this.mH.remove(bVar.bW);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(b bVar, String str) {
        g.X("downloaded " + str);
        synchronized (this.mH) {
            Iterator<c> it = bVar.mr.iterator();
            while (it.hasNext()) {
                it.next().c(str);
            }
            bVar.mr.clear();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class WebInterface extends WebAppInterface {
        public WebInterface() {
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public void destroy(String str) {
            super.destroy(str);
            if (AppnextWebView.mG.eS != null) {
                AppnextWebView.mG.eS.destroy(str);
            }
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public void postView(String str) {
            super.postView(str);
            if (AppnextWebView.mG.eS != null) {
                AppnextWebView.mG.eS.postView(str);
            }
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public void openStore(String str) {
            super.openStore(str);
            if (AppnextWebView.mG.eS != null) {
                AppnextWebView.mG.eS.openStore(str);
            }
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public void play() {
            super.play();
            if (AppnextWebView.mG.eS != null) {
                AppnextWebView.mG.eS.play();
            }
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public String filterAds(String str) {
            super.filterAds(str);
            if (AppnextWebView.mG.eS != null) {
                return AppnextWebView.mG.eS.filterAds(str);
            }
            return str;
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public String loadAds() {
            super.loadAds();
            return AppnextWebView.mG.eS != null ? AppnextWebView.mG.eS.loadAds() : "";
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public void openLink(String str) {
            super.openLink(str);
            if (AppnextWebView.mG.eS != null) {
                AppnextWebView.mG.eS.openLink(str);
            }
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public void gotoAppWall() {
            super.gotoAppWall();
            if (AppnextWebView.mG.eS != null) {
                AppnextWebView.mG.eS.gotoAppWall();
            }
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public void videoPlayed() {
            super.videoPlayed();
            if (AppnextWebView.mG.eS != null) {
                AppnextWebView.mG.eS.videoPlayed();
            }
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public void notifyImpression(String str) {
            super.notifyImpression(str);
            if (AppnextWebView.mG.eS != null) {
                AppnextWebView.mG.eS.notifyImpression(str);
            }
        }

        @Override // com.appnext.core.webview.WebAppInterface
        @JavascriptInterface
        public void jsError(String str) {
            super.jsError(str);
            if (AppnextWebView.mG.eS != null) {
                AppnextWebView.mG.eS.jsError(str);
            }
        }
    }
}
