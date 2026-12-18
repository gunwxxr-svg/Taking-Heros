package com.mopub.mraid;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class MraidCommandException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    MraidCommandException() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidCommandException;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidCommandException;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    MraidCommandException(String detailMessage) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    MraidCommandException(String detailMessage, Throwable throwable) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(detailMessage, throwable, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    MraidCommandException(Throwable throwable) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(throwable, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MraidCommandException(StartTimeStats p1) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidCommandException;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mraid/MraidCommandException;-><init>()V")) {
            return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MraidCommandException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MraidCommandException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MraidCommandException(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.mopub has been disabled");
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mraid/MraidCommandException;-><init>(Ljava/lang/Throwable;)V")) {
            super(p1);
        }
    }
}
