package org.codehaus.jackson;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class JsonToken {
    private static final /* synthetic */ JsonToken[] $VALUES = null;
    public static final JsonToken END_ARRAY = null;
    public static final JsonToken END_OBJECT = null;
    public static final JsonToken FIELD_NAME = null;
    public static final JsonToken NOT_AVAILABLE = null;
    public static final JsonToken START_ARRAY = null;
    public static final JsonToken START_OBJECT = null;
    public static final JsonToken VALUE_EMBEDDED_OBJECT = null;
    public static final JsonToken VALUE_FALSE = null;
    public static final JsonToken VALUE_NULL = null;
    public static final JsonToken VALUE_NUMBER_FLOAT = null;
    public static final JsonToken VALUE_NUMBER_INT = null;
    public static final JsonToken VALUE_STRING = null;
    public static final JsonToken VALUE_TRUE = null;
    final String _serialized;
    final byte[] _serializedBytes;
    final char[] _serializedChars;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonToken;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonToken;-><clinit>()V");
        safedk_JsonToken_clinit_5db90b1649075c80e292d013fcb62e7d();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonToken;-><clinit>()V");
    }

    public static JsonToken valueOf(String name) {
        return (JsonToken) Enum.valueOf(JsonToken.class, name);
    }

    public static JsonToken[] values() {
        return (JsonToken[]) $VALUES.clone();
    }

    static void safedk_JsonToken_clinit_5db90b1649075c80e292d013fcb62e7d() {
        NOT_AVAILABLE = new JsonToken("NOT_AVAILABLE", 0, null);
        START_OBJECT = new JsonToken("START_OBJECT", 1, "{");
        END_OBJECT = new JsonToken("END_OBJECT", 2, "}");
        START_ARRAY = new JsonToken("START_ARRAY", 3, Constants.RequestParameters.LEFT_BRACKETS);
        END_ARRAY = new JsonToken("END_ARRAY", 4, Constants.RequestParameters.RIGHT_BRACKETS);
        FIELD_NAME = new JsonToken("FIELD_NAME", 5, null);
        VALUE_EMBEDDED_OBJECT = new JsonToken("VALUE_EMBEDDED_OBJECT", 6, null);
        VALUE_STRING = new JsonToken("VALUE_STRING", 7, null);
        VALUE_NUMBER_INT = new JsonToken("VALUE_NUMBER_INT", 8, null);
        VALUE_NUMBER_FLOAT = new JsonToken("VALUE_NUMBER_FLOAT", 9, null);
        VALUE_TRUE = new JsonToken("VALUE_TRUE", 10, "true");
        VALUE_FALSE = new JsonToken("VALUE_FALSE", 11, "false");
        VALUE_NULL = new JsonToken("VALUE_NULL", 12, "null");
        $VALUES = new JsonToken[]{NOT_AVAILABLE, START_OBJECT, END_OBJECT, START_ARRAY, END_ARRAY, FIELD_NAME, VALUE_EMBEDDED_OBJECT, VALUE_STRING, VALUE_NUMBER_INT, VALUE_NUMBER_FLOAT, VALUE_TRUE, VALUE_FALSE, VALUE_NULL};
    }

    private JsonToken(String str, int i, String token) {
        super(str, i);
        if (token == null) {
            this._serialized = null;
            this._serializedChars = null;
            this._serializedBytes = null;
            return;
        }
        this._serialized = token;
        this._serializedChars = token.toCharArray();
        int len = this._serializedChars.length;
        this._serializedBytes = new byte[len];
        for (int i2 = 0; i2 < len; i2++) {
            this._serializedBytes[i2] = (byte) this._serializedChars[i2];
        }
    }

    public String asString() {
        return this._serialized;
    }

    public char[] asCharArray() {
        return this._serializedChars;
    }

    public byte[] asByteArray() {
        return this._serializedBytes;
    }

    public boolean isNumeric() {
        return this == VALUE_NUMBER_INT || this == VALUE_NUMBER_FLOAT;
    }

    public boolean isScalarValue() {
        return ordinal() >= VALUE_EMBEDDED_OBJECT.ordinal();
    }
}
