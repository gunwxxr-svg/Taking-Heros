package org.codehaus.jackson;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class JsonGenerationException extends JsonProcessingException {
    static final long serialVersionUID = 123;

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonGenerationException(String msg) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonGenerationException(String msg, Throwable rootCause) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, rootCause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonGenerationException(Throwable rootCause) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(rootCause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonGenerationException(Throwable p1, StartTimeStats p2) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/Throwable;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonGenerationException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/String;)V")) {
            super(p1, (JsonLocation) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonGenerationException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/JsonGenerationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, (JsonLocation) null, p2);
        }
    }
}
