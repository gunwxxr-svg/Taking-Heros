package com.outfit7.repackaged.com.google.gson;

/* JADX INFO: loaded from: classes2.dex */
public enum LongSerializationPolicy {
    DEFAULT(new DefaultStrategy(null)),
    STRING(new StringStrategy(0 == true ? 1 : 0));

    private final Strategy strategy;

    /* JADX INFO: loaded from: classes.dex */
    private interface Strategy {
        JsonElement serialize(Long l);
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static LongSerializationPolicy[] valuesCustom() {
        LongSerializationPolicy[] longSerializationPolicyArrValuesCustom = values();
        int length = longSerializationPolicyArrValuesCustom.length;
        LongSerializationPolicy[] longSerializationPolicyArr = new LongSerializationPolicy[length];
        System.arraycopy(longSerializationPolicyArrValuesCustom, 0, longSerializationPolicyArr, 0, length);
        return longSerializationPolicyArr;
    }

    LongSerializationPolicy(Strategy strategy) {
        this.strategy = strategy;
    }

    public JsonElement serialize(Long value) {
        return this.strategy.serialize(value);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class DefaultStrategy implements Strategy {
        private DefaultStrategy() {
        }

        /* synthetic */ DefaultStrategy(DefaultStrategy defaultStrategy) {
            this();
        }

        @Override // com.outfit7.repackaged.com.google.gson.LongSerializationPolicy.Strategy
        public JsonElement serialize(Long value) {
            return new JsonPrimitive((Number) value);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class StringStrategy implements Strategy {
        private StringStrategy() {
        }

        /* synthetic */ StringStrategy(StringStrategy stringStrategy) {
            this();
        }

        @Override // com.outfit7.repackaged.com.google.gson.LongSerializationPolicy.Strategy
        public JsonElement serialize(Long value) {
            return new JsonPrimitive(String.valueOf(value));
        }
    }
}
