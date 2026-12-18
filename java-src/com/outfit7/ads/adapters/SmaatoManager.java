package com.outfit7.ads.adapters;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.outfit7.ads.interfaces.Adapter;
import com.outfit7.ads.utils.AgeGateInfo;
import com.outfit7.funnetworks.util.Logger;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.internal.requests.settings.UserSettings;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
class SmaatoManager {
    private static final String CONSENT_STRING = "1";
    private static final String IAB_CONSENT_CONSENT_STRING = "IABConsent_ConsentString";
    private static final String IAB_CONSENT_SUBJECT_TO_GDPR = "IABConsent_SubjectToGDPR";
    private static final String TAG = Logger.createTag(SmaatoBannerAdapter.class);

    public static void safedk_UserSettings_setAge_75d45959d4c45f29af66473295fbeb44(UserSettings p0, int p1) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;->setAge(I)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;->setAge(I)V");
            p0.setAge(p1);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;->setAge(I)V");
        }
    }

    public static void safedk_UserSettings_setCOPPA_00548d2b940911901e77363a9aa92f69(UserSettings p0, boolean p1) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;->setCOPPA(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;->setCOPPA(Z)V");
            p0.setCOPPA(p1);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;->setCOPPA(Z)V");
        }
    }

    public static void safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(UserSettings p0, UserSettings.Gender p1) {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
            p0.setUserGender(p1);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings;->setUserGender(Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;)V");
        }
    }

    public static UserSettings.Gender safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75() {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        UserSettings.Gender gender = UserSettings.Gender.FEMALE;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->FEMALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        return gender;
    }

    public static UserSettings.Gender safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482() {
        com.safedk.android.utils.Logger.d("SmaatoSOMASDK|SafeDK: SField> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (UserSettings.Gender) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        UserSettings.Gender gender = UserSettings.Gender.MALE;
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;->MALE:Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;");
        return gender;
    }

    SmaatoManager() {
    }

    protected static void setIBA(Adapter adapter, UserSettings userSettings) {
        String consentString = null;
        if (adapter.isIBAMode()) {
            if (adapter.getAgeGateInfo().isGdprCountry()) {
                consentString = "1";
            }
            setAgeAndSex(adapter, userSettings);
        }
        setCoppa(adapter, userSettings);
        addGdprToPreferences(adapter, consentString);
    }

    private static void addGdprToPreferences(Adapter adapter, String consentString) {
        String subjectToGDPR = String.valueOf(adapter.getAgeGateInfo().isGdprCountry() ? 1 : 0);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(adapter.getApplicationContext());
        SharedPreferences.Editor prefsEditor = defaultSharedPreferences.edit();
        prefsEditor.putString(IAB_CONSENT_SUBJECT_TO_GDPR, subjectToGDPR);
        prefsEditor.putString(IAB_CONSENT_CONSENT_STRING, consentString);
        prefsEditor.apply();
        Logger.debug(TAG, "%s: %s", IAB_CONSENT_SUBJECT_TO_GDPR, subjectToGDPR);
        Logger.debug(TAG, "%s: %s", IAB_CONSENT_CONSENT_STRING, consentString);
    }

    private static void setCoppa(Adapter adapter, UserSettings userSettings) {
        safedk_UserSettings_setCOPPA_00548d2b940911901e77363a9aa92f69(userSettings, !adapter.isIBAMode());
    }

    private static void setAgeAndSex(Adapter adapter, UserSettings userSettings) {
        AgeGateInfo ageGateInfo = adapter.getAgeGateInfo();
        if (ageGateInfo.canPassAge()) {
            int yob = ageGateInfo.getAgeGateYearOfBirth();
            if (yob > 0) {
                int age = Calendar.getInstance().get(1) - yob;
                safedk_UserSettings_setAge_75d45959d4c45f29af66473295fbeb44(userSettings, age);
            }
            if (ageGateInfo.canPassGender()) {
                int gender = ageGateInfo.getAgeGateUserGender().getValue();
                if (gender == 1) {
                    safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(userSettings, safedk_getSField_UserSettings$Gender_MALE_dc656c5679684d585da20d58f5794482());
                } else if (gender == 2) {
                    safedk_UserSettings_setUserGender_d2016ed785a36f2b0dd28373b6bf2e20(userSettings, safedk_getSField_UserSettings$Gender_FEMALE_56682cdf537e6f77758a3b80d1634c75());
                }
            }
        }
    }
}
