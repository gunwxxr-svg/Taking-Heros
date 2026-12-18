package com.ironsource.adapters.ris;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AbstractSmash;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.SessionDepthManager;
import com.ironsource.sdk.SSAFactory;
import com.ironsource.sdk.SSAPublisher;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.data.AdUnitsReady;
import com.ironsource.sdk.listeners.OnRewardedVideoListener;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class RISAdapter extends AbstractAdapter implements OnRewardedVideoListener {
    private final String AD_VISIBLE_EVENT_NAME;
    private final String DYNAMIC_CONTROLLER_CONFIG;
    private final String DYNAMIC_CONTROLLER_DEBUG_MODE;
    private final String DYNAMIC_CONTROLLER_URL;
    private boolean hasAdAvailable;
    private boolean mConsent;
    private boolean mDidReportInitStatus;
    private boolean mDidSetConsent;
    private SSAPublisher mSSAPublisher;

    /* JADX WARN: Illegal instructions before constructor call */
    private RISAdapter(String providerName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(providerName, startTimeStats);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;-><init>(Ljava/lang/String;)V");
    }

    static /* synthetic */ SSAPublisher access$002(RISAdapter x0, SSAPublisher x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->access$002(Lcom/ironsource/adapters/ris/RISAdapter;Lcom/ironsource/sdk/SSAPublisher;)Lcom/ironsource/sdk/SSAPublisher;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->access$002(Lcom/ironsource/adapters/ris/RISAdapter;Lcom/ironsource/sdk/SSAPublisher;)Lcom/ironsource/sdk/SSAPublisher;");
        SSAPublisher sSAPublisher = x0.mSSAPublisher = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->access$002(Lcom/ironsource/adapters/ris/RISAdapter;Lcom/ironsource/sdk/SSAPublisher;)Lcom/ironsource/sdk/SSAPublisher;");
        return sSAPublisher;
    }

    static /* synthetic */ boolean access$100(RISAdapter x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->access$100(Lcom/ironsource/adapters/ris/RISAdapter;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->access$100(Lcom/ironsource/adapters/ris/RISAdapter;)Z");
        boolean z = x0.mDidSetConsent;
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->access$100(Lcom/ironsource/adapters/ris/RISAdapter;)Z");
        return z;
    }

    static /* synthetic */ boolean access$200(RISAdapter x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->access$200(Lcom/ironsource/adapters/ris/RISAdapter;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->access$200(Lcom/ironsource/adapters/ris/RISAdapter;)Z");
        boolean z = x0.mConsent;
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->access$200(Lcom/ironsource/adapters/ris/RISAdapter;)Z");
        return z;
    }

    static /* synthetic */ void access$300(RISAdapter x0, boolean x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->access$300(Lcom/ironsource/adapters/ris/RISAdapter;Z)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->access$300(Lcom/ironsource/adapters/ris/RISAdapter;Z)V");
            x0.applyConsent(x1);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->access$300(Lcom/ironsource/adapters/ris/RISAdapter;Z)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyConsent(boolean consent) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->applyConsent(Z)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->applyConsent(Z)V");
            safedk_RISAdapter_applyConsent_80d69d11b0245d7b5bd1c5ede5f6727d(consent);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->applyConsent(Z)V");
        }
    }

    public static RISAdapter startAdapter(String providerName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->startAdapter(Ljava/lang/String;)Lcom/ironsource/adapters/ris/RISAdapter;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (RISAdapter) DexBridge.generateEmptyObject("Lcom/ironsource/adapters/ris/RISAdapter;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->startAdapter(Ljava/lang/String;)Lcom/ironsource/adapters/ris/RISAdapter;");
        RISAdapter rISAdapterSafedk_RISAdapter_startAdapter_302dac218de925338c53a66ee6dd27e2 = safedk_RISAdapter_startAdapter_302dac218de925338c53a66ee6dd27e2(providerName);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->startAdapter(Ljava/lang/String;)Lcom/ironsource/adapters/ris/RISAdapter;");
        return rISAdapterSafedk_RISAdapter_startAdapter_302dac218de925338c53a66ee6dd27e2;
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void fetchRewardedVideo(JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->fetchRewardedVideo(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->fetchRewardedVideo(Lorg/json/JSONObject;)V");
            safedk_RISAdapter_fetchRewardedVideo_8acf71fdebe85f46ddaa267ad2ceb5d8(config);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->fetchRewardedVideo(Lorg/json/JSONObject;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->getCoreSDKVersion()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->getCoreSDKVersion()Ljava/lang/String;");
        String strSafedk_RISAdapter_getCoreSDKVersion_7b1b5396bdab51c7acf23d40b18ec63e = safedk_RISAdapter_getCoreSDKVersion_7b1b5396bdab51c7acf23d40b18ec63e();
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->getCoreSDKVersion()Ljava/lang/String;");
        return strSafedk_RISAdapter_getCoreSDKVersion_7b1b5396bdab51c7acf23d40b18ec63e;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getVersion() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->getVersion()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->getVersion()Ljava/lang/String;");
        String strSafedk_RISAdapter_getVersion_088e373de054a3ec24462a49abda92ae = safedk_RISAdapter_getVersion_088e373de054a3ec24462a49abda92ae();
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->getVersion()Ljava/lang/String;");
        return strSafedk_RISAdapter_getVersion_088e373de054a3ec24462a49abda92ae;
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void initInterstitial(Activity activity, String appKey, String userId, JSONObject config, InterstitialSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->initInterstitial(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->initInterstitial(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
            safedk_RISAdapter_initInterstitial_622f022739dc2160b88edb4f144dc592(activity, appKey, userId, config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->initInterstitial(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void initRewardedVideo(Activity activity, String appKey, String userId, JSONObject config, RewardedVideoSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->initRewardedVideo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->initRewardedVideo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
            safedk_RISAdapter_initRewardedVideo_353764de51a43cf1338f9729f22305f5(activity, appKey, userId, config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->initRewardedVideo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public boolean isInterstitialReady(JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->isInterstitialReady(Lorg/json/JSONObject;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->isInterstitialReady(Lorg/json/JSONObject;)Z");
        boolean zSafedk_RISAdapter_isInterstitialReady_7e1c04b0714aabf2f4b2ff47eeb2253a = safedk_RISAdapter_isInterstitialReady_7e1c04b0714aabf2f4b2ff47eeb2253a(config);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->isInterstitialReady(Lorg/json/JSONObject;)Z");
        return zSafedk_RISAdapter_isInterstitialReady_7e1c04b0714aabf2f4b2ff47eeb2253a;
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public boolean isRewardedVideoAvailable(JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->isRewardedVideoAvailable(Lorg/json/JSONObject;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->isRewardedVideoAvailable(Lorg/json/JSONObject;)Z");
        boolean zSafedk_RISAdapter_isRewardedVideoAvailable_2de6a5333762f51af7decc201cb4e59b = safedk_RISAdapter_isRewardedVideoAvailable_2de6a5333762f51af7decc201cb4e59b(config);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->isRewardedVideoAvailable(Lorg/json/JSONObject;)Z");
        return zSafedk_RISAdapter_isRewardedVideoAvailable_2de6a5333762f51af7decc201cb4e59b;
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void loadInterstitial(JSONObject config, InterstitialSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->loadInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->loadInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
            safedk_RISAdapter_loadInterstitial_2d9435285bfaba426f24a1041c858c9f(config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->loadInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BaseApi
    public void onPause(Activity activity) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onPause(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onPause(Landroid/app/Activity;)V");
            safedk_RISAdapter_onPause_a2fdec8bff5deee9173f785945c6f456(activity);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onPause(Landroid/app/Activity;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVAdClicked() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdClicked()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdClicked()V");
            safedk_RISAdapter_onRVAdClicked_621b0971f3a402b56cd61be69f4da331();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdClicked()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVAdClosed() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdClosed()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdClosed()V");
            safedk_RISAdapter_onRVAdClosed_e8850c83fd1f2c100776a27076dc9391();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdClosed()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVAdCredited(int credits) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdCredited(I)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdCredited(I)V");
            safedk_RISAdapter_onRVAdCredited_771ed18c4cd7191cebb229a16c62ab12(credits);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdCredited(I)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVAdOpened() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdOpened()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdOpened()V");
            safedk_RISAdapter_onRVAdOpened_837a8a10f87a654ce78d2b62a84fc13b();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onRVAdOpened()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVEventNotificationReceived(String eventName, JSONObject extData) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onRVEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onRVEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
            safedk_RISAdapter_onRVEventNotificationReceived_8c12e865117056a59ed2b0ad282a403a(eventName, extData);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onRVEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVInitFail(String description) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onRVInitFail(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onRVInitFail(Ljava/lang/String;)V");
            safedk_RISAdapter_onRVInitFail_be8b28d47b49f916bb147396bf236219(description);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onRVInitFail(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVInitSuccess(AdUnitsReady adUnitsReady) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onRVInitSuccess(Lcom/ironsource/sdk/data/AdUnitsReady;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onRVInitSuccess(Lcom/ironsource/sdk/data/AdUnitsReady;)V");
            safedk_RISAdapter_onRVInitSuccess_899ec0fe4c62204dc78d8fdb63308a9c(adUnitsReady);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onRVInitSuccess(Lcom/ironsource/sdk/data/AdUnitsReady;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVNoMoreOffers() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onRVNoMoreOffers()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onRVNoMoreOffers()V");
            safedk_RISAdapter_onRVNoMoreOffers_3378f83124a8137d4aac8597d49dd53f();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onRVNoMoreOffers()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVShowFail(String description) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onRVShowFail(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onRVShowFail(Ljava/lang/String;)V");
            safedk_RISAdapter_onRVShowFail_a96b87ad0307df422bbe8b74a072251d(description);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onRVShowFail(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BaseApi
    public void onResume(Activity activity) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->onResume(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->onResume(Landroid/app/Activity;)V");
            safedk_RISAdapter_onResume_52128d029a18758da46809ad5b98c5f1(activity);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->onResume(Landroid/app/Activity;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean consent) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->setConsent(Z)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->setConsent(Z)V");
            safedk_RISAdapter_setConsent_d1152c130bef050a73011d9d0bd00552(consent);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->setConsent(Z)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setMediationState(AbstractSmash.MEDIATION_STATE state, String adUnit) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->setMediationState(Lcom/ironsource/mediationsdk/AbstractSmash$MEDIATION_STATE;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->setMediationState(Lcom/ironsource/mediationsdk/AbstractSmash$MEDIATION_STATE;Ljava/lang/String;)V");
            safedk_RISAdapter_setMediationState_8c17ec08c47c253a74ec00ce1c13d422(state, adUnit);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->setMediationState(Lcom/ironsource/mediationsdk/AbstractSmash$MEDIATION_STATE;Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void showInterstitial(JSONObject config, InterstitialSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->showInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->showInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
            safedk_RISAdapter_showInterstitial_9e6bfa606d512dc2a30942b81f1252be(config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->showInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void showRewardedVideo(JSONObject config, RewardedVideoSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;->showRewardedVideo(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/ris/RISAdapter;->showRewardedVideo(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
            safedk_RISAdapter_showRewardedVideo_0a35beaebcd6340fde7537f6aee200ff(config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/ris/RISAdapter;->showRewardedVideo(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
        }
    }

    public static RISAdapter safedk_RISAdapter_startAdapter_302dac218de925338c53a66ee6dd27e2(String p0) {
        return new RISAdapter(p0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RISAdapter(String p1, StartTimeStats p2) {
        super(p1);
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/ris/RISAdapter;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/adapters/ris/RISAdapter;-><init>(Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.hasAdAvailable = false;
        this.mDidReportInitStatus = false;
        this.DYNAMIC_CONTROLLER_URL = "controllerUrl";
        this.DYNAMIC_CONTROLLER_DEBUG_MODE = "debugMode";
        this.DYNAMIC_CONTROLLER_CONFIG = Constants.RequestParameters.CONTROLLER_CONFIG;
        this.AD_VISIBLE_EVENT_NAME = "impressions";
    }

    public String safedk_RISAdapter_getVersion_088e373de054a3ec24462a49abda92ae() {
        return IronSourceUtils.getSDKVersion();
    }

    public String safedk_RISAdapter_getCoreSDKVersion_7b1b5396bdab51c7acf23d40b18ec63e() {
        return SDKUtils.getSDKVersion();
    }

    public void safedk_RISAdapter_onResume_52128d029a18758da46809ad5b98c5f1(Activity p0) {
        if (this.mSSAPublisher != null) {
            this.mSSAPublisher.onResume(p0);
        }
    }

    public void safedk_RISAdapter_onPause_a2fdec8bff5deee9173f785945c6f456(Activity p0) {
        if (this.mSSAPublisher != null) {
            this.mSSAPublisher.onPause(p0);
        }
    }

    public void safedk_RISAdapter_initRewardedVideo_353764de51a43cf1338f9729f22305f5(Activity p0, String p1, String p2, JSONObject p3, RewardedVideoSmashListener p4) {
    }

    public void safedk_RISAdapter_fetchRewardedVideo_8acf71fdebe85f46ddaa267ad2ceb5d8(JSONObject p0) {
    }

    public boolean safedk_RISAdapter_isRewardedVideoAvailable_2de6a5333762f51af7decc201cb4e59b(JSONObject p0) {
        return false;
    }

    public void safedk_RISAdapter_showRewardedVideo_0a35beaebcd6340fde7537f6aee200ff(JSONObject p0, RewardedVideoSmashListener p1) {
    }

    public void safedk_RISAdapter_initInterstitial_622f022739dc2160b88edb4f144dc592(final Activity p0, final String p1, final String p2, JSONObject p3, InterstitialSmashListener p4) {
        SDKUtils.setControllerUrl(p3.optString("controllerUrl"));
        if (isAdaptersDebugEnabled()) {
            SDKUtils.setDebugMode(3);
        } else {
            SDKUtils.setDebugMode(p3.optInt("debugMode", 0));
        }
        SDKUtils.setControllerConfig(p3.optString(Constants.RequestParameters.CONTROLLER_CONFIG, ""));
        p0.runOnUiThread(new Runnable() { // from class: com.ironsource.adapters.ris.RISAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    RISAdapter.access$002(RISAdapter.this, SSAFactory.getPublisherInstance(p0));
                    if (RISAdapter.access$100(RISAdapter.this)) {
                        RISAdapter.access$300(RISAdapter.this, RISAdapter.access$200(RISAdapter.this));
                    }
                    SSAFactory.getPublisherInstance(p0).initRewardedVideo(p1, p2, RISAdapter.this.getProviderName(), new HashMap(), RISAdapter.this);
                } catch (Exception e) {
                    RISAdapter.this.onRVInitFail(e.getMessage());
                }
            }
        });
    }

    public void safedk_RISAdapter_loadInterstitial_2d9435285bfaba426f24a1041c858c9f(JSONObject p0, InterstitialSmashListener p1) {
        if (this.hasAdAvailable) {
            for (InterstitialSmashListener smash : this.mAllInterstitialSmashes) {
                if (smash != null) {
                    smash.onInterstitialAdReady();
                }
            }
            return;
        }
        for (InterstitialSmashListener smash2 : this.mAllInterstitialSmashes) {
            if (smash2 != null) {
                smash2.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("No Ads to Load"));
            }
        }
    }

    public void safedk_RISAdapter_showInterstitial_9e6bfa606d512dc2a30942b81f1252be(JSONObject p0, InterstitialSmashListener p1) {
        this.mActiveInterstitialSmash = p1;
        if (this.mSSAPublisher != null) {
            int sessionDepth = SessionDepthManager.getInstance().getSessionDepth(2);
            JSONObject showParams = new JSONObject();
            try {
                showParams.put("demandSourceName", getProviderName());
                showParams.put(Constants.RequestParameters.SESSION_DEPTH, sessionDepth);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.mSSAPublisher.showRewardedVideo(showParams);
            return;
        }
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdShowFailed(new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Please call init before calling showRewardedVideo"));
        }
    }

    public boolean safedk_RISAdapter_isInterstitialReady_7e1c04b0714aabf2f4b2ff47eeb2253a(JSONObject p0) {
        return this.hasAdAvailable;
    }

    public void safedk_RISAdapter_onRVInitSuccess_899ec0fe4c62204dc78d8fdb63308a9c(AdUnitsReady p0) {
        log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + ":onRVInitSuccess()", 1);
        int numOfAdUnits = 0;
        try {
            numOfAdUnits = Integer.parseInt(p0.getNumOfAdUnits());
        } catch (NumberFormatException e) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "onRVInitSuccess:parseInt()", e);
        }
        this.hasAdAvailable = numOfAdUnits > 0;
        if (!this.mDidReportInitStatus) {
            this.mDidReportInitStatus = true;
            for (InterstitialSmashListener smash : this.mAllInterstitialSmashes) {
                if (smash != null) {
                    smash.onInterstitialInitSuccess();
                }
            }
        }
    }

    public void safedk_RISAdapter_onRVInitFail_be8b28d47b49f916bb147396bf236219(String p0) {
        log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + ":onRVInitFail()", 1);
        this.hasAdAvailable = false;
        if (!this.mDidReportInitStatus) {
            this.mDidReportInitStatus = true;
            for (InterstitialSmashListener smash : this.mAllInterstitialSmashes) {
                if (smash != null) {
                    smash.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError(p0, "Interstitial"));
                }
            }
        }
    }

    public void safedk_RISAdapter_onRVNoMoreOffers_3378f83124a8137d4aac8597d49dd53f() {
        log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + ":onRVNoMoreOffers()", 1);
        if (!this.mDidReportInitStatus) {
            this.mDidReportInitStatus = true;
            for (InterstitialSmashListener smash : this.mAllInterstitialSmashes) {
                if (smash != null) {
                    smash.onInterstitialInitSuccess();
                }
            }
        }
    }

    public void safedk_RISAdapter_onRVAdCredited_771ed18c4cd7191cebb229a16c62ab12(int p0) {
        log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + ":onRVAdCredited()", 1);
        if (this.mRewardedInterstitial != null) {
            this.mRewardedInterstitial.onInterstitialAdRewarded();
        }
    }

    public void safedk_RISAdapter_onRVAdClosed_e8850c83fd1f2c100776a27076dc9391() {
        log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + ":onRVAdClosed()", 1);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdClosed();
        }
    }

    public void safedk_RISAdapter_onRVAdOpened_837a8a10f87a654ce78d2b62a84fc13b() {
        log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + ":onRVAdOpened()", 1);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdShowSucceeded();
            this.mActiveInterstitialSmash.onInterstitialAdOpened();
        }
    }

    public void safedk_RISAdapter_onRVShowFail_a96b87ad0307df422bbe8b74a072251d(String p0) {
        log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + ":onRVShowFail()", 1);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdShowFailed(new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Show Failed"));
        }
    }

    public void safedk_RISAdapter_onRVAdClicked_621b0971f3a402b56cd61be69f4da331() {
        log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + ":onRVAdClicked()", 1);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdClicked();
        }
    }

    public void safedk_RISAdapter_onRVEventNotificationReceived_8c12e865117056a59ed2b0ad282a403a(String p0, JSONObject p1) {
        if (p1 != null) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRISEventNotificationReceived: " + p0 + " extData: " + p1.toString(), 1);
            if (!TextUtils.isEmpty(p0) && "impressions".equals(p0) && this.mActiveInterstitialSmash != null) {
                this.mActiveInterstitialSmash.onInterstitialAdVisible();
            }
        }
    }

    protected void safedk_RISAdapter_setMediationState_8c17ec08c47c253a74ec00ce1c13d422(AbstractSmash.MEDIATION_STATE p0, String p1) {
        if (this.mSSAPublisher != null) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :setMediationState(RIS:(rewardedvideo)):" + p1 + " , " + getProviderName() + " , " + p0.getValue() + ")", 1);
            this.mSSAPublisher.setMediationState("rewardedvideo", getProviderName(), p0.getValue());
        }
    }

    protected void safedk_RISAdapter_setConsent_d1152c130bef050a73011d9d0bd00552(boolean p0) {
        this.mConsent = p0;
        this.mDidSetConsent = true;
        applyConsent(p0);
    }

    private void safedk_RISAdapter_applyConsent_80d69d11b0245d7b5bd1c5ede5f6727d(boolean p0) {
        if (this.mSSAPublisher != null) {
            JSONObject consentParams = new JSONObject();
            try {
                consentParams.put(Constants.RequestParameters.GDPR_CONSENT_STATUS, String.valueOf(p0));
                consentParams.put("demandSourceName", getProviderName());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.mSSAPublisher.updateConsentInfo(consentParams);
        }
    }
}
