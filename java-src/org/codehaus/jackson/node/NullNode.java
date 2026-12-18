package org.codehaus.jackson.node;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.JsonToken;
import org.codehaus.jackson.map.SerializerProvider;

/* JADX INFO: loaded from: classes.dex */
public final class NullNode extends ValueNode {
    public static final NullNode instance = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/node/NullNode;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/node/NullNode;-><clinit>()V");
            safedk_NullNode_clinit_8b90abb50973860160cf8b2dec3c1b47();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/node/NullNode;-><clinit>()V");
        }
    }

    static void safedk_NullNode_clinit_8b90abb50973860160cf8b2dec3c1b47() {
        instance = new NullNode();
    }

    private NullNode() {
    }

    public static NullNode getInstance() {
        return instance;
    }

    @Override // org.codehaus.jackson.node.ValueNode, org.codehaus.jackson.node.BaseJsonNode, org.codehaus.jackson.JsonNode
    public JsonToken asToken() {
        return JsonToken.VALUE_NULL;
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean isNull() {
        return true;
    }

    @Override // org.codehaus.jackson.JsonNode
    public String asText() {
        return "null";
    }

    @Override // org.codehaus.jackson.JsonNode
    public int asInt(int defaultValue) {
        return 0;
    }

    @Override // org.codehaus.jackson.JsonNode
    public long asLong(long defaultValue) {
        return 0L;
    }

    @Override // org.codehaus.jackson.JsonNode
    public double asDouble(double defaultValue) {
        return 0.0d;
    }

    @Override // org.codehaus.jackson.node.BaseJsonNode, org.codehaus.jackson.map.JsonSerializable
    public final void serialize(JsonGenerator jg, SerializerProvider provider) throws IOException {
        jg.writeNull();
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean equals(Object o) {
        return o == this;
    }
}
