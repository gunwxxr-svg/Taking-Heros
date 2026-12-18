package com.outfit7.talkingfriends.ad;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class FBAdProvider extends AdProviderBase<GridParams> implements AdListener {
    static final int ADTYPE_ORDINARY = 0;
    private static final String DEVICE_ID_HASH_PREFS_KEY = "deviceIdHash";
    private static final String PREFS_NAME = "FBAdPrefs";
    private static final String TAG = Logger.createTag(AmAdProvider.class);
    private Condition adReceivedCond;
    private ReentrantLock adReceivedLock;
    private AdSize adSize;
    private int adType;
    private AdView adView;
    private long lastAdDelivered;
    private long lastAdReceived;

    public static String safedk_AdError_getErrorMessage_6460d6ca22316b5c88800abfef55cfb6(AdError p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdError;->getErrorMessage()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdError;->getErrorMessage()Ljava/lang/String;");
        String errorMessage = p0.getErrorMessage();
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdError;->getErrorMessage()Ljava/lang/String;");
        return errorMessage;
    }

    public static ViewParent safedk_AdView_getParent_4fa8852b2880bf73de3ef0f5d76c6a52(AdView p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdView;->getParent()Landroid/view/ViewParent;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (ViewParent) DexBridge.generateEmptyObject("Landroid/view/ViewParent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->getParent()Landroid/view/ViewParent;");
        ViewParent parent = p0.getParent();
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->getParent()Landroid/view/ViewParent;");
        return parent;
    }

    public static AdError safedk_getSField_AdError_NO_FILL_7a1d844cb246829c83bf23d2ca84f635() {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: SField> Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
        AdError adError = AdError.NO_FILL;
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
        return adError;
    }

    public static String getTestID(Context context) {
        SharedPreferences adPrefs = context.getSharedPreferences(PREFS_NAME, 0);
        return adPrefs.getString(DEVICE_ID_HASH_PREFS_KEY, null);
    }

    public FBAdProvider(AdManager adManager, int width, int adType) {
        super(adManager, width);
        this.adType = adType;
        this.name = "facebook";
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void setup() {
        if (this.adView != null) {
            super.setup();
            return;
        }
        if (getId() == null) {
            throw new MissingAdProviderIdException(this);
        }
        this.adReceivedLock = new ReentrantLock();
        this.adReceivedCond = this.adReceivedLock.newCondition();
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.FBAdProvider.1
                public static void safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(String p0) {
                    com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
                    if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
                        AdSettings.addTestDevice(p0);
                        startTimeStats.stopMeasure("Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
                    }
                }

                public static void safedk_AdView_setAdListener_969e71764602f8eb39e69e12c28cf145(AdView p0, AdListener p1) {
                    com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdView;->setAdListener(Lcom/facebook/ads/AdListener;)V");
                    if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->setAdListener(Lcom/facebook/ads/AdListener;)V");
                        p0.setAdListener(p1);
                        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->setAdListener(Lcom/facebook/ads/AdListener;)V");
                    }
                }

                public static AdSize safedk_getSField_AdSize_BANNER_HEIGHT_50_bba980e0f0649526974600c3bf3bece8() {
                    com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: SField> Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_50:Lcom/facebook/ads/AdSize;");
                    if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_50:Lcom/facebook/ads/AdSize;");
                    AdSize adSize = AdSize.BANNER_HEIGHT_50;
                    startTimeStats.stopMeasure("Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_50:Lcom/facebook/ads/AdSize;");
                    return adSize;
                }

                public static AdSize safedk_getSField_AdSize_BANNER_HEIGHT_90_1d8167b7e81b0a1301d82cb90730c51a() {
                    com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: SField> Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_90:Lcom/facebook/ads/AdSize;");
                    if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_90:Lcom/facebook/ads/AdSize;");
                    AdSize adSize = AdSize.BANNER_HEIGHT_90;
                    startTimeStats.stopMeasure("Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_90:Lcom/facebook/ads/AdSize;");
                    return adSize;
                }

                @Override // java.lang.Runnable
                public void run() {
                    String id;
                    if (FBAdProvider.this.adManager.runAdsInTestMode() && (id = FBAdProvider.getTestID(FBAdProvider.this.adManager.getActivity())) != null) {
                        safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(id);
                    }
                    FBAdProvider.this.adSize = FBAdProvider.this.width == 728 ? safedk_getSField_AdSize_BANNER_HEIGHT_90_1d8167b7e81b0a1301d82cb90730c51a() : safedk_getSField_AdSize_BANNER_HEIGHT_50_bba980e0f0649526974600c3bf3bece8();
                    FBAdProvider.this.adView = new AdView(FBAdProvider.this.adManager.getActivity(), FBAdProvider.this.getId(), FBAdProvider.this.adSize);
                    safedk_AdView_setAdListener_969e71764602f8eb39e69e12c28cf145(FBAdProvider.this.adView, FBAdProvider.this);
                    RelativeLayout topLevel = FBAdProvider.this.createTopLevel(FBAdProvider.this.adView);
                    AdView adView = FBAdProvider.this.adView;
                    if (adView != null) {
                        topLevel.addView(adView);
                    }
                    FBAdProvider.this.setupLayout(topLevel);
                    FBAdProvider.this.adReceivedLock.lock();
                    try {
                        FBAdProvider.this.adReceivedCond.signal();
                    } finally {
                        FBAdProvider.this.adReceivedLock.unlock();
                    }
                }
            });
            this.adReceivedCond.await();
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected View getAdView() {
        return (View) safedk_AdView_getParent_4fa8852b2880bf73de3ef0f5d76c6a52(this.adView);
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean requestFreshAd() {
        if (this.lastAdDelivered != this.lastAdReceived) {
            this.lastAdDelivered = this.lastAdReceived;
            return true;
        }
        O7AdInfo o7AdInfo = AdManager.getAdInfo(AdManager.getAdManagerCallback().getActivity());
        if (AdManager.isAdTrackingDisabled() || o7AdInfo.isLAT) {
            Logger.debug("requestFreshAd", "can't use FB");
            return false;
        }
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.FBAdProvider.2
                public static void safedk_AdView_loadAd_0ffc0eb4e1ac99eb35ef2f3a8ab7e50a(AdView p0) {
                    com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdView;->loadAd()V");
                    if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->loadAd()V");
                        p0.loadAd();
                        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->loadAd()V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    safedk_AdView_loadAd_0ffc0eb4e1ac99eb35ef2f3a8ab7e50a(FBAdProvider.this.adView);
                }
            });
            if (!this.adReceivedCond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                this.failReason = "fail-timeout";
            } else if (this.lastAdDelivered != this.lastAdReceived) {
                return requestFreshAd();
            }
            return false;
        } catch (InterruptedException e) {
            return false;
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public boolean isEnabled() {
        BaseAdManager baseAdManager = this.adManager;
        int ageGateState = BaseAdManager.getAgeGateState();
        if (this.adManager.isAgeGateOptIn()) {
            return ageGateState == 1;
        }
        return ageGateState != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getId() {
        return getGridParams().placement;
    }

    @Override // com.facebook.ads.AdListener
    public void onError(Ad ad, AdError errorCode) {
        Logger.debug("==330==", "onError = %s", (Object) safedk_AdError_getErrorMessage_6460d6ca22316b5c88800abfef55cfb6(errorCode));
        if (errorCode == safedk_getSField_AdError_NO_FILL_7a1d844cb246829c83bf23d2ca84f635()) {
            this.failReason = "fail-nofill";
        } else {
            this.failReason = "fail-other";
        }
        this.adReceivedLock.lock();
        try {
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.facebook.ads.AdListener
    public void onAdLoaded(Ad ad) {
        Logger.debug("==330==", "onAdLoaded");
        this.adReceivedLock.lock();
        try {
            this.lastAdReceived = System.currentTimeMillis();
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.facebook.ads.AdListener
    public void onAdClicked(Ad ad) {
        Logger.debug("==330==", "onAdClicked");
        adClicked();
    }

    @Override // com.facebook.ads.AdListener
    public void onLoggingImpression(Ad ad) {
        Logger.debug("==330==", "onLoggingImpression");
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public String getName() {
        return super.getName() + (this.adType == 0 ? "" : "-o7mediation");
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement = AdParams.FBAds.bannerID;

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
