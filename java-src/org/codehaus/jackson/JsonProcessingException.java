package org.codehaus.jackson;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class JsonProcessingException extends IOException {
    static final long serialVersionUID = 123;
    protected JsonLocation mLocation;

    /* JADX WARN: Illegal instructions before constructor call */
    protected JsonProcessingException(String msg) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected JsonProcessingException(String msg, Throwable rootCause) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, rootCause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected JsonProcessingException(String msg, JsonLocation loc) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, loc, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected JsonProcessingException(String msg, JsonLocation loc, Throwable rootCause) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, loc, rootCause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected JsonProcessingException(Throwable rootCause) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(rootCause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/Throwable;)V");
    }

    public JsonLocation getLocation() {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;->getLocation()Lorg/codehaus/jackson/JsonLocation;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonProcessingException;->getLocation()Lorg/codehaus/jackson/JsonLocation;");
        JsonLocation jsonLocationSafedk_JsonProcessingException_getLocation_cafaadf60e539cfed4ba010c93e79b45 = safedk_JsonProcessingException_getLocation_cafaadf60e539cfed4ba010c93e79b45();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonProcessingException;->getLocation()Lorg/codehaus/jackson/JsonLocation;");
        return jsonLocationSafedk_JsonProcessingException_getLocation_cafaadf60e539cfed4ba010c93e79b45;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;->getMessage()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonProcessingException;->getMessage()Ljava/lang/String;");
        String strSafedk_JsonProcessingException_getMessage_51ce6a4f9200c389ba80f97f24410f28 = safedk_JsonProcessingException_getMessage_51ce6a4f9200c389ba80f97f24410f28();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonProcessingException;->getMessage()Ljava/lang/String;");
        return strSafedk_JsonProcessingException_getMessage_51ce6a4f9200c389ba80f97f24410f28;
    }

    @Override // java.lang.Throwable
    public String toString() {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;->toString()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonProcessingException;->toString()Ljava/lang/String;");
        String strSafedk_JsonProcessingException_toString_8dbc5dacc7894bbb2b251f9385407853 = safedk_JsonProcessingException_toString_8dbc5dacc7894bbb2b251f9385407853();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonProcessingException;->toString()Ljava/lang/String;");
        return strSafedk_JsonProcessingException_toString_8dbc5dacc7894bbb2b251f9385407853;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonProcessingException(String p1, JsonLocation p2, Throwable p3, StartTimeStats p4) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V")) {
            return;
        }
        super(p1);
        if (p3 != null) {
            initCause(p3);
        }
        this.mLocation = p2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonProcessingException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonProcessingException(String p1, JsonLocation p2, StartTimeStats p3) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V")) {
            this(p1, p2, (Throwable) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonProcessingException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            this(p1, (JsonLocation) null, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonProcessingException(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonProcessingException;-><init>(Ljava/lang/Throwable;)V")) {
            this((String) null, (JsonLocation) null, p1);
        }
    }

    public JsonLocation safedk_JsonProcessingException_getLocation_cafaadf60e539cfed4ba010c93e79b45() {
        return this.mLocation;
    }

    public String safedk_JsonProcessingException_getMessage_51ce6a4f9200c389ba80f97f24410f28() {
        String msg = super.getMessage();
        if (msg == null) {
            msg = "N/A";
        }
        JsonLocation loc = getLocation();
        if (loc != null) {
            return msg + "\n at " + loc.toString();
        }
        return msg;
    }

    public String safedk_JsonProcessingException_toString_8dbc5dacc7894bbb2b251f9385407853() {
        return getClass().getName() + ": " + getMessage();
    }
}
