package com.unity3d.ads.webplayer;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class WebPlayerEvent {
    private static final /* synthetic */ WebPlayerEvent[] $VALUES = null;
    public static final WebPlayerEvent CLIENT_CERT_REQUEST = null;
    public static final WebPlayerEvent CLOSE_WINDOW = null;
    public static final WebPlayerEvent CONSOLE_MESSAGE = null;
    public static final WebPlayerEvent CREATE_WINDOW = null;
    public static final WebPlayerEvent DOWNLOAD_START = null;
    public static final WebPlayerEvent ERROR = null;
    public static final WebPlayerEvent FORM_RESUBMISSION = null;
    public static final WebPlayerEvent GEOLOCATION_PERMISSIONS_SHOW = null;
    public static final WebPlayerEvent HIDE_CUSTOM_VIEW = null;
    public static final WebPlayerEvent HTTP_AUTH_REQUEST = null;
    public static final WebPlayerEvent HTTP_ERROR = null;
    public static final WebPlayerEvent JS_ALERT = null;
    public static final WebPlayerEvent JS_CONFIRM = null;
    public static final WebPlayerEvent JS_PROMPT = null;
    public static final WebPlayerEvent LOAD_RESOUCE = null;
    public static final WebPlayerEvent LOGIN_REQUEST = null;
    public static final WebPlayerEvent PAGE_COMMIT_VISIBLE = null;
    public static final WebPlayerEvent PAGE_FINISHED = null;
    public static final WebPlayerEvent PAGE_STARTED = null;
    public static final WebPlayerEvent PERMISSION_REQUEST = null;
    public static final WebPlayerEvent PROGRESS_CHANGED = null;
    public static final WebPlayerEvent RECEIVED_ICON = null;
    public static final WebPlayerEvent RECEIVED_TITLE = null;
    public static final WebPlayerEvent RECEIVED_TOUCH_ICON_URL = null;
    public static final WebPlayerEvent REQUEST_FOCUS = null;
    public static final WebPlayerEvent SCALE_CHANGED = null;
    public static final WebPlayerEvent SHOULD_INTERCEPT_REQUEST = null;
    public static final WebPlayerEvent SHOULD_OVERRIDE_KEY_EVENT = null;
    public static final WebPlayerEvent SHOULD_OVERRIDE_URL_LOADING = null;
    public static final WebPlayerEvent SHOW_CUSTOM_VIEW = null;
    public static final WebPlayerEvent SHOW_FILE_CHOOSER = null;
    public static final WebPlayerEvent SSL_ERROR = null;
    public static final WebPlayerEvent UNHANDLED_KEY_EVENT = null;
    public static final WebPlayerEvent WEBPLAYER_EVENT = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/webplayer/WebPlayerEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/webplayer/WebPlayerEvent;-><clinit>()V");
        safedk_WebPlayerEvent_clinit_0e4ba3277dcefdd1b5b5cfa43961b3d6();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/webplayer/WebPlayerEvent;-><clinit>()V");
    }

    private WebPlayerEvent(String str, int i) {
        super(str, i);
    }

    public static WebPlayerEvent valueOf(String name) {
        return (WebPlayerEvent) Enum.valueOf(WebPlayerEvent.class, name);
    }

    public static WebPlayerEvent[] values() {
        return (WebPlayerEvent[]) $VALUES.clone();
    }

    static void safedk_WebPlayerEvent_clinit_0e4ba3277dcefdd1b5b5cfa43961b3d6() {
        PAGE_STARTED = new WebPlayerEvent("PAGE_STARTED", 0);
        PAGE_FINISHED = new WebPlayerEvent("PAGE_FINISHED", 1);
        ERROR = new WebPlayerEvent("ERROR", 2);
        HTTP_ERROR = new WebPlayerEvent("HTTP_ERROR", 3);
        PERMISSION_REQUEST = new WebPlayerEvent("PERMISSION_REQUEST", 4);
        LOAD_RESOUCE = new WebPlayerEvent("LOAD_RESOUCE", 5);
        SSL_ERROR = new WebPlayerEvent("SSL_ERROR", 6);
        CLIENT_CERT_REQUEST = new WebPlayerEvent("CLIENT_CERT_REQUEST", 7);
        HTTP_AUTH_REQUEST = new WebPlayerEvent("HTTP_AUTH_REQUEST", 8);
        SCALE_CHANGED = new WebPlayerEvent("SCALE_CHANGED", 9);
        LOGIN_REQUEST = new WebPlayerEvent("LOGIN_REQUEST", 10);
        PROGRESS_CHANGED = new WebPlayerEvent("PROGRESS_CHANGED", 11);
        RECEIVED_TITLE = new WebPlayerEvent("RECEIVED_TITLE", 12);
        RECEIVED_ICON = new WebPlayerEvent("RECEIVED_ICON", 13);
        RECEIVED_TOUCH_ICON_URL = new WebPlayerEvent("RECEIVED_TOUCH_ICON_URL", 14);
        SHOW_CUSTOM_VIEW = new WebPlayerEvent("SHOW_CUSTOM_VIEW", 15);
        HIDE_CUSTOM_VIEW = new WebPlayerEvent("HIDE_CUSTOM_VIEW", 16);
        CREATE_WINDOW = new WebPlayerEvent("CREATE_WINDOW", 17);
        CLOSE_WINDOW = new WebPlayerEvent("CLOSE_WINDOW", 18);
        REQUEST_FOCUS = new WebPlayerEvent("REQUEST_FOCUS", 19);
        JS_ALERT = new WebPlayerEvent("JS_ALERT", 20);
        JS_CONFIRM = new WebPlayerEvent("JS_CONFIRM", 21);
        JS_PROMPT = new WebPlayerEvent("JS_PROMPT", 22);
        CONSOLE_MESSAGE = new WebPlayerEvent("CONSOLE_MESSAGE", 23);
        SHOW_FILE_CHOOSER = new WebPlayerEvent("SHOW_FILE_CHOOSER", 24);
        GEOLOCATION_PERMISSIONS_SHOW = new WebPlayerEvent("GEOLOCATION_PERMISSIONS_SHOW", 25);
        DOWNLOAD_START = new WebPlayerEvent("DOWNLOAD_START", 26);
        SHOULD_OVERRIDE_URL_LOADING = new WebPlayerEvent("SHOULD_OVERRIDE_URL_LOADING", 27);
        SHOULD_OVERRIDE_KEY_EVENT = new WebPlayerEvent("SHOULD_OVERRIDE_KEY_EVENT", 28);
        PAGE_COMMIT_VISIBLE = new WebPlayerEvent("PAGE_COMMIT_VISIBLE", 29);
        FORM_RESUBMISSION = new WebPlayerEvent("FORM_RESUBMISSION", 30);
        UNHANDLED_KEY_EVENT = new WebPlayerEvent("UNHANDLED_KEY_EVENT", 31);
        WEBPLAYER_EVENT = new WebPlayerEvent("WEBPLAYER_EVENT", 32);
        SHOULD_INTERCEPT_REQUEST = new WebPlayerEvent("SHOULD_INTERCEPT_REQUEST", 33);
        $VALUES = new WebPlayerEvent[]{PAGE_STARTED, PAGE_FINISHED, ERROR, HTTP_ERROR, PERMISSION_REQUEST, LOAD_RESOUCE, SSL_ERROR, CLIENT_CERT_REQUEST, HTTP_AUTH_REQUEST, SCALE_CHANGED, LOGIN_REQUEST, PROGRESS_CHANGED, RECEIVED_TITLE, RECEIVED_ICON, RECEIVED_TOUCH_ICON_URL, SHOW_CUSTOM_VIEW, HIDE_CUSTOM_VIEW, CREATE_WINDOW, CLOSE_WINDOW, REQUEST_FOCUS, JS_ALERT, JS_CONFIRM, JS_PROMPT, CONSOLE_MESSAGE, SHOW_FILE_CHOOSER, GEOLOCATION_PERMISSIONS_SHOW, DOWNLOAD_START, SHOULD_OVERRIDE_URL_LOADING, SHOULD_OVERRIDE_KEY_EVENT, PAGE_COMMIT_VISIBLE, FORM_RESUBMISSION, UNHANDLED_KEY_EVENT, WEBPLAYER_EVENT, SHOULD_INTERCEPT_REQUEST};
    }
}
