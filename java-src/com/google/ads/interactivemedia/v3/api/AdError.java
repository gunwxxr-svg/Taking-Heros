package com.google.ads.interactivemedia.v3.api;

import android.support.v4.view.PointerIconCompat;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tonyodev.fetch.FetchConst;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes4.dex */
public final class AdError extends Exception {
    private final AdErrorCode a;
    private final AdErrorType b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: IMASDK */
    public static final class AdErrorCode {
        public static final AdErrorCode ADS_REQUEST_NETWORK_ERROR = null;
        public static final AdErrorCode COMPANION_AD_LOADING_FAILED = null;
        public static final AdErrorCode FAILED_TO_REQUEST_ADS = null;
        public static final AdErrorCode INTERNAL_ERROR = null;
        public static final AdErrorCode INVALID_ARGUMENTS = null;
        public static final AdErrorCode OVERLAY_AD_LOADING_FAILED = null;
        public static final AdErrorCode OVERLAY_AD_PLAYING_FAILED = null;
        public static final AdErrorCode PLAYLIST_NO_CONTENT_TRACKING = null;
        public static final AdErrorCode UNKNOWN_AD_RESPONSE = null;
        public static final AdErrorCode UNKNOWN_ERROR = null;
        public static final AdErrorCode VAST_ASSET_NOT_FOUND = null;
        public static final AdErrorCode VAST_EMPTY_RESPONSE = null;
        public static final AdErrorCode VAST_LINEAR_ASSET_MISMATCH = null;
        public static final AdErrorCode VAST_LOAD_TIMEOUT = null;
        public static final AdErrorCode VAST_MALFORMED_RESPONSE = null;
        public static final AdErrorCode VAST_MEDIA_LOAD_TIMEOUT = null;
        public static final AdErrorCode VAST_NONLINEAR_ASSET_MISMATCH = null;
        public static final AdErrorCode VAST_TOO_MANY_REDIRECTS = null;
        public static final AdErrorCode VIDEO_PLAY_ERROR = null;
        private static final /* synthetic */ AdErrorCode[] b = null;
        private final int a;

        static {
            Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;-><clinit>()V");
            safedk_AdError$AdErrorCode_clinit_729c1c4b33726c2e5f058df8f2b245da();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;-><clinit>()V");
        }

        public static AdErrorCode[] values() {
            return (AdErrorCode[]) b.clone();
        }

        public static AdErrorCode valueOf(String str) {
            return (AdErrorCode) Enum.valueOf(AdErrorCode.class, str);
        }

        private AdErrorCode(String str, int i, int i2) {
            super(str, i);
            this.a = i2;
        }

        public int getErrorNumber() {
            return this.a;
        }

        static AdErrorCode a(int i) {
            for (AdErrorCode adErrorCode : values()) {
                if (adErrorCode.getErrorNumber() == i) {
                    return adErrorCode;
                }
            }
            if (1204 == i) {
                return INTERNAL_ERROR;
            }
            return UNKNOWN_ERROR;
        }

        public boolean equals(int i) {
            return this.a == i;
        }

        @Override // java.lang.Enum
        public String toString() {
            String strName = name();
            return new StringBuilder(String.valueOf(strName).length() + 41).append("AdErrorCode [name: ").append(strName).append(", number: ").append(this.a).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
        }

        static void safedk_AdError$AdErrorCode_clinit_729c1c4b33726c2e5f058df8f2b245da() {
            INTERNAL_ERROR = new AdErrorCode("INTERNAL_ERROR", 0, -1);
            VAST_MALFORMED_RESPONSE = new AdErrorCode("VAST_MALFORMED_RESPONSE", 1, 100);
            UNKNOWN_AD_RESPONSE = new AdErrorCode("UNKNOWN_AD_RESPONSE", 2, PointerIconCompat.TYPE_ALIAS);
            VAST_LOAD_TIMEOUT = new AdErrorCode("VAST_LOAD_TIMEOUT", 3, 301);
            VAST_TOO_MANY_REDIRECTS = new AdErrorCode("VAST_TOO_MANY_REDIRECTS", 4, IronSourceConstants.OFFERWALL_AVAILABLE);
            VIDEO_PLAY_ERROR = new AdErrorCode("VIDEO_PLAY_ERROR", 5, 400);
            VAST_MEDIA_LOAD_TIMEOUT = new AdErrorCode("VAST_MEDIA_LOAD_TIMEOUT", 6, IronSourceConstants.LOAD_BANNER_CODE);
            VAST_LINEAR_ASSET_MISMATCH = new AdErrorCode("VAST_LINEAR_ASSET_MISMATCH", 7, 403);
            OVERLAY_AD_PLAYING_FAILED = new AdErrorCode("OVERLAY_AD_PLAYING_FAILED", 8, 500);
            OVERLAY_AD_LOADING_FAILED = new AdErrorCode("OVERLAY_AD_LOADING_FAILED", 9, IronSourceError.ERROR_CODE_USING_CACHED_CONFIGURATION);
            VAST_NONLINEAR_ASSET_MISMATCH = new AdErrorCode("VAST_NONLINEAR_ASSET_MISMATCH", 10, Values.SOMA_API_VER);
            COMPANION_AD_LOADING_FAILED = new AdErrorCode("COMPANION_AD_LOADING_FAILED", 11, 603);
            UNKNOWN_ERROR = new AdErrorCode("UNKNOWN_ERROR", 12, FetchConst.STATUS_QUEUED);
            VAST_EMPTY_RESPONSE = new AdErrorCode("VAST_EMPTY_RESPONSE", 13, PointerIconCompat.TYPE_VERTICAL_TEXT);
            FAILED_TO_REQUEST_ADS = new AdErrorCode("FAILED_TO_REQUEST_ADS", 14, 1005);
            VAST_ASSET_NOT_FOUND = new AdErrorCode("VAST_ASSET_NOT_FOUND", 15, PointerIconCompat.TYPE_CROSSHAIR);
            ADS_REQUEST_NETWORK_ERROR = new AdErrorCode("ADS_REQUEST_NETWORK_ERROR", 16, PointerIconCompat.TYPE_NO_DROP);
            INVALID_ARGUMENTS = new AdErrorCode("INVALID_ARGUMENTS", 17, 1101);
            PLAYLIST_NO_CONTENT_TRACKING = new AdErrorCode("PLAYLIST_NO_CONTENT_TRACKING", 18, 1205);
            b = new AdErrorCode[]{INTERNAL_ERROR, VAST_MALFORMED_RESPONSE, UNKNOWN_AD_RESPONSE, VAST_LOAD_TIMEOUT, VAST_TOO_MANY_REDIRECTS, VIDEO_PLAY_ERROR, VAST_MEDIA_LOAD_TIMEOUT, VAST_LINEAR_ASSET_MISMATCH, OVERLAY_AD_PLAYING_FAILED, OVERLAY_AD_LOADING_FAILED, VAST_NONLINEAR_ASSET_MISMATCH, COMPANION_AD_LOADING_FAILED, UNKNOWN_ERROR, VAST_EMPTY_RESPONSE, FAILED_TO_REQUEST_ADS, VAST_ASSET_NOT_FOUND, ADS_REQUEST_NETWORK_ERROR, INVALID_ARGUMENTS, PLAYLIST_NO_CONTENT_TRACKING};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: IMASDK */
    public static final class AdErrorType {
        public static final AdErrorType LOAD = null;
        public static final AdErrorType PLAY = null;
        private static final /* synthetic */ AdErrorType[] a = null;

        static {
            Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;-><clinit>()V");
            safedk_AdError$AdErrorType_clinit_8ff8cc010fdfa05df473aa8f23c8ffcd();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;-><clinit>()V");
        }

        public static AdErrorType[] values() {
            return (AdErrorType[]) a.clone();
        }

        public static AdErrorType valueOf(String str) {
            return (AdErrorType) Enum.valueOf(AdErrorType.class, str);
        }

        private AdErrorType(String str, int i) {
            super(str, i);
        }

        static void safedk_AdError$AdErrorType_clinit_8ff8cc010fdfa05df473aa8f23c8ffcd() {
            LOAD = new AdErrorType("LOAD", 0);
            PLAY = new AdErrorType("PLAY", 1);
            a = new AdErrorType[]{LOAD, PLAY};
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdError(AdErrorType adErrorType, int i, String str) {
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError;-><init>(Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;ILjava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(adErrorType, i, str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError;-><init>(Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;ILjava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdError(AdErrorType p1, int p2, String p3, StartTimeStats p4) {
        super("SafeDK: SDK com.google.ads.interactivemedia.v3 has been disabled");
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError;-><init>(Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;ILjava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads.interactivemedia.v3|Lcom/google/ads/interactivemedia/v3/api/AdError;-><init>(Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;ILjava/lang/String;)V")) {
            this(p1, AdErrorCode.a(p2), p3);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdError(AdErrorType adErrorType, AdErrorCode adErrorCode, String str) {
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError;-><init>(Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(adErrorType, adErrorCode, str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError;-><init>(Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;Ljava/lang/String;)V");
    }

    public AdErrorCode getErrorCode() {
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError;->getErrorCode()Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdErrorCode) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError;->getErrorCode()Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        AdErrorCode adErrorCodeSafedk_AdError_getErrorCode_cb0b370ac8d5903a19554e04ff2cea7c = safedk_AdError_getErrorCode_cb0b370ac8d5903a19554e04ff2cea7c();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError;->getErrorCode()Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        return adErrorCodeSafedk_AdError_getErrorCode_cb0b370ac8d5903a19554e04ff2cea7c;
    }

    public int getErrorCodeNumber() {
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError;->getErrorCodeNumber()I");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError;->getErrorCodeNumber()I");
        int iSafedk_AdError_getErrorCodeNumber_9261101ad39cea6ffb6d9046d11f1c65 = safedk_AdError_getErrorCodeNumber_9261101ad39cea6ffb6d9046d11f1c65();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError;->getErrorCodeNumber()I");
        return iSafedk_AdError_getErrorCodeNumber_9261101ad39cea6ffb6d9046d11f1c65;
    }

    public AdErrorType getErrorType() {
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError;->getErrorType()Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdErrorType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError;->getErrorType()Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        AdErrorType adErrorTypeSafedk_AdError_getErrorType_7ad2e76a5e41d87c43bb26a6a0228060 = safedk_AdError_getErrorType_7ad2e76a5e41d87c43bb26a6a0228060();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError;->getErrorType()Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        return adErrorTypeSafedk_AdError_getErrorType_7ad2e76a5e41d87c43bb26a6a0228060;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError;->getMessage()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError;->getMessage()Ljava/lang/String;");
        String strSafedk_AdError_getMessage_7d63de5c06812ca8ecf201ba5eec2f13 = safedk_AdError_getMessage_7d63de5c06812ca8ecf201ba5eec2f13();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError;->getMessage()Ljava/lang/String;");
        return strSafedk_AdError_getMessage_7d63de5c06812ca8ecf201ba5eec2f13;
    }

    @Override // java.lang.Throwable
    public String toString() {
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError;->toString()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError;->toString()Ljava/lang/String;");
        String strSafedk_AdError_toString_8d661ab2d0f971f4a7a425d2667eb5f0 = safedk_AdError_toString_8d661ab2d0f971f4a7a425d2667eb5f0();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError;->toString()Ljava/lang/String;");
        return strSafedk_AdError_toString_8d661ab2d0f971f4a7a425d2667eb5f0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdError(AdErrorType p1, AdErrorCode p2, String p3, StartTimeStats p4) {
        super("SafeDK: SDK com.google.ads.interactivemedia.v3 has been disabled");
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdError;-><init>(Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads.interactivemedia.v3|Lcom/google/ads/interactivemedia/v3/api/AdError;-><init>(Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;Ljava/lang/String;)V")) {
            return;
        }
        super(p3);
        this.b = p1;
        this.a = p2;
    }

    public AdErrorType safedk_AdError_getErrorType_7ad2e76a5e41d87c43bb26a6a0228060() {
        return this.b;
    }

    public AdErrorCode safedk_AdError_getErrorCode_cb0b370ac8d5903a19554e04ff2cea7c() {
        return this.a;
    }

    public int safedk_AdError_getErrorCodeNumber_9261101ad39cea6ffb6d9046d11f1c65() {
        return this.a.getErrorNumber();
    }

    public String safedk_AdError_getMessage_7d63de5c06812ca8ecf201ba5eec2f13() {
        return super.getMessage();
    }

    public String safedk_AdError_toString_8d661ab2d0f971f4a7a425d2667eb5f0() {
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.a);
        String message = getMessage();
        return new StringBuilder(String.valueOf(strValueOf).length() + 45 + String.valueOf(strValueOf2).length() + String.valueOf(message).length()).append("AdError [errorType: ").append(strValueOf).append(", errorCode: ").append(strValueOf2).append(", message: ").append(message).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }
}
