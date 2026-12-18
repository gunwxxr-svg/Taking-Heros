package org.springframework.beans;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.beans.PropertyChangeEvent;
import org.springframework.core.ErrorCoded;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PropertyAccessException extends BeansException implements ErrorCoded {
    private static final long serialVersionUID = 1;
    private transient PropertyChangeEvent propertyChangeEvent;

    /* JADX WARN: Illegal instructions before constructor call */
    public PropertyAccessException(PropertyChangeEvent propertyChangeEvent, String msg, Throwable cause) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/PropertyAccessException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(propertyChangeEvent, msg, cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/beans/PropertyAccessException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PropertyAccessException(String msg, Throwable cause) {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/PropertyAccessException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/springframework/beans/PropertyAccessException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    public PropertyChangeEvent getPropertyChangeEvent() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/PropertyAccessException;->getPropertyChangeEvent()Ljava/beans/PropertyChangeEvent;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (PropertyChangeEvent) DexBridge.generateEmptyObject("Ljava/beans/PropertyChangeEvent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/beans/PropertyAccessException;->getPropertyChangeEvent()Ljava/beans/PropertyChangeEvent;");
        PropertyChangeEvent propertyChangeEventSafedk_PropertyAccessException_getPropertyChangeEvent_7c41bf46337cde7650ec813bc3da1002 = safedk_PropertyAccessException_getPropertyChangeEvent_7c41bf46337cde7650ec813bc3da1002();
        startTimeStats.stopMeasure("Lorg/springframework/beans/PropertyAccessException;->getPropertyChangeEvent()Ljava/beans/PropertyChangeEvent;");
        return propertyChangeEventSafedk_PropertyAccessException_getPropertyChangeEvent_7c41bf46337cde7650ec813bc3da1002;
    }

    public String getPropertyName() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/PropertyAccessException;->getPropertyName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/beans/PropertyAccessException;->getPropertyName()Ljava/lang/String;");
        String strSafedk_PropertyAccessException_getPropertyName_85a7c85ed880258dc6ea0f9c3a2d9d29 = safedk_PropertyAccessException_getPropertyName_85a7c85ed880258dc6ea0f9c3a2d9d29();
        startTimeStats.stopMeasure("Lorg/springframework/beans/PropertyAccessException;->getPropertyName()Ljava/lang/String;");
        return strSafedk_PropertyAccessException_getPropertyName_85a7c85ed880258dc6ea0f9c3a2d9d29;
    }

    public Object getValue() {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/PropertyAccessException;->getValue()Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/beans/PropertyAccessException;->getValue()Ljava/lang/Object;");
        Object objSafedk_PropertyAccessException_getValue_0d75c930b89506770d80e499d571c4d0 = safedk_PropertyAccessException_getValue_0d75c930b89506770d80e499d571c4d0();
        startTimeStats.stopMeasure("Lorg/springframework/beans/PropertyAccessException;->getValue()Ljava/lang/Object;");
        return objSafedk_PropertyAccessException_getValue_0d75c930b89506770d80e499d571c4d0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PropertyAccessException(PropertyChangeEvent p1, String p2, Throwable p3, StartTimeStats p4) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/PropertyAccessException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/beans/PropertyAccessException;-><init>(Ljava/beans/PropertyChangeEvent;Ljava/lang/String;Ljava/lang/Throwable;)V")) {
        } else {
            super(p2, p3);
            this.propertyChangeEvent = p1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PropertyAccessException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/beans/PropertyAccessException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lorg/springframework/beans/PropertyAccessException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }

    public PropertyChangeEvent safedk_PropertyAccessException_getPropertyChangeEvent_7c41bf46337cde7650ec813bc3da1002() {
        return this.propertyChangeEvent;
    }

    public String safedk_PropertyAccessException_getPropertyName_85a7c85ed880258dc6ea0f9c3a2d9d29() {
        if (this.propertyChangeEvent != null) {
            return this.propertyChangeEvent.getPropertyName();
        }
        return null;
    }

    public Object safedk_PropertyAccessException_getValue_0d75c930b89506770d80e499d571c4d0() {
        if (this.propertyChangeEvent != null) {
            return this.propertyChangeEvent.getNewValue();
        }
        return null;
    }
}
