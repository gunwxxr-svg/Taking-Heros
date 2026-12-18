package com.android.vending.billing;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class IabException extends Exception {
    IabResult mResult;

    /* JADX WARN: Illegal instructions before constructor call */
    public IabException(int response, String message) {
        Logger.d("GoogleInAppBilling|SafeDK: Execution> Lcom/android/vending/billing/IabException;-><init>(ILjava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(response, message, startTimeStats);
        startTimeStats.stopMeasure("Lcom/android/vending/billing/IabException;-><init>(ILjava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IabException(int response, String message, Exception cause) {
        Logger.d("GoogleInAppBilling|SafeDK: Execution> Lcom/android/vending/billing/IabException;-><init>(ILjava/lang/String;Ljava/lang/Exception;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(response, message, cause, startTimeStats);
        startTimeStats.stopMeasure("Lcom/android/vending/billing/IabException;-><init>(ILjava/lang/String;Ljava/lang/Exception;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IabException(IabResult r) {
        Logger.d("GoogleInAppBilling|SafeDK: Execution> Lcom/android/vending/billing/IabException;-><init>(Lcom/android/vending/billing/IabResult;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(r, startTimeStats);
        startTimeStats.stopMeasure("Lcom/android/vending/billing/IabException;-><init>(Lcom/android/vending/billing/IabResult;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IabException(IabResult r, Exception cause) {
        Logger.d("GoogleInAppBilling|SafeDK: Execution> Lcom/android/vending/billing/IabException;-><init>(Lcom/android/vending/billing/IabResult;Ljava/lang/Exception;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(r, cause, startTimeStats);
        startTimeStats.stopMeasure("Lcom/android/vending/billing/IabException;-><init>(Lcom/android/vending/billing/IabResult;Ljava/lang/Exception;)V");
    }

    public IabResult getResult() {
        Logger.d("GoogleInAppBilling|SafeDK: Execution> Lcom/android/vending/billing/IabException;->getResult()Lcom/android/vending/billing/IabResult;");
        if (!DexBridge.isSDKEnabled("com.android.vending.billing")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.android.vending.billing", "Lcom/android/vending/billing/IabException;->getResult()Lcom/android/vending/billing/IabResult;");
        IabResult iabResultSafedk_IabException_getResult_6b29433c5f29b8e2c32a73a1c53d38bf = safedk_IabException_getResult_6b29433c5f29b8e2c32a73a1c53d38bf();
        startTimeStats.stopMeasure("Lcom/android/vending/billing/IabException;->getResult()Lcom/android/vending/billing/IabResult;");
        return iabResultSafedk_IabException_getResult_6b29433c5f29b8e2c32a73a1c53d38bf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IabException(IabResult p1, StartTimeStats p2) {
        super("SafeDK: SDK com.android.vending.billing has been disabled");
        Logger.d("GoogleInAppBilling|SafeDK: Execution> Lcom/android/vending/billing/IabException;-><init>(Lcom/android/vending/billing/IabResult;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.android.vending.billing|Lcom/android/vending/billing/IabException;-><init>(Lcom/android/vending/billing/IabResult;)V")) {
            this(p1, (Exception) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IabException(int p1, String p2, StartTimeStats p3) {
        super("SafeDK: SDK com.android.vending.billing has been disabled");
        Logger.d("GoogleInAppBilling|SafeDK: Execution> Lcom/android/vending/billing/IabException;-><init>(ILjava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.android.vending.billing|Lcom/android/vending/billing/IabException;-><init>(ILjava/lang/String;)V")) {
            this(new IabResult(p1, p2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IabException(IabResult p1, Exception p2, StartTimeStats p3) {
        super("SafeDK: SDK com.android.vending.billing has been disabled");
        Logger.d("GoogleInAppBilling|SafeDK: Execution> Lcom/android/vending/billing/IabException;-><init>(Lcom/android/vending/billing/IabResult;Ljava/lang/Exception;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.android.vending.billing|Lcom/android/vending/billing/IabException;-><init>(Lcom/android/vending/billing/IabResult;Ljava/lang/Exception;)V")) {
        } else {
            super(p1.getMessage(), p2);
            this.mResult = p1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IabException(int p1, String p2, Exception p3, StartTimeStats p4) {
        super("SafeDK: SDK com.android.vending.billing has been disabled");
        Logger.d("GoogleInAppBilling|SafeDK: Execution> Lcom/android/vending/billing/IabException;-><init>(ILjava/lang/String;Ljava/lang/Exception;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.android.vending.billing|Lcom/android/vending/billing/IabException;-><init>(ILjava/lang/String;Ljava/lang/Exception;)V")) {
            this(new IabResult(p1, p2), p3);
        }
    }

    public IabResult safedk_IabException_getResult_6b29433c5f29b8e2c32a73a1c53d38bf() {
        return this.mResult;
    }
}
