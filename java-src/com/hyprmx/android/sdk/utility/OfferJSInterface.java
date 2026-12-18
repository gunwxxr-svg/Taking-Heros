package com.hyprmx.android.sdk.utility;

import android.webkit.JavascriptInterface;

/* JADX INFO: loaded from: classes.dex */
public class OfferJSInterface {
    public static final String JS_INTERFACE = "AndroidOfferViewerJavascriptInterface";
    private OnJSEventListener a;

    @JavascriptInterface
    public void pageReady() {
        if (this.a != null) {
            this.a.pageReady();
        }
    }

    @JavascriptInterface
    public void payoutComplete() {
        if (this.a != null) {
            this.a.payoutComplete();
        }
    }

    @JavascriptInterface
    public void setRecoveryUrl(String url) {
        if (this.a != null) {
            this.a.setRecoveryUrl(url);
        }
    }

    @JavascriptInterface
    public void log(String message) {
        if (this.a != null) {
            this.a.log(message);
        }
    }

    @JavascriptInterface
    public void closeOfferViewer() {
        if (this.a != null) {
            this.a.closeOfferViewer();
        }
    }

    @JavascriptInterface
    public void throwBoomerang(String object) {
        if (this.a != null) {
            this.a.throwBoomerang(object);
        }
    }

    @JavascriptInterface
    public void notifyVideoEnd() {
        if (this.a != null) {
            this.a.notifyVideoEnd();
        }
    }

    @JavascriptInterface
    public void onError() {
        if (this.a != null) {
            this.a.onError();
        }
    }

    @JavascriptInterface
    public void offerDidComplete() {
        if (this.a != null) {
            this.a.offerDidComplete();
        }
    }

    @JavascriptInterface
    public void hyprmxFailedToLoadError() {
        if (this.a != null) {
            this.a.onHyprMXFailedToLoadError();
        }
    }

    public void setOnJSEventListener(OnJSEventListener onJSEventListener) {
        this.a = onJSEventListener;
    }
}
