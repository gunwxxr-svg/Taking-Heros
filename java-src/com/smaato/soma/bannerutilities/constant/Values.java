package com.smaato.soma.bannerutilities.constant;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class Values {
    public static final String ADSPACE = "adspace";
    public static final String ANDROID_PLATFORM_NAME = "android";
    public static final String API_KEY = "apikey";
    public static final String API_VER = "apiversion";
    public static String AVR_URL = null;
    public static final int BANNER_TIMEOUT_DELAY = 7500;
    public static final String BLACKBERRY_PLATFORM_NAME = "blackberry";
    public static final String BUNDLE_ID = "bundleid";
    public static final String COUNTRY = "US";
    public static final int DEFAULT_AUTO_RELOAD = 60;
    public static final int DP_50 = 50;
    public static final String EMPTY = "";
    public static final String FORMAT_VIDEO = "video";
    public static final String GET = "GET";
    public static final int INTERSTITIAL_TIMEOUT_DELAY = 9000;
    public static final String KINDLE_PLATFORM_NAME = "kindle";
    public static final int LANDING_PAGE_ERROR_AUTO_CLOSE_DELAY_IN_MS = 3000;
    public static final String LANDING_PAGE_ERROR_HTML = "<html><head><title>Page not available</title></head><body bgcolor='#FFFFFF' style='height:100%;width:100%'><h2>Page not available</h2>Closing in <span id='seconds'>3</span> seconds...<script>var timeout = 3;setInterval(function(){if (timeout > 0){document.getElementById('seconds').innerText = '' + (--timeout);}}, 1000);</script></body></html>";
    public static final String LANGUAGE = "en";
    public static final int MAX_AUTO_RELOAD = 600;
    public static final int MAX_RELOAD_ATTEMPT = 10;
    public static final String MEDIATION_ADMOB = "AdMob_CSM";
    public static final String MEDIATION_AGENT = "Smaato";
    public static final String MEDIATION_FB = "Facebook_CSM";
    public static final String MEDIATION_HEIGHT = "CUSTOM_HEIGHT";
    public static final String MEDIATION_IAD = "iAd_CSM";
    public static final String MEDIATION_MILLENIAL = "MillennialMedia_CSM";
    public static final String MEDIATION_MOPUB = "MoPub_CSM";
    public static final String MEDIATION_VERSION = "2";
    public static final String MEDIATION_WIDTH = "CUSTOM_WIDTH";
    public static final int MESSAGE_CLOSE = 102;
    public static final int MESSAGE_EXPAND = 101;
    public static final int MESSAGE_GP_RUNNING = 107;
    public static final int MESSAGE_HIDE = 105;
    public static final int MESSAGE_LEGACYEXPAND = 106;
    public static final int MESSAGE_OPEN = 108;
    public static final int MESSAGE_RESIZE = 103;
    public static final int MESSAGE_SHOW = 104;
    public static final int MIN_AUTO_RELOAD = 10;
    public static final String MOAT_PARTNER_ID = "smaatoinappdisplay335120528678";
    public static final String MOAT_PARTNER_ID_VIDEO = "smaatonativevideo767348721735";
    public static final String NATIVE_VERSION = "1";
    public static final int NETWORK_TIMEOUT = 15000;
    public static final String ORIGINAL_URL = "originalurl";
    public static String PINGBACK_REPORTING_URL = null;
    public static final String PLATFORM = "platform";
    public static final String POST = "POST";
    public static final String PUB = "publisher";
    public static final String REPORTING_MAIL = "adqualitysupport@smaato.com";
    public static final String REPORTING_SUBJECT = "Ad Report";
    public static final String REPORTING_TEXT = "I'm reporting this ad for the following reason: @REASON. Thanks for taking care. \nPlease find all info below : \n";
    public static final String SCI = "sci";
    public static final String SCI_HEAD = "SCI";
    public static final String SDK_VER = "sdkversion";
    public static final String SDK_VERSION_CODE = "8-0-1";
    public static final long SDK_VERSION_CODE_INT = 0;
    public static final int SECONDS_TO_MILLSECONDS = 1000;
    public static final String SESSION_ID = "sessionid";
    public static final int SOMA_API_VER = 503;
    public static final String SOMA_SDK_VERSION = "sdkandroid_8-0-1";
    public static final String TS = "timestamp";
    public static final String TYPE = "type";
    public static final String USER_AGENT = "User-Agent";
    public static final String VAST_VERSION = "4";
    public static final String VIDEO_TYPE_INTERSTITIAL = "interstitial";
    public static final String VIDEO_TYPE_REWARDED = "rewarded";
    public static final String VID_CACHE_FAIL = "SOMAAdViolationVideoCacheFailed";
    public static final String VIOLATED_URL = "violatedurl";

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/bannerutilities/constant/Values;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/bannerutilities/constant/Values;-><clinit>()V");
            safedk_Values_clinit_2d2db44d327d1f55da63198772780d0f();
            startTimeStats.stopMeasure("Lcom/smaato/soma/bannerutilities/constant/Values;-><clinit>()V");
        }
    }

    static void safedk_Values_clinit_2d2db44d327d1f55da63198772780d0f() {
        SDK_VERSION_CODE_INT = Integer.parseInt(SDK_VERSION_CODE.replaceAll("-", ""));
        AVR_URL = "https://cw22.smaato.net/report2?";
        PINGBACK_REPORTING_URL = "https://impact.smaato.net/pingback.php";
    }

    private Values() {
    }
}
