package com.google.obf;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
final class ga<T> extends ew<T> {
    private final eg a;
    private final ew<T> b;
    private final Type c;

    ga(eg egVar, ew<T> ewVar, Type type) {
        this.a = egVar;
        this.b = ewVar;
        this.c = type;
    }

    @Override // com.google.obf.ew
    public T read(ge geVar) throws IOException {
        return this.b.read(geVar);
    }

    @Override // com.google.obf.ew
    public void write(gg ggVar, T t) throws IOException {
        ew<T> ewVarA = this.b;
        Type typeA = a(this.c, t);
        if (typeA != this.c) {
            ewVarA = this.a.a((gd) gd.a(typeA));
            if ((ewVarA instanceof fw.a) && !(this.b instanceof fw.a)) {
                ewVarA = this.b;
            }
        }
        ewVarA.write(ggVar, t);
    }

    private Type a(Type type, Object obj) {
        if (obj == null) {
            return type;
        }
        if (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) {
            return obj.getClass();
        }
        return type;
    }
}
