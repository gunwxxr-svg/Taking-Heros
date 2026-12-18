package com.smaato.soma.internal.requests.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.ironsource.environment.ConnectivityService;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.SomaGdprFetcher;
import com.smaato.soma.internal.utilities.StringUtils;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceDataCollector {
    private static final String FACEBOOK_ATTRIBUTION_ID_COLUMN_NAME = "aid";
    private static final String FACEBOOK_ATTRIBUTION_ID_CONTENT_URI = "content://com.facebook.katana.provider.AttributionIdProvider";
    private static final String SOMA_DATA = "SOMA_DATA";
    private static final String SOMA_DNT = "SOMA_DNT";
    private static final String SOMA_GAID = "SOMA_GAID";
    private static final String TAG = "Data_Collector";
    private static DeviceDataCollector instance;
    private Context mContext;
    protected String facebookAttibutionId = "";
    private HashMap<String, String> prefsCache = new HashMap<>();

    public static DeviceDataCollector getInstance() {
        if (instance == null) {
            instance = new DeviceDataCollector();
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.requests.settings.DeviceDataCollector.1
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    DeviceDataCollector.instance.initialize();
                    return null;
                }
            }.execute();
        }
        return instance;
    }

    public final void initialize() {
        doGoogleAdvertisingId();
        doFacebookAttributionId();
    }

    public final String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    public final String getDeviceModel() {
        return Build.MODEL;
    }

    public final String getDeviceBrand() {
        return Build.BRAND;
    }

    public final String getConnection() {
        if (this.mContext.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == -1) {
            Debugger.showLog(new LogMessage(TAG, "You should add the permission ACCESS_NETWORK_STATE in the manifest file.", 1, DebugCategory.VERVOSE));
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) this.mContext.getSystemService("connectivity");
        NetworkInfo info = SmaatoSOMASDKNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager);
        return getNetworkConnectionType(info);
    }

    private static String getNetworkConnectionType(NetworkInfo info) {
        if (info != null) {
            switch (info.getType()) {
                case 0:
                    switch (info.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return "2g";
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return ConnectivityService.NETWORK_TYPE_3G;
                        case 13:
                            return "4g";
                        default:
                            return "carrier";
                    }
                case 1:
                    return "wifi";
            }
        }
        return null;
    }

    public final void doFacebookAttributionId() {
        SmaatoSOMASDKThreadBridge.threadStart(new FacebookAttributionIDProvider());
    }

    public final void setContext(Context context) {
        this.mContext = context;
    }

    public final Map<String, String> getRequestParameters() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.requests.settings.DeviceDataCollector.2
        });
        Map<String, String> params = new HashMap<>();
        try {
            putOptional(params, i.E, getConnection());
            TelephonyManager telephonyManager = (TelephonyManager) this.mContext.getSystemService("phone");
            putOptional(params, "carrier", telephonyManager.getNetworkOperatorName());
            putOptional(params, "carriercode", telephonyManager.getNetworkOperator());
            putOptional(params, "fattributionid", this.facebookAttibutionId);
            putOptional(params, TJAdUnitConstants.String.BUNDLE, getPackageName());
            params.put("osname", getOsName());
            putOptional(params, "osversion", getOsVersion());
            putOptional(params, "devicemodel", getDeviceModel());
            putOptional(params, "devicebrand", getDeviceBrand());
            params.put("devicetype", String.valueOf(getDeviceType()));
            params.put("screenwidth", String.valueOf(getScreenWidth()));
            params.put("screenheight", String.valueOf(getScreenHeight()));
            putOptional(params, i.L, getDeviceDisplayLanguage());
            params.put("portrait", String.valueOf(isPortrait()));
            if (SomaGdprFetcher.isDeviceIdAccessEnabled(this.mContext)) {
                putOptional(params, "googleadid", getGoogleAdvertisingId());
            }
            putGoogleDntParam(params);
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "Cannot retreive device info", 1, DebugCategory.EXCEPTION, e));
        }
        return params;
    }

    private void putOptional(Map<String, String> map, String key, String value) {
        if (!TextUtils.isEmpty(value)) {
            map.put(key, value);
        }
    }

    private void putGoogleDntParam(Map<String, String> params) {
        String googleDoNotTrackValue = getGoogleDoNotTrackValue();
        if (StringUtils.isEmpty(googleDoNotTrackValue)) {
            googleDoNotTrackValue = "1";
        }
        params.put("googlednt", googleDoNotTrackValue);
    }

    public String getPackageName() {
        if (getContext() == null || getContext().getApplicationContext() == null) {
            return null;
        }
        return getContext().getApplicationContext().getPackageName();
    }

    public int getScreenWidth() {
        return getScreenSize().x;
    }

    public int getScreenHeight() {
        return getScreenSize().y;
    }

    public Point getScreenSize() {
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        Display display = windowManager.getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        return size;
    }

    public boolean isPortrait() {
        return this.mContext.getResources().getConfiguration().orientation == 1;
    }

    public String getDeviceDisplayLanguage() {
        if (this.mContext == null) {
            return "";
        }
        StringBuffer res = new StringBuffer("");
        String lang = this.mContext.getResources().getConfiguration().locale.getLanguage();
        String country = this.mContext.getResources().getConfiguration().locale.getCountry();
        if (!TextUtils.isEmpty(lang) && !TextUtils.isEmpty(country)) {
            res.append(lang);
            res.append("-");
            res.append(country);
        }
        return res.toString();
    }

    public int getDeviceType() {
        return isTablet() ? 1 : 0;
    }

    public boolean isTablet() {
        return (getContext().getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public final void doGoogleAdvertisingId() {
        if (this.mContext != null) {
            if (SomaGdprFetcher.isDeviceIdAccessEnabled(this.mContext)) {
                SmaatoSOMASDKThreadBridge.threadStart(new GoogleAdvertisingIdProvider());
            } else if (getPrefs().contains(SOMA_DNT) || getPrefs().contains(SOMA_GAID)) {
                getPrefs().edit().clear().apply();
            }
        }
    }

    public final String getFacebookAttibutionId() {
        return this.facebookAttibutionId;
    }

    public final void setFacebookAttibutionId(String facebookAttibutionId) {
        this.facebookAttibutionId = facebookAttibutionId;
    }

    public final String getGoogleAdvertisingId() {
        return loadPref(SOMA_GAID);
    }

    public void setGoogleAdvertisingId(String googleAdvertisingId) {
        storePref(SOMA_GAID, googleAdvertisingId);
    }

    public final String getGoogleDoNotTrackValue() {
        return loadPref(SOMA_DNT);
    }

    public void setGoogleDoNotTrackValue(String googleDoNotTrackValue) {
        storePref(SOMA_DNT, googleDoNotTrackValue);
    }

    private synchronized void storePref(String key, String value) {
        this.prefsCache.put(key, value);
        getPrefs().edit().putString(key, value).apply();
    }

    private synchronized String loadPref(String key) {
        String result;
        result = this.prefsCache.get(key);
        if (result == null) {
            result = getPrefs().getString(key, "");
        }
        return result;
    }

    private SharedPreferences getPrefs() {
        return getContext().getSharedPreferences(SOMA_DATA, 0);
    }

    public String getOsName() {
        if (Build.BRAND.toLowerCase(Locale.US).contains(Values.BLACKBERRY_PLATFORM_NAME)) {
            return Values.BLACKBERRY_PLATFORM_NAME;
        }
        if (Build.MODEL.toLowerCase(Locale.US).contains(Values.KINDLE_PLATFORM_NAME)) {
            return Values.KINDLE_PLATFORM_NAME;
        }
        return "android";
    }

    private class FacebookAttributionIDProvider extends Thread {
        private FacebookAttributionIDProvider() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.requests.settings.DeviceDataCollector.FacebookAttributionIDProvider.1
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.requests.settings.DeviceDataCollector.FacebookAttributionIDProvider.1.1
                    });
                    String[] projection = {DeviceDataCollector.FACEBOOK_ATTRIBUTION_ID_COLUMN_NAME};
                    Cursor c = null;
                    try {
                        c = DeviceDataCollector.this.mContext.getContentResolver().query(Uri.parse(DeviceDataCollector.FACEBOOK_ATTRIBUTION_ID_CONTENT_URI), projection, null, null, null);
                        if (c != null && c.moveToFirst()) {
                            DeviceDataCollector.this.facebookAttibutionId = c.getString(c.getColumnIndex(DeviceDataCollector.FACEBOOK_ATTRIBUTION_ID_COLUMN_NAME));
                        }
                    } catch (Exception e) {
                    } finally {
                        if (c != null) {
                            c.close();
                        }
                    }
                    return null;
                }
            }.execute();
        }
    }

    private class GoogleAdvertisingIdProvider extends Thread {
        private GoogleAdvertisingIdProvider() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.requests.settings.DeviceDataCollector.GoogleAdvertisingIdProvider.1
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

                public static AdvertisingIdClient.Info safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(Context p0) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
                    Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                    if (!DexBridge.isSDKEnabled(b.j)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(p0);
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                    return advertisingIdInfo;
                }

                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    try {
                        if (DeviceDataCollector.this.mContext != null) {
                            AdvertisingIdClient.Info adInfo = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(DeviceDataCollector.this.mContext);
                            DeviceDataCollector.this.setGoogleAdvertisingId(safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(adInfo));
                            DeviceDataCollector.this.setGoogleDoNotTrackValue(safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(adInfo) ? "1" : "0");
                        }
                    } catch (Exception e) {
                        Debugger.showLog(new LogMessage(DeviceDataCollector.TAG, "Device is not having the latest gms installed for GoogleAdvertisingIdProvider.Please add dependency:  compile 'com.google.android.gms:play-services-ads:7.8.+' to your build.gradle!", 0, DebugCategory.ERROR));
                    } catch (NoClassDefFoundError e2) {
                        Debugger.showLog(new LogMessage(DeviceDataCollector.TAG, "Please add dependency:  compile 'com.google.android.gms:play-services-ads:7.8.+' to your build.gradle!", 0, DebugCategory.ERROR));
                    } catch (RuntimeException e3) {
                        Debugger.showLog(new LogMessage(DeviceDataCollector.TAG, "Please add dependency:  compile 'com.google.android.gms:play-services-ads:7.8.+' to your build.gradle!", 0, DebugCategory.ERROR));
                    }
                    return null;
                }
            }.execute();
            super.run();
        }
    }

    public final Context getContext() {
        return this.mContext;
    }
}
