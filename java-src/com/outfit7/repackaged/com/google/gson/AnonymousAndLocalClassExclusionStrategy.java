package com.outfit7.repackaged.com.google.gson;

/* JADX INFO: loaded from: classes3.dex */
final class AnonymousAndLocalClassExclusionStrategy implements ExclusionStrategy {
    AnonymousAndLocalClassExclusionStrategy() {
    }

    @Override // com.outfit7.repackaged.com.google.gson.ExclusionStrategy
    public boolean shouldSkipField(FieldAttributes f) {
        return isAnonymousOrLocal(f.getDeclaredClass());
    }

    @Override // com.outfit7.repackaged.com.google.gson.ExclusionStrategy
    public boolean shouldSkipClass(Class<?> clazz) {
        return isAnonymousOrLocal(clazz);
    }

    private boolean isAnonymousOrLocal(Class<?> clazz) {
        return !Enum.class.isAssignableFrom(clazz) && (clazz.isAnonymousClass() || clazz.isLocalClass());
    }
}
