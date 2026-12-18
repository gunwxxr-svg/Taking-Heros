package org.codehaus.jackson;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import org.codehaus.jackson.type.TypeReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class JsonParser implements Closeable, Versioned {
    private static final int MAX_BYTE_I = 255;
    private static final int MAX_SHORT_I = 32767;
    private static final int MIN_BYTE_I = -128;
    private static final int MIN_SHORT_I = -32768;
    protected JsonToken _currToken;
    protected int _features;
    protected JsonToken _lastClearedToken;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    public abstract BigInteger getBigIntegerValue() throws IOException;

    public abstract byte[] getBinaryValue(Base64Variant base64Variant) throws IOException;

    public abstract ObjectCodec getCodec();

    public abstract JsonLocation getCurrentLocation();

    public abstract String getCurrentName() throws IOException;

    public abstract BigDecimal getDecimalValue() throws IOException;

    public abstract double getDoubleValue() throws IOException;

    public abstract float getFloatValue() throws IOException;

    public abstract int getIntValue() throws IOException;

    public abstract long getLongValue() throws IOException;

    public abstract NumberType getNumberType() throws IOException;

    public abstract Number getNumberValue() throws IOException;

    public abstract JsonStreamContext getParsingContext();

    public abstract String getText() throws IOException;

    public abstract char[] getTextCharacters() throws IOException;

    public abstract int getTextLength() throws IOException;

    public abstract int getTextOffset() throws IOException;

    public abstract JsonLocation getTokenLocation();

    public abstract boolean isClosed();

    public abstract JsonToken nextToken() throws IOException;

    public abstract void setCodec(ObjectCodec objectCodec);

    public abstract JsonParser skipChildren() throws IOException;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class NumberType {
        private static final /* synthetic */ NumberType[] $VALUES = null;
        public static final NumberType BIG_DECIMAL = null;
        public static final NumberType BIG_INTEGER = null;
        public static final NumberType DOUBLE = null;
        public static final NumberType FLOAT = null;
        public static final NumberType INT = null;
        public static final NumberType LONG = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonParser$NumberType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonParser$NumberType;-><clinit>()V");
            safedk_JsonParser$NumberType_clinit_0dac42be3b384468627039ea04918525();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonParser$NumberType;-><clinit>()V");
        }

        private NumberType(String str, int i) {
            super(str, i);
        }

        public static NumberType valueOf(String name) {
            return (NumberType) Enum.valueOf(NumberType.class, name);
        }

        public static NumberType[] values() {
            return (NumberType[]) $VALUES.clone();
        }

        static void safedk_JsonParser$NumberType_clinit_0dac42be3b384468627039ea04918525() {
            INT = new NumberType("INT", 0);
            LONG = new NumberType("LONG", 1);
            BIG_INTEGER = new NumberType("BIG_INTEGER", 2);
            FLOAT = new NumberType("FLOAT", 3);
            DOUBLE = new NumberType("DOUBLE", 4);
            BIG_DECIMAL = new NumberType("BIG_DECIMAL", 5);
            $VALUES = new NumberType[]{INT, LONG, BIG_INTEGER, FLOAT, DOUBLE, BIG_DECIMAL};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Feature {
        private static final /* synthetic */ Feature[] $VALUES = null;
        public static final Feature ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER = null;
        public static final Feature ALLOW_COMMENTS = null;
        public static final Feature ALLOW_NON_NUMERIC_NUMBERS = null;
        public static final Feature ALLOW_NUMERIC_LEADING_ZEROS = null;
        public static final Feature ALLOW_SINGLE_QUOTES = null;
        public static final Feature ALLOW_UNQUOTED_CONTROL_CHARS = null;
        public static final Feature ALLOW_UNQUOTED_FIELD_NAMES = null;
        public static final Feature AUTO_CLOSE_SOURCE = null;
        public static final Feature CANONICALIZE_FIELD_NAMES = null;
        public static final Feature INTERN_FIELD_NAMES = null;
        final boolean _defaultState;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonParser$Feature;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonParser$Feature;-><clinit>()V");
            safedk_JsonParser$Feature_clinit_aaeeff453c5fbfdce0ef1c45ae2972a9();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonParser$Feature;-><clinit>()V");
        }

        public static Feature valueOf(String name) {
            return (Feature) Enum.valueOf(Feature.class, name);
        }

        public static Feature[] values() {
            return (Feature[]) $VALUES.clone();
        }

        static void safedk_JsonParser$Feature_clinit_aaeeff453c5fbfdce0ef1c45ae2972a9() {
            AUTO_CLOSE_SOURCE = new Feature("AUTO_CLOSE_SOURCE", 0, true);
            ALLOW_COMMENTS = new Feature("ALLOW_COMMENTS", 1, false);
            ALLOW_UNQUOTED_FIELD_NAMES = new Feature("ALLOW_UNQUOTED_FIELD_NAMES", 2, false);
            ALLOW_SINGLE_QUOTES = new Feature("ALLOW_SINGLE_QUOTES", 3, false);
            ALLOW_UNQUOTED_CONTROL_CHARS = new Feature("ALLOW_UNQUOTED_CONTROL_CHARS", 4, false);
            ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER = new Feature("ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER", 5, false);
            ALLOW_NUMERIC_LEADING_ZEROS = new Feature("ALLOW_NUMERIC_LEADING_ZEROS", 6, false);
            ALLOW_NON_NUMERIC_NUMBERS = new Feature("ALLOW_NON_NUMERIC_NUMBERS", 7, false);
            INTERN_FIELD_NAMES = new Feature("INTERN_FIELD_NAMES", 8, true);
            CANONICALIZE_FIELD_NAMES = new Feature("CANONICALIZE_FIELD_NAMES", 9, true);
            $VALUES = new Feature[]{AUTO_CLOSE_SOURCE, ALLOW_COMMENTS, ALLOW_UNQUOTED_FIELD_NAMES, ALLOW_SINGLE_QUOTES, ALLOW_UNQUOTED_CONTROL_CHARS, ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER, ALLOW_NUMERIC_LEADING_ZEROS, ALLOW_NON_NUMERIC_NUMBERS, INTERN_FIELD_NAMES, CANONICALIZE_FIELD_NAMES};
        }

        public static int collectDefaults() {
            int flags = 0;
            Feature[] arr$ = values();
            for (Feature f : arr$) {
                if (f.enabledByDefault()) {
                    flags |= f.getMask();
                }
            }
            return flags;
        }

        private Feature(String str, int i, boolean defaultState) {
            super(str, i);
            this._defaultState = defaultState;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int flags) {
            return (getMask() & flags) != 0;
        }

        public int getMask() {
            return 1 << ordinal();
        }
    }

    protected JsonParser() {
    }

    protected JsonParser(int features) {
        this._features = features;
    }

    public void setSchema(FormatSchema schema) {
        throw new UnsupportedOperationException("Parser of type " + getClass().getName() + " does not support schema of type '" + schema.getSchemaType() + "'");
    }

    public boolean canUseSchema(FormatSchema schema) {
        return false;
    }

    @Override // org.codehaus.jackson.Versioned
    public Version version() {
        return Version.unknownVersion();
    }

    public Object getInputSource() {
        return null;
    }

    public int releaseBuffered(OutputStream out) throws IOException {
        return -1;
    }

    public int releaseBuffered(Writer w) throws IOException {
        return -1;
    }

    public JsonParser enable(Feature f) {
        this._features |= f.getMask();
        return this;
    }

    public JsonParser disable(Feature f) {
        this._features &= f.getMask() ^ (-1);
        return this;
    }

    public JsonParser configure(Feature f, boolean state) {
        if (state) {
            enableFeature(f);
        } else {
            disableFeature(f);
        }
        return this;
    }

    public boolean isEnabled(Feature f) {
        return (this._features & f.getMask()) != 0;
    }

    public void setFeature(Feature f, boolean state) {
        configure(f, state);
    }

    public void enableFeature(Feature f) {
        enable(f);
    }

    public void disableFeature(Feature f) {
        disable(f);
    }

    public final boolean isFeatureEnabled(Feature f) {
        return isEnabled(f);
    }

    public JsonToken nextValue() throws IOException {
        JsonToken t = nextToken();
        if (t == JsonToken.FIELD_NAME) {
            return nextToken();
        }
        return t;
    }

    public boolean nextFieldName(SerializableString str) throws IOException {
        return nextToken() == JsonToken.FIELD_NAME && str.getValue().equals(getCurrentName());
    }

    public String nextTextValue() throws IOException {
        if (nextToken() == JsonToken.VALUE_STRING) {
            return getText();
        }
        return null;
    }

    public int nextIntValue(int defaultValue) throws IOException {
        if (nextToken() != JsonToken.VALUE_NUMBER_INT) {
            return defaultValue;
        }
        int defaultValue2 = getIntValue();
        return defaultValue2;
    }

    public long nextLongValue(long defaultValue) throws IOException {
        if (nextToken() != JsonToken.VALUE_NUMBER_INT) {
            return defaultValue;
        }
        long defaultValue2 = getLongValue();
        return defaultValue2;
    }

    /* JADX INFO: renamed from: org.codehaus.jackson.JsonParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$codehaus$jackson$JsonToken = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/JsonParser$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonParser$1;-><clinit>()V");
                safedk_JsonParser$1_clinit_75b80383b739f99eea5ec9592cfd21f4();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonParser$1;-><clinit>()V");
            }
        }

        static void safedk_JsonParser$1_clinit_75b80383b739f99eea5ec9592cfd21f4() {
            $SwitchMap$org$codehaus$jackson$JsonToken = new int[JsonToken.values().length];
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public Boolean nextBooleanValue() throws IOException {
        switch (AnonymousClass1.$SwitchMap$org$codehaus$jackson$JsonToken[nextToken().ordinal()]) {
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    public JsonToken getCurrentToken() {
        return this._currToken;
    }

    public boolean hasCurrentToken() {
        return this._currToken != null;
    }

    public void clearCurrentToken() {
        if (this._currToken != null) {
            this._lastClearedToken = this._currToken;
            this._currToken = null;
        }
    }

    public JsonToken getLastClearedToken() {
        return this._lastClearedToken;
    }

    public boolean isExpectedStartArrayToken() {
        return getCurrentToken() == JsonToken.START_ARRAY;
    }

    public boolean hasTextCharacters() {
        return false;
    }

    public byte getByteValue() throws IOException {
        int value = getIntValue();
        if (value < MIN_BYTE_I || value > 255) {
            throw _constructError("Numeric value (" + getText() + ") out of range of Java byte");
        }
        return (byte) value;
    }

    public short getShortValue() throws IOException {
        int value = getIntValue();
        if (value < MIN_SHORT_I || value > MAX_SHORT_I) {
            throw _constructError("Numeric value (" + getText() + ") out of range of Java short");
        }
        return (short) value;
    }

    public boolean getBooleanValue() throws IOException {
        if (getCurrentToken() == JsonToken.VALUE_TRUE) {
            return true;
        }
        if (getCurrentToken() == JsonToken.VALUE_FALSE) {
            return false;
        }
        throw new JsonParseException("Current token (" + this._currToken + ") not of boolean type", getCurrentLocation());
    }

    public Object getEmbeddedObject() throws IOException {
        return null;
    }

    public byte[] getBinaryValue() throws IOException {
        return getBinaryValue(Base64Variants.getDefaultVariant());
    }

    public int getValueAsInt() throws IOException {
        return getValueAsInt(0);
    }

    public int getValueAsInt(int defaultValue) throws IOException {
        return defaultValue;
    }

    public long getValueAsLong() throws IOException {
        return getValueAsLong(0L);
    }

    public long getValueAsLong(long defaultValue) throws IOException {
        return defaultValue;
    }

    public double getValueAsDouble() throws IOException {
        return getValueAsDouble(0.0d);
    }

    public double getValueAsDouble(double defaultValue) throws IOException {
        return defaultValue;
    }

    public boolean getValueAsBoolean() throws IOException {
        return getValueAsBoolean(false);
    }

    public boolean getValueAsBoolean(boolean defaultValue) throws IOException {
        return defaultValue;
    }

    public <T> T readValueAs(Class<T> cls) throws IOException {
        ObjectCodec codec = getCodec();
        if (codec == null) {
            throw new IllegalStateException("No ObjectCodec defined for the parser, can not deserialize JSON into Java objects");
        }
        return (T) codec.readValue(this, cls);
    }

    public <T> T readValueAs(TypeReference<?> typeReference) throws IOException {
        ObjectCodec codec = getCodec();
        if (codec == null) {
            throw new IllegalStateException("No ObjectCodec defined for the parser, can not deserialize JSON into Java objects");
        }
        return (T) codec.readValue(this, typeReference);
    }

    public <T> Iterator<T> readValuesAs(Class<T> valueType) throws IOException {
        ObjectCodec codec = getCodec();
        if (codec == null) {
            throw new IllegalStateException("No ObjectCodec defined for the parser, can not deserialize JSON into Java objects");
        }
        return codec.readValues(this, valueType);
    }

    public <T> Iterator<T> readValuesAs(TypeReference<?> valueTypeRef) throws IOException {
        ObjectCodec codec = getCodec();
        if (codec == null) {
            throw new IllegalStateException("No ObjectCodec defined for the parser, can not deserialize JSON into Java objects");
        }
        return codec.readValues(this, valueTypeRef);
    }

    public JsonNode readValueAsTree() throws IOException {
        ObjectCodec codec = getCodec();
        if (codec == null) {
            throw new IllegalStateException("No ObjectCodec defined for the parser, can not deserialize JSON into JsonNode tree");
        }
        return codec.readTree(this);
    }

    protected JsonParseException _constructError(String msg) {
        return new JsonParseException(msg, getCurrentLocation());
    }
}
