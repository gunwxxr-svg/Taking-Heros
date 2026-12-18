package com.google.obf;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class ed {
    private final Field a;

    public ed(Field field) {
        fd.a(field);
        this.a = field;
    }

    public Class<?> a() {
        return this.a.getDeclaringClass();
    }

    public String b() {
        return this.a.getName();
    }
}
