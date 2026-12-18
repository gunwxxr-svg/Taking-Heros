package com.google.firebase.messaging;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class SendException extends Exception {
    public static final int ERROR_INVALID_PARAMETERS = 1;
    public static final int ERROR_SIZE = 2;
    public static final int ERROR_TOO_MANY_MESSAGES = 4;
    public static final int ERROR_TTL_EXCEEDED = 3;
    public static final int ERROR_UNKNOWN = 0;
    private final int errorCode;

    /* JADX WARN: Illegal instructions before constructor call */
    SendException(String str) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Execution> Lcom/google/firebase/messaging/SendException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/firebase/messaging/SendException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    private SendException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.google.firebase.messaging has been disabled");
        Logger.d("FirebaseCloudMessaging|SafeDK: Execution> Lcom/google/firebase/messaging/SendException;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.firebase.messaging|Lcom/google/firebase/messaging/SendException;-><init>(Ljava/lang/String;)V")) {
            return;
        }
        int i = 1;
        super(p1);
        if (p1 != null) {
            switch (p1.toLowerCase(Locale.US)) {
                case "invalid_parameters":
                case "missing_to":
                    break;
                case "messagetoobig":
                    i = 2;
                    break;
                case "service_not_available":
                    i = 3;
                    break;
                case "toomanymessages":
                    i = 4;
                    break;
                default:
                    i = 0;
                    break;
            }
        } else {
            i = 0;
        }
        this.errorCode = i;
    }

    public final int getErrorCode() {
        Logger.d("FirebaseCloudMessaging|SafeDK: Execution> Lcom/google/firebase/messaging/SendException;->getErrorCode()I");
        if (!DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/google/firebase/messaging/SendException;->getErrorCode()I");
        int iSafedk_SendException_getErrorCode_da88569e08a1e9344299fc474f5b5199 = safedk_SendException_getErrorCode_da88569e08a1e9344299fc474f5b5199();
        startTimeStats.stopMeasure("Lcom/google/firebase/messaging/SendException;->getErrorCode()I");
        return iSafedk_SendException_getErrorCode_da88569e08a1e9344299fc474f5b5199;
    }

    public int safedk_SendException_getErrorCode_da88569e08a1e9344299fc474f5b5199() {
        return this.errorCode;
    }
}
