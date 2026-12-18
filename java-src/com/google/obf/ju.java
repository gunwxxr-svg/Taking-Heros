package com.google.obf;

import com.ironsource.sdk.constants.Constants;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
final class ju<K, V> extends jl<K, V> {
    static final jl<Object, Object> b = new ju(null, new Object[0], 0);
    final transient Object[] c;
    private final transient int[] d;
    private final transient int e;

    static <K, V> ju<K, V> a(int i, Object[] objArr) {
        if (i == 0) {
            return (ju) b;
        }
        if (i == 1) {
            jf.a(objArr[0], objArr[1]);
            return new ju<>(null, objArr, 1);
        }
        jb.b(i, objArr.length >> 1);
        return new ju<>(a(objArr, i, jm.a(i), 0), objArr, i);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    static final class b<K> extends jm<K> {
        private final transient jl<K, ?> a;
        private final transient jk<K> b;

        b(jl<K, ?> jlVar, jk<K> jkVar) {
            this.a = jlVar;
            this.b = jkVar;
        }

        @Override // com.google.obf.jm, com.google.obf.jj, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: a */
        public jx<K> iterator() {
            return b().iterator();
        }

        @Override // com.google.obf.jj
        int a(Object[] objArr, int i) {
            return b().a(objArr, i);
        }

        @Override // com.google.obf.jm, com.google.obf.jj
        public jk<K> b() {
            return this.b;
        }

        @Override // com.google.obf.jj, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.a.get(obj) != null;
        }

        @Override // com.google.obf.jj
        boolean c() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size();
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    static final class c extends jk<Object> {
        private final transient Object[] a;
        private final transient int b;
        private final transient int c;

        c(Object[] objArr, int i, int i2) {
            this.a = objArr;
            this.b = i;
            this.c = i2;
        }

        @Override // java.util.List
        public Object get(int i) {
            jb.a(i, this.c);
            return this.a[(i * 2) + this.b];
        }

        @Override // com.google.obf.jj
        boolean c() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    static class a<K, V> extends jm<Map.Entry<K, V>> {
        private final transient jl<K, V> a;
        private final transient Object[] b;
        private final transient int c;
        private final transient int d;

        a(jl<K, V> jlVar, Object[] objArr, int i, int i2) {
            this.a = jlVar;
            this.b = objArr;
            this.c = i;
            this.d = i2;
        }

        @Override // com.google.obf.jm, com.google.obf.jj, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: a */
        public jx<Map.Entry<K, V>> iterator() {
            return b().iterator();
        }

        @Override // com.google.obf.jj
        int a(Object[] objArr, int i) {
            return b().a(objArr, i);
        }

        @Override // com.google.obf.jm
        jk<Map.Entry<K, V>> e() {
            return new jk<Map.Entry<K, V>>() { // from class: com.google.obf.ju.a.1
                @Override // java.util.List
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> get(int i) {
                    jb.a(i, a.this.d);
                    return new AbstractMap.SimpleImmutableEntry(a.this.b[(i * 2) + a.this.c], a.this.b[(i * 2) + (a.this.c ^ 1)]);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return a.this.d;
                }

                @Override // com.google.obf.jj
                public boolean c() {
                    return true;
                }
            };
        }

        @Override // com.google.obf.jj, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.a.get(key));
        }

        @Override // com.google.obf.jj
        boolean c() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.d;
        }
    }

    static int[] a(Object[] objArr, int i, int i2, int i3) {
        int i4;
        if (i == 1) {
            jf.a(objArr[i3], objArr[i3 ^ 1]);
            return null;
        }
        int i5 = i2 - 1;
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        for (int i6 = 0; i6 < i; i6++) {
            Object obj = objArr[(i6 * 2) + i3];
            Object obj2 = objArr[(i6 * 2) + (i3 ^ 1)];
            jf.a(obj, obj2);
            int iA = ji.a(obj.hashCode());
            while (true) {
                i4 = iA & i5;
                int i7 = iArr[i4];
                if (i7 == -1) {
                    break;
                }
                if (objArr[i7].equals(obj)) {
                    String strValueOf = String.valueOf(obj);
                    String strValueOf2 = String.valueOf(obj2);
                    String strValueOf3 = String.valueOf(objArr[i7]);
                    String strValueOf4 = String.valueOf(objArr[i7 ^ 1]);
                    throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 39 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length()).append("Multiple entries with same key: ").append(strValueOf).append(Constants.RequestParameters.EQUAL).append(strValueOf2).append(" and ").append(strValueOf3).append(Constants.RequestParameters.EQUAL).append(strValueOf4).toString());
                }
                iA = i4 + 1;
            }
            iArr[i4] = (i6 * 2) + i3;
        }
        return iArr;
    }

    private ju(int[] iArr, Object[] objArr, int i) {
        this.d = iArr;
        this.c = objArr;
        this.e = i;
    }

    @Override // java.util.Map
    public int size() {
        return this.e;
    }

    @Override // com.google.obf.jl, java.util.Map
    public V get(Object obj) {
        return (V) a(this.d, this.c, this.e, 0, obj);
    }

    static Object a(int[] iArr, Object[] objArr, int i, int i2, Object obj) {
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[i2].equals(obj)) {
                return objArr[i2 ^ 1];
            }
            return null;
        }
        if (iArr == null) {
            return null;
        }
        int length = iArr.length - 1;
        int iA = ji.a(obj.hashCode());
        while (true) {
            int i3 = iA & length;
            int i4 = iArr[i3];
            if (i4 == -1) {
                return null;
            }
            if (objArr[i4].equals(obj)) {
                return objArr[i4 ^ 1];
            }
            iA = i3 + 1;
        }
    }

    @Override // com.google.obf.jl
    jm<Map.Entry<K, V>> b() {
        return new a(this, this.c, 0, this.e);
    }

    @Override // com.google.obf.jl
    jm<K> d() {
        return new b(this, new c(this.c, 0, this.e));
    }

    @Override // com.google.obf.jl
    jj<V> f() {
        return new c(this.c, 1, this.e);
    }
}
