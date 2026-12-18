package org.codehaus.jackson.map.ser.std;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.map.JsonSerializer;
import org.codehaus.jackson.map.SerializerProvider;
import org.codehaus.jackson.type.JavaType;

/* JADX INFO: loaded from: classes.dex */
public class StdKeySerializers {
    protected static final JsonSerializer<Object> DEFAULT_KEY_SERIALIZER = null;
    protected static final JsonSerializer<Object> DEFAULT_STRING_SERIALIZER = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/std/StdKeySerializers;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/std/StdKeySerializers;-><clinit>()V");
            safedk_StdKeySerializers_clinit_b05fb67beb0715c75b1ed50cfc2d5549();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/std/StdKeySerializers;-><clinit>()V");
        }
    }

    static void safedk_StdKeySerializers_clinit_b05fb67beb0715c75b1ed50cfc2d5549() {
        DEFAULT_KEY_SERIALIZER = new StdKeySerializer();
        DEFAULT_STRING_SERIALIZER = new StringKeySerializer();
    }

    private StdKeySerializers() {
    }

    public static JsonSerializer<Object> getStdKeySerializer(JavaType keyType) {
        if (keyType == null) {
            return DEFAULT_KEY_SERIALIZER;
        }
        Class<?> cls = keyType.getRawClass();
        if (cls == String.class) {
            return DEFAULT_STRING_SERIALIZER;
        }
        if (cls == Object.class) {
            return DEFAULT_KEY_SERIALIZER;
        }
        if (Date.class.isAssignableFrom(cls)) {
            return DateKeySerializer.instance;
        }
        if (Calendar.class.isAssignableFrom(cls)) {
            return CalendarKeySerializer.instance;
        }
        return DEFAULT_KEY_SERIALIZER;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class StringKeySerializer extends SerializerBase<String> {
        public StringKeySerializer() {
            super(String.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(String value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            jgen.writeFieldName(value);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class DateKeySerializer extends SerializerBase<Date> {
        protected static final JsonSerializer<?> instance = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/std/StdKeySerializers$DateKeySerializer;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/std/StdKeySerializers$DateKeySerializer;-><clinit>()V");
                safedk_StdKeySerializers$DateKeySerializer_clinit_d6c74af3742d11bb7924ef25b9c26fd7();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/std/StdKeySerializers$DateKeySerializer;-><clinit>()V");
            }
        }

        static void safedk_StdKeySerializers$DateKeySerializer_clinit_d6c74af3742d11bb7924ef25b9c26fd7() {
            instance = new DateKeySerializer();
        }

        public DateKeySerializer() {
            super(Date.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Date value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            provider.defaultSerializeDateKey(value, jgen);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class CalendarKeySerializer extends SerializerBase<Calendar> {
        protected static final JsonSerializer<?> instance = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/std/StdKeySerializers$CalendarKeySerializer;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/std/StdKeySerializers$CalendarKeySerializer;-><clinit>()V");
                safedk_StdKeySerializers$CalendarKeySerializer_clinit_d33878f7722b709418903d7cf17a59bc();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/std/StdKeySerializers$CalendarKeySerializer;-><clinit>()V");
            }
        }

        static void safedk_StdKeySerializers$CalendarKeySerializer_clinit_d33878f7722b709418903d7cf17a59bc() {
            instance = new CalendarKeySerializer();
        }

        public CalendarKeySerializer() {
            super(Calendar.class);
        }

        @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
        public void serialize(Calendar value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
            provider.defaultSerializeDateKey(value.getTimeInMillis(), jgen);
        }
    }
}
