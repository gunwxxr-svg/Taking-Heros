package org.codehaus.jackson.map.exc;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.codehaus.jackson.JsonLocation;
import org.codehaus.jackson.JsonParser;
import org.codehaus.jackson.map.JsonMappingException;

/* JADX INFO: loaded from: classes2.dex */
public class UnrecognizedPropertyException extends JsonMappingException {
    private static final long serialVersionUID = 1;
    protected final Class<?> _referringClass;
    protected final String _unrecognizedPropertyName;

    /* JADX WARN: Illegal instructions before constructor call */
    public UnrecognizedPropertyException(String msg, JsonLocation loc, Class<?> cls, String propName) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Class;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, loc, cls, propName, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Class;Ljava/lang/String;)V");
    }

    public static UnrecognizedPropertyException from(JsonParser jp, Object fromObjectOrClass, String propertyName) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;->from(Lorg/codehaus/jackson/JsonParser;Ljava/lang/Object;Ljava/lang/String;)Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (UnrecognizedPropertyException) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;->from(Lorg/codehaus/jackson/JsonParser;Ljava/lang/Object;Ljava/lang/String;)Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;");
        UnrecognizedPropertyException unrecognizedPropertyExceptionSafedk_UnrecognizedPropertyException_from_bde4830227deff035484749420315454 = safedk_UnrecognizedPropertyException_from_bde4830227deff035484749420315454(jp, fromObjectOrClass, propertyName);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;->from(Lorg/codehaus/jackson/JsonParser;Ljava/lang/Object;Ljava/lang/String;)Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;");
        return unrecognizedPropertyExceptionSafedk_UnrecognizedPropertyException_from_bde4830227deff035484749420315454;
    }

    public Class<?> getReferringClass() {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;->getReferringClass()Ljava/lang/Class;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (Class) DexBridge.generateEmptyObject("Ljava/lang/Class;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;->getReferringClass()Ljava/lang/Class;");
        Class<?> clsSafedk_UnrecognizedPropertyException_getReferringClass_c4cdee8a709acdf75351c23c639f44e0 = safedk_UnrecognizedPropertyException_getReferringClass_c4cdee8a709acdf75351c23c639f44e0();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;->getReferringClass()Ljava/lang/Class;");
        return clsSafedk_UnrecognizedPropertyException_getReferringClass_c4cdee8a709acdf75351c23c639f44e0;
    }

    public String getUnrecognizedPropertyName() {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;->getUnrecognizedPropertyName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;->getUnrecognizedPropertyName()Ljava/lang/String;");
        String strSafedk_UnrecognizedPropertyException_getUnrecognizedPropertyName_0622173ed4036be7cdbb1be5fd896271 = safedk_UnrecognizedPropertyException_getUnrecognizedPropertyName_0622173ed4036be7cdbb1be5fd896271();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;->getUnrecognizedPropertyName()Ljava/lang/String;");
        return strSafedk_UnrecognizedPropertyException_getUnrecognizedPropertyName_0622173ed4036be7cdbb1be5fd896271;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnrecognizedPropertyException(String p1, JsonLocation p2, Class p3, String p4, StartTimeStats p5) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Class;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/map/exc/UnrecognizedPropertyException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Class;Ljava/lang/String;)V")) {
            return;
        }
        super(p1, p2);
        this._referringClass = p3;
        this._unrecognizedPropertyName = p4;
    }

    public static UnrecognizedPropertyException safedk_UnrecognizedPropertyException_from_bde4830227deff035484749420315454(JsonParser p0, Object p1, String p2) {
        Class<?> ref;
        if (p1 == null) {
            throw new IllegalArgumentException();
        }
        if (p1 instanceof Class) {
            ref = (Class) p1;
        } else {
            ref = p1.getClass();
        }
        String msg = "Unrecognized field \"" + p2 + "\" (Class " + ref.getName() + "), not marked as ignorable";
        UnrecognizedPropertyException e = new UnrecognizedPropertyException(msg, p0.getCurrentLocation(), ref, p2);
        e.prependPath(p1, p2);
        return e;
    }

    public Class<?> safedk_UnrecognizedPropertyException_getReferringClass_c4cdee8a709acdf75351c23c639f44e0() {
        return this._referringClass;
    }

    public String safedk_UnrecognizedPropertyException_getUnrecognizedPropertyName_0622173ed4036be7cdbb1be5fd896271() {
        return this._unrecognizedPropertyName;
    }
}
