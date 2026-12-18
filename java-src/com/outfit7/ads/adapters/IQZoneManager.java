package com.outfit7.ads.adapters;

import com.outfit7.ads.interfaces.Adapter;
import com.outfit7.ads.utils.AgeGateInfo;
import com.p002iqzone.android.IQzoneAds;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
class IQZoneManager {
    public static void safedk_IQzoneAds_addUserData_6919cd5d8a143a61d462a0b3075ae294(String p0, String p1) {
        Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneAds;->addUserData(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneAds;->addUserData(Ljava/lang/String;Ljava/lang/String;)V");
            IQzoneAds.addUserData(p0, p1);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneAds;->addUserData(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public static void safedk_IQzoneAds_updateGDPR_4fb24b0ec98409940bcd2f22f294c13c(boolean p0, boolean p1) {
        Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneAds;->updateGDPR(ZZ)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneAds;->updateGDPR(ZZ)V");
            IQzoneAds.updateGDPR(p0, p1);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneAds;->updateGDPR(ZZ)V");
        }
    }

    IQZoneManager() {
    }

    static synchronized void updateGDPR(Adapter adapter) {
        int yob;
        if (adapter.isIBAMode()) {
            AgeGateInfo ageGateInfo = adapter.getAgeGateInfo();
            if (ageGateInfo.isGdprCountry()) {
                safedk_IQzoneAds_updateGDPR_4fb24b0ec98409940bcd2f22f294c13c(ageGateInfo.haveConsentForProvider(adapter.getNetworkName().toString()), true);
            } else {
                safedk_IQzoneAds_updateGDPR_4fb24b0ec98409940bcd2f22f294c13c(true, false);
            }
            if (ageGateInfo.canPassAge() && (yob = ageGateInfo.getAgeGateYearOfBirth()) > 0) {
                int age = Calendar.getInstance().get(1) - yob;
                safedk_IQzoneAds_addUserData_6919cd5d8a143a61d462a0b3075ae294("AGE", "" + age);
            }
            if (ageGateInfo.canPassGender()) {
                int gender = ageGateInfo.getAgeGateUserGender().getValue();
                if (gender == 1) {
                    safedk_IQzoneAds_addUserData_6919cd5d8a143a61d462a0b3075ae294("GENDER", "m");
                }
                if (gender == 2) {
                    safedk_IQzoneAds_addUserData_6919cd5d8a143a61d462a0b3075ae294("GENDER", "f");
                }
            }
        }
    }
}
