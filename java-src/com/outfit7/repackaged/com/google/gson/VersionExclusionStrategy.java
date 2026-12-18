package com.outfit7.repackaged.com.google.gson;

import com.outfit7.repackaged.com.google.gson.annotations.Since;
import com.outfit7.repackaged.com.google.gson.annotations.Until;
import com.outfit7.repackaged.com.google.gson.internal.C$Gson$Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class VersionExclusionStrategy implements ExclusionStrategy {
    private final double version;

    VersionExclusionStrategy(double version) {
        C$Gson$Preconditions.checkArgument(version >= 0.0d);
        this.version = version;
    }

    @Override // com.outfit7.repackaged.com.google.gson.ExclusionStrategy
    public boolean shouldSkipField(FieldAttributes f) {
        return !isValidVersion((Since) f.getAnnotation(Since.class), (Until) f.getAnnotation(Until.class));
    }

    @Override // com.outfit7.repackaged.com.google.gson.ExclusionStrategy
    public boolean shouldSkipClass(Class<?> clazz) {
        return !isValidVersion((Since) clazz.getAnnotation(Since.class), (Until) clazz.getAnnotation(Until.class));
    }

    private boolean isValidVersion(Since since, Until until) {
        return isValidSince(since) && isValidUntil(until);
    }

    private boolean isValidSince(Since annotation) {
        if (annotation != null) {
            double annotationVersion = annotation.value();
            if (annotationVersion > this.version) {
                return false;
            }
        }
        return true;
    }

    private boolean isValidUntil(Until annotation) {
        if (annotation != null) {
            double annotationVersion = annotation.value();
            if (annotationVersion <= this.version) {
                return false;
            }
        }
        return true;
    }
}
