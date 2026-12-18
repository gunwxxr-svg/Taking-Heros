package org.codehaus.jackson.map.deser;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.JsonParser;
import org.codehaus.jackson.map.DeserializationContext;
import org.codehaus.jackson.node.ArrayNode;
import org.codehaus.jackson.node.ObjectNode;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class JsonNodeDeserializer extends org.codehaus.jackson.map.deser.std.JsonNodeDeserializer {

    @Deprecated
    public static final JsonNodeDeserializer instance = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/deser/JsonNodeDeserializer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/deser/JsonNodeDeserializer;-><clinit>()V");
            safedk_JsonNodeDeserializer_clinit_31345072a228576c7b5d0161e41911bd();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/deser/JsonNodeDeserializer;-><clinit>()V");
        }
    }

    static void safedk_JsonNodeDeserializer_clinit_31345072a228576c7b5d0161e41911bd() {
        instance = new JsonNodeDeserializer();
    }

    @Deprecated
    protected final ObjectNode deserializeObject(JsonParser jp, DeserializationContext ctxt) throws IOException {
        return deserializeObject(jp, ctxt, ctxt.getNodeFactory());
    }

    @Deprecated
    protected final ArrayNode deserializeArray(JsonParser jp, DeserializationContext ctxt) throws IOException {
        return deserializeArray(jp, ctxt, ctxt.getNodeFactory());
    }

    @Deprecated
    protected final JsonNode deserializeAny(JsonParser jp, DeserializationContext ctxt) throws IOException {
        return deserializeAny(jp, ctxt, ctxt.getNodeFactory());
    }
}
