package com.google.obf;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class jk<E> extends jj<E> implements List<E>, RandomAccess {
    private static final jy<Object> a = new a(jt.a, 0);

    public static <E> jk<E> d() {
        return (jk<E>) jt.a;
    }

    public static <E> jk<E> a(Collection<? extends E> collection) {
        if (!(collection instanceof jj)) {
            return b(collection.toArray());
        }
        jk<E> jkVarB = ((jj) collection).b();
        return jkVarB.c() ? a(jkVarB.toArray()) : jkVarB;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    static class a<E> extends jd<E> {
        private final jk<E> a;

        a(jk<E> jkVar, int i) {
            super(jkVar.size(), i);
            this.a = jkVar;
        }

        @Override // com.google.obf.jd
        protected E a(int i) {
            return this.a.get(i);
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    class b extends jk<E> {
        final transient int a;
        final transient int b;

        b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.b;
        }

        @Override // java.util.List
        public E get(int i) {
            jb.a(i, this.b);
            return jk.this.get(this.a + i);
        }

        @Override // com.google.obf.jk, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public jk<E> subList(int i, int i2) {
            jb.a(i, i2, this.b);
            return jk.this.subList(this.a + i, this.a + i2);
        }

        @Override // com.google.obf.jj
        boolean c() {
            return true;
        }
    }

    private static <E> jk<E> b(Object... objArr) {
        return a(jq.a(objArr));
    }

    static <E> jk<E> a(Object[] objArr) {
        return b(objArr, objArr.length);
    }

    static <E> jk<E> b(Object[] objArr, int i) {
        return i == 0 ? d() : new jt(objArr, i);
    }

    jk() {
    }

    @Override // com.google.obf.jj, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public jx<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public jy<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public jy<E> listIterator(int i) {
        jb.b(i, size());
        return isEmpty() ? (jy<E>) a : new a(this, i);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return jo.b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return jo.c(this, obj);
    }

    @Override // com.google.obf.jj, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: a */
    public jk<E> subList(int i, int i2) {
        jb.a(i, i2, size());
        int i3 = i2 - i;
        if (i3 != size()) {
            if (i3 == 0) {
                return d();
            }
            return b(i, i2);
        }
        return this;
    }

    jk<E> b(int i, int i2) {
        return new b(i, i2 - i);
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.obf.jj
    public final jk<E> b() {
        return this;
    }

    @Override // com.google.obf.jj
    int a(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return jo.a(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode = 1;
        int size = size();
        for (int i = 0; i < size; i++) {
            iHashCode = (((iHashCode * 31) + get(i).hashCode()) ^ (-1)) ^ (-1);
        }
        return iHashCode;
    }
}
