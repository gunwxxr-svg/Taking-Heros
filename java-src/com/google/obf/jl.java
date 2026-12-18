package com.google.obf;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class jl<K, V> implements Serializable, Map<K, V> {
    static final Map.Entry<?, ?>[] a = new Map.Entry[0];
    private transient jm<Map.Entry<K, V>> b;
    private transient jm<K> c;
    private transient jj<V> d;

    jl() {
    }

    abstract jm<Map.Entry<K, V>> b();

    abstract jm<K> d();

    abstract jj<V> f();

    @Override // java.util.Map
    public abstract V get(Object obj);

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a<K, V> {
        Comparator<? super V> a;
        Object[] b;
        int c;
        boolean d;

        public a() {
            this(4);
        }

        a(int i) {
            this.b = new Object[i * 2];
            this.c = 0;
            this.d = false;
        }

        private void a(int i) {
            if (i * 2 > this.b.length) {
                this.b = Arrays.copyOf(this.b, jj.a.a(this.b.length, i * 2));
                this.d = false;
            }
        }

        public a<K, V> a(K k, V v) {
            a(this.c + 1);
            jf.a(k, v);
            this.b[this.c * 2] = k;
            this.b[(this.c * 2) + 1] = v;
            this.c++;
            return this;
        }

        public jl<K, V> a() {
            b();
            this.d = true;
            return ju.a(this.c, this.b);
        }

        void b() {
            if (this.a != null) {
                if (this.d) {
                    this.b = Arrays.copyOf(this.b, this.c * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.c];
                for (int i = 0; i < this.c; i++) {
                    entryArr[i] = new AbstractMap.SimpleImmutableEntry(this.b[i * 2], this.b[(i * 2) + 1]);
                }
                Arrays.sort(entryArr, 0, this.c, jr.a(this.a).a(jp.a()));
                for (int i2 = 0; i2 < this.c; i2++) {
                    this.b[i2 * 2] = entryArr[i2].getKey();
                    this.b[(i2 * 2) + 1] = entryArr[i2].getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public jm<Map.Entry<K, V>> entrySet() {
        jm<Map.Entry<K, V>> jmVar = this.b;
        if (jmVar != null) {
            return jmVar;
        }
        jm<Map.Entry<K, V>> jmVarB = b();
        this.b = jmVarB;
        return jmVarB;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public jm<K> keySet() {
        jm<K> jmVar = this.c;
        if (jmVar != null) {
            return jmVar;
        }
        jm<K> jmVarD = d();
        this.c = jmVarD;
        return jmVarD;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public jj<V> values() {
        jj<V> jjVar = this.d;
        if (jjVar != null) {
            return jjVar;
        }
        jj<V> jjVarF = f();
        this.d = jjVarF;
        return jjVarF;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return jp.a(this, obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return jv.a(entrySet());
    }

    public String toString() {
        return jp.a(this);
    }
}
