package org.springframework.core;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class NestedIOException extends IOException {
    private static final long serialVersionUID = 1;

    static {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedIOException;-><clinit>()V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedIOException;-><clinit>()V");
            safedk_NestedIOException_clinit_a8c0daa8b7775db72bc38d4ab8719a01();
            startTimeStats.stopMeasure("Lorg/springframework/core/NestedIOException;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NestedIOException(String msg) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedIOException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedIOException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NestedIOException(String msg, Throwable cause) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedIOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedIOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedIOException;->getMessage()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedIOException;->getMessage()Ljava/lang/String;");
        String strSafedk_NestedIOException_getMessage_8bd8ced3c68b0cfc1a7165c1882db58f = safedk_NestedIOException_getMessage_8bd8ced3c68b0cfc1a7165c1882db58f();
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedIOException;->getMessage()Ljava/lang/String;");
        return strSafedk_NestedIOException_getMessage_8bd8ced3c68b0cfc1a7165c1882db58f;
    }

    static void safedk_NestedIOException_clinit_a8c0daa8b7775db72bc38d4ab8719a01() {
        NestedExceptionUtils.class.getName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NestedIOException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedIOException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/core/NestedIOException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NestedIOException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedIOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/core/NestedIOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
        } else {
            super(p1);
            initCause(p2);
        }
    }

    public String safedk_NestedIOException_getMessage_8bd8ced3c68b0cfc1a7165c1882db58f() {
        return NestedExceptionUtils.buildMessage(super.getMessage(), getCause());
    }
}
