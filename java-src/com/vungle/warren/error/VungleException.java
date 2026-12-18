package com.vungle.warren.error;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes.dex */
public class VungleException extends Exception {
    public static final int AD_EXPIRED = 4;
    public static final int AD_FAILED_TO_DOWNLOAD = 11;
    public static final int AD_UNABLE_TO_PLAY = 10;
    public static final int APPLICATION_CONTEXT_REQUIRED = 7;
    public static final int CONFIGURATION_ERROR = 3;
    public static final int DIRECT_DOWNLOAD_VALIDATION_ERROR = 5;
    public static final int MISSING_REQUIRED_ARGUMENTS_FOR_INIT = 6;
    public static final int NO_AUTO_CACHED_PLACEMENT = 12;
    public static final int NO_SERVE = 1;
    public static final int OPERATION_ONGOING = 8;
    public static final int PLACEMENT_NOT_FOUND = 13;
    public static final int SERVER_RETRY_ERROR = 14;
    public static final int UNKNOWN_ERROR = 2;
    public static final int VUNGLE_NOT_INTIALIZED = 9;
    public static final int ZERO_PLACEMENTS = 0;

    @ExceptionCode
    private final int exceptionCode;

    public @interface ExceptionCode {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VungleException(@ExceptionCode int cause) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/error/VungleException;-><init>(I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cause, startTimeStats);
        startTimeStats.stopMeasure("Lcom/vungle/warren/error/VungleException;-><init>(I)V");
    }

    @ExceptionCode
    public int getExceptionCode() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/error/VungleException;->getExceptionCode()I");
        if (!DexBridge.isSDKEnabled(b.b)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/error/VungleException;->getExceptionCode()I");
        int iSafedk_VungleException_getExceptionCode_3f4900baf7c017120f55b82e749322e6 = safedk_VungleException_getExceptionCode_3f4900baf7c017120f55b82e749322e6();
        startTimeStats.stopMeasure("Lcom/vungle/warren/error/VungleException;->getExceptionCode()I");
        return iSafedk_VungleException_getExceptionCode_3f4900baf7c017120f55b82e749322e6;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/error/VungleException;->getLocalizedMessage()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/error/VungleException;->getLocalizedMessage()Ljava/lang/String;");
        String strSafedk_VungleException_getLocalizedMessage_d57f8c91f2e9f0b57831a3535c8c3f40 = safedk_VungleException_getLocalizedMessage_d57f8c91f2e9f0b57831a3535c8c3f40();
        startTimeStats.stopMeasure("Lcom/vungle/warren/error/VungleException;->getLocalizedMessage()Ljava/lang/String;");
        return strSafedk_VungleException_getLocalizedMessage_d57f8c91f2e9f0b57831a3535c8c3f40;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VungleException(int p1, StartTimeStats p2) {
        super("SafeDK: SDK com.vungle has been disabled");
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/error/VungleException;-><init>(I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.vungle|Lcom/vungle/warren/error/VungleException;-><init>(I)V")) {
            this.exceptionCode = p1;
        }
    }

    @ExceptionCode
    public int safedk_VungleException_getExceptionCode_3f4900baf7c017120f55b82e749322e6() {
        return this.exceptionCode;
    }

    public String safedk_VungleException_getLocalizedMessage_d57f8c91f2e9f0b57831a3535c8c3f40() {
        switch (this.exceptionCode) {
            case 0:
                return "Invalid placement configurations. Please provide at least one valid placement identifier";
            case 1:
                return "No advertisements are available for your current bid. Please try again later.";
            case 2:
                return "Unknown Error Occurred.";
            case 3:
                return "Configuration Error Occurred. Please check your appID and placementIDs, and try again when network connectivity is available.";
            case 4:
                return "The advertisement in the cache has expired and can no longer be played. Please load another ad";
            case 5:
                return "The App for Advertisement does not exist in the App store for DirectDownload. Please load another ad";
            case 6:
                return "Please ensure all parameter for init marked as NonNull are provided, as they are essential for functioning of our SDK";
            case 7:
                return "Please provide Application context so our SDK can continue to support our API beyond Activity lifecycle";
            case 8:
                return "There is already an ongoing operation for the action you requested. Please wait until the operation finished before starting another.";
            case 9:
                return "Vungle is not initialized/no longer initialized. Please call Vungle.init() to reinitialize";
            case 10:
                return "unable to play advertisement";
            case 11:
                return "Advertisement failed to download";
            case 12:
                return "No auto-cached Placement on config";
            case 13:
                return "Placement is not valid";
            case 14:
                return "Remote Server responded with http Retry-After, SDK will retry this request.";
            default:
                throw new IllegalStateException("Unknown Exception Code");
        }
    }
}
