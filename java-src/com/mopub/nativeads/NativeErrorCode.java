package com.mopub.nativeads;

import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class NativeErrorCode {
    private static final /* synthetic */ NativeErrorCode[] $VALUES = null;
    public static final NativeErrorCode CONNECTION_ERROR = null;
    public static final NativeErrorCode EMPTY_AD_RESPONSE = null;
    public static final NativeErrorCode IMAGE_DOWNLOAD_FAILURE = null;
    public static final NativeErrorCode INVALID_REQUEST_URL = null;
    public static final NativeErrorCode INVALID_RESPONSE = null;
    public static final NativeErrorCode NATIVE_ADAPTER_CONFIGURATION_ERROR = null;
    public static final NativeErrorCode NATIVE_ADAPTER_NOT_FOUND = null;
    public static final NativeErrorCode NATIVE_RENDERER_CONFIGURATION_ERROR = null;
    public static final NativeErrorCode NETWORK_INVALID_REQUEST = null;
    public static final NativeErrorCode NETWORK_INVALID_STATE = null;
    public static final NativeErrorCode NETWORK_NO_FILL = null;
    public static final NativeErrorCode NETWORK_TIMEOUT = null;
    public static final NativeErrorCode SERVER_ERROR_RESPONSE_CODE = null;
    public static final NativeErrorCode UNEXPECTED_RESPONSE_CODE = null;
    public static final NativeErrorCode UNSPECIFIED = null;
    private final String message;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeErrorCode;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeErrorCode;-><clinit>()V");
        safedk_NativeErrorCode_clinit_aba052b36a75e0aa308c47bae5cf5f67();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeErrorCode;-><clinit>()V");
    }

    public static NativeErrorCode valueOf(String name) {
        return (NativeErrorCode) Enum.valueOf(NativeErrorCode.class, name);
    }

    public static NativeErrorCode[] values() {
        return (NativeErrorCode[]) $VALUES.clone();
    }

    static void safedk_NativeErrorCode_clinit_aba052b36a75e0aa308c47bae5cf5f67() {
        EMPTY_AD_RESPONSE = new NativeErrorCode("EMPTY_AD_RESPONSE", 0, "Server returned empty response.");
        INVALID_RESPONSE = new NativeErrorCode("INVALID_RESPONSE", 1, "Unable to parse response from server.");
        IMAGE_DOWNLOAD_FAILURE = new NativeErrorCode("IMAGE_DOWNLOAD_FAILURE", 2, "Unable to download images associated with ad.");
        INVALID_REQUEST_URL = new NativeErrorCode("INVALID_REQUEST_URL", 3, "Invalid request url.");
        UNEXPECTED_RESPONSE_CODE = new NativeErrorCode("UNEXPECTED_RESPONSE_CODE", 4, "Received unexpected response code from server.");
        SERVER_ERROR_RESPONSE_CODE = new NativeErrorCode("SERVER_ERROR_RESPONSE_CODE", 5, "Server returned erroneous response code.");
        CONNECTION_ERROR = new NativeErrorCode("CONNECTION_ERROR", 6, "Network is unavailable.");
        UNSPECIFIED = new NativeErrorCode("UNSPECIFIED", 7, "Unspecified error occurred.");
        NETWORK_INVALID_REQUEST = new NativeErrorCode("NETWORK_INVALID_REQUEST", 8, "Third-party network received invalid request.");
        NETWORK_TIMEOUT = new NativeErrorCode("NETWORK_TIMEOUT", 9, "Third-party network failed to respond in a timely manner.");
        NETWORK_NO_FILL = new NativeErrorCode("NETWORK_NO_FILL", 10, "Third-party network failed to provide an ad.");
        NETWORK_INVALID_STATE = new NativeErrorCode("NETWORK_INVALID_STATE", 11, "Third-party network failed due to invalid internal state.");
        NATIVE_RENDERER_CONFIGURATION_ERROR = new NativeErrorCode("NATIVE_RENDERER_CONFIGURATION_ERROR", 12, "A required renderer was not registered for the CustomEventNative.");
        NATIVE_ADAPTER_CONFIGURATION_ERROR = new NativeErrorCode("NATIVE_ADAPTER_CONFIGURATION_ERROR", 13, "CustomEventNative was configured incorrectly.");
        NATIVE_ADAPTER_NOT_FOUND = new NativeErrorCode("NATIVE_ADAPTER_NOT_FOUND", 14, "Unable to find CustomEventNative.");
        $VALUES = new NativeErrorCode[]{EMPTY_AD_RESPONSE, INVALID_RESPONSE, IMAGE_DOWNLOAD_FAILURE, INVALID_REQUEST_URL, UNEXPECTED_RESPONSE_CODE, SERVER_ERROR_RESPONSE_CODE, CONNECTION_ERROR, UNSPECIFIED, NETWORK_INVALID_REQUEST, NETWORK_TIMEOUT, NETWORK_NO_FILL, NETWORK_INVALID_STATE, NATIVE_RENDERER_CONFIGURATION_ERROR, NATIVE_ADAPTER_CONFIGURATION_ERROR, NATIVE_ADAPTER_NOT_FOUND};
    }

    private NativeErrorCode(String str, int i, String message) {
        super(str, i);
        this.message = message;
    }

    @Override // java.lang.Enum
    @NonNull
    public final String toString() {
        return this.message;
    }
}
