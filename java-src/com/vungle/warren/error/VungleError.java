package com.vungle.warren.error;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes2.dex */
public class VungleError extends Error {
    public static final int ASSET_DOWNLOAD_WRITE_ERROR = 8;
    public static final int CONFIG_FAILED = 7;
    public static final int ID_NOT_FOUND = 2;
    public static final int INDEX_HTML_MISSING = 5;
    public static final int INVALID_URL = 10;
    public static final int MALFORMED_AD_RESPONSE = 9;
    public static final int MRAID_FILE_MISSING = 4;
    public static final int NO_AD_AVAILABLE = 0;
    static final int SLEEP = 1;
    static final int UNKNOWN_ERROR = 3;
    public static final int WILL_PLAY_AD_DISABLED = 6;

    @ErrorCode
    private int code;

    /* JADX WARN: Illegal instructions before constructor call */
    public VungleError(@ErrorCode int cause) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/error/VungleError;-><init>(I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cause, startTimeStats);
        startTimeStats.stopMeasure("Lcom/vungle/warren/error/VungleError;-><init>(I)V");
    }

    @ErrorCode
    public int getErrorCode() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/error/VungleError;->getErrorCode()I");
        if (!DexBridge.isSDKEnabled(b.b)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/error/VungleError;->getErrorCode()I");
        int iSafedk_VungleError_getErrorCode_c84d292b9e170de0e70180918bed6b29 = safedk_VungleError_getErrorCode_c84d292b9e170de0e70180918bed6b29();
        startTimeStats.stopMeasure("Lcom/vungle/warren/error/VungleError;->getErrorCode()I");
        return iSafedk_VungleError_getErrorCode_c84d292b9e170de0e70180918bed6b29;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/error/VungleError;->getLocalizedMessage()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/error/VungleError;->getLocalizedMessage()Ljava/lang/String;");
        String strSafedk_VungleError_getLocalizedMessage_5e57cb4b442057d218fee280e1bec723 = safedk_VungleError_getLocalizedMessage_5e57cb4b442057d218fee280e1bec723();
        startTimeStats.stopMeasure("Lcom/vungle/warren/error/VungleError;->getLocalizedMessage()Ljava/lang/String;");
        return strSafedk_VungleError_getLocalizedMessage_5e57cb4b442057d218fee280e1bec723;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VungleError(int p1, StartTimeStats p2) {
        super("SafeDK: SDK com.vungle has been disabled");
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/error/VungleError;-><init>(I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.vungle|Lcom/vungle/warren/error/VungleError;-><init>(I)V")) {
            this.code = p1;
        }
    }

    @ErrorCode
    public int safedk_VungleError_getErrorCode_c84d292b9e170de0e70180918bed6b29() {
        return this.code;
    }

    public String safedk_VungleError_getLocalizedMessage_5e57cb4b442057d218fee280e1bec723() {
        switch (this.code) {
            case 0:
                return "No Advertisement is currently available";
            case 1:
                return "Sleep Code Returned";
            case 2:
                return "No object for the given identifier was found";
            case 3:
                return "Unknown Error encountered.";
            case 4:
                return "mraid.js was not found. 404!";
            case 5:
                return "index.html was not found. 404!";
            case 6:
                return "/config has disabled /will_play_ad";
            case 7:
                return "/config returned an error";
            case 8:
                return "error writing assets to file system";
            case 9:
                return "invalid ad response";
            case 10:
                return "invalid url";
            default:
                throw new IllegalArgumentException("Error Code " + this.code + " is not recognized!");
        }
    }
}
