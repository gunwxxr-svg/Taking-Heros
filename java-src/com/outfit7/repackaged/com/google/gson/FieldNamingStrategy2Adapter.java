package com.outfit7.repackaged.com.google.gson;

import com.outfit7.repackaged.com.google.gson.internal.C$Gson$Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class FieldNamingStrategy2Adapter implements FieldNamingStrategy2 {
    private final FieldNamingStrategy adaptee;

    FieldNamingStrategy2Adapter(FieldNamingStrategy adaptee) {
        this.adaptee = (FieldNamingStrategy) C$Gson$Preconditions.checkNotNull(adaptee);
    }

    @Override // com.outfit7.repackaged.com.google.gson.FieldNamingStrategy2
    public String translateName(FieldAttributes f) {
        return this.adaptee.translateName(f.getFieldObject());
    }
}
