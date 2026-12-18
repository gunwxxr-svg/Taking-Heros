package com.outfit7.funnetworks;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.Toast;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mopub.common.Constants;
import com.outfit7.funnetworks.agegate.AgeGateInfo;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.signature.Signature;
import com.outfit7.funnetworks.signature.SignatureType;
import com.outfit7.funnetworks.util.AdvertisingIdUtils;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.UserIdConverter;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class FunNetworks {
    public static final int AGE_GATE_YEAR_OF_BIRTH_UNKNOWN = -1;
    public static final String APPS2_OUTFIT7 = "apps2.outfit7.com";
    public static final String APPS_OUTFIT7 = "apps.outfit7.com";
    public static final String APPS_OUTFIT7_IS_SUBSCRIBED_URL = "https://apps.outfit7.com/rest/talkingFriends/v2/newsletter/is-subscribed/Android";
    public static final String APPS_OUTFIT7_PING_URL = "https://apps.outfit7.com/rest/talkingFriends/v1/ping";
    public static final String ASSETS_URL_SERVICE_PREFIX_V1 = "https://apps.outfit7.com/rest/talkingFriends/v1/assets-url/Android";
    public static final String DEVEL_HOST = "be.outfit7.net";
    private static final String DEVEL_PLATFORM_SUFFIX = "-devel";
    private static final String GRID_URL_BASE = "https://apps.outfit7.com/rest/talkingFriends/v4/";
    public static final String NEW_VIDEO_GALLERY_URL = "https://apps.outfit7.com/rest/video-gallery/v3/videos";
    private static final String PLATFORM = "Android";
    public static final String PREF_GOT_NOTIFICATION = "gotNotification";
    public static final String PREF_USE_DEV_BACKEND = "useDevServer";
    public static final String RATE_THIS_APP_URL = "https://apps.outfit7.com/rest/talkingFriends/v1/rate-app/Android";
    public static final String REPORT_IA_MAGIC = "060utf1t606";
    public static final String SHARED_PREFERENCES = "prefs";
    public static final String URI_AUTHORITY = "apps.outfit7.com";
    public static final String URI_PARAM_DID = "did";
    public static final String URI_PARAM_SIG = "sig";
    public static final String URI_PARAM_TIMESTAMP = "timestamp";
    public static final String URI_SCHEME_HTTP = "https";
    public static final String URI_VIDEO_GALLERY_MEDIA_YOUTUBE = "YouTube";
    public static final String URI_VIDEO_GALLERY_REPORT_EVENT_URL = "rest/talkingFriends/v1/video/report-event/";
    public static final String VIDEO_GALLERY_REPORT_EVENT_URL = "https://apps.outfit7.com/rest/talkingFriends/v1/video/report-event/";
    private static String accountId = null;
    private static String aid = null;
    private static String assetsURLServicePrefix = null;
    private static String customGridParams = null;
    public static final String gcmAccount = "890830733959";
    public static final String gcmUnsbscribeURL = "https://apps.outfit7.com/rest/talkingFriends/v1/push-notification/delete/%s/%s/";
    private static boolean gplay;
    private static String gridBaseUrlPath;
    private static int height;
    private static boolean market;
    private static volatile String marketSpecificPlatformUrlPath;
    private static DisplayMetrics metrics;
    private static OpenItemThroughLinkInterface openItemThroughLinkInterface;
    private static OpenTalkingAppLinkInterface openTalkingAppLinkInterface;
    private static String packageName;
    private static String pingURLPrefix;
    private static volatile String platformUrlPath;
    public static String plv;
    public static String sv;
    private static String userAgent;
    private static String version;
    private static int width;
    public static final String TAG = FunNetworks.class.getName();
    public static String LIBRARY_VERSION = "10.11";
    public static final String[] SUPERSTARS = {"Tom", "Angela", "Ginger"};
    private static boolean useDevServer = false;
    private static String build = "free";
    private static boolean iBAD = false;
    private static boolean iapu = false;
    private static boolean offers = false;
    private static boolean flurryEnabled = true;

    /* JADX INFO: loaded from: classes4.dex */
    public static class JSONResponse implements NonObfuscatable {
        public String clientCountryCode;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OpenItemThroughLinkInterface {
        void openItemThroughLink(String str);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface OpenTalkingAppLinkInterface {
        void openTalkingAppLink(String str);
    }

    public static String safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(AdvertisingIdClient.Info p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
        String id = p0.getId();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
        return id;
    }

    public static boolean safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(AdvertisingIdClient.Info p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
        boolean zIsLimitAdTrackingEnabled = p0.isLimitAdTrackingEnabled();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
        return zIsLimitAdTrackingEnabled;
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static boolean sendPlayerIdToBe(Context context, String externalUserId) {
        String url = getBaseUrl(context) + "/rest/register/external/v1/users";
        int responseCode = -1;
        String uid = Util.getUID();
        String platform = getPlatformUrlPath();
        long timestamp = System.currentTimeMillis();
        String signature = Util.SHA1(Signature.getSignature(SignatureType.PLAYER_ID, timestamp, context));
        String packageName2 = context.getPackageName();
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("aId", packageName2).appendQueryParameter("u", uid).appendQueryParameter("s", signature).appendQueryParameter("t", timestamp + "").appendQueryParameter("tZO", (TimeZone.getDefault().getRawOffset() / 1000) + "").appendQueryParameter("lC", Util.getO7LanguageCodeParam()).appendQueryParameter("aV", getVersion()).appendQueryParameter("lV", LIBRARY_VERSION).appendQueryParameter(TtmlNode.TAG_P, platform).appendQueryParameter("dM", Build.MODEL).appendQueryParameter("oV", URLEncoder.encode(Build.VERSION.RELEASE)).appendQueryParameter("eUId", externalUserId);
        if (accountId != null) {
            builder.appendQueryParameter("acId", accountId);
        }
        MyHttpResponse response = null;
        try {
            try {
                response = RESTClient.getResponse(url + builder.build().toString(), null, RESTClient.RequestType.PUT, getUserAgent(), new StringBuilder());
                responseCode = response.getResponseCode();
                com.outfit7.funnetworks.util.Logger.verbose(TAG, "REST response code: %s, with reason: %s", Integer.valueOf(responseCode), response.getResponseMessage());
                if (response != null) {
                    response.closeConnection();
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (response != null) {
                    response.closeConnection();
                }
            }
            if (responseCode > 400 && responseCode < 500) {
                com.outfit7.funnetworks.util.Logger.warning(TAG, "Error code %s. Check signature magic (file 'assets/signature.json')", (Object) Integer.valueOf(responseCode));
            }
            return responseCode == 200 || responseCode == 204;
        } catch (Throwable th) {
            if (response != null) {
                response.closeConnection();
            }
            throw th;
        }
    }

    public static String getGridUrl(Activity activity) {
        return getGridUrl(0L, 0L, getBaseUrl(activity), activity, false, false, null);
    }

    public static String getGridUrl(long lastGridUpdate, long lastNewsUpdate, String apps2, Activity activity, boolean gotPushNotification) {
        return getGridUrl(lastGridUpdate, lastNewsUpdate, apps2, activity, gotPushNotification, false);
    }

    public static String getGridUrl(long lastGridUpdate, long lastNewsUpdate, String apps2, Activity activity, boolean gotPushNotification, boolean wantZip) {
        return getGridUrl(lastGridUpdate, lastNewsUpdate, apps2, activity, gotPushNotification, wantZip, null);
    }

    public static String getGridUrl(long lastGridUpdate, long lastNewsUpdate, String apps, Activity activity, boolean gotPushNotification, boolean wantZip, String pid) {
        String url = replaceApps2Maybe(gridBaseUrlPath, apps, activity) + parameterString(lastGridUpdate, lastNewsUpdate, activity, gotPushNotification, wantZip, true, pid);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "url: %s", (Object) url);
        return url;
    }

    public static String replaceApps2Maybe(String s, Context context) {
        return replaceApps2Maybe(s, getBaseUrl(context), context);
    }

    public static String replaceApps2Maybe(String s, String apps, Context context) {
        if (useDevelServer()) {
            return devMarkerReplaceUrl(s);
        }
        String hplList = getHplList(context);
        String[] hplArrayList = hplList.split(",");
        for (String hostProvider : hplArrayList) {
            if ((s.contains(hostProvider) || hostProvider.contains(s)) && !hostProvider.contains(apps) && !apps.contains(hostProvider)) {
                if (apps.startsWith(Constants.HTTP)) {
                    int startIndex = apps.indexOf("://") + 3;
                    apps = apps.substring(startIndex);
                }
                if (hostProvider.startsWith(Constants.HTTP)) {
                    int startIndex2 = hostProvider.indexOf("://") + 3;
                    hostProvider = hostProvider.substring(startIndex2);
                }
                com.outfit7.funnetworks.util.Logger.debug(TAG, "%s replaced: %s with: %s", s, hostProvider, apps);
                return s.replace(hostProvider, apps);
            }
        }
        return s;
    }

    public static String getBaseUrl(Context c) {
        String defaultValue;
        if (Locale.getDefault().getLanguage().startsWith("zh")) {
            defaultValue = "https://apps2-hk.outfit7.com";
        } else {
            defaultValue = "https://apps.outfit7.com";
        }
        return c.getSharedPreferences("prefs", 0).getString("apps", defaultValue);
    }

    public static void setBaseUrl(Context c, String apps) {
        c.getSharedPreferences("prefs", 0).edit().putString("apps", apps).apply();
    }

    public static String getAppBaseUrl(Context c) {
        return c.getSharedPreferences("prefs", 0).getString(GridManager.JSON_APPBASE_URL_OVERRIDE_PREF, getBaseUrl(c));
    }

    public static void setAppBaseUrl(Context c, String appbaseUrl) {
        c.getSharedPreferences("prefs", 0).edit().putString(GridManager.JSON_APPBASE_URL_OVERRIDE_PREF, appbaseUrl).apply();
    }

    public static String getMessengerBaseUrl(Context c) {
        return c.getSharedPreferences("prefs", 0).getString(GridManager.JSON_MESSENGERBASE_URL_OVERRIDE_PREF, getBaseUrl(c));
    }

    public static void setMessengerBaseUrl(Context c, String messengerbaseUrl) {
        c.getSharedPreferences("prefs", 0).edit().putString(GridManager.JSON_MESSENGERBASE_URL_OVERRIDE_PREF, messengerbaseUrl).apply();
    }

    public static String getEventsUrl(Context c) {
        return c.getSharedPreferences("prefs", 0).getString(GridManager.JSON_EVENTS_URL_OVERRIDE_PREF, getBaseUrl(c) + GridManager.eventsFallback);
    }

    public static void setEventsUrl(Context c, String eventsUrl) {
        c.getSharedPreferences("prefs", 0).edit().putString(GridManager.JSON_EVENTS_URL_OVERRIDE_PREF, eventsUrl).apply();
    }

    public static String getHplList(Context c) {
        return c.getSharedPreferences("prefs", 0).getString("hpl", "https://apps.outfit7.com");
    }

    public static void setHplList(Context c, String hpl) {
        c.getSharedPreferences("prefs", 0).edit().putString("hpl", hpl).apply();
    }

    public static int getVC(Context c) {
        return c.getSharedPreferences("prefs", 0).getInt("versioncode", 0);
    }

    public static void setVC(Context c, int vc) {
        c.getSharedPreferences("prefs", 0).edit().putInt("versioncode", vc).apply();
    }

    public static String getAssetsURLServiceUrl(long lastUpdate, String apps, Activity activity) {
        return replaceApps2Maybe(assetsURLServicePrefix, apps, activity) + parameterString(lastUpdate, 0L, activity, false);
    }

    public static String getAppsPingUrl(Activity activity) {
        String url = pingURLPrefix;
        if (useDevelServer()) {
            url = devMarkerReplaceUrl(url);
        }
        return url + parameterString(0L, 0L, activity, false);
    }

    public static String getRateUrl(String apps, int stars, Context context) {
        String url = RATE_THIS_APP_URL;
        if (useDevelServer()) {
            url = devMarkerReplaceUrl(RATE_THIS_APP_URL);
        }
        return replaceApps2Maybe(url, apps, context) + "/?appId=" + packageName + "&v=" + URLEncoder.encode(version) + "&lv=" + LIBRARY_VERSION + "&uid=" + Util.getUID() + "&stars=" + stars + "&devel=false" + (accountId != null ? "&acId=" + accountId : "");
    }

    public static String getPrivacyPolicyUrl(Context context) {
        SharedPreferences settings = context.getSharedPreferences("prefs", 0);
        return settings.getString(GridManager.PRIVACY_POLICY_URL, "http://o7n.co/privacy-policy");
    }

    public static String devMarkerReplaceUrl(String url) {
        return url.replace("apps.outfit7.com", DEVEL_HOST);
    }

    public static String getNewVideoGalleryUrl(Context context, String apps, long vgTs) {
        updateStats(context);
        boolean devel = useDevelBeConfiguration();
        String appStore = getMarketSpecificPlatformUrlPath();
        String url = NEW_VIDEO_GALLERY_URL;
        if (useDevelServer()) {
            url = devMarkerReplaceUrl(NEW_VIDEO_GALLERY_URL);
        }
        String reportingId = Util.getReportingID(context);
        com.outfit7.funnetworks.util.Logger.debug("==UID==", "Encrypting aid %s", (Object) aid);
        return replaceApps2Maybe(url, apps, context) + "/?appId=" + packageName + "&appVersion=" + URLEncoder.encode(version) + "&lv=" + LIBRARY_VERSION + "&uid=" + getUDID() + "&devel=" + devel + "&platform=android" + (appStore != null ? "&appStore=" + appStore : "") + "&model=" + URLEncoder.encode(Build.MODEL) + "&os=" + URLEncoder.encode(Build.VERSION.RELEASE) + "&lc=" + Util.getO7LanguageCodeParam() + "&iapu=" + iapu + "&vgTs=" + vgTs + "&gplay=" + gplay + "&cc=" + Locale.getDefault().getCountry() + "&jb=" + (new File("/system/bin/su").exists() || new File("/system/xbin/su").exists()) + "&wifi=" + Util.isWifi(context) + "&cpu=" + Util.getCPUSpeed() + "," + Util.getNumCores() + "," + (Util.isNonARMArchitecture() ? "0" : "1") + ",1&w=" + width + "&h=" + height + "&ssf=" + (context.getResources().getConfiguration().screenLayout & 15) + "," + metrics.densityDpi + "&agp=" + AgeGateInfo.getStoredAgeGatePassed(context) + "&tzo=" + (TimeZone.getDefault().getRawOffset() / 1000) + (aid != null ? "&aid=" + URLEncoder.encode(UserIdConverter.udidToUid(aid, context)) : getAndroidIdParam(context)) + (reportingId == null ? "" : "&rId=" + URLEncoder.encode(reportingId)) + "&iBAD=" + iBAD + (accountId != null ? "&acId=" + accountId : "");
    }

    public static String getO7InterstitialUrl(String urlPrefix, Activity activity, String apps, long lastUpdate) {
        updateStats(activity);
        boolean devel = useDevelBeConfiguration();
        String appStore = getMarketSpecificPlatformUrlPath();
        String url = urlPrefix;
        if (useDevelServer()) {
            url = devMarkerReplaceUrl(url);
        }
        com.outfit7.funnetworks.util.Logger.debug("==UID==", "Encrypting aid %s", (Object) aid);
        return replaceApps2Maybe(url, apps, activity) + "/?devel=" + devel + "&ts=" + System.currentTimeMillis() + "&v=" + URLEncoder.encode(version) + "&lv=" + LIBRARY_VERSION + "&uid=" + URLEncoder.encode(getUDID()) + (aid != null ? "&aid=" + URLEncoder.encode(UserIdConverter.udidToUid(aid, activity)) : getAndroidIdParam(activity)) + "&appname=" + packageName + "&jb=" + (new File("/system/bin/su").exists() || new File("/system/xbin/su").exists()) + "&sdk=" + Build.VERSION.SDK + "&appStore=" + appStore + "&last_update=" + lastUpdate + "&model=" + URLEncoder.encode(Build.MODEL) + "&cpu=" + Util.getCPUSpeed() + "," + Util.getNumCores() + "," + (Util.isNonARMArchitecture() ? "0" : "1") + ",1&lc=" + Util.getO7LanguageCodeParam() + "&ssf=" + (activity.getResources().getConfiguration().screenLayout & 15) + "," + metrics.densityDpi + "&ssc=" + activity.getString(R.string.scaleFactor) + "&w=" + width + "&h=" + height + "&wifi=" + Util.isWifi(activity) + "&os=" + URLEncoder.encode(Build.VERSION.RELEASE) + "&gplay=" + gplay + "&iape=" + isIape(activity) + com.ironsource.sdk.constants.Constants.RequestParameters.AMPERSAND + getO7MsgParam(activity) + "&cc=" + Locale.getDefault().getCountry() + "&tzo=" + (TimeZone.getDefault().getRawOffset() / 1000) + "&agp=" + AgeGateInfo.getStoredAgeGatePassed(activity) + "&iBAD=" + iBAD + (accountId != null ? "&acId=" + accountId : "");
    }

    public static String getAndroidIdParam(Context c) {
        return getAndroidIdParam(c, "aid", true);
    }

    public static String getAndroidIdParam(Context c, String pname, boolean encrypt) {
        String android_id;
        if (Build.VERSION.SDK_INT < 26 && Util.hasReadPhoneStatePermission(c) && (android_id = Settings.Secure.getString(c.getContentResolver(), "android_id")) != null && !android_id.trim().equals("") && !android_id.equals("9774d56d682e549c") && !android_id.equals("null")) {
            com.outfit7.funnetworks.util.Logger.debug("==UID==", "Encrypting android_id %s", (Object) android_id);
            return com.ironsource.sdk.constants.Constants.RequestParameters.AMPERSAND + pname + com.ironsource.sdk.constants.Constants.RequestParameters.EQUAL + URLEncoder.encode(encrypt ? UserIdConverter.udidToUid(android_id.trim(), c) : android_id.trim());
        }
        return "";
    }

    public static Boolean getIsSubscribedToPush(Context context) {
        return Boolean.valueOf(context.getSharedPreferences("prefs", 0).getBoolean("subscribedToPush", false));
    }

    public static void setIsSubscribedToPush(Context context, boolean sub) {
        context.getSharedPreferences("prefs", 0).edit().putBoolean("subscribedToPush", sub).apply();
    }

    public static String getAndroidSerialParam(Context context) {
        if (Build.VERSION.SDK_INT >= 26 || !Util.hasReadPhoneStatePermission(context)) {
            return "";
        }
        com.outfit7.funnetworks.util.Logger.debug("==UID==", "Sending Build SERIAL: %s", (Object) Build.SERIAL);
        return "&sn=" + Build.SERIAL;
    }

    public static String parameterString(long lastUpdate, long lastNewsUpdate, Activity activity, boolean gotPushNotification) {
        return parameterString(lastUpdate, lastNewsUpdate, activity, gotPushNotification, false);
    }

    public static String parameterString(long lastUpdate, long lastNewsUpdate, Activity activity, boolean gotPushNotification, boolean wantZip) {
        return parameterString(lastUpdate, lastNewsUpdate, activity, gotPushNotification, wantZip, true);
    }

    public static String parameterString(long lastUpdate, long lastNewsUpdate, Activity activity, boolean gotPushNotification, boolean wantZip, boolean sendUdidOrUid) {
        return parameterString(lastUpdate, lastNewsUpdate, activity, gotPushNotification, wantZip, sendUdidOrUid, null);
    }

    public static boolean getGplay(Context c) {
        try {
            PackageInfo packageInfo = c.getPackageManager().getPackageInfo("com.android.vending", 64);
            String hash = Util.SHA1(packageInfo.signatures[0].toByteArray());
            return hash.equals("38918a453d07199354f8b19af05ec6562ced5788");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void updateStats(Context context) {
        if (metrics == null) {
            metrics = new DisplayMetrics();
            WindowManager wm = (WindowManager) context.getSystemService("window");
            wm.getDefaultDisplay().getMetrics(metrics);
            if (metrics.widthPixels < metrics.heightPixels) {
                width = metrics.widthPixels;
                height = metrics.heightPixels;
            } else {
                height = metrics.widthPixels;
                width = metrics.heightPixels;
            }
        }
        gplay = getGplay(context);
        Intent market2 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + context.getPackageName()));
        PackageManager manager = context.getPackageManager();
        market = manager.queryIntentActivities(market2, 0).isEmpty() ? false : true;
        AdvertisingIdClient.Info adInfo = AdvertisingIdUtils.getAdvertisingIdInfo();
        if (adInfo != null) {
            String prefix = safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(adInfo) ? "-" : "";
            aid = prefix + safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(adInfo);
        }
    }

    public static String parameterString(long lastUpdate, long lastNewsUpdate, Activity activity, boolean gotPushNotification, boolean wantZip, boolean sendUdidOrUid, String pid) {
        updateStats(activity);
        SharedPreferences preferences = activity.getSharedPreferences("prefs", 0);
        preferences.getLong(GridManager.PREFS_VIDEO_LIST_TIMESTAMP, 0L);
        long gridTs = preferences.getLong("gridTs", 0L);
        com.outfit7.funnetworks.util.Logger.debug("==UID==", "Encrypting aid %s", (Object) aid);
        String ret = "/?appname=" + packageName + "&model=" + URLEncoder.encode(Build.MODEL) + "&sdk=" + Build.VERSION.SDK + "&iapu=" + iapu + "&os=" + URLEncoder.encode(Build.VERSION.RELEASE) + "&cc=" + Locale.getDefault().getCountry() + "&lc=" + Util.getO7LanguageCodeParam() + "&v=" + URLEncoder.encode(version) + (sendUdidOrUid ? "&uid=" + URLEncoder.encode(getUDID()) : "") + (aid != null ? "&aid=" + URLEncoder.encode(UserIdConverter.udidToUid(aid, activity)) : getAndroidIdParam(activity)) + "&last_update=" + lastUpdate + "&newsTs=" + lastNewsUpdate + "&gridTs=" + gridTs + "&ts=" + System.currentTimeMillis() + "&wifi=" + Util.isWifi(activity) + "&cpu=" + Util.getCPUSpeed() + "," + Util.getNumCores() + "," + (Util.isNonARMArchitecture() ? "0" : "1") + ",1&lv=" + LIBRARY_VERSION + "&tzo=" + (TimeZone.getDefault().getRawOffset() / 1000) + (gotPushNotification ? "&rp=true" : "") + "&w=" + width + "&h=" + height + "&ssc=" + activity.getString(R.string.scaleFactor) + "&bld=" + build + "&gplay=" + gplay + "&market=" + market + "&ssf=" + (activity.getResources().getConfiguration().screenLayout & 15) + "," + metrics.densityDpi + (wantZip ? "&compression=zip" : "") + "&agp=" + AgeGateInfo.getStoredAgeGatePassed(activity) + (!TextUtils.isEmpty(pid) ? "&pid=" + URLEncoder.encode(pid) : "") + getAndroidIdParam(activity, "anid", false) + getAndroidSerialParam(activity.getApplicationContext()) + (plv != null ? "&plv=" + plv : "") + (sv != null ? "&sV=" + sv : "") + "&iBAD=" + iBAD + (AgeGateInfo.getStoredAgeGateForceShow(activity) ? "&rAG=true" : "") + "&gE=" + activity.getPackageManager().hasSystemFeature("android.hardware.sensor.gyroscope") + (accountId != null ? "&acId=" + accountId : "") + (customGridParams != null ? com.ironsource.sdk.constants.Constants.RequestParameters.AMPERSAND + customGridParams : "");
        if (gotPushNotification && activity.getIntent() != null && safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent()) != null) {
            if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent()).containsKey("pnd")) {
                ret = ret + "&pnd=" + URLEncoder.encode(safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent()).getString("pnd"));
            }
            if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent()).containsKey("notification_action")) {
                ret = ret + "&pna=" + URLEncoder.encode(safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent()).getString("notification_action"));
            }
        }
        String ruid = Util.getRuid(activity);
        if (ruid != null && !ruid.equals("")) {
            return ret + "&ruid=" + ruid;
        }
        return ret;
    }

    private static boolean isIape(Context context) {
        SharedPreferences settings = context.getSharedPreferences("prefs", 0);
        return settings.getBoolean("iape", false);
    }

    private static String getToys(Context context) {
        String toys = "";
        SharedPreferences settings = context.getSharedPreferences("prefs", 0);
        for (int i = 0; i < SUPERSTARS.length; i++) {
            if (settings.contains("toy" + SUPERSTARS[i])) {
                toys = toys + "&toy" + SUPERSTARS[i] + com.ironsource.sdk.constants.Constants.RequestParameters.EQUAL + settings.getLong("toy" + SUPERSTARS[i], 0L);
            }
        }
        return toys;
    }

    public static void setUserAgent(String userAgent2) {
        userAgent = userAgent2;
    }

    public static void setUID(Context context, String uid) {
        Util.saveUID(context, uid);
    }

    public static String getUDID() {
        return Util.getUDID(null);
    }

    @Deprecated
    public static String getAndroidId(Context c) {
        return Util.getAndroidId(c);
    }

    public static void setVersion(String version2) {
        version = version2;
    }

    public static void setBuild(String build2) {
        build = build2;
    }

    public static String getVersion() {
        return version;
    }

    public static String getUserAgent() {
        return userAgent;
    }

    public static void setPackageName(String packageName2) {
        packageName = packageName2;
    }

    public static String getGridBaseUrlPath() {
        return gridBaseUrlPath;
    }

    public static String getMarketSpecificPlatformUrlPath() {
        return marketSpecificPlatformUrlPath;
    }

    public static String getPlatformUrlPath() {
        return platformUrlPath;
    }

    public static void setMarketSpecificPlatformUrlPath(String marketSpecificPlatformUrlPath2) {
        if (!TextUtils.isEmpty(marketSpecificPlatformUrlPath2)) {
            if (marketSpecificPlatformUrlPath2.startsWith("-")) {
                marketSpecificPlatformUrlPath2 = marketSpecificPlatformUrlPath2.substring(1);
            }
            marketSpecificPlatformUrlPath = marketSpecificPlatformUrlPath2;
        } else {
            marketSpecificPlatformUrlPath = "";
        }
        platformUrlPath = "Android" + (TextUtils.isEmpty(getMarketSpecificPlatformUrlPath()) ? "" : "-" + getMarketSpecificPlatformUrlPath()) + (useDevelBeConfiguration() ? DEVEL_PLATFORM_SUFFIX : "");
        gridBaseUrlPath = GRID_URL_BASE + platformUrlPath;
        if (useDevelBeConfiguration()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Using development Grid / BE configuration");
        }
    }

    public static void setGridBaseUrlPath(String gridBaseUrlPath2) {
        gridBaseUrlPath = gridBaseUrlPath2;
    }

    public static void setAssetsURLServicePrefix(String assetsURLServicePrefix2) {
        assetsURLServicePrefix = assetsURLServicePrefix2;
    }

    public static void setPingURLPrefix(String pingURLPrefix2) {
        pingURLPrefix = pingURLPrefix2;
    }

    public static String getProperAuthorityURI(Context c) {
        return useDevelServer() ? DEVEL_HOST : replaceApps2Maybe("apps.outfit7.com", getBaseUrl(c), c);
    }

    public static void setSendCpuInfo(boolean sendCpuInfo) {
    }

    public static void setIapu(boolean iapu2) {
        iapu = iapu2;
    }

    public static boolean getIapu() {
        return iapu;
    }

    public static void setOffers(boolean offers2) {
        offers = offers2;
    }

    public static void setAccountId(String accountId2) {
        accountId = accountId2;
    }

    public static String getAccountId() {
        return accountId;
    }

    public static String getO7MsgParam(Context context) {
        return "o7msg=" + (Util.hasPhoneRadio(context) ? "1" : "0");
    }

    public static boolean isAgeGateEnabled(Context context) {
        AgeGateInfo mAgeGateInfo = new AgeGateInfo(context);
        return mAgeGateInfo.canPassAge();
    }

    public static boolean loadUid(Activity activity) {
        return Util.loadUid(activity);
    }

    public static void setOpenItemThroughLinkInterface(OpenItemThroughLinkInterface o) {
        openItemThroughLinkInterface = o;
    }

    public static void setOpenTalkingAppLinkInterface(OpenTalkingAppLinkInterface o) {
        openTalkingAppLinkInterface = o;
    }

    public static void openItemThroughLink(String link) {
        if (openItemThroughLinkInterface == null) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "No interface set to open link in wardrobe!");
        } else {
            openItemThroughLinkInterface.openItemThroughLink(link);
        }
    }

    public static void openTalkingAppLink(String link) {
        if (openTalkingAppLinkInterface == null) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "No interface set to open talking app link!");
        } else {
            openTalkingAppLinkInterface.openTalkingAppLink(link);
        }
    }

    public static void setFrontCamera(boolean fcam) {
    }

    public static String getPackageName() {
        return packageName;
    }

    public static void setDevelServerEnabled(final Context context, boolean enableDevelopmentBe) {
        context.getSharedPreferences("prefs", 0).edit().putBoolean(PREF_USE_DEV_BACKEND, enableDevelopmentBe).apply();
        useDevServer = enableDevelopmentBe;
        if (useDevelServer()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Connecting to development BE");
            Util.postOnMainThread(new Runnable() { // from class: com.outfit7.funnetworks.FunNetworks.1
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(context, "Using devel BE", 1).show();
                }
            });
        }
    }

    public static boolean useDevelServer() {
        return getDevBackendMarker().exists() || useDevServer;
    }

    public static boolean useDevelBeConfiguration() {
        return AppConfig.DEVEL;
    }

    public static File getDevBackendMarker() {
        return new File(Environment.getExternalStorageDirectory(), "Android/" + getPackageName() + ".devel");
    }

    public static String getCC(Context c) {
        try {
            return ((JSONResponse) Util.JSONToObj(c, GridManager.FILE_JSON_RESPONSE, JSONResponse.class)).clientCountryCode;
        } catch (Exception e) {
            return null;
        }
    }

    public static void flurryEnabled(boolean enabled) {
        flurryEnabled = enabled;
    }

    public static boolean flurryEnabled() {
        com.outfit7.funnetworks.util.Logger.debug("==870==", "flurryEnabled = %s", (Object) Boolean.valueOf(flurryEnabled));
        return flurryEnabled;
    }

    public static String getContainerDebugInfo(Activity activity) {
        String nc = Util.getLocalSha1(activity);
        String vg = activity.getSharedPreferences("prefs", 0).getString("videoGalleryLastExtractedZip", "none").replace(".zip", "");
        if (nc.length() > 8) {
            nc = nc.substring(0, 8);
        }
        if (vg.length() > 8) {
            vg = vg.substring(0, 8);
        }
        return "nc = " + nc + ", vg = " + vg;
    }

    public static int getAgeGateYearOfBirth(Activity activity) {
        SharedPreferences settings = activity.getSharedPreferences("com.outfit7.agegate", 0);
        return settings.getInt("ageGateYearOfBirth", -1);
    }

    public static void setPlv(String plv2) {
        plv = plv2;
    }

    public static void setSv(String sv2) {
        sv = sv2;
    }

    public static void setiBAD(boolean iBAD2) {
        iBAD = iBAD2;
    }

    public static String getAdConfig(Context context) {
        return GridManager.getAdJsonString(context);
    }

    public static String getExtConfig(Context context) {
        return GridManager.getExtJsonString(context);
    }

    public static String getCdnItemsConfig(Context context) {
        return GridManager.getCdnItemsConfigurationJsonString(context);
    }

    public static String getUpdateBanner() {
        return GridManager.getUpdateBanner();
    }

    public static String getVideoGalleryRedirectUrl(Context context) {
        SharedPreferences preferences = context.getSharedPreferences("prefs", 0);
        return preferences.getString(GridManager.PREFS_VIDEO_GALLERY_REDIRECT_URL, null);
    }

    public static String getInterstitialTimeouts() {
        return GridManager.getInterstitialTimeouts();
    }

    public static String getRewardedClipsCaps() {
        return GridManager.getRewardedClipsCaps();
    }

    public static String getIapuPacks(Context context) {
        return GridManager.getIapuPacks(context);
    }

    public static boolean isUidAvailable() {
        return Util.isUidAvailable();
    }
}
