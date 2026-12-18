package com.mopub.common.util;

import com.google.android.gms.stats.CodePackage;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import mf.org.apache.xerces.xinclude.XIncludeHandler;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class ResponseHeader {
    private static final /* synthetic */ ResponseHeader[] $VALUES = null;
    public static final ResponseHeader ACCEPT_LANGUAGE = null;
    public static final ResponseHeader AD_TIMEOUT = null;
    public static final ResponseHeader AD_TYPE = null;
    public static final ResponseHeader BROWSER_AGENT = null;
    public static final ResponseHeader CLICK_TRACKING_URL = null;
    public static final ResponseHeader CREATIVE_ID = null;
    public static final ResponseHeader CUSTOM_EVENT_DATA = null;
    public static final ResponseHeader CUSTOM_EVENT_HTML_DATA = null;
    public static final ResponseHeader CUSTOM_EVENT_NAME = null;

    @Deprecated
    public static final ResponseHeader CUSTOM_SELECTOR = null;
    public static final ResponseHeader DSP_CREATIVE_ID = null;
    public static final ResponseHeader FAIL_URL = null;
    public static final ResponseHeader FULL_AD_TYPE = null;
    public static final ResponseHeader HEIGHT = null;
    public static final ResponseHeader IMPRESSION_MIN_VISIBLE_PERCENT = null;
    public static final ResponseHeader IMPRESSION_URL = null;
    public static final ResponseHeader IMPRESSION_VISIBLE_MS = null;
    public static final ResponseHeader LOCATION = null;
    public static final ResponseHeader MAX_BUFFER_MS = null;
    public static final ResponseHeader NATIVE_PARAMS = null;
    public static final ResponseHeader NETWORK_TYPE = null;
    public static final ResponseHeader ORIENTATION = null;
    public static final ResponseHeader PAUSE_VISIBLE_PERCENT = null;
    public static final ResponseHeader PLAY_VISIBLE_PERCENT = null;
    public static final ResponseHeader REDIRECT_URL = null;
    public static final ResponseHeader REFRESH_TIME = null;
    public static final ResponseHeader REWARDED_CURRENCIES = null;
    public static final ResponseHeader REWARDED_DURATION = null;
    public static final ResponseHeader REWARDED_VIDEO_COMPLETION_URL = null;
    public static final ResponseHeader REWARDED_VIDEO_CURRENCY_AMOUNT = null;
    public static final ResponseHeader REWARDED_VIDEO_CURRENCY_NAME = null;
    public static final ResponseHeader SCROLLABLE = null;
    public static final ResponseHeader SHOULD_REWARD_ON_CLICK = null;
    public static final ResponseHeader USER_AGENT = null;
    public static final ResponseHeader VIDEO_TRACKERS = null;
    public static final ResponseHeader WARMUP = null;
    public static final ResponseHeader WIDTH = null;
    private final String key;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/util/ResponseHeader;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/util/ResponseHeader;-><clinit>()V");
        safedk_ResponseHeader_clinit_3a75be727a40e358f2f80f5ba8eb1f05();
        startTimeStats.stopMeasure("Lcom/mopub/common/util/ResponseHeader;-><clinit>()V");
    }

    public static ResponseHeader valueOf(String name) {
        return (ResponseHeader) Enum.valueOf(ResponseHeader.class, name);
    }

    public static ResponseHeader[] values() {
        return (ResponseHeader[]) $VALUES.clone();
    }

    static void safedk_ResponseHeader_clinit_3a75be727a40e358f2f80f5ba8eb1f05() {
        AD_TIMEOUT = new ResponseHeader("AD_TIMEOUT", 0, "X-AdTimeout");
        AD_TYPE = new ResponseHeader("AD_TYPE", 1, "X-Adtype");
        CLICK_TRACKING_URL = new ResponseHeader("CLICK_TRACKING_URL", 2, "X-Clickthrough");
        CUSTOM_EVENT_DATA = new ResponseHeader("CUSTOM_EVENT_DATA", 3, "X-Custom-Event-Class-Data");
        CUSTOM_EVENT_NAME = new ResponseHeader("CUSTOM_EVENT_NAME", 4, "X-Custom-Event-Class-Name");
        CUSTOM_EVENT_HTML_DATA = new ResponseHeader("CUSTOM_EVENT_HTML_DATA", 5, "X-Custom-Event-Html-Data");
        CREATIVE_ID = new ResponseHeader("CREATIVE_ID", 6, "X-CreativeId");
        DSP_CREATIVE_ID = new ResponseHeader("DSP_CREATIVE_ID", 7, "X-DspCreativeid");
        FAIL_URL = new ResponseHeader("FAIL_URL", 8, "X-Failurl");
        FULL_AD_TYPE = new ResponseHeader("FULL_AD_TYPE", 9, "X-Fulladtype");
        HEIGHT = new ResponseHeader("HEIGHT", 10, "X-Height");
        IMPRESSION_URL = new ResponseHeader("IMPRESSION_URL", 11, "X-Imptracker");
        REDIRECT_URL = new ResponseHeader("REDIRECT_URL", 12, "X-Launchpage");
        NATIVE_PARAMS = new ResponseHeader("NATIVE_PARAMS", 13, "X-Nativeparams");
        NETWORK_TYPE = new ResponseHeader("NETWORK_TYPE", 14, "X-Networktype");
        ORIENTATION = new ResponseHeader("ORIENTATION", 15, "X-Orientation");
        REFRESH_TIME = new ResponseHeader("REFRESH_TIME", 16, "X-Refreshtime");
        SCROLLABLE = new ResponseHeader("SCROLLABLE", 17, "X-Scrollable");
        WARMUP = new ResponseHeader("WARMUP", 18, "X-Warmup");
        WIDTH = new ResponseHeader("WIDTH", 19, "X-Width");
        LOCATION = new ResponseHeader(CodePackage.LOCATION, 20, "Location");
        USER_AGENT = new ResponseHeader("USER_AGENT", 21, Values.USER_AGENT);
        ACCEPT_LANGUAGE = new ResponseHeader("ACCEPT_LANGUAGE", 22, XIncludeHandler.HTTP_ACCEPT_LANGUAGE);
        BROWSER_AGENT = new ResponseHeader("BROWSER_AGENT", 23, "X-Browser-Agent");
        PLAY_VISIBLE_PERCENT = new ResponseHeader("PLAY_VISIBLE_PERCENT", 24, "X-Play-Visible-Percent");
        PAUSE_VISIBLE_PERCENT = new ResponseHeader("PAUSE_VISIBLE_PERCENT", 25, "X-Pause-Visible-Percent");
        IMPRESSION_MIN_VISIBLE_PERCENT = new ResponseHeader("IMPRESSION_MIN_VISIBLE_PERCENT", 26, "X-Impression-Min-Visible-Percent");
        IMPRESSION_VISIBLE_MS = new ResponseHeader("IMPRESSION_VISIBLE_MS", 27, "X-Impression-Visible-Ms");
        MAX_BUFFER_MS = new ResponseHeader("MAX_BUFFER_MS", 28, "X-Max-Buffer-Ms");
        REWARDED_VIDEO_CURRENCY_NAME = new ResponseHeader("REWARDED_VIDEO_CURRENCY_NAME", 29, "X-Rewarded-Video-Currency-Name");
        REWARDED_VIDEO_CURRENCY_AMOUNT = new ResponseHeader("REWARDED_VIDEO_CURRENCY_AMOUNT", 30, "X-Rewarded-Video-Currency-Amount");
        REWARDED_CURRENCIES = new ResponseHeader("REWARDED_CURRENCIES", 31, "X-Rewarded-Currencies");
        REWARDED_VIDEO_COMPLETION_URL = new ResponseHeader("REWARDED_VIDEO_COMPLETION_URL", 32, "X-Rewarded-Video-Completion-Url");
        REWARDED_DURATION = new ResponseHeader("REWARDED_DURATION", 33, "X-Rewarded-Duration");
        SHOULD_REWARD_ON_CLICK = new ResponseHeader("SHOULD_REWARD_ON_CLICK", 34, "X-Should-Reward-On-Click");
        VIDEO_TRACKERS = new ResponseHeader("VIDEO_TRACKERS", 35, "X-Video-Trackers");
        CUSTOM_SELECTOR = new ResponseHeader("CUSTOM_SELECTOR", 36, "X-Customselector");
        $VALUES = new ResponseHeader[]{AD_TIMEOUT, AD_TYPE, CLICK_TRACKING_URL, CUSTOM_EVENT_DATA, CUSTOM_EVENT_NAME, CUSTOM_EVENT_HTML_DATA, CREATIVE_ID, DSP_CREATIVE_ID, FAIL_URL, FULL_AD_TYPE, HEIGHT, IMPRESSION_URL, REDIRECT_URL, NATIVE_PARAMS, NETWORK_TYPE, ORIENTATION, REFRESH_TIME, SCROLLABLE, WARMUP, WIDTH, LOCATION, USER_AGENT, ACCEPT_LANGUAGE, BROWSER_AGENT, PLAY_VISIBLE_PERCENT, PAUSE_VISIBLE_PERCENT, IMPRESSION_MIN_VISIBLE_PERCENT, IMPRESSION_VISIBLE_MS, MAX_BUFFER_MS, REWARDED_VIDEO_CURRENCY_NAME, REWARDED_VIDEO_CURRENCY_AMOUNT, REWARDED_CURRENCIES, REWARDED_VIDEO_COMPLETION_URL, REWARDED_DURATION, SHOULD_REWARD_ON_CLICK, VIDEO_TRACKERS, CUSTOM_SELECTOR};
    }

    private ResponseHeader(String str, int i, String key) {
        super(str, i);
        this.key = key;
    }

    public String getKey() {
        return this.key;
    }
}
