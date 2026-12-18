package com.outfit7.funnetworks.agegate;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.consent.ConsentTool;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.IOException;
import java.util.Calendar;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes4.dex */
public class AgeGateInfo implements NonObfuscatable {
    private static final String CANT_TRACK_ENABLED_KEY = "enabled";
    private static final int COMMON_AGE_ADULT = 13;
    private static final String TAG = AgeGateInfo.class.getSimpleName();
    private static final String TRACKING_PREF_FILE = "AdTracking";
    protected Context mContext;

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

    public static int mustShowAgeGate(Context context) {
        switch (getAgeGateState(context)) {
            case AGE_GATE_NEVER_USED:
                com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "Show AgeGate");
                return 1;
            case AGE_GATE_FORCE_SHOW:
                com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "AgeGate forced");
                return 2;
            default:
                return 0;
        }
    }

    public static void setAdTrackingEnabledStatus(boolean adTrackingEnabledStatus, Context context) {
        context.getSharedPreferences(TRACKING_PREF_FILE, 0).edit().putBoolean("enabled", adTrackingEnabledStatus).apply();
    }

    private boolean isForceAgeGate() {
        SharedPreferences settings = this.mContext.getSharedPreferences("com.outfit7.agegate", 0);
        return settings.getString("forceAgeGateId", null) != null;
    }

    public boolean mustShowGenderGate() {
        return isUserOldEnoughLocal(getAgeGateYearOfBirth());
    }

    public void setUserGender(int gender) {
        setAgeGateUserGender(GenderGateState.getGenderGateStateByValue(gender));
    }

    public boolean getAgeGatePassed() {
        return getAgeGateState().equals(AgeGateState.AGE_GATE_PASSED);
    }

    public int getGridAgeTreshold() {
        try {
            GridJSON grid = (GridJSON) Util.JSONToObj(this.mContext, GridManager.FILE_JSON_RESPONSE, GridJSON.class);
            int treshold = grid.ageLimit.aGL;
            return treshold;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void verifyAgeGateStateFromGrid(Activity activity, BigQueryTracker tracker) {
        try {
            GridJSON grid = (GridJSON) Util.JSONToObj(this.mContext, GridManager.FILE_JSON_RESPONSE, GridJSON.class);
            if (grid.ageLimit.forceAgeGateId != null) {
                SharedPreferences settings = this.mContext.getSharedPreferences("com.outfit7.agegate", 0);
                if (!settings.getString("forceAgeGateId", "").equals(grid.ageLimit.forceAgeGateId)) {
                    settings.edit().putString("forceAgeGateId", grid.ageLimit.forceAgeGateId).apply();
                    setAgeGateState(AgeGateState.AGE_GATE_FORCE_SHOW, 0);
                    com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "Going to forcibly show AgeGate on the next run!");
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int year = getAgeGateYearOfBirth();
        setUserBirthYear(activity, tracker, year);
    }

    public boolean setUserBirthYear(Context context, BigQueryTracker tracker, int year) {
        if (year < 0) {
            year = 0;
        }
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "Setting user birth year: %s", (Object) Integer.valueOf(year));
        GridJSON grid = null;
        try {
            grid = (GridJSON) Util.JSONToObj(this.mContext, GridManager.FILE_JSON_RESPONSE, GridJSON.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        boolean gotGridAgeLimit = (grid == null || grid.ageLimit == null) ? false : true;
        AgeGateState ageGateState = AgeGateState.AGE_GATE_GRID_LIMIT_PENDING;
        if (gotGridAgeLimit) {
            ageGateState = isUserOldEnough(year, grid) ? AgeGateState.AGE_GATE_PASSED : AgeGateState.AGE_GATE_FAILED;
        }
        if (ageGateState == AgeGateState.AGE_GATE_FAILED && gotGridAgeLimit) {
            com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "User is underaged in particular country, forgetting age and gender");
            setAgeGateUserGender(GenderGateState.GENDER_GATE_UNDEFINED);
            year = 0;
        }
        AgeGateState ageGateStateOld = getAgeGateState();
        setAgeGateState(ageGateState, year);
        boolean ageGatePassed = getAgeGatePassed();
        if (ageGateStateOld != ageGateState) {
            if ((ageGateStateOld.equals(AgeGateState.AGE_GATE_NEVER_USED) || ageGateStateOld.equals(AgeGateState.AGE_GATE_GRID_LIMIT_PENDING) || ageGateStateOld.equals(AgeGateState.AGE_GATE_FORCE_SHOW)) && (ageGateState.equals(AgeGateState.AGE_GATE_PASSED) || ageGateState.equals(AgeGateState.AGE_GATE_FAILED))) {
                if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
                    Object[] objArr = new Object[3];
                    objArr[0] = ageGatePassed ? "yes" : "no";
                    objArr[1] = ageGatePassed ? Integer.valueOf(getAgeGateYearOfBirth()) : "null";
                    objArr[2] = Integer.valueOf(getGridAgeTreshold());
                    com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "eid:sharing-enabled, p1:%s p3:%s p4:%s", objArr);
                }
                BigQueryEvent.Builder bqEvent = new BigQueryEvent.Builder("app-features", BigQueryCommonEventParams.EventId.AgeGatePassed);
                bqEvent.setElapsedTime(GridManager.getGts(context));
                bqEvent.setP1(ageGatePassed ? "yes" : "no");
                if (ageGatePassed) {
                    bqEvent.setP3(Long.valueOf(getAgeGateYearOfBirth()));
                }
                bqEvent.setP4(Long.valueOf(getGridAgeTreshold()));
                if (ageGateStateOld.equals(AgeGateState.AGE_GATE_FORCE_SHOW)) {
                    bqEvent.setP5("force");
                }
                tracker.addEvent(bqEvent.build(context), true);
                tracker.sendEventsToBackend(true);
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.outfit7.funnetworks.agegate.AgeGateInfo.1
                @Override // java.lang.Runnable
                public void run() {
                    EventBus.getInstance().fireEvent(CommonEvents.AGEGATE_STATE_CHANGED, Boolean.valueOf(AgeGateInfo.this.getAgeGateState().equals(AgeGateState.AGE_GATE_PASSED)));
                }
            });
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.outfit7.agegate", 0);
        int preGridAgeGateThreshold = sharedPreferences.getInt("preGridAgeGateThreshold", -1);
        if (preGridAgeGateThreshold > 0 && getGridAgeTreshold() != preGridAgeGateThreshold && getGridAgeTreshold() != 0) {
            if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
                Object[] objArr2 = new Object[3];
                objArr2[0] = ageGatePassed ? "yes" : "no";
                objArr2[1] = ageGatePassed ? Integer.valueOf(getAgeGateYearOfBirth()) : "null";
                objArr2[2] = Integer.valueOf(getGridAgeTreshold());
                com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "eid:sharing-changed, p1:%s p3:%s p4:%s", objArr2);
            }
            BigQueryEvent.Builder bqEvent2 = new BigQueryEvent.Builder("app-features", "sharing-changed");
            bqEvent2.setElapsedTime(GridManager.getGts(context));
            bqEvent2.setP1(ageGatePassed ? "yes" : "no");
            if (ageGatePassed) {
                bqEvent2.setP3(Long.valueOf(getAgeGateYearOfBirth()));
            }
            bqEvent2.setP4(Long.valueOf(getGridAgeTreshold()));
            tracker.addEvent(bqEvent2.build(context), true);
            tracker.sendEventsToBackend(true);
        }
        sharedPreferences.edit().putInt("preGridAgeGateThreshold", getGridAgeTreshold()).apply();
        return mustShowGenderGate();
    }

    public static boolean getAdTrackingEnabledStatus(Context context) {
        return context.getSharedPreferences(TRACKING_PREF_FILE, 0).getBoolean("enabled", true);
    }

    /* JADX INFO: loaded from: classes.dex */
    protected static class GridJSON implements NonObfuscatable {

        @JsonProperty(GridManager.FB_USER_DATA)
        public uD uD = null;

        @JsonProperty("pC")
        public LegalAgeLimit ageLimit = null;

        public static class LegalAgeLimit implements NonObfuscatable {

            @JsonProperty("aGL")
            public int aGL = 13;

            @JsonProperty("ePLT")
            public boolean ePLT = false;

            @JsonProperty("fAG")
            public String forceAgeGateId = null;
        }

        public static class uD implements NonObfuscatable {

            @JsonProperty(GridManager.FB_USER_DATA_AGE_GATE_YEAR_OF_BIRTH)
            public String aGBY = null;

            @JsonProperty(GridManager.FB_USER_DATA_AGE_GATE_GENDER)
            public String aGG = null;
        }

        protected GridJSON() {
        }
    }

    public AgeGateInfo(Context context) {
        this.mContext = context;
    }

    private AgeGateInfo() {
    }

    public boolean didFailAgeGateInOtherApps() {
        return didFailAgeGateInOtherApps(this.mContext);
    }

    public static boolean didFailAgeGateInOtherApps(Context context) {
        try {
            GridJSON grid = (GridJSON) Util.JSONToObj(context, GridManager.FILE_JSON_RESPONSE, GridJSON.class);
            if (grid == null || grid.uD == null || grid.uD.aGBY == null) {
                return true;
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean canPassAge() {
        try {
            GridJSON grid = (GridJSON) Util.JSONToObj(this.mContext, GridManager.FILE_JSON_RESPONSE, GridJSON.class);
            if (grid != null && grid.ageLimit != null) {
                return isUserOldEnough(getAgeGateYearOfBirth(), grid);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean canPassGender() {
        try {
            GridJSON grid = (GridJSON) Util.JSONToObj(this.mContext, GridManager.FILE_JSON_RESPONSE, GridJSON.class);
            if (grid != null && grid.uD != null && grid.uD.aGG != null) {
                return true;
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setAgeGateState(AgeGateState ageGateState, int yearOfBirth) {
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "Setting Age gate state: %s; Year of birth: %s", ageGateState, Integer.valueOf(yearOfBirth));
        SharedPreferences settings = this.mContext.getSharedPreferences("com.outfit7.agegate", 0);
        if (ageGateState.getValue() != settings.getInt("ageGateResponse", AgeGateState.AGE_GATE_NEVER_USED.getValue())) {
            if (ageGateState != AgeGateState.AGE_GATE_CANCELLED || settings.getInt("ageGateResponse", AgeGateState.AGE_GATE_NEVER_USED.getValue()) == AgeGateState.AGE_GATE_NEVER_USED.getValue()) {
                SharedPreferences.Editor editor = settings.edit();
                editor.putInt("ageGateResponse", ageGateState.getValue());
                editor.putInt("ageGateYearOfBirth", yearOfBirth);
                editor.apply();
            }
        }
    }

    public int getAgeGateYearOfBirth() {
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "Getting year of birth from shared prefs");
        SharedPreferences settings = this.mContext.getSharedPreferences("com.outfit7.agegate", 0);
        return settings.getInt("ageGateYearOfBirth", 0);
    }

    public void setAgeGateUserGender(GenderGateState userGender) {
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "Setting gender: %s", (Object) userGender);
        SharedPreferences settings = this.mContext.getSharedPreferences("com.outfit7.agegate", 0);
        if (userGender != GenderGateState.GENDER_GATE_UNDEFINED) {
            settings.edit().putInt("ageGateGender", userGender.getValue()).apply();
        } else {
            settings.edit().remove("ageGateGender").apply();
        }
    }

    public GenderGateState getAgeGateUserGender() {
        SharedPreferences settings = this.mContext.getSharedPreferences("com.outfit7.agegate", 0);
        int genderGateResponse = settings.getInt("ageGateGender", GenderGateState.GENDER_GATE_UNDEFINED.getValue());
        return GenderGateState.getGenderGateStateByValue(genderGateResponse);
    }

    public AgeGateState getAgeGateState() {
        SharedPreferences settings = this.mContext.getSharedPreferences("com.outfit7.agegate", 0);
        int ageGateResponse = settings.getInt("ageGateResponse", AgeGateState.AGE_GATE_NEVER_USED.getValue());
        AgeGateState ageGateStateByValue = AgeGateState.getAgeGateStateByValue(ageGateResponse);
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "Response: %s", (Object) ageGateStateByValue);
        return ageGateStateByValue;
    }

    public static AgeGateState getAgeGateState(Context context) {
        SharedPreferences settings = context.getSharedPreferences("com.outfit7.agegate", 0);
        int ageGateResponse = settings.getInt("ageGateResponse", AgeGateState.AGE_GATE_NEVER_USED.getValue());
        AgeGateState ageGateStateByValue = AgeGateState.getAgeGateStateByValue(ageGateResponse);
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "Response: %s", (Object) ageGateStateByValue);
        return ageGateStateByValue;
    }

    private boolean isUserOldEnough(int year, GridJSON grid) {
        if (year == 0) {
            return false;
        }
        if (grid != null && grid.ageLimit != null) {
            int userAge = Calendar.getInstance().get(1) - year;
            return userAge > grid.ageLimit.aGL;
        }
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate==", "isUserOldEnough BE data missing, age gate should fail");
        return false;
    }

    private boolean isUserOldEnoughLocal(int year) {
        int userAge = Calendar.getInstance().get(1) - year;
        if (year == 0) {
            return false;
        }
        return userAge > 13;
    }

    public static boolean getStoredAgeGatePassed(Context activity) {
        SharedPreferences settings = activity.getSharedPreferences("com.outfit7.agegate", 0);
        return settings.getInt("ageGateResponse", AgeGateState.AGE_GATE_NEVER_USED.getValue()) == AgeGateState.AGE_GATE_PASSED.getValue();
    }

    public static boolean getStoredAgeGateForceShow(Context activity) {
        SharedPreferences settings = activity.getSharedPreferences("com.outfit7.agegate", 0);
        return settings.getInt("ageGateResponse", AgeGateState.AGE_GATE_NEVER_USED.getValue()) == AgeGateState.AGE_GATE_FORCE_SHOW.getValue();
    }

    public boolean isProviderAgeGatePassed(int providerAgeLimit) {
        if (providerAgeLimit <= 0) {
            return true;
        }
        int userYearOfBirth = getAgeGateYearOfBirth();
        if (userYearOfBirth == 0) {
            return false;
        }
        int userAge = Calendar.getInstance().get(1) - userYearOfBirth;
        return userAge > providerAgeLimit;
    }

    public boolean haveConsentForProvider(String provider) {
        if (TextUtils.isEmpty(provider)) {
            com.outfit7.funnetworks.util.Logger.error("Consent", "Provider name is null or empty. Missing setNetworkName() call in AdapterList when registering provider", (Throwable) new Exception("Provider name is null or empty. Missing setNetworkName() call in AdapterList when registering provider."));
            return false;
        }
        if (provider.toLowerCase().startsWith("s2s:")) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "S2S provider - skipping consent check. Must be checked later");
            return true;
        }
        return ConsentTool.getInstance(this.mContext).haveConsent(provider);
    }

    public boolean isGdprCountry() {
        return ConsentTool.getInstance(this.mContext).isGdprCountry();
    }

    public static AdapterSkipReason canTrackAppsFlyer(String adNetwork, Context context) {
        if (!getStoredAgeGatePassed(context)) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "User did not pass age by being over 13. Returning false for age gate");
            return AdapterSkipReason.AGE_GATE_FAILED;
        }
        try {
            AdvertisingIdClient.Info adInfo = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(context);
            if (adInfo == null || safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(adInfo)) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "AdTracking is disabled in Google settings. Returning false for age gate");
                return AdapterSkipReason.IBA_OPT_OUT_PHONE;
            }
        } catch (GooglePlayServicesNotAvailableException e) {
            e.printStackTrace();
        } catch (GooglePlayServicesRepairableException e2) {
            e2.printStackTrace();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        ConsentTool consentTool = ConsentTool.getInstance(context);
        if (consentTool.isGdprCountry()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Checking for GDPR consent");
            if (!consentTool.haveConsent(adNetwork)) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "User not consented");
                return AdapterSkipReason.CONSENT_FAILED;
            }
        } else {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Checking for IBA opt out");
            if (!getAdTrackingEnabledStatus(context)) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "AdTracking is disabled in app settings. Returning false for age gate");
                return AdapterSkipReason.IBA_OPT_OUT_SETTINGS;
            }
        }
        return AdapterSkipReason.PASSED;
    }
}
