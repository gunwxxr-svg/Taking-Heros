package com.integralads.avid.library.adcolony.weakreference;

import android.webkit.WebView;
import com.integralads.avid.library.adcolony.utils.AvidCommand;
import com.safedk.android.internal.partials.IntegralAdScienceNetworkBridge;

/* JADX INFO: loaded from: classes.dex */
public class AvidWebView extends AvidView<WebView> {
    public AvidWebView(WebView r) {
        super(r);
    }

    public void injectJavaScript(String javaScript) {
        injectFormattedJavaScript(AvidCommand.formatJavaScript(javaScript));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectFormattedJavaScript(String javaScript) {
        WebView webView = (WebView) get();
        if (webView != null) {
            IntegralAdScienceNetworkBridge.webviewLoadUrl(webView, javaScript);
        }
    }
}
