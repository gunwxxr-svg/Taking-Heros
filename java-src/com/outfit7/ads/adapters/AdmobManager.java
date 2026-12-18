package com.outfit7.ads.adapters;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import com.google.android.gms.ads.AdRequest;
import com.outfit7.ads.interfaces.Adapter;
import com.outfit7.ads.utils.AgeGateInfo;
import com.outfit7.ads.utils.Util;
import com.outfit7.funnetworks.util.Logger;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class AdmobManager {
    private static final String TAG = Logger.createTag(AdmobBannerAdapter.class);

    public static AdRequest.Builder safedk_AdRequest$Builder_setBirthday_5ce39a7c60d3fb320f8ab5d3ae5be4d3(AdRequest.Builder p0, Date p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->setBirthday(Ljava/util/Date;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->setBirthday(Ljava/util/Date;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder birthday = p0.setBirthday(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->setBirthday(Ljava/util/Date;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return birthday;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_setGender_36e178a9df6377bae05df7cd7707c17f(AdRequest.Builder p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->setGender(I)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->setGender(I)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder gender = p0.setGender(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->setGender(I)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return gender;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_tagForChildDirectedTreatment_a43c8ae65d40cd26530f6966e7356e02(AdRequest.Builder p0, boolean p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->tagForChildDirectedTreatment(Z)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->tagForChildDirectedTreatment(Z)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder builderTagForChildDirectedTreatment = p0.tagForChildDirectedTreatment(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->tagForChildDirectedTreatment(Z)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return builderTagForChildDirectedTreatment;
    }

    static synchronized void setIBA(Adapter adapter, AdRequest.Builder adRequestBuilder, Bundle bundle, String coppaDynamic) {
        AgeGateInfo ageGateInfo = adapter.getAgeGateInfo();
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "adapter = %s coppa = %s", adapter.getName(), coppaDynamic);
            Logger.debug(TAG, "adapter = %s adapterIsIBAMode = %s", adapter.getName(), Boolean.valueOf(adapter.isIBAMode()));
            Logger.debug(TAG, "adapter = %s adapterIsIBAFiltersPassed = %s", adapter.getName(), Boolean.valueOf(adapter.isIBAFiltersPassed()));
        }
        if (adapter.isIBAMode()) {
            setAgeAndGender(adRequestBuilder, ageGateInfo);
            setChildDirectedInfo(false, ageGateInfo.isGdprCountry(), bundle, adRequestBuilder);
        } else {
            setContextualAdSettings(adapter, ageGateInfo, adRequestBuilder, bundle, coppaDynamic);
        }
    }

    static synchronized void setContextualAdSettings(Adapter adapter, AgeGateInfo ageGateInfo, AdRequest.Builder adRequestBuilder, Bundle bundle, String coppaDynamic) {
        if (adapter.isIBAFiltersPassed()) {
            if (coppaDynamic != null && coppaDynamic.equals("eval")) {
                setAgeAndGender(adRequestBuilder, ageGateInfo);
                setChildDirectedInfo(false, ageGateInfo.isGdprCountry(), bundle, adRequestBuilder);
            } else if (coppaDynamic == null) {
                setChildDirectedInfo(true, ageGateInfo.isGdprCountry(), bundle, adRequestBuilder);
            }
        } else {
            setChildDirectedInfo(true, ageGateInfo.isGdprCountry(), bundle, adRequestBuilder);
        }
    }

    private static synchronized void setAgeAndGender(AdRequest.Builder adRequestBuilder, AgeGateInfo ageGateInfo) {
        if (ageGateInfo.canPassAge()) {
            int yob = ageGateInfo.getAgeGateYearOfBirth();
            if (yob > 0) {
                safedk_AdRequest$Builder_setBirthday_5ce39a7c60d3fb320f8ab5d3ae5be4d3(adRequestBuilder, new GregorianCalendar(ageGateInfo.getAgeGateYearOfBirth(), 1, 1).getTime());
            }
        }
        if (ageGateInfo.canPassGender()) {
            int gender = ageGateInfo.getAgeGateUserGender().getValue();
            if (gender == 0) {
                safedk_AdRequest$Builder_setGender_36e178a9df6377bae05df7cd7707c17f(adRequestBuilder, 0);
            }
            if (gender == 1) {
                safedk_AdRequest$Builder_setGender_36e178a9df6377bae05df7cd7707c17f(adRequestBuilder, 1);
            }
            if (gender == 2) {
                safedk_AdRequest$Builder_setGender_36e178a9df6377bae05df7cd7707c17f(adRequestBuilder, 2);
            }
        }
    }

    private static synchronized void setChildDirectedInfo(boolean gdprValue, boolean isGdprCountry, Bundle bundle, AdRequest.Builder adRequestBuilder) {
        try {
            if (isGdprCountry) {
                bundle.putBoolean("tag_for_under_age_of_consent", gdprValue);
            } else {
                safedk_AdRequest$Builder_tagForChildDirectedTreatment_a43c8ae65d40cd26530f6966e7356e02(adRequestBuilder, gdprValue);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    static synchronized String getAndSetDeviceIdinMD5(Context context, String testDeviceId) {
        if (testDeviceId == null) {
            try {
                String android_id = Settings.Secure.getString(context.getContentResolver(), "android_id");
                testDeviceId = Util.getMd5(android_id).toUpperCase(Locale.US);
            } catch (Exception e) {
            }
        }
        return testDeviceId;
    }
}
