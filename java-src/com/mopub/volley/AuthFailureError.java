package com.mopub.volley;

import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class AuthFailureError extends VolleyError {
    private Intent mResolutionIntent;

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthFailureError() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/AuthFailureError;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthFailureError(Intent intent) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>(Landroid/content/Intent;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(intent, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/AuthFailureError;-><init>(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthFailureError(NetworkResponse response) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(response, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/AuthFailureError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthFailureError(String message) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/AuthFailureError;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthFailureError(String message, Exception reason) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, reason, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/AuthFailureError;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V");
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;->getMessage()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/AuthFailureError;->getMessage()Ljava/lang/String;");
        String strSafedk_AuthFailureError_getMessage_55f0c0bbe09ff9a090baad52ce732811 = safedk_AuthFailureError_getMessage_55f0c0bbe09ff9a090baad52ce732811();
        startTimeStats.stopMeasure("Lcom/mopub/volley/AuthFailureError;->getMessage()Ljava/lang/String;");
        return strSafedk_AuthFailureError_getMessage_55f0c0bbe09ff9a090baad52ce732811;
    }

    public Intent getResolutionIntent() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;->getResolutionIntent()Landroid/content/Intent;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/AuthFailureError;->getResolutionIntent()Landroid/content/Intent;");
        Intent intentSafedk_AuthFailureError_getResolutionIntent_37da026c5f8208f2f7ec036130db0826 = safedk_AuthFailureError_getResolutionIntent_37da026c5f8208f2f7ec036130db0826();
        startTimeStats.stopMeasure("Lcom/mopub/volley/AuthFailureError;->getResolutionIntent()Landroid/content/Intent;");
        return intentSafedk_AuthFailureError_getResolutionIntent_37da026c5f8208f2f7ec036130db0826;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AuthFailureError(StartTimeStats p1) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/AuthFailureError;-><init>()V")) {
            return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AuthFailureError(Intent p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>(Landroid/content/Intent;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/AuthFailureError;-><init>(Landroid/content/Intent;)V")) {
            this.mResolutionIntent = p1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AuthFailureError(NetworkResponse p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>(Lcom/mopub/volley/NetworkResponse;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/AuthFailureError;-><init>(Lcom/mopub/volley/NetworkResponse;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AuthFailureError(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/AuthFailureError;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AuthFailureError(String p1, Exception p2, StartTimeStats p3) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/AuthFailureError;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/AuthFailureError;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V")) {
            super(p1, p2);
        }
    }

    public Intent safedk_AuthFailureError_getResolutionIntent_37da026c5f8208f2f7ec036130db0826() {
        return this.mResolutionIntent;
    }

    public String safedk_AuthFailureError_getMessage_55f0c0bbe09ff9a090baad52ce732811() {
        return this.mResolutionIntent != null ? "User needs to (re)enter credentials." : super.getMessage();
    }
}
