package org.codehaus.jackson.node;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.JsonToken;
import org.codehaus.jackson.map.SerializerProvider;

/* JADX INFO: loaded from: classes.dex */
public final class BooleanNode extends ValueNode {
    public static final BooleanNode FALSE = null;
    public static final BooleanNode TRUE = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/node/BooleanNode;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/node/BooleanNode;-><clinit>()V");
            safedk_BooleanNode_clinit_7e552c58ecc134bc6a013fda5c0fa17f();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/node/BooleanNode;-><clinit>()V");
        }
    }

    static void safedk_BooleanNode_clinit_7e552c58ecc134bc6a013fda5c0fa17f() {
        TRUE = new BooleanNode();
        FALSE = new BooleanNode();
    }

    private BooleanNode() {
    }

    public static BooleanNode getTrue() {
        return TRUE;
    }

    public static BooleanNode getFalse() {
        return FALSE;
    }

    public static BooleanNode valueOf(boolean b) {
        return b ? TRUE : FALSE;
    }

    @Override // org.codehaus.jackson.node.ValueNode, org.codehaus.jackson.node.BaseJsonNode, org.codehaus.jackson.JsonNode
    public JsonToken asToken() {
        return this == TRUE ? JsonToken.VALUE_TRUE : JsonToken.VALUE_FALSE;
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean isBoolean() {
        return true;
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean getBooleanValue() {
        return this == TRUE;
    }

    @Override // org.codehaus.jackson.JsonNode
    public String asText() {
        return this == TRUE ? "true" : "false";
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean asBoolean() {
        return this == TRUE;
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean asBoolean(boolean defaultValue) {
        return this == TRUE;
    }

    @Override // org.codehaus.jackson.JsonNode
    public int asInt(int defaultValue) {
        return this == TRUE ? 1 : 0;
    }

    @Override // org.codehaus.jackson.JsonNode
    public long asLong(long defaultValue) {
        return this == TRUE ? 1L : 0L;
    }

    @Override // org.codehaus.jackson.JsonNode
    public double asDouble(double defaultValue) {
        return this == TRUE ? 1.0d : 0.0d;
    }

    @Override // org.codehaus.jackson.node.BaseJsonNode, org.codehaus.jackson.map.JsonSerializable
    public final void serialize(JsonGenerator jg, SerializerProvider provider) throws IOException {
        jg.writeBoolean(this == TRUE);
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean equals(Object o) {
        return o == this;
    }
}
