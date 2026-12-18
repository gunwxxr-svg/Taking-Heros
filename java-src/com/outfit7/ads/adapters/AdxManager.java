package com.outfit7.ads.adapters;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import com.google.android.gms.ads.doubleclick.PublisherAdRequest;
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

/* JADX INFO: loaded from: classes2.dex */
public class AdxManager {
    private static final String TAG = Logger.createTag(AdxManager.class);

    public static PublisherAdRequest.Builder safedk_PublisherAdRequest$Builder_setBirthday_67dcd9fcb7e70aea49bd614bc4d321f3(PublisherAdRequest.Builder p0, Date p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->setBirthday(Ljava/util/Date;)Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->setBirthday(Ljava/util/Date;)Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;");
        PublisherAdRequest.Builder birthday = p0.setBirthday(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->setBirthday(Ljava/util/Date;)Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;");
        return birthday;
    }

    public static PublisherAdRequest.Builder safedk_PublisherAdRequest$Builder_setGender_713011b99fde9027c90ec53e409435af(PublisherAdRequest.Builder p0, int p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->setGender(I)Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->setGender(I)Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;");
        PublisherAdRequest.Builder gender = p0.setGender(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->setGender(I)Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;");
        return gender;
    }

    public static PublisherAdRequest.Builder safedk_PublisherAdRequest$Builder_tagForChildDirectedTreatment_d35d014cb4873d53fb0bc317b6b13de8(PublisherAdRequest.Builder p0, boolean p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->tagForChildDirectedTreatment(Z)Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->tagForChildDirectedTreatment(Z)Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;");
        PublisherAdRequest.Builder builderTagForChildDirectedTreatment = p0.tagForChildDirectedTreatment(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;->tagForChildDirectedTreatment(Z)Lcom/google/android/gms/ads/doubleclick/PublisherAdRequest$Builder;");
        return builderTagForChildDirectedTreatment;
    }

    static synchronized void setIBA(Adapter adapter, PublisherAdRequest.Builder adRequestBuilder, Bundle bundle, String coppaDynamic) {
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

    static synchronized void setContextualAdSettings(Adapter adapter, AgeGateInfo ageGateInfo, PublisherAdRequest.Builder adRequestBuilder, Bundle bundle, String coppaDynamic) {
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

    private static synchronized void setAgeAndGender(PublisherAdRequest.Builder adRequestBuilder, AgeGateInfo ageGateInfo) {
        if (ageGateInfo.canPassAge()) {
            int yob = ageGateInfo.getAgeGateYearOfBirth();
            if (yob > 0) {
                safedk_PublisherAdRequest$Builder_setBirthday_67dcd9fcb7e70aea49bd614bc4d321f3(adRequestBuilder, new GregorianCalendar(ageGateInfo.getAgeGateYearOfBirth(), 1, 1).getTime());
            }
        }
        if (ageGateInfo.canPassGender()) {
            int gender = ageGateInfo.getAgeGateUserGender().getValue();
            if (gender == 0) {
                safedk_PublisherAdRequest$Builder_setGender_713011b99fde9027c90ec53e409435af(adRequestBuilder, 0);
            }
            if (gender == 1) {
                safedk_PublisherAdRequest$Builder_setGender_713011b99fde9027c90ec53e409435af(adRequestBuilder, 1);
            }
            if (gender == 2) {
                safedk_PublisherAdRequest$Builder_setGender_713011b99fde9027c90ec53e409435af(adRequestBuilder, 2);
            }
        }
    }

    private static synchronized void setChildDirectedInfo(boolean gdprValue, boolean isGdprCountry, Bundle bundle, PublisherAdRequest.Builder adRequestBuilder) {
        try {
            if (isGdprCountry) {
                bundle.putBoolean("tag_for_under_age_of_consent", gdprValue);
            } else {
                safedk_PublisherAdRequest$Builder_tagForChildDirectedTreatment_d35d014cb4873d53fb0bc317b6b13de8(adRequestBuilder, gdprValue);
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
