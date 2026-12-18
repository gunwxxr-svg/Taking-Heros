package com.outfit7.funnetworks.grid;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebView;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.agegate.AgeGateInfo;
import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.consent.ConsentTool;
import com.outfit7.funnetworks.exceptions.NonFatalReporting;
import com.outfit7.funnetworks.ui.obstructions.DisplayObstructionsHelper;
import com.outfit7.funnetworks.util.CountryManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.safedk.android.analytics.brandsafety.creatives.b.c;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GridManager {
    public static final String BQ_EVENT_GID_PROMO_NEWS = "promo-news";
    public static final String CANCEL_SUBSCRIPTION_KEY = "sTC";
    public static final String CLIMBER_PRICES = "climberPrices";
    public static final String COUNTRY_CODE_USER_OVERRIDE = "ccUserOverride";
    public static final String COUTRY_CODE_OVERRIDE = "sCCO";
    public static final String ERROR_REPORT = "cR";
    public static final String EXTERNAL_GAMES = "externalGames";
    public static final String FB_USER_DATA = "uD";
    public static final String FB_USER_DATA_AGE_GATE_GENDER = "aGG";
    public static final String FB_USER_DATA_AGE_GATE_YEAR_OF_BIRTH = "aGBY";
    public static final String FB_USER_DATA_AGE_RANGE = "aR";
    public static final String FB_USER_DATA_GENDER = "g";
    public static final String FILE_JSON_RESPONSE = "jsonResponse";
    public static final String FILE_JSON_RESPONSE_UNITY = "jsonResponseUnity";
    public static final long GRID_CHECK_INTERVAL_MILLIS = 86400000;
    public static final long GRID_SHOW_INTERVAL_MILLIS = 64800000;
    public static final String GROOVERACER_BUNDLE = "bundleOffers";
    public static final String GROOVERACER_PACKS_ON_SALE = "packsOnSale";
    private static final String IAPU_PACKS = "iapuPacks";
    public static final String JIGTY_URL = "jigtyUrl";
    public static final String JSON_ACTIVE_EVENT_GROUPS = "activeEventGroups";
    public static final String JSON_ADDON_ADDITIONAL_BACKGROUNDS = "additionalBackgrounds";
    public static final String JSON_ADDON_CATEGORY_LIST = "grid.addOnCategoryList";
    public static final String JSON_ADDON_DLBASEURL = "dlBaseUrl";
    public static final String JSON_ADDON_LIMIT = "addonLimit";
    public static final String JSON_ADDON_LIST = "grid.addOnList";
    public static final String JSON_ADDON_SHOW_CATEGORIES = "storeInventory.showCategories";
    public static final String JSON_ADDON_WITHDRAWN_LIST = "addonWithdrawnList";
    public static final String JSON_AGE_OPT_IN = "adsAgeGateOptIn";
    public static final String JSON_AGE_SCREEN = "ageScreen";
    public static final String JSON_AGE_SCREEN_RECORDING = "asrEnabled";
    public static final String JSON_APPBASE_URL_OVERRIDE_PREF = "appbaseUrlOverride";
    public static final String JSON_BALANCE_AND_STOCK = "balanceAndStock";
    public static final String JSON_DEVICE_INFO = "dI";
    public static final String JSON_DISPLAY_OBSTRUCTIONS_INFO = "dOI";
    public static final String JSON_EVENTS_URL_OVERRIDE_PREF = "eventsUrlOverride";
    public static final String JSON_GA_sRGA = "sRGA";
    public static final String JSON_IMAGE_SHARING_LIST = "androidImageShare";
    public static final String JSON_INFO_SHOP_URL = "infoShopUrl";
    public static final String JSON_INFO_WEBSITE_URL = "infoWebsiteUrl";
    public static final String JSON_INVITE_SHARING_LIST = "androidInviteShare";
    public static final String JSON_LINK_SHARING_LIST = "androidLinkShare";
    public static final String JSON_MESSENGERBASE_URL_OVERRIDE_PREF = "messengerbaseUrlOverride";
    public static final String JSON_NEW_LIST = "newList";
    public static final String JSON_PROMO_VIDEOS = "promoVideos";
    public static final String JSON_PUZZLE_BASE_URL = "postcardsBaseUrl";
    public static final String JSON_REPORTING_ID = "reportingId";
    public static final String JSON_SONGS_STORES = "songsStores";
    public static final String JSON_TOILET_PAPER_TEXTURE_LINK = "tissueBackgroundUrl";
    public static final String JSON_TOP_LIST = "topList";
    private static final String JSON_USE_APP_CIRCLE = "useAppCircle";
    public static final String JSON_VIDEO_LIST = "videoLists";
    public static final String JSON_VIDEO_SENDING_LIST = "androidVideoSend";
    public static final String JSON_VIDEO_SHARING_LIST = "androidVideoShare";
    public static final String JSON_WHEEL_REWARD_NORMAL = "wheelRewardNormal";
    public static final String JSON_WHEEL_REWARD_PUSH = "wheelRewardPush";
    public static final String NATIVE_AD_LABEL = "nAALE";

    @Deprecated
    public static final String PREFS = "prefs";
    public static final String PREFS_FB = "FB_SHARED_PREFS_01";
    public static final String PREFS_JSON_GTS = "gts";
    public static final String PREFS_PUZZLE = "prefs_puzzle";
    public static final String PREFS_VIDEO_GALLERY_BADGE_SHOWN_TIMESTAMP = "videoGalleryBadgeShownTimestamp";
    public static final String PREFS_VIDEO_LIST_TIMESTAMP = "prefs_vgTs";
    public static final String PREFS_WHEEL = "prefs_wheel";
    public static final String PRIVACY_POLICY_URL = "pPU";
    public static final String PUZZLES_BUNDLE_PACKS = "bundleSpecialOffers";
    public static final String PUZZLES_DOWNLOAD_BASE_URL = "puzzlesDownloadBaseUrl";
    public static final String PUZZLES_PACKS = "puzzlesPacks";
    public static final String REWARD_TARGET_GAMES = "rewardTargetGames";
    private static JSONObject SDLjson = null;
    public static final String SEND_ANR_REPORT_ENABLED = "aNRE";
    public static final String SEND_ERROR_REPORT_ENABLED = "eE";
    public static final String SEND_NON_FATAL_REPORT_ENABLED = "nFTE";
    public static final String SHARING_PROMO_TEXT = "sharingPromoText";
    public static final String SWAMPATTACK_ABTESTGROUP = "lRC";
    public static final String SWAMPATTACK_BASE_MULTIPLAYER_DIFFICULTY = "bMD";
    public static final String SWAMPATTACK_CANCEL_DOWNLOAD_AVAILABLE = "cDAv";
    public static final String SWAMPATTACK_CDN_DOWNLOAD_ALL = "cDA";
    public static final String SWAMPATTACK_DOWNLOAD_CONTENT_INDEX = "dCI";
    public static final String SWAMPATTACK_IAPENABLED = "iD";
    public static final String SWAMPATTACK_MAX_REWARDED_ADS = "maxRewardedAds";
    public static final String SWAMPATTACK_MIN_STEP_FOR_MULTIPLAYER = "mSFM";
    public static final String SWAMPATTACK_REWARDED_ADS_TIME_FRAME_IN_SEC = "rewardedAdsTimeFrameInSec";
    public static final String SWAMPATTACK_SPECIAL_OFFERS = "specialOffers";
    public static final String SWAMPATTACK_UPSELL = "iUE";
    public static final String TAG_GRID = "Grid";
    public static final String UDID_HASH = "uH";
    public static final String USER_COUNTRY_CODE = "cC";
    private static boolean china = false;
    public static final String eventsFallback = "/rest/data/1/events";
    private static boolean gridSuccess;
    private static ArrayList<String> hpl;
    private static ArrayList<String> hplCN;
    private static String hplList;
    private static ArrayList<String> hplROW;
    public static int vc;
    protected final Activity activity;
    protected AdProvidersCallback adProvidersCallback;
    protected final int gridButtonId;
    private ExecutorService gridFetchPool = Executors.newFixedThreadPool(1);
    public final GridSetup gridSetup;
    private final AgeGateInfo mAgeGateInfo;
    private OnGridDownloadedCallback onGridDownloadedCallback;
    private OnGridErrorCallback onGridErrorCallback;
    private OnGridReadyCallback onGridReadyCallback;
    private OnVideoGalleryReadyCallback onVideoGalleryReadyCallback;
    protected VideoAdProvidersCallback videoAdProvidersCallback;
    public static final String TAG = GridManager.class.getSimpleName();
    public static long gridCheckIntervalMillisDebug = 60000;
    protected static String[] gridPutStringParams = {TalkingFriendsApplication.PREF_PROMO_VIDEO_TEXT, "sendFbFormat", "sendSmsFormat", "renrenPageId", "assetsURLPrefix", "iapFreeOffersCount", "reportingId"};
    protected static String[] gridPutStringParamsApps = {"pnp"};
    public static final String PREFS_VIDEO_GALLERY_BADGE = "videoGalleryBadge";
    public static final String PREFS_VIDEO_GALLERY_BADGE_TIMESTAMP = "videoGalleryBadgeTimestamp";
    public static final String JSON_REWARDED_PUSH_REQUEST = "rewardedPushRequest";
    protected static String[] gridPutStringContainsRemoveParams = {TalkingFriendsApplication.PREF_SUBSCRIPTION_EMAIL, "subscribed", "musicVideoName", "musicVideoTitle", "subscribedPush", "videoGalleryMaxAge", PREFS_VIDEO_GALLERY_BADGE, PREFS_VIDEO_GALLERY_BADGE_TIMESTAMP, JSON_REWARDED_PUSH_REQUEST, "generatedUdid", "generatedUid", "videoButtonBadge"};
    public static final String PREFS_VIDEO_GALLERY_REDIRECT_URL = "videoGalleryRedirectUrl";
    public static final String PREFS_VIDEO_GALLERY_REDIRECT_URL_CHILD_UNSAFE = "vGRUCS";
    protected static String[] gridPutStringContainsRemoveParamsApps2 = {TalkingFriendsApplication.PREF_ABOUT_FB_URL, TalkingFriendsApplication.PREF_ABOUT_TWITTER_URL, TalkingFriendsApplication.PREF_PROMO_VIDEO_URL, "promoVideoClickUrl", "promoVideoImpressionUrl", "fblIAP", "gridHtmlUrl", "musicVideoBuyUrl", "musicVideoFullVersionUrl", "musicVideoUrl", "musicVideoBuyLabel", "reportingUrl", "rateAppUrl", "videoGalleryHtmlUrl", "buttonShopUrl", PREFS_VIDEO_GALLERY_REDIRECT_URL, PREFS_VIDEO_GALLERY_REDIRECT_URL_CHILD_UNSAFE};
    private static BigQueryTracker bqTracker = null;
    private static Long gts = null;
    private static boolean isDownloading = false;
    private static JSONObject customPostJSON = new JSONObject();
    private static String adJsonString = null;
    private static String extJsonString = null;
    private static String iapuPacksJsonString = null;
    private static String cdnItemsConfigurationJsonString = null;
    private static String updateBanner = null;
    private static String interstitialTimeout = null;
    private static String rewardedClipsCaps = null;
    private static long mStartupTime = 0;
    public static String oldId = "default";
    private static ExecutorService periodicAdListFetchPool = Executors.newFixedThreadPool(1);

    /* JADX INFO: loaded from: classes4.dex */
    public interface AdProvidersCallback {
        void setupAdProviders(String str, boolean z);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class JSONResponse implements NonObfuscatable {
        public Ad ad = new Ad();

        /* JADX INFO: loaded from: classes.dex */
        public static class Ad implements NonObfuscatable {
            public String adListDownloadUrl;
            public float adProvidersRefreshInMinutes = 60.0f;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface OnGridDownloadedCallback {
        void loadingStarted();

        void onGridDownloaded(boolean z, boolean z2);
    }

    public interface OnGridErrorCallback {
        void onGridError(String str);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface OnGridReadyCallback {
        void onGridReady();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnVideoGalleryReadyCallback {
        void onVideoGalleryReady();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class PeriodicAdResponse implements NonObfuscatable {
        public List<String> adProviderPriority = new ArrayList();
        public List<String> fullPageAdProviders = new ArrayList();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface VideoAdProvidersCallback {
        void setupVideoAdProviders(String str, boolean z);
    }

    public static String getAdJsonString(Context context) {
        if (adJsonString == null) {
            SharedPreferences settings = context.getSharedPreferences("prefs", 0);
            adJsonString = settings.getString("adJsonString", null);
        }
        return adJsonString;
    }

    public static String getExtJsonString(Context context) {
        if (extJsonString == null) {
            SharedPreferences settings = context.getSharedPreferences("prefs", 0);
            extJsonString = settings.getString("extJsonString", null);
        }
        return extJsonString;
    }

    public static String getIapuPacks(Context context) {
        if (iapuPacksJsonString == null) {
            SharedPreferences settings = context.getSharedPreferences("prefs", 0);
            iapuPacksJsonString = settings.getString(IAPU_PACKS, null);
        }
        return iapuPacksJsonString;
    }

    public static String getCdnItemsConfigurationJsonString(Context context) {
        if (cdnItemsConfigurationJsonString == null) {
            SharedPreferences settings = context.getSharedPreferences("prefs", 0);
            cdnItemsConfigurationJsonString = settings.getString("cdnItemsConfigurationJsonString", null);
        }
        return cdnItemsConfigurationJsonString;
    }

    public static String getUpdateBanner() {
        return updateBanner;
    }

    public GridManager(Activity activity, int gridButtonId, long startupTime) {
        this.activity = activity;
        this.gridButtonId = gridButtonId;
        mStartupTime = startupTime;
        this.gridSetup = new GridSetup(this);
        if (Build.VERSION.SDK_INT >= 19) {
            ApplicationInfo applicationInfo = activity.getApplicationInfo();
            int i = applicationInfo.flags & 2;
            applicationInfo.flags = i;
            if (i != 0) {
                try {
                    WebView.setWebContentsDebuggingEnabled(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        this.mAgeGateInfo = new AgeGateInfo(activity);
        hpl = new ArrayList<>();
        hplCN = new ArrayList<>();
        hplROW = new ArrayList<>();
        hplCN.add(0, "https://apps2-hk.outfit7.com");
        hplCN.add(1, "https://apps2.outfit7.com");
        hplCN.add(2, "https://apps.outfit7.com");
        hplROW.add(0, "https://apps.outfit7.com");
        hplROW.add(1, "https://apps2.outfit7.com");
        vc = Util.getVersionCode(activity);
        china = Locale.getDefault().getLanguage().startsWith("zh");
    }

    public void gridCheck(boolean gotPushNotification) {
        gridCheck(gotPushNotification, null, false);
    }

    public void gridCheck(boolean gotPushNotification, String pid, boolean force) {
        this.gridSetup.checkGrid(gotPushNotification, pid, force);
    }

    public boolean isAgeGateEnabled() {
        return this.mAgeGateInfo.canPassAge();
    }

    public AgeGateInfo getAgeGateInfo() {
        return this.mAgeGateInfo;
    }

    public GridManager setAdProvidersCallback(AdProvidersCallback adProvidersCallback) {
        this.adProvidersCallback = adProvidersCallback;
        return this;
    }

    public GridManager setVideoAdProvidersCallback(VideoAdProvidersCallback videoAdProvidersCallback) {
        this.videoAdProvidersCallback = videoAdProvidersCallback;
        return this;
    }

    public static void setupAdProviders(AdProvidersCallback adProvidersCallback, Context activity, boolean shouldReset) {
        if (adProvidersCallback != null) {
            SharedPreferences settings = activity.getSharedPreferences("prefs", 0);
            String adProviderPriority = settings.getString("adProviderPriority", null);
            adProvidersCallback.setupAdProviders(adProviderPriority, shouldReset);
        }
    }

    public static void setupVideoAdProviders(VideoAdProvidersCallback videoAdProvidersCallback, Context activity, boolean shouldReset) {
        if (videoAdProvidersCallback != null) {
            SharedPreferences settings = activity.getSharedPreferences("prefs", 0);
            String videoAdProviders = settings.getString("videoAdProviders", null);
            videoAdProvidersCallback.setupVideoAdProviders(videoAdProviders, shouldReset);
        }
    }

    public void setupGrid(final boolean gotPushNotification, final String pid) {
        try {
            setupAdProviders(this.adProvidersCallback, this.activity, false);
            this.gridFetchPool.execute(new Runnable() { // from class: com.outfit7.funnetworks.grid.GridManager.1
                @Override // java.lang.Runnable
                public void run() {
                    Runnable afterDownload = new Runnable() { // from class: com.outfit7.funnetworks.grid.GridManager.1.1
                        private int run;

                        @Override // java.lang.Runnable
                        public void run() {
                            int i = this.run;
                            this.run = i + 1;
                            if (i == 0) {
                                GridManager.this.gridSetup.downloadFinished();
                            }
                        }
                    };
                    try {
                        GridManager.this.downloadGridDataAsynch(gotPushNotification, pid, afterDownload);
                    } finally {
                        afterDownload.run();
                    }
                }
            });
        } catch (Exception e) {
            Logger.error(TAG, "", (Throwable) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadGridDataAsynch(boolean gotPushNotification, String pid, Runnable afterDownload) {
        int iterations = 0;
        do {
            try {
                boolean again = downloadGridData(this.adProvidersCallback, this.videoAdProvidersCallback, this.gridSetup, this.onGridDownloadedCallback, this.onGridErrorCallback, this.activity, gotPushNotification, pid, 0, afterDownload);
                if (!again) {
                    break;
                } else {
                    iterations++;
                }
            } catch (Exception e) {
            }
        } while (iterations < 5);
        if (this.onVideoGalleryReadyCallback != null) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.funnetworks.grid.GridManager.2
                @Override // java.lang.Runnable
                public void run() {
                    GridManager.this.onVideoGalleryReadyCallback.onVideoGalleryReady();
                }
            });
        }
        if (AgeGateInfo.getAgeGateState(this.activity) == AgeGateState.AGE_GATE_PASSED || AgeGateInfo.getAgeGateState(this.activity) == AgeGateState.AGE_GATE_FAILED || AgeGateInfo.getAgeGateState(this.activity) == AgeGateState.AGE_GATE_GRID_LIMIT_PENDING) {
            Logger.debug(TAG, "Updating Age gate from grid");
            this.mAgeGateInfo.verifyAgeGateStateFromGrid(this.activity, bqTracker);
        }
    }

    private static int getYearOfBirth(Activity activity) {
        if (!AgeGateInfo.getStoredAgeGatePassed(activity)) {
            Logger.debug("==077==", "Age gate not passed");
            return -1;
        }
        int yob = FunNetworks.getAgeGateYearOfBirth(activity);
        Logger.debug("==077==", "yob = %s", (Object) Integer.valueOf(yob));
        if (yob < 0) {
            Logger.debug("==077==", "Year of birth unknown");
            return -1;
        }
        return yob;
    }

    private static int getAgeGateGender(Activity activity) {
        SharedPreferences settings = activity.getSharedPreferences("com.outfit7.agegate", 0);
        return settings.getInt("ageGateGender", -1);
    }

    public static boolean downloadGridData(AdProvidersCallback adProvidersCallback, VideoAdProvidersCallback videoAdProvidersCallback, GridSetup gridSetup, final OnGridDownloadedCallback onGridDownloadedCallback, final OnGridErrorCallback onGridErrorCallback, final Activity activity, final boolean gotPushNotification, String pid, int retry, Runnable afterDownload) {
        String eventsUrl;
        String appBaseUrl;
        String messengerbaseUrl;
        String url;
        boolean isUidAvailable = FunNetworks.isUidAvailable();
        Logger.debug(TAG, "downloadGridData; uid exists: %s", (Object) Boolean.valueOf(isUidAvailable));
        if (!isUidAvailable) {
            Logger.debug(TAG, "Not fetching grid yet; uid null");
            return false;
        }
        boolean again = false;
        isDownloading = true;
        if (onGridDownloadedCallback != null) {
            onGridDownloadedCallback.loadingStarted();
        }
        List<String> imgsToDownload = new LinkedList<>();
        SharedPreferences settings = activity.getSharedPreferences("prefs", 0);
        JSONObject postJSON = new JSONObject();
        try {
            JSONObject postJSON2 = new JSONObject(customPostJSON.toString());
            try {
                postJSON2.put("iAs", Util.getIasJSONArray(activity));
                postJSON2.put("aMR", Util.getReferrer(activity));
                postJSON = postJSON2;
            } catch (Exception e) {
                e = e;
                postJSON = postJSON2;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
        }
        JSONObject userData = new JSONObject();
        if (AgeGateInfo.getStoredAgeGatePassed(activity)) {
            SharedPreferences settingsFb = activity.getSharedPreferences(PREFS_FB, 0);
            try {
                int yob = getYearOfBirth(activity);
                if (yob >= 0) {
                    userData.put(FB_USER_DATA_AGE_GATE_YEAR_OF_BIRTH, yob);
                }
                int gender = getAgeGateGender(activity);
                if (gender > -1) {
                    userData.put(FB_USER_DATA_AGE_GATE_GENDER, gender);
                }
                String value = settingsFb.getString("g", "");
                if (value != null && value.length() > 0) {
                    userData.put("g", value);
                }
                String value2 = settingsFb.getString(FB_USER_DATA_AGE_RANGE, "");
                if (value2 != null && value2.length() > 0) {
                    userData.put(FB_USER_DATA_AGE_RANGE, value2);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        try {
            if (CountryManager.isCountryCodeOverrideEnabled(activity) && !TextUtils.isEmpty(CountryManager.getCountryCode(activity))) {
                userData.put(USER_COUNTRY_CODE, CountryManager.getCountryCode(activity));
            }
            if (userData.length() > 0) {
                postJSON.put(FB_USER_DATA, userData);
            }
        } catch (JSONException e4) {
            e4.printStackTrace();
        }
        String postBody = postJSON.toString();
        Logger.debug("==077==", "postBody = %s", (Object) postBody);
        Map<String, String> headers = new TreeMap<>();
        headers.put("Content-Type", "application/json");
        SharedPreferences.Editor preferencesEditor = settings.edit();
        boolean devel = FunNetworks.useDevelBeConfiguration();
        long newsTs = !devel ? settings.getLong("newsTs", 0L) : 0L;
        gridSuccess = false;
        boolean isOnline = Util.isOnline(activity);
        JSONObject json = null;
        Exception rememberException = null;
        StringBuilder err = new StringBuilder();
        Pair<String, String> oldIds = new Pair<>(Util.getUDID(activity, false), Util.getUDID(activity, true));
        long lastGridDownload = settings.getLong("lastGridDownload", 0L);
        String useApps = FunNetworks.getBaseUrl(activity);
        hplList = FunNetworks.getHplList(activity);
        if (FunNetworks.useDevelServer()) {
            hpl.clear();
            hpl.add(FunNetworks.DEVEL_HOST);
            Logger.debug(TAG_GRID, "Dev backend enabled");
            FunNetworks.setEventsUrl(activity, "be.outfit7.net/rest/data/1/events");
        } else {
            int newVersionCode = FunNetworks.getVC(activity);
            if (lastGridDownload == 0 && newVersionCode == 0) {
                Logger.debug(TAG_GRID, "First run");
                if (china) {
                    hpl.clear();
                    hpl = new ArrayList<>(hplCN);
                } else {
                    hpl.clear();
                    hpl = new ArrayList<>(hplROW);
                }
            } else if (vc == newVersionCode) {
                hplList = FunNetworks.getHplList(activity);
                if (!hplList.contains(",") && hplList.contains(FunNetworks.DEVEL_HOST)) {
                    hpl.clear();
                    if (china) {
                        hpl = new ArrayList<>(hplCN);
                        Logger.debug(TAG_GRID, "Dev BE turned off, using CN");
                    } else {
                        hpl = new ArrayList<>(hplROW);
                        Logger.debug(TAG_GRID, "Dev BE turned off, using ROW");
                    }
                } else {
                    Logger.debug(TAG_GRID, "App not updated, old grid: %s", (Object) hplList);
                    hpl.clear();
                    String[] a = hplList.split(",");
                    Collections.addAll(hpl, a);
                }
            } else {
                hpl.clear();
                hpl = new ArrayList<>(hplROW);
            }
        }
        for (int i = 0; i < hpl.size() * 2; i++) {
            Logger.debug(TAG_GRID, "hpl size: %s", (Object) Integer.valueOf(hpl.size()));
            int j = (int) Math.floor(i / 2);
            String hostProvider = hpl.get(j);
            try {
                url = FunNetworks.getGridUrl(lastGridDownload, newsTs, hostProvider, activity, gotPushNotification, false, pid);
                if (isOnline) {
                    try {
                        logPromoNewsBqEvent(activity, "data-download-start", null, hostProvider);
                    } catch (Exception e5) {
                        e = e5;
                        if (isOnline) {
                            String eid = e instanceof JSONException ? "data-parse-error" : "data-download-error";
                            String msg = e.toString();
                            logPromoNewsBqEvent(activity, eid, msg + getGridParseError(e), hostProvider, true, true, true);
                        }
                        HashMap<String, String> extra = new HashMap<>();
                        extra.put("grid_post_url", url);
                        extra.put("grid_post_body", postBody);
                        extra.put("grid_post_attempt_with", hpl.get(j));
                        NonFatalReporting.postNonFatalException(e, extra);
                    }
                }
                json = RESTClient.getJSONObject(url, postBody, RESTClient.RequestType.POST, FunNetworks.getUserAgent(), err, false, headers, true);
                FunNetworks.setBaseUrl(activity, hostProvider);
                useApps = hostProvider;
                FunNetworks.setVC(activity, vc);
                Logger.debug(TAG_GRID, "%s is selected", (Object) hostProvider);
                break;
            } catch (Exception e6) {
                e = e6;
                url = null;
            }
        }
        try {
            if (json == null) {
                throw new Exception("Grid could not be downloaded from GAE" + (0 != 0 ? ": " + rememberException.getMessage() : ""));
            }
            if (json.has(PREFS_JSON_GTS)) {
                long gts2 = json.getLong(PREFS_JSON_GTS);
                preferencesEditor.putLong(PREFS_JSON_GTS, gts2);
                setGts(Long.valueOf(gts2));
            }
            if (isOnline) {
                logPromoNewsBqEvent(activity, "data-download-ok", null, FunNetworks.getBaseUrl(activity), false, true, false);
            }
            gridSuccess = true;
            for (String string : gridPutStringParams) {
                putString(preferencesEditor, useApps, json, string, activity);
            }
            for (String string2 : gridPutStringParamsApps) {
                putString(preferencesEditor, useApps, json, string2, true, activity);
            }
            for (String string3 : gridPutStringContainsRemoveParams) {
                putStringContainsRemove(settings, preferencesEditor, useApps, json, string3, activity);
            }
            for (String string4 : gridPutStringContainsRemoveParamsApps2) {
                putStringContainsRemove(settings, preferencesEditor, useApps, json, string4, true, activity);
            }
            putStringContainsRemove(settings, preferencesEditor, useApps, json, "updateUrl", "updateUrl" + Util.getVersionCode(activity), true, activity);
            if (json.has("sDL")) {
                if (!FunNetworks.useDevelServer()) {
                    try {
                        Logger.debug(TAG_GRID, "Generating new hpl list");
                        SDLjson = json.getJSONObject("sDL");
                        JSONArray USjson = new JSONArray();
                        try {
                            USjson = SDLjson.getJSONArray("bUs");
                        } catch (JSONException e7) {
                            USjson.put(SDLjson.getString("bUs"));
                        }
                        if (USjson.length() != 0) {
                            hpl.clear();
                            hplList = "";
                            for (int i2 = 0; i2 < USjson.length(); i2++) {
                                hpl.add(i2, String.valueOf(USjson.get(i2)));
                            }
                            if (china) {
                                for (int i3 = 0; i3 < hplCN.size(); i3++) {
                                    if (!hpl.contains(hplCN.get(i3))) {
                                        hpl.add(hplCN.get(i3));
                                    }
                                }
                            } else {
                                for (int i4 = 0; i4 < hplROW.size(); i4++) {
                                    if (!hpl.contains(hplROW.get(i4))) {
                                        hpl.add(hplROW.get(i4));
                                    }
                                }
                            }
                        }
                    } catch (JSONException e8) {
                        Logger.debug(TAG, "hpl list error");
                        hpl.clear();
                        hpl = new ArrayList<>(hplROW);
                        e8.printStackTrace();
                    }
                }
                try {
                    if (SDLjson == null) {
                        SDLjson = json.getJSONObject("sDL");
                    }
                    if (SDLjson.has("eUs")) {
                        try {
                            JSONArray eventsUrlArray = SDLjson.getJSONArray("eUs");
                            eventsUrl = String.valueOf(eventsUrlArray.get(0));
                        } catch (JSONException e9) {
                            eventsUrl = SDLjson.getString("eUs");
                        }
                    } else if (FunNetworks.useDevelServer()) {
                        eventsUrl = "be.outfit7.net/rest/data/1/events";
                    } else {
                        eventsUrl = FunNetworks.getBaseUrl(activity) + eventsFallback;
                    }
                } catch (JSONException e10) {
                    Logger.debug(TAG, "events url override error");
                    eventsUrl = FunNetworks.getBaseUrl(activity) + eventsFallback;
                    e10.printStackTrace();
                }
                FunNetworks.setEventsUrl(activity, eventsUrl);
                try {
                    if (SDLjson == null) {
                        SDLjson = json.getJSONObject("sDL");
                    }
                    if (SDLjson.has("aBUs")) {
                        try {
                            JSONArray appBaseUrlArray = SDLjson.getJSONArray("aBUs");
                            appBaseUrl = String.valueOf(appBaseUrlArray.get(0));
                        } catch (JSONException e11) {
                            appBaseUrl = SDLjson.getString("aBUs");
                        }
                    } else {
                        appBaseUrl = FunNetworks.getBaseUrl(activity);
                    }
                } catch (JSONException e12) {
                    Logger.debug(TAG, "appbase url override error");
                    appBaseUrl = FunNetworks.getBaseUrl(activity);
                    e12.printStackTrace();
                }
                FunNetworks.setAppBaseUrl(activity, appBaseUrl);
                try {
                    if (SDLjson == null) {
                        SDLjson = json.getJSONObject("sDL");
                    }
                    if (SDLjson.has("mBUs")) {
                        try {
                            JSONArray messengerbaseUrlArray = SDLjson.getJSONArray("mBUs");
                            messengerbaseUrl = String.valueOf(messengerbaseUrlArray.get(0));
                        } catch (JSONException e13) {
                            messengerbaseUrl = SDLjson.getString("mBUs");
                        }
                    } else {
                        messengerbaseUrl = FunNetworks.getBaseUrl(activity);
                    }
                } catch (JSONException e14) {
                    Logger.debug(TAG, "messengerbus url override error");
                    messengerbaseUrl = FunNetworks.getBaseUrl(activity);
                    e14.printStackTrace();
                }
                FunNetworks.setMessengerBaseUrl(activity, messengerbaseUrl);
            } else if (china) {
                hpl = new ArrayList<>(hplCN);
            } else {
                hpl = new ArrayList<>(hplROW);
            }
            hplList = "";
            for (int i5 = 0; i5 < hpl.size(); i5++) {
                if (i5 == 0) {
                    hplList += hpl.get(i5);
                } else {
                    hplList += "," + hpl.get(i5);
                }
            }
            Logger.debug(TAG_GRID, "New hpl list: %s", (Object) hplList);
            FunNetworks.setHplList(activity, hplList);
            FunNetworks.setVC(activity, vc);
            String displayObstructionsInfoConfigJson = null;
            if (json.has(JSON_DEVICE_INFO)) {
                JSONObject deviceInfoJson = json.getJSONObject(JSON_DEVICE_INFO);
                if (deviceInfoJson.has(JSON_DISPLAY_OBSTRUCTIONS_INFO)) {
                    displayObstructionsInfoConfigJson = deviceInfoJson.getString(JSON_DISPLAY_OBSTRUCTIONS_INFO);
                }
            }
            if (displayObstructionsInfoConfigJson != null) {
                preferencesEditor.putString(DisplayObstructionsHelper.PREFS_DISPLAY_OBSTRUCTIONS_INFO_CONFIG_JSON, displayObstructionsInfoConfigJson);
            } else if (settings.contains(DisplayObstructionsHelper.PREFS_DISPLAY_OBSTRUCTIONS_INFO_CONFIG_JSON)) {
                preferencesEditor.remove(DisplayObstructionsHelper.PREFS_DISPLAY_OBSTRUCTIONS_INFO_CONFIG_JSON);
            }
            DisplayObstructionsHelper.initDisplayObstructionsOnRemoteConfigChange(activity, displayObstructionsInfoConfigJson);
            if (json.has("uAC")) {
                UserAcquisitionConfiguration.onReceiveNewGrid(json.getJSONObject("uAC"), activity.getApplicationContext());
            }
            if (json.has(UDID_HASH)) {
                preferencesEditor.putString(UDID_HASH, json.getString(UDID_HASH));
            } else {
                preferencesEditor.remove(UDID_HASH);
            }
            if (json.has("pC")) {
                JSONObject pCjson = json.getJSONObject("pC");
                if (pCjson.has(COUTRY_CODE_OVERRIDE)) {
                    preferencesEditor.putBoolean(COUTRY_CODE_OVERRIDE, pCjson.getBoolean(COUTRY_CODE_OVERRIDE));
                } else {
                    preferencesEditor.putBoolean(COUTRY_CODE_OVERRIDE, true);
                }
                if (pCjson.has("iGC")) {
                    ConsentGrid.onReceiveNewGrid(pCjson.getJSONObject("iGC"), activity.getApplicationContext());
                    ConsentTool.getInstance(activity.getApplicationContext()).onReceiveNewGrid();
                }
                if (pCjson.has(PRIVACY_POLICY_URL)) {
                    preferencesEditor.putString(PRIVACY_POLICY_URL, pCjson.getString(PRIVACY_POLICY_URL));
                }
            } else {
                preferencesEditor.putBoolean(COUTRY_CODE_OVERRIDE, true);
            }
            if (json.has(FB_USER_DATA)) {
                JSONObject uDjson = json.getJSONObject(FB_USER_DATA);
                if (uDjson.has(USER_COUNTRY_CODE)) {
                    preferencesEditor.putString(USER_COUNTRY_CODE, uDjson.getString(USER_COUNTRY_CODE));
                }
            }
            if (json.has("nextGridTs")) {
                try {
                    long nextGridTsLong = Long.parseLong(json.getString("nextGridTs"));
                    if (nextGridTsLong > System.currentTimeMillis() + 3600000) {
                        preferencesEditor.putString("nextGridTs", nextGridTsLong + "");
                    } else if (settings.contains("nextGridTs")) {
                        preferencesEditor.remove("nextGridTs");
                    }
                } catch (Exception e15) {
                    e15.printStackTrace();
                    if (settings.contains("nextGridTs")) {
                        preferencesEditor.remove("nextGridTs");
                    }
                }
            } else if (settings.contains("nextGridTs")) {
                preferencesEditor.remove("nextGridTs");
            }
            if (json.has("updateBanner")) {
                try {
                    JSONObject ub = json.getJSONObject("updateBanner");
                    updateBanner = ub.toString();
                } catch (Exception e16) {
                    updateBanner = null;
                }
            } else {
                updateBanner = null;
            }
            if (json.has("interstitialTimeout")) {
                try {
                    JSONObject it = json.getJSONObject("interstitialTimeout");
                    interstitialTimeout = it.toString();
                } catch (Exception e17) {
                    interstitialTimeout = null;
                }
            } else {
                interstitialTimeout = null;
            }
            if (json.has("updateTitle") && json.has("updateAction") && json.has("updateIcon")) {
                preferencesEditor.putString("updateTitle", json.getString("updateTitle"));
                preferencesEditor.putString("updateAction", json.getString("updateAction"));
                preferencesEditor.putString("updateIcon", json.getString("updateIcon"));
            } else {
                if (settings.contains("updateTitle")) {
                    preferencesEditor.remove("updateTitle");
                }
                if (settings.contains("updateAction")) {
                    preferencesEditor.remove("updateAction");
                }
                if (settings.contains("updateIcon")) {
                    preferencesEditor.remove("updateIcon");
                }
            }
            preferencesEditor.putString("oldExperimentId", settings.getString("experimentId", ""));
            if (json.has("ga")) {
                JSONObject json1 = json.getJSONObject("ga");
                putStringContainsRemove(settings, preferencesEditor, useApps, json1, "sampled", activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json1, "trackAll", activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json1, "experimentId", activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json1, "splitIndex", activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json1, JSON_GA_sRGA, activity);
            } else {
                if (settings.contains("sampled")) {
                    preferencesEditor.remove("sampled");
                }
                if (settings.contains("trackAll")) {
                    preferencesEditor.remove("trackAll");
                }
                if (settings.contains("experimentId")) {
                    preferencesEditor.remove("experimentId");
                }
                if (settings.contains("splitIndex")) {
                    preferencesEditor.remove("splitIndex");
                }
                if (settings.contains(JSON_GA_sRGA)) {
                    preferencesEditor.remove(JSON_GA_sRGA);
                }
            }
            if (json.has(AppleConstantsExtended.kEventSmsOpenedAd)) {
                JSONObject adjson = json.getJSONObject(AppleConstantsExtended.kEventSmsOpenedAd);
                adJsonString = adjson.toString();
                if (adJsonString != null) {
                    preferencesEditor.putString("adJsonString", adJsonString);
                }
                if (adjson.has("o7Interstitials")) {
                    JSONArray o7Interstitials = RESTClient.JSONArrayOrJSONObjectToJSONArray(adjson, "o7Interstitials");
                    preferencesEditor.putString("o7Interstitials", o7Interstitials.toString());
                } else if (settings.contains("o7Interstitials")) {
                    preferencesEditor.remove("o7Interstitials");
                }
                if (interstitialTimeout == null && adjson.has("adDelayFirstInterstitialCallSec")) {
                    try {
                        interstitialTimeout = "" + adjson.getInt("adDelayFirstInterstitialCallSec");
                    } catch (Exception e18) {
                        interstitialTimeout = null;
                    }
                }
                if (adjson.has("rewardedClipsCaps")) {
                    try {
                        JSONObject caps = adjson.getJSONObject("rewardedClipsCaps");
                        rewardedClipsCaps = caps.toString();
                    } catch (Exception e19) {
                        rewardedClipsCaps = null;
                    }
                } else {
                    rewardedClipsCaps = null;
                }
            } else {
                if (settings.contains("o7Interstitials")) {
                    preferencesEditor.remove("o7Interstitials");
                }
                if (settings.contains("adJsonString")) {
                    preferencesEditor.remove("adJsonString");
                }
            }
            if (json.has(AppleConstantsExtended.kEventSmsOpenedNews)) {
                JSONObject json2 = json.getJSONObject(AppleConstantsExtended.kEventSmsOpenedNews);
                Logger.warning(TAG, "Got news JSON: %s", (Object) json2);
                putStringContainsRemove(settings, preferencesEditor, useApps, json2, "fullScreenNewsHtmlUrl", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json2, "newsId", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json2, "closeUrl", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json2, "appId", activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json2, "url", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json2, c.d, true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json2, "impUrl", true, activity);
                try {
                    preferencesEditor.putString("requiredConnectivity", json2.getString("requiredConnectivity"));
                } catch (Exception e20) {
                    preferencesEditor.putString("requiredConnectivity", "none");
                }
                preferencesEditor.putLong("timestamp", json2.getLong("timestamp"));
                preferencesEditor.putBoolean("shown", false);
                preferencesEditor.putLong("newsDownloaded", System.currentTimeMillis());
            } else {
                Logger.warning(TAG, "Did not get news JSON!");
            }
            if (settings.contains("gridPage")) {
                preferencesEditor.remove("gridPage");
            }
            if (json.has("eAs")) {
                JSONArray eAs = new JSONArray();
                JSONArray eAsjson = RESTClient.JSONArrayOrJSONObjectToJSONArray(json, "eAs");
                for (int i6 = 0; i6 < eAsjson.length(); i6++) {
                    try {
                        JSONObject eAsobj = eAsjson.getJSONObject(i6);
                        String id = eAsobj.getString("id");
                        eAs.put(id);
                    } catch (Exception e21) {
                        e21.printStackTrace();
                    }
                }
                preferencesEditor.putString("eAs", eAs.toString());
            } else if (settings.contains("eAs")) {
                preferencesEditor.remove("eAs");
            }
            if (json.has("nUB")) {
                JSONObject nUB = json.getJSONObject("nUB");
                putStringContainsRemove(settings, preferencesEditor, useApps, nUB, "id", "privacyUpdateVersion", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, nUB, "t", "privacyUpdateTitle", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, nUB, "u", "privacyUpdateUrl", true, activity);
            } else {
                if (settings.contains("privacyUpdateVersion")) {
                    preferencesEditor.remove("privacyUpdateVersion");
                }
                if (settings.contains("privacyUpdateTitle")) {
                    preferencesEditor.remove("privacyUpdateTitle");
                }
                if (settings.contains("privacyUpdateUrl")) {
                    preferencesEditor.remove("privacyUpdateUrl");
                }
            }
            if (json.has("grid")) {
                JSONObject json3 = json.getJSONObject("grid");
                Logger.warning(TAG, "Got new grid JSON: %s", (Object) json3);
                putStringContainsRemove(settings, preferencesEditor, useApps, json3, "fullScreenNewsHtmlUrl", "gridHtmlUrl", true, activity);
                if (json3.has(TJAdUnitConstants.String.BUTTONS)) {
                    JSONArray buttons = RESTClient.JSONArrayOrJSONObjectToJSONArray(json3, TJAdUnitConstants.String.BUTTONS);
                    preferencesEditor.putString(TJAdUnitConstants.String.BUTTONS, buttons.toString());
                    for (int b = 0; b < buttons.length(); b++) {
                        imgsToDownload.add(FunNetworks.replaceApps2Maybe(buttons.getString(b).replace("60.png", activity.getString(R.string.grid_button_size) + ".png"), useApps, activity));
                    }
                } else if (settings.contains(TJAdUnitConstants.String.BUTTONS)) {
                    preferencesEditor.remove(TJAdUnitConstants.String.BUTTONS);
                }
                preferencesEditor.putLong("gridTs", json3.getLong("timestamp"));
                preferencesEditor.putBoolean("gridCloseAfterClick", json3.optBoolean("closeAfterClick", true));
                if (json3.has("bP")) {
                    preferencesEditor.putString("bP", json3.getString("bP"));
                } else if (settings.contains("bP")) {
                    preferencesEditor.remove("bP");
                }
            } else {
                Logger.warning(TAG, "Did not get new grid JSON!");
                if (settings.contains(TJAdUnitConstants.String.BUTTONS)) {
                    preferencesEditor.remove(TJAdUnitConstants.String.BUTTONS);
                }
            }
            if (json.has("adProviderPriority")) {
                String adProviderPriority = RESTClient.JSONArrayOrJSONObjectToJSONArray(json, "adProviderPriority").toString();
                preferencesEditor.putString("adProviderPriority", adProviderPriority);
            }
            if (json.has("videoAdProviders")) {
                String videoAdProviders = RESTClient.JSONArrayOrJSONObjectToJSONArray(json, "videoAdProviders").toString();
                preferencesEditor.putString("videoAdProviders", videoAdProviders);
            }
            if (json.has(JSON_USE_APP_CIRCLE)) {
                preferencesEditor.putBoolean(JSON_USE_APP_CIRCLE, json.getBoolean(JSON_USE_APP_CIRCLE));
            } else if (settings.contains(JSON_USE_APP_CIRCLE)) {
                preferencesEditor.remove(JSON_USE_APP_CIRCLE);
            }
            if (json.has(IAPU_PACKS)) {
                String iapuPacks = RESTClient.JSONArrayOrJSONObjectToJSONArray(json, IAPU_PACKS).toString();
                iapuPacksJsonString = iapuPacks;
                String iapuPacksH = Util.SHA1(iapuPacks + Util.getUDID(activity, false));
                preferencesEditor.putString(IAPU_PACKS, iapuPacks);
                preferencesEditor.putString("iapuPacksH", iapuPacksH);
            } else if (settings.contains(IAPU_PACKS)) {
                preferencesEditor.remove(IAPU_PACKS);
            }
            if (json.has(JSON_SONGS_STORES)) {
                try {
                    preferencesEditor.putString(JSON_SONGS_STORES, RESTClient.JSONArrayOrJSONObjectToJSONArray(json, JSON_SONGS_STORES).toString());
                } catch (Exception e22) {
                    e22.printStackTrace();
                }
            }
            if (json.has("storeInventory")) {
                try {
                    JSONObject storeInventory = json.getJSONObject("storeInventory");
                    String dlBaseUrl = storeInventory.getString(JSON_ADDON_DLBASEURL);
                    preferencesEditor.putString(JSON_ADDON_DLBASEURL, dlBaseUrl);
                    preferencesEditor.putInt(JSON_ADDON_LIMIT, storeInventory.getInt("addOnNumberLimit"));
                    if (storeInventory.has("withdrawnAddOnIds")) {
                        preferencesEditor.putString(JSON_ADDON_WITHDRAWN_LIST, RESTClient.JSONArrayOrJSONObjectToJSONArray(storeInventory, "withdrawnAddOnIds").toString());
                    }
                    if (storeInventory.has(JSON_ADDON_ADDITIONAL_BACKGROUNDS)) {
                        preferencesEditor.putString(JSON_ADDON_ADDITIONAL_BACKGROUNDS, RESTClient.JSONArrayOrJSONObjectToJSONArray(storeInventory, JSON_ADDON_ADDITIONAL_BACKGROUNDS).toString());
                    }
                    if (storeInventory.has(JSON_BALANCE_AND_STOCK)) {
                        preferencesEditor.putString(JSON_BALANCE_AND_STOCK, storeInventory.getJSONObject(JSON_BALANCE_AND_STOCK).toString());
                    }
                    if (storeInventory.has("categories")) {
                        JSONArray catsArr = RESTClient.JSONArrayOrJSONObjectToJSONArray(storeInventory, "categories");
                        preferencesEditor.putString(JSON_ADDON_CATEGORY_LIST, catsArr.toString());
                    }
                    if (storeInventory.has("addOns")) {
                        String addOnsStr = RESTClient.JSONArrayOrJSONObjectToJSONArray(storeInventory, "addOns").toString();
                        String addOnsStrH = Util.SHA1(addOnsStr + Util.getUDID(activity, false));
                        Util.storeData(activity, JSON_ADDON_LIST, addOnsStr);
                        Util.storeData(activity, "grid.addOnListH", addOnsStrH);
                    }
                    if (storeInventory.has("showCategories")) {
                        preferencesEditor.putBoolean(JSON_ADDON_SHOW_CATEGORIES, storeInventory.getBoolean("showCategories"));
                    }
                } catch (Exception e23) {
                    e23.printStackTrace();
                }
            }
            if (json.has("cIsCs")) {
                JSONArray cIsCs = RESTClient.JSONArrayOrJSONObjectToJSONArray(json, "cIsCs");
                cdnItemsConfigurationJsonString = cIsCs.toString();
                preferencesEditor.putString("cdnItemsConfigurationJsonString", cdnItemsConfigurationJsonString);
            } else if (settings.contains("cdnItemsConfigurationJsonString")) {
                preferencesEditor.remove("cdnItemsConfigurationJsonString");
            }
            if (json.has("ext")) {
                JSONObject ext = json.getJSONObject("ext");
                extJsonString = ext.toString();
                if (extJsonString != null) {
                    preferencesEditor.putString("extJsonString", extJsonString);
                }
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, "infoBuyUrl", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, "eFN", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, "sFN", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, "iFN", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, "dFN", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, "aFN", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, "cFN", true, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, "yFN", true, activity);
                if (ext.has(JSON_PROMO_VIDEOS)) {
                    preferencesEditor.putString(JSON_PROMO_VIDEOS, RESTClient.JSONArrayOrJSONObjectToJSONArray(ext, JSON_PROMO_VIDEOS).toString());
                } else if (settings.contains(JSON_PROMO_VIDEOS)) {
                    preferencesEditor.remove(JSON_PROMO_VIDEOS);
                }
                if (ext.has(EXTERNAL_GAMES)) {
                    preferencesEditor.putString(EXTERNAL_GAMES, RESTClient.JSONArrayOrJSONObjectToJSONArray(ext, EXTERNAL_GAMES).toString());
                } else if (settings.contains(EXTERNAL_GAMES)) {
                    preferencesEditor.remove(EXTERNAL_GAMES);
                }
                if (ext.has(PUZZLES_PACKS)) {
                    preferencesEditor.putString(PUZZLES_PACKS, RESTClient.JSONArrayOrJSONObjectToJSONArray(ext, PUZZLES_PACKS).toString());
                } else if (settings.contains(PUZZLES_PACKS)) {
                    preferencesEditor.remove(PUZZLES_PACKS);
                }
                if (ext.has(PUZZLES_BUNDLE_PACKS)) {
                    preferencesEditor.putString(PUZZLES_BUNDLE_PACKS, RESTClient.JSONArrayOrJSONObjectToJSONArray(ext, PUZZLES_BUNDLE_PACKS).toString());
                } else if (settings.contains(PUZZLES_BUNDLE_PACKS)) {
                    preferencesEditor.remove(PUZZLES_BUNDLE_PACKS);
                }
                if (ext.has(CLIMBER_PRICES)) {
                    preferencesEditor.putString(CLIMBER_PRICES, RESTClient.JSONArrayOrJSONObjectToJSONArray(ext, CLIMBER_PRICES).toString());
                } else if (settings.contains(CLIMBER_PRICES)) {
                    preferencesEditor.remove(CLIMBER_PRICES);
                }
                if (ext.has(GROOVERACER_PACKS_ON_SALE)) {
                    preferencesEditor.putString(GROOVERACER_PACKS_ON_SALE, RESTClient.JSONArrayOrJSONObjectToJSONArray(ext, GROOVERACER_PACKS_ON_SALE).toString());
                } else if (settings.contains(GROOVERACER_PACKS_ON_SALE)) {
                    preferencesEditor.remove(GROOVERACER_PACKS_ON_SALE);
                }
                if (ext.has(GROOVERACER_BUNDLE)) {
                    preferencesEditor.putString(GROOVERACER_BUNDLE, RESTClient.JSONArrayOrJSONObjectToJSONArray(ext, GROOVERACER_BUNDLE).toString());
                } else if (settings.contains(GROOVERACER_BUNDLE)) {
                    preferencesEditor.remove(GROOVERACER_BUNDLE);
                }
                if (ext.has(SWAMPATTACK_SPECIAL_OFFERS)) {
                    preferencesEditor.putString(SWAMPATTACK_SPECIAL_OFFERS, RESTClient.JSONArrayOrJSONObjectToJSONArray(ext, SWAMPATTACK_SPECIAL_OFFERS).toString());
                } else if (settings.contains(SWAMPATTACK_SPECIAL_OFFERS)) {
                    preferencesEditor.remove(SWAMPATTACK_SPECIAL_OFFERS);
                }
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, SWAMPATTACK_MAX_REWARDED_ADS, false, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, SWAMPATTACK_REWARDED_ADS_TIME_FRAME_IN_SEC, false, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, SWAMPATTACK_BASE_MULTIPLAYER_DIFFICULTY, false, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, SWAMPATTACK_MIN_STEP_FOR_MULTIPLAYER, false, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, SWAMPATTACK_DOWNLOAD_CONTENT_INDEX, false, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, SWAMPATTACK_ABTESTGROUP, false, activity);
                if (ext.has(SWAMPATTACK_CANCEL_DOWNLOAD_AVAILABLE)) {
                    preferencesEditor.putBoolean(SWAMPATTACK_CANCEL_DOWNLOAD_AVAILABLE, ext.getBoolean(SWAMPATTACK_CANCEL_DOWNLOAD_AVAILABLE));
                } else if (settings.contains(SWAMPATTACK_CANCEL_DOWNLOAD_AVAILABLE)) {
                    preferencesEditor.remove(SWAMPATTACK_CANCEL_DOWNLOAD_AVAILABLE);
                }
                if (ext.has(SWAMPATTACK_CDN_DOWNLOAD_ALL)) {
                    preferencesEditor.putBoolean(SWAMPATTACK_CDN_DOWNLOAD_ALL, ext.getBoolean(SWAMPATTACK_CDN_DOWNLOAD_ALL));
                } else if (settings.contains(SWAMPATTACK_CDN_DOWNLOAD_ALL)) {
                    preferencesEditor.remove(SWAMPATTACK_CDN_DOWNLOAD_ALL);
                }
                if (ext.has(SWAMPATTACK_UPSELL)) {
                    preferencesEditor.putBoolean(SWAMPATTACK_UPSELL, ext.getBoolean(SWAMPATTACK_UPSELL));
                } else if (settings.contains(SWAMPATTACK_UPSELL)) {
                    preferencesEditor.remove(SWAMPATTACK_UPSELL);
                }
                if (ext.has(SWAMPATTACK_IAPENABLED)) {
                    preferencesEditor.putBoolean(SWAMPATTACK_IAPENABLED, ext.getBoolean(SWAMPATTACK_IAPENABLED));
                } else if (settings.contains(SWAMPATTACK_IAPENABLED)) {
                    preferencesEditor.remove(SWAMPATTACK_IAPENABLED);
                }
                if (ext.has(JIGTY_URL)) {
                    preferencesEditor.putString(JIGTY_URL, RESTClient.JSONArrayOrJSONObjectToJSONArray(ext, JIGTY_URL).toString());
                } else if (settings.contains(JIGTY_URL)) {
                    preferencesEditor.remove(JIGTY_URL);
                }
                putStringContainsRemove(settings, preferencesEditor, useApps, ext, PUZZLES_DOWNLOAD_BASE_URL, true, activity);
                if (ext.has("fHC")) {
                    try {
                        JSONObject fHC = ext.getJSONObject("fHC");
                        putStringContainsRemove(settings, preferencesEditor, useApps, fHC, "t", "fHC-t", true, activity);
                        putStringContainsRemove(settings, preferencesEditor, useApps, fHC, "nCT", "fHC-nCT", true, activity);
                        putStringContainsRemove(settings, preferencesEditor, useApps, fHC, "mS", "fHC-mS", true, activity);
                        putStringContainsRemove(settings, preferencesEditor, useApps, fHC, "d", "fHC-d", true, activity);
                        putStringContainsRemove(settings, preferencesEditor, useApps, fHC, "tS", "fHC-tS", true, activity);
                    } catch (Exception e24) {
                        e24.printStackTrace();
                    }
                } else {
                    if (settings.contains("fHC-t")) {
                        preferencesEditor.remove("fHC-t");
                    }
                    if (settings.contains("fHC-nCT")) {
                        preferencesEditor.remove("fHC-nCT");
                    }
                    if (settings.contains("fHC-mS")) {
                        preferencesEditor.remove("fHC-mS");
                    }
                    if (settings.contains("fHC-d")) {
                        preferencesEditor.remove("fHC-d");
                    }
                    if (settings.contains("fHC-tS")) {
                        preferencesEditor.remove("fHC-tS");
                    }
                }
                if (ext.has("lRR")) {
                    try {
                        JSONObject lRR = ext.getJSONObject("lRR");
                        putStringContainsRemove(settings, preferencesEditor, useApps, lRR, "i", "lRR-i", true, activity);
                        putStringContainsRemove(settings, preferencesEditor, useApps, lRR, "u", "lRR-u", true, activity);
                        putStringContainsRemove(settings, preferencesEditor, useApps, lRR, "c", "lRR-c", true, activity);
                        putStringContainsRemove(settings, preferencesEditor, useApps, lRR, CampaignEx.JSON_KEY_AD_R, "lRR-r", true, activity);
                        putStringContainsRemove(settings, preferencesEditor, useApps, lRR, "d", "lRR-d", true, activity);
                    } catch (Exception e25) {
                        e25.printStackTrace();
                    }
                } else {
                    if (settings.contains("lRR-i")) {
                        preferencesEditor.remove("lRR-i");
                    }
                    if (settings.contains("lRR-u")) {
                        preferencesEditor.remove("lRR-u");
                    }
                    if (settings.contains("lRR-c")) {
                        preferencesEditor.remove("lRR-c");
                    }
                    if (settings.contains("lRR-r")) {
                        preferencesEditor.remove("lRR-r");
                    }
                    if (settings.contains("lRR-d")) {
                        preferencesEditor.remove("lRR-d");
                    }
                }
                if (ext.has("rB9L")) {
                    preferencesEditor.putString("rB9L", ext.getString("rB9L"));
                } else if (settings.contains("rB9L")) {
                    preferencesEditor.remove("rB9L");
                }
                if (ext.has("nPF")) {
                    preferencesEditor.putString("nPF", ext.getString("nPF"));
                } else if (settings.contains("nPF")) {
                    preferencesEditor.remove("nPF");
                }
                if (ext.has(CANCEL_SUBSCRIPTION_KEY)) {
                    preferencesEditor.putString(CANCEL_SUBSCRIPTION_KEY, ext.getString(CANCEL_SUBSCRIPTION_KEY));
                }
                if (ext.has(NATIVE_AD_LABEL)) {
                    preferencesEditor.putBoolean(NATIVE_AD_LABEL, ext.getBoolean(NATIVE_AD_LABEL));
                } else {
                    preferencesEditor.remove(NATIVE_AD_LABEL);
                }
            } else if (settings.contains("extJsonString")) {
                preferencesEditor.remove("extJsonString");
            }
            if (json.has(REWARD_TARGET_GAMES)) {
                preferencesEditor.putString(REWARD_TARGET_GAMES, RESTClient.JSONArrayOrJSONObjectToJSONArray(json, REWARD_TARGET_GAMES).toString());
            } else if (settings.contains(REWARD_TARGET_GAMES)) {
                preferencesEditor.remove(REWARD_TARGET_GAMES);
            }
            if (json.has(SHARING_PROMO_TEXT)) {
                String sharingPromoText = RESTClient.JSONArrayOrJSONObjectToJSONArray(json, SHARING_PROMO_TEXT).toString();
                preferencesEditor.putString(SHARING_PROMO_TEXT, sharingPromoText);
            }
            preferencesEditor.putInt("gridDataVersion", Util.getVersionCode(activity));
            preferencesEditor.putBoolean("lastConnectivityWasWifi", Util.isWifi(activity));
            preferencesEditor.putLong("lastGridDownload", System.currentTimeMillis());
            boolean hasVideoList = json.has(JSON_VIDEO_LIST);
            if (hasVideoList) {
                try {
                    Util.storeData(activity, JSON_VIDEO_LIST, json.getString(JSON_VIDEO_LIST));
                    preferencesEditor.putLong(PREFS_VIDEO_LIST_TIMESTAMP, System.currentTimeMillis());
                } catch (IOException e26) {
                }
            }
            if (Logger.isDebugEnabled()) {
                Logger.debug("vgl: has video gallery list = %s", Boolean.valueOf(hasVideoList));
                SharedPreferences tempPrefs = activity.getSharedPreferences("prefs", 0);
                long vgTs = tempPrefs.getLong(PREFS_VIDEO_LIST_TIMESTAMP, 0L);
                Logger.debug("vgl: vgs = %s", Long.valueOf(vgTs));
            }
            if (json.has(JSON_IMAGE_SHARING_LIST)) {
                preferencesEditor.putString(JSON_IMAGE_SHARING_LIST, json.getString(JSON_IMAGE_SHARING_LIST));
            } else if (settings.contains(JSON_IMAGE_SHARING_LIST)) {
                preferencesEditor.remove(JSON_IMAGE_SHARING_LIST);
            }
            if (json.has(JSON_VIDEO_SHARING_LIST)) {
                preferencesEditor.putString(JSON_VIDEO_SHARING_LIST, json.getString(JSON_VIDEO_SHARING_LIST));
            } else if (settings.contains(JSON_VIDEO_SHARING_LIST)) {
                preferencesEditor.remove(JSON_VIDEO_SHARING_LIST);
            }
            if (json.has(JSON_VIDEO_SENDING_LIST)) {
                preferencesEditor.putString(JSON_VIDEO_SENDING_LIST, json.getString(JSON_VIDEO_SENDING_LIST));
            } else if (settings.contains(JSON_VIDEO_SENDING_LIST)) {
                preferencesEditor.remove(JSON_VIDEO_SENDING_LIST);
            }
            if (json.has(JSON_LINK_SHARING_LIST)) {
                preferencesEditor.putString(JSON_LINK_SHARING_LIST, json.getString(JSON_LINK_SHARING_LIST));
            } else if (settings.contains(JSON_LINK_SHARING_LIST)) {
                preferencesEditor.remove(JSON_LINK_SHARING_LIST);
            }
            if (json.has(JSON_INVITE_SHARING_LIST)) {
                preferencesEditor.putString(JSON_INVITE_SHARING_LIST, json.getString(JSON_INVITE_SHARING_LIST));
            } else if (settings.contains(JSON_INVITE_SHARING_LIST)) {
                preferencesEditor.remove(JSON_INVITE_SHARING_LIST);
            }
            if (json.has(JSON_TOILET_PAPER_TEXTURE_LINK)) {
                preferencesEditor.putString(JSON_TOILET_PAPER_TEXTURE_LINK, json.getString(JSON_TOILET_PAPER_TEXTURE_LINK));
            } else if (settings.contains(JSON_TOILET_PAPER_TEXTURE_LINK)) {
                preferencesEditor.remove(JSON_TOILET_PAPER_TEXTURE_LINK);
            }
            if (json.has(JSON_INFO_SHOP_URL)) {
                preferencesEditor.putString(JSON_INFO_SHOP_URL, json.getString(JSON_INFO_SHOP_URL));
            }
            if (json.has(JSON_INFO_WEBSITE_URL)) {
                preferencesEditor.putString(JSON_INFO_WEBSITE_URL, json.getString(JSON_INFO_WEBSITE_URL));
            }
            if (json.has(JSON_AGE_SCREEN)) {
                preferencesEditor.putBoolean(JSON_AGE_SCREEN, json.getBoolean(JSON_AGE_SCREEN));
            }
            if (json.has(JSON_AGE_SCREEN_RECORDING)) {
                preferencesEditor.putBoolean(JSON_AGE_SCREEN_RECORDING, json.getBoolean(JSON_AGE_SCREEN_RECORDING));
            }
            if (json.has(JSON_AGE_OPT_IN)) {
                preferencesEditor.putBoolean(JSON_AGE_OPT_IN, json.getBoolean(JSON_AGE_OPT_IN));
            }
            if (json.has(JSON_ACTIVE_EVENT_GROUPS)) {
                preferencesEditor.putString(JSON_ACTIVE_EVENT_GROUPS, RESTClient.JSONArrayOrJSONObjectToJSONArray(json, JSON_ACTIVE_EVENT_GROUPS).toString());
            }
            if (json.has(ERROR_REPORT)) {
                JSONObject json4 = json.getJSONObject(ERROR_REPORT);
                putStringContainsRemove(settings, preferencesEditor, useApps, json4, SEND_ERROR_REPORT_ENABLED, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json4, SEND_ANR_REPORT_ENABLED, activity);
                putStringContainsRemove(settings, preferencesEditor, useApps, json4, SEND_NON_FATAL_REPORT_ENABLED, activity);
            } else {
                if (settings.contains(SEND_ERROR_REPORT_ENABLED)) {
                    preferencesEditor.remove(SEND_ERROR_REPORT_ENABLED);
                }
                if (settings.contains(SEND_ANR_REPORT_ENABLED)) {
                    preferencesEditor.remove(SEND_ANR_REPORT_ENABLED);
                }
                if (settings.contains(SEND_NON_FATAL_REPORT_ENABLED)) {
                    preferencesEditor.remove(SEND_NON_FATAL_REPORT_ENABLED);
                }
            }
            try {
                if (AgeGateInfo.getStoredAgeGatePassed(activity)) {
                    SharedPreferences settingsFb2 = activity.getSharedPreferences(PREFS_FB, 0);
                    SharedPreferences.Editor preferencesEditorFb = settingsFb2.edit();
                    if (json.has(FB_USER_DATA)) {
                        JSONObject json5 = json.getJSONObject(FB_USER_DATA);
                        putStringContainsRemove(settingsFb2, preferencesEditorFb, useApps, json5, FB_USER_DATA_AGE_RANGE, activity);
                        putStringContainsRemove(settingsFb2, preferencesEditorFb, useApps, json5, "g", activity);
                    } else {
                        if (settingsFb2.contains(FB_USER_DATA_AGE_RANGE)) {
                            preferencesEditorFb.remove(FB_USER_DATA_AGE_RANGE);
                        }
                        if (settingsFb2.contains("g")) {
                            preferencesEditorFb.remove("g");
                        }
                    }
                    preferencesEditorFb.apply();
                }
            } catch (Exception fbExc) {
                Logger.warning(TAG, fbExc.getMessage(), (Throwable) fbExc);
            }
            if (settings.contains(FILE_JSON_RESPONSE)) {
                preferencesEditor.remove(FILE_JSON_RESPONSE);
            }
            Util.storeData(activity, FILE_JSON_RESPONSE, json.toString());
            Util.storeData(activity, FILE_JSON_RESPONSE_UNITY, json.toString());
            preferencesEditor.apply();
            if (handleUDIDchange(activity, json, lastGridDownload, newsTs, oldIds)) {
                again = true;
            }
            if (json.has(JSON_WHEEL_REWARD_NORMAL) && json.has(JSON_WHEEL_REWARD_PUSH)) {
                SharedPreferences settings2 = activity.getSharedPreferences(PREFS_WHEEL, 0);
                SharedPreferences.Editor preferencesEditor2 = settings2.edit();
                preferencesEditor2.putString(JSON_WHEEL_REWARD_NORMAL, json.getString(JSON_WHEEL_REWARD_NORMAL));
                preferencesEditor2.putString(JSON_WHEEL_REWARD_PUSH, json.getString(JSON_WHEEL_REWARD_PUSH));
                preferencesEditor2.apply();
            }
            isDownloading = false;
            afterDownload.run();
            if (!again) {
                bqTracker.onGridLoad();
                if (onGridDownloadedCallback != null) {
                    final boolean firstInstall = json.optBoolean("firstInstall");
                    if (activity instanceof Activity) {
                        activity.runOnUiThread(new Runnable() { // from class: com.outfit7.funnetworks.grid.GridManager.3
                            @Override // java.lang.Runnable
                            public void run() {
                                SharedPreferences vgSharedPreferences = activity.getSharedPreferences("prefs", 0);
                                String videoGalleryBadgeTimestamp = vgSharedPreferences.getString(GridManager.PREFS_VIDEO_GALLERY_BADGE_TIMESTAMP, "");
                                String videoGalleryBadgeShownTimestamp = vgSharedPreferences.getString(GridManager.PREFS_VIDEO_GALLERY_BADGE_SHOWN_TIMESTAMP, "");
                                if (!videoGalleryBadgeShownTimestamp.equals("") && videoGalleryBadgeShownTimestamp.equals(videoGalleryBadgeTimestamp)) {
                                    vgSharedPreferences.edit().putString(GridManager.PREFS_VIDEO_GALLERY_BADGE, "").apply();
                                }
                                onGridDownloadedCallback.onGridDownloaded(firstInstall, gotPushNotification);
                            }
                        });
                    }
                }
                for (String url2 : imgsToDownload) {
                    if (Util.loadImage(activity, new URL(url2)) == null && Util.downloadToFile(activity, new URL(url2)) == null) {
                        Util.downloadToFile(activity, new URL(url2));
                    }
                }
                doConnectivityTesting(activity, json);
            }
            if (json.optBoolean("firstInstall")) {
                BigQueryEvent.Builder bqEvent = new BigQueryEvent.Builder(BigQueryCommonEventParams.GroupId.Session, "first-run");
                bqTracker.addEvent(bqEvent.build(activity), true);
                bqTracker.sendEventsToBackend(true);
                Logger.debug("First install!");
            }
            if (!again) {
                if (gridSetup != null) {
                    gridSetup.showGridButton();
                }
                setupAdProviders(adProvidersCallback, activity, true);
                setupVideoAdProviders(videoAdProvidersCallback, activity, true);
                return again;
            }
            return again;
        } catch (Exception e27) {
            HashMap<String, String> extra2 = new HashMap<>();
            extra2.put("json_from_grid", json.toString());
            NonFatalReporting.postNonFatalException(e27, extra2);
            Logger.warning(TAG, e27.getMessage(), (Throwable) e27);
            if (onGridErrorCallback != null && (activity instanceof Activity)) {
                activity.runOnUiThread(new Runnable() { // from class: com.outfit7.funnetworks.grid.GridManager.4
                    @Override // java.lang.Runnable
                    public void run() {
                        onGridErrorCallback.onGridError(e27.getMessage());
                    }
                });
            }
        } finally {
            if (json.optBoolean("firstInstall")) {
                BigQueryEvent.Builder bqEvent2 = new BigQueryEvent.Builder(BigQueryCommonEventParams.GroupId.Session, "first-run");
                bqTracker.addEvent(bqEvent2.build(activity), true);
                bqTracker.sendEventsToBackend(true);
                Logger.debug("First install!");
            }
            if (0 == 0) {
                if (gridSetup != null) {
                    gridSetup.showGridButton();
                }
                setupAdProviders(adProvidersCallback, activity, true);
                setupVideoAdProviders(videoAdProvidersCallback, activity, true);
            }
        }
    }

    private static boolean handleUDIDchange(Activity c, JSONObject json, long lastGridDownload, long newsTs, Pair<String, String> oldIds) {
        try {
            if (json.has("generatedUid")) {
                logPromoNewsBqEvent(c, "uid-change", null, null);
                SharedPreferences settings = c.getSharedPreferences("prefs", 0);
                settings.edit().putLong("lastGridDownload", lastGridDownload).putLong("newsTs", newsTs).apply();
                String generatedUid = json.getString("generatedUid");
                Logger.debug(TAG, "Setting UID from grid: %s", (Object) generatedUid);
                FunNetworks.setUID(c, generatedUid);
                BigQueryEvent.Builder bqEvent = new BigQueryEvent.Builder("generated-id", "device-id");
                bqEvent.setElapsedTime(getGts(c));
                bqEvent.setP1((String) oldIds.first);
                bqEvent.setP2((String) oldIds.second);
                bqTracker.addEvent(bqEvent.build(c), true);
                bqTracker.sendEventsToBackend(true, true);
                return true;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return false;
    }

    private static boolean putString(SharedPreferences.Editor preferencesEditor, String useApps, JSONObject json, String string, Context context) {
        return putString(preferencesEditor, useApps, json, string, string, false, context);
    }

    private static boolean putString(SharedPreferences.Editor preferencesEditor, String useApps, JSONObject json, String string, boolean replaceApps2, Context context) {
        return putString(preferencesEditor, useApps, json, string, string, replaceApps2, context);
    }

    private static boolean putString(SharedPreferences.Editor preferencesEditor, String useApps, JSONObject json, String string, String prefKey, boolean replaceApps2, Context context) {
        if (!json.has(string)) {
            return false;
        }
        try {
            String stringValue = json.getString(string);
            Logger.debug(TAG, "putString(): %s = %s", string, stringValue);
            if (replaceApps2) {
                preferencesEditor.putString(prefKey, FunNetworks.replaceApps2Maybe(stringValue, useApps, context));
            } else {
                preferencesEditor.putString(prefKey, stringValue);
            }
            return true;
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void putStringContainsRemove(SharedPreferences settings, SharedPreferences.Editor preferencesEditor, String useApps, JSONObject json, String string, Context context) {
        putStringContainsRemove(settings, preferencesEditor, useApps, json, string, string, false, context);
    }

    private static void putStringContainsRemove(SharedPreferences settings, SharedPreferences.Editor preferencesEditor, String useApps, JSONObject json, String string, boolean replaceApps2, Context context) {
        putStringContainsRemove(settings, preferencesEditor, useApps, json, string, string, replaceApps2, context);
    }

    private static void putStringContainsRemove(SharedPreferences settings, SharedPreferences.Editor preferencesEditor, String useApps, JSONObject json, String string, String prefKey, boolean replaceApps2, Context context) {
        if (!putString(preferencesEditor, useApps, json, string, prefKey, replaceApps2, context) && settings.contains(prefKey)) {
            preferencesEditor.remove(prefKey);
        }
    }

    public static boolean showFreeGridAtStartup(Context c, boolean update) {
        SharedPreferences settings = c.getSharedPreferences("prefs", 0);
        if (!update) {
            long now = System.currentTimeMillis();
            long gridShownTimestamp = settings.getLong("gridShownTimestamp", 0L);
            return now - gridShownTimestamp >= GRID_SHOW_INTERVAL_MILLIS;
        }
        SharedPreferences.Editor editor = settings.edit();
        editor.putLong("gridShownTimestamp", System.currentTimeMillis());
        editor.apply();
        return false;
    }

    public boolean isGridIntegrityOK() throws Throwable {
        boolean ok = true;
        SharedPreferences prefs = this.activity.getSharedPreferences("prefs", 0);
        String iapuPacks = prefs.getString(IAPU_PACKS, null);
        String iapuPacksH = prefs.getString("iapuPacksH", null);
        if (iapuPacks != null) {
            String newIapuPacksH = Util.SHA1(iapuPacks + Util.getUDID(this.activity, false));
            if (iapuPacksH == null || !newIapuPacksH.equals(iapuPacksH)) {
                ok = false;
            }
        }
        String addOns = null;
        String addOnsH = null;
        try {
            addOns = Util.retrieveData(this.activity, JSON_ADDON_LIST);
            addOnsH = Util.retrieveData(this.activity, "grid.addOnListH");
        } catch (IOException e) {
            Logger.error(TAG, "", (Throwable) e);
        }
        if (addOns != null) {
            String newAddOnsH = Util.SHA1(addOns + Util.getUDID(this.activity, false));
            if (addOnsH == null || !newAddOnsH.equals(addOnsH)) {
                return false;
            }
            return ok;
        }
        return ok;
    }

    public OnGridReadyCallback getOnGridReadyCallback() {
        return this.onGridReadyCallback;
    }

    public void setOnGridReadyCallback(OnGridReadyCallback onGridReadyCallback) {
        this.onGridReadyCallback = onGridReadyCallback;
    }

    public void setOnVideoGalleryReadyCallback(OnVideoGalleryReadyCallback onVideoGalleryReadyCallback) {
        this.onVideoGalleryReadyCallback = onVideoGalleryReadyCallback;
    }

    public void setOnGridDownloadedCallback(OnGridDownloadedCallback onGridDownloadedCallback) {
        this.onGridDownloadedCallback = onGridDownloadedCallback;
    }

    public void setOnGridErrorCallback(OnGridErrorCallback onGridErrorCallback) {
        this.onGridErrorCallback = onGridErrorCallback;
    }

    public GridSetup getGridSetup() {
        return this.gridSetup;
    }

    public static boolean isDownloading() {
        return isDownloading;
    }

    public String getUpdateUrl(boolean clear) {
        return getUpdateUrl(this.activity, clear);
    }

    public static String getUpdateUrl(Context c, boolean clear) {
        SharedPreferences prefs = c.getSharedPreferences("prefs", 0);
        if (isPrivacyUpdate(c)) {
            if (clear) {
                prefs.edit().putBoolean("privacyShown" + prefs.getString("privacyUpdateVersion", ""), true).apply();
            }
            return prefs.getString("privacyUpdateUrl", null);
        }
        String key = "updateUrl" + Util.getVersionCode(c);
        String string = prefs.getString(key, null);
        if (clear) {
            SharedPreferences.Editor editor = prefs.edit();
            if (prefs.contains(key)) {
                editor.remove(key);
            }
            editor.apply();
            return string;
        }
        return string;
    }

    public static boolean isNineLivesCampaign(Context context) {
        return context.getSharedPreferences("prefs", 0).getString("rB9L", "false").equals("true");
    }

    public static boolean isNewPixelFormatEnabled(Context context) {
        return context.getSharedPreferences("prefs", 0).getString("nPF", "true").equals("true");
    }

    public static boolean shouldShowAdLabel(Context context) {
        SharedPreferences preferences = context.getSharedPreferences("prefs", 0);
        return preferences.getBoolean(NATIVE_AD_LABEL, true);
    }

    public static String getUdidHash(Context context) {
        SharedPreferences preferences = context.getSharedPreferences("prefs", 0);
        return preferences.getString(UDID_HASH, null);
    }

    public static String getABTestingConfiguration(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("prefs", 0);
        return sharedPreferences.getString("bP", "NORMAL");
    }

    public static String getUpdateTitle(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("prefs", 0);
        return !isPrivacyUpdate(context) ? sharedPreferences.getString("updateTitle", null) : sharedPreferences.getString("privacyUpdateTitle", null);
    }

    public static String getUpdateAction(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("prefs", 0);
        if (isPrivacyUpdate(context)) {
            return null;
        }
        return sharedPreferences.getString("updateAction", null);
    }

    public static String getUpdateIcon(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("prefs", 0);
        return !isPrivacyUpdate(context) ? sharedPreferences.getString("updateIcon", null) : "icon";
    }

    public static boolean isPrivacyUpdate(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("prefs", 0);
        return sharedPreferences.contains("privacyUpdateVersion") && sharedPreferences.contains("privacyUpdateTitle") && sharedPreferences.contains("privacyUpdateUrl") && !sharedPreferences.getBoolean(new StringBuilder().append("privacyShown").append(sharedPreferences.getString("privacyUpdateVersion", "")).toString(), false);
    }

    public static String getGridHtmlUrl(Context activity) {
        SharedPreferences prefs = activity.getSharedPreferences("prefs", 0);
        return prefs.getString("gridHtmlUrl", null);
    }

    public static String getShopHtmlUrl(Context activity) {
        SharedPreferences prefs = activity.getSharedPreferences("prefs", 0);
        return prefs.getString("buttonShopUrl", null);
    }

    public static String getPromoSharingText(Activity activity, String list, String id, Object... params) {
        String fallback = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        SharedPreferences prefs = activity.getSharedPreferences("prefs", 0);
        try {
            JSONArray arr = new JSONArray(prefs.getString(SHARING_PROMO_TEXT, null));
            JSONObject listObj = RESTClient.findJSONObjectWithId(arr, "name", list);
            if (listObj != null) {
                JSONArray listArr = RESTClient.JSONArrayOrJSONObjectToJSONArray(listObj, SchemaSymbols.ATTVAL_LIST);
                JSONObject textObj = RESTClient.findJSONObjectWithId(listArr, "id", id);
                if (textObj != null) {
                    try {
                        String text = textObj.getString("text");
                        if (!text.contains("%s") || params == null || params.length == 0) {
                            fallback = text;
                        } else if (params != null && params.length > 0 && text.split("%s", -1).length - 1 == params.length) {
                            fallback = String.format(text, params);
                        }
                    } catch (Exception e) {
                    }
                } else if (!id.equals("default")) {
                    oldId = id;
                    fallback = getPromoSharingText(activity, list, "default", params);
                } else if (!oldId.equals("default") && !list.equals("default")) {
                    fallback = getPromoSharingText(activity, "default", oldId, params);
                }
            } else if (!list.equals("default")) {
                fallback = getPromoSharingText(activity, "default", id, params);
            }
        } catch (Exception e2) {
        }
        return fallback;
    }

    public static void periodicAdListDownloadMaybe(Runnable r, Activity ctx, String pid) throws Throwable {
        periodicAdListDownloadMaybe(r, ctx, false, pid);
    }

    public static void periodicAdListDownloadMaybe(final Runnable r, final Activity ctx, boolean force, final String pid) throws Throwable {
        try {
            final JSONResponse jsonResponse = (JSONResponse) Util.JSONToObj(ctx, FILE_JSON_RESPONSE, JSONResponse.class);
            Logger.debug("==1010==", "adProvidersRefreshInMinutes = %s", (Object) Float.valueOf(jsonResponse.ad.adProvidersRefreshInMinutes));
            if (force) {
                jsonResponse.ad.adProvidersRefreshInMinutes = 0.0f;
            }
            if (jsonResponse.ad.adProvidersRefreshInMinutes >= 0.0f) {
                final long now = System.currentTimeMillis();
                long gridLastModified = Util.lastModifiedData(ctx, FILE_JSON_RESPONSE);
                if (now - gridLastModified < jsonResponse.ad.adProvidersRefreshInMinutes * 60.0f * 1000.0f) {
                    Logger.debug("==1010==", "grid still fresh");
                } else {
                    periodicAdListFetchPool.execute(new Runnable() { // from class: com.outfit7.funnetworks.grid.GridManager.5
                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            Logger.debug("==1010==", "fetching ad list");
                            long periodicLastModified = Util.lastModifiedData(ctx, "periodicAdResponse");
                            if (now - periodicLastModified < jsonResponse.ad.adProvidersRefreshInMinutes * 60.0f * 1000.0f) {
                                Logger.debug("==1010==", "periodic still fresh");
                                return;
                            }
                            SharedPreferences settings = ctx.getSharedPreferences("prefs", 0);
                            long lastGridDownload = settings.getLong("lastGridDownload", 0L);
                            long newsTs = settings.getLong("newsTs", 0L);
                            String url = FunNetworks.getGridUrl(lastGridDownload, newsTs, FunNetworks.getBaseUrl(ctx), ctx, false, false, pid);
                            Logger.debug("==1010==", "+ url = %s", (Object) url);
                            String url2 = url.replace("/rest/talkingFriends/", "/rest/ads/providers/");
                            Logger.debug("==1010==", "- url = %s", (Object) url2);
                            try {
                                JSONObject json = RESTClient.getJSONObject(url2, null, RESTClient.RequestType.GET, FunNetworks.getUserAgent(), new StringBuilder(), false);
                                if (json != null) {
                                    Logger.debug("==1010==", "content = %s", (Object) json);
                                    Util.storeData(ctx, "periodicAdResponse", json.toString());
                                    r.run();
                                }
                            } catch (Exception e) {
                                Logger.debug("==1010==", "", (Throwable) e);
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
        }
    }

    public static BigQueryTracker getBigQueryTracker() {
        return bqTracker;
    }

    public static void setBigQueryTracker(BigQueryTracker bigQueryTracker) {
        bqTracker = bigQueryTracker;
    }

    public static Long getGts(Context context) {
        if (gts != null) {
            return gts;
        }
        setGts(Long.valueOf(context.getSharedPreferences("prefs", 0).getLong(PREFS_JSON_GTS, -1L)));
        return gts;
    }

    private static void setGts(Long gts2) {
        if (gts2.longValue() < 0) {
            gts2 = null;
        }
        gts = gts2;
    }

    private static void logPromoNewsBqEvent(Context context, String eid, String p2, String p5) {
        logPromoNewsBqEvent(context, eid, p2, p5, false, false, false);
    }

    private static void logPromoNewsBqEvent(Context context, String eid, String p2, String p5, boolean forceAdd, boolean forceNotEnough, boolean forceNoGrid) {
        if (FunNetworks.plv == null) {
            Logger.debug("BigQuery", "Not adding event since this app is not using the new grid: gId = %s, eId = %s", BQ_EVENT_GID_PROMO_NEWS, eid);
            return;
        }
        if (bqTracker == null) {
            throw new NullPointerException("bqTracker not set! Set bqTracker via GridManager.setBigQueryTracker() before doing anything with GridManager!");
        }
        BigQueryEvent.Builder bqEvent = new BigQueryEvent.Builder(BQ_EVENT_GID_PROMO_NEWS, eid);
        bqEvent.setElapsedTime(getGts(context));
        bqEvent.setP2(p2);
        bqEvent.setP5(p5);
        bqTracker.addEvent(bqEvent.build(context), forceAdd);
        bqTracker.sendEventsToBackend(forceNotEnough, forceNoGrid);
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [com.outfit7.funnetworks.grid.GridManager$6] */
    private static void doConnectivityTesting(final Context c, JSONObject json) {
        if (Util.isOnline(c)) {
            try {
                if (json.has("cT")) {
                    JSONObject cT = json.getJSONObject("cT");
                    if (cT.has("us")) {
                        final JSONArray urls = cT.getJSONArray("us");
                        if (urls.length() != 0) {
                            new Thread() { // from class: com.outfit7.funnetworks.grid.GridManager.6
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    String r;
                                    JSONArray results = new JSONArray();
                                    for (int i = 0; i < urls.length(); i++) {
                                        String url = null;
                                        try {
                                            url = urls.getString(i);
                                        } catch (Exception e) {
                                        }
                                        long start = System.currentTimeMillis();
                                        try {
                                            StringBuilder sb = new StringBuilder();
                                            String response = RESTClient.getString(url, null, RESTClient.RequestType.GET, FunNetworks.getUserAgent(), sb, false, null, true);
                                            r = response != null ? "OK" : sb.toString();
                                        } catch (Exception e2) {
                                            r = e2.getMessage();
                                        }
                                        long rT = System.currentTimeMillis() - start;
                                        JSONObject result = new JSONObject();
                                        try {
                                            result.put("u", url);
                                            result.put(CampaignEx.JSON_KEY_AD_R, r);
                                            result.put("rT", rT);
                                        } catch (Exception e3) {
                                            e3.printStackTrace();
                                        }
                                        results.put(result);
                                    }
                                    BigQueryEvent.Builder bqEvent = new BigQueryEvent.Builder("connectivity", "connectivity");
                                    bqEvent.setCustomData(results.toString());
                                    GridManager.bqTracker.addEvent(bqEvent.build(c));
                                    GridManager.bqTracker.sendEventsToBackend(true);
                                }
                            }.start();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void setCustomPostJSON(Context context, JSONObject obj) {
        if (obj != null) {
            customPostJSON = obj;
        } else {
            customPostJSON = new JSONObject();
        }
        if (gridSuccess) {
            Util.saveCustomPostJSON(context, customPostJSON.toString());
        } else {
            Util.saveCustomPostJSON(context, "");
        }
    }

    private static String getGridParseError(Exception e) {
        String msg = "";
        StackTraceElement[] trace = e.getStackTrace();
        int o7TraceElement = 0;
        for (int i = 0; i < trace.length; i++) {
            try {
                if (trace[i].toString().startsWith("com.outfit7")) {
                    if (o7TraceElement == 0 && o7TraceElement < i) {
                        msg = msg + "\n " + trace[i - 1].toString();
                    }
                    o7TraceElement = i;
                    msg = msg + "\n " + trace[i].toString();
                }
            } catch (Exception inner) {
                String msg2 = " Error stripping stack trace: " + inner.toString();
                return msg2;
            }
        }
        if (o7TraceElement + 1 < trace.length) {
            return msg + "\n " + trace[o7TraceElement + 1].toString();
        }
        return msg;
    }

    public static String getInterstitialTimeouts() {
        return interstitialTimeout;
    }

    public static String getRewardedClipsCaps() {
        return rewardedClipsCaps;
    }
}
