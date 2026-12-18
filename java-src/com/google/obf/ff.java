package com.google.obf;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class ff {
    private final Map<Type, ei<?>> a;

    public ff(Map<Type, ei<?>> map) {
        this.a = map;
    }

    public <T> fk<T> a(gd<T> gdVar) {
        final Type typeB = gdVar.b();
        Class<? super T> clsA = gdVar.a();
        final ei<?> eiVar = this.a.get(typeB);
        if (eiVar != null) {
            return new fk<T>() { // from class: com.google.obf.ff.1
                @Override // com.google.obf.fk
                public T a() {
                    return (T) eiVar.a(typeB);
                }
            };
        }
        final ei<?> eiVar2 = this.a.get(clsA);
        if (eiVar2 != null) {
            return new fk<T>() { // from class: com.google.obf.ff.7
                @Override // com.google.obf.fk
                public T a() {
                    return (T) eiVar2.a(typeB);
                }
            };
        }
        fk<T> fkVarA = a(clsA);
        if (fkVarA == null) {
            fk<T> fkVarA2 = a(typeB, clsA);
            return fkVarA2 == null ? b(typeB, clsA) : fkVarA2;
        }
        return fkVarA;
    }

    private <T> fk<T> a(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new fk<T>() { // from class: com.google.obf.ff.8
                @Override // com.google.obf.fk
                public T a() {
                    try {
                        return (T) declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    } catch (InstantiationException e2) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e2);
                    } catch (InvocationTargetException e3) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e3.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    private <T> fk<T> a(final Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new fk<T>() { // from class: com.google.obf.ff.9
                    @Override // com.google.obf.fk
                    public T a() {
                        return (T) new TreeSet();
                    }
                };
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new fk<T>() { // from class: com.google.obf.ff.10
                    @Override // com.google.obf.fk
                    public T a() {
                        if (!(type instanceof ParameterizedType)) {
                            throw new en("Invalid EnumSet type: " + type.toString());
                        }
                        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                        if (type2 instanceof Class) {
                            return (T) EnumSet.noneOf((Class) type2);
                        }
                        throw new en("Invalid EnumSet type: " + type.toString());
                    }
                };
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new fk<T>() { // from class: com.google.obf.ff.11
                    @Override // com.google.obf.fk
                    public T a() {
                        return (T) new LinkedHashSet();
                    }
                };
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new fk<T>() { // from class: com.google.obf.ff.12
                    @Override // com.google.obf.fk
                    public T a() {
                        return (T) new ArrayDeque();
                    }
                };
            }
            return new fk<T>() { // from class: com.google.obf.ff.13
                @Override // com.google.obf.fk
                public T a() {
                    return (T) new ArrayList();
                }
            };
        }
        if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                return new fk<T>() { // from class: com.google.obf.ff.14
                    @Override // com.google.obf.fk
                    public T a() {
                        return (T) new ConcurrentSkipListMap();
                    }
                };
            }
            if (ConcurrentMap.class.isAssignableFrom(cls)) {
                return new fk<T>() { // from class: com.google.obf.ff.2
                    @Override // com.google.obf.fk
                    public T a() {
                        return (T) new ConcurrentHashMap();
                    }
                };
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new fk<T>() { // from class: com.google.obf.ff.3
                    @Override // com.google.obf.fk
                    public T a() {
                        return (T) new TreeMap();
                    }
                };
            }
            if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(gd.a(((ParameterizedType) type).getActualTypeArguments()[0]).a())) {
                return new fk<T>() { // from class: com.google.obf.ff.4
                    @Override // com.google.obf.fk
                    public T a() {
                        return (T) new LinkedHashMap();
                    }
                };
            }
            return new fk<T>() { // from class: com.google.obf.ff.5
                @Override // com.google.obf.fk
                public T a() {
                    return (T) new fj();
                }
            };
        }
        return null;
    }

    private <T> fk<T> b(final Type type, final Class<? super T> cls) {
        return new fk<T>() { // from class: com.google.obf.ff.6
            private final fn d = fn.a();

            @Override // com.google.obf.fk
            public T a() {
                try {
                    return (T) this.d.a(cls);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Register an InstanceCreator with Gson for this type may fix this problem.", e);
                }
            }
        };
    }

    public String toString() {
        return this.a.toString();
    }
}
