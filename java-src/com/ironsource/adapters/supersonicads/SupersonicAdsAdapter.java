package com.ironsource.adapters.supersonicads;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AbstractSmash;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.IronSourceObject;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.InternalOfferwallListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.OfferwallAdapterApi;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.SessionDepthManager;
import com.ironsource.sdk.SSAFactory;
import com.ironsource.sdk.SSAPublisher;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.data.AdUnitsReady;
import com.ironsource.sdk.listeners.OnInterstitialListener;
import com.ironsource.sdk.listeners.OnOfferWallListener;
import com.ironsource.sdk.listeners.OnRewardedVideoListener;
import com.ironsource.sdk.utils.SDKUtils;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.HashMap;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class SupersonicAdsAdapter extends AbstractAdapter implements OfferwallAdapterApi, OnOfferWallListener, OnInterstitialListener, OnRewardedVideoListener {
    private static final String VERSION = "6.7.9.1";
    private final String AD_VISIBLE_EVENT_NAME;
    private final String APPLICATION_PRIVATE_KEY;
    private final String APPLICATION_USER_AGE_GROUP;
    private final String APPLICATION_USER_GENDER;
    private final String CAMPAIGN_ID;
    private final String CLIENT_SIDE_CALLBACKS;
    private final String CUSTOM_PARAM_PREFIX;
    private final String CUSTOM_SEGMENT;
    private final String DYNAMIC_CONTROLLER_CONFIG;
    private final String DYNAMIC_CONTROLLER_DEBUG_MODE;
    private final String DYNAMIC_CONTROLLER_URL;
    private final String ITEM_COUNT;
    private final String ITEM_NAME;
    private final String ITEM_SIGNATURE;
    private final String LANGUAGE;
    private final String MAX_VIDEO_LENGTH;
    private final String OW_PLACEMENT_ID;
    private final String SDK_PLUGIN_TYPE;
    private final String TIMESTAMP;
    private boolean mConsent;
    private boolean mDidSetConsent;
    private boolean mDidSetInitParams;
    private boolean mIsRVAvailable;
    private String mMediationSegment;
    private InternalOfferwallListener mOfferwallListener;
    private SSAPublisher mSSAPublisher;
    private String mUserAgeGroup;
    private String mUserGender;

    /* JADX WARN: Illegal instructions before constructor call */
    private SupersonicAdsAdapter(String providerName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(providerName, startTimeStats);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;-><init>(Ljava/lang/String;)V");
    }

    static /* synthetic */ SSAPublisher access$000(SupersonicAdsAdapter x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$000(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Lcom/ironsource/sdk/SSAPublisher;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$000(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Lcom/ironsource/sdk/SSAPublisher;");
        SSAPublisher sSAPublisher = x0.mSSAPublisher;
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$000(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Lcom/ironsource/sdk/SSAPublisher;");
        return sSAPublisher;
    }

    static /* synthetic */ SSAPublisher access$002(SupersonicAdsAdapter x0, SSAPublisher x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$002(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Lcom/ironsource/sdk/SSAPublisher;)Lcom/ironsource/sdk/SSAPublisher;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$002(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Lcom/ironsource/sdk/SSAPublisher;)Lcom/ironsource/sdk/SSAPublisher;");
        SSAPublisher sSAPublisher = x0.mSSAPublisher = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$002(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Lcom/ironsource/sdk/SSAPublisher;)Lcom/ironsource/sdk/SSAPublisher;");
        return sSAPublisher;
    }

    static /* synthetic */ HashMap access$100(SupersonicAdsAdapter x0, JSONObject x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$100(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Lorg/json/JSONObject;)Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$100(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Lorg/json/JSONObject;)Ljava/util/HashMap;");
        HashMap rewardedVideoExtraParams = x0.getRewardedVideoExtraParams(x1);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$100(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Lorg/json/JSONObject;)Ljava/util/HashMap;");
        return rewardedVideoExtraParams;
    }

    static /* synthetic */ boolean access$200(SupersonicAdsAdapter x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$200(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$200(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Z");
        boolean z = x0.mDidSetConsent;
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$200(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Z");
        return z;
    }

    static /* synthetic */ boolean access$300(SupersonicAdsAdapter x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$300(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$300(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Z");
        boolean z = x0.mConsent;
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$300(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Z");
        return z;
    }

    static /* synthetic */ void access$400(SupersonicAdsAdapter x0, boolean x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$400(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Z)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$400(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Z)V");
            x0.applyConsent(x1);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$400(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Z)V");
        }
    }

    static /* synthetic */ HashMap access$500(SupersonicAdsAdapter x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$500(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$500(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Ljava/util/HashMap;");
        HashMap interstitialExtraParams = x0.getInterstitialExtraParams();
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$500(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Ljava/util/HashMap;");
        return interstitialExtraParams;
    }

    static /* synthetic */ HashMap access$600(SupersonicAdsAdapter x0, JSONObject x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$600(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Lorg/json/JSONObject;)Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$600(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Lorg/json/JSONObject;)Ljava/util/HashMap;");
        HashMap offerwallExtraParams = x0.getOfferwallExtraParams(x1);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$600(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;Lorg/json/JSONObject;)Ljava/util/HashMap;");
        return offerwallExtraParams;
    }

    static /* synthetic */ InternalOfferwallListener access$700(SupersonicAdsAdapter x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$700(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Lcom/ironsource/mediationsdk/sdk/InternalOfferwallListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$700(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Lcom/ironsource/mediationsdk/sdk/InternalOfferwallListener;");
        InternalOfferwallListener internalOfferwallListener = x0.mOfferwallListener;
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->access$700(Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;)Lcom/ironsource/mediationsdk/sdk/InternalOfferwallListener;");
        return internalOfferwallListener;
    }

    private void addItemNameCountSignature(HashMap<String, String> map, JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->addItemNameCountSignature(Ljava/util/HashMap;Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->addItemNameCountSignature(Ljava/util/HashMap;Lorg/json/JSONObject;)V");
            safedk_SupersonicAdsAdapter_addItemNameCountSignature_8eb63f658fe5f3fffaea75b73f40d6a6(map, config);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->addItemNameCountSignature(Ljava/util/HashMap;Lorg/json/JSONObject;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyConsent(boolean consent) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->applyConsent(Z)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->applyConsent(Z)V");
            safedk_SupersonicAdsAdapter_applyConsent_434e8caa316574be0467a43bafbd7cb1(consent);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->applyConsent(Z)V");
        }
    }

    private String createItemSig(int timestamp, String itemName, int itemCount, String privateKey) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->createItemSig(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->createItemSig(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;");
        String strSafedk_SupersonicAdsAdapter_createItemSig_131aff63d84294da9479765bbd3353bd = safedk_SupersonicAdsAdapter_createItemSig_131aff63d84294da9479765bbd3353bd(timestamp, itemName, itemCount, privateKey);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->createItemSig(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;");
        return strSafedk_SupersonicAdsAdapter_createItemSig_131aff63d84294da9479765bbd3353bd;
    }

    private String createMinimumOfferCommissionSig(double min, String privateKey) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->createMinimumOfferCommissionSig(DLjava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->createMinimumOfferCommissionSig(DLjava/lang/String;)Ljava/lang/String;");
        String strSafedk_SupersonicAdsAdapter_createMinimumOfferCommissionSig_ef384fc1c45615b24e77df9cb6c6df50 = safedk_SupersonicAdsAdapter_createMinimumOfferCommissionSig_ef384fc1c45615b24e77df9cb6c6df50(min, privateKey);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->createMinimumOfferCommissionSig(DLjava/lang/String;)Ljava/lang/String;");
        return strSafedk_SupersonicAdsAdapter_createMinimumOfferCommissionSig_ef384fc1c45615b24e77df9cb6c6df50;
    }

    private String createUserCreationDateSig(String userid, String uCreationDate, String privateKey) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->createUserCreationDateSig(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->createUserCreationDateSig(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_SupersonicAdsAdapter_createUserCreationDateSig_6d04abe7b5e157584e3ba34aefbb4d3a = safedk_SupersonicAdsAdapter_createUserCreationDateSig_6d04abe7b5e157584e3ba34aefbb4d3a(userid, uCreationDate, privateKey);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->createUserCreationDateSig(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_SupersonicAdsAdapter_createUserCreationDateSig_6d04abe7b5e157584e3ba34aefbb4d3a;
    }

    private HashMap<String, String> getGenenralExtraParams() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getGenenralExtraParams()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getGenenralExtraParams()Ljava/util/HashMap;");
        HashMap<String, String> mapSafedk_SupersonicAdsAdapter_getGenenralExtraParams_ebe44095c7f5ebacd35abd06618e150d = safedk_SupersonicAdsAdapter_getGenenralExtraParams_ebe44095c7f5ebacd35abd06618e150d();
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getGenenralExtraParams()Ljava/util/HashMap;");
        return mapSafedk_SupersonicAdsAdapter_getGenenralExtraParams_ebe44095c7f5ebacd35abd06618e150d;
    }

    public static IntegrationData getIntegrationData(Activity activity) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getIntegrationData(Landroid/app/Activity;)Lcom/ironsource/mediationsdk/IntegrationData;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getIntegrationData(Landroid/app/Activity;)Lcom/ironsource/mediationsdk/IntegrationData;");
        IntegrationData integrationDataSafedk_SupersonicAdsAdapter_getIntegrationData_9f20508448ab4a18f99c74244c02d356 = safedk_SupersonicAdsAdapter_getIntegrationData_9f20508448ab4a18f99c74244c02d356(activity);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getIntegrationData(Landroid/app/Activity;)Lcom/ironsource/mediationsdk/IntegrationData;");
        return integrationDataSafedk_SupersonicAdsAdapter_getIntegrationData_9f20508448ab4a18f99c74244c02d356;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, String> getInterstitialExtraParams() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getInterstitialExtraParams()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getInterstitialExtraParams()Ljava/util/HashMap;");
        HashMap<String, String> mapSafedk_SupersonicAdsAdapter_getInterstitialExtraParams_9c2aac73f33b8eb8504d07ca46041c05 = safedk_SupersonicAdsAdapter_getInterstitialExtraParams_9c2aac73f33b8eb8504d07ca46041c05();
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getInterstitialExtraParams()Ljava/util/HashMap;");
        return mapSafedk_SupersonicAdsAdapter_getInterstitialExtraParams_9c2aac73f33b8eb8504d07ca46041c05;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, String> getOfferwallExtraParams(JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getOfferwallExtraParams(Lorg/json/JSONObject;)Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getOfferwallExtraParams(Lorg/json/JSONObject;)Ljava/util/HashMap;");
        HashMap<String, String> mapSafedk_SupersonicAdsAdapter_getOfferwallExtraParams_b2d16d6b03ea6ef96118a9d2d031be35 = safedk_SupersonicAdsAdapter_getOfferwallExtraParams_b2d16d6b03ea6ef96118a9d2d031be35(config);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getOfferwallExtraParams(Lorg/json/JSONObject;)Ljava/util/HashMap;");
        return mapSafedk_SupersonicAdsAdapter_getOfferwallExtraParams_b2d16d6b03ea6ef96118a9d2d031be35;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, String> getRewardedVideoExtraParams(JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getRewardedVideoExtraParams(Lorg/json/JSONObject;)Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getRewardedVideoExtraParams(Lorg/json/JSONObject;)Ljava/util/HashMap;");
        HashMap<String, String> mapSafedk_SupersonicAdsAdapter_getRewardedVideoExtraParams_2680a75e2bb08f4c7e4ee0312fb70b17 = safedk_SupersonicAdsAdapter_getRewardedVideoExtraParams_2680a75e2bb08f4c7e4ee0312fb70b17(config);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getRewardedVideoExtraParams(Lorg/json/JSONObject;)Ljava/util/HashMap;");
        return mapSafedk_SupersonicAdsAdapter_getRewardedVideoExtraParams_2680a75e2bb08f4c7e4ee0312fb70b17;
    }

    private synchronized void setParamsBeforeInit(JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setParamsBeforeInit(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setParamsBeforeInit(Lorg/json/JSONObject;)V");
            safedk_SupersonicAdsAdapter_setParamsBeforeInit_92e992736b13c4d91272c4ebe0b859a0(config);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setParamsBeforeInit(Lorg/json/JSONObject;)V");
        }
    }

    public static SupersonicAdsAdapter startAdapter(String providerName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->startAdapter(Ljava/lang/String;)Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (SupersonicAdsAdapter) DexBridge.generateEmptyObject("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->startAdapter(Ljava/lang/String;)Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;");
        SupersonicAdsAdapter supersonicAdsAdapterSafedk_SupersonicAdsAdapter_startAdapter_3998d44c5d031fafb9a6ab4b1db2f33a = safedk_SupersonicAdsAdapter_startAdapter_3998d44c5d031fafb9a6ab4b1db2f33a(providerName);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->startAdapter(Ljava/lang/String;)Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;");
        return supersonicAdsAdapterSafedk_SupersonicAdsAdapter_startAdapter_3998d44c5d031fafb9a6ab4b1db2f33a;
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void fetchRewardedVideo(JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->fetchRewardedVideo(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->fetchRewardedVideo(Lorg/json/JSONObject;)V");
            safedk_SupersonicAdsAdapter_fetchRewardedVideo_8a028ef7a61e9fd99944b9e7093d7f9b(config);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->fetchRewardedVideo(Lorg/json/JSONObject;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getCoreSDKVersion()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getCoreSDKVersion()Ljava/lang/String;");
        String strSafedk_SupersonicAdsAdapter_getCoreSDKVersion_34aae632a00a82350c4df169031bb780 = safedk_SupersonicAdsAdapter_getCoreSDKVersion_34aae632a00a82350c4df169031bb780();
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getCoreSDKVersion()Ljava/lang/String;");
        return strSafedk_SupersonicAdsAdapter_getCoreSDKVersion_34aae632a00a82350c4df169031bb780;
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallAdapterApi
    public void getOfferwallCredits() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getOfferwallCredits()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getOfferwallCredits()V");
            safedk_SupersonicAdsAdapter_getOfferwallCredits_30f69c94791c0c77dc6c21ef5ef51ae2();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getOfferwallCredits()V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getVersion() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getVersion()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getVersion()Ljava/lang/String;");
        String strSafedk_SupersonicAdsAdapter_getVersion_101715f4e5649a097c4c198e2aa969bb = safedk_SupersonicAdsAdapter_getVersion_101715f4e5649a097c4c198e2aa969bb();
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->getVersion()Ljava/lang/String;");
        return strSafedk_SupersonicAdsAdapter_getVersion_101715f4e5649a097c4c198e2aa969bb;
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void initInterstitial(Activity activity, String appKey, String userId, JSONObject config, InterstitialSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->initInterstitial(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->initInterstitial(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
            safedk_SupersonicAdsAdapter_initInterstitial_0f1d5ffbe0410125488b83a656f0d904(activity, appKey, userId, config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->initInterstitial(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallAdapterApi
    public void initOfferwall(Activity activity, String appKey, String userId, JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->initOfferwall(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->initOfferwall(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V");
            safedk_SupersonicAdsAdapter_initOfferwall_e571e6173d8bf663808f35b6ec45b5da(activity, appKey, userId, config);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->initOfferwall(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void initRewardedVideo(Activity activity, String appKey, String userId, JSONObject config, RewardedVideoSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->initRewardedVideo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->initRewardedVideo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
            safedk_SupersonicAdsAdapter_initRewardedVideo_63a1be61899d238a6a6ab9cfb5ca3cda(activity, appKey, userId, config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->initRewardedVideo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public boolean isInterstitialReady(JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->isInterstitialReady(Lorg/json/JSONObject;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->isInterstitialReady(Lorg/json/JSONObject;)Z");
        boolean zSafedk_SupersonicAdsAdapter_isInterstitialReady_6a18736eab60115a0d768ba962c58b84 = safedk_SupersonicAdsAdapter_isInterstitialReady_6a18736eab60115a0d768ba962c58b84(config);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->isInterstitialReady(Lorg/json/JSONObject;)Z");
        return zSafedk_SupersonicAdsAdapter_isInterstitialReady_6a18736eab60115a0d768ba962c58b84;
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallAdapterApi
    public boolean isOfferwallAvailable() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->isOfferwallAvailable()Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->isOfferwallAvailable()Z");
        boolean zSafedk_SupersonicAdsAdapter_isOfferwallAvailable_3a105c85571a0427551e2111c14c3942 = safedk_SupersonicAdsAdapter_isOfferwallAvailable_3a105c85571a0427551e2111c14c3942();
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->isOfferwallAvailable()Z");
        return zSafedk_SupersonicAdsAdapter_isOfferwallAvailable_3a105c85571a0427551e2111c14c3942;
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public synchronized boolean isRewardedVideoAvailable(JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->isRewardedVideoAvailable(Lorg/json/JSONObject;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->isRewardedVideoAvailable(Lorg/json/JSONObject;)Z");
        boolean zSafedk_SupersonicAdsAdapter_isRewardedVideoAvailable_997ca299590b01235e5e416326419646 = safedk_SupersonicAdsAdapter_isRewardedVideoAvailable_997ca299590b01235e5e416326419646(config);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->isRewardedVideoAvailable(Lorg/json/JSONObject;)Z");
        return zSafedk_SupersonicAdsAdapter_isRewardedVideoAvailable_997ca299590b01235e5e416326419646;
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void loadInterstitial(JSONObject config, InterstitialSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->loadInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->loadInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
            safedk_SupersonicAdsAdapter_loadInterstitial_92d381289c18773854e6e0283cb43696(config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->loadInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnOfferWallListener
    public void onGetOWCreditsFailed(String desc) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onGetOWCreditsFailed(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onGetOWCreditsFailed(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onGetOWCreditsFailed_640507502414c989ef04d797aebb25be(desc);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onGetOWCreditsFailed(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialClick() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialClick()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialClick()V");
            safedk_SupersonicAdsAdapter_onInterstitialClick_374bbc792b369ac28f5a6083e9566981();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialClick()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialClose() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialClose()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialClose()V");
            safedk_SupersonicAdsAdapter_onInterstitialClose_4fe02ffd7f29189961b2574b3e490888();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialClose()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialEventNotificationReceived(String eventName, JSONObject extData) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
            safedk_SupersonicAdsAdapter_onInterstitialEventNotificationReceived_e55b43e40696064bd06cf8d7eb8073d1(eventName, extData);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialInitFailed(String description) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialInitFailed(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialInitFailed(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onInterstitialInitFailed_67c8de51434de05a7ce7a00714cfd4cc(description);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialInitFailed(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialInitSuccess() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialInitSuccess()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialInitSuccess()V");
            safedk_SupersonicAdsAdapter_onInterstitialInitSuccess_2147c4450ed6cc836464489c08cb79ca();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialInitSuccess()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialLoadFailed(String description) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialLoadFailed(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialLoadFailed(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onInterstitialLoadFailed_a5a135d9f05369b084c3810a77a1a495(description);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialLoadFailed(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialLoadSuccess() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialLoadSuccess()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialLoadSuccess()V");
            safedk_SupersonicAdsAdapter_onInterstitialLoadSuccess_223e915bc26cd34f2b2f5894d9887f00();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialLoadSuccess()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialOpen() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialOpen()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialOpen()V");
            safedk_SupersonicAdsAdapter_onInterstitialOpen_b75a2ed80960866fe3a41a6c3effc186();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialOpen()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialShowFailed(String description) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialShowFailed(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialShowFailed(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onInterstitialShowFailed_bca0158f9f118a46a0f8e4b3d90e68e1(description);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialShowFailed(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnInterstitialListener
    public void onInterstitialShowSuccess() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialShowSuccess()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialShowSuccess()V");
            safedk_SupersonicAdsAdapter_onInterstitialShowSuccess_36f93dff72a2f1f7f1db74ae400d2b02();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onInterstitialShowSuccess()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnOfferWallListener
    public void onOWAdClosed() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWAdClosed()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWAdClosed()V");
            safedk_SupersonicAdsAdapter_onOWAdClosed_8a4ee5faf1bca58bac1b9243c4fd0012();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWAdClosed()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnOfferWallListener
    public boolean onOWAdCredited(int credits, int totalCredits, boolean totalCreditsFlag) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWAdCredited(IIZ)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWAdCredited(IIZ)Z");
        boolean zSafedk_SupersonicAdsAdapter_onOWAdCredited_1241593fe9e20ebd2079e99b1119f43a = safedk_SupersonicAdsAdapter_onOWAdCredited_1241593fe9e20ebd2079e99b1119f43a(credits, totalCredits, totalCreditsFlag);
        startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWAdCredited(IIZ)Z");
        return zSafedk_SupersonicAdsAdapter_onOWAdCredited_1241593fe9e20ebd2079e99b1119f43a;
    }

    @Override // com.ironsource.sdk.listeners.OnOfferWallListener
    public void onOWGeneric(String arg0, String arg1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWGeneric(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWGeneric(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onOWGeneric_17aa74fc2f6f9a16a4c7ac2802008147(arg0, arg1);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWGeneric(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnOfferWallListener
    public void onOWShowFail(String desc) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWShowFail(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWShowFail(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onOWShowFail_0ab12547b250169c2f471420b837b0ec(desc);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWShowFail(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnOfferWallListener
    public void onOWShowSuccess(String placementId) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWShowSuccess(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWShowSuccess(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onOWShowSuccess_c264f1e5fd4b5d99083cb2e63f905f3a(placementId);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOWShowSuccess(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnOfferWallListener
    public void onOfferwallEventNotificationReceived(String eventName, JSONObject extData) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOfferwallEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOfferwallEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
            safedk_SupersonicAdsAdapter_onOfferwallEventNotificationReceived_687622f6ad007f5f4133fec60e3f2cca(eventName, extData);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOfferwallEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnOfferWallListener
    public void onOfferwallInitFail(String description) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOfferwallInitFail(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOfferwallInitFail(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onOfferwallInitFail_c73c5fb312c1b2514bc8c43900b35eef(description);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOfferwallInitFail(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnOfferWallListener
    public void onOfferwallInitSuccess() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOfferwallInitSuccess()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOfferwallInitSuccess()V");
            safedk_SupersonicAdsAdapter_onOfferwallInitSuccess_9ef7761bd0de4402bd6957b853cb85f9();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onOfferwallInitSuccess()V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BaseApi
    public void onPause(Activity activity) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onPause(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onPause(Landroid/app/Activity;)V");
            safedk_SupersonicAdsAdapter_onPause_c8e8dbcbe20356c8556d60a758fc4724(activity);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onPause(Landroid/app/Activity;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVAdClicked() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdClicked()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdClicked()V");
            safedk_SupersonicAdsAdapter_onRVAdClicked_9853b4454b20121abeaf43d5b596df85();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdClicked()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVAdClosed() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdClosed()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdClosed()V");
            safedk_SupersonicAdsAdapter_onRVAdClosed_e292900a762d0691acc792ea783c4a76();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdClosed()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVAdCredited(int amount) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdCredited(I)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdCredited(I)V");
            safedk_SupersonicAdsAdapter_onRVAdCredited_5cc16fe51126d326e47531b669efd368(amount);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdCredited(I)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVAdOpened() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdOpened()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdOpened()V");
            safedk_SupersonicAdsAdapter_onRVAdOpened_d240007fef53703260c9b3b83b7f15a3();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVAdOpened()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVEventNotificationReceived(String eventName, JSONObject extData) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
            safedk_SupersonicAdsAdapter_onRVEventNotificationReceived_eb9c96cf128ca8b8ad5d8651022f1997(eventName, extData);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVInitFail(String error) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVInitFail(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVInitFail(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onRVInitFail_de54c175bf532f19e34802ba0e4ffa15(error);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVInitFail(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVInitSuccess(AdUnitsReady aur) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVInitSuccess(Lcom/ironsource/sdk/data/AdUnitsReady;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVInitSuccess(Lcom/ironsource/sdk/data/AdUnitsReady;)V");
            safedk_SupersonicAdsAdapter_onRVInitSuccess_917528c65059b224460f2c55b1d3f86f(aur);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVInitSuccess(Lcom/ironsource/sdk/data/AdUnitsReady;)V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVNoMoreOffers() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVNoMoreOffers()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVNoMoreOffers()V");
            safedk_SupersonicAdsAdapter_onRVNoMoreOffers_f4fd8f1f4a39fb9e24132f0c017d087c();
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVNoMoreOffers()V");
        }
    }

    @Override // com.ironsource.sdk.listeners.OnRewardedVideoListener
    public void onRVShowFail(String error) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVShowFail(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVShowFail(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_onRVShowFail_5a42fefccd380438466eb7865ce28cda(error);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onRVShowFail(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BaseApi
    public void onResume(Activity activity) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onResume(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onResume(Landroid/app/Activity;)V");
            safedk_SupersonicAdsAdapter_onResume_637bfbffdb3961c1c6dc1dc4fced4d29(activity);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->onResume(Landroid/app/Activity;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BaseApi
    public void setAge(int age) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setAge(I)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setAge(I)V");
            safedk_SupersonicAdsAdapter_setAge_3829ff1bffb72959ba620fc6127e7317(age);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setAge(I)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean consent) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setConsent(Z)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setConsent(Z)V");
            safedk_SupersonicAdsAdapter_setConsent_b7e7e0e48108bf8532637c0a2f7e2075(consent);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setConsent(Z)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BaseApi
    public void setGender(String gender) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setGender(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setGender(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_setGender_fa3834bed222464d3613e1a4f9aca63e(gender);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setGender(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallAdapterApi
    public void setInternalOfferwallListener(InternalOfferwallListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setInternalOfferwallListener(Lcom/ironsource/mediationsdk/sdk/InternalOfferwallListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setInternalOfferwallListener(Lcom/ironsource/mediationsdk/sdk/InternalOfferwallListener;)V");
            safedk_SupersonicAdsAdapter_setInternalOfferwallListener_7864a16e99d210e936cce9f703851d36(listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setInternalOfferwallListener(Lcom/ironsource/mediationsdk/sdk/InternalOfferwallListener;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BaseApi
    public void setMediationSegment(String segment) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setMediationSegment(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setMediationSegment(Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_setMediationSegment_65b1b75d29c5e9fe3e3daa54a9855406(segment);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setMediationSegment(Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setMediationState(AbstractSmash.MEDIATION_STATE state, String adUnit) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setMediationState(Lcom/ironsource/mediationsdk/AbstractSmash$MEDIATION_STATE;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setMediationState(Lcom/ironsource/mediationsdk/AbstractSmash$MEDIATION_STATE;Ljava/lang/String;)V");
            safedk_SupersonicAdsAdapter_setMediationState_2e1c5247916dbdc0f1ff222b9cd9f159(state, adUnit);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->setMediationState(Lcom/ironsource/mediationsdk/AbstractSmash$MEDIATION_STATE;Ljava/lang/String;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void showInterstitial(JSONObject config, InterstitialSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->showInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->showInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
            safedk_SupersonicAdsAdapter_showInterstitial_e5201156839a23be45b691ba9a1d50dc(config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->showInterstitial(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallAdapterApi
    public void showOfferwall(String placementId, JSONObject config) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->showOfferwall(Ljava/lang/String;Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->showOfferwall(Ljava/lang/String;Lorg/json/JSONObject;)V");
            safedk_SupersonicAdsAdapter_showOfferwall_435609f719e04fc6fc4a022749971efa(placementId, config);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->showOfferwall(Ljava/lang/String;Lorg/json/JSONObject;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void showRewardedVideo(JSONObject config, RewardedVideoSmashListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->showRewardedVideo(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->showRewardedVideo(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
            safedk_SupersonicAdsAdapter_showRewardedVideo_28fd9afddacea173c657ef07eef68713(config, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;->showRewardedVideo(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;)V");
        }
    }

    public static SupersonicAdsAdapter safedk_SupersonicAdsAdapter_startAdapter_3998d44c5d031fafb9a6ab4b1db2f33a(String p0) {
        return new SupersonicAdsAdapter(p0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SupersonicAdsAdapter(String p1, StartTimeStats p2) {
        super(p1);
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/adapters/supersonicads/SupersonicAdsAdapter;-><init>(Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.TIMESTAMP = "timestamp";
        this.ITEM_SIGNATURE = "itemSignature";
        this.SDK_PLUGIN_TYPE = "SDKPluginType";
        this.OW_PLACEMENT_ID = "placementId";
        this.mIsRVAvailable = false;
        this.mDidSetInitParams = false;
        this.DYNAMIC_CONTROLLER_URL = "controllerUrl";
        this.DYNAMIC_CONTROLLER_DEBUG_MODE = "debugMode";
        this.DYNAMIC_CONTROLLER_CONFIG = Constants.RequestParameters.CONTROLLER_CONFIG;
        this.APPLICATION_USER_GENDER = "applicationUserGender";
        this.APPLICATION_USER_AGE_GROUP = "applicationUserAgeGroup";
        this.LANGUAGE = SchemaSymbols.ATTVAL_LANGUAGE;
        this.MAX_VIDEO_LENGTH = "maxVideoLength";
        this.CAMPAIGN_ID = "campaignId";
        this.CUSTOM_PARAM_PREFIX = "custom_";
        this.CUSTOM_SEGMENT = "custom_Segment";
        this.ITEM_NAME = "itemName";
        this.ITEM_COUNT = "itemCount";
        this.APPLICATION_PRIVATE_KEY = "privateKey";
        this.CLIENT_SIDE_CALLBACKS = Constants.ParametersKeys.USE_CLIENT_SIDE_CALLBACKS;
        this.AD_VISIBLE_EVENT_NAME = "impressions";
    }

    public static IntegrationData safedk_SupersonicAdsAdapter_getIntegrationData_9f20508448ab4a18f99c74244c02d356(Activity p0) {
        IntegrationData ret = new IntegrationData(IronSourceConstants.IRONSOURCE_CONFIG_NAME, VERSION);
        ret.activities = new String[]{"com.ironsource.sdk.controller.ControllerActivity", "com.ironsource.sdk.controller.InterstitialActivity", "com.ironsource.sdk.controller.OpenUrlActivity"};
        return ret;
    }

    public String safedk_SupersonicAdsAdapter_getVersion_101715f4e5649a097c4c198e2aa969bb() {
        return VERSION;
    }

    public String safedk_SupersonicAdsAdapter_getCoreSDKVersion_34aae632a00a82350c4df169031bb780() {
        return SDKUtils.getSDKVersion();
    }

    public void safedk_SupersonicAdsAdapter_onPause_c8e8dbcbe20356c8556d60a758fc4724(Activity p0) {
        if (this.mSSAPublisher != null) {
            this.mSSAPublisher.onPause(p0);
        }
    }

    public void safedk_SupersonicAdsAdapter_onResume_637bfbffdb3961c1c6dc1dc4fced4d29(Activity p0) {
        if (this.mSSAPublisher != null) {
            this.mSSAPublisher.onResume(p0);
        }
    }

    public void safedk_SupersonicAdsAdapter_setAge_3829ff1bffb72959ba620fc6127e7317(int p0) {
        if (p0 >= 13 && p0 <= 17) {
            this.mUserAgeGroup = "1";
            return;
        }
        if (p0 >= 18 && p0 <= 20) {
            this.mUserAgeGroup = "2";
            return;
        }
        if (p0 >= 21 && p0 <= 24) {
            this.mUserAgeGroup = "3";
            return;
        }
        if (p0 >= 25 && p0 <= 34) {
            this.mUserAgeGroup = Values.VAST_VERSION;
            return;
        }
        if (p0 >= 35 && p0 <= 44) {
            this.mUserAgeGroup = CampaignEx.CLICKMODE_ON;
            return;
        }
        if (p0 >= 45 && p0 <= 54) {
            this.mUserAgeGroup = "6";
            return;
        }
        if (p0 >= 55 && p0 <= 64) {
            this.mUserAgeGroup = "7";
        } else if (p0 > 65 && p0 <= 120) {
            this.mUserAgeGroup = "8";
        } else {
            this.mUserAgeGroup = "0";
        }
    }

    public void safedk_SupersonicAdsAdapter_setGender_fa3834bed222464d3613e1a4f9aca63e(String p0) {
        this.mUserGender = p0;
    }

    public void safedk_SupersonicAdsAdapter_setMediationSegment_65b1b75d29c5e9fe3e3daa54a9855406(String p0) {
        this.mMediationSegment = p0;
    }

    public void safedk_SupersonicAdsAdapter_initRewardedVideo_63a1be61899d238a6a6ab9cfb5ca3cda(final Activity p0, final String p1, final String p2, final JSONObject p3, RewardedVideoSmashListener p4) {
        if (!this.mDidSetInitParams) {
            setParamsBeforeInit(p3);
        }
        p0.runOnUiThread(new Runnable() { // from class: com.ironsource.adapters.supersonicads.SupersonicAdsAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SupersonicAdsAdapter.access$002(SupersonicAdsAdapter.this, SSAFactory.getPublisherInstance(p0));
                    HashMap<String, String> rewardedVideoExtraParams = SupersonicAdsAdapter.access$100(SupersonicAdsAdapter.this, p3);
                    if (SupersonicAdsAdapter.access$200(SupersonicAdsAdapter.this)) {
                        SupersonicAdsAdapter.access$400(SupersonicAdsAdapter.this, SupersonicAdsAdapter.access$300(SupersonicAdsAdapter.this));
                    }
                    SupersonicAdsAdapter.access$000(SupersonicAdsAdapter.this).initRewardedVideo(p1, p2, SupersonicAdsAdapter.this.getProviderName(), rewardedVideoExtraParams, SupersonicAdsAdapter.this);
                } catch (Exception e) {
                    e.printStackTrace();
                    SupersonicAdsAdapter.this.onRVInitFail(Constants.JSMethods.INIT_REWARDED_VIDEO);
                }
            }
        });
    }

    public void safedk_SupersonicAdsAdapter_fetchRewardedVideo_8a028ef7a61e9fd99944b9e7093d7f9b(JSONObject p0) {
    }

    public void safedk_SupersonicAdsAdapter_showRewardedVideo_28fd9afddacea173c657ef07eef68713(JSONObject p0, RewardedVideoSmashListener p1) {
        this.mActiveRewardedVideoSmash = p1;
        if (this.mSSAPublisher != null) {
            int sessionDepth = SessionDepthManager.getInstance().getSessionDepth(1);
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
        this.mIsRVAvailable = false;
        if (this.mActiveRewardedVideoSmash != null) {
            this.mActiveRewardedVideoSmash.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        for (RewardedVideoSmashListener smash : this.mAllRewardedVideoSmashes) {
            if (smash != null) {
                smash.onRewardedVideoAvailabilityChanged(false);
            }
        }
    }

    public boolean safedk_SupersonicAdsAdapter_isRewardedVideoAvailable_997ca299590b01235e5e416326419646(JSONObject p0) {
        boolean z;
        synchronized (this) {
            z = this.mIsRVAvailable;
        }
        return z;
    }

    public void safedk_SupersonicAdsAdapter_initInterstitial_0f1d5ffbe0410125488b83a656f0d904(final Activity p0, final String p1, final String p2, JSONObject p3, InterstitialSmashListener p4) {
        if (!this.mDidSetInitParams) {
            setParamsBeforeInit(p3);
        }
        p0.runOnUiThread(new Runnable() { // from class: com.ironsource.adapters.supersonicads.SupersonicAdsAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SupersonicAdsAdapter.access$002(SupersonicAdsAdapter.this, SSAFactory.getPublisherInstance(p0));
                    HashMap<String, String> interstitialExtraParams = SupersonicAdsAdapter.access$500(SupersonicAdsAdapter.this);
                    if (SupersonicAdsAdapter.access$200(SupersonicAdsAdapter.this)) {
                        SupersonicAdsAdapter.access$400(SupersonicAdsAdapter.this, SupersonicAdsAdapter.access$300(SupersonicAdsAdapter.this));
                    }
                    SupersonicAdsAdapter.access$000(SupersonicAdsAdapter.this).initInterstitial(p1, p2, SupersonicAdsAdapter.this.getProviderName(), interstitialExtraParams, SupersonicAdsAdapter.this);
                } catch (Exception e) {
                    e.printStackTrace();
                    SupersonicAdsAdapter.this.onInterstitialInitFailed(e.getMessage());
                }
            }
        });
    }

    public void safedk_SupersonicAdsAdapter_loadInterstitial_92d381289c18773854e6e0283cb43696(JSONObject p0, InterstitialSmashListener p1) {
        if (this.mSSAPublisher != null) {
            JSONObject loadParams = new JSONObject();
            try {
                loadParams.put("demandSourceName", getProviderName());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.mSSAPublisher.loadInterstitial(loadParams);
            return;
        }
        log(IronSourceLogger.IronSourceTag.NATIVE, "Please call initInterstitial before calling loadInterstitial", 2);
        for (InterstitialSmashListener smash : this.mAllInterstitialSmashes) {
            if (smash != null) {
                smash.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Load was called before Init"));
            }
        }
    }

    public void safedk_SupersonicAdsAdapter_showInterstitial_e5201156839a23be45b691ba9a1d50dc(JSONObject p0, InterstitialSmashListener p1) {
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
            this.mSSAPublisher.showInterstitial(showParams);
            return;
        }
        log(IronSourceLogger.IronSourceTag.NATIVE, "Please call loadInterstitial before calling showInterstitial", 2);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
    }

    public boolean safedk_SupersonicAdsAdapter_isInterstitialReady_6a18736eab60115a0d768ba962c58b84(JSONObject p0) {
        return this.mSSAPublisher != null && this.mSSAPublisher.isInterstitialAdAvailable(getProviderName());
    }

    public void safedk_SupersonicAdsAdapter_setInternalOfferwallListener_7864a16e99d210e936cce9f703851d36(InternalOfferwallListener p0) {
        this.mOfferwallListener = p0;
    }

    public void safedk_SupersonicAdsAdapter_initOfferwall_e571e6173d8bf663808f35b6ec45b5da(final Activity p0, final String p1, final String p2, final JSONObject p3) {
        if (!this.mDidSetInitParams) {
            setParamsBeforeInit(p3);
        }
        p0.runOnUiThread(new Runnable() { // from class: com.ironsource.adapters.supersonicads.SupersonicAdsAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Map<String, String> offerwallExtraParams = SupersonicAdsAdapter.access$600(SupersonicAdsAdapter.this, p3);
                    SupersonicAdsAdapter.access$002(SupersonicAdsAdapter.this, SSAFactory.getPublisherInstance(p0));
                    if (SupersonicAdsAdapter.access$200(SupersonicAdsAdapter.this)) {
                        SupersonicAdsAdapter.access$400(SupersonicAdsAdapter.this, SupersonicAdsAdapter.access$300(SupersonicAdsAdapter.this));
                    }
                    SupersonicAdsAdapter.access$000(SupersonicAdsAdapter.this).initOfferWall(p1, p2, offerwallExtraParams, SupersonicAdsAdapter.this);
                } catch (Exception e) {
                    e.printStackTrace();
                    IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.ADAPTER_API, SupersonicAdsAdapter.this.getProviderName() + ":initOfferwall(userId:" + p2 + ")", e);
                    SupersonicAdsAdapter.access$700(SupersonicAdsAdapter.this).onOfferwallAvailable(false, ErrorBuilder.buildInitFailedError("Adapter initialization failure - " + SupersonicAdsAdapter.this.getProviderName() + " - " + e.getMessage(), IronSourceConstants.OFFERWALL_AD_UNIT));
                }
            }
        });
    }

    public void safedk_SupersonicAdsAdapter_getOfferwallCredits_30f69c94791c0c77dc6c21ef5ef51ae2() {
        if (this.mSSAPublisher != null) {
            String appKey = IronSourceObject.getInstance().getIronSourceAppKey();
            String userId = IronSourceObject.getInstance().getIronSourceUserId();
            this.mSSAPublisher.getOfferWallCredits(appKey, userId, this);
            return;
        }
        log(IronSourceLogger.IronSourceTag.NATIVE, "Please call init before calling getOfferwallCredits", 2);
    }

    public void safedk_SupersonicAdsAdapter_showOfferwall_435609f719e04fc6fc4a022749971efa(String p0, JSONObject p1) {
        Map<String, String> offerwallExtraParams = getOfferwallExtraParams(p1);
        if (offerwallExtraParams != null) {
            offerwallExtraParams.put("placementId", p0);
        }
        if (this.mSSAPublisher != null) {
            this.mSSAPublisher.showOfferWall(offerwallExtraParams);
        } else {
            log(IronSourceLogger.IronSourceTag.NATIVE, "Please call init before calling showOfferwall", 2);
        }
    }

    public boolean safedk_SupersonicAdsAdapter_isOfferwallAvailable_3a105c85571a0427551e2111c14c3942() {
        return true;
    }

    private void safedk_SupersonicAdsAdapter_setParamsBeforeInit_92e992736b13c4d91272c4ebe0b859a0(JSONObject p0) {
        synchronized (this) {
            this.mDidSetInitParams = true;
            SDKUtils.setControllerUrl(p0.optString("controllerUrl"));
            if (isAdaptersDebugEnabled()) {
                SDKUtils.setDebugMode(3);
            } else {
                SDKUtils.setDebugMode(p0.optInt("debugMode", 0));
            }
            SDKUtils.setControllerConfig(p0.optString(Constants.RequestParameters.CONTROLLER_CONFIG, ""));
        }
    }

    private HashMap<String, String> safedk_SupersonicAdsAdapter_getGenenralExtraParams_ebe44095c7f5ebacd35abd06618e150d() {
        HashMap<String, String> params = new HashMap<>();
        if (!TextUtils.isEmpty(this.mUserAgeGroup)) {
            params.put("applicationUserAgeGroup", this.mUserAgeGroup);
        }
        if (!TextUtils.isEmpty(this.mUserGender)) {
            params.put("applicationUserGender", this.mUserGender);
        }
        String pluginType = getPluginType();
        if (!TextUtils.isEmpty(pluginType)) {
            params.put("SDKPluginType", pluginType);
        }
        return params;
    }

    private HashMap<String, String> safedk_SupersonicAdsAdapter_getRewardedVideoExtraParams_2680a75e2bb08f4c7e4ee0312fb70b17(JSONObject p0) {
        HashMap<String, String> rvExtraParams = getGenenralExtraParams();
        String language = p0.optString(SchemaSymbols.ATTVAL_LANGUAGE);
        if (!TextUtils.isEmpty(language)) {
            rvExtraParams.put(SchemaSymbols.ATTVAL_LANGUAGE, language);
        }
        String maxVideoLength = p0.optString("maxVideoLength");
        if (!TextUtils.isEmpty(maxVideoLength)) {
            rvExtraParams.put("maxVideoLength", maxVideoLength);
        }
        String campaignId = p0.optString("campaignId");
        if (!TextUtils.isEmpty(campaignId)) {
            rvExtraParams.put("campaignId", campaignId);
        }
        if (!TextUtils.isEmpty(this.mMediationSegment)) {
            rvExtraParams.put("custom_Segment", this.mMediationSegment);
        }
        addItemNameCountSignature(rvExtraParams, p0);
        Map<String, String> customParams = SupersonicConfig.getConfigObj().getRewardedVideoCustomParams();
        if (customParams != null && !customParams.isEmpty()) {
            rvExtraParams.putAll(customParams);
        }
        return rvExtraParams;
    }

    private HashMap<String, String> safedk_SupersonicAdsAdapter_getInterstitialExtraParams_9c2aac73f33b8eb8504d07ca46041c05() {
        return getGenenralExtraParams();
    }

    private HashMap<String, String> safedk_SupersonicAdsAdapter_getOfferwallExtraParams_b2d16d6b03ea6ef96118a9d2d031be35(JSONObject p0) {
        HashMap<String, String> owExtraParams = getGenenralExtraParams();
        String language = p0.optString(SchemaSymbols.ATTVAL_LANGUAGE);
        if (!TextUtils.isEmpty(language)) {
            owExtraParams.put(SchemaSymbols.ATTVAL_LANGUAGE, language);
        }
        boolean clientSideCallbacks = SupersonicConfig.getConfigObj().getClientSideCallbacks();
        owExtraParams.put(Constants.ParametersKeys.USE_CLIENT_SIDE_CALLBACKS, String.valueOf(clientSideCallbacks));
        Map<String, String> customParams = SupersonicConfig.getConfigObj().getOfferwallCustomParams();
        if (customParams != null && !customParams.isEmpty()) {
            owExtraParams.putAll(customParams);
        }
        addItemNameCountSignature(owExtraParams, p0);
        return owExtraParams;
    }

    private void safedk_SupersonicAdsAdapter_addItemNameCountSignature_8eb63f658fe5f3fffaea75b73f40d6a6(HashMap<String, String> params, JSONObject p1) {
        try {
            String itemName = p1.optString("itemName");
            int itemCount = p1.optInt("itemCount", -1);
            String privateKey = p1.optString("privateKey");
            boolean shouldAddSignature = true;
            if (TextUtils.isEmpty(itemName)) {
                shouldAddSignature = false;
            } else {
                params.put("itemName", itemName);
            }
            if (TextUtils.isEmpty(privateKey)) {
                shouldAddSignature = false;
            }
            if (itemCount == -1) {
                shouldAddSignature = false;
            } else {
                params.put("itemCount", String.valueOf(itemCount));
            }
            if (shouldAddSignature) {
                int timestamp = IronSourceUtils.getCurrentTimestamp();
                params.put("timestamp", String.valueOf(timestamp));
                params.put("itemSignature", createItemSig(timestamp, itemName, itemCount, privateKey));
            }
        } catch (Exception e) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.ADAPTER_API, " addItemNameCountSignature", e);
        }
    }

    private String safedk_SupersonicAdsAdapter_createItemSig_131aff63d84294da9479765bbd3353bd(int p0, String p1, int p2, String p3) {
        return IronSourceUtils.getMD5(p0 + p1 + p2 + p3);
    }

    private String safedk_SupersonicAdsAdapter_createMinimumOfferCommissionSig_ef384fc1c45615b24e77df9cb6c6df50(double p0, String p1) {
        return IronSourceUtils.getMD5(p0 + p1);
    }

    private String safedk_SupersonicAdsAdapter_createUserCreationDateSig_6d04abe7b5e157584e3ba34aefbb4d3a(String p0, String p1, String p2) {
        return IronSourceUtils.getMD5(p0 + p1 + p2);
    }

    public void safedk_SupersonicAdsAdapter_onRVNoMoreOffers_f4fd8f1f4a39fb9e24132f0c017d087c() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRVNoMoreOffers ", 1);
        this.mIsRVAvailable = false;
        for (RewardedVideoSmashListener smash : this.mAllRewardedVideoSmashes) {
            if (smash != null) {
                smash.onRewardedVideoAvailabilityChanged(false);
            }
        }
    }

    public void safedk_SupersonicAdsAdapter_onRVInitSuccess_917528c65059b224460f2c55b1d3f86f(AdUnitsReady p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRVInitSuccess ", 1);
        int numOfAdUnits = 0;
        try {
            numOfAdUnits = Integer.parseInt(p0.getNumOfAdUnits());
        } catch (NumberFormatException e) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "onRVInitSuccess:parseInt()", e);
        }
        boolean availability = numOfAdUnits > 0;
        this.mIsRVAvailable = availability;
        for (RewardedVideoSmashListener smash : this.mAllRewardedVideoSmashes) {
            if (smash != null) {
                smash.onRewardedVideoAvailabilityChanged(availability);
            }
        }
    }

    public void safedk_SupersonicAdsAdapter_onRVInitFail_de54c175bf532f19e34802ba0e4ffa15(String p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRVInitFail ", 1);
        for (RewardedVideoSmashListener smash : this.mAllRewardedVideoSmashes) {
            if (smash != null) {
                smash.onRewardedVideoAvailabilityChanged(false);
            }
        }
    }

    public void safedk_SupersonicAdsAdapter_onRVAdClicked_9853b4454b20121abeaf43d5b596df85() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRVAdClicked ", 1);
        if (this.mActiveRewardedVideoSmash != null) {
            this.mActiveRewardedVideoSmash.onRewardedVideoAdClicked();
        }
    }

    public void safedk_SupersonicAdsAdapter_onRVEventNotificationReceived_eb9c96cf128ca8b8ad5d8651022f1997(String p0, JSONObject p1) {
        if (p1 != null) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRVEventNotificationReceived: " + p0 + " extData: " + p1.toString(), 1);
        }
        if (!TextUtils.isEmpty(p0) && "impressions".equals(p0) && this.mActiveRewardedVideoSmash != null) {
            this.mActiveRewardedVideoSmash.onRewardedVideoAdVisible();
        }
    }

    public void safedk_SupersonicAdsAdapter_onRVShowFail_5a42fefccd380438466eb7865ce28cda(String p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRVShowFail ", 1);
        if (this.mActiveRewardedVideoSmash != null) {
            this.mActiveRewardedVideoSmash.onRewardedVideoAdShowFailed(new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, p0));
        }
    }

    public void safedk_SupersonicAdsAdapter_onRVAdCredited_5cc16fe51126d326e47531b669efd368(int p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRVAdCredited ", 1);
        if (this.mActiveRewardedVideoSmash != null) {
            this.mActiveRewardedVideoSmash.onRewardedVideoAdRewarded();
        }
    }

    public void safedk_SupersonicAdsAdapter_onRVAdClosed_e292900a762d0691acc792ea783c4a76() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRVAdClosed ", 1);
        if (this.mActiveRewardedVideoSmash != null) {
            this.mActiveRewardedVideoSmash.onRewardedVideoAdClosed();
        }
    }

    public void safedk_SupersonicAdsAdapter_onRVAdOpened_d240007fef53703260c9b3b83b7f15a3() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onRVAdOpened ", 1);
        if (this.mActiveRewardedVideoSmash != null) {
            this.mActiveRewardedVideoSmash.onRewardedVideoAdOpened();
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialInitSuccess_2147c4450ed6cc836464489c08cb79ca() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialInitSuccess ", 1);
        for (InterstitialSmashListener smash : this.mAllInterstitialSmashes) {
            if (smash != null) {
                smash.onInterstitialInitSuccess();
            }
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialInitFailed_67c8de51434de05a7ce7a00714cfd4cc(String p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialInitFailed ", 1);
        for (InterstitialSmashListener smash : this.mAllInterstitialSmashes) {
            if (smash != null) {
                smash.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError(p0, "Interstitial"));
            }
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialLoadSuccess_223e915bc26cd34f2b2f5894d9887f00() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialLoadSuccess ", 1);
        for (InterstitialSmashListener smash : this.mAllInterstitialSmashes) {
            if (smash != null) {
                smash.onInterstitialAdReady();
            }
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialLoadFailed_a5a135d9f05369b084c3810a77a1a495(String p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialAdLoadFailed ", 1);
        for (InterstitialSmashListener smash : this.mAllInterstitialSmashes) {
            if (smash != null) {
                smash.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError(p0));
            }
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialOpen_b75a2ed80960866fe3a41a6c3effc186() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialAdOpened ", 1);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdOpened();
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialClose_4fe02ffd7f29189961b2574b3e490888() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialAdClosed ", 1);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdClosed();
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialShowSuccess_36f93dff72a2f1f7f1db74ae400d2b02() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialAdShowSucceeded ", 1);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdShowSucceeded();
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialShowFailed_bca0158f9f118a46a0f8e4b3d90e68e1(String p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialAdShowFailed ", 1);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdShowFailed(ErrorBuilder.buildShowFailedError("Interstitial", p0));
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialClick_374bbc792b369ac28f5a6083e9566981() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialAdClicked ", 1);
        if (this.mActiveInterstitialSmash != null) {
            this.mActiveInterstitialSmash.onInterstitialAdClicked();
        }
    }

    public void safedk_SupersonicAdsAdapter_onInterstitialEventNotificationReceived_e55b43e40696064bd06cf8d7eb8073d1(String p0, JSONObject p1) {
        if (p1 != null) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onInterstitialEventNotificationReceived: " + p0 + " extData: " + p1.toString(), 1);
            if (!TextUtils.isEmpty(p0) && "impressions".equals(p0) && this.mActiveInterstitialSmash != null) {
                this.mActiveInterstitialSmash.onInterstitialAdVisible();
            }
        }
    }

    public void safedk_SupersonicAdsAdapter_onOfferwallInitSuccess_9ef7761bd0de4402bd6957b853cb85f9() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onOfferwallInitSuccess ", 1);
        if (this.mOfferwallListener != null) {
            this.mOfferwallListener.onOfferwallAvailable(true);
        }
    }

    public void safedk_SupersonicAdsAdapter_onOfferwallInitFail_c73c5fb312c1b2514bc8c43900b35eef(String p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onOfferwallInitFail ", 1);
        if (this.mOfferwallListener != null) {
            IronSourceError sse = ErrorBuilder.buildGenericError(p0);
            this.mOfferwallListener.onOfferwallAvailable(false, sse);
        }
    }

    public void safedk_SupersonicAdsAdapter_onOfferwallEventNotificationReceived_687622f6ad007f5f4133fec60e3f2cca(String p0, JSONObject p1) {
        if (p1 != null) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onOfferwallEventNotificationReceived ", 1);
        }
    }

    public void safedk_SupersonicAdsAdapter_onOWShowSuccess_c264f1e5fd4b5d99083cb2e63f905f3a(String p0) {
        if (TextUtils.isEmpty(p0)) {
            log(IronSourceLogger.IronSourceTag.ADAPTER_API, getProviderName() + ":onOWShowSuccess()", 1);
        } else {
            log(IronSourceLogger.IronSourceTag.ADAPTER_API, getProviderName() + ":onOWShowSuccess(placementId:" + p0 + ")", 1);
        }
        if (this.mOfferwallListener != null) {
            this.mOfferwallListener.onOfferwallOpened();
        }
    }

    public void safedk_SupersonicAdsAdapter_onOWShowFail_0ab12547b250169c2f471420b837b0ec(String p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onOWShowFail ", 1);
        if (this.mOfferwallListener != null) {
            IronSourceError sse = ErrorBuilder.buildGenericError(p0);
            this.mOfferwallListener.onOfferwallShowFailed(sse);
        }
    }

    public void safedk_SupersonicAdsAdapter_onOWGeneric_17aa74fc2f6f9a16a4c7ac2802008147(String p0, String p1) {
    }

    public boolean safedk_SupersonicAdsAdapter_onOWAdCredited_1241593fe9e20ebd2079e99b1119f43a(int p0, int p1, boolean p2) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onOWAdCredited ", 1);
        return this.mOfferwallListener != null && this.mOfferwallListener.onOfferwallAdCredited(p0, p1, p2);
    }

    public void safedk_SupersonicAdsAdapter_onOWAdClosed_8a4ee5faf1bca58bac1b9243c4fd0012() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onOWAdClosed ", 1);
        if (this.mOfferwallListener != null) {
            this.mOfferwallListener.onOfferwallClosed();
        }
    }

    public void safedk_SupersonicAdsAdapter_onGetOWCreditsFailed_640507502414c989ef04d797aebb25be(String p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :onGetOWCreditsFailed ", 1);
        if (this.mOfferwallListener != null) {
            IronSourceError sse = ErrorBuilder.buildGenericError(p0);
            this.mOfferwallListener.onGetOfferwallCreditsFailed(sse);
        }
    }

    protected void safedk_SupersonicAdsAdapter_setMediationState_2e1c5247916dbdc0f1ff222b9cd9f159(AbstractSmash.MEDIATION_STATE p0, String p1) {
        if (this.mSSAPublisher != null) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, getProviderName() + " :setMediationState(" + p1 + " , " + getProviderName() + " , " + p0.getValue() + ")", 1);
            this.mSSAPublisher.setMediationState(p1, getProviderName(), p0.getValue());
        }
    }

    protected void safedk_SupersonicAdsAdapter_setConsent_b7e7e0e48108bf8532637c0a2f7e2075(boolean p0) {
        this.mDidSetConsent = true;
        this.mConsent = p0;
        applyConsent(p0);
    }

    private void safedk_SupersonicAdsAdapter_applyConsent_434e8caa316574be0467a43bafbd7cb1(boolean p0) {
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
