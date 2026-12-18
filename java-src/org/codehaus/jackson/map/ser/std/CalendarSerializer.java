package org.codehaus.jackson.map.ser.std;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Calendar;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.map.SerializationConfig;
import org.codehaus.jackson.map.SerializerProvider;
import org.codehaus.jackson.map.annotate.JacksonStdImpl;

/* JADX INFO: loaded from: classes.dex */
@JacksonStdImpl
public class CalendarSerializer extends ScalarSerializerBase<Calendar> {
    public static CalendarSerializer instance;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/std/CalendarSerializer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/std/CalendarSerializer;-><clinit>()V");
            safedk_CalendarSerializer_clinit_8a2aac85da10b3b34fc6fc8080fed7a4();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/std/CalendarSerializer;-><clinit>()V");
        }
    }

    static void safedk_CalendarSerializer_clinit_8a2aac85da10b3b34fc6fc8080fed7a4() {
        instance = new CalendarSerializer();
    }

    public CalendarSerializer() {
        super(Calendar.class);
    }

    @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
    public void serialize(Calendar value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
        provider.defaultSerializeDateValue(value.getTimeInMillis(), jgen);
    }

    @Override // org.codehaus.jackson.map.ser.std.ScalarSerializerBase, org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
    public JsonNode getSchema(SerializerProvider provider, Type typeHint) {
        return createSchemaNode(provider.isEnabled(SerializationConfig.Feature.WRITE_DATES_AS_TIMESTAMPS) ? "number" : SchemaSymbols.ATTVAL_STRING, true);
    }
}
