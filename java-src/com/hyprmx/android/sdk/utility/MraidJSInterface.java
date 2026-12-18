package com.hyprmx.android.sdk.utility;

import android.webkit.JavascriptInterface;

/* JADX INFO: loaded from: classes.dex */
public class MraidJSInterface {
    public static final String MRAID_JS_INTERFACE = "mraidJSInterface";
    private OnMraidEventListener a;

    @JavascriptInterface
    public void close() {
        if (this.a != null) {
            this.a.onClose();
        }
    }

    @JavascriptInterface
    public void open(String url) {
        if (this.a != null) {
            this.a.onOpen(url);
        }
    }

    @JavascriptInterface
    public void setOrientationProperties(boolean allowOrientationChange, String forceOrientation) {
        if (this.a != null) {
            this.a.onSetOrientationProperties(allowOrientationChange, forceOrientation);
        }
    }

    @JavascriptInterface
    public void playVideo(String url) {
        if (this.a != null) {
            this.a.playVideo(url);
        }
    }

    @JavascriptInterface
    public void useCustomClose(boolean customClose) {
        if (this.a != null) {
            this.a.onUseCustomClose(customClose);
        }
    }

    @JavascriptInterface
    public void createCalendarEvent(String params) {
        if (this.a != null) {
            this.a.onCreateCalendarEvent(params);
        }
    }

    @JavascriptInterface
    public void storePicture(String uri) {
        if (this.a != null) {
            this.a.storePicture(uri);
        }
    }

    public void setOnMraidEventListener(OnMraidEventListener onMraidEventListener) {
        this.a = onMraidEventListener;
    }
}
