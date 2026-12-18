package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.outfit7.ads.interfaces.Adapter;
import com.outfit7.funnetworks.util.Logger;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;
import com.vungle.warren.InitCallback;
import com.vungle.warren.Vungle;

/* JADX INFO: loaded from: classes4.dex */
public class VungleManager {
    private static final String TAG = Logger.createTag(VungleManager.class);
    private static final VungleManager INSTANCE = new VungleManager();
    private static String CONSENT_MESSAGE_VERSION = "1.0.0";

    public static void safedk_Vungle_init_6478fad19c7fd3119726db46d5419e3a(String p0, Context p1, InitCallback p2) {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->init(Ljava/lang/String;Landroid/content/Context;Lcom/vungle/warren/InitCallback;)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Vungle;->init(Ljava/lang/String;Landroid/content/Context;Lcom/vungle/warren/InitCallback;)V");
            Vungle.init(p0, p1, p2);
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->init(Ljava/lang/String;Landroid/content/Context;Lcom/vungle/warren/InitCallback;)V");
        }
    }

    public static void safedk_Vungle_updateConsentStatus_387e1da5768184e97d01263030735b5e(Vungle.Consent p0, String p1) {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/Vungle;->updateConsentStatus(Lcom/vungle/warren/Vungle$Consent;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Vungle;->updateConsentStatus(Lcom/vungle/warren/Vungle$Consent;Ljava/lang/String;)V");
            Vungle.updateConsentStatus(p0, p1);
            startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle;->updateConsentStatus(Lcom/vungle/warren/Vungle$Consent;Ljava/lang/String;)V");
        }
    }

    public static Vungle.Consent safedk_getSField_Vungle$Consent_OPTED_IN_bafe1f413da5e16200391e5f2087be8b() {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: SField> Lcom/vungle/warren/Vungle$Consent;->OPTED_IN:Lcom/vungle/warren/Vungle$Consent;");
        if (!DexBridge.isSDKEnabled(b.b)) {
            return (Vungle.Consent) DexBridge.generateEmptyObject("Lcom/vungle/warren/Vungle$Consent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Vungle$Consent;->OPTED_IN:Lcom/vungle/warren/Vungle$Consent;");
        Vungle.Consent consent = Vungle.Consent.OPTED_IN;
        startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle$Consent;->OPTED_IN:Lcom/vungle/warren/Vungle$Consent;");
        return consent;
    }

    public static Vungle.Consent safedk_getSField_Vungle$Consent_OPTED_OUT_460da503a951b5011de63f8c2bc4d628() {
        com.safedk.android.utils.Logger.d("Vungle|SafeDK: SField> Lcom/vungle/warren/Vungle$Consent;->OPTED_OUT:Lcom/vungle/warren/Vungle$Consent;");
        if (!DexBridge.isSDKEnabled(b.b)) {
            return (Vungle.Consent) DexBridge.generateEmptyObject("Lcom/vungle/warren/Vungle$Consent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Vungle$Consent;->OPTED_OUT:Lcom/vungle/warren/Vungle$Consent;");
        Vungle.Consent consent = Vungle.Consent.OPTED_OUT;
        startTimeStats.stopMeasure("Lcom/vungle/warren/Vungle$Consent;->OPTED_OUT:Lcom/vungle/warren/Vungle$Consent;");
        return consent;
    }

    private VungleManager() {
    }

    public static VungleManager getInstance() {
        return INSTANCE;
    }

    public synchronized void init(Activity activity, final String appId, final String placementId) {
        safedk_Vungle_init_6478fad19c7fd3119726db46d5419e3a(appId, activity.getApplicationContext(), new InitCallback() { // from class: com.outfit7.ads.adapters.VungleManager.1
            @Override // com.vungle.warren.InitCallback
            public void onSuccess() {
                Logger.debug(VungleManager.TAG, "init success");
            }

            @Override // com.vungle.warren.InitCallback
            public void onError(Throwable throwable) {
                if (VungleManager.this.isThrowableMessage(throwable)) {
                    String errExpl = throwable.getMessage();
                    if (errExpl.equals("10009")) {
                        errExpl = errExpl + " (Could not init with the placements specified). AppId = " + appId + ", Placements = " + placementId;
                    }
                    Logger.debug(VungleManager.TAG, "init failure: %s", (Object) errExpl);
                }
            }

            @Override // com.vungle.warren.InitCallback
            public void onAutoCacheAdAvailable(String placementId2) {
            }
        });
    }

    public boolean isThrowableMessage(Throwable throwable) {
        String str;
        boolean throwableMessageNotNull = (throwable == null || throwable.getMessage() == null) ? false : true;
        if (!throwableMessageNotNull) {
            String str2 = TAG;
            if (throwable != null) {
                str = "Throwable message is null" + (throwable.getClass().getSimpleName() != null ? " [" + throwable.getClass().getSimpleName() + "]." : ".");
            } else {
                str = "Error throwable is null.";
            }
            Logger.debug(str2, str);
        }
        return throwableMessageNotNull;
    }

    public void setGDPR(Adapter adapter) {
        Vungle.Consent consentStatus = safedk_getSField_Vungle$Consent_OPTED_OUT_460da503a951b5011de63f8c2bc4d628();
        if (adapter.getAgeGateInfo().isGdprCountry() && adapter.isIBAMode()) {
            boolean isConsent = adapter.getAgeGateInfo().haveConsentForProvider(adapter.getNetworkName().toString());
            if (isConsent) {
                consentStatus = safedk_getSField_Vungle$Consent_OPTED_IN_bafe1f413da5e16200391e5f2087be8b();
            }
        }
        safedk_Vungle_updateConsentStatus_387e1da5768184e97d01263030735b5e(consentStatus, CONSENT_MESSAGE_VERSION);
    }
}
