package com.bee7.sdk.common.communication;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class Bee7HttpClientException extends IOException {
    private int statusCode;

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7HttpClientException(int statusCode, String message) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/communication/Bee7HttpClientException;-><init>(ILjava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(statusCode, message, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/communication/Bee7HttpClientException;-><init>(ILjava/lang/String;)V");
    }

    public int getStatusCode() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/communication/Bee7HttpClientException;->getStatusCode()I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/communication/Bee7HttpClientException;->getStatusCode()I");
        int iSafedk_Bee7HttpClientException_getStatusCode_bc51e178a00488afba47c6b213357f3b = safedk_Bee7HttpClientException_getStatusCode_bc51e178a00488afba47c6b213357f3b();
        startTimeStats.stopMeasure("Lcom/bee7/sdk/common/communication/Bee7HttpClientException;->getStatusCode()I");
        return iSafedk_Bee7HttpClientException_getStatusCode_bc51e178a00488afba47c6b213357f3b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7HttpClientException(int p1, String p2, StartTimeStats p3) {
        super("SafeDK: SDK com.bee7 has been disabled");
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/communication/Bee7HttpClientException;-><init>(ILjava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/common/communication/Bee7HttpClientException;-><init>(ILjava/lang/String;)V")) {
        } else {
            super(p2);
            this.statusCode = p1;
        }
    }

    public int safedk_Bee7HttpClientException_getStatusCode_bc51e178a00488afba47c6b213357f3b() {
        return this.statusCode;
    }
}
