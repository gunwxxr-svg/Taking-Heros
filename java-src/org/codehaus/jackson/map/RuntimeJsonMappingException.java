package org.codehaus.jackson.map;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class RuntimeJsonMappingException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public RuntimeJsonMappingException(String message) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RuntimeJsonMappingException(String message, JsonMappingException cause) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/map/JsonMappingException;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/map/JsonMappingException;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RuntimeJsonMappingException(JsonMappingException cause) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Lorg/codehaus/jackson/map/JsonMappingException;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Lorg/codehaus/jackson/map/JsonMappingException;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RuntimeJsonMappingException(JsonMappingException p1, StartTimeStats p2) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Lorg/codehaus/jackson/map/JsonMappingException;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Lorg/codehaus/jackson/map/JsonMappingException;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RuntimeJsonMappingException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RuntimeJsonMappingException(String p1, JsonMappingException p2, StartTimeStats p3) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/map/JsonMappingException;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/map/RuntimeJsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/map/JsonMappingException;)V")) {
            super(p1, p2);
        }
    }
}
