package org.codehaus.jackson.node;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.JsonToken;
import org.codehaus.jackson.map.SerializerProvider;
import org.codehaus.jackson.map.TypeSerializer;

/* JADX INFO: loaded from: classes.dex */
public final class MissingNode extends BaseJsonNode {
    private static final MissingNode instance = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/node/MissingNode;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/node/MissingNode;-><clinit>()V");
            safedk_MissingNode_clinit_b0ae15e397c0a731f43e31bee9defbed();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/node/MissingNode;-><clinit>()V");
        }
    }

    static void safedk_MissingNode_clinit_b0ae15e397c0a731f43e31bee9defbed() {
        instance = new MissingNode();
    }

    private MissingNode() {
    }

    public static MissingNode getInstance() {
        return instance;
    }

    @Override // org.codehaus.jackson.node.BaseJsonNode, org.codehaus.jackson.JsonNode
    public JsonToken asToken() {
        return JsonToken.NOT_AVAILABLE;
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean isMissingNode() {
        return true;
    }

    @Override // org.codehaus.jackson.JsonNode
    public String asText() {
        return "";
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean asBoolean(boolean defaultValue) {
        return defaultValue;
    }

    @Override // org.codehaus.jackson.JsonNode
    public int asInt(int defaultValue) {
        return defaultValue;
    }

    @Override // org.codehaus.jackson.JsonNode
    public long asLong(long defaultValue) {
        return defaultValue;
    }

    @Override // org.codehaus.jackson.JsonNode
    public double asDouble(double defaultValue) {
        return defaultValue;
    }

    @Override // org.codehaus.jackson.JsonNode
    public JsonNode path(String fieldName) {
        return this;
    }

    @Override // org.codehaus.jackson.JsonNode
    public JsonNode path(int index) {
        return this;
    }

    @Override // org.codehaus.jackson.node.BaseJsonNode, org.codehaus.jackson.map.JsonSerializable
    public final void serialize(JsonGenerator jg, SerializerProvider provider) throws IOException {
        jg.writeNull();
    }

    @Override // org.codehaus.jackson.node.BaseJsonNode, org.codehaus.jackson.map.JsonSerializableWithType
    public void serializeWithType(JsonGenerator jg, SerializerProvider provider, TypeSerializer typeSer) throws IOException {
        jg.writeNull();
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean equals(Object o) {
        return o == this;
    }

    @Override // org.codehaus.jackson.JsonNode
    public String toString() {
        return "";
    }
}
