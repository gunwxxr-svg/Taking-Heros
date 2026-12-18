package com.inmobi.commons.core.network;

import com.applovin.sdk.AppLovinErrorCodes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkError {
    public ErrorCode a;
    public String b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class ErrorCode {
        private static final /* synthetic */ ErrorCode[] $VALUES = null;
        public static final ErrorCode BAD_REQUEST = null;
        public static final ErrorCode GDPR_COMPLIANCE_ENFORCED = null;
        public static final ErrorCode GZIP_DECOMPRESSION_FAILED = null;
        public static final ErrorCode HTTP_BAD_GATEWAY = null;
        public static final ErrorCode HTTP_GATEWAY_TIMEOUT = null;
        public static final ErrorCode HTTP_INTERNAL_SERVER_ERROR = null;
        public static final ErrorCode HTTP_MOVED_TEMP = null;
        public static final ErrorCode HTTP_NOT_IMPLEMENTED = null;
        public static final ErrorCode HTTP_NOT_MODIFIED = null;
        public static final ErrorCode HTTP_NO_CONTENT = null;
        public static final ErrorCode HTTP_SEE_OTHER = null;
        public static final ErrorCode HTTP_SERVER_NOT_AVAILABLE = null;
        public static final ErrorCode HTTP_SERVER_NOT_FOUND = null;
        public static final ErrorCode HTTP_VERSION_NOT_SUPPORTED = null;
        public static final ErrorCode INVALID_ENCRYPTED_RESPONSE_RECEIVED = null;
        public static final ErrorCode NETWORK_IO_ERROR = null;
        public static final ErrorCode NETWORK_UNAVAILABLE_ERROR = null;
        public static final ErrorCode OUT_OF_MEMORY_ERROR = null;
        public static final ErrorCode RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT = null;
        public static final ErrorCode UNKNOWN_ERROR = null;
        private int a;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/network/NetworkError$ErrorCode;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/network/NetworkError$ErrorCode;-><clinit>()V");
            safedk_NetworkError$ErrorCode_clinit_c68d83eba008f1b90aaf4fe7718e4ed7();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/network/NetworkError$ErrorCode;-><clinit>()V");
        }

        public static ErrorCode valueOf(String str) {
            return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) $VALUES.clone();
        }

        static void safedk_NetworkError$ErrorCode_clinit_c68d83eba008f1b90aaf4fe7718e4ed7() {
            NETWORK_UNAVAILABLE_ERROR = new ErrorCode("NETWORK_UNAVAILABLE_ERROR", 0, 0);
            UNKNOWN_ERROR = new ErrorCode("UNKNOWN_ERROR", 1, -1);
            NETWORK_IO_ERROR = new ErrorCode("NETWORK_IO_ERROR", 2, -2);
            OUT_OF_MEMORY_ERROR = new ErrorCode("OUT_OF_MEMORY_ERROR", 3, -3);
            INVALID_ENCRYPTED_RESPONSE_RECEIVED = new ErrorCode("INVALID_ENCRYPTED_RESPONSE_RECEIVED", 4, -4);
            RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT = new ErrorCode("RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT", 5, -5);
            GZIP_DECOMPRESSION_FAILED = new ErrorCode("GZIP_DECOMPRESSION_FAILED", 6, -6);
            BAD_REQUEST = new ErrorCode("BAD_REQUEST", 7, -7);
            GDPR_COMPLIANCE_ENFORCED = new ErrorCode("GDPR_COMPLIANCE_ENFORCED", 8, -8);
            HTTP_NO_CONTENT = new ErrorCode("HTTP_NO_CONTENT", 9, AppLovinErrorCodes.NO_FILL);
            HTTP_NOT_MODIFIED = new ErrorCode("HTTP_NOT_MODIFIED", 10, 304);
            HTTP_SEE_OTHER = new ErrorCode("HTTP_SEE_OTHER", 11, 303);
            HTTP_SERVER_NOT_FOUND = new ErrorCode("HTTP_SERVER_NOT_FOUND", 12, 404);
            HTTP_MOVED_TEMP = new ErrorCode("HTTP_MOVED_TEMP", 13, IronSourceConstants.OFFERWALL_AVAILABLE);
            HTTP_INTERNAL_SERVER_ERROR = new ErrorCode("HTTP_INTERNAL_SERVER_ERROR", 14, 500);
            HTTP_NOT_IMPLEMENTED = new ErrorCode("HTTP_NOT_IMPLEMENTED", 15, IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE);
            HTTP_BAD_GATEWAY = new ErrorCode("HTTP_BAD_GATEWAY", 16, IronSourceError.ERROR_CODE_USING_CACHED_CONFIGURATION);
            HTTP_SERVER_NOT_AVAILABLE = new ErrorCode("HTTP_SERVER_NOT_AVAILABLE", 17, Values.SOMA_API_VER);
            HTTP_GATEWAY_TIMEOUT = new ErrorCode("HTTP_GATEWAY_TIMEOUT", 18, 504);
            HTTP_VERSION_NOT_SUPPORTED = new ErrorCode("HTTP_VERSION_NOT_SUPPORTED", 19, IronSourceError.ERROR_CODE_KEY_NOT_SET);
            $VALUES = new ErrorCode[]{NETWORK_UNAVAILABLE_ERROR, UNKNOWN_ERROR, NETWORK_IO_ERROR, OUT_OF_MEMORY_ERROR, INVALID_ENCRYPTED_RESPONSE_RECEIVED, RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT, GZIP_DECOMPRESSION_FAILED, BAD_REQUEST, GDPR_COMPLIANCE_ENFORCED, HTTP_NO_CONTENT, HTTP_NOT_MODIFIED, HTTP_SEE_OTHER, HTTP_SERVER_NOT_FOUND, HTTP_MOVED_TEMP, HTTP_INTERNAL_SERVER_ERROR, HTTP_NOT_IMPLEMENTED, HTTP_BAD_GATEWAY, HTTP_SERVER_NOT_AVAILABLE, HTTP_GATEWAY_TIMEOUT, HTTP_VERSION_NOT_SUPPORTED};
        }

        private ErrorCode(String str, int i, int i2) {
            super(str, i);
            this.a = i2;
        }

        public final int getValue() {
            return this.a;
        }

        public static ErrorCode fromValue(int i) {
            if (400 <= i && 500 > i) {
                return BAD_REQUEST;
            }
            for (ErrorCode errorCode : values()) {
                if (errorCode.a == i) {
                    return errorCode;
                }
            }
            return null;
        }
    }

    public NetworkError(ErrorCode errorCode, String str) {
        this.a = errorCode;
        this.b = str;
    }
}
