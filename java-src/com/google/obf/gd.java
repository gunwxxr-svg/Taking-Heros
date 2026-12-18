package com.google.obf;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class gd<T> {
    final Class<? super T> a;
    final Type b;
    final int c;

    protected gd() {
        this.b = a(getClass());
        this.a = (Class<? super T>) fe.e(this.b);
        this.c = this.b.hashCode();
    }

    gd(Type type) {
        this.b = fe.d((Type) fd.a(type));
        this.a = (Class<? super T>) fe.e(this.b);
        this.c = this.b.hashCode();
    }

    static Type a(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        return fe.d(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
    }

    public final Class<? super T> a() {
        return this.a;
    }

    public final Type b() {
        return this.b;
    }

    public final int hashCode() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gd) && fe.a(this.b, ((gd) obj).b);
    }

    public final String toString() {
        return fe.f(this.b);
    }

    public static gd<?> a(Type type) {
        return new gd<>(type);
    }

    public static <T> gd<T> b(Class<T> cls) {
        return new gd<>(cls);
    }
}
