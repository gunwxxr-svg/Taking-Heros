package com.outfit7.talkingfriends;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdsManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.ad.AdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookGamewallAdsSource implements NativeAdsManager.Listener {
    private static final String DEVICE_ID_HASH_PREFS_KEY = "deviceIdHash";
    private static final String PREFS_NAME = "FBAdPrefs";
    private static final String TAG = Logger.createTag(FacebookGamewallAdsSource.class);
    public FacebookGamewallListener adsReceived;
    private NativeAdsManager manager;
    private List<NativeAd> nativeAds = new ArrayList();
    private String placementId;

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

    public static void safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(String p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
            AdSettings.addTestDevice(p0);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdSettings;->addTestDevice(Ljava/lang/String;)V");
        }
    }

    public static int safedk_NativeAdsManager_getUniqueNativeAdCount_26c84a8c534dd53109a8cd4c76cbd4dc(NativeAdsManager p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAdsManager;->getUniqueNativeAdCount()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdsManager;->getUniqueNativeAdCount()I");
        int uniqueNativeAdCount = p0.getUniqueNativeAdCount();
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdsManager;->getUniqueNativeAdCount()I");
        return uniqueNativeAdCount;
    }

    public static NativeAdsManager safedk_NativeAdsManager_init_9beae7412574c4776099e6161263462f(Context p0, String p1, int p2) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAdsManager;-><init>(Landroid/content/Context;Ljava/lang/String;I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdsManager;-><init>(Landroid/content/Context;Ljava/lang/String;I)V");
        NativeAdsManager nativeAdsManager = new NativeAdsManager(p0, p1, p2);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdsManager;-><init>(Landroid/content/Context;Ljava/lang/String;I)V");
        return nativeAdsManager;
    }

    public static void safedk_NativeAdsManager_loadAds_72c278608463f8ad195b02f2196a5212(NativeAdsManager p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAdsManager;->loadAds()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdsManager;->loadAds()V");
            p0.loadAds();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdsManager;->loadAds()V");
        }
    }

    public static NativeAd safedk_NativeAdsManager_nextNativeAd_d70d10f005219e83a90442a2ef860a07(NativeAdsManager p0) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAdsManager;->nextNativeAd()Lcom/facebook/ads/NativeAd;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (NativeAd) DexBridge.generateEmptyObject("Lcom/facebook/ads/NativeAd;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdsManager;->nextNativeAd()Lcom/facebook/ads/NativeAd;");
        NativeAd nativeAdNextNativeAd = p0.nextNativeAd();
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdsManager;->nextNativeAd()Lcom/facebook/ads/NativeAd;");
        return nativeAdNextNativeAd;
    }

    public static void safedk_NativeAdsManager_setListener_f5eed31b440fa9a78a322674045ec3c9(NativeAdsManager p0, NativeAdsManager.Listener p1) {
        com.safedk.android.utils.Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAdsManager;->setListener(Lcom/facebook/ads/NativeAdsManager$Listener;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdsManager;->setListener(Lcom/facebook/ads/NativeAdsManager$Listener;)V");
            p0.setListener(p1);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdsManager;->setListener(Lcom/facebook/ads/NativeAdsManager$Listener;)V");
        }
    }

    public FacebookGamewallAdsSource(Context ctx, String placementId) {
        this.placementId = placementId;
        if (isInTestMode()) {
            String id = getTestID(ctx);
            if (id != null) {
                safedk_AdSettings_addTestDevice_412d0f75cf22d26eb106f1345b70f1db(id);
            }
            this.placementId = "YOUR_PLACEMENT_ID";
        }
    }

    public void setFacebookGamewallListener(FacebookGamewallListener action) {
        this.adsReceived = action;
    }

    public static String getTestID(Context context) {
        SharedPreferences adPrefs = context.getSharedPreferences(PREFS_NAME, 0);
        return adPrefs.getString(DEVICE_ID_HASH_PREFS_KEY, null);
    }

    boolean isInTestMode() {
        return AdManager.getAdManagerCallback().getAdManager().runAdsInTestMode();
    }

    public void requestNewAds(Context ctx, int howMany) {
        if (this.placementId == null) {
            if (Logger.isDebugEnabled()) {
                Logger.error(TAG, "Missing id for Bee7 Gamewall Facebook ads", (Throwable) new Exception());
            }
            this.adsReceived.onAdsFailed("Missing id for Bee7 Gamewall Facebook ads.");
        } else {
            this.manager = safedk_NativeAdsManager_init_9beae7412574c4776099e6161263462f(ctx, this.placementId, howMany);
            safedk_NativeAdsManager_setListener_f5eed31b440fa9a78a322674045ec3c9(this.manager, this);
            safedk_NativeAdsManager_loadAds_72c278608463f8ad195b02f2196a5212(this.manager);
        }
    }

    public List<NativeAd> getAds() {
        return this.nativeAds;
    }

    @Override // com.facebook.ads.NativeAdsManager.Listener
    public void onAdsLoaded() {
        this.nativeAds = new ArrayList();
        for (int i = 0; i < safedk_NativeAdsManager_getUniqueNativeAdCount_26c84a8c534dd53109a8cd4c76cbd4dc(this.manager); i++) {
            this.nativeAds.add(safedk_NativeAdsManager_nextNativeAd_d70d10f005219e83a90442a2ef860a07(this.manager));
        }
        if (this.adsReceived != null) {
            this.adsReceived.onAdsLoaded();
        }
    }

    @Override // com.facebook.ads.NativeAdsManager.Listener
    public void onAdError(AdError adError) {
        Logger.error(TAG, "onAdError: %s", (Object) safedk_AdError_getErrorMessage_6460d6ca22316b5c88800abfef55cfb6(adError));
        if (this.adsReceived != null) {
            this.adsReceived.onAdsFailed(safedk_AdError_getErrorMessage_6460d6ca22316b5c88800abfef55cfb6(adError));
        }
    }

    public static Drawable loadImageFromWeb(String url) {
        try {
            InputStream is = (InputStream) new URL(url).getContent();
            return Drawable.createFromStream(is, "src name");
        } catch (Exception e) {
            return null;
        }
    }
}
