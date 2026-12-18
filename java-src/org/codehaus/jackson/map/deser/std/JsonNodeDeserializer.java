package org.codehaus.jackson.map.deser.std;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.JsonParser;
import org.codehaus.jackson.JsonToken;
import org.codehaus.jackson.map.DeserializationContext;
import org.codehaus.jackson.map.JsonDeserializer;
import org.codehaus.jackson.map.TypeDeserializer;
import org.codehaus.jackson.node.ArrayNode;
import org.codehaus.jackson.node.ObjectNode;

/* JADX INFO: loaded from: classes.dex */
public class JsonNodeDeserializer extends BaseNodeDeserializer<JsonNode> {
    private static final JsonNodeDeserializer instance = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer;-><clinit>()V");
            safedk_JsonNodeDeserializer_clinit_9f26abed063405abe1ea75e78dca182b();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer;-><clinit>()V");
        }
    }

    @Override // org.codehaus.jackson.map.deser.std.BaseNodeDeserializer, org.codehaus.jackson.map.deser.std.StdDeserializer, org.codehaus.jackson.map.JsonDeserializer
    public /* bridge */ /* synthetic */ Object deserializeWithType(JsonParser x0, DeserializationContext x1, TypeDeserializer x2) throws IOException {
        return super.deserializeWithType(x0, x1, x2);
    }

    static void safedk_JsonNodeDeserializer_clinit_9f26abed063405abe1ea75e78dca182b() {
        instance = new JsonNodeDeserializer();
    }

    protected JsonNodeDeserializer() {
        super(JsonNode.class);
    }

    public static JsonDeserializer<? extends JsonNode> getDeserializer(Class<?> nodeClass) {
        if (nodeClass == ObjectNode.class) {
            return ObjectDeserializer.getInstance();
        }
        if (nodeClass == ArrayNode.class) {
            return ArrayDeserializer.getInstance();
        }
        return instance;
    }

    /* JADX INFO: renamed from: org.codehaus.jackson.map.deser.std.JsonNodeDeserializer$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$codehaus$jackson$JsonToken = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer$1;-><clinit>()V");
                safedk_JsonNodeDeserializer$1_clinit_b885abac9d562efe3d37f97c83c765eb();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer$1;-><clinit>()V");
            }
        }

        static void safedk_JsonNodeDeserializer$1_clinit_b885abac9d562efe3d37f97c83c765eb() {
            $SwitchMap$org$codehaus$jackson$JsonToken = new int[JsonToken.values().length];
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    @Override // org.codehaus.jackson.map.JsonDeserializer
    public JsonNode deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException {
        switch (AnonymousClass1.$SwitchMap$org$codehaus$jackson$JsonToken[jp.getCurrentToken().ordinal()]) {
            case 1:
                return deserializeObject(jp, ctxt, ctxt.getNodeFactory());
            case 2:
                return deserializeArray(jp, ctxt, ctxt.getNodeFactory());
            default:
                return deserializeAny(jp, ctxt, ctxt.getNodeFactory());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class ObjectDeserializer extends BaseNodeDeserializer<ObjectNode> {
        protected static final ObjectDeserializer _instance = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer$ObjectDeserializer;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer$ObjectDeserializer;-><clinit>()V");
                safedk_JsonNodeDeserializer$ObjectDeserializer_clinit_c57b6b039d2c05f8b3bb8d0be6df0cd5();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer$ObjectDeserializer;-><clinit>()V");
            }
        }

        static void safedk_JsonNodeDeserializer$ObjectDeserializer_clinit_c57b6b039d2c05f8b3bb8d0be6df0cd5() {
            _instance = new ObjectDeserializer();
        }

        protected ObjectDeserializer() {
            super(ObjectNode.class);
        }

        public static ObjectDeserializer getInstance() {
            return _instance;
        }

        @Override // org.codehaus.jackson.map.JsonDeserializer
        public ObjectNode deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException {
            if (jp.getCurrentToken() == JsonToken.START_OBJECT) {
                jp.nextToken();
                return deserializeObject(jp, ctxt, ctxt.getNodeFactory());
            }
            if (jp.getCurrentToken() == JsonToken.FIELD_NAME) {
                return deserializeObject(jp, ctxt, ctxt.getNodeFactory());
            }
            throw ctxt.mappingException(ObjectNode.class);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ArrayDeserializer extends BaseNodeDeserializer<ArrayNode> {
        protected static final ArrayDeserializer _instance = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer$ArrayDeserializer;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer$ArrayDeserializer;-><clinit>()V");
                safedk_JsonNodeDeserializer$ArrayDeserializer_clinit_3e3e7ce6e651cb84d3fac230d6c0a893();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/deser/std/JsonNodeDeserializer$ArrayDeserializer;-><clinit>()V");
            }
        }

        static void safedk_JsonNodeDeserializer$ArrayDeserializer_clinit_3e3e7ce6e651cb84d3fac230d6c0a893() {
            _instance = new ArrayDeserializer();
        }

        protected ArrayDeserializer() {
            super(ArrayNode.class);
        }

        public static ArrayDeserializer getInstance() {
            return _instance;
        }

        @Override // org.codehaus.jackson.map.JsonDeserializer
        public ArrayNode deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException {
            if (jp.isExpectedStartArrayToken()) {
                return deserializeArray(jp, ctxt, ctxt.getNodeFactory());
            }
            throw ctxt.mappingException(ArrayNode.class);
        }
    }
}
