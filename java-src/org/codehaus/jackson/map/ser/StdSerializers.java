package org.codehaus.jackson.map.ser;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Date;
import java.sql.Time;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.map.SerializerProvider;
import org.codehaus.jackson.map.annotate.JacksonStdImpl;
import org.codehaus.jackson.map.ser.std.DateSerializer;
import org.codehaus.jackson.map.ser.std.NonTypedScalarSerializerBase;

/* JADX INFO: loaded from: classes.dex */
public class StdSerializers {

    @JacksonStdImpl
    @Deprecated
    public static final class CalendarSerializer extends org.codehaus.jackson.map.ser.std.CalendarSerializer {
    }

    @JacksonStdImpl
    @Deprecated
    public static final class SerializableSerializer extends org.codehaus.jackson.map.ser.std.SerializableSerializer {
    }

    @JacksonStdImpl
    @Deprecated
    public static final class SerializableWithTypeSerializer extends org.codehaus.jackson.map.ser.std.SerializableWithTypeSerializer {
    }

    @JacksonStdImpl
    @Deprecated
    public static final class UtilDateSerializer extends DateSerializer {
    }

    protected StdSerializers() {
    }

    @JacksonStdImpl
    public static final class BooleanSerializer extends NonTypedScalarSerializerBase<Boolean> {
        final boolean _forPrimitive;

        public BooleanSerializer(boolean forPrimitive) {
            super(Boolean.class);
            this._forPrimitive = forPrimitive;
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Boolean value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeBoolean(value.booleanValue());
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode(SchemaSymbols.ATTVAL_BOOLEAN, !this._forPrimitive);
        }
    }

    @JacksonStdImpl
    @Deprecated
    public static final class StringSerializer extends NonTypedScalarSerializerBase<String> {
        public StringSerializer() {
            super(String.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(String value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeString(value);
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode(SchemaSymbols.ATTVAL_STRING, true);
        }
    }

    @JacksonStdImpl
    public static final class IntegerSerializer extends NonTypedScalarSerializerBase<Integer> {
        public IntegerSerializer() {
            super(Integer.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Integer value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeNumber(value.intValue());
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode(SchemaSymbols.ATTVAL_INTEGER, true);
        }
    }

    @JacksonStdImpl
    public static final class IntLikeSerializer extends org.codehaus.jackson.map.ser.std.ScalarSerializerBase<Number> {
        static final IntLikeSerializer instance = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/StdSerializers$IntLikeSerializer;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/StdSerializers$IntLikeSerializer;-><clinit>()V");
                safedk_StdSerializers$IntLikeSerializer_clinit_904d246cb92560348952840466801407();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/StdSerializers$IntLikeSerializer;-><clinit>()V");
            }
        }

        static void safedk_StdSerializers$IntLikeSerializer_clinit_904d246cb92560348952840466801407() {
            instance = new IntLikeSerializer();
        }

        public IntLikeSerializer() {
            super(Number.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Number value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeNumber(value.intValue());
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode(SchemaSymbols.ATTVAL_INTEGER, true);
        }
    }

    @JacksonStdImpl
    public static final class LongSerializer extends org.codehaus.jackson.map.ser.std.ScalarSerializerBase<Long> {
        static final LongSerializer instance = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/StdSerializers$LongSerializer;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/StdSerializers$LongSerializer;-><clinit>()V");
                safedk_StdSerializers$LongSerializer_clinit_9e774935766cf454d4abb58ba27f0d7e();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/StdSerializers$LongSerializer;-><clinit>()V");
            }
        }

        static void safedk_StdSerializers$LongSerializer_clinit_9e774935766cf454d4abb58ba27f0d7e() {
            instance = new LongSerializer();
        }

        public LongSerializer() {
            super(Long.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Long value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeNumber(value.longValue());
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode("number", true);
        }
    }

    @JacksonStdImpl
    public static final class FloatSerializer extends org.codehaus.jackson.map.ser.std.ScalarSerializerBase<Float> {
        static final FloatSerializer instance = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/StdSerializers$FloatSerializer;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/StdSerializers$FloatSerializer;-><clinit>()V");
                safedk_StdSerializers$FloatSerializer_clinit_558d08bc346d09793ff9cddda89cb4cf();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/StdSerializers$FloatSerializer;-><clinit>()V");
            }
        }

        static void safedk_StdSerializers$FloatSerializer_clinit_558d08bc346d09793ff9cddda89cb4cf() {
            instance = new FloatSerializer();
        }

        public FloatSerializer() {
            super(Float.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Float value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeNumber(value.floatValue());
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode("number", true);
        }
    }

    @JacksonStdImpl
    public static final class DoubleSerializer extends NonTypedScalarSerializerBase<Double> {
        static final DoubleSerializer instance = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/StdSerializers$DoubleSerializer;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/StdSerializers$DoubleSerializer;-><clinit>()V");
                safedk_StdSerializers$DoubleSerializer_clinit_76a23d9d333e405e05c23edcfeda4c44();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/StdSerializers$DoubleSerializer;-><clinit>()V");
            }
        }

        static void safedk_StdSerializers$DoubleSerializer_clinit_76a23d9d333e405e05c23edcfeda4c44() {
            instance = new DoubleSerializer();
        }

        public DoubleSerializer() {
            super(Double.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Double value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeNumber(value.doubleValue());
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode("number", true);
        }
    }

    @JacksonStdImpl
    public static final class NumberSerializer extends org.codehaus.jackson.map.ser.std.ScalarSerializerBase<Number> {
        public static final NumberSerializer instance = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/StdSerializers$NumberSerializer;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/StdSerializers$NumberSerializer;-><clinit>()V");
                safedk_StdSerializers$NumberSerializer_clinit_da33d0bb8d21e61c68af1199fa23158a();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/StdSerializers$NumberSerializer;-><clinit>()V");
            }
        }

        static void safedk_StdSerializers$NumberSerializer_clinit_da33d0bb8d21e61c68af1199fa23158a() {
            instance = new NumberSerializer();
        }

        public NumberSerializer() {
            super(Number.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Number value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            if (value instanceof BigDecimal) {
                jgen.writeNumber((BigDecimal) value);
                return;
            }
            if (value instanceof BigInteger) {
                jgen.writeNumber((BigInteger) value);
                return;
            }
            if (value instanceof Integer) {
                jgen.writeNumber(value.intValue());
                return;
            }
            if (value instanceof Long) {
                jgen.writeNumber(value.longValue());
                return;
            }
            if (value instanceof Double) {
                jgen.writeNumber(value.doubleValue());
                return;
            }
            if (value instanceof Float) {
                jgen.writeNumber(value.floatValue());
            } else if ((value instanceof Byte) || (value instanceof Short)) {
                jgen.writeNumber(value.intValue());
            } else {
                jgen.writeNumber(value.toString());
            }
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode("number", true);
        }
    }

    @JacksonStdImpl
    public static final class SqlDateSerializer extends org.codehaus.jackson.map.ser.std.ScalarSerializerBase<Date> {
        public SqlDateSerializer() {
            super(Date.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Date value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeString(value.toString());
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode(SchemaSymbols.ATTVAL_STRING, true);
        }
    }

    @JacksonStdImpl
    public static final class SqlTimeSerializer extends org.codehaus.jackson.map.ser.std.ScalarSerializerBase<Time> {
        public SqlTimeSerializer() {
            super(Time.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Time value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeString(value.toString());
        }

        @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
        public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
            return createSchemaNode(SchemaSymbols.ATTVAL_STRING, true);
        }
    }
}
