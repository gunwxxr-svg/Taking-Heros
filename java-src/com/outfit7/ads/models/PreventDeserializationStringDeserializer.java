package com.outfit7.ads.models;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.JsonParser;
import org.codehaus.jackson.ObjectCodec;
import org.codehaus.jackson.map.DeserializationContext;
import org.codehaus.jackson.map.deser.std.StdDeserializer;

/* JADX INFO: loaded from: classes3.dex */
public class PreventDeserializationStringDeserializer extends StdDeserializer<String> {
    public static String safedk_JsonNode_toString_84b165230601834b1c249e9b4c3f5c59(JsonNode p0) {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/JsonNode;->toString()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonNode;->toString()Ljava/lang/String;");
        String string = p0.toString();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonNode;->toString()Ljava/lang/String;");
        return string;
    }

    public static ObjectCodec safedk_JsonParser_getCodec_a6872f6fbec1209957d86752b7034c39(JsonParser p0) {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/JsonParser;->getCodec()Lorg/codehaus/jackson/ObjectCodec;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/JsonParser;->getCodec()Lorg/codehaus/jackson/ObjectCodec;");
        ObjectCodec codec = p0.getCodec();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/JsonParser;->getCodec()Lorg/codehaus/jackson/ObjectCodec;");
        return codec;
    }

    public static JsonNode safedk_ObjectCodec_readTree_3d880f3b62c6a8ff7fd4b03693c87cfd(ObjectCodec p0, JsonParser p1) throws IOException {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/ObjectCodec;->readTree(Lorg/codehaus/jackson/JsonParser;)Lorg/codehaus/jackson/JsonNode;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/ObjectCodec;->readTree(Lorg/codehaus/jackson/JsonParser;)Lorg/codehaus/jackson/JsonNode;");
        JsonNode tree = p0.readTree(p1);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/ObjectCodec;->readTree(Lorg/codehaus/jackson/JsonParser;)Lorg/codehaus/jackson/JsonNode;");
        return tree;
    }

    public PreventDeserializationStringDeserializer() {
        this(null);
    }

    public PreventDeserializationStringDeserializer(Class<?> vc) {
        super(vc);
    }

    @Override // org.codehaus.jackson.map.JsonDeserializer
    public String deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException {
        JsonNode node = safedk_ObjectCodec_readTree_3d880f3b62c6a8ff7fd4b03693c87cfd(safedk_JsonParser_getCodec_a6872f6fbec1209957d86752b7034c39(jp), jp);
        return safedk_JsonNode_toString_84b165230601834b1c249e9b4c3f5c59(node);
    }
}
