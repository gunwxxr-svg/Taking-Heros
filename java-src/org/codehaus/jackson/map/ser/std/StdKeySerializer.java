package org.codehaus.jackson.map.ser.std;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Date;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.SerializerProvider;

/* JADX INFO: loaded from: classes.dex */
public class StdKeySerializer extends SerializerBase<Object> {
    static final StdKeySerializer instace = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/std/StdKeySerializer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/std/StdKeySerializer;-><clinit>()V");
            safedk_StdKeySerializer_clinit_5c8844fcbe44bf216ee997e05bd6575c();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/std/StdKeySerializer;-><clinit>()V");
        }
    }

    static void safedk_StdKeySerializer_clinit_5c8844fcbe44bf216ee997e05bd6575c() {
        instace = new StdKeySerializer();
    }

    public StdKeySerializer() {
        super(Object.class);
    }

    @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.map.JsonSerializer
    public void serialize(Object value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
        if (value instanceof Date) {
            provider.defaultSerializeDateKey((Date) value, jgen);
        } else {
            jgen.writeFieldName(value.toString());
        }
    }

    @Override // org.codehaus.jackson.map.ser.std.SerializerBase, org.codehaus.jackson.schema.SchemaAware
    public JsonNode getSchema(SerializerProvider provider, Type typeHint) throws JsonMappingException {
        return createSchemaNode(SchemaSymbols.ATTVAL_STRING);
    }
}
