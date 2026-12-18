package com.smaato.soma;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class ErrorCode {
    private static final /* synthetic */ ErrorCode[] $VALUES = null;
    public static final ErrorCode ADAPTER_CONFIGURATION_ERROR = null;
    public static final ErrorCode ADAPTER_NOT_FOUND = null;
    public static final ErrorCode GENERAL_ERROR = null;
    public static final ErrorCode NETWORK_INVALID_STATE = null;
    public static final ErrorCode NETWORK_NO_FILL = null;
    public static final ErrorCode NETWORK_TIMEOUT = null;
    public static final ErrorCode NO_AD_AVAILABLE = null;
    public static final ErrorCode NO_CONNECTION_ERROR = null;
    public static final ErrorCode NO_ERROR = null;
    public static final ErrorCode PARSING_ERROR = null;
    public static final ErrorCode UNKNOWN_PUBLISHER_OR_ADSPACE_ID = null;
    public static final ErrorCode UNSPECIFIED = null;
    private String responseString;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/ErrorCode;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/ErrorCode;-><clinit>()V");
        safedk_ErrorCode_clinit_05d52d3fde708f8627ccffca4b7c629d();
        startTimeStats.stopMeasure("Lcom/smaato/soma/ErrorCode;-><clinit>()V");
    }

    public static ErrorCode valueOf(String name) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, name);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) $VALUES.clone();
    }

    static void safedk_ErrorCode_clinit_05d52d3fde708f8627ccffca4b7c629d() {
        NO_ERROR = new ErrorCode("NO_ERROR", 0, "0");
        UNKNOWN_PUBLISHER_OR_ADSPACE_ID = new ErrorCode("UNKNOWN_PUBLISHER_OR_ADSPACE_ID", 1, "106");
        NO_CONNECTION_ERROR = new ErrorCode("NO_CONNECTION_ERROR", 2, "NO_CONNECTION_ERROR");
        NO_AD_AVAILABLE = new ErrorCode("NO_AD_AVAILABLE", 3, "42");
        GENERAL_ERROR = new ErrorCode("GENERAL_ERROR", 4, "107");
        PARSING_ERROR = new ErrorCode("PARSING_ERROR", 5, "PARSING_ERROR");
        ADAPTER_NOT_FOUND = new ErrorCode("ADAPTER_NOT_FOUND", 6);
        ADAPTER_CONFIGURATION_ERROR = new ErrorCode("ADAPTER_CONFIGURATION_ERROR", 7);
        UNSPECIFIED = new ErrorCode("UNSPECIFIED", 8);
        NETWORK_TIMEOUT = new ErrorCode("NETWORK_TIMEOUT", 9);
        NETWORK_NO_FILL = new ErrorCode("NETWORK_NO_FILL", 10);
        NETWORK_INVALID_STATE = new ErrorCode("NETWORK_INVALID_STATE", 11);
        $VALUES = new ErrorCode[]{NO_ERROR, UNKNOWN_PUBLISHER_OR_ADSPACE_ID, NO_CONNECTION_ERROR, NO_AD_AVAILABLE, GENERAL_ERROR, PARSING_ERROR, ADAPTER_NOT_FOUND, ADAPTER_CONFIGURATION_ERROR, UNSPECIFIED, NETWORK_TIMEOUT, NETWORK_NO_FILL, NETWORK_INVALID_STATE};
    }

    private ErrorCode(String str, int i) {
        super(str, i);
        this.responseString = null;
    }

    private ErrorCode(String str, int i, String responseString) {
        super(str, i);
        this.responseString = responseString;
    }

    public String getResponseString() {
        return this.responseString;
    }

    public static ErrorCode getValueForString(String string) {
        for (int i = 0; i < values().length; i++) {
            ErrorCode value = values()[i];
            if (value.responseString.equalsIgnoreCase(string)) {
                return value;
            }
        }
        return null;
    }
}
