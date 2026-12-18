package com.outfit7.repackaged.com.google.gson;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
abstract class CompositionFieldNamingPolicy extends RecursiveFieldNamingPolicy {
    private final RecursiveFieldNamingPolicy[] fieldPolicies;

    public CompositionFieldNamingPolicy(RecursiveFieldNamingPolicy... fieldNamingPolicies) {
        if (fieldNamingPolicies == null) {
            throw new NullPointerException("naming policies can not be null.");
        }
        this.fieldPolicies = fieldNamingPolicies;
    }

    @Override // com.outfit7.repackaged.com.google.gson.RecursiveFieldNamingPolicy
    protected String translateName(String target, Type fieldType, Collection<Annotation> annotations) {
        for (RecursiveFieldNamingPolicy policy : this.fieldPolicies) {
            target = policy.translateName(target, fieldType, annotations);
        }
        return target;
    }
}
