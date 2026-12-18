package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
class jt<E> extends jk<E> {
    static final jk<Object> a = new jt(new Object[0], 0);
    final transient Object[] b;
    private final transient int c;

    jt(Object[] objArr, int i) {
        this.b = objArr;
        this.c = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.c;
    }

    @Override // com.google.obf.jj
    boolean c() {
        return false;
    }

    @Override // com.google.obf.jk, com.google.obf.jj
    int a(Object[] objArr, int i) {
        System.arraycopy(this.b, 0, objArr, i, this.c);
        return this.c + i;
    }

    @Override // java.util.List
    public E get(int i) {
        jb.a(i, this.c);
        return (E) this.b[i];
    }
}
