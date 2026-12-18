package com.google.obf;

import java.util.Comparator;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jr<T> implements Comparator<T> {
    public static <T> jr<T> a(Comparator<T> comparator) {
        return comparator instanceof jr ? (jr) comparator : new jh(comparator);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t, T t2);

    protected jr() {
    }

    public <F> jr<F> a(ix<F, ? extends T> ixVar) {
        return new je(ixVar, this);
    }
}
