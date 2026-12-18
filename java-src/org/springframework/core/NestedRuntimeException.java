package org.springframework.core;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NestedRuntimeException extends RuntimeException {
    private static final long serialVersionUID = 5439915454935047936L;

    static {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedRuntimeException;-><clinit>()V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedRuntimeException;-><clinit>()V");
            safedk_NestedRuntimeException_clinit_cdb84e431c7133898695bf5f21abcc72();
            startTimeStats.stopMeasure("Lorg/springframework/core/NestedRuntimeException;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NestedRuntimeException(String msg) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedRuntimeException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedRuntimeException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NestedRuntimeException(String msg, Throwable cause) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedRuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedRuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    public boolean contains(Class<?> cls) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedRuntimeException;->contains(Ljava/lang/Class;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedRuntimeException;->contains(Ljava/lang/Class;)Z");
        boolean zSafedk_NestedRuntimeException_contains_a29dc1caa9fdb2b4f3b0ce300b49d004 = safedk_NestedRuntimeException_contains_a29dc1caa9fdb2b4f3b0ce300b49d004(cls);
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedRuntimeException;->contains(Ljava/lang/Class;)Z");
        return zSafedk_NestedRuntimeException_contains_a29dc1caa9fdb2b4f3b0ce300b49d004;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedRuntimeException;->getMessage()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedRuntimeException;->getMessage()Ljava/lang/String;");
        String strSafedk_NestedRuntimeException_getMessage_91ca1f77c93c44d6b7d198c540b53d32 = safedk_NestedRuntimeException_getMessage_91ca1f77c93c44d6b7d198c540b53d32();
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedRuntimeException;->getMessage()Ljava/lang/String;");
        return strSafedk_NestedRuntimeException_getMessage_91ca1f77c93c44d6b7d198c540b53d32;
    }

    public Throwable getMostSpecificCause() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedRuntimeException;->getMostSpecificCause()Ljava/lang/Throwable;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (Throwable) DexBridge.generateEmptyObject("Ljava/lang/Throwable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedRuntimeException;->getMostSpecificCause()Ljava/lang/Throwable;");
        Throwable thSafedk_NestedRuntimeException_getMostSpecificCause_f3ae7f967b87b81d634d31979f10f964 = safedk_NestedRuntimeException_getMostSpecificCause_f3ae7f967b87b81d634d31979f10f964();
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedRuntimeException;->getMostSpecificCause()Ljava/lang/Throwable;");
        return thSafedk_NestedRuntimeException_getMostSpecificCause_f3ae7f967b87b81d634d31979f10f964;
    }

    public Throwable getRootCause() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedRuntimeException;->getRootCause()Ljava/lang/Throwable;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (Throwable) DexBridge.generateEmptyObject("Ljava/lang/Throwable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedRuntimeException;->getRootCause()Ljava/lang/Throwable;");
        Throwable thSafedk_NestedRuntimeException_getRootCause_cbce9e6782e91b3432772abdda197acb = safedk_NestedRuntimeException_getRootCause_cbce9e6782e91b3432772abdda197acb();
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedRuntimeException;->getRootCause()Ljava/lang/Throwable;");
        return thSafedk_NestedRuntimeException_getRootCause_cbce9e6782e91b3432772abdda197acb;
    }

    static void safedk_NestedRuntimeException_clinit_cdb84e431c7133898695bf5f21abcc72() {
        NestedExceptionUtils.class.getName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NestedRuntimeException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedRuntimeException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/core/NestedRuntimeException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NestedRuntimeException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedRuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/core/NestedRuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }

    public String safedk_NestedRuntimeException_getMessage_91ca1f77c93c44d6b7d198c540b53d32() {
        return NestedExceptionUtils.buildMessage(super.getMessage(), getCause());
    }

    public Throwable safedk_NestedRuntimeException_getRootCause_cbce9e6782e91b3432772abdda197acb() {
        Throwable rootCause = null;
        for (Throwable cause = getCause(); cause != null && cause != rootCause; cause = cause.getCause()) {
            rootCause = cause;
        }
        return rootCause;
    }

    public Throwable safedk_NestedRuntimeException_getMostSpecificCause_f3ae7f967b87b81d634d31979f10f964() {
        Throwable rootCause = getRootCause();
        return rootCause != null ? rootCause : this;
    }

    public boolean safedk_NestedRuntimeException_contains_a29dc1caa9fdb2b4f3b0ce300b49d004(Class<?> exType) {
        if (exType == null) {
            return false;
        }
        if (exType.isInstance(this)) {
            return true;
        }
        Throwable cause = getCause();
        if (cause == this) {
            return false;
        }
        if (cause instanceof NestedRuntimeException) {
            return ((NestedRuntimeException) cause).contains(exType);
        }
        while (cause != null) {
            if (exType.isInstance(cause)) {
                return true;
            }
            if (cause.getCause() == cause) {
                return false;
            }
            cause = cause.getCause();
        }
        return false;
    }
}
