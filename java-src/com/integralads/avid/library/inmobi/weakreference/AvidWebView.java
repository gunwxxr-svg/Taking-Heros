package com.integralads.avid.library.inmobi.weakreference;

import android.webkit.WebView;
import com.integralads.avid.library.inmobi.utils.AvidCommand;
import com.safedk.android.internal.partials.IntegralAdScienceNetworkBridge;

/* JADX INFO: loaded from: classes3.dex */
public class AvidWebView extends AvidView<WebView> {
    public AvidWebView(WebView webView) {
        super(webView);
    }

    public void injectJavaScript(String str) {
        injectFormattedJavaScript(AvidCommand.formatJavaScript(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectFormattedJavaScript(String str) {
        WebView webView = (WebView) get();
        if (webView != null) {
            IntegralAdScienceNetworkBridge.webviewLoadUrl(webView, str);
        }
    }
}
