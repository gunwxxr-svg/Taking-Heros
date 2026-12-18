package com.outfit7.repackaged.com.google.gson;

import com.outfit7.repackaged.com.google.gson.annotations.Expose;

/* JADX INFO: loaded from: classes4.dex */
final class ExposeAnnotationDeserializationExclusionStrategy implements ExclusionStrategy {
    ExposeAnnotationDeserializationExclusionStrategy() {
    }

    @Override // com.outfit7.repackaged.com.google.gson.ExclusionStrategy
    public boolean shouldSkipClass(Class<?> clazz) {
        return false;
    }

    @Override // com.outfit7.repackaged.com.google.gson.ExclusionStrategy
    public boolean shouldSkipField(FieldAttributes f) {
        Expose annotation = (Expose) f.getAnnotation(Expose.class);
        return annotation == null || !annotation.deserialize();
    }
}
