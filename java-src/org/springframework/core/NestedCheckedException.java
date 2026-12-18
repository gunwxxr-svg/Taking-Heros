package org.springframework.core;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NestedCheckedException extends Exception {
    private static final long serialVersionUID = 7100714597678207546L;

    static {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedCheckedException;-><clinit>()V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedCheckedException;-><clinit>()V");
            safedk_NestedCheckedException_clinit_6877d726d49f46b96a5f799340f67ed4();
            startTimeStats.stopMeasure("Lorg/springframework/core/NestedCheckedException;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NestedCheckedException(String msg) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedCheckedException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedCheckedException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NestedCheckedException(String msg, Throwable cause) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedCheckedException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedCheckedException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    public boolean contains(Class<?> cls) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedCheckedException;->contains(Ljava/lang/Class;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedCheckedException;->contains(Ljava/lang/Class;)Z");
        boolean zSafedk_NestedCheckedException_contains_9ec4cd88cc3e53de0be53d25cd242ebd = safedk_NestedCheckedException_contains_9ec4cd88cc3e53de0be53d25cd242ebd(cls);
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedCheckedException;->contains(Ljava/lang/Class;)Z");
        return zSafedk_NestedCheckedException_contains_9ec4cd88cc3e53de0be53d25cd242ebd;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedCheckedException;->getMessage()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedCheckedException;->getMessage()Ljava/lang/String;");
        String strSafedk_NestedCheckedException_getMessage_0a4639a3f919e0e6526bea3b80369ee7 = safedk_NestedCheckedException_getMessage_0a4639a3f919e0e6526bea3b80369ee7();
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedCheckedException;->getMessage()Ljava/lang/String;");
        return strSafedk_NestedCheckedException_getMessage_0a4639a3f919e0e6526bea3b80369ee7;
    }

    public Throwable getMostSpecificCause() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedCheckedException;->getMostSpecificCause()Ljava/lang/Throwable;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (Throwable) DexBridge.generateEmptyObject("Ljava/lang/Throwable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedCheckedException;->getMostSpecificCause()Ljava/lang/Throwable;");
        Throwable thSafedk_NestedCheckedException_getMostSpecificCause_bfb9bca4ed852cd4fbc05c9dd888e68a = safedk_NestedCheckedException_getMostSpecificCause_bfb9bca4ed852cd4fbc05c9dd888e68a();
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedCheckedException;->getMostSpecificCause()Ljava/lang/Throwable;");
        return thSafedk_NestedCheckedException_getMostSpecificCause_bfb9bca4ed852cd4fbc05c9dd888e68a;
    }

    public Throwable getRootCause() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedCheckedException;->getRootCause()Ljava/lang/Throwable;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (Throwable) DexBridge.generateEmptyObject("Ljava/lang/Throwable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/core/NestedCheckedException;->getRootCause()Ljava/lang/Throwable;");
        Throwable thSafedk_NestedCheckedException_getRootCause_e2321be43e1d5d48284eee6d5001b746 = safedk_NestedCheckedException_getRootCause_e2321be43e1d5d48284eee6d5001b746();
        startTimeStats.stopMeasure("Lorg/springframework/core/NestedCheckedException;->getRootCause()Ljava/lang/Throwable;");
        return thSafedk_NestedCheckedException_getRootCause_e2321be43e1d5d48284eee6d5001b746;
    }

    static void safedk_NestedCheckedException_clinit_6877d726d49f46b96a5f799340f67ed4() {
        NestedExceptionUtils.class.getName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NestedCheckedException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedCheckedException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/core/NestedCheckedException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NestedCheckedException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/core/NestedCheckedException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/core/NestedCheckedException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }

    public String safedk_NestedCheckedException_getMessage_0a4639a3f919e0e6526bea3b80369ee7() {
        return NestedExceptionUtils.buildMessage(super.getMessage(), getCause());
    }

    public Throwable safedk_NestedCheckedException_getRootCause_e2321be43e1d5d48284eee6d5001b746() {
        Throwable rootCause = null;
        for (Throwable cause = getCause(); cause != null && cause != rootCause; cause = cause.getCause()) {
            rootCause = cause;
        }
        return rootCause;
    }

    public Throwable safedk_NestedCheckedException_getMostSpecificCause_bfb9bca4ed852cd4fbc05c9dd888e68a() {
        Throwable rootCause = getRootCause();
        return rootCause != null ? rootCause : this;
    }

    public boolean safedk_NestedCheckedException_contains_9ec4cd88cc3e53de0be53d25cd242ebd(Class<?> exType) {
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
        if (cause instanceof NestedCheckedException) {
            return ((NestedCheckedException) cause).contains(exType);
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
