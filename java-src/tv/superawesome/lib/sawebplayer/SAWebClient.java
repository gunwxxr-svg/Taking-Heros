package tv.superawesome.lib.sawebplayer;

import android.graphics.Bitmap;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.SuperAwesomeNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class SAWebClient extends WebViewClient {
    private Listener listener;

    /* JADX INFO: loaded from: classes.dex */
    interface Listener {
        void onPageFinished(WebView webView);

        void onPageStarted(WebView webView, String str);

        boolean shouldOverrideUrlLoading(WebView webView, String str);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("tv.superawesome", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        SuperAwesomeNetworkBridge.webViewOnPageFinished(view, url);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_SAWebClient_onPageFinished_a78ecd4b783fb28b99ecf270d1c93b07(view, url);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("tv.superawesome", url, super.shouldInterceptRequest(view, url));
    }

    SAWebClient(Listener listener) {
        this.listener = listener;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        this.listener.onPageStarted(view, url);
    }

    public void safedk_SAWebClient_onPageFinished_a78ecd4b783fb28b99ecf270d1c93b07(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        this.listener.onPageFinished(p0);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        return this.listener.shouldOverrideUrlLoading(view, url);
    }
}
