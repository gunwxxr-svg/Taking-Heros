package com.smaato.soma.mediation;

import android.content.Context;
import android.os.Handler;
import com.facebook.FacebookSdk;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FacebookMediationBanner extends MediationEventBanner {
    private static final String TAG = "FacebookMediationBanner";
    private MediationEventBanner.MediationEventBannerListener mBannerListener;
    private AdView mFacebookBanner;
    private Handler mHandler;
    private Runnable mTimeout;

    public static int safedk_AdSize_getHeight_a8abfb3f2f3b688d15a1f923baa7ce6f(AdSize p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdSize;->getHeight()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSize;->getHeight()I");
        int height = p0.getHeight();
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdSize;->getHeight()I");
        return height;
    }

    public static void safedk_AdView_destroy_74d2f92d6a6a8b4b67dc184e115659c2(AdView p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdView;->destroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->destroy()V");
            p0.destroy();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->destroy()V");
        }
    }

    public static void safedk_AdView_disableAutoRefresh_ffc929a5f1ec5e28e5090abaa000a725(AdView p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdView;->disableAutoRefresh()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->disableAutoRefresh()V");
            p0.disableAutoRefresh();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->disableAutoRefresh()V");
        }
    }

    public static void safedk_AdView_loadAd_0ffc0eb4e1ac99eb35ef2f3a8ab7e50a(AdView p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdView;->loadAd()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->loadAd()V");
            p0.loadAd();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->loadAd()V");
        }
    }

    public static void safedk_AdView_setAdListener_969e71764602f8eb39e69e12c28cf145(AdView p0, AdListener p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/AdView;->setAdListener(Lcom/facebook/ads/AdListener;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->setAdListener(Lcom/facebook/ads/AdListener;)V");
            p0.setAdListener(p1);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->setAdListener(Lcom/facebook/ads/AdListener;)V");
        }
    }

    public static AdSize safedk_getSField_AdSize_BANNER_320_50_794448677c98557407ff17fc0cc8001f() {
        Logger.d("FacebookAudienceNetwork|SafeDK: SField> Lcom/facebook/ads/AdSize;->BANNER_320_50:Lcom/facebook/ads/AdSize;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSize;->BANNER_320_50:Lcom/facebook/ads/AdSize;");
        AdSize adSize = AdSize.BANNER_320_50;
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdSize;->BANNER_320_50:Lcom/facebook/ads/AdSize;");
        return adSize;
    }

    public static AdSize safedk_getSField_AdSize_BANNER_HEIGHT_90_1d8167b7e81b0a1301d82cb90730c51a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: SField> Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_90:Lcom/facebook/ads/AdSize;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_90:Lcom/facebook/ads/AdSize;");
        AdSize adSize = AdSize.BANNER_HEIGHT_90;
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_90:Lcom/facebook/ads/AdSize;");
        return adSize;
    }

    public static AdSize safedk_getSField_AdSize_RECTANGLE_HEIGHT_250_9f9c2e9ed186d4b9dd7260bc253b7ffb() {
        Logger.d("FacebookAudienceNetwork|SafeDK: SField> Lcom/facebook/ads/AdSize;->RECTANGLE_HEIGHT_250:Lcom/facebook/ads/AdSize;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSize;->RECTANGLE_HEIGHT_250:Lcom/facebook/ads/AdSize;");
        AdSize adSize = AdSize.RECTANGLE_HEIGHT_250;
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdSize;->RECTANGLE_HEIGHT_250:Lcom/facebook/ads/AdSize;");
        return adSize;
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner
    public void loadMediationBanner(Context context, MediationEventBanner.MediationEventBannerListener mediationEventBannerListener, Map<String, String> serverBundle, MediationNetworkInfo mediationNetworkInfo) {
        try {
            this.mBannerListener = mediationEventBannerListener;
            if (!mediationInputsAreValid(mediationNetworkInfo)) {
                this.mBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
                return;
            }
            if (mediationNetworkInfo.getAppid() != null && !FacebookSdk.isInitialized()) {
                FacebookSdk.setApplicationId(mediationNetworkInfo.getAppid());
            }
            AdSize adSize = safedk_getSField_AdSize_BANNER_320_50_794448677c98557407ff17fc0cc8001f();
            if (mediationNetworkInfo.getWidth() > 0 && mediationNetworkInfo.getHeight() > 0) {
                adSize = calculateAdSize(mediationNetworkInfo.getWidth(), mediationNetworkInfo.getHeight());
            }
            this.mHandler = new Handler();
            this.mTimeout = new Runnable() { // from class: com.smaato.soma.mediation.FacebookMediationBanner.1
                @Override // java.lang.Runnable
                public void run() {
                    Debugger.showLog(new LogMessage(FacebookMediationBanner.TAG, "FacebookMediationBannertimed out to fill Ad.", 1, DebugCategory.DEBUG));
                    FacebookMediationBanner.this.onInvalidate();
                    FacebookMediationBanner.this.mBannerListener.onBannerFailed(ErrorCode.NETWORK_NO_FILL);
                }
            };
            this.mHandler.postDelayed(this.mTimeout, 7500L);
            this.mFacebookBanner = MediationFactory.getInstance().createFacebookBanner(context, mediationNetworkInfo.getAdunitid(), adSize);
            safedk_AdView_setAdListener_969e71764602f8eb39e69e12c28cf145(this.mFacebookBanner, new FacebookAdListener());
            safedk_AdView_disableAutoRefresh_ffc929a5f1ec5e28e5090abaa000a725(this.mFacebookBanner);
            safedk_AdView_loadAd_0ffc0eb4e1ac99eb35ef2f3a8ab7e50a(this.mFacebookBanner);
        } catch (Exception e) {
            notifyMediationException();
        } catch (NoClassDefFoundError e2) {
            notifyMediationConfigIssues();
        }
    }

    @Override // com.smaato.soma.mediation.MediationEventBanner
    public void onInvalidate() {
        try {
            Views.removeFromParent(this.mFacebookBanner);
            if (this.mHandler != null && this.mTimeout != null) {
                this.mHandler.removeCallbacks(this.mTimeout);
                this.mHandler.removeCallbacksAndMessages(null);
                this.mHandler = null;
                this.mTimeout = null;
            }
            destroy();
        } catch (Exception e) {
            notifyMediationException();
        } catch (NoClassDefFoundError e2) {
            notifyMediationConfigIssues();
        }
    }

    public void destroy() {
        try {
            if (this.mFacebookBanner != null) {
                safedk_AdView_destroy_74d2f92d6a6a8b4b67dc184e115659c2(this.mFacebookBanner);
                this.mFacebookBanner = null;
            }
        } catch (Exception e) {
            notifyMediationException();
        } catch (NoClassDefFoundError e2) {
            notifyMediationConfigIssues();
        }
    }

    private AdSize calculateAdSize(int width, int height) {
        if (height <= safedk_AdSize_getHeight_a8abfb3f2f3b688d15a1f923baa7ce6f(safedk_getSField_AdSize_BANNER_320_50_794448677c98557407ff17fc0cc8001f())) {
            return safedk_getSField_AdSize_BANNER_320_50_794448677c98557407ff17fc0cc8001f();
        }
        if (height <= safedk_AdSize_getHeight_a8abfb3f2f3b688d15a1f923baa7ce6f(safedk_getSField_AdSize_BANNER_HEIGHT_90_1d8167b7e81b0a1301d82cb90730c51a())) {
            return safedk_getSField_AdSize_BANNER_HEIGHT_90_1d8167b7e81b0a1301d82cb90730c51a();
        }
        if (height <= safedk_AdSize_getHeight_a8abfb3f2f3b688d15a1f923baa7ce6f(safedk_getSField_AdSize_RECTANGLE_HEIGHT_250_9f9c2e9ed186d4b9dd7260bc253b7ffb())) {
            return safedk_getSField_AdSize_RECTANGLE_HEIGHT_250_9f9c2e9ed186d4b9dd7260bc253b7ffb();
        }
        return null;
    }

    @Deprecated
    AdView getAdView() {
        return this.mFacebookBanner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationConfigIssues() {
        Debugger.showLog(new LogMessage(TAG, "NoClassDefFoundError happened with Mediation. Check your configurations for FacebookMediationBanner", 1, DebugCategory.ERROR));
        this.mBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
    }

    private boolean mediationInputsAreValid(MediationNetworkInfo mediationNetworkInfo) {
        if (mediationNetworkInfo == null) {
            return false;
        }
        try {
            return (mediationNetworkInfo.getAdunitid() == null || mediationNetworkInfo.getAdunitid().isEmpty()) ? false : true;
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediationException() {
        Debugger.showLog(new LogMessage(TAG, "Exception happened with Mediation. Check inputs forFacebookMediationBanner", 1, DebugCategory.ERROR));
        this.mBannerListener.onBannerFailed(ErrorCode.ADAPTER_CONFIGURATION_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTimeout() {
        if (this.mHandler != null && this.mTimeout != null) {
            this.mHandler.removeCallbacks(this.mTimeout);
            this.mHandler.removeCallbacksAndMessages(null);
            this.mHandler = null;
            this.mTimeout = null;
        }
        Debugger.showLog(new LogMessage(TAG, "cancel Timeout called inFacebookMediationBanner", 1, DebugCategory.DEBUG));
    }

    /* JADX INFO: loaded from: classes4.dex */
    public class FacebookAdListener implements AdListener {
        public static AdError safedk_getSField_AdError_NO_FILL_7a1d844cb246829c83bf23d2ca84f635() {
            Logger.d("FacebookAudienceNetwork|SafeDK: SField> Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
            AdError adError = AdError.NO_FILL;
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdError;->NO_FILL:Lcom/facebook/ads/AdError;");
            return adError;
        }

        public FacebookAdListener() {
        }

        @Override // com.facebook.ads.AdListener
        public void onError(Ad ad, AdError error) {
            Debugger.showLog(new LogMessage(FacebookMediationBanner.TAG, "FB banner ad failed to load.", 1, DebugCategory.DEBUG));
            if (error == safedk_getSField_AdError_NO_FILL_7a1d844cb246829c83bf23d2ca84f635()) {
                FacebookMediationBanner.this.mBannerListener.onBannerFailed(ErrorCode.NETWORK_NO_FILL);
            } else {
                FacebookMediationBanner.this.mBannerListener.onBannerFailed(ErrorCode.UNSPECIFIED);
            }
        }

        @Override // com.facebook.ads.AdListener
        public void onAdClicked(Ad ad) {
            FacebookMediationBanner.this.mBannerListener.onBannerClicked();
        }

        @Override // com.facebook.ads.AdListener
        public void onLoggingImpression(Ad ad) {
        }

        @Override // com.facebook.ads.AdListener
        public void onAdLoaded(Ad ad) {
            try {
                FacebookMediationBanner.this.cancelTimeout();
                Debugger.showLog(new LogMessage(FacebookMediationBanner.TAG, "Facebook banner ad loaded successfully. Showing ad...", 1, DebugCategory.DEBUG));
                if (FacebookMediationBanner.this.mBannerListener != null) {
                    FacebookMediationBanner.this.mBannerListener.onReceiveAd(FacebookMediationBanner.this.mFacebookBanner);
                }
            } catch (Exception e) {
                FacebookMediationBanner.this.notifyMediationException();
            } catch (NoClassDefFoundError e2) {
                FacebookMediationBanner.this.notifyMediationConfigIssues();
            }
        }
    }
}
