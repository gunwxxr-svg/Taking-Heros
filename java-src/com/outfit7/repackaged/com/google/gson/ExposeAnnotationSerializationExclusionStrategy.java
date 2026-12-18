package com.outfit7.repackaged.com.google.gson;

import com.outfit7.repackaged.com.google.gson.annotations.Expose;

/* JADX INFO: loaded from: classes2.dex */
final class ExposeAnnotationSerializationExclusionStrategy implements ExclusionStrategy {
    ExposeAnnotationSerializationExclusionStrategy() {
    }

    @Override // com.outfit7.repackaged.com.google.gson.ExclusionStrategy
    public boolean shouldSkipClass(Class<?> clazz) {
        return false;
    }

    @Override // com.outfit7.repackaged.com.google.gson.ExclusionStrategy
    public boolean shouldSkipField(FieldAttributes f) {
        Expose annotation = (Expose) f.getAnnotation(Expose.class);
        return annotation == null || !annotation.serialize();
    }
}
