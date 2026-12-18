package org.codehaus.jackson;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class JsonParseException extends JsonProcessingException {
    static final long serialVersionUID = 123;

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonParseException(String msg, JsonLocation loc) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonParseException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, loc, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonParseException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonParseException(String msg, JsonLocation loc, Throwable root) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonParseException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, loc, root, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonParseException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonParseException(String p1, JsonLocation p2, StartTimeStats p3) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonParseException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonParseException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonParseException(String p1, JsonLocation p2, Throwable p3, StartTimeStats p4) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonParseException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonParseException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V")) {
            super(p1, p2, p3);
        }
    }
}
