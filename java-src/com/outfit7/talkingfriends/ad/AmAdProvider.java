package com.outfit7.talkingfriends.ad;

import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.mediation.NetworkExtras;
import com.google.android.gms.ads.mediation.admob.AdMobExtras;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.AgeGenderCheckHelper;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class AmAdProvider extends AdProviderBase<GridParams> {
    static final int ADTYPE_ADX = 1;
    static final int ADTYPE_ADX_13PLUS = 3;
    static final int ADTYPE_ADX_2ND = 2;
    static final int ADTYPE_ORDINARY = 0;
    private static volatile String DEVICE_ID;
    private static final String TAG = Logger.createTag(AmAdProvider.class, "AdmobAdProvider");
    private Condition adReceivedCond;
    private ReentrantLock adReceivedLock;
    private int adType;
    private AdView adView;
    private boolean canPassAge;
    private boolean canPassGender;
    private long lastAdDelivered;
    private long lastAdReceived;

    public static AdMobExtras safedk_AdMobExtras_init_3b368dedf6c16a524a4fe97ba7b5c6d7(Bundle p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/mediation/admob/AdMobExtras;-><init>(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/mediation/admob/AdMobExtras;-><init>(Landroid/os/Bundle;)V");
        AdMobExtras adMobExtras = new AdMobExtras(p0);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/mediation/admob/AdMobExtras;-><init>(Landroid/os/Bundle;)V");
        return adMobExtras;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_addNetworkExtras_33434bae260b5c29e31c10ce054fb194(AdRequest.Builder p0, NetworkExtras p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->addNetworkExtras(Lcom/google/android/gms/ads/mediation/NetworkExtras;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->addNetworkExtras(Lcom/google/android/gms/ads/mediation/NetworkExtras;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder builderAddNetworkExtras = p0.addNetworkExtras(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->addNetworkExtras(Lcom/google/android/gms/ads/mediation/NetworkExtras;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return builderAddNetworkExtras;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_addTestDevice_7d9116070cf0a27b9193644be11fba16(AdRequest.Builder p0, String p1) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->addTestDevice(Ljava/lang/String;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->addTestDevice(Ljava/lang/String;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        AdRequest.Builder builderAddTestDevice = p0.addTestDevice(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->addTestDevice(Ljava/lang/String;)Lcom/google/android/gms/ads/AdRequest$Builder;");
        return builderAddTestDevice;
    }

    public static AdRequest safedk_AdRequest$Builder_build_11fc242c8d745965dc8e562c52f60c87(AdRequest.Builder p0) {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;");
        AdRequest adRequestBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;");
        return adRequestBuild;
    }

    public static AdRequest.Builder safedk_AdRequest$Builder_init_39e01fc996dff7690b1f72596c583184() {
        com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V");
        AdRequest.Builder builder = new AdRequest.Builder();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V");
        return builder;
    }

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

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void setup() {
        if (this.adView != null) {
            super.setup();
            return;
        }
        final String unitId = getUnitId();
        if (TextUtils.isEmpty(unitId)) {
            throw new MissingAdProviderIdException(this);
        }
        if (this.is13plus) {
            BaseAdManager baseAdManager = this.adManager;
            if (!BaseAdManager.canUseOver13AdPositions()) {
                throw new AgeGateNotPassedException(this);
            }
        }
        if (this.is13plus) {
            BaseAdManager baseAdManager2 = this.adManager;
            if (BaseAdManager.canUseOver13AdPositions()) {
                this.canPassAge = AgeGenderCheckHelper.canPassAge(AdManager.getAdManagerCallback().getActivity());
                this.canPassGender = AgeGenderCheckHelper.canPassGender(AdManager.getAdManagerCallback().getActivity());
            }
        }
        this.adReceivedLock = new ReentrantLock();
        this.adReceivedCond = this.adReceivedLock.newCondition();
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AmAdProvider.1
                public static void safedk_AdView_setAdListener_a438c40ab60420c2b347b47adf8edb3c(AdView p0, AdListener p1) {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
                    if (DexBridge.isSDKEnabled(b.j)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
                        p0.setAdListener(p1);
                        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V");
                    }
                }

                public static void safedk_AdView_setAdSize_ac6b2c34801dc4f4b0a202ee50cdf98c(AdView p0, AdSize p1) {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
                    if (DexBridge.isSDKEnabled(b.j)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
                        p0.setAdSize(p1);
                        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V");
                    }
                }

                public static void safedk_AdView_setAdUnitId_2726da161410df04918f7897ba47dfb9(AdView p0, String p1) {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->setAdUnitId(Ljava/lang/String;)V");
                    if (DexBridge.isSDKEnabled(b.j)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->setAdUnitId(Ljava/lang/String;)V");
                        p0.setAdUnitId(p1);
                        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->setAdUnitId(Ljava/lang/String;)V");
                    }
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [com.outfit7.talkingfriends.ad.AmAdProvider$1$1] */
                public static C01721 safedk_AmAdProvider$1$1_init_db3f09dfaf875f9b69d3366549148012(AnonymousClass1 p0) {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/AmAdProvider$1$1;-><init>(Lcom/outfit7/talkingfriends/ad/AmAdProvider$1;)V");
                    if (!DexBridge.isSDKEnabled(b.j)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(b.j, "Lcom/outfit7/talkingfriends/ad/AmAdProvider$1$1;-><init>(Lcom/outfit7/talkingfriends/ad/AmAdProvider$1;)V");
                    ?? r2 = new AdListener() { // from class: com.outfit7.talkingfriends.ad.AmAdProvider.1.1
                        @Override // com.google.android.gms.ads.AdListener
                        public void onAdClosed() {
                        }

                        @Override // com.google.android.gms.ads.AdListener
                        public void onAdOpened() {
                            AmAdProvider.this.adClicked();
                        }

                        @Override // com.google.android.gms.ads.AdListener
                        public void onAdFailedToLoad(int errorCode) {
                            if (errorCode == 3) {
                                AmAdProvider.this.failReason = "fail-nofill";
                            } else {
                                AmAdProvider.this.failReason = "fail-other";
                            }
                            AmAdProvider.this.adReceivedLock.lock();
                            try {
                                AmAdProvider.this.adReceivedCond.signal();
                            } finally {
                                AmAdProvider.this.adReceivedLock.unlock();
                            }
                        }

                        @Override // com.google.android.gms.ads.AdListener
                        public void onAdLoaded() {
                            AmAdProvider.this.adReceivedLock.lock();
                            try {
                                AmAdProvider.this.lastAdReceived = System.currentTimeMillis();
                                AmAdProvider.this.adReceivedCond.signal();
                            } finally {
                                AmAdProvider.this.adReceivedLock.unlock();
                            }
                        }
                    };
                    startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/ad/AmAdProvider$1$1;-><init>(Lcom/outfit7/talkingfriends/ad/AmAdProvider$1;)V");
                    return r2;
                }

                public static AdSize safedk_getSField_AdSize_BANNER_fe70baacd7a9866a3214e552896b407e() {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: SField> Lcom/google/android/gms/ads/AdSize;->BANNER:Lcom/google/android/gms/ads/AdSize;");
                    if (!DexBridge.isSDKEnabled(b.j)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdSize;->BANNER:Lcom/google/android/gms/ads/AdSize;");
                    AdSize adSize = AdSize.BANNER;
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdSize;->BANNER:Lcom/google/android/gms/ads/AdSize;");
                    return adSize;
                }

                public static AdSize safedk_getSField_AdSize_LEADERBOARD_d26fc9e8d4220c60131a27e4795779b0() {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: SField> Lcom/google/android/gms/ads/AdSize;->LEADERBOARD:Lcom/google/android/gms/ads/AdSize;");
                    if (!DexBridge.isSDKEnabled(b.j)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdSize;->LEADERBOARD:Lcom/google/android/gms/ads/AdSize;");
                    AdSize adSize = AdSize.LEADERBOARD;
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdSize;->LEADERBOARD:Lcom/google/android/gms/ads/AdSize;");
                    return adSize;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AmAdProvider.this.adView = new AdView(AmAdProvider.this.adManager.getActivity());
                    safedk_AdView_setAdSize_ac6b2c34801dc4f4b0a202ee50cdf98c(AmAdProvider.this.adView, AmAdProvider.this.width == 728 ? safedk_getSField_AdSize_LEADERBOARD_d26fc9e8d4220c60131a27e4795779b0() : safedk_getSField_AdSize_BANNER_fe70baacd7a9866a3214e552896b407e());
                    safedk_AdView_setAdUnitId_2726da161410df04918f7897ba47dfb9(AmAdProvider.this.adView, unitId);
                    safedk_AdView_setAdListener_a438c40ab60420c2b347b47adf8edb3c(AmAdProvider.this.adView, safedk_AmAdProvider$1$1_init_db3f09dfaf875f9b69d3366549148012(this));
                    AmAdProvider.this.setupLayout(AmAdProvider.this.adView);
                    AmAdProvider.this.adReceivedLock.lock();
                    try {
                        AmAdProvider.this.adReceivedCond.signal();
                    } finally {
                        AmAdProvider.this.adReceivedLock.unlock();
                    }
                }
            });
            this.adReceivedCond.await();
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    public AmAdProvider(AdManager adManager, int width, int adType) {
        super(adManager, width);
        this.adType = adType;
        switch (adType) {
            case 0:
                this.name = BaseAdManager.AD_PROVIDER_ADMOB;
                break;
            case 1:
                this.name = BaseAdManager.AD_PROVIDER_ADX;
                break;
            case 2:
                this.name = BaseAdManager.AD_PROVIDER_ADX_2ND;
                break;
            case 3:
                this.name = BaseAdManager.AD_PROVIDER_ADX_13PLUS;
                this.is13plus = true;
                break;
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected View getAdView() {
        return this.adView;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean requestFreshAd() {
        if (this.lastAdDelivered != this.lastAdReceived) {
            this.lastAdDelivered = this.lastAdReceived;
            return true;
        }
        if (this.is13plus) {
            BaseAdManager baseAdManager = this.adManager;
            if (!BaseAdManager.canUseOver13AdPositions()) {
                Logger.warning(TAG, "not fetching new %s 13+ banner ad as we are not allowed to use 13+ banners", (Object) TAG);
                return false;
            }
        }
        this.adReceivedLock.lock();
        try {
            Bundle bundle = new Bundle();
            if (this.adManager.useCMAds()) {
                bundle.putInt("tag_for_child_directed_treatment", 1);
            }
            AdMobExtras extras = safedk_AdMobExtras_init_3b368dedf6c16a524a4fe97ba7b5c6d7(bundle);
            AdRequest.Builder adRequestBuilder = safedk_AdRequest$Builder_init_39e01fc996dff7690b1f72596c583184();
            safedk_AdRequest$Builder_addNetworkExtras_33434bae260b5c29e31c10ce054fb194(adRequestBuilder, extras);
            if (super.isTestMode()) {
                safedk_AdRequest$Builder_addTestDevice_7d9116070cf0a27b9193644be11fba16(adRequestBuilder, getAndSetDeviceIdinMD5());
            }
            if (this.canPassAge) {
                int yob = AdManager.getAgeGateYearOfBirth(this.adManager.getActivity());
                if (yob > 0) {
                    safedk_AdRequest$Builder_setBirthday_5ce39a7c60d3fb320f8ab5d3ae5be4d3(adRequestBuilder, new GregorianCalendar(AdManager.getAgeGateYearOfBirth(this.adManager.getActivity()), 1, 1).getTime());
                }
            }
            if (this.canPassGender) {
                int gender = AdManager.getAgeGateUserGender(this.adManager.getActivity());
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
            final AdRequest adRequest = safedk_AdRequest$Builder_build_11fc242c8d745965dc8e562c52f60c87(adRequestBuilder);
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AmAdProvider.2
                public static void safedk_AdView_loadAd_24836f84fae859f78c9e17d8327adfbe(AdView p0, AdRequest p1) {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/AdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
                    if (DexBridge.isSDKEnabled(b.j)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/AdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
                        p0.loadAd(p1);
                        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/AdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        safedk_AdView_loadAd_24836f84fae859f78c9e17d8327adfbe(AmAdProvider.this.adView, adRequest);
                    } catch (NoClassDefFoundError e) {
                        AmAdProvider.this.adReceivedLock.lock();
                        try {
                            AmAdProvider.this.failReason = "fail-other";
                            AmAdProvider.this.adReceivedCond.signal();
                        } finally {
                            AmAdProvider.this.adReceivedLock.unlock();
                        }
                    }
                }
            });
            if (!this.adReceivedCond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                this.failReason = "fail-timeout";
            } else if (this.lastAdDelivered != this.lastAdReceived) {
                return requestFreshAd();
            }
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
        return false;
    }

    public static String getAndSetDeviceIdinMD5() {
        if (DEVICE_ID == null) {
            try {
                String android_id = Settings.Secure.getString(AdManager.getAdManagerCallback().getActivity().getContentResolver(), "android_id");
                DEVICE_ID = AdProviderBase.md5(android_id).toUpperCase(Locale.US);
                Logger.debug("==1433==", "AdMob test device ID = %s", (Object) DEVICE_ID);
            } catch (Exception e) {
            }
        }
        return DEVICE_ID;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public String getName() {
        String suffix = "";
        switch (this.adType) {
            case 1:
                suffix = "-adx";
                break;
            case 2:
                suffix = "-adx-2nd";
                break;
            case 3:
                suffix = "-adx-13plus";
                break;
        }
        return super.getName() + suffix;
    }

    private String getUnitId() {
        if (getGridParams().placement != null) {
            return getGridParams().placement;
        }
        switch (this.adType) {
            case 0:
                String id = AdParams.AdMob.licenceKey;
                return id;
            case 1:
                String id2 = AdParams.AdMob.adXBannerID;
                return id2;
            case 2:
                String id3 = AdParams.AdMob.adX_2nd_BannerID;
                return id3;
            case 3:
                String id4 = AdParams.AdMob.adXBannerId13Plus;
                return id4;
            default:
                return null;
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public int getFingerPrint() {
        if (this.adType == 2) {
            return 36;
        }
        if (this.adType == 3) {
            return 44;
        }
        return super.getFingerPrint();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    public GridParams newGridParams() {
        return new GridParams();
    }
}
