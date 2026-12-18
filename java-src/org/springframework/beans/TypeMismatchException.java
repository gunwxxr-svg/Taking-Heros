package org.springframework.beans;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.beans.PropertyChangeEvent;
import org.springframework.util.ClassUtils;

/* JADX INFO: loaded from: classes3.dex */
public class TypeMismatchException extends PropertyAccessException {
    public static final String ERROR_CODE = "typeMismatch";
    private static final long serialVersionUID = 1;
    private Class<?> requiredType;
    private transient Object value;

    /* JADX WARN: Illegal instructions before constructor call */
    public TypeMismatchException(PropertyChangeEvent propertyChangeEvent, Class<?> cls) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/Class;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(propertyChangeEvent, (Class) cls, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/Class;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TypeMismatchException(PropertyChangeEvent propertyChangeEvent, Class<?> cls, Throwable cause) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/Class;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(propertyChangeEvent, (Class) cls, cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/Class;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TypeMismatchException(Object value, Class<?> cls) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/lang/Object;Ljava/lang/Class;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(value, cls, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/lang/Object;Ljava/lang/Class;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TypeMismatchException(Object value, Class<?> cls, Throwable cause) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(value, cls, cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Throwable;)V");
    }

    @Override // org.springframework.core.ErrorCoded
    public String getErrorCode() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;->getErrorCode()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/beans/TypeMismatchException;->getErrorCode()Ljava/lang/String;");
        String strSafedk_TypeMismatchException_getErrorCode_a585ccc264f4f16438cccf3e172b35f5 = safedk_TypeMismatchException_getErrorCode_a585ccc264f4f16438cccf3e172b35f5();
        startTimeStats.stopMeasure("Lorg/springframework/beans/TypeMismatchException;->getErrorCode()Ljava/lang/String;");
        return strSafedk_TypeMismatchException_getErrorCode_a585ccc264f4f16438cccf3e172b35f5;
    }

    public Class<?> getRequiredType() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;->getRequiredType()Ljava/lang/Class;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (Class) DexBridge.generateEmptyObject("Ljava/lang/Class;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/beans/TypeMismatchException;->getRequiredType()Ljava/lang/Class;");
        Class<?> clsSafedk_TypeMismatchException_getRequiredType_a61b9c1b0c7a62201b6e8127d3d632ed = safedk_TypeMismatchException_getRequiredType_a61b9c1b0c7a62201b6e8127d3d632ed();
        startTimeStats.stopMeasure("Lorg/springframework/beans/TypeMismatchException;->getRequiredType()Ljava/lang/Class;");
        return clsSafedk_TypeMismatchException_getRequiredType_a61b9c1b0c7a62201b6e8127d3d632ed;
    }

    @Override // org.springframework.beans.PropertyAccessException
    public Object getValue() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;->getValue()Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/beans/TypeMismatchException;->getValue()Ljava/lang/Object;");
        Object objSafedk_TypeMismatchException_getValue_59a3d2ad89aee02e3d2b674d3344d3f7 = safedk_TypeMismatchException_getValue_59a3d2ad89aee02e3d2b674d3344d3f7();
        startTimeStats.stopMeasure("Lorg/springframework/beans/TypeMismatchException;->getValue()Ljava/lang/Object;");
        return objSafedk_TypeMismatchException_getValue_59a3d2ad89aee02e3d2b674d3344d3f7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TypeMismatchException(PropertyChangeEvent p1, Class p2, StartTimeStats p3) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/Class;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/Class;)V")) {
            this(p1, (Class<?>) p2, (Throwable) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TypeMismatchException(PropertyChangeEvent p1, Class p2, Throwable p3, StartTimeStats p4) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/Class;Ljava/lang/Throwable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/Class;Ljava/lang/Throwable;)V")) {
            return;
        }
        super(p1, "Failed to convert property value of type '" + ClassUtils.getDescriptiveType(p1.getNewValue()) + "'" + (p2 != null ? " to required type '" + ClassUtils.getQualifiedName(p2) + "'" : "") + (p1.getPropertyName() != null ? " for property '" + p1.getPropertyName() + "'" : ""), p3);
        this.value = p1.getNewValue();
        this.requiredType = p2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TypeMismatchException(Object p1, Class p2, StartTimeStats p3) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/lang/Object;Ljava/lang/Class;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/lang/Object;Ljava/lang/Class;)V")) {
            this(p1, (Class<?>) p2, (Throwable) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TypeMismatchException(Object p1, Class p2, Throwable p3, StartTimeStats p4) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Throwable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/beans/TypeMismatchException;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Throwable;)V")) {
            return;
        }
        super("Failed to convert value of type '" + ClassUtils.getDescriptiveType(p1) + "'" + (p2 != null ? " to required type '" + ClassUtils.getQualifiedName(p2) + "'" : ""), p3);
        this.value = p1;
        this.requiredType = p2;
    }

    public Object safedk_TypeMismatchException_getValue_59a3d2ad89aee02e3d2b674d3344d3f7() {
        return this.value;
    }

    public Class<?> safedk_TypeMismatchException_getRequiredType_a61b9c1b0c7a62201b6e8127d3d632ed() {
        return this.requiredType;
    }

    public String safedk_TypeMismatchException_getErrorCode_a585ccc264f4f16438cccf3e172b35f5() {
        return ERROR_CODE;
    }
}
