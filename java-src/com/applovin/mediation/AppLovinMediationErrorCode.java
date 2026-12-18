package com.applovin.mediation;

import com.applovin.sdk.AppLovinErrorCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class AppLovinMediationErrorCode {
    public static final AppLovinMediationErrorCode ADAPTER_CONFIGURATION_ERROR = null;
    public static final AppLovinMediationErrorCode ADAPTER_NOT_FOUND = null;
    public static final AppLovinMediationErrorCode INTERNAL_AD_SIZE_NOT_SUPPORTED = null;
    public static final AppLovinMediationErrorCode INTERNAL_AD_TYPE_NOT_SUPPORTED = null;
    public static final AppLovinMediationErrorCode INTERNAL_ERROR = null;
    public static final AppLovinMediationErrorCode NETWORK_AD_NOT_READY = null;
    public static final AppLovinMediationErrorCode NETWORK_BAD_REQUEST = null;
    public static final AppLovinMediationErrorCode NETWORK_DISPLAY_INVALID_STATE = null;
    public static final AppLovinMediationErrorCode NETWORK_DISPLAY_UNSPECIFIED = null;
    public static final AppLovinMediationErrorCode NETWORK_INTERNAL_ERROR = null;
    public static final AppLovinMediationErrorCode NETWORK_INVALID_CONFIGURATION = null;
    public static final AppLovinMediationErrorCode NETWORK_INVALID_STATE = null;
    public static final AppLovinMediationErrorCode NETWORK_NO_CONNECTION = null;
    public static final AppLovinMediationErrorCode NETWORK_NO_FILL = null;
    public static final AppLovinMediationErrorCode NETWORK_SERVER_ERROR = null;
    public static final AppLovinMediationErrorCode NETWORK_TIMEOUT = null;
    public static final AppLovinMediationErrorCode NETWORK_UNSPECIFIED = null;
    private static final /* synthetic */ AppLovinMediationErrorCode[] b = null;
    private final int a;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/AppLovinMediationErrorCode;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.g, "Lcom/applovin/mediation/AppLovinMediationErrorCode;-><clinit>()V");
        safedk_AppLovinMediationErrorCode_clinit_8a719aaeccb6fc671e33e810ef2cf2db();
        startTimeStats.stopMeasure("Lcom/applovin/mediation/AppLovinMediationErrorCode;-><clinit>()V");
    }

    private AppLovinMediationErrorCode(String str, int i, int i2) {
        super(str, i);
        this.a = i2;
    }

    static void safedk_AppLovinMediationErrorCode_clinit_8a719aaeccb6fc671e33e810ef2cf2db() {
        ADAPTER_CONFIGURATION_ERROR = new AppLovinMediationErrorCode("ADAPTER_CONFIGURATION_ERROR", 0, -5100);
        ADAPTER_NOT_FOUND = new AppLovinMediationErrorCode("ADAPTER_NOT_FOUND", 1, AppLovinErrorCodes.MEDIATION_ADAPTER_TIMEOUT);
        NETWORK_UNSPECIFIED = new AppLovinMediationErrorCode("NETWORK_UNSPECIFIED", 2, -5200);
        NETWORK_INVALID_STATE = new AppLovinMediationErrorCode("NETWORK_INVALID_STATE", 3, -5201);
        NETWORK_INVALID_CONFIGURATION = new AppLovinMediationErrorCode("NETWORK_INVALID_CONFIGURATION", 4, -5202);
        NETWORK_BAD_REQUEST = new AppLovinMediationErrorCode("NETWORK_BAD_REQUEST", 5, -5203);
        NETWORK_TIMEOUT = new AppLovinMediationErrorCode("NETWORK_TIMEOUT", 6, AppLovinErrorCodes.MEDIATION_ADAPTER_LOAD_FAILED_ON_RENDER);
        NETWORK_NO_CONNECTION = new AppLovinMediationErrorCode("NETWORK_NO_CONNECTION", 7, AppLovinErrorCodes.MEDIATION_ADAPTER_RENDER_NOT_READY_AD);
        NETWORK_NO_FILL = new AppLovinMediationErrorCode("NETWORK_NO_FILL", 8, -5204);
        NETWORK_AD_NOT_READY = new AppLovinMediationErrorCode("NETWORK_AD_NOT_READY", 9, -5205);
        NETWORK_SERVER_ERROR = new AppLovinMediationErrorCode("NETWORK_SERVER_ERROR", 10, -5206);
        NETWORK_INTERNAL_ERROR = new AppLovinMediationErrorCode("NETWORK_INTERNAL_ERROR", 11, -5206);
        NETWORK_DISPLAY_UNSPECIFIED = new AppLovinMediationErrorCode("NETWORK_DISPLAY_UNSPECIFIED", 12, -5300);
        NETWORK_DISPLAY_INVALID_STATE = new AppLovinMediationErrorCode("NETWORK_DISPLAY_INVALID_STATE", 13, -5301);
        INTERNAL_ERROR = new AppLovinMediationErrorCode("INTERNAL_ERROR", 14, -5500);
        INTERNAL_AD_TYPE_NOT_SUPPORTED = new AppLovinMediationErrorCode("INTERNAL_AD_TYPE_NOT_SUPPORTED", 15, -5501);
        INTERNAL_AD_SIZE_NOT_SUPPORTED = new AppLovinMediationErrorCode("INTERNAL_AD_SIZE_NOT_SUPPORTED", 16, -5502);
        b = new AppLovinMediationErrorCode[]{ADAPTER_CONFIGURATION_ERROR, ADAPTER_NOT_FOUND, NETWORK_UNSPECIFIED, NETWORK_INVALID_STATE, NETWORK_INVALID_CONFIGURATION, NETWORK_BAD_REQUEST, NETWORK_TIMEOUT, NETWORK_NO_CONNECTION, NETWORK_NO_FILL, NETWORK_AD_NOT_READY, NETWORK_SERVER_ERROR, NETWORK_INTERNAL_ERROR, NETWORK_DISPLAY_UNSPECIFIED, NETWORK_DISPLAY_INVALID_STATE, INTERNAL_ERROR, INTERNAL_AD_TYPE_NOT_SUPPORTED, INTERNAL_AD_SIZE_NOT_SUPPORTED};
    }

    public static AppLovinMediationErrorCode valueOf(String str) {
        return (AppLovinMediationErrorCode) Enum.valueOf(AppLovinMediationErrorCode.class, str);
    }

    public static AppLovinMediationErrorCode[] values() {
        return (AppLovinMediationErrorCode[]) b.clone();
    }

    public int getErrorCode() {
        return this.a;
    }
}
