package org.springframework.beans;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.springframework.core.NestedRuntimeException;
import org.springframework.util.ObjectUtils;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BeansException extends NestedRuntimeException {
    private static final long serialVersionUID = 1;

    /* JADX WARN: Illegal instructions before constructor call */
    public BeansException(String msg) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/BeansException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/beans/BeansException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BeansException(String msg, Throwable cause) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/BeansException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/beans/BeansException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    public boolean equals(Object other) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/BeansException;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/beans/BeansException;->equals(Ljava/lang/Object;)Z");
        boolean zSafedk_BeansException_equals_48d76cb9538c9bb939a733e7eb77bad3 = safedk_BeansException_equals_48d76cb9538c9bb939a733e7eb77bad3(other);
        startTimeStats.stopMeasure("Lorg/springframework/beans/BeansException;->equals(Ljava/lang/Object;)Z");
        return zSafedk_BeansException_equals_48d76cb9538c9bb939a733e7eb77bad3;
    }

    public int hashCode() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/BeansException;->hashCode()I");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/beans/BeansException;->hashCode()I");
        int iSafedk_BeansException_hashCode_2efbbae189d2c7d6112ba089efa149a2 = safedk_BeansException_hashCode_2efbbae189d2c7d6112ba089efa149a2();
        startTimeStats.stopMeasure("Lorg/springframework/beans/BeansException;->hashCode()I");
        return iSafedk_BeansException_hashCode_2efbbae189d2c7d6112ba089efa149a2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BeansException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/BeansException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/beans/BeansException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BeansException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/BeansException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/beans/BeansException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }

    public boolean safedk_BeansException_equals_48d76cb9538c9bb939a733e7eb77bad3(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BeansException)) {
            return false;
        }
        BeansException otherBe = (BeansException) p0;
        return getMessage().equals(otherBe.getMessage()) && ObjectUtils.nullSafeEquals(getCause(), otherBe.getCause());
    }

    public int safedk_BeansException_hashCode_2efbbae189d2c7d6112ba089efa149a2() {
        return getMessage().hashCode();
    }
}
